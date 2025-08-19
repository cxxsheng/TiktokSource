package com.ss.android.ugc.aweme.header;

import X.C05YV;
import X.C1354850lFg;
import X.C193I;
import X.C207682168n;
import X.C207688168t;
import X.InterfaceC1057970dWq;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.locallife.FeedAdsLocalLifeMobServiceImpl;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.CommentPoiHeaderMinorLayout;
import com.ss.android.ugc.aweme.comment.ui.CommentPoiHeaderPrimaryLayout;
import com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView;
import com.ss.android.ugc.aweme.comment.widgets.header.TopBarBusinessType;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.header.PoiTradeGoodsCommentAnchor;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.anchor.AnchorType;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorContentStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsCommentAnchorTags;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeCommentAnchorSuffix;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class PoiTradeGoodsCommentAnchor extends AbsCommentHeaderView {
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10342m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public int r;
    public Drawable s;

    /* renamed from: t, reason: collision with root package name */
    public String f10343t;
    public PoiTradeGoodsLifeComment u;

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final int LJIIIIZZ() {
        return R.layout.__res_0x7f0d1f24;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final TopBarBusinessType LJIIJ() {
        return TopBarBusinessType.POI_TRADE;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LJIJ() {
        super.LJIJ();
        LJJIII();
    }

    public final CommentPoiHeaderMinorLayout LJJ() {
        return (CommentPoiHeaderMinorLayout) this.p.getValue();
    }

    public final DmtTextView LJJI() {
        return (DmtTextView) this.f10342m.getValue();
    }

    public final DmtTextView LJJIFFI() {
        return (DmtTextView) this.o.getValue();
    }

    public final DmtTextView LJJII() {
        return (DmtTextView) this.l.getValue();
    }

    public final void LJJIII() {
        Activity activity;
        C207688168t c207688168t = new C207688168t("life_comment_entrance_show");
        Aweme awemeLIZLLL = LIZLLL();
        String strLJII = LJII();
        Context context = this.a;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        c207688168t.LJFF(new C1354850lFg(activity, awemeLIZLLL, strLJII));
        c207688168t.LJFF(new C207682168n(LIZLLL(), LJII(), AnchorType.Goods, this.u, null, null, null, null, 1008));
        c207688168t.LIZJ();
        FeedAdsLocalLifeMobServiceImpl.LJ().LIZJ(LIZLLL());
        if (C193I.LJIIJ(LIZLLL(), LJII())) {
            LJJIIJ("anchor_ad_entrance_show");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LIZIZ() {
        Activity activity;
        PoiTradeGoodsCommentAnchorTags tradeGoodsCommentAnchorTags;
        String title;
        PoiTradeGoodsCommentAnchorTags tradeGoodsCommentAnchorTags2;
        PoiTradeGoodsLifeCommentAnchorSuffix tradeGoodsCommentAnchorSuffix;
        String content;
        String titleTag;
        FragmentActivity fragmentActivity;
        GradientDrawable gradientDrawable;
        GradientDrawable gradientDrawable2;
        GradientDrawable gradientDrawable3;
        GradientDrawable gradientDrawable4;
        GradientDrawable gradientDrawable5;
        GradientDrawable gradientDrawable6;
        AnchorInfo anchorInfo;
        UrlModel icon;
        IPoiService iPoiServiceLLJJJJLIIL;
        String extra;
        AnchorInfo anchorInfo2;
        int i = 0;
        AbsCommentHeaderView.LJIJI(this.j.getValue(), this.k.getValue(), LJJII(), LJJI(), this.n.getValue(), LJJIFFI(), LJJ());
        List<PoiAnchorContentStruct> minorTags = null;
        try {
            Aweme awemeLIZLLL = LIZLLL();
            if (awemeLIZLLL != null && (anchorInfo2 = awemeLIZLLL.getAnchorInfo()) != null) {
                extra = anchorInfo2.getExtra();
            } else {
                extra = null;
            }
            this.u = (PoiTradeGoodsLifeComment) GsonUtil.fromJson(extra, PoiTradeGoodsLifeComment.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.he.poi22", "dis1v", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (this.u == null) {
            return;
        }
        Context context = this.a;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        ViewGroup viewGroup = this.b;
        if (viewGroup != null && activity != null && (iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL()) != null) {
            iPoiServiceLLJJJJLIIL.LJIJJLI("life_comment_goods_anchor", viewGroup, activity, LIZLLL(), LJII());
        }
        AbsCommentHeaderView.LJIJJLI(this.j.getValue(), this.k.getValue(), LJJI());
        Aweme awemeLIZLLL2 = LIZLLL();
        if (awemeLIZLLL2 != null && (anchorInfo = awemeLIZLLL2.getAnchorInfo()) != null && (icon = anchorInfo.getIcon()) != null) {
            FrescoHelper.LJIIJJI(icon, (RemoteImageView) this.k.getValue());
        } else {
            FrescoHelper.bindDrawableResource((SimpleDraweeView) this.k.getValue(), R.drawable.__res_0x7f08085e);
        }
        Context context2 = this.a;
        if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
            CommentService.LIZ.getClass();
            boolean zLJJII = CommentServiceImpl.LLLL().LJJII(fragmentActivity);
            int i2 = R.drawable.__res_0x7f08084c;
            if (zLJJII) {
                LJJII().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.TextPrimary));
                Drawable background = ((View) this.n.getValue()).getBackground();
                if ((background instanceof GradientDrawable) && (gradientDrawable6 = (GradientDrawable) background) != null) {
                    gradientDrawable6.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f0600f3));
                }
                LJJI().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.TextPrimary));
                LJJIFFI().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.TextReverse2));
                Drawable background2 = LJJIFFI().getBackground();
                if ((background2 instanceof GradientDrawable) && (gradientDrawable5 = (GradientDrawable) background2) != null) {
                    gradientDrawable5.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f060040));
                }
                this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f060198);
                Context context3 = this.a;
                if (!TiktokSkinHelper.isNightMode()) {
                    i2 = R.drawable.__res_0x7f08084d;
                }
                this.s = ContextCompat.getDrawable(context3, i2);
            } else if (CommentServiceImpl.LLLL().LJJIJIL(fragmentActivity)) {
                LJJII().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.ConstTextInverse));
                Drawable background3 = ((View) this.n.getValue()).getBackground();
                if ((background3 instanceof GradientDrawable) && (gradientDrawable4 = (GradientDrawable) background3) != null) {
                    gradientDrawable4.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f06008e));
                }
                LJJI().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.ConstTextInverse));
                LJJIFFI().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f060097));
                Drawable background4 = LJJIFFI().getBackground();
                if ((background4 instanceof GradientDrawable) && (gradientDrawable3 = (GradientDrawable) background4) != null) {
                    gradientDrawable3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f060080));
                }
                this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f060097);
                this.s = ContextCompat.getDrawable(this.a, R.drawable.__res_0x7f08084c);
            } else {
                LJJII().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.TextReverse));
                Drawable background5 = ((View) this.n.getValue()).getBackground();
                if ((background5 instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) background5) != null) {
                    gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f0601ed));
                }
                LJJI().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.TextReverse));
                LJJIFFI().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.TextReverse2));
                Drawable background6 = LJJIFFI().getBackground();
                if ((background6 instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background6) != null) {
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.BGInputReverse));
                }
                this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.TextReverse3);
                this.s = ContextCompat.getDrawable(this.a, R.drawable.__res_0x7f08084d);
            }
        }
        if (LJIIL()) {
            ((CommentPoiHeaderPrimaryLayout) this.q.getValue()).e = false;
            AnchorInfo anchorInfo3 = LIZLLL().getAnchorInfo();
            if (anchorInfo3 != null && (titleTag = anchorInfo3.getTitleTag()) != null && StringUtilsKt.isNonNullOrEmpty(titleTag)) {
                AbsCommentHeaderView.LJIJJLI(LJJII(), this.n.getValue());
                LJJII().setText(titleTag);
            }
            PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = this.u;
            if (poiTradeGoodsLifeComment != null && (tradeGoodsCommentAnchorTags2 = poiTradeGoodsLifeComment.getTradeGoodsCommentAnchorTags()) != null && (tradeGoodsCommentAnchorSuffix = tradeGoodsCommentAnchorTags2.getTradeGoodsCommentAnchorSuffix()) != null && (content = tradeGoodsCommentAnchorSuffix.getContent()) != null && LoaderUtil.INSTANCE.isNotNullOrEmpty(content)) {
                LJJIFFI().setVisibility(0);
                LJJIFFI().setText(content);
            } else {
                LJJIFFI().setVisibility(8);
            }
            LJJI().setTag(1);
            AnchorInfo anchorInfo4 = LIZLLL().getAnchorInfo();
            if (anchorInfo4 != null) {
                title = anchorInfo4.getTitle();
            } else {
                title = null;
            }
            this.f10343t = title;
            final CommentPoiHeaderPrimaryLayout commentPoiHeaderPrimaryLayout = (CommentPoiHeaderPrimaryLayout) this.q.getValue();
            TimonTransmit.android_view_View_post(commentPoiHeaderPrimaryLayout, new Runnable() { // from class: X.168H
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CommentPoiHeaderPrimaryLayout commentPoiHeaderPrimaryLayout2 = commentPoiHeaderPrimaryLayout;
                    PoiTradeGoodsCommentAnchor poiTradeGoodsCommentAnchor = this;
                    commentPoiHeaderPrimaryLayout2.LIZ(poiTradeGoodsCommentAnchor.f10343t, poiTradeGoodsCommentAnchor.LJJI().getTextSize());
                }
            });
        }
        PoiTradeGoodsLifeComment poiTradeGoodsLifeComment2 = this.u;
        if (poiTradeGoodsLifeComment2 != null && (tradeGoodsCommentAnchorTags = poiTradeGoodsLifeComment2.getTradeGoodsCommentAnchorTags()) != null) {
            minorTags = tradeGoodsCommentAnchorTags.getMinorTags();
        }
        LJJ().LIZ();
        if (minorTags != null) {
            AbsCommentHeaderView.LJIJJLI(LJJ());
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : minorTags) {
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                linkedHashMap.put(Integer.valueOf(i), Integer.valueOf(((PoiAnchorContentStruct) obj).getPriority()));
                i = i3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(LJJ());
            for (PoiAnchorContentStruct poiAnchorContentStruct : minorTags) {
                if (poiAnchorContentStruct.getType() == PoiAnchorContentType.GuideArrow.getValue()) {
                    Drawable drawable = this.s;
                    if (drawable != null) {
                        CommentPoiHeaderMinorLayout commentPoiHeaderMinorLayoutLJJ = LJJ();
                        C05YV c05yv = C05YV.LIZ;
                        Context context4 = this.a;
                        c05yv.getClass();
                        commentPoiHeaderMinorLayoutLJJ.addView(C05YV.LIZ(context4, drawable));
                    }
                } else {
                    String content2 = poiAnchorContentStruct.getContent();
                    if (content2 != null && (!StringsKt__StringsKt.isBlank(content2))) {
                        CommentPoiHeaderMinorLayout commentPoiHeaderMinorLayoutLJJ2 = LJJ();
                        C05YV c05yv2 = C05YV.LIZ;
                        Context context5 = this.a;
                        int i4 = this.r;
                        c05yv2.getClass();
                        commentPoiHeaderMinorLayoutLJJ2.addView(C05YV.LIZIZ(i4, context5, content2));
                    }
                }
            }
            final CommentPoiHeaderMinorLayout commentPoiHeaderMinorLayoutLJJ3 = LJJ();
            TimonTransmit.android_view_View_post(commentPoiHeaderMinorLayoutLJJ3, new Runnable() { // from class: X.168K
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    commentPoiHeaderMinorLayoutLJJ3.setChildGoneByPriority(linkedHashMap);
                }
            });
        }
        LJJIII();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ(java.lang.String r8) {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZLLL()
            if (r0 == 0) goto Lf5
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Lf5
            java.lang.Long r0 = r0.getCreativeId()
            if (r0 == 0) goto Lf5
            r0.longValue()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZLLL()
            java.lang.String r6 = "anchor_type"
            java.lang.String r5 = ""
            if (r0 == 0) goto Lfd
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto Lfd
            java.lang.String r1 = r0.getLogExtra()
            if (r1 == 0) goto Lfd
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L38
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L38
            java.lang.String r4 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r0, r6)     // Catch: java.lang.Throwable -> L38
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L38
            goto L4b
        L38:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.he.poi22"
            java.lang.String r2 = "senadm"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r4)
        L4b:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
            if (r0 == 0) goto Lfb
            r4 = r5
        L52:
            com.ss.android.ugc.aweme.commercialize.log.IAdLogService r2 = com.ss.android.ugc.aweme.commercialize.log.AdLogService.LJI()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZLLL()
            r3 = 0
            if (r0 == 0) goto Lf8
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
        L61:
            java.lang.String r0 = "anchor"
            X.12Zc r2 = r2.LJ(r0, r1, r8, r3)
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = r7.LJII()
            r2.LIZJ(r0, r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZLLL()
            if (r0 == 0) goto L7c
            java.lang.String r1 = r0.getAuthorUid()
            if (r1 != 0) goto L7d
        L7c:
            r1 = r5
        L7d:
            java.lang.String r0 = "author_id"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZLLL()
            if (r0 == 0) goto L94
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto L94
            java.lang.String r1 = r0.getId()
            if (r1 != 0) goto L95
        L94:
            r1 = r5
        L95:
            java.lang.String r0 = "anchor_id"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZLLL()
            if (r0 == 0) goto La7
            java.lang.String r0 = r0.getGroupId()
            if (r0 == 0) goto La7
            r5 = r0
        La7:
            java.lang.String r0 = "group_id"
            r2.LIZJ(r5, r0)
            r2.LIZJ(r4, r6)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZLLL()
            if (r0 == 0) goto Lf6
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Lf6
            int r0 = r0.getStock_type()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        Lc3:
            java.lang.String r0 = "stock_type"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZLLL()
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Ldc
            com.ss.android.ugc.aweme.commercialize.model.AdEventData r0 = r0.getAdEventData()
            if (r0 == 0) goto Ldc
            java.lang.String r3 = r0.getHardtosoft()
        Ldc:
            java.lang.String r0 = "hardtosoft"
            r2.LIZJ(r3, r0)
            r0 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "cardcomment"
            r2.LIZJ(r1, r0)
            java.lang.String r1 = "refer"
            java.lang.String r0 = "feed_anchor_ad"
            r2.LIZLLL(r0, r1)
            r2.LJIIIZ()
        Lf5:
            return
        Lf6:
            r1 = r3
            goto Lc3
        Lf8:
            r1 = r3
            goto L61
        Lfb:
            if (r4 != 0) goto L52
        Lfd:
            r4 = r5
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.header.PoiTradeGoodsCommentAnchor.LJJIIJ(java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0100  */
    /* JADX WARN: Type inference failed for: r1v113, types: [T, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r1v117, types: [T, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r1v120, types: [T, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r3v38, types: [T, java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILL(android.view.View r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1175
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.header.PoiTradeGoodsCommentAnchor.LJIILL(android.view.View):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiTradeGoodsCommentAnchor(Context context, ViewGroup viewGroup, InterfaceC1057970dWq interfaceC1057970dWq) {
        super(context, viewGroup, interfaceC1057970dWq);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 274));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 273));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 280));
        this.f10342m = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 277));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 275));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 279));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 276));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 278));
        AFLambdaS399S0000000_41.get$arr$(33);
    }
}
