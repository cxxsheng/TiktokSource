package com.ss.android.ugc.aweme.profile.ui.action;

import X.C10VO;
import X.C10VT;
import X.C192188100p;
import X.C19315810an;
import X.C1DCZ;
import X.InterfaceC19298310Ve;
import X.InterfaceC19304710Xq;
import X.InterfaceC19380410lD;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.ProfileMoreFragmentV3;
import com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreNotSeeHimAction;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfileMoreNotSeeHimAction extends C10VO implements ByteXGenericLifecycleObserver {
    public final Lazy d;
    public int e;

    @Override // X.C10VR
    public final String getTag() {
        return "hide_her_post";
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final InterfaceC19298310Ve LIZJ() {
        return (InterfaceC19298310Ve) this.d.getValue();
    }

    @Override // X.C10VR
    public final boolean isViewVisible() {
        User user;
        int userNotSee;
        if (!AccountProxyService.userService().isLogin()) {
            return false;
        }
        User user2 = this.c;
        if ((user2 == null || user2.getUserNotSee() != 1) && !C19315810an.LJIIIZ(this.c) && ((user = this.c) == null || C192188100p.LIZ(2, user) != 1 || !PrivacyPermissionService.LIZIZ.LJJ())) {
            return false;
        }
        User user3 = this.c;
        if (user3 != null) {
            userNotSee = user3.getUserNotSee();
        } else {
            userNotSee = -1;
        }
        C10VT c10vt = this.a;
        if (c10vt instanceof ProfileMoreFragmentV3) {
            PrivacyPermissionService.LIZIZ.LJIJ(userNotSee, "个人页右上角更多", "添加按钮:不看Ta");
        } else if (c10vt.isProfileCancelFollowDialogFragment()) {
            PrivacyPermissionService.LIZIZ.LJIJ(userNotSee, "个人页已关注", "添加按钮:不看Ta");
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ProfileMoreNotSeeHimAction.class.getName());
            LIZIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileMoreNotSeeHimAction(final C10VT helper) {
        super(helper);
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(605));
        LIZJ().setEnterFrom("others_homepage");
        LIZJ().setPreviousPage(this.b.getPreviousPage());
        LIZJ().LJJIII(new InterfaceC19304710Xq() { // from class: X.10Vh
            @Override // X.InterfaceC19304710Xq
            public final void onBlockUserFailed(User user, String str) {
                Intrinsics.checkNotNullParameter(user, "user");
                if (this.a.b.getUser() != null) {
                    User user2 = this.a.b.getUser();
                    Intrinsics.checkNotNull(user2);
                    if (TextUtils.equals(user2.getUid(), user.getUid())) {
                        ProfileMoreNotSeeHimAction profileMoreNotSeeHimAction = this.a;
                        profileMoreNotSeeHimAction.b.Wl1(profileMoreNotSeeHimAction.e);
                    }
                }
                if (!TextUtils.isEmpty(str)) {
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), str).show();
                } else {
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116fed).show();
                }
                C10VT c10vt = helper;
                String uid = null;
                if (c10vt instanceof ProfileMoreFragmentV3) {
                    PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                    ProfileMoreNotSeeHimAction profileMoreNotSeeHimAction2 = this.a;
                    int i = profileMoreNotSeeHimAction2.e;
                    User user3 = profileMoreNotSeeHimAction2.c;
                    if (user3 != null) {
                        uid = user3.getUid();
                    }
                    privacyPermissionService.LJJJLIIL(i, "个人页右上角更多", "请求失败", uid);
                    return;
                }
                if (!c10vt.isProfileCancelFollowDialogFragment()) {
                    return;
                }
                PrivacyPermissionService privacyPermissionService2 = PrivacyPermissionService.LIZIZ;
                ProfileMoreNotSeeHimAction profileMoreNotSeeHimAction3 = this.a;
                int i2 = profileMoreNotSeeHimAction3.e;
                User user4 = profileMoreNotSeeHimAction3.c;
                if (user4 != null) {
                    uid = user4.getUid();
                }
                privacyPermissionService2.LJJJLIIL(i2, "个人页已关注", "请求失败", uid);
            }

            @Override // X.InterfaceC19304710Xq
            public final void onBlockUserSuccess(User user, int i) {
                Intrinsics.checkNotNullParameter(user, "user");
                String uid = null;
                if (i != 0) {
                    if (i == 1) {
                        if (this.a.b.getUser() != null) {
                            User user2 = this.a.b.getUser();
                            Intrinsics.checkNotNull(user2);
                            if (TextUtils.equals(user2.getUid(), user.getUid())) {
                                this.a.b.Wl1(1);
                                String uid2 = user.getUid();
                                if (uid2 == null) {
                                    uid2 = "";
                                }
                                EventBusWrapper.post(new C2048807tb(uid2));
                            }
                        }
                        EventBusWrapper.post(new C19299210Vn(user, "block_not_see_him"));
                        AppContextManager appContextManager = AppContextManager.INSTANCE;
                        DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), appContextManager.getApplicationContext().getString(R.string.__res_0x7f116ea7, AnonymousClass1164.LIZIZ.LJIJI().LJFF(this.a.c))).show();
                        C10VT c10vt = helper;
                        if (c10vt instanceof ProfileMoreFragmentV3) {
                            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                            User user3 = this.a.c;
                            if (user3 != null) {
                                uid = user3.getUid();
                            }
                            privacyPermissionService.LJJJLIIL(1, "个人页右上角更多", "请求成功", uid);
                            return;
                        }
                        if (!c10vt.isProfileCancelFollowDialogFragment()) {
                            return;
                        }
                        PrivacyPermissionService privacyPermissionService2 = PrivacyPermissionService.LIZIZ;
                        User user4 = this.a.c;
                        if (user4 != null) {
                            uid = user4.getUid();
                        }
                        privacyPermissionService2.LJJJLIIL(1, "个人页已关注", "请求成功", uid);
                        return;
                    }
                    return;
                }
                if (this.a.b.getUser() != null) {
                    User user5 = this.a.b.getUser();
                    Intrinsics.checkNotNull(user5);
                    if (TextUtils.equals(user5.getUid(), user.getUid())) {
                        this.a.b.Wl1(1);
                    }
                }
                this.a.b.Wl1(0);
                EventBusWrapper.post(new C19299210Vn(user, "unblock_not_see_him"));
                AppContextManager appContextManager2 = AppContextManager.INSTANCE;
                DmtToast.makeNeutralToast(appContextManager2.getApplicationContext(), appContextManager2.getApplicationContext().getString(R.string.__res_0x7f116d5b, AnonymousClass1164.LIZIZ.LJIJI().LJFF(this.a.c))).show();
                C10VT c10vt2 = helper;
                if (c10vt2 instanceof ProfileMoreFragmentV3) {
                    PrivacyPermissionService privacyPermissionService3 = PrivacyPermissionService.LIZIZ;
                    User user6 = this.a.c;
                    if (user6 != null) {
                        uid = user6.getUid();
                    }
                    privacyPermissionService3.LJJJLIIL(0, "个人页右上角更多", "请求成功", uid);
                    return;
                }
                if (!c10vt2.isProfileCancelFollowDialogFragment()) {
                    return;
                }
                PrivacyPermissionService privacyPermissionService4 = PrivacyPermissionService.LIZIZ;
                User user7 = this.a.c;
                if (user7 != null) {
                    uid = user7.getUid();
                }
                privacyPermissionService4.LJJJLIIL(0, "个人页已关注", "请求成功", uid);
            }
        });
    }

    public final void onMobEvent(String str) {
        int followStatus;
        String uid;
        String uid2;
        String enterFrom = this.a.getEnterFrom();
        int iHashCode = enterFrom.hashCode();
        String uid3 = null;
        if (iHashCode != -1286505224) {
            if (iHashCode != 639227144) {
                if (iHashCode == 809483594 && enterFrom.equals("others_homepage")) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", this.a.getEnterFrom());
                    User user = this.c;
                    if (user != null) {
                        uid2 = user.getUid();
                    } else {
                        uid2 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("to_user_id", uid2);
                    eventMapBuilderNewBuilder.appendParam("previous_page", this.b.getPreviousPage());
                    eventMapBuilderNewBuilder.appendParam("enter_method", this.b.getEnterMethod());
                    InterfaceC19380410lD interfaceC19380410lDLIZ = C1DCZ.LIZIZ.LIZ();
                    User user2 = this.c;
                    if (user2 != null) {
                        uid3 = user2.getUid();
                    }
                    eventMapBuilderNewBuilder.appendParam("is_friend", ObjectExtKt.toInt(interfaceC19380410lDLIZ.LIZIZ("not_see", uid3)));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreNotSeeHimAction", "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreNotSeeHimAction", "onMobEvent", "(Ljava/lang/String;)V", "0");
                    return;
                }
                return;
            }
            if (!enterFrom.equals("friends_list")) {
                return;
            }
        } else if (!enterFrom.equals("message_fans")) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", this.a.getEnterFrom());
        eventMapBuilderNewBuilder2.appendParam("enter_method", "click_friend_more");
        eventMapBuilderNewBuilder2.appendParam("previous_page", this.b.getPreviousPage());
        User user3 = this.c;
        if (user3 != null) {
            followStatus = user3.getFollowStatus();
        } else {
            followStatus = 0;
        }
        eventMapBuilderNewBuilder2.appendParam("relation_tag", followStatus);
        User user4 = this.c;
        if (user4 != null) {
            uid = user4.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder2.appendParam("to_user_id", uid);
        InterfaceC19380410lD interfaceC19380410lDLIZ2 = C1DCZ.LIZIZ.LIZ();
        User user5 = this.c;
        if (user5 != null) {
            uid3 = user5.getUid();
        }
        eventMapBuilderNewBuilder2.appendParam("is_friend", ObjectExtKt.toInt(interfaceC19380410lDLIZ2.LIZIZ("not_see", uid3)));
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreNotSeeHimAction", "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreNotSeeHimAction", "onMobEvent", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreNotSeeHimAction r14, android.view.View r15) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreNotSeeHimAction.LIZIZ(com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreNotSeeHimAction, android.view.View):void");
    }
}
