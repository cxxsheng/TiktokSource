package com.ss.android.ugc.aweme.comment.widgets.header;

import X.C1027220cjF;
import X.C1027860ckH;
import X.C1029030cmA;
import X.InterfaceC1028290cky;
import X.InterfaceC1057970dWq;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ECFoodTakeoutHeaderView extends AbsCommentHeaderView {
    public final ViewGroup j;
    public final RemoteImageView k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final DmtTextView f9031m;
    public final View n;
    public AnchorInfo o;
    public C1029030cmA p;

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final int LJIIIIZZ() {
        return R.layout.__res_0x7f0d047c;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final TopBarBusinessType LJIIJ() {
        return TopBarBusinessType.FOOD_TAKEOUT;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LIZIZ() {
        LJJ();
        LJJI();
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LJIJ() {
        LJJ();
        LJJI();
    }

    public final void LJJI() {
        C1027860ckH c1027860ckHLIZ;
        List<String> listLJIIIZ;
        InterfaceC1028290cky foodTakeoutAnchorHelper = C1027220cjF.LIZIZ().getFoodTakeoutAnchorHelper();
        C1027860ckH c1027860ckH = null;
        strJoinToString$default = null;
        String strJoinToString$default = null;
        if (foodTakeoutAnchorHelper != null) {
            c1027860ckHLIZ = foodTakeoutAnchorHelper.LIZ(LIZLLL(), "c88666.d186275", this.j, this.p, "comment_cart_tag", LJII());
        } else {
            c1027860ckHLIZ = null;
        }
        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
        if (c1027860ckHLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            C1029030cmA c1029030cmA = this.p;
            if (c1029030cmA != null && (listLJIIIZ = c1029030cmA.LJIIIZ()) != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listLJIIIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            }
            sb.append(strJoinToString$default);
            sb.append(']');
            c1027860ckHLIZ.LJJIJIIJIL = StringBuilderCache.release(sb);
            c1027860ckH = c1027860ckHLIZ;
        }
        iCommerceServiceLIZIZ.logCommerceEvents("product_entrance_show_withdetail", c1027860ckH);
    }

    public final void LJJ() {
        C1029030cmA c1029030cmA;
        String titleTag;
        String title;
        UrlModel icon;
        String extra;
        this.j.setVisibility(0);
        AnchorInfo eCFoodTakeoutAnchorInfoCache = C1027220cjF.LIZIZ().getECFoodTakeoutAnchorInfoCache(LIZLLL().getAid());
        if (eCFoodTakeoutAnchorInfoCache == null) {
            eCFoodTakeoutAnchorInfoCache = LIZLLL().getAnchorInfo();
        }
        this.o = eCFoodTakeoutAnchorInfoCache;
        UrlModel icon2 = null;
        if (eCFoodTakeoutAnchorInfoCache != null && (extra = eCFoodTakeoutAnchorInfoCache.getExtra()) != null) {
            try {
                c1029030cmA = (C1029030cmA) GsonProtectorUtils.fromJson(new Gson(), extra, new TypeToken<C1029030cmA>() { // from class: X.0cmp
                }.getType());
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.wid.he.ecf10", "biv", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        } else {
            c1029030cmA = null;
        }
        this.p = c1029030cmA;
        DmtTextView dmtTextView = this.l;
        AnchorInfo anchorInfo = this.o;
        if (anchorInfo == null || (titleTag = anchorInfo.getTitleTag()) == null) {
            titleTag = "外卖";
        }
        dmtTextView.setText(titleTag);
        DmtTextView dmtTextView2 = this.f9031m;
        AnchorInfo anchorInfo2 = this.o;
        if (anchorInfo2 == null || (title = anchorInfo2.getTitle()) == null) {
            title = "";
        }
        dmtTextView2.setText(title);
        AnchorInfo anchorInfo3 = this.o;
        if (anchorInfo3 != null && (icon = anchorInfo3.getIcon()) != null) {
            FrescoHelper.LJIIJJI(icon, this.k);
        } else {
            AnchorInfo anchorInfo4 = LIZLLL().getAnchorInfo();
            if (anchorInfo4 != null && anchorInfo4.getIcon() != null) {
                RemoteImageView remoteImageView = this.k;
                AnchorInfo anchorInfo5 = LIZLLL().getAnchorInfo();
                if (anchorInfo5 != null) {
                    icon2 = anchorInfo5.getIcon();
                }
                FrescoHelper.LJIIJJI(icon2, remoteImageView);
            }
        }
        if (this.a instanceof FragmentActivity) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Context context = this.a;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            if (commentServiceLLLL.LJJIJIL((FragmentActivity) context)) {
                this.l.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.ConstTextInverse));
                this.f9031m.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.ConstTextInverse));
                this.n.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f06008e));
            } else {
                this.l.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.TextReverse));
                this.f9031m.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.TextReverse));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final boolean LJIILL(View v) {
        String openUrl;
        Intrinsics.checkNotNullParameter(v, "v");
        InterfaceC1028290cky foodTakeoutAnchorHelper = C1027220cjF.LIZIZ().getFoodTakeoutAnchorHelper();
        C1027860ckH c1027860ckHLIZ = null;
        if (foodTakeoutAnchorHelper != null) {
            Context context = this.a;
            AnchorInfo anchorInfo = this.o;
            if (anchorInfo != null) {
                openUrl = anchorInfo.getOpenUrl();
            } else {
                openUrl = null;
            }
            foodTakeoutAnchorHelper.LIZIZ("c88666.d186275", context, openUrl, LJII(), this.j, "", LIZLLL(), this.p);
        }
        InterfaceC1028290cky foodTakeoutAnchorHelper2 = C1027220cjF.LIZIZ().getFoodTakeoutAnchorHelper();
        if (foodTakeoutAnchorHelper2 != null) {
            c1027860ckHLIZ = foodTakeoutAnchorHelper2.LIZ(LIZLLL(), "c88666.d186275", this.j, this.p, "comment_cart_tag", LJII());
        }
        C1027220cjF.LIZIZ().logCommerceEvents("product_entrance_click", c1027860ckHLIZ);
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECFoodTakeoutHeaderView(Context context, ViewGroup viewGroup, InterfaceC1057970dWq interfaceC1057970dWq) {
        super(context, viewGroup, interfaceC1057970dWq);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = (ViewGroup) LIZJ(R.id.root_layout);
        this.k = (RemoteImageView) LIZJ(R.id.m9u);
        this.l = (DmtTextView) LIZJ(R.id.pzr);
        this.f9031m = (DmtTextView) LIZJ(R.id._3p9_res_0x7f0ac0eb);
        this.n = LIZJ(R.id.f_9_res_0x7f0a2ce0);
    }
}
