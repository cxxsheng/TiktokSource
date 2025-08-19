package com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render;

import X.C2324741FsT;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public /* synthetic */ class TextRender$markdown$2$1 extends FunctionReferenceImpl implements Function2<View, String, Unit> {
    public TextRender$markdown$2$1(Object obj) {
        super(2, obj, TextRender.class, "onClickSearchWord", "onClickSearchWord(Landroid/view/View;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(View view, String str) {
        invoke2(view, str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(View p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        C2324741FsT c2324741FsT = ((TextRender) this.receiver).LJ;
        if (c2324741FsT != null) {
            c2324741FsT.LIZ(p0, p1);
        }
    }
}
