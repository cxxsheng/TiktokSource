package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey(RedexLambdaCovCodeExperiment.KEY)
/* loaded from: classes.dex */
public final class RedexLambdaCovCodeExperiment {

    @Group("关闭")
    public static final boolean DISABLE = false;

    @Group(isDefault = true, value = "开启")
    public static final boolean ENABLE = true;
    public static final String KEY = "redex_lambda_covcode_ab";
    public static final RedexLambdaCovCodeExperiment INSTANCE = new RedexLambdaCovCodeExperiment();
    public static boolean currentValue = true;

    @JvmStatic
    public static /* synthetic */ void getCurrentValue$annotations() {
    }

    @JvmStatic
    public static final boolean isEnable() {
        return currentValue;
    }

    @JvmStatic
    public static final void updateAndLoad(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, KEY, 31744, true);
        keva.storeBoolean(KEY, booleanValue);
        currentValue = booleanValue;
    }
}
