package com.ss.android.ugc.aweme.story.newinteract;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public /* synthetic */ class RecordHandsFreeComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<View, Unit> {
    public RecordHandsFreeComponent$sceneActions$1$1(Object obj) {
        super(1, obj, RecordHandsFreeComponent.class, "updateViewRect", "updateViewRect(Landroid/view/View;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View view) {
        invoke2(view);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(View p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((RecordHandsFreeComponent) this.receiver).Eg0(p0);
    }
}
