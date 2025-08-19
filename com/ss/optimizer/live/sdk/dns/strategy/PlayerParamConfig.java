package com.ss.optimizer.live.sdk.dns.strategy;

import X.C0H19;
import X.InterfaceC437270GyY;
import android.util.Pair;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class PlayerParamConfig {
    public static PlayerParamConfig LJIIIZ;
    public InterfaceC437270GyY LIZ;
    public String LIZIZ;
    public final Map<String, C0H19> LIZJ = new LinkedHashMap<String, C0H19>() { // from class: com.ss.optimizer.live.sdk.dns.strategy.PlayerParamConfig.1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, C0H19> entry) {
            if (size() > 20) {
                return true;
            }
            return false;
        }
    };
    public final int[] LIZLLL = {8, 7, 6, 5, 4, 3, 2};
    public final ConcurrentHashMap<Integer, Pair> LJ = new ConcurrentHashMap<>();
    public int LJFF = 600;
    public int LJI = 1000;
    public double LJII = 0.1d;
    public int LJIIIIZZ = 1000;

    public static PlayerParamConfig LIZ() {
        if (LJIIIZ == null) {
            synchronized (PlayerParamConfig.class) {
                if (LJIIIZ == null) {
                    LJIIIZ = new PlayerParamConfig();
                }
            }
        }
        return LJIIIZ;
    }
}
