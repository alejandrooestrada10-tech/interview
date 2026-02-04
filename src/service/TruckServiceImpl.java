package service;

import entity.ItemEntity;
import exceptions.TruckOverloadException;

import java.util.List;

public class TruckServiceImpl implements TruckService {

  @Autowired
  TruckRepository truckRepository;

  private static final int requiredWeight = 1000;
  private static final int requiredVolume = 10;

  @Override
  public boolean calculateTotal(List<ItemEntity> truckList) {

//    1000 kg y un límite de volumen máximo de 10 m³.
    for (ItemEntity item : truckList) {
      if (item.getPeso() > requiredWeight) {
        throw new TruckOverloadException("Weight is above the required ");
      }
    }

    for (ItemEntity item: truckList) {
      if (item.getVolumen() > requiredVolume) {
        throw new TruckOverloadException("Volume is above the required");
      }
    }

    //Talked improvements in interview
    if (truckList == null || truckList.isEmpty()) {
      return false;
    }
    //Streams if totals referred to the whole list of items
    double totalWeight = truckList.stream().mapToDouble(ItemEntity::getPeso).sum();
    double totalVolume = truckList.stream().mapToDouble(ItemEntity::getVolumen).sum();
    if (totalWeight > requiredWeight) {
      throw new TruckOverloadException("Truck exceeds weight limit");
    }
    if (totalVolume > requiredVolume) {
      throw new TruckOverloadException("Truck exceeds volume limit");
    }


    return true;
  }


}
