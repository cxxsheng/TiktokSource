package com.ss.android.ugc.aweme.commercialize.pitaya.ab;

import X.C19B3;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.model.AdClassifyType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

@ABKey("comp_show_seconds_model")
/* loaded from: classes40.dex */
public final class ComponentShowSecondsAB {

    @Group(isDefault = true)
    public static final C19B3 LIZ = C19B3.LJ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(329));

    public static boolean LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Lazy lazy = LIZIZ;
        if (((C19B3) lazy.getValue()).LIZJ()) {
            if (!((C19B3) lazy.getValue()).LIZIZ() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getAdClassify() != AdClassifyType.QianChuan.getClassifyId()) {
                return false;
            }
            return true;
        }
        return ((C19B3) lazy.getValue()).LIZIZ();
    }
}
