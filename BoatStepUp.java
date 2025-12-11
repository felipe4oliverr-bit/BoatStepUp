package com.example.boatstepup;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Boat;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.vehicle.VehicleMoveEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class BoatStepUp extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
    }

    @EventHandler
    public void onBoatMove(VehicleMoveEvent e) {
        if (!(e.getVehicle() instanceof Boat boat)) return;

        Block front = boat.getLocation().add(0, -0.5, 1).getBlock();
        if (front.getType() == Material.ICE || front.getType() == Material.PACKED_ICE || front.getType() == Material.BLUE_ICE) {
            boat.setVelocity(boat.getVelocity().setY(0.4));
        }
    }
}
