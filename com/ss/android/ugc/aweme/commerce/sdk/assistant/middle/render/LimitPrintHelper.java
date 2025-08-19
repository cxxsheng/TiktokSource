package com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render;

import X.C2326711Fve;
import X.C2326981Fw5;
import android.content.Context;
import android.widget.TextView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LimitPrintHelper {
    public final Context LIZ;
    public final C2326981Fw5 LIZIZ;
    public final C2326711Fve LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public final TextView LIZ() {
        return (TextView) this.LIZLLL.getValue();
    }

    public LimitPrintHelper(Context context, C2326981Fw5 labelParser, C2326711Fve textRender) {
        Intrinsics.checkNotNullParameter(labelParser, "labelParser");
        Intrinsics.checkNotNullParameter(textRender, "textRender");
        this.LIZ = context;
        this.LIZIZ = labelParser;
        this.LIZJ = textRender;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 187));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 186));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(729));
    }
}
