package com.ss.android.ugc.aweme.commerce.sdk.eckolvideo;

import X.C0BM1;
import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final /* synthetic */ class KolVideoDoubleListActivity$initView$4$1 extends FunctionReferenceImpl implements Function1<View, Boolean> {
    public KolVideoDoubleListActivity$initView$4$1(Object obj) {
        super(1, obj, C0BM1.class, "needDecoration", "needDecoration(Landroid/view/View;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(View p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        return Boolean.valueOf(Intrinsics.areEqual("need_decoration", p0.getTag()));
    }
}
