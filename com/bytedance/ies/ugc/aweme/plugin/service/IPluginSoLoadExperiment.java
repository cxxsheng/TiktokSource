package com.bytedance.ies.ugc.aweme.plugin.service;

import X.C1281240jKx;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.plugin.v2.service.PluginSoLoadExperiment;
import kotlin.jvm.JvmStatic;

/* loaded from: classes21.dex */
public interface IPluginSoLoadExperiment {
    public static final C1281240jKx LIZ = C1281240jKx.LIZ;

    void LIZ();

    boolean LIZIZ();

    /* renamed from: com.bytedance.ies.ugc.aweme.plugin.service.IPluginSoLoadExperiment$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static IPluginSoLoadExperiment getInstance() {
            IPluginSoLoadExperiment.LIZ.getClass();
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPluginSoLoadExperiment.class, false);
            if (serviceFromMap != null) {
                return (IPluginSoLoadExperiment) serviceFromMap;
            }
            return PluginSoLoadExperiment.LIZJ();
        }
    }
}
