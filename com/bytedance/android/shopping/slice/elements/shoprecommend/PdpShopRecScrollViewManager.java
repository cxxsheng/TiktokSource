package com.bytedance.android.shopping.slice.elements.shoprecommend;

import X.C325490Cie;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.scroll.SlcScrollElementView;
import com.bytedance.android.ecom.arch.slice.render.elements.scroll.SlcScrollElementViewManager;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PdpShopRecScrollViewManager extends SlcScrollElementViewManager {
    public final SlcTemplateContext P4;

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.scroll.SlcScrollElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final /* bridge */ /* synthetic */ View onCreateView(Context context) {
        return onCreateView(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PdpShopRecScrollViewManager(SlcTemplateContext slcContext) {
        super(slcContext);
        Intrinsics.checkNotNullParameter(slcContext, "slcContext");
        this.P4 = slcContext;
        setEnableBeforeBindData(true);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.scroll.SlcScrollElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final SlcScrollElementView onCreateView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C325490Cie c325490Cie = new C325490Cie(context);
        c325490Cie.setOnTabChangeListener(new ALambdaS891S0100000_7(this, 485));
        return c325490Cie;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0085  */
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> onBeforeBindData(java.util.Map<java.lang.String, ? extends java.lang.Object> r7) {
        /*
            r6 = this;
            java.lang.String r0 = "dataCtx"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "data"
            java.lang.Object r4 = r7.get(r0)
            boolean r0 = r4 instanceof java.util.Map
            if (r0 == 0) goto L6b
            java.util.Map r4 = (java.util.Map) r4
            r3 = 0
            if (r4 == 0) goto L6b
            java.lang.String r1 = "current_tab"
            java.lang.Object r0 = r4.get(r1)
            if (r0 == 0) goto L44
            android.view.View r5 = r6.getView()
            boolean r0 = r5 instanceof X.C325490Cie
            if (r0 == 0) goto L44
            X.0Cie r5 = (X.C325490Cie) r5
            if (r5 == 0) goto L44
            java.lang.Object r0 = r4.get(r1)
            boolean r0 = r0 instanceof java.lang.Double
            if (r0 == 0) goto L6c
            java.lang.Object r1 = r4.get(r1)
            boolean r0 = r1 instanceof java.lang.Double
            if (r0 == 0) goto L85
            java.lang.Double r1 = (java.lang.Double) r1
            if (r1 == 0) goto L85
            double r1 = r1.doubleValue()
            int r0 = (int) r1
        L41:
            r5.LIZLLL(r0)
        L44:
            java.lang.String r1 = "recommend_tabs"
            java.lang.Object r0 = r4.get(r1)
            if (r0 == 0) goto L6b
            android.view.View r2 = r6.getView()
            boolean r0 = r2 instanceof X.C325490Cie
            if (r0 == 0) goto L6b
            X.0Cie r2 = (X.C325490Cie) r2
            if (r2 == 0) goto L6b
            java.lang.Object r1 = r4.get(r1)
            boolean r0 = r1 instanceof java.util.List
            if (r0 == 0) goto L68
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L68
            int r3 = r1.size()
        L68:
            r2.setTabCount(r3)
        L6b:
            return r7
        L6c:
            java.lang.Object r0 = r4.get(r1)
            boolean r0 = r0 instanceof java.lang.Integer
            if (r0 == 0) goto L85
            java.lang.Object r1 = r4.get(r1)
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto L85
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L85
            int r0 = r1.intValue()
            goto L41
        L85:
            r0 = 0
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.slice.elements.shoprecommend.PdpShopRecScrollViewManager.onBeforeBindData(java.util.Map):java.util.Map");
    }
}
