package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh;

import X.AbstractC1860840yPn;
import X.C1723450uqC;
import X.C1754620veT;
import X.InterfaceC1857730yKm;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.aidouble.SingleAIDoubleHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.jvm.internal.ALambdaS123S0201000_34;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FormatSessionViewHolder extends NewRipsSessionViewHolder {
    public Long L0;
    public long P0;
    public CompositeDisposable V0;
    public String b1;
    public InterfaceC1857730yKm g1;
    public int p1;
    public final View u1;
    public final View v1;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.NewRipsSessionViewHolder
    public final void N2(String str) {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.NewRipsSessionViewHolder
    public final void O2(String str, String id, boolean z, boolean z2, Integer num) {
        Intrinsics.checkNotNullParameter(id, "id");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.NewRipsSessionViewHolder, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    public final String r2() {
        EventBusWrapper.register(this);
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.NewRipsSessionViewHolder, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    public final String s2() {
        String str = this.n;
        this.V0.clear();
        EventBusWrapper.unregister(this);
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00e7  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFormatEntranceShow(X.C1859630yNq r17) {
        /*
            r16 = this;
            java.lang.String r0 = "event"
            r2 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = r2.LIZ
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto Lca
            java.lang.String r1 = r2.LIZ
            r6 = r16
            X.0yKm r0 = r6.g1
            r9 = 0
            if (r0 == 0) goto Led
            java.lang.String r0 = r0.getId()
        L1c:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lca
            X.0yKm r5 = r6.g1
            int r2 = r2.LIZIZ
            long r0 = r6.P0
            java.lang.String r1 = java.lang.String.valueOf(r0)
            long r3 = r6.P0
            r7 = 0
            int r0 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            java.lang.String r3 = "format_id"
            java.lang.String r4 = "0"
            if (r0 > 0) goto L51
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r6.b1
            com.bytedance.im.core.model.Conversation r0 = r1.LJII(r0)
            if (r0 == 0) goto L50
            java.util.Map r0 = r0.getLocalExt()
            if (r0 == 0) goto L50
            java.lang.Object r1 = r0.get(r3)
            if (r1 != 0) goto L51
        L50:
            r1 = r4
        L51:
            com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService r10 = X.C1754270vdu.LJ()
            java.lang.String r11 = "message"
            java.lang.String r12 = "chat_cell"
            java.lang.String r13 = r6.b1
            java.lang.Long r0 = r6.L0
            if (r0 == 0) goto L65
            java.lang.String r14 = r0.toString()
            if (r14 != 0) goto L66
        L65:
            r14 = r4
        L66:
            java.util.LinkedHashMap r15 = new java.util.LinkedHashMap
            r15.<init>()
            r15.put(r3, r1)
            java.lang.String r0 = "format_owner_id"
            java.lang.String r3 = ""
            r15.put(r0, r3)
            java.lang.String r1 = "cell_order"
            java.lang.String r0 = java.lang.String.valueOf(r2)
            r15.put(r1, r0)
            if (r5 == 0) goto Le7
            com.ss.android.ugc.aweme.im.service.rips.UnreadState r0 = r5.LIZIZ()
            if (r0 == 0) goto Le7
            com.ss.android.ugc.aweme.im.service.rips.UnreadState$UnreadStyle r0 = r0.LIZJ()
            if (r0 == 0) goto Le7
            int[] r1 = X.C1860860yPp.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto Lcb
            r0 = 2
            if (r1 != r0) goto Le7
            kotlin.Pair r2 = new kotlin.Pair
            if (r5 == 0) goto Lac
            com.ss.android.ugc.aweme.im.service.rips.UnreadState r0 = r5.LIZIZ()
            if (r0 == 0) goto Lac
            int r0 = r0.LIZLLL()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
        Lac:
            java.lang.String r1 = java.lang.String.valueOf(r9)
            java.lang.String r0 = "red_dot"
            r2.<init>(r0, r1)
        Lb5:
            java.lang.String r1 = "notice_type"
            java.lang.Object r0 = r2.getFirst()
            r15.put(r1, r0)
            java.lang.String r1 = "show_cnt"
            java.lang.Object r0 = r2.getSecond()
            r15.put(r1, r0)
            r10.mobFormatEntranceShow(r11, r12, r13, r14, r15)
        Lca:
            return
        Lcb:
            kotlin.Pair r2 = new kotlin.Pair
            if (r5 == 0) goto Ldd
            com.ss.android.ugc.aweme.im.service.rips.UnreadState r0 = r5.LIZIZ()
            if (r0 == 0) goto Ldd
            int r0 = r0.LIZLLL()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
        Ldd:
            java.lang.String r1 = java.lang.String.valueOf(r9)
            java.lang.String r0 = "number_dot"
            r2.<init>(r0, r1)
            goto Lb5
        Le7:
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r3, r4)
            goto Lb5
        Led:
            r0 = r9
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.FormatSessionViewHolder.onFormatEntranceShow(X.0yNq):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008d A[Catch: all -> 0x00d9, TryCatch #0 {all -> 0x00d9, blocks: (B:17:0x0044, B:19:0x0054, B:21:0x005a, B:23:0x0060, B:35:0x0095, B:37:0x009d, B:39:0x00a3, B:40:0x00ab, B:41:0x00b2, B:28:0x006f, B:30:0x0077, B:32:0x007d, B:33:0x0085, B:34:0x008d), top: B:49:0x0044 }] */
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r11) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.FormatSessionViewHolder.onClick(android.view.View):void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.NewRipsSessionViewHolder, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    public final void h2(InterfaceC1857730yKm sessionState, int i) {
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJFF(ActionType.TAB_BIND_FORMAT, new ALambdaS123S0201000_34(this, sessionState, i, 21), null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    public final void m2(InterfaceC1857730yKm sessionState, int i) {
        String strLJIL;
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        String str = this.c;
        if (Intrinsics.areEqual(str, "mode_day")) {
            this.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f0601ac));
        } else if (Intrinsics.areEqual(str, "mode_night")) {
            this.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f0601af));
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionState.getId());
        if (conversationLJII != null) {
            strLJIL = ConversationExtKt.LJIL(conversationLJII);
        } else {
            strLJIL = null;
        }
        SingleAIDoubleHelper.LIZIZ(strLJIL, new ALambdaS509S0200000_36(this, sessionState, 54));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatSessionViewHolder(View itemView, String str, String str2) {
        super(itemView, str, str2);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.V0 = new CompositeDisposable();
        this.b1 = "";
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.afk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.u1 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.acn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.v1 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.NewRipsSessionViewHolder, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    public final void o2(InterfaceC1857730yKm sessionState, int i, List<? extends AbstractC1860840yPn> payloads) {
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.o2(sessionState, i, payloads);
        this.g1 = sessionState;
        String id = sessionState.getId();
        if (id == null) {
            id = "";
        }
        this.b1 = id;
        this.p1 = i;
        this.L0 = Long.valueOf(C1754620veT.LJ(id));
    }
}
