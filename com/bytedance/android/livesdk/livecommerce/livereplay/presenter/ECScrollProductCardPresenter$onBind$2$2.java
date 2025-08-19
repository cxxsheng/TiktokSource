package com.bytedance.android.livesdk.livecommerce.livereplay.presenter;

import android.view.View;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ECScrollProductCardPresenter$onBind$2$2 extends FunctionReferenceImpl implements Function3<View, Function0<? extends Unit>, Function0<? extends Unit>, Unit> {
    public ECScrollProductCardPresenter$onBind$2$2(Object obj) {
        super(3, obj, ECScrollProductCardPresenter.class, "showAnim", "showAnim(Landroid/view/View;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(View view, Function0<? extends Unit> function0, Function0<? extends Unit> function02) {
        invoke2(view, (Function0<Unit>) function0, (Function0<Unit>) function02);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(View p0, Function0<Unit> p1, Function0<Unit> p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        this.receiver.getClass();
        p1.invoke();
        ExtensionsKt.visible(p0);
        p2.invoke();
    }
}
