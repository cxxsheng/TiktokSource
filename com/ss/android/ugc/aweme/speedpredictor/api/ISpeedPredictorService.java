package com.ss.android.ugc.aweme.speedpredictor.api;

import com.ss.android.ugc.aweme.playkit.common.ServiceManager;

/* loaded from: classes36.dex */
public interface ISpeedPredictorService {
    ISpeedCalculator build();

    /* renamed from: com.ss.android.ugc.aweme.speedpredictor.api.ISpeedPredictorService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static ISpeedPredictorService get(int i) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return (ISpeedPredictorService) ServiceManager.getCompatService("com.ss.android.ugc.aweme.speedpredictor.cloudimpl.CloudSpeedPredictorServiceImpl");
            }
            return (ISpeedPredictorService) ServiceManager.getCompatService("com.ss.android.ugc.aweme.speedpredictor.impl.DTSpeedPredictorServiceImpl");
        }
    }
}
