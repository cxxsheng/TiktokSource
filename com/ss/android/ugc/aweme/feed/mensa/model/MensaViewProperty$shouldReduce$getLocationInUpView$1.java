package com.ss.android.ugc.aweme.feed.mensa.model;

import android.view.View;
import com.bytedance.common.utility.UIUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes25.dex */
public /* synthetic */ class MensaViewProperty$shouldReduce$getLocationInUpView$1 extends FunctionReferenceImpl implements Function4<View, View, int[], Boolean, Unit> {
    public static final MensaViewProperty$shouldReduce$getLocationInUpView$1 INSTANCE = new MensaViewProperty$shouldReduce$getLocationInUpView$1();

    public MensaViewProperty$shouldReduce$getLocationInUpView$1() {
        super(4, UIUtils.class, "getLocationInUpView", "getLocationInUpView(Landroid/view/View;Landroid/view/View;[IZ)V", 0);
    }

    public final void invoke(View view, View view2, int[] iArr, boolean z) {
        UIUtils.getLocationInUpView(view, view2, iArr, z);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(View view, View view2, int[] iArr, Boolean bool) {
        invoke(view, view2, iArr, bool.booleanValue());
        return Unit.INSTANCE;
    }
}
