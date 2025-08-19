package com.ss.android.ugc.aweme.commerce.sdk.legou_download.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

@ABKey(preciseExperiment = true, value = "legou_download_opt_v2")
/* loaded from: classes35.dex */
public final class LegouDownloadOptAB {

    @Group(isDefault = true, value = "默认值")
    public static final LegouDownloadOptConfig LIZ;
    public static final Lazy LIZIZ;

    public static boolean LIZ() {
        LegouDownloadOptConfig legouDownloadOptConfig = (LegouDownloadOptConfig) LIZIZ.getValue();
        if (legouDownloadOptConfig != null) {
            return legouDownloadOptConfig.getEnableFakeProgress();
        }
        return false;
    }

    static {
        LegouDownloadOptConfig legouDownloadOptConfig = new LegouDownloadOptConfig();
        legouDownloadOptConfig.setEnableFakeProgress(false);
        legouDownloadOptConfig.setEnableCache(false);
        legouDownloadOptConfig.setEnableSegment(false);
        LIZ = legouDownloadOptConfig;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(400));
    }
}
