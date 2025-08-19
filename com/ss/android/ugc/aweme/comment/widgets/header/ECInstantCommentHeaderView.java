package com.ss.android.ugc.aweme.comment.widgets.header;

import X.C1027220cjF;
import X.C1027860ckH;
import X.C1029030cmA;
import X.InterfaceC1057970dWq;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.abtest.ECInstantCommentBuryingOptAB;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.ugc.aweme.AnchorIconInfo;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS80S0100100_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class ECInstantCommentHeaderView extends AbsCommentHeaderView {
    public final ViewGroup j;
    public final RemoteImageView k;
    public final DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final DuxTextView f9032m;
    public final DuxTextView n;
    public final DuxTextView o;
    public final DuxTextView p;
    public final View q;
    public final View r;
    public C1029030cmA s;

    /* renamed from: t, reason: collision with root package name */
    public AnchorInfo f9033t;

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final int LJIIIIZZ() {
        return R.layout.__res_0x7f0d047d;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final TopBarBusinessType LJIIJ() {
        return TopBarBusinessType.INSTANT;
    }

    public final Map<String, Object> LJJI() {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(LJFF());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        return btmSDK.createReportParams("c88666.d18172", pageFinderVia);
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LJIJ() {
        String extra;
        AnchorInfo anchorInfo = this.f9033t;
        C1029030cmA c1029030cmA = null;
        if (anchorInfo != null && (extra = anchorInfo.getExtra()) != null) {
            try {
                c1029030cmA = (C1029030cmA) GsonProtectorUtils.fromJson(new Gson(), extra, new TypeToken<C1029030cmA>() { // from class: X.0cmr
                }.getType());
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.wid.he.eci1", "reop", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
        this.s = c1029030cmA;
        LJJIFFI();
        LJJII();
        LJJ();
        super.LJIJ();
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LIZIZ() {
        GradientDrawable gradientDrawable;
        GradientDrawable gradientDrawable2;
        LJJ();
        if (this.a instanceof FragmentActivity) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Context context = this.a;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            if (commentServiceLLLL.LJJIJIL((FragmentActivity) context)) {
                this.l.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.ConstTextInverse));
                this.f9032m.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.ConstTextInverse));
                this.n.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f060400));
                Drawable background = this.n.getBackground();
                if ((background instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) background) != null) {
                    gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f0603fe));
                }
                this.o.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f060096));
                this.p.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f060096));
                this.r.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f06008e));
                this.q.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f06008e));
            } else {
                this.l.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.TextReverse));
                this.f9032m.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.TextReverse));
                this.o.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.TextReverse3));
                this.p.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.TextReverse3));
                this.n.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f0603ff));
                Drawable background2 = this.n.getBackground();
                if ((background2 instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background2) != null) {
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f0603fd));
                }
            }
        }
        LJJIFFI();
        LJJII();
    }

    public final void LJJIFFI() {
        String aid;
        String authorUid;
        Integer numValueOf;
        String strLJ;
        String strLJIIIIZZ;
        String requestId;
        String strLJFF;
        if (!((Boolean) ECInstantCommentBuryingOptAB.LIZ.getValue()).booleanValue()) {
            return;
        }
        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
        C1027860ckH c1027860ckH = new C1027860ckH();
        c1027860ckH.LJ = LJII();
        Aweme awemeLIZLLL = LIZLLL();
        Long lLJI = null;
        if (awemeLIZLLL != null) {
            aid = awemeLIZLLL.getAid();
        } else {
            aid = null;
        }
        c1027860ckH.LJFF = aid;
        Aweme awemeLIZLLL2 = LIZLLL();
        if (awemeLIZLLL2 != null) {
            authorUid = awemeLIZLLL2.getAuthorUid();
        } else {
            authorUid = null;
        }
        c1027860ckH.LJI = authorUid;
        Aweme awemeLIZLLL3 = LIZLLL();
        if (awemeLIZLLL3 != null) {
            numValueOf = Integer.valueOf(awemeLIZLLL3.getFollowStatus());
        } else {
            numValueOf = null;
        }
        c1027860ckH.LJIILLIIL = numValueOf;
        c1027860ckH.LJLILLLLZI = LJJI();
        C1029030cmA c1029030cmA = this.s;
        if (c1029030cmA != null) {
            strLJ = c1029030cmA.LJ();
        } else {
            strLJ = null;
        }
        c1027860ckH.LJJII = strLJ;
        C1029030cmA c1029030cmA2 = this.s;
        if (c1029030cmA2 != null) {
            strLJIIIIZZ = c1029030cmA2.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        c1027860ckH.LJLIL = strLJIIIIZZ;
        c1027860ckH.LJJJJIZL = 13057;
        Aweme awemeLIZLLL4 = LIZLLL();
        if (awemeLIZLLL4 != null) {
            requestId = awemeLIZLLL4.getRequestId();
        } else {
            requestId = null;
        }
        c1027860ckH.LJJLIIIJ = requestId;
        c1027860ckH.LJJIIJ = "comment_cart_tag";
        C1029030cmA c1029030cmA3 = this.s;
        if (c1029030cmA3 != null) {
            strLJFF = c1029030cmA3.LJFF();
        } else {
            strLJFF = null;
        }
        c1027860ckH.LJIIJJI = strLJFF;
        C1029030cmA c1029030cmA4 = this.s;
        if (c1029030cmA4 != null) {
            lLJI = c1029030cmA4.LJI();
        }
        c1027860ckH.LJIIL = lLJI;
        iCommerceServiceLIZIZ.logCommerceEvents("product_entrance_show", c1027860ckH);
    }

    public final void LJJII() {
        String aid;
        String authorUid;
        Integer numValueOf;
        String strLJ;
        String strLJIIIIZZ;
        Integer type;
        String strLJFF;
        Long lLJI;
        String strJoinToString$default;
        List<String> listLJIIIZ;
        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
        C1027860ckH c1027860ckH = new C1027860ckH();
        c1027860ckH.LJ = LJII();
        Aweme awemeLIZLLL = LIZLLL();
        String requestId = null;
        if (awemeLIZLLL != null) {
            aid = awemeLIZLLL.getAid();
        } else {
            aid = null;
        }
        c1027860ckH.LJFF = aid;
        Aweme awemeLIZLLL2 = LIZLLL();
        if (awemeLIZLLL2 != null) {
            authorUid = awemeLIZLLL2.getAuthorUid();
        } else {
            authorUid = null;
        }
        c1027860ckH.LJI = authorUid;
        Aweme awemeLIZLLL3 = LIZLLL();
        if (awemeLIZLLL3 != null) {
            numValueOf = Integer.valueOf(awemeLIZLLL3.getFollowStatus());
        } else {
            numValueOf = null;
        }
        c1027860ckH.LJIILLIIL = numValueOf;
        c1027860ckH.LJLILLLLZI = LJJI();
        C1029030cmA c1029030cmA = this.s;
        if (c1029030cmA != null) {
            strLJ = c1029030cmA.LJ();
        } else {
            strLJ = null;
        }
        c1027860ckH.LJJII = strLJ;
        C1029030cmA c1029030cmA2 = this.s;
        if (c1029030cmA2 != null) {
            strLJIIIIZZ = c1029030cmA2.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        c1027860ckH.LJLIL = strLJIIIIZZ;
        AnchorInfo anchorInfo = this.f9033t;
        if (anchorInfo != null) {
            type = anchorInfo.getType();
        } else {
            type = null;
        }
        c1027860ckH.LJJJJIZL = type;
        C1029030cmA c1029030cmA3 = this.s;
        if (c1029030cmA3 != null) {
            strLJFF = c1029030cmA3.LJFF();
        } else {
            strLJFF = null;
        }
        c1027860ckH.LJIIJJI = strLJFF;
        c1027860ckH.LJJIIJ = "comment_cart_tag";
        C1029030cmA c1029030cmA4 = this.s;
        if (c1029030cmA4 != null) {
            lLJI = c1029030cmA4.LJI();
        } else {
            lLJI = null;
        }
        c1027860ckH.LJIIL = lLJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        C1029030cmA c1029030cmA5 = this.s;
        if (c1029030cmA5 != null && (listLJIIIZ = c1029030cmA5.LJIIIZ()) != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listLJIIIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        sb.append(strJoinToString$default);
        sb.append(']');
        c1027860ckH.LJJIJIIJIL = StringBuilderCache.release(sb);
        Aweme awemeLIZLLL4 = LIZLLL();
        if (awemeLIZLLL4 != null) {
            requestId = awemeLIZLLL4.getRequestId();
        }
        c1027860ckH.LJJLIIIJ = requestId;
        iCommerceServiceLIZIZ.logCommerceEvents("product_entrance_show_withdetail", c1027860ckH);
    }

    public final void LJJ() {
        String aid;
        UrlModel icon;
        String titleTag;
        String title;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        String str;
        String subDesc;
        AnchorInfo anchorInfo;
        UrlModel icon2;
        AnchorInfo anchorInfo2;
        C1029030cmA c1029030cmA;
        String strLIZIZ;
        String str2;
        List<String> listLJIIIZ;
        List<String> listLJIIIZ2;
        List<String> listLJIIIZ3;
        String extra;
        String str3;
        this.j.setVisibility(0);
        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
        Aweme awemeLIZLLL = LIZLLL();
        String str4 = null;
        if (awemeLIZLLL != null) {
            aid = awemeLIZLLL.getAid();
        } else {
            aid = null;
        }
        AnchorInfo instantAnchorInfoCache = iCommerceServiceLIZIZ.getInstantAnchorInfoCache(aid);
        if (instantAnchorInfoCache == null) {
            Aweme awemeLIZLLL2 = LIZLLL();
            if (awemeLIZLLL2 != null) {
                instantAnchorInfoCache = awemeLIZLLL2.getAnchorInfo();
            } else {
                instantAnchorInfoCache = null;
            }
        }
        this.f9033t = instantAnchorInfoCache;
        if (instantAnchorInfoCache != null) {
            icon = instantAnchorInfoCache.getIcon();
        } else {
            icon = null;
        }
        AnchorInfo anchorInfo3 = this.f9033t;
        String str5 = "小时达";
        if (anchorInfo3 == null || (titleTag = anchorInfo3.getTitleTag()) == null) {
            titleTag = "小时达";
        }
        AnchorInfo anchorInfo4 = this.f9033t;
        if (anchorInfo4 != null) {
            title = anchorInfo4.getTitle();
        } else {
            title = null;
        }
        HashSet<String> instantCommonAnchorAIdCache = C1027220cjF.LIZIZ().getInstantCommonAnchorAIdCache();
        CommonAnchorStruct commonAnchorStruct = LIZLLL().commonAnchor;
        if (commonAnchorStruct != null) {
            commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo;
        } else {
            commonAnchorBasicInfoStruct = null;
        }
        if (CollectionsKt___CollectionsKt.contains(instantCommonAnchorAIdCache, LIZLLL().getAid()) && commonAnchorBasicInfoStruct != null) {
            AnchorIconInfo anchorIconInfo = commonAnchorBasicInfoStruct.icon;
            if (anchorIconInfo != null) {
                icon = anchorIconInfo.iconUrl;
            } else {
                icon = null;
            }
            AnchorTextInfo anchorTextInfo = commonAnchorBasicInfoStruct.title;
            if (anchorTextInfo != null && (str3 = anchorTextInfo.content) != null) {
                str5 = str3;
            }
            AnchorTextInfo anchorTextInfo2 = commonAnchorBasicInfoStruct.desc;
            if (anchorTextInfo2 != null) {
                title = anchorTextInfo2.content;
            } else {
                title = null;
            }
            AnchorTextInfo anchorTextInfo3 = commonAnchorBasicInfoStruct.suffix;
            if (anchorTextInfo3 != null) {
                str = anchorTextInfo3.content;
            } else {
                str = null;
            }
            AnchorInfo anchorInfo5 = this.f9033t;
            if (anchorInfo5 == null || (subDesc = anchorInfo5.getSubDesc()) == null) {
                AnchorTextInfo anchorTextInfo4 = commonAnchorBasicInfoStruct.subDesc;
                if (anchorTextInfo4 != null) {
                    subDesc = anchorTextInfo4.content;
                } else {
                    subDesc = null;
                }
            }
            titleTag = str5;
        } else {
            str = null;
            subDesc = null;
        }
        if (icon != null) {
            FrescoHelper.LJIIJJI(icon, this.k);
        } else {
            Aweme awemeLIZLLL3 = LIZLLL();
            if (awemeLIZLLL3 != null && (anchorInfo = awemeLIZLLL3.getAnchorInfo()) != null && anchorInfo.getIcon() != null) {
                RemoteImageView remoteImageView = this.k;
                Aweme awemeLIZLLL4 = LIZLLL();
                if (awemeLIZLLL4 != null && (anchorInfo2 = awemeLIZLLL4.getAnchorInfo()) != null) {
                    icon2 = anchorInfo2.getIcon();
                } else {
                    icon2 = null;
                }
                FrescoHelper.LJIIJJI(icon2, remoteImageView);
            } else {
                this.k.setImageResource(R.drawable.__res_0x7f080832);
            }
        }
        AnchorInfo anchorInfo6 = this.f9033t;
        if (anchorInfo6 != null && (extra = anchorInfo6.getExtra()) != null) {
            try {
                c1029030cmA = (C1029030cmA) GsonProtectorUtils.fromJson(new Gson(), extra, new TypeToken<C1029030cmA>() { // from class: X.0cmq
                }.getType());
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.wid.he.eci1", "biv", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        } else {
            c1029030cmA = null;
        }
        this.s = c1029030cmA;
        this.l.setText(titleTag);
        this.f9032m.setText(title);
        if (AwemeRawAdExtensions.LJIIZILJ(str)) {
            this.n.setVisibility(0);
            this.n.setText(str);
        } else {
            this.n.setVisibility(8);
        }
        this.q.setVisibility(0);
        if (subDesc != null && IMExtensionsKt.isNonNullOrEmpty(subDesc)) {
            this.o.setText(subDesc);
            this.o.setVisibility(0);
            this.p.setVisibility(8);
            this.r.setVisibility(8);
            return;
        }
        C1029030cmA c1029030cmA2 = this.s;
        if (c1029030cmA2 == null || (listLJIIIZ3 = c1029030cmA2.LJIIIZ()) == null || (strLIZIZ = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIIZ3)) == null) {
            C1029030cmA c1029030cmA3 = this.s;
            if (c1029030cmA3 != null) {
                strLIZIZ = c1029030cmA3.LIZIZ();
            } else {
                strLIZIZ = null;
            }
        }
        if (IMExtensionsKt.isNonNullOrEmpty(strLIZIZ)) {
            this.o.setText(strLIZIZ);
            this.o.setVisibility(0);
        } else {
            this.o.setVisibility(8);
            this.r.setVisibility(8);
        }
        C1029030cmA c1029030cmA4 = this.s;
        if (c1029030cmA4 != null && (listLJIIIZ2 = c1029030cmA4.LJIIIZ()) != null) {
            str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIIZ2, 1);
        } else {
            str2 = null;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(str2)) {
            DuxTextView duxTextView = this.p;
            C1029030cmA c1029030cmA5 = this.s;
            if (c1029030cmA5 != null && (listLJIIIZ = c1029030cmA5.LJIIIZ()) != null) {
                str4 = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIIZ, 1);
            }
            duxTextView.setText(str4);
            this.p.setVisibility(0);
            this.r.setVisibility(0);
            return;
        }
        this.p.setVisibility(8);
        this.r.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final boolean LJIILL(View v) throws JSONException {
        String aid;
        String authorUid;
        Integer numValueOf;
        String strLJ;
        String strLJIIIIZZ;
        Integer type;
        String requestId;
        String strLJFF;
        Long lLJI;
        String openUrl;
        String aid2;
        String requestId2;
        String authorUid2;
        int adType;
        String strLJ2;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Long creativeId;
        Intrinsics.checkNotNullParameter(v, "v");
        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
        C1027860ckH c1027860ckH = new C1027860ckH();
        c1027860ckH.LJ = LJII();
        Aweme awemeLIZLLL = LIZLLL();
        String strLJIIIIZZ2 = null;
        if (awemeLIZLLL != null) {
            aid = awemeLIZLLL.getAid();
        } else {
            aid = null;
        }
        c1027860ckH.LJFF = aid;
        Aweme awemeLIZLLL2 = LIZLLL();
        if (awemeLIZLLL2 != null) {
            authorUid = awemeLIZLLL2.getAuthorUid();
        } else {
            authorUid = null;
        }
        c1027860ckH.LJI = authorUid;
        Aweme awemeLIZLLL3 = LIZLLL();
        if (awemeLIZLLL3 != null) {
            numValueOf = Integer.valueOf(awemeLIZLLL3.getFollowStatus());
        } else {
            numValueOf = null;
        }
        c1027860ckH.LJIILLIIL = numValueOf;
        c1027860ckH.LJLILLLLZI = LJJI();
        C1029030cmA c1029030cmA = this.s;
        if (c1029030cmA != null) {
            strLJ = c1029030cmA.LJ();
        } else {
            strLJ = null;
        }
        c1027860ckH.LJJII = strLJ;
        C1029030cmA c1029030cmA2 = this.s;
        if (c1029030cmA2 != null) {
            strLJIIIIZZ = c1029030cmA2.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        c1027860ckH.LJLIL = strLJIIIIZZ;
        AnchorInfo anchorInfo = this.f9033t;
        if (anchorInfo != null) {
            type = anchorInfo.getType();
        } else {
            type = null;
        }
        c1027860ckH.LJJJJIZL = type;
        Aweme awemeLIZLLL4 = LIZLLL();
        if (awemeLIZLLL4 != null) {
            requestId = awemeLIZLLL4.getRequestId();
        } else {
            requestId = null;
        }
        c1027860ckH.LJJLIIIJ = requestId;
        c1027860ckH.LJJIIJ = "comment_cart_tag";
        C1029030cmA c1029030cmA3 = this.s;
        if (c1029030cmA3 != null) {
            strLJFF = c1029030cmA3.LJFF();
        } else {
            strLJFF = null;
        }
        c1027860ckH.LJIIJJI = strLJFF;
        C1029030cmA c1029030cmA4 = this.s;
        if (c1029030cmA4 != null) {
            lLJI = c1029030cmA4.LJI();
        } else {
            lLJI = null;
        }
        c1027860ckH.LJIIL = lLJI;
        iCommerceServiceLIZIZ.logCommerceEvents("product_entrance_click", c1027860ckH);
        AnchorInfo anchorInfo2 = this.f9033t;
        if (anchorInfo2 != null && (openUrl = anchorInfo2.getOpenUrl()) != null) {
            Uri.Builder builderBuildUpon = Uri.parse(openUrl).buildUpon();
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(LJFF());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("c88666.d18172", pageFinderVia, null);
            if (strCreateJumpSourceBtmToken != null) {
                builderBuildUpon.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                Aweme awemeLIZLLL5 = LIZLLL();
                if (awemeLIZLLL5 != null) {
                    aid2 = awemeLIZLLL5.getAid();
                } else {
                    aid2 = null;
                }
                jSONObject.put("group_id", aid2);
                Aweme awemeLIZLLL6 = LIZLLL();
                if (awemeLIZLLL6 != null) {
                    requestId2 = awemeLIZLLL6.getRequestId();
                } else {
                    requestId2 = null;
                }
                jSONObject.put("request_id", requestId2);
                Aweme awemeLIZLLL7 = LIZLLL();
                if (awemeLIZLLL7 != null) {
                    authorUid2 = awemeLIZLLL7.getAuthorUid();
                } else {
                    authorUid2 = null;
                }
                jSONObject.put("author_id", authorUid2);
                Aweme awemeLIZLLL8 = LIZLLL();
                if (awemeLIZLLL8 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL8)) != null && (creativeId = awemeRawAdLIZIZ2.getCreativeId()) != null) {
                    new ALambdaS80S0100100_24(jSONObject, creativeId.longValue(), 0);
                }
                Aweme awemeLIZLLL9 = LIZLLL();
                if (awemeLIZLLL9 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL9)) != null) {
                    adType = awemeRawAdLIZIZ.getAdType();
                } else {
                    adType = 0;
                }
                jSONObject.put("ad_type", String.valueOf(adType));
                C1029030cmA c1029030cmA5 = this.s;
                if (c1029030cmA5 != null) {
                    strLJ2 = c1029030cmA5.LJ();
                } else {
                    strLJ2 = null;
                }
                jSONObject.put("product_id", strLJ2);
                C1029030cmA c1029030cmA6 = this.s;
                if (c1029030cmA6 != null) {
                    strLJIIIIZZ2 = c1029030cmA6.LJIIIIZZ();
                }
                jSONObject.put("sub_product_id", strLJIIIIZZ2);
                jSONObject.put("chnid", LJII());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.wid.he.eci1", "oitcl", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("video_guide_instant", jSONObject);
                jSONObject2.put("enter_from_merge", LJII());
                jSONObject2.put("enter_method", "comment_cart_tag");
                jSONObject2.put("content_type", UGCMonitor.TYPE_VIDEO);
                jSONObject2.put("action_type", "click");
                jSONObject2.put("entrance_location", "video_anchor_store");
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com4.wid.he.eci1", "oitcl", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e2);
            }
            builderBuildUpon.appendQueryParameter("cart_pass_through", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            SmartRouter.buildRoute(this.a, builderBuildUpon.build().toString()).open();
            return true;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECInstantCommentHeaderView(Context context, ViewGroup viewGroup, InterfaceC1057970dWq interfaceC1057970dWq) {
        super(context, viewGroup, interfaceC1057970dWq);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = (ViewGroup) LIZJ(R.id.g0j);
        this.k = (RemoteImageView) LIZJ(R.id.g05);
        this.l = (DuxTextView) LIZJ(R.id.g_v_res_0x7f0a333c);
        this.f9032m = (DuxTextView) LIZJ(R.id.e0z);
        this.n = (DuxTextView) LIZJ(R.id.g_u_res_0x7f0a333b);
        this.o = (DuxTextView) LIZJ(R.id.gq8);
        this.p = (DuxTextView) LIZJ(R.id.gq9);
        this.q = LIZJ(R.id.f_9_res_0x7f0a2ce0);
        this.r = LIZJ(R.id.f_0);
    }
}
