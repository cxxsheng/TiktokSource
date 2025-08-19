package com.ss.android.ugc.aweme.im.face2face.group.ui;

import X.C08CP;
import X.C08IW;
import X.C0XNL;
import X.C1224550hrW;
import X.C1235960i9v;
import X.C1361030lPe;
import X.C1381780lx7;
import X.C1382170lxk;
import X.C1734970v8m;
import X.C1735060v8v;
import X.C1737590vD0;
import X.C556160Lkp;
import X.C965510b7i;
import X.InterfaceC1382090lxc;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.face2face.group.model.EnterF2fParams;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.face2face.group.api.Face2FaceUser;
import com.ss.android.ugc.aweme.im.face2face.group.model.F2fLightInteractionsViewModel;
import com.ss.android.ugc.aweme.im.face2face.group.setting.F2fShowLightInteractionSettings;
import com.ss.android.ugc.aweme.im.face2face.group.tools.Face2FaceFollowUserBlock;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.service.ILightInteractionService;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignManager;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.SocialCampaignServiceObj;
import com.ss.android.ugc.aweme.promotion.api.campaign.util.SocialCampaignExpressParam;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.widget.RoundCornerFrameLayout;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public final class F2fNearbyUserItemView extends RoundCornerFrameLayout implements Observer<FollowStatus>, InterfaceC1382090lxc {
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public boolean j;
    public Function1<? super Face2FaceUser, Unit> k;
    public Face2FaceUser l;

    /* renamed from: m, reason: collision with root package name */
    public String f10583m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final C1361030lPe q;
    public final Lazy r;

    public final Function1<Face2FaceUser, Unit> getOnUserClick() {
        return this.k;
    }

    private final FragmentActivity getActivity() {
        return (FragmentActivity) this.n.getValue();
    }

    private final View getAvatarView() {
        return (View) this.e.getValue();
    }

    private final View getBgRootView() {
        return (View) this.d.getValue();
    }

    private final String getEnterFrom() {
        if (this.j) {
            return "group_chat";
        }
        return "face_to_face";
    }

    private final Face2FaceFollowUserBlock getFollowUserBlock() {
        return (Face2FaceFollowUserBlock) this.r.getValue();
    }

    private final AvatarImageView getIvAvatar() {
        return (AvatarImageView) this.f.getValue();
    }

    private final C08IW getMobViewModel() {
        return (C08IW) this.o.getValue();
    }

    private final C1235960i9v getNoticeViewModel() {
        return (C1235960i9v) this.p.getValue();
    }

    private final View getRootContainer() {
        return (View) this.c.getValue();
    }

    private final TextView getTvDesc() {
        return (TextView) this.h.getValue();
    }

    private final TextView getTvName() {
        return (TextView) this.g.getValue();
    }

    public final Face2FaceViewHolderFollowBtn getBtnFollow() {
        return (Face2FaceViewHolderFollowBtn) this.i.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1361030lPe c1361030lPe = this.q;
        if (c1361030lPe != null) {
            c1361030lPe.LIZ();
        }
        C556160Lkp.LIZ.LIZIZ(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new ALambdaS913S0100000_29(this, 367)), this);
    }

    @Override // X.InterfaceC1382090lxc
    public final boolean LIZ() {
        F2fLightInteractionsViewModel f2fLightInteractionsViewModel;
        String str;
        User user;
        EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ;
        FragmentActivity activity = getActivity();
        if ((activity instanceof FragmentActivity) && activity != null) {
            f2fLightInteractionsViewModel = (F2fLightInteractionsViewModel) ViewModelProviders.of(activity).get(F2fLightInteractionsViewModel.class);
        } else {
            f2fLightInteractionsViewModel = null;
        }
        if (f2fLightInteractionsViewModel == null || !((Boolean) F2fShowLightInteractionSettings.LIZ.getValue()).booleanValue() || f2fLightInteractionsViewModel.a.getValue() == null) {
            return false;
        }
        if (!this.j) {
            str = "face_to_face";
        } else {
            str = "create_cell";
        }
        FragmentActivity activity2 = getActivity();
        Face2FaceUser face2FaceUser = this.l;
        if (face2FaceUser != null) {
            user = face2FaceUser.getUser();
        } else {
            user = null;
        }
        Face2FaceViewHolderFollowBtn btnFollow = getBtnFollow();
        AvatarImageView ivAvatar = getIvAvatar();
        if (activity2 != null && user != null && (entryLightInteractionConfLJIIIIZZ = IMProxy.get().getInteractionService().LJIIIIZZ("face_to_face", null)) != null) {
            ALog.i("f2f_log", "face_to_face trigger lightInteraction");
            ILightInteractionService interactionService = IMProxy.get().getInteractionService();
            C1735060v8v c1735060v8v = new C1735060v8v();
            c1735060v8v.LJFF(entryLightInteractionConfLJIIIIZZ);
            String uid = user.getUid();
            if (uid == null) {
                uid = "";
            }
            c1735060v8v.LJIILIIL(uid);
            c1735060v8v.LJI(new C1734970v8m("face_to_face_button", str, 4));
            c1735060v8v.LIZIZ(new C1737590vD0(btnFollow, ivAvatar));
            c1735060v8v.LJII(new C1382170lxk(true, 2));
            interactionService.LIZJ(c1735060v8v.LIZ());
        }
        return true;
    }

    public final void setInEnterGroup(boolean z) {
        this.j = z;
    }

    public final void setOnUserClick(Function1<? super Face2FaceUser, Unit> function1) {
        this.k = function1;
    }

    @Override // com.ss.android.ugc.aweme.widget.RoundCornerFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.fac1.gr.ui.F2fNearbyUserItemView", "com_ss_android_ugc_aweme_im_face2face_group_ui_F2fNearbyUserItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Resources.NotFoundException {
        User user;
        String userType24hDesc;
        boolean z;
        FollowStatus status = (FollowStatus) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        Face2FaceUser face2FaceUser = this.l;
        if (face2FaceUser != null && (user = face2FaceUser.getUser()) != null && Intrinsics.areEqual(status.getUserId(), user.getUid())) {
            if (status.getFollowStatus() >= 0) {
                user.setFollowStatus(status.getFollowStatus());
            }
            if (status.getFollowerStatus() >= 0) {
                user.setFollowerStatus(status.getFollowerStatus());
            }
            int followStatus = status.getFollowStatus();
            int followerStatus = status.getFollowerStatus();
            Face2FaceUser face2FaceUser2 = this.l;
            String labelText = null;
            if (face2FaceUser2 != null) {
                userType24hDesc = face2FaceUser2.getUserType24hDesc();
            } else {
                userType24hDesc = null;
            }
            Face2FaceUser face2FaceUser3 = this.l;
            if (face2FaceUser3 != null) {
                labelText = face2FaceUser3.getLabelText();
            }
            String strLIZLLL = LIZLLL(followStatus, followerStatus, userType24hDesc, labelText);
            TextView tvDesc = getTvDesc();
            if (tvDesc != null) {
                tvDesc.setText(strLIZLLL);
            }
            TextView tvDesc2 = getTvDesc();
            if (tvDesc2 != null) {
                if (strLIZLLL.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                ViewExtentionKt.LIZIZ(tvDesc2, z);
            }
        }
    }

    public final void LJ(User user) {
        int i;
        int userType;
        boolean z;
        int i2;
        if (user == null || Intrinsics.areEqual(user.getUid(), AccountProxyService.userService().getCurUserId())) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
        eventMapBuilderNewBuilder.appendParam("event_type", "spring_festival");
        eventMapBuilderNewBuilder.appendParam("enter_from", getEnterFrom());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("head_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.face2face.group.ui.F2fNearbyUserItemView", "com.ss.android.ugc.aweme.im.face2face.group.ui.F2fNearbyUserItemView", "onClick", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
        if (this.j) {
            i = 201902;
        } else {
            i = 201903;
        }
        Context context = getContext();
        String uid = user.getUid();
        String secUid = user.getSecUid();
        int followStatus = user.getFollowStatus();
        String enterFrom = getEnterFrom();
        Face2FaceUser face2FaceUser = this.l;
        if (face2FaceUser != null) {
            userType = face2FaceUser.getUserType();
        } else {
            userType = 0;
        }
        String enterFrom2 = getEnterFrom();
        String uid2 = user.getUid();
        if (uid2 != null && !StringsKt__StringsKt.isBlank(uid2)) {
            z = false;
        } else {
            z = true;
        }
        SocialCampaignExpressParam socialCampaignExpressParam = null;
        if (!z && user.getFollowStatus() == 0) {
            SocialCampaignExpressParam socialCampaignExpressParam2 = new SocialCampaignExpressParam("common", "f2f_activity_follow", user.getTaskToken());
            if (socialCampaignExpressParam2.LIZ()) {
                ISocialCampaignManager socialCampaignManager = SocialCampaignServiceObj.INSTANCE.getSocialCampaignManager();
                String json = GsonProtectorUtils.toJson(new Gson(), new C965510b7i("douyidou_activity_finish_show", MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "others_homepage"), TuplesKt.to("finish_type", C1381780lx7.LIZ(user))), "douyidou_activity_finish_click", MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "others_homepage"), TuplesKt.to("finish_type", C1381780lx7.LIZ(user)))));
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                socialCampaignManager.LIZIZ(json);
                socialCampaignExpressParam = socialCampaignExpressParam2;
            }
        }
        if (context != null && !TextUtils.isEmpty(uid)) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//user/profile");
            smartRouteBuildRoute.withParam("enter_from", enterFrom);
            smartRouteBuildRoute.withParam("extra_from_event_enter_from", "others_homepage");
            smartRouteBuildRoute.withParam("uid", uid);
            smartRouteBuildRoute.withParam("sec_user_id", secUid);
            smartRouteBuildRoute.withParam("extra_from_event_type", "spring_festival");
            smartRouteBuildRoute.withParam("extra_previous_page_position", enterFrom2);
            smartRouteBuildRoute.withParam("familiar_shake_toggle", 2);
            smartRouteBuildRoute.withParam("extra_from_pre_relation_from", "in_app");
            smartRouteBuildRoute.withParam("follow_from_type_pre", i);
            if (socialCampaignExpressParam != null) {
                C1224550hrW.LIZ(smartRouteBuildRoute, socialCampaignExpressParam);
            }
            smartRouteBuildRoute.open();
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("event_type", "spring_festival");
            eventMapBuilderNewBuilder2.appendParam("enter_from", enterFrom);
            eventMapBuilderNewBuilder2.appendParam("to_user_id", uid);
            if (userType == 2) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            eventMapBuilderNewBuilder2.appendParam("dou_history", i2);
            eventMapBuilderNewBuilder2.appendParam("relation_tag", followStatus);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.im.face2face.group.tools.Face2Face", "com.ss.android.ugc.aweme.im.face2face.group.tools.Face2Face", "goUserHomePage", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IILjava/lang/String;Lcom/ss/android/ugc/aweme/promotion/api/campaign/util/SocialCampaignExpressParam;)V", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2fNearbyUserItemView(Context context, EnterF2fParams enterF2fParams) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 416));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 412));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 411));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 415));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 418));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 417));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 413));
        this.f10583m = "";
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 410));
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS835S0100000_4(context, 331));
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS858S0100000_27(context, 157));
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 414));
        View.inflate(context, R.layout.__res_0x7f0d131a, this);
        if (enterF2fParams != null && enterF2fParams.isUiForHLG()) {
            getBgRootView().setBackgroundResource(R.drawable.__res_0x7f0820fa);
            getTvName().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
            getTvDesc().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse3));
            getBtnFollow().setFollowedTextColorResIdInject(R.color.__res_0x7f060bb2);
            getBtnFollow().setClickedBgResIdInject(R.drawable.__res_0x7f0820cd);
        }
        ViewExtensionFunctionsKt.onDebounceClick(500L, this, new ALambdaS913S0100000_29(this, 366));
        this.q = new C1361030lPe(getBgRootView(), getAvatarView(), getTvName(), getTvDesc(), enterF2fParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.ss.android.ugc.aweme.im.face2face.group.api.Face2FaceUser r20, int r21) {
        /*
            Method dump skipped, instructions count: 1134
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.face2face.group.ui.F2fNearbyUserItemView.LIZJ(com.ss.android.ugc.aweme.im.face2face.group.api.Face2FaceUser, int):void");
    }

    public final String LIZLLL(int i, int i2, String str, String str2) throws Resources.NotFoundException {
        if (i == 2) {
            String string = getResources().getString(R.string.__res_0x7f1133ca);
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (i2 == 1) {
            String string2 = getResources().getString(R.string.__res_0x7f1133cb);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        if (str2 != null && str2.length() != 0 && !this.j) {
            Intrinsics.checkNotNull(str2);
            return str2;
        }
        if (!TextUtils.isEmpty(str) && !this.j) {
            Intrinsics.checkNotNull(str);
            return str;
        }
        if (!this.j) {
            String string3 = getResources().getString(R.string.__res_0x7f1133ab);
            Intrinsics.checkNotNull(string3);
            return string3;
        }
        return "";
    }
}
