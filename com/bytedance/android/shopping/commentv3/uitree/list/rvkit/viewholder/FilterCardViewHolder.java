package com.bytedance.android.shopping.commentv3.uitree.list.rvkit.viewholder;

import X.C15RP;
import X.C15RQ;
import X.C15SV;
import X.C20559515Qg;
import X.C20560315Qo;
import X.C20562015Rf;
import X.C20563615Rv;
import X.C2147308Mq;
import X.C2147408Mr;
import X.C621002Np;
import X.RunnableC20563215Rr;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.commentv3.data.FetchFrom;
import com.bytedance.android.shopping.commentv3.data.interfaces.CommentSliceComponent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS618S0200000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class FilterCardViewHolder extends C20562015Rf<C2147408Mr> {
    public boolean j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final C20563615Rv f7100m;
    public Function1<? super Integer, Unit> n;

    @Override // X.C20562015Rf
    public final Map<String, Object> h2() {
        C20560315Qo c20560315Qo;
        C15RQ c15rq;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("need_fold", Integer.valueOf(this.j ? 1 : 0));
        linkedHashMap2.put("is_fold", Integer.valueOf(this.f7100m.LIZ ? 1 : 0));
        linkedHashMap.put("na_data", linkedHashMap2);
        C15RP c15rp = this.d;
        if (c15rp != null && (c20560315Qo = c15rp.LIZJ) != null && (c15rq = c20560315Qo.LIZIZ) != null) {
            linkedHashMap.put("selected_tab", c15rq.LIZJ());
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    @Override // X.C20562015Rf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, X.C15SU> i2(com.bytedance.android.ecom.arch.slice.action.IAction r14) {
        /*
            r13 = this;
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            com.bytedance.android.shopping.commentv3.action.ActionType r0 = com.bytedance.android.shopping.commentv3.action.ActionType.FILTER_EXPAND
            java.lang.String r4 = r0.getType()
            java.lang.String r0 = "actionType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = r14.getType()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 != 0) goto L42
            java.util.List r0 = r14.getActions()
            if (r0 == 0) goto L6f
            java.util.Iterator r3 = r0.iterator()
        L29:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L6f
            java.lang.Object r1 = r3.next()
            r0 = r1
            com.bytedance.android.ecom.arch.slice.action.IAction r0 = (com.bytedance.android.ecom.arch.slice.action.IAction) r0
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L29
            if (r1 == 0) goto L6f
        L42:
            com.bytedance.android.shopping.commentv3.action.ActionType r0 = com.bytedance.android.shopping.commentv3.action.ActionType.FILTER_EXPAND
            java.lang.String r3 = r0.getType()
            X.15Rp r4 = new X.15Rp
            java.util.Map r1 = X.C20563315Rs.LIZ(r14)
            r5 = 200(0xc8, double:9.9E-322)
            if (r1 == 0) goto L58
            java.lang.String r0 = "anim_time"
            long r5 = X.C621002Np.LIZJ(r5, r0, r1)
        L58:
            int r7 = r13.l
            int r8 = r13.k
            X.15Rv r9 = r13.f7100m
            kotlin.jvm.internal.ALambdaS873S0100000_42 r10 = new kotlin.jvm.internal.ALambdaS873S0100000_42
            r0 = 59
            r10.<init>(r13, r0)
            kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r11 = r13.n
            SliceCardView extends X.15SV r12 = r13.b
            r4.<init>(r5, r7, r8, r9, r10, r11, r12)
            r2.put(r3, r4)
        L6f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.commentv3.uitree.list.rvkit.viewholder.FilterCardViewHolder.i2(com.bytedance.android.ecom.arch.slice.action.IAction):java.util.Map");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterCardViewHolder(C15SV itemView, C20559515Qg c20559515Qg) {
        super(itemView, c20559515Qg);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f7100m = new C20563615Rv();
    }

    public final void o2(CommentSliceComponent component, Function1<? super Integer, Unit> function1, FetchFrom fetchFrom) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(component, "component");
        this.n = function1;
        k2(component.getTemplate());
        if (fetchFrom != null && fetchFrom.getFrom() == FetchFrom.SKU_SWITCH.getFrom()) {
            this.f7100m.LIZ = true;
        }
        SliceCardView slicecardview = this.b;
        if (slicecardview != 0 && (layoutParams = slicecardview.getLayoutParams()) != null) {
            layoutParams.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams);
        }
        Map<String, Object> style = component.getStyle();
        int iLIZIZ = 124;
        if (style != null) {
            iLIZIZ = C621002Np.LIZIZ(style, "fold_height", 124);
        }
        this.l = m2(iLIZIZ);
        C2147308Mq c2147308Mq = new C2147308Mq(null);
        c2147308Mq.LIZ = this.l;
        c2147308Mq.LIZIZ = new ALambdaS618S0200000_42(this, component, 3);
        c2147308Mq.LIZJ = new ALambdaS873S0100000_42(this, 60);
        C2147408Mr c2147408Mr = (C2147408Mr) this.b;
        if (c2147408Mr != null) {
            c2147408Mr.setConfigParams(c2147308Mq);
        }
        l2(component);
        SliceCardView slicecardview2 = this.b;
        if (slicecardview2 != 0) {
            TimonTransmit.android_view_View_post(slicecardview2, new RunnableC20563215Rr(this));
        }
    }
}
