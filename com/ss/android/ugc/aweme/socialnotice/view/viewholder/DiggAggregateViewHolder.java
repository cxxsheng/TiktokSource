package com.ss.android.ugc.aweme.socialnotice.view.viewholder;

import X.C1070670drK;
import X.C1070690drM;
import X.C1070840drb;
import X.C19448610wD;
import X.C21629519e6;
import X.C2242951Cjq;
import X.C2243141Ck9;
import X.C399600Fet;
import X.C967070bAE;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.RelationUserNameBlock;
import com.ss.android.ugc.aweme.socialnotice.expriment.NotificationDetailAdaptLargeFontExp;
import com.ss.android.ugc.aweme.socialnotice.expriment.SocialNoticeDetailUseCustomRoute;
import com.ss.android.ugc.aweme.socialnotice.view.transmit.general.RouteType;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.android.ugc.aweme.views.MentionTextView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes44.dex */
public final class DiggAggregateViewHolder extends RecyclerView.ViewHolder {
    public final User a;
    public final String b;
    public final String c;
    public final Long d;
    public final AvatarImageWithVerify e;
    public final DmtTextView f;
    public final MentionTextView g;
    public final int h;
    public final float i;
    public final DmtTextView j;
    public final FrameLayout k;
    public final RemoteImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final View f12728m;
    public final ImageView n;
    public final FrameLayout o;
    public final View p;
    public final String q;
    public RelationUserNameBlock r;

