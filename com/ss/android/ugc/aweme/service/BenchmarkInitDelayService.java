package com.ss.android.ugc.aweme.service;

import com.ss.android.ugc.aweme.bl.IBenchmarkDelayService;

/* loaded from: classes12.dex */
public final class BenchmarkInitDelayService implements IBenchmarkDelayService {
    public static volatile BenchmarkInitDelayService LIZ;

    public static BenchmarkInitDelayService LIZ() {
        if (LIZ == null) {
            synchronized (BenchmarkInitDelayService.class) {
                if (LIZ == null) {
                    LIZ = new BenchmarkInitDelayService();
                }
            }
        }
        return LIZ;
    }
}
