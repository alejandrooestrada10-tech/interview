package service;

import entity.ItemEntity;

import java.util.List;

public interface TruckService {

  public boolean calculateTotal(List<ItemEntity> truckList);

}
