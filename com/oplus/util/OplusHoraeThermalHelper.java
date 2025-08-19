package com.oplus.util;

/* loaded from: classes36.dex */
public class OplusHoraeThermalHelper {

    public static class SingletonHolder {
        public static OplusHoraeThermalHelper instance = new OplusHoraeThermalHelper();
    }

    public float getCurrentThermal() {
        return -1.0f;
    }

    public OplusHoraeThermalHelper() {
    }

    public static OplusHoraeThermalHelper getInstance() {
        return SingletonHolder.instance;
    }
}
