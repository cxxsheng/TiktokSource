package com.bytedance.android.shopping.orderlist.list.slice.elements.tab;

import X.C1885230z38;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderListTabLayoutViewManager extends BaseSlcViewManager<OrderListTabLayout> {
    public final Function0<OrderListFragment> H4;

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final View onCreateView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new OrderListTabLayout(context, null, 0);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final C1885230z38 LIZIZ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (getView().dispatchHoverEvent(event)) {
            return new C1885230z38(this, true);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0083 A[PHI: r2
      0x0083: PHI (r2v1 java.lang.Integer) = (r2v0 java.lang.Integer), (r2v4 java.lang.Integer) binds: [B:42:0x0080, B:8:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0E28 LJIILLIIL(org.json.JSONObject r8) {
        /*
            r6 = 0
            if (r8 == 0) goto L7f
            java.lang.String r0 = "bg_color"
            java.lang.String r0 = r8.optString(r0)
            if (r0 == 0) goto L7f
            java.lang.Integer r2 = X.C0DZ4.LJI(r0)
        Lf:
            java.lang.String r0 = "font_color"
            java.lang.String r0 = r8.optString(r0)
            if (r0 == 0) goto L83
            java.lang.Integer r4 = X.C0DZ4.LJI(r0)
        L1b:
            java.lang.String r0 = "font_size"
            java.lang.Object r1 = r8.opt(r0)
        L21:
            boolean r0 = r1 instanceof java.lang.Number
            if (r0 == 0) goto L7d
            java.lang.Number r1 = (java.lang.Number) r1
            if (r1 == 0) goto L7d
            int r0 = r1.intValue()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L31:
            if (r8 == 0) goto L7b
            java.lang.String r0 = "margin_vertical"
            java.lang.Object r1 = r8.opt(r0)
        L39:
            boolean r0 = r1 instanceof java.lang.Number
            if (r0 == 0) goto L79
            java.lang.Number r1 = (java.lang.Number) r1
            if (r1 == 0) goto L79
            int r0 = r1.intValue()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L49:
            if (r8 == 0) goto L77
            java.lang.String r0 = "border_width"
            java.lang.Object r1 = r8.opt(r0)
        L51:
            boolean r0 = r1 instanceof java.lang.Number
            if (r0 == 0) goto L75
            java.lang.Number r1 = (java.lang.Number) r1
            if (r1 == 0) goto L75
            float r0 = r1.floatValue()
            java.lang.Float r7 = java.lang.Float.valueOf(r0)
        L61:
            if (r8 == 0) goto L6f
            java.lang.String r0 = "border_color"
            java.lang.String r0 = r8.optString(r0)
            if (r0 == 0) goto L6f
            java.lang.Integer r6 = X.C0DZ4.LJI(r0)
        L6f:
            X.0E28 r1 = new X.0E28
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
        L75:
            r7 = r6
            goto L61
        L77:
            r1 = r6
            goto L51
        L79:
            r5 = r6
            goto L49
        L7b:
            r1 = r6
            goto L39
        L7d:
            r3 = r6
            goto L31
        L7f:
            r2 = r6
            if (r8 == 0) goto L83
            goto Lf
        L83:
            r4 = r6
            if (r8 != 0) goto L1b
            r1 = r6
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.orderlist.list.slice.elements.tab.OrderListTabLayoutViewManager.LJIILLIIL(org.json.JSONObject):X.0E28");
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0053 A[PHI: r5 r6
      0x0053: PHI (r5v19 java.lang.Integer) = (r5v0 java.lang.Integer), (r5v20 java.lang.Integer) binds: [B:119:0x01c1, B:21:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x0053: PHI (r6v10 org.json.JSONObject) = (r6v1 org.json.JSONObject), (r6v11 org.json.JSONObject) binds: [B:119:0x01c1, B:21:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e1  */
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onUpdateProp(java.util.Map<java.lang.String, ? extends java.lang.Object> r31) {
        /*
            Method dump skipped, instructions count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.orderlist.list.slice.elements.tab.OrderListTabLayoutViewManager.onUpdateProp(java.util.Map):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderListTabLayoutViewManager(SlcTemplateContext context, Function0<OrderListFragment> fragmentProvider) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentProvider, "fragmentProvider");
        this.H4 = fragmentProvider;
    }
}
