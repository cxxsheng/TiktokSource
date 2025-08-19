package com.bytedance.android.shopping.anchorv4.containers;

import X.InterfaceC336730D1w;
import android.content.Context;
import com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductDetailBottomSheetDialog extends ToggleBottomSheetDialog {
    public final Function0<Integer> getPeekHeight;

    public final Function0<Integer> getGetPeekHeight() {
        return this.getPeekHeight;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetDialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View wrapInBottomSheet(int r4, android.view.View r5, android.view.ViewGroup.LayoutParams r6) {
        /*
            r3 = this;
            if (r4 == 0) goto L13
            if (r5 != 0) goto L20
            android.content.Context r2 = r3.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r1 = 0
            r0 = 0
            android.view.View r5 = com.bytedance.android.ec.core.plugin.PluginResourcesKt.inflate(r2, r4, r1, r0)
        L13:
            if (r5 != 0) goto L20
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Required value was null."
            r0.toString()
            r1.<init>(r0)
            throw r1
        L20:
            r0 = 2131369565(0x7f0a1e5d, float:1.8359112E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            if (r1 == 0) goto L4a
            r3.configDialog(r1)
            r0 = 2131367849(0x7f0a17a9, float:1.8355631E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            if (r0 == 0) goto L4a
            com.google.android.material.bottomsheet.BottomSheetBehavior r1 = com.google.android.material.bottomsheet.BottomSheetBehavior.from(r0)
            if (r1 == 0) goto L4a
            kotlin.jvm.functions.Function0<java.lang.Integer> r0 = r3.getPeekHeight
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1.setPeekHeight(r0)
        L4a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.containers.ProductDetailBottomSheetDialog.wrapInBottomSheet(int, android.view.View, android.view.ViewGroup$LayoutParams):android.view.View");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductDetailBottomSheetDialog(Context context, InterfaceC336730D1w callback, Function0<Integer> getPeekHeight, Function0<Unit> onClose) {
        super(context, 0, callback, onClose);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(getPeekHeight, "getPeekHeight");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        this.getPeekHeight = getPeekHeight;
    }
}
