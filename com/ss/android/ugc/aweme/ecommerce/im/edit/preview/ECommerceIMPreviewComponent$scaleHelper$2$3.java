package com.ss.android.ugc.aweme.ecommerce.im.edit.preview;

import X.C717580Ryb;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class ECommerceIMPreviewComponent$scaleHelper$2$3 extends FunctionReferenceImpl implements Function4<Integer, Integer, Integer, Integer, Unit> {
    public ECommerceIMPreviewComponent$scaleHelper$2$3(Object obj) {
        super(4, obj, C717580Ryb.class, "scaleAnimFirstFrameView", "scaleAnimFirstFrameView(IIII)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Integer num3, Integer num4) {
        invoke(num.intValue(), num2.intValue(), num3.intValue(), num4.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2, int i3, int i4) {
        EditPreviewComponent editPreviewComponent = (EditPreviewComponent) this.receiver;
        ViewGroup.LayoutParams layoutParams = editPreviewComponent.A0().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.leftMargin = i;
        layoutParams2.topMargin = i2;
        layoutParams2.width = i3;
        layoutParams2.height = i4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(editPreviewComponent.A0(), layoutParams2);
    }
}
