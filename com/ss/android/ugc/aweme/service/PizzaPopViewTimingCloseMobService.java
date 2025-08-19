package com.ss.android.ugc.aweme.service;

import com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewTimingCloseMobService;

/* loaded from: classes12.dex */
public final class PizzaPopViewTimingCloseMobService implements IPizzaPopViewTimingCloseMobService {
    public static volatile PizzaPopViewTimingCloseMobService LIZ;

    public static PizzaPopViewTimingCloseMobService LIZ() {
        if (LIZ == null) {
            synchronized (PizzaPopViewTimingCloseMobService.class) {
                if (LIZ == null) {
                    LIZ = new PizzaPopViewTimingCloseMobService();
                }
            }
        }
        return LIZ;
    }
}
