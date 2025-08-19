package com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget;

import X.C08CP;
import X.C0XNL;
import X.C104L;
import X.C1735140v93;
import X.C19315810an;
import X.C19321010bd;
import X.C19321110be;
import X.C19321610bj;
import X.C19322710bu;
import X.C19322910bw;
import X.C19323410c1;
import X.C19325210cJ;
import X.C19345410fZ;
import X.C19362110iG;
import X.C19363210iR;
import X.C19391710n2;
import X.C19440110uq;
import X.C19442610vF;
import X.C2264311DdC;
import X.C556160Lkp;
import X.InterfaceC19320710ba;
import X.InterfaceC19343410fF;
import Y.AObjectS175S0100000_38;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.follow.RecommendScene;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.security.IMSendMessageLinkUtils;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationActionConfig;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget.RelationActionLayout;
import com.ss.android.ugc.aweme.recuser.core.logic.RecommendUserHelper;
import com.ss.android.ugc.aweme.recuserbiz.experiment.RecommendUserFollowUserButtonTextSettings;
import com.ss.android.ugc.aweme.recuserdialog.RecommendUserActiveHelper;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class RelationActionLayout extends LinearLayout {
    public static final Map<Object, Integer> r = new LinkedHashMap();
    public static final int s = UnitUtils.dp2px(12.0d);

    /* renamed from: t, reason: collision with root package name */
    public static final int f11954t = UnitUtils.dp2px(24.0d);
    public C19322910bw a;
    public RelationActionConfig b;
    public RelationItemViewMobParams c;
    public Object d;
    public final FollowUserButton e;
    public final AppCompatImageView f;
    public User g;
    public int h;
    public boolean i;
    public final AObjectS175S0100000_38 j;
    public Function1<? super User, Unit> k;
    public final C104L l;

    /* renamed from: m, reason: collision with root package name */
    public final C19321010bd f11955m;
    public final Lazy n;
    public final Lazy o;
    public C19362110iG p;
    public Boolean q;

    public final Function1<User, Unit> getRemoveAction() {
        return this.k;
    }

    public final C19362110iG getSnackBarInfo() {
        return this.p;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    private final C19322710bu getFollowRequestController() {
        return (C19322710bu) this.o.getValue();
    }

    private final C19442610vF getUserFollowBlock() {
        return (C19442610vF) this.n.getValue();
    }

    private final String getLoggerContext() {
        String uid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uid: ");
        User user = this.g;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        return StringBuilderCache.release(sb);
    }

    private final int getMUnFollowLayoutWidth() {
        RelationActionConfig relationActionConfig = this.b;
        if (!relationActionConfig.LIZJ) {
            return relationActionConfig.LJIIIIZZ;
        }
        return relationActionConfig.LJIIIIZZ + s + f11954t;
    }

    public final boolean LJFF() {
        C19442610vF userFollowBlock = getUserFollowBlock();
        if (!TextUtils.equals(userFollowBlock.f3966t, "follow_by_click") && !TextUtils.isEmpty(userFollowBlock.f3966t)) {
            return false;
        }
        return true;
    }

    public final void LJIIIZ() {
        int iIntValue;
        int mUnFollowLayoutWidth = getMUnFollowLayoutWidth();
        Integer num = this.b.LJIIIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        ViewExtensionFunctionsKt.updateLayoutSize(mUnFollowLayoutWidth, iIntValue, this);
    }

    public final View getAvatarView() {
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Object parent = getParent();
        if (!(parent instanceof View) || (view = (View) parent) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_t_res_0x7f0a5f91)) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.avatar);
    }

    public final RecommendScene getRecommendScene() {
        int i = this.c.LJJ;
        if (i != 0) {
            if (i != 1 && i != 15) {
                if (i != 16 && i != 28) {
                    if (i != 200) {
                        if (i != 32) {
                            if (i != 33) {
                                return RecommendScene.VERTICAL;
                            }
                        }
                    } else {
                        return null;
                    }
                }
                return RecommendScene.BIG_CARD;
            }
            return RecommendScene.HORIZONTAL;
        }
        return null;
    }

    public final boolean LJ() {
        final C19322710bu followRequestController = getFollowRequestController();
        followRequestController.LIZIZ = new ALambdaS922S0100000_38(this, 829);
        final User user = this.g;
        if (user == null) {
            return false;
        }
        if (user.getRelationClientStruct().getRecommendUserCellType() == 1 && C19315810an.LJIIJJI(user) && !C19315810an.LJIIJ(user)) {
            RecommendUserActiveHelper.LIZLLL("consumeApproveClick sendRequest");
            followRequestController.LIZJ.LJJ(new InterfaceC19343410fF() { // from class: X.10bp
                @Override // X.InterfaceC19343410fF
                public final void de0() {
                    String uid;
                    RecommendUserActiveHelper.LIZLLL("consumeApproveClick actionSuccess");
                    C19322710bu c19322710bu = followRequestController;
                    User user2 = user;
                    c19322710bu.getClass();
                    if (user2 != null) {
                        user2.setFollowerReqStatus(0);
                        user2.setFollowerStatus(1);
                        if (user2.getFollowStatus() == 1) {
                            user2.setFollowStatus(2);
                        }
                        FollowStatus followStatus = new FollowStatus();
                        followStatus.setUserId(user2.getUid());
                        followStatus.setSecUserId(user2.getSecUid());
                        followStatus.setFollowStatus(user2.getFollowStatus());
                        followStatus.setFollowerStatus(user2.getFollowerStatus());
                        followStatus.setFollowReqStatus(user2.getFollowerReqStatus());
                        IUserService iUserService = C556160Lkp.LIZ;
                        iUserService.LJJII(followStatus);
                        IMUser iMUserConvert = IMProxy.get().getContactService().convert(user2);
                        if (iMUserConvert != null) {
                            IMProxy.get().getContactService().LJJJLL(iMUserConvert);
                        }
                        User curUser = AccountProxyService.userService().getCurUser();
                        String uid2 = user2.getUid();
                        String str = "";
                        if (uid2 == null) {
                            uid2 = "";
                        }
                        if (curUser != null && (uid = curUser.getUid()) != null) {
                            str = uid;
                        }
                        iUserService.LJJIIJZLJL(new C1383900m0X(uid2, str, 1));
                        Function1<? super User, Unit> function1 = c19322710bu.LIZIZ;
                        if (function1 != null) {
                            function1.invoke(user2);
                        }
                    }
                }

                @Override // X.InterfaceC19343410fF
                public final void J60(Exception exc) {
                    ApiException apiException;
                    RecommendUserActiveHelper.LIZLLL("consumeApproveClick actionFail");
                    C19322710bu c19322710bu = followRequestController;
                    User user2 = user;
                    c19322710bu.getClass();
                    C819590Vyk.LJFF(AppContextManager.INSTANCE.getApplicationContext(), exc, R.string.__res_0x7f110b41);
                    if ((exc instanceof ApiServerException) && (apiException = (ApiException) exc) != null && apiException.getErrorCode() == 3078) {
                        user2.setFollowerReqStatus(0);
                    }
                }
            });
            followRequestController.LIZJ.sendRequest(2, user.getUid(), 2);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", followRequestController.LIZ);
            eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_approve", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bizlogic.follow.autoback.RecommendFollowRequestController", "com.ss.android.ugc.aweme.bizlogic.follow.autoback.RecommendFollowRequestController", "consumeApproveClick", "(Lcom/ss/android/ugc/aweme/profile/model/User;)Z", "0");
            return true;
        }
        RecommendUserActiveHelper.LIZLLL("consumeApproveClick not requested");
        return false;
    }

    public final void LJI() {
        C19362110iG c19362110iG;
        String uid;
        User user = this.g;
        if (user == null) {
            return;
        }
        Function1<Integer, Unit> function1 = this.a.LJIIL;
        if (function1 != null) {
            function1.invoke(2);
        }
        try {
            Object systemService = getContext().getSystemService("vibrator");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
            ((Vibrator) systemService).vibrate(25L);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.it.v.ver5.w.rel28", "vib", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("RelationActionLayout", e.getStackTrace().toString());
        }
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            DuxToast.showText(getContext(), R.string.network_unavailable);
            return;
        }
        int followStatus = 0;
        String str = "";
        if (!C19315810an.LJFF(user)) {
            C556160Lkp.LIZ.LJIJJLI(user);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.c.LIZ);
            User user2 = this.g;
            if (user2 != null && (uid = user2.getUid()) != null) {
                str = uid;
            }
            eventMapBuilderNewBuilder.appendParam("to_user_id", str);
            User user3 = this.g;
            if (user3 != null) {
                followStatus = user3.getFollowStatus();
            }
            eventMapBuilderNewBuilder.appendParam("relation_tag", followStatus);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("remove_follow_card_notification", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget.RelationActionLayout", "com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget.RelationActionLayout", "onDislikeClick", "(Landroid/view/View;)V", "0");
            return;
        }
        if (this.b.LIZLLL && (c19362110iG = this.p) != null) {
            c19362110iG.LJFF = new ALambdaS563S0200000_38(this, user, 100);
            C19362110iG c19362110iG2 = this.p;
            if (c19362110iG2 != null) {
                c19362110iG2.LIZJ = new C19440110uq(user.isSecret() ? 1 : 0, user.getFollowStatus(), "follow_card_delete_toast", this.c.LIZ, user.getUid(), (String) null);
            }
            C2264311DdC.LIZIZ.LJII(this.p).LIZ();
            return;
        }
        String stringValue = SettingsManager.getInstance().getStringValue("user_recommend_list_dislike_toast", "将不会再为你推荐该用户");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        if (user.getRelationClientStruct().getRecommendUserCellType() == 1) {
            Function1<? super User, Unit> function12 = this.k;
            if (function12 != null) {
                function12.invoke(user);
            }
            C19322710bu followRequestController = getFollowRequestController();
            followRequestController.getClass();
            if (user.getRelationClientStruct().getRecommendUserCellType() == 1 && C19315810an.LJIIJJI(user) && !C19315810an.LJIIJ(user)) {
                followRequestController.LIZJ.LJJ(new InterfaceC19343410fF() { // from class: X.10bl
                    @Override // X.InterfaceC19343410fF
                    public final void de0() {
                        RecommendUserActiveHelper.LIZLLL("refuseFollow actionSuccess");
                    }

                    @Override // X.InterfaceC19343410fF
                    public final void J60(Exception exc) {
                        RecommendUserActiveHelper.LIZLLL("refuseFollow actionFail");
                    }
                });
                RecommendUserActiveHelper.LIZLLL("refuseFollow sendRequest");
                followRequestController.LIZJ.sendRequest(2, user.getUid(), 1);
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", followRequestController.LIZ);
                eventMapBuilderNewBuilder2.appendParam("to_user_id", user.getUid());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_refuse", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.bizlogic.follow.autoback.RecommendFollowRequestController", "com.ss.android.ugc.aweme.bizlogic.follow.autoback.RecommendFollowRequestController", "refuseFollow", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
                return;
            }
            RecommendUserActiveHelper.LIZLLL("refuseFollow not requested");
            return;
        }
        if (user.getRelationClientStruct().getRecommendUserCellType() == 2) {
            Function1<? super User, Unit> function13 = this.k;
            if (function13 != null) {
                function13.invoke(user);
            }
            RelationItemViewMobParams mobParams = this.c;
            Intrinsics.checkNotNullParameter(mobParams, "mobParams");
            EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder3.appendParam("enter_from", mobParams.LIZ);
            String uid2 = user.getUid();
            if (uid2 != null) {
                str = uid2;
            }
            eventMapBuilderNewBuilder3.appendParam("to_user_id", str);
            eventMapBuilderNewBuilder3.appendParam("cell_type", "message_fans");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("unfollow_card_notify_cell_delete", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.recuser.core.logic.RecommendUserHelper", "com.ss.android.ugc.aweme.recuser.core.logic.RecommendUserHelper", "mobRecommendCellFriendsRemove", "(Lcom/ss/android/ugc/aweme/profile/model/User;Lcom/ss/android/ugc/aweme/recuser/config/RelationItemViewMobParams;)V", "0");
            return;
        }
        DuxToast.showText(getContext(), stringValue);
        LIZIZ(user);
    }

    public final void setRemoveAction(Function1<? super User, Unit> function1) {
        this.k = function1;
    }

    public final void setSnackBarInfo(C19362110iG c19362110iG) {
        this.p = c19362110iG;
    }

    public final void LIZIZ(User user) {
        if (C19325210cJ.LIZ(null, this.c)) {
            RecommendUserHelper.LJII(user, this.c, this.h);
        }
        C19363210iR c19363210iR = C19363210iR.LIZIZ;
        String uid = user.getUid();
        if (uid == null) {
            uid = "";
        }
        c19363210iR.LIZJ(new C19345410fZ(uid, user.getSecUid(), (String) null, (String) null, 28));
        C556160Lkp.LIZ.LJIJJLI(user);
    }

    public final void LJII(boolean z) {
        final boolean z2;
        if (!z && this.b.LIZJ) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!Intrinsics.areEqual(this.q, Boolean.valueOf(z2))) {
            this.b.getClass();
            this.q = Boolean.valueOf(z2);
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.10bg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view;
                    Object parent = this.a.getParent();
                    if ((parent instanceof View) && (view = (View) parent) != null) {
                        Rect rect = new Rect();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(this.a, rect);
                        if (z2) {
                            FollowUserButton followUserButton = this.a.e;
                            if (followUserButton != null) {
                                Rect rect2 = new Rect();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(followUserButton, rect2);
                                int i = C1065250dia.LIZ;
                                int i2 = rect.left;
                                int i3 = rect2.left + i2;
                                int i4 = RelationActionLayout.s;
                                C1065250dia.LJFF(new Rect(i3 - i4, 0, i2 + rect2.right + i4, view.getHeight()), followUserButton, view);
                            }
                            AppCompatImageView appCompatImageView = this.a.f;
                            if (appCompatImageView != null) {
                                appCompatImageView.setTouchDelegate(null);
                                return;
                            }
                            return;
                        }
                        FollowUserButton followUserButton2 = this.a.e;
                        if (followUserButton2 != null) {
                            Rect rect3 = new Rect();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(followUserButton2, rect3);
                            int i5 = C1065250dia.LIZ;
                            int i6 = rect.left;
                            C1065250dia.LJFF(new Rect((rect3.left + i6) - RelationActionLayout.s, 0, i6 + rect3.right, view.getHeight()), followUserButton2, view);
                        }
                        AppCompatImageView appCompatImageView2 = this.a.f;
                        if (appCompatImageView2 == null) {
                            return;
                        }
                        Rect rect4 = new Rect();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(appCompatImageView2, rect4);
                        int i7 = C1065250dia.LIZ;
                        int i8 = rect.left;
                        C1065250dia.LJFF(new Rect(rect4.left + i8, 0, i8 + rect4.right + RelationActionLayout.s, view.getHeight()), appCompatImageView2, view);
                    }
                }
            });
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.it.v.ver5.w.rel28", "com_ss_android_ugc_aweme_recuser_core_item_view_vertical_widget_RelationActionLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onLightInteractionClicked(C1735140v93 event) {
        String uid;
        User user;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, "add_friend_list")) {
            return;
        }
        String str = event.LIZIZ;
        User user2 = this.g;
        if (user2 != null) {
            uid = user2.getUid();
        } else {
            uid = null;
        }
        if (!Intrinsics.areEqual(str, uid)) {
            return;
        }
        C19391710n2 c19391710n2 = C19391710n2.LIZIZ;
        if ((c19391710n2.LJIIIIZZ().LIZIZ() || c19391710n2.LJIIIIZZ().LJFF()) && c19391710n2.LJIIIIZZ().LJ() && (user = this.g) != null && user.getFollowStatus() == 2 && this.b.LJ == 2) {
            IMProxy.get().getInteractionService().LJ("add_friend_list", str, false);
            FollowUserButton followUserButton = this.e;
            followUserButton.setText(followUserButton.getDoubleFollowedText());
        }
    }

    public final void LJIIIIZZ(FollowStatus followStatus) {
        User user;
        if (followStatus == null || (user = this.g) == null || !Intrinsics.areEqual(user.getUid(), followStatus.getUserId())) {
            return;
        }
        Integer num = (Integer) ((LinkedHashMap) r).get(Integer.valueOf(getContext().hashCode()));
        if (num != null) {
            num.intValue();
            user.setFollowStatus(followStatus.getFollowStatus());
            boolean z = false;
            if (this.i) {
                this.i = false;
                if (!followStatus.isFollowSuccess()) {
                    LJIIIZ();
                }
            } else if (followStatus.isFollowSuccess()) {
                LJIIIZ();
            }
            if (followStatus.getFollowStatus() != 0) {
                z = true;
            }
            LJII(z);
            C104L c104l = this.l;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("click follow button ");
            sb.append(getLoggerContext());
            sb.append(" followStatus: ");
            sb.append(followStatus.getFollowStatus());
            c104l.LIZ(StringBuilderCache.release(sb));
            int i = this.b.LJ;
            if (i != 1 && i != 2) {
                return;
            }
            InterfaceC19320710ba guideLightInteractionAfterFollowRecUserCard = RelationService.INSTANCE.getGuideLightInteractionAfterFollowRecUserCard();
            if (guideLightInteractionAfterFollowRecUserCard.LJ(followStatus.getFollowStatus(), this.b.LJ) == 0) {
                return;
            }
            getEnterMethod();
            guideLightInteractionAfterFollowRecUserCard.LIZLLL("");
        }
    }

    public final void LIZJ(User user, String str) {
        if (user != null && C19315810an.LIZJ(user) && this.a.LJIIJ) {
            RecommendUserActiveHelper.LIZ(getContext(), this.a.LJIIJJI, str, CollectionsKt__CollectionsKt.mutableListOf(user));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.10bd] */
    public RelationActionLayout(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2ca8, this, true);
        setOrientation(0);
        this.a = new C19322910bw(new C19323410c1());
        this.b = new RelationActionConfig(new C19321110be());
        this.c = new RelationItemViewMobParams(new RelationItemViewMobParams.Builder());
        FollowUserButton followUserButton = (FollowUserButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jbj);
        followUserButton.setShowFollowBackState(RelationService.INSTANCE.abService().LJIIIZ());
        this.e = followUserButton;
        this.f = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vik);
        this.j = new AObjectS175S0100000_38(this, 191);
        this.l = new C104L();
        this.f11955m = new C19321610bj() { // from class: X.10bd
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int getChannelId() {
                return 233;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZ() {
                return this.LIZ.c.LJIIIZ;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZIZ() {
                return this.LIZ.c.LJIIJ;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZLLL() {
                return this.LIZ.c.LJIILL;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterFrom() {
                return this.LIZ.c.LIZ;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getPreviousPage() {
                return this.LIZ.c.LIZJ;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterMethod() {
                this.LIZ.b.getClass();
                if (!StringUtilsKt.isNonNullOrEmpty("")) {
                    return "";
                }
                this.LIZ.b.getClass();
                return "";
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final void LJ(int i, User user) throws Resources.NotFoundException {
                int i2;
                Intrinsics.checkNotNullParameter(user, "user");
                RelationActionLayout relationActionLayout = this.LIZ;
                if (i == 1) {
                    i2 = 5;
                } else {
                    i2 = 2;
                }
                Function1<Integer, Unit> function1 = relationActionLayout.a.LJIIL;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(i2));
                }
                RelationActionLayout relationActionLayout2 = this.LIZ;
                relationActionLayout2.i = true;
                relationActionLayout2.e.LJIIIZ(i, user.getFollowerStatus());
                this.LIZ.LJIIIZ();
                if (this.LIZ.LJFF()) {
                    RelationActionLayout relationActionLayout3 = this.LIZ;
                    if (C19325210cJ.LIZ(relationActionLayout3.g, relationActionLayout3.c)) {
                        if (i != 0) {
                            RelationActionLayout relationActionLayout4 = this.LIZ;
                            RecommendUserHelper.LJIIL(user, relationActionLayout4.c, relationActionLayout4.h);
                        } else {
                            RelationActionLayout relationActionLayout5 = this.LIZ;
                            RecommendUserHelper.LJIIJJI(user, relationActionLayout5.c, relationActionLayout5.h);
                        }
                    }
                    RelationActionLayout relationActionLayout6 = this.LIZ;
                    RecommendUserHelper.LIZLLL(user, relationActionLayout6.c, relationActionLayout6.h, i);
                }
            }
        };
        this.n = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(this, 676));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 674));
    }

    public final void LIZ(User user, int i) {
        boolean z;
        User user2;
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(user, "user");
        this.g = user;
        this.h = i;
        this.d = null;
        Lazy lazy = IMSendMessageLinkUtils.LIZ;
        FollowUserButton mFollow = this.e;
        Intrinsics.checkNotNullExpressionValue(mFollow, "mFollow");
        IMSendMessageLinkUtils.LIZIZ(mFollow, user.getUid());
        LinkedHashMap linkedHashMap = (LinkedHashMap) r;
        Integer num = (Integer) linkedHashMap.get(Integer.valueOf(getContext().hashCode()));
        if (num == null || num.intValue() == 0) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.10bf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int measuredWidth;
                    Map<Object, Integer> map = RelationActionLayout.r;
                    Integer numValueOf = Integer.valueOf(this.a.getContext().hashCode());
                    AppCompatImageView appCompatImageView = this.a.f;
                    if (appCompatImageView != null) {
                        measuredWidth = appCompatImageView.getMeasuredWidth();
                    } else {
                        measuredWidth = 0;
                    }
                    map.put(numValueOf, Integer.valueOf(measuredWidth));
                }
            });
        }
        FollowUserButton followUserButton = this.e;
        User user3 = this.g;
        if (user3 != null && user3.getRelationClientStruct().getRecommendUserCellType() == 1) {
            z = true;
        } else {
            z = false;
        }
        followUserButton.setPrivacyFollowRequestSupport(z);
        this.e.setOnlineStatus(false);
        this.e.setUser(user);
        getUserFollowBlock().LJ(user);
        int followStatus = user.getFollowStatus();
        AppCompatImageView appCompatImageView = this.f;
        Integer num2 = (Integer) linkedHashMap.get(Integer.valueOf(getContext().hashCode()));
        if (num2 != null && (iIntValue = num2.intValue()) != 0 && appCompatImageView != null) {
            Integer num3 = this.b.LJIIIZ;
            if (num3 != null) {
                iIntValue2 = num3.intValue();
            } else {
                iIntValue2 = -1;
            }
            ViewExtensionFunctionsKt.updateLayoutSize(iIntValue, iIntValue2, appCompatImageView);
        }
        if (!this.b.LIZJ) {
            if (appCompatImageView != null) {
                appCompatImageView.setVisibility(8);
            }
        } else if (followStatus == 0) {
            if (appCompatImageView != null) {
                appCompatImageView.setVisibility(0);
            }
            LJIIIZ();
        } else {
            User user4 = this.g;
            if (user4 == null || user4.getRelationClientStruct().getRecommendUserCellType() != 1 || ((user2 = this.g) != null && C19315810an.LIZJ(user2))) {
                if (appCompatImageView != null) {
                    appCompatImageView.setVisibility(0);
                }
                LJIIIZ();
            } else {
                if (appCompatImageView != null) {
                    appCompatImageView.setVisibility(0);
                }
                LJIIIZ();
            }
        }
        LJII(C19315810an.LIZIZ(user));
    }

    public final void LIZLLL(RelationItemViewMobParams mobParams, RelationActionConfig config, C19322910bw itemConfig) {
        Drawable drawable;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        int iIntValue;
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(itemConfig, "itemConfig");
        this.c = mobParams;
        this.b = config;
        this.a = itemConfig;
        C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new ALambdaS922S0100000_38(config, 827)), this.j);
        LJIIIZ();
        FollowUserButton followUserButton = this.e;
        if (followUserButton != null) {
            followUserButton.setTheme(this.b.LIZIZ);
            followUserButton.setConfig(this.b);
            int i = this.b.LJFF;
            if (i <= 0) {
                i = R.drawable.__res_0x7f085286;
            }
            followUserButton.LIZ(R.drawable.__res_0x7f085282, i, R.drawable.__res_0x7f085284);
            int i2 = this.b.LJII;
            if (i2 > 0) {
                followUserButton.setUnFollowBgResId(i2);
            } else {
                followUserButton.setUnFollowBgResId(R.drawable.__res_0x7f08528e);
            }
            if (C19325210cJ.LIZ(null, this.c)) {
                Lazy lazy = RecommendUserFollowUserButtonTextSettings.LIZ;
                followUserButton.setFollowUserButtonTextConfig(RecommendUserFollowUserButtonTextSettings.LIZIZ(getRecommendScene()));
            }
            Integer num = this.b.LJIIIZ;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            ViewExtensionFunctionsKt.updateLayoutSize(-1, iIntValue, followUserButton);
            if (this.b.LJIIJ != null) {
                followUserButton.setTextSize(r0.intValue());
            }
        }
        AppCompatImageView appCompatImageView = this.f;
        if (appCompatImageView != null && (drawable = ContextCompat.getDrawable(appCompatImageView.getContext(), R.drawable.__res_0x7f082ecd)) != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            int i3 = this.b.LIZIZ;
            if (i3 != 1) {
                if (i3 != 2) {
                    drawableMutate.setAlpha(153);
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appCompatImageView.getContext(), R.color.__res_0x7f060198);
                } else {
                    drawableMutate.setAlpha(128);
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appCompatImageView.getContext(), R.color.__res_0x7f0616bc);
                }
            } else {
                drawableMutate.setAlpha(87);
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appCompatImageView.getContext(), R.color.__res_0x7f060187);
            }
            DrawableCompat.setTint(drawableMutate, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            appCompatImageView.setImageDrawable(drawableMutate);
            ViewExtensionFunctionsKt.onDebounceClick(500L, appCompatImageView, new ALambdaS922S0100000_38(this, 828));
        }
        C104L c104l = this.l;
        RelationItemViewMobParams relationItemViewMobParams = this.c;
        int i4 = relationItemViewMobParams.LJJ;
        String enterFrom = relationItemViewMobParams.LIZ;
        c104l.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        c104l.LIZ = i4;
        c104l.LIZIZ = enterFrom;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recommendType: ");
        sb.append(i4);
        sb.append("  enterFrom: ");
        sb.append(enterFrom);
        c104l.LIZJ = StringBuilderCache.release(sb);
    }
}
