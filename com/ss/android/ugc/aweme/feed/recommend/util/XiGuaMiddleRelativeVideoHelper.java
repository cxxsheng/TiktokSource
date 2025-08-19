package com.ss.android.ugc.aweme.feed.recommend.util;

import X.C19NG;
import android.content.Context;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS48S0010000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class XiGuaMiddleRelativeVideoHelper {
    public static final Lazy<Keva> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(553));
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final void LIZJ(Aweme aweme) {
        C19NG.LIZLLL(aweme, this.LIZ, this.LIZIZ, this.LIZJ, AFLambdaS386S0000000_28.get$arr$(60));
    }

    public final void LIZ(Aweme aweme, boolean z) {
        C19NG.LIZJ(aweme, this.LIZ, this.LIZIZ, this.LIZJ, new ALambdaS48S0010000_44(z, 2));
    }

    public final void LIZIZ(Aweme aweme, boolean z) {
        C19NG.LIZIZ(aweme, this.LIZ, this.LIZIZ, this.LIZJ, new ALambdaS48S0010000_44(z, 3));
    }

    public XiGuaMiddleRelativeVideoHelper(String str, Context context, String str2, String str3) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