    public final void k2() {
        if (this.a != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "like_detail_page");
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_head");
            eventMapBuilderNewBuilder.appendParam("to_user_id", this.a.getUid());
            eventMapBuilderNewBuilder.appendParam("relation_tag", this.a.getFollowStatus());
            eventMapBuilderNewBuilder.appendParam("account_type", "like");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.view.viewholder.DiggAggregateViewHolder", "com.ss.android.ugc.aweme.socialnotice.view.viewholder.DiggAggregateViewHolder", "openProfile", "()V", "0");
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.itemView.getContext(), "aweme://user/profile/");
            smartRouteBuildRoute.withParam("uid", this.a.getUid());
            smartRouteBuildRoute.withParam("enter_from", "like_detail_page");
            smartRouteBuildRoute.open();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x02e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(X.C399600Fet r14) {
        /*
            Method dump skipped, instructions count: 739
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.view.viewholder.DiggAggregateViewHolder.h2(X.0Fet):void");
    }

    public final void j2(Aweme aweme, String str) {
        String uid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "like_detail_page");
        eventMapBuilderNewBuilder.appendParam("account_type", "like");
        User user = this.a;
        String aid = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("from_user_id", uid);
        if (aweme != null) {
            aid = aweme.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("from_item_id", aid);
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("reggregate_like_message", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.view.viewholder.DiggAggregateViewHolder", "com.ss.android.ugc.aweme.socialnotice.view.viewholder.DiggAggregateViewHolder", "logClickOrShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    public final void i2(C399600Fet c399600Fet, RouteType routeType) {
        SmartRoute smartRouteBuildRoute;
        boolean zIsStory;
        String uid;
        String aid;
        AwemeStatus status;
        j2(c399600Fet.LIZ(), "click");
        Aweme awemeLIZ = c399600Fet.LIZ();
        boolean z = true;
        if (awemeLIZ != null && (status = awemeLIZ.getStatus()) != null && status.isDelete()) {
            DmtToast.makeNeutralToast(this.itemView.getContext(), R.string.__res_0x7f110ad7).show();
            return;
        }
        if (C21629519e6.LJJIJL(c399600Fet.LIZ())) {
            HashMap map = new HashMap();
            map.put("account_type", "like");
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1070690drM c1070690drMLIZ = C1070840drb.LIZ(context);
            C1070670drK c1070670drK = new C1070670drK();
            c1070670drK.LIZ = "message";
            c1070670drK.LIZLLL.putAll(map);
            Aweme awemeLIZ2 = c399600Fet.LIZ();
            if (awemeLIZ2 == null || (aid = awemeLIZ2.getAid()) == null) {
                aid = "";
            }
            c1070690drMLIZ.LIZ(c1070670drK.LIZ(aid));
            c1070690drMLIZ.LIZ.open();
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("account_type", "like");
        String aid2 = null;
        if (((Boolean) SocialNoticeDetailUseCustomRoute.LIZ.getValue()).booleanValue()) {
            smartRouteBuildRoute = C2243141Ck9.LIZ("aweme://aweme/detail/", this.itemView.getContext(), null);
            smartRouteBuildRoute.withParam("notice_id", this.c);
            smartRouteBuildRoute.withParam("notice_biz_id", this.d);
        } else {
            smartRouteBuildRoute = SmartRouter.buildRoute(this.itemView.getContext(), "aweme://aweme/detail/");
        }
        Aweme awemeLIZ3 = c399600Fet.LIZ();
        if (awemeLIZ3 != null) {
            aid2 = awemeLIZ3.getAid();
        }
        smartRouteBuildRoute.withParam("id", aid2);
        smartRouteBuildRoute.withParam("refer", "message");
        SmartRoute smartRoute = smartRouteBuildRoute;
        smartRoute.withParam("feed_param_log_extra", JsonParseUtils.LIZLLL(map2));
        Aweme awemeLIZ4 = c399600Fet.LIZ();
        if (awemeLIZ4 != null) {
            zIsStory = awemeLIZ4.isStory();
        } else {
            zIsStory = false;
        }
        smartRoute.withParam("is_story", zIsStory);
        if (!C967070bAE.LIZ(41) || routeType != RouteType.COVER) {
            z = false;
        }
        boolean zLJJIJ = MomentService.INSTANCE.LJJIJ(c399600Fet.LIZ());
        if (!z && !zLJJIJ) {
            ArrayList<String> arrayList = new ArrayList<>();
            User user = this.a;
            if (user != null && (uid = user.getUid()) != null) {
                arrayList.add(uid);
            }
            smartRouteBuildRoute.withParam("comment_list_tab", 2);
            smartRouteBuildRoute.withParamStringList("user_id_list", arrayList);
        }
        smartRouteBuildRoute.open();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiggAggregateViewHolder(View itemView, User user, String str, String str2, Long l) {
        ViewGroup.LayoutParams layoutParams;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = user;
        this.b = str;
        this.c = str2;
        this.d = l;
        this.h = 12;
        this.q = "在线";
        AvatarImageWithVerify avatarImageWithVerify = (AvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_avatar);
        this.e = avatarImageWithVerify;
        MentionTextView mentionTextView = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sdw);
        this.g = mentionTextView;
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2jt_res_0x7f0ab995);
        this.j = dmtTextView;
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sd6);
        this.k = frameLayout;
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sev);
        this.l = remoteImageView;
        DmtTextView dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.seb);
        this.f = dmtTextView2;
        this.f12728m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sef);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nuw);
        this.n = imageView;
        FrameLayout frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nux);
        this.o = frameLayout2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sds);
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0i2_res_0x7f0aacd2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sd0);
        this.i = UIUtils.getScreenWidth(itemView.getContext()) - MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(itemView.getContext(), 182.0f));
        C2242951Cjq.LIZIZ(remoteImageView);
        if (avatarImageWithVerify != null) {
            avatarImageWithVerify.LJ();
        }
        ViewGroup.LayoutParams layoutParams2 = null;
        if (avatarImageWithVerify != null) {
            layoutParams = avatarImageWithVerify.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = UnitUtils.dp2px(56.0d);
                layoutParams.height = UnitUtils.dp2px(56.0d);
            }
        } else {
            layoutParams = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
            layoutParams2.width = UnitUtils.dp2px(64.0d);
            layoutParams2.height = UnitUtils.dp2px(64.0d);
        }
        if (avatarImageWithVerify != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(avatarImageWithVerify, layoutParams);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
        }
        if (NotificationDetailAdaptLargeFontExp.LIZ()) {
            C19448610wD.LJ(avatarImageWithVerify, 56, 56);
            C19448610wD.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 64, 64);
            C19448610wD.LJ(imageView, 20, 20);
            if (imageView != null) {
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            }
            C19448610wD.LJ(frameLayout2, 26, 26);
            C19448610wD.LIZJ(dmtTextView2, 15);
            C19448610wD.LJ(dmtTextView, -1, 15);
            C19448610wD.LIZJ(dmtTextView, 10);
            C19448610wD.LIZJ(mentionTextView, 14);
            C19448610wD.LJ(frameLayout, -1, 64);
        }
    }
}
