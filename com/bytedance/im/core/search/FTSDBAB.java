package com.bytedance.im.core.search;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.FTSDBAbConfig;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class FTSDBAB {
    static {
        new FTSDBAB();
    }

    @JvmStatic
    public static final FTSDBAbConfig LIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        FTSDBAbConfig fTSDBAbConfig = new FTSDBAbConfig(4, "mmicu");
        aBSettingsManager.getClass();
        return (FTSDBAbConfig) ABSettingsManager.LIZLLL(context, "im_sdk_fts_db_ab", fTSDBAbConfig, false);
    }

    @JvmStatic
    public static final boolean LIZIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Intrinsics.areEqual(LIZ(context).LIZJ(), "mmicu");
    }
}
