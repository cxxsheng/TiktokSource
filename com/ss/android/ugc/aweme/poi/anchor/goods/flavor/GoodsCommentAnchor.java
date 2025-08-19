package com.ss.android.ugc.aweme.poi.anchor.goods.flavor;

import X.AnonymousClass1689;
import X.C1354850lFg;
import X.C168P;
import X.C168T;
import X.C207688168t;
import X.C207710169p;
import X.C207712169r;
import X.InterfaceC207693168y;
import X.InterfaceC20772416Ad;
import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.locallife.FeedAdsLocalLifeMobServiceImpl;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.poi.anchor.IEvent;
import com.ss.android.ugc.aweme.poi.anchor.goods.GoodsAnchor;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class GoodsCommentAnchor extends GoodsAnchor {
    public final C207712169r G;

    @Override // com.ss.android.ugc.aweme.poi.anchor.goods.GoodsAnchor, com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final /* bridge */ /* synthetic */ IEvent LJIIZILJ() {
        return LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final AnonymousClass1689 LJJIZ() {
        final ViewGroup viewGroup = this.a;
        final C168T c168tLJIJJ = LJIJJ();
        return new InterfaceC20772416Ad(viewGroup, this, c168tLJIJJ) { // from class: X.16AM
            public final C16AL a;
            public final DmtTextView b;
            public final LinearLayout c;
            public final ViewGroup d;
            public final DmtTextView e;
            public final ImageView f;
            public final DmtTextView g;
            public final Context h;

            @Override // X.AnonymousClass1689
            public final void reset() {
                this.b.setVisibility(8);
                this.c.setVisibility(8);
            }

            public final int LIZ(int i) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.h, i);
            }

            @Override // X.AnonymousClass1689
            public final void LIZIZ(AnonymousClass1688 anonymousClass1688) {
                C16A5 state = (C16A5) anonymousClass1688;
                Intrinsics.checkNotNullParameter(state, "state");
                this.a.LIZIZ(C16AJ.LIZ(state.LIZ, C16AY.LJ, 47));
                C16AL c16al = this.a;
                if (c16al instanceof C16AL) {
                    c16al.LIZLLL(false, state.LIZ);
                }
                this.e.setTypeface(Typeface.defaultFromStyle(0));
                Context context = this.h;
                if (context instanceof FragmentActivity) {
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                    FragmentActivity fragmentActivity = (FragmentActivity) context;
                    if (commentServiceLLLL.LJJII(fragmentActivity)) {
                        this.e.setTextColor(LIZ(R.color.__res_0x7f060198));
                        this.f.setImageResource(R.color.__res_0x7f060198);
                        this.g.setTextColor(LIZ(R.color.__res_0x7f060198));
                        return;
                    }
                    if (commentServiceLLLL.LJJIJIL(fragmentActivity)) {
                        this.e.setTextColor(LIZ(R.color.__res_0x7f060095));
                        this.f.setImageResource(R.color.__res_0x7f060095);
                        this.g.setTextColor(LIZ(R.color.__res_0x7f060095));
                        ViewGroup viewGroup2 = this.d;
                        if (viewGroup2 == null) {
                            return;
                        }
                        viewGroup2.setBackgroundResource(R.drawable.__res_0x7f084cdc);
                        C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(viewGroup2);
                        c1317904z0LIZ.LIZ(R.color.__res_0x7f06009d);
                        c1317904z0LIZ.LIZJ();
                        return;
                    }
                    this.e.setTextColor(LIZ(R.color.TextReverse3));
                    this.f.setImageResource(R.color.TextReverse3);
                    this.g.setTextColor(LIZ(R.color.TextReverse3));
                    return;
                }
                this.e.setTextColor(LIZ(R.color.TextReverse3));
                this.f.setImageResource(R.color.TextReverse3);
                this.g.setTextColor(LIZ(R.color.TextReverse3));
            }

            {
                Intrinsics.checkNotNullParameter(viewGroup, "origin");
                Intrinsics.checkNotNullParameter(this, "anchor");
                Intrinsics.checkNotNullParameter(c168tLJIJJ, "et");
                this.a = new C16AL(viewGroup);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._3p__res_0x7f0ac0ed);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.b = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.t3t);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                this.c = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.t5__res_0x7f0a8427);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.pzr);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                this.e = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.f_9_res_0x7f0a2ce0);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                this.f = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._3p9_res_0x7f0ac0eb);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                this.g = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                this.h = viewGroup.getContext();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.goods.GoodsAnchor
    /* renamed from: LJJJI */
    public final C168T LJIIZILJ() {
        final C207710169p c207710169pLJJIFFI = LJJIFFI();
        return new C168P(c207710169pLJJIFFI) { // from class: X.168Q
            @Override // X.C168P
            public final JSONObject LJII() throws JSONException {
                JSONObject jSONObjectLJII = super.LJII();
                JSONObject jSONObject = this.LJI.f4252m;
                if (jSONObject != null) {
                    Iterator<String> itKeys = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObjectLJII.put(next, jSONObject.optString(next));
                    }
                }
                return jSONObjectLJII;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c207710169pLJJIFFI);
                Intrinsics.checkNotNullParameter(c207710169pLJJIFFI, "vm");
            }

            @Override // X.C168P, X.C168T
            public final void LIZJ(InterfaceC207680168l it) {
                Intrinsics.checkNotNullParameter(it, "it");
                JSONObject jSONObject = this.LJI.c;
                if (jSONObject != null) {
                    Iterator<String> itKeys = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        it.put(next, jSONObject.optString(next));
                    }
                }
                JSONObject jSONObject2 = this.LJI.f4252m;
                if (jSONObject2 != null) {
                    Iterator<String> itKeys2 = jSONObject2.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        it.put(next2, jSONObject2.optString(next2));
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIIZ() {
        LJJJJ("product_anchor_comment");
        C207688168t c207688168t = new C207688168t("life_comment_entrance_click");
        c207688168t.LIZLLL();
        c207688168t.LJI(LJJIFFI().d, "aweme");
        c207688168t.LJI(LJJIFFI().e, "event_type");
        c207688168t.LJI(LJJIFFI().b, "request_id");
        c207688168t.LJFF(new C1354850lFg(this.D, LJJIFFI().d, LJJIFFI().e));
        c207688168t.LIZLLL = new InterfaceC207693168y() { // from class: X.168S
            @Override // X.InterfaceC207693168y
            public final void LIZ(InterfaceC207680168l interfaceC207680168l) {
                String str;
                C168T c168tLJIJJ = this.LIZ.LJIJJ();
                Intrinsics.checkNotNull(interfaceC207680168l);
                c168tLJIJJ.LIZJ(interfaceC207680168l);
                if (this.LIZ.G.e.e) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                interfaceC207680168l.put("tag_show", str);
            }
        };
        c207688168t.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIJ() {
        LJJJJI("product_anchor_comment");
        C207688168t c207688168t = new C207688168t("life_comment_entrance_show");
        c207688168t.LJI(LJJIFFI().d, "aweme");
        c207688168t.LJI(LJJIFFI().e, "event_type");
        c207688168t.LJI(LJJIFFI().b, "request_id");
        c207688168t.LJFF(new C1354850lFg(this.D, LJJIFFI().d, LJJIFFI().e));
        c207688168t.LIZLLL = new InterfaceC207693168y() { // from class: X.168R
            @Override // X.InterfaceC207693168y
            public final void LIZ(InterfaceC207680168l interfaceC207680168l) {
                C168T c168tLJIJJ = this.LIZ.LJIJJ();
                Intrinsics.checkNotNull(interfaceC207680168l);
                c168tLJIJJ.LIZJ(interfaceC207680168l);
            }
        };
        c207688168t.LIZJ();
        FeedAdsLocalLifeMobServiceImpl.LJ().LIZJ(LJJIFFI().d);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b8  */
    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r16) {
        /*
            r15 = this;
            r0 = r16
            super.onClick(r0)
            X.16B1 r0 = r15.LJJIFFI()
            X.169m r0 = (X.C207707169m) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r8 = r0.d
            X.16B1 r0 = r15.LJJIFFI()
            X.169p r0 = (X.C207710169p) r0
            com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment r0 = r0.l
            r12 = 0
            if (r0 == 0) goto Lc8
            com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsCommentAnchorTags r0 = r0.getTradeGoodsCommentAnchorTags()
            if (r0 == 0) goto Lc8
            com.ss.android.ugc.aweme.poi.model.CommentEntryStruct r5 = r0.getCommentEntry()
            if (r5 == 0) goto Lc8
            r4 = 1
            kotlin.Pair[] r2 = new kotlin.Pair[r4]
            X.16B1 r0 = r15.LJJIFFI()
            X.169m r0 = (X.C207707169m) r0
            java.lang.String r1 = r0.Yk1()
            java.lang.String r0 = "enter_source"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r3 = 0
            r2[r3] = r0
            java.util.Map r11 = kotlin.collections.MapsKt.mutableMapOf(r2)
            java.lang.String r0 = "product_anchor_comment"
            r15.LJJJIL(r0, r11)
            com.ss.android.ugc.aweme.poi.service.IPoiService r6 = com.ss.android.ugc.aweme.poi.PoiServiceImpl.LLJJJJLIIL()
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r15.c
            java.lang.String r2 = "life_extra_info"
            if (r0 == 0) goto L69
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJ()
            if (r0 == 0) goto L69
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r0.logExtra
            if (r0 == 0) goto L69
            java.lang.Object r0 = r0.get(r2)
            if (r0 == 0) goto L69
            kotlin.Pair[] r1 = new kotlin.Pair[r4]
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
            r1[r3] = r0
            java.util.Map r12 = kotlin.collections.MapsKt.mutableMapOf(r1)
        L69:
            java.lang.String r0 = r15.LJJ()
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L83
            if (r12 != 0) goto L7a
            java.util.LinkedHashMap r12 = new java.util.LinkedHashMap
            r12.<init>()
        L7a:
            java.lang.String r1 = r15.LJJ()
            java.lang.String r0 = "from_user_id"
            r12.put(r0, r1)
        L83:
            if (r6 == 0) goto Lb8
            java.lang.String r7 = r5.getSchemaUrl()
            java.lang.String r1 = r15.b
            if (r1 != 0) goto Lc6
            java.lang.String r9 = ""
        L8f:
            java.lang.String r0 = "scan"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La7
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r15.c
            if (r0 == 0) goto La7
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJ()
            if (r0 == 0) goto La7
            java.lang.String r10 = r0.getEnterMethodValue()
            if (r10 != 0) goto La9
        La7:
            java.lang.String r10 = "click_comment"
        La9:
            r13 = 0
            java.lang.Boolean r14 = java.lang.Boolean.FALSE
            android.net.Uri r0 = r6.LJJLJ(r7, r8, r9, r10, r11, r12, r13, r14)
            if (r0 == 0) goto Lb8
            java.lang.String r1 = r0.toString()
            if (r1 != 0) goto Lbc
        Lb8:
            java.lang.String r1 = r5.getSchemaUrl()
        Lbc:
            android.app.Activity r0 = r15.D
            com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r0, r1)
            r0.open()
            return
        Lc6:
            r9 = r1
            goto L8f
        Lc8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.goods.flavor.GoodsCommentAnchor.onClick(android.view.View):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodsCommentAnchor(ViewGroup parent, Activity activity, String eventType) {
        super(parent, activity, eventType);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.G = new C207712169r(parent, this, LJJIFFI(), LJIJJ());
    }
}
