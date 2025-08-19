package com.ss.android.ugc.aweme.pad_api.experiment;

import X.C1920310zxi;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("pad_media_region_adaption")
/* loaded from: classes33.dex */
public final class PadFeedAllScreenExperiment {

    @Group(isDefault = true)
    public static final C1920310zxi LIZ;
    public static final Lazy LIZIZ;

    static {
        new PadFeedAllScreenExperiment();
        LIZ = new C1920310zxi(0, 0, 0.08f, false);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(457));
    }

    @JvmStatic
    public static final boolean LIZ() {
        C1920310zxi c1920310zxi;
        C1920310zxi c1920310zxi2;
        if ((IPadCommonServiceDelegate.INSTANCE.isPad() && (c1920310zxi2 = (C1920310zxi) LIZIZ.getValue()) != null && (c1920310zxi2.LIZJ() & 1) == 1) || (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() && (c1920310zxi = (C1920310zxi) LIZIZ.getValue()) != null && (c1920310zxi.LIZJ() & 2) == 2)) {
            return true;
        }
        return false;
    }
}
