package com.ss.android.ugc.aweme.poi.anchor.poi.flavor;

import X.AnonymousClass1689;
import X.C1029690cnE;
import X.C1354850lFg;
import X.C168N;
import X.C16AX;
import X.C16B1;
import X.C207688168t;
import X.C207707169m;
import X.C207715169u;
import X.C777240UUd;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.locallife.FeedAdsLocalLifeMobServiceImpl;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.poi.anchor.IEvent;
import com.ss.android.ugc.aweme.poi.anchor.poi.PoiAnchor;
import com.ss.android.ugc.aweme.poi.anchor.poi.PoiViewModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiCommentAnchor extends PoiAnchor<C168N, PoiViewModel> {
    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIII(C16AX event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIJIL() {
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIJL() {
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.poi.PoiAnchor
    public final C777240UUd LJJJJJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.poi.PoiAnchor
    public final boolean LJJJJJL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final C16B1 LJJJ() {
        return new PoiViewModel(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final IEvent LJIIZILJ() {
        return new C1029690cnE((PoiViewModel) LJJIFFI());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final AnonymousClass1689 LJJIZ() {
        final ViewGroup viewGroup = this.a;
        final PoiViewModel poiViewModel = (PoiViewModel) LJJIFFI();
        return new AnonymousClass1689<C207715169u>(viewGroup, poiViewModel) { // from class: X.168N
            public final View a;
            public final DmtTextView b;
            public final ImageView c;
            public final RemoteImageView d;
            public final C207719169y e;

            @Override // X.AnonymousClass1689
            public final void reset() {
                this.e.reset();
            }

            /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
            @Override // X.AnonymousClass1689
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(X.AnonymousClass1688 r5) {
                /*
                    r4 = this;
                    X.169u r5 = (X.C207715169u) r5
                    java.lang.String r0 = "state"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    X.169y r0 = r4.e
                    r0.LIZIZ(r5)
                    com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r4.b
                    r0 = 0
                    android.graphics.Typeface r0 = android.graphics.Typeface.defaultFromStyle(r0)
                    r1.setTypeface(r0)
                    android.view.View r0 = r4.a
                    android.content.Context r3 = r0.getContext()
                    boolean r0 = r3 instanceof androidx.fragment.app.FragmentActivity
                    r2 = 2131100049(0x7f060191, float:1.7812468E38)
                    if (r0 == 0) goto Ld2
                    X.07hW r0 = com.ss.android.ugc.aweme.comment.services.CommentService.LIZ
                    r0.getClass()
                    com.ss.android.ugc.aweme.comment.services.CommentService r1 = com.ss.android.ugc.aweme.comment.CommentServiceImpl.LLLL()
                    androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
                    boolean r0 = r1.LJJII(r3)
                    if (r0 == 0) goto L9e
                    com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r4.b
                    android.view.View r0 = r4.a
                    android.content.Context r0 = r0.getContext()
                    r1 = 2131100056(0x7f060198, float:1.7812483E38)
                    int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r0, r1)
                    r2.setTextColor(r0)
                    android.widget.ImageView r0 = r4.c
                    r0.setImageResource(r1)
                L4b:
                    com.ss.android.ugc.aweme.comment.services.CommentService r0 = com.ss.android.ugc.aweme.comment.CommentServiceImpl.LLLL()
                    r1 = 0
                    com.ss.android.ugc.aweme.comment.constants.CommentColorMode r0 = r0.LLIL(r3)
                    if (r0 != 0) goto L58
                    com.ss.android.ugc.aweme.comment.constants.CommentColorMode r0 = com.ss.android.ugc.aweme.comment.constants.CommentColorMode.MODE_LIGHT
                L58:
                    boolean r0 = X.C846410X2e.LIZIZ(r0)
                    if (r0 == 0) goto L8b
                    com.ss.android.ugc.aweme.share.command.UrlStruct r0 = r5.LJIIZILJ
                    if (r0 == 0) goto L9c
                    java.util.List r0 = r0.getUrlListImpl()
                    if (r0 == 0) goto L9c
                    java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r0)
                    java.lang.String r2 = (java.lang.String) r2
                L6e:
                    boolean r0 = android.text.TextUtils.isEmpty(r2)
                    if (r0 == 0) goto L85
                    com.ss.android.ugc.aweme.base.model.UrlModel r0 = r5.LJIIJ
                    if (r0 == 0) goto L84
                    java.util.List r0 = r0.getUrlList()
                    if (r0 == 0) goto L84
                    java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r0)
                    java.lang.String r1 = (java.lang.String) r1
                L84:
                    r2 = r1
                L85:
                    com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r4.d
                    com.ss.android.ugc.aweme.base.FrescoHelper.bindImage(r0, r2)
                    return
                L8b:
                    com.ss.android.ugc.aweme.share.command.UrlStruct r0 = r5.LJIILLIIL
                    if (r0 == 0) goto L9c
                    java.util.List r0 = r0.getUrlListImpl()
                    if (r0 == 0) goto L9c
                    java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r0)
                    java.lang.String r2 = (java.lang.String) r2
                    goto L6e
                L9c:
                    r2 = r1
                    goto L6e
                L9e:
                    boolean r0 = r1.LJJIJIL(r3)
                    if (r0 == 0) goto Lbc
                    com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r4.b
                    android.view.View r0 = r4.a
                    android.content.Context r0 = r0.getContext()
                    r1 = 2131099797(0x7f060095, float:1.7811957E38)
                    int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r0, r1)
                    r2.setTextColor(r0)
                    android.widget.ImageView r0 = r4.c
                    r0.setImageResource(r1)
                    goto L4b
                Lbc:
                    com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r4.b
                    android.view.View r0 = r4.a
                    android.content.Context r0 = r0.getContext()
                    int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r0, r2)
                    r1.setTextColor(r0)
                    android.widget.ImageView r0 = r4.c
                    r0.setImageResource(r2)
                    goto L4b
                Ld2:
                    com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r4.b
                    android.view.View r0 = r4.a
                    android.content.Context r0 = r0.getContext()
                    int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r0, r2)
                    r1.setTextColor(r0)
                    android.widget.ImageView r0 = r4.c
                    r0.setImageResource(r2)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C168N.LIZIZ(X.1688):void");
            }

            {
                Intrinsics.checkNotNullParameter(viewGroup, "origin");
                Intrinsics.checkNotNullParameter(poiViewModel, "vm");
                this.a = viewGroup;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.t_m_res_0x7f0a8525);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.b = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.f_b_res_0x7f0a2ce6);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                this.c = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.m9u);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                this.d = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                this.e = new C207719169y(viewGroup);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.poi.PoiAnchor, com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIIZ() {
        super.LJJIIZ();
        C207688168t c207688168t = new C207688168t("life_comment_entrance_click");
        c207688168t.LJI(LJJIFFI(), "poi_view_model");
        c207688168t.LJFF(new C1354850lFg(this.D, ((C207707169m) LJJIFFI()).d, ((C207707169m) LJJIFFI()).e));
        c207688168t.LJI(LJIJJ(), "poi_event_helper");
        c207688168t.LIZJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.poi.PoiAnchor, com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIJ() {
        C207688168t c207688168t = new C207688168t("life_comment_entrance_show");
        c207688168t.LJI(LJJIFFI(), "poi_view_model");
        c207688168t.LJFF(new C1354850lFg(this.D, ((C207707169m) LJJIFFI()).d, ((C207707169m) LJJIFFI()).e));
        c207688168t.LJI(LJIJJ(), "poi_event_helper");
        c207688168t.LIZJ();
        FeedAdsLocalLifeMobServiceImpl.LJ().LIZJ(((C207707169m) LJJIFFI()).d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiCommentAnchor(ViewGroup parent, Activity activity, String eventType) {
        super(parent, activity, eventType);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
    }
}
