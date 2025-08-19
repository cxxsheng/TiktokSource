package com.ss.android.ugc.aweme.profile.ui.action;

import X.C10VO;
import X.C10VT;
import X.C10W6;
import X.C1DCZ;
import X.InterfaceC19298310Ve;
import X.InterfaceC19304710Xq;
import X.InterfaceC19380410lD;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.experiment.ProfileMoreItemsSettings;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.ProfileMoreFragmentV3;
import com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreBlockItSeeMeAction;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfileMoreBlockItSeeMeAction extends C10VO {
    public final Lazy d;
    public int e;
    public final String f;

    @Override // X.C10VR
    public final String getTag() {
        return "hide_my_post";
    }

    public final InterfaceC19298310Ve LIZJ() {
        return (InterfaceC19298310Ve) this.d.getValue();
    }

    @Override // X.C10VR
    public final boolean isViewVisible() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int userNotShow;
        User user;
        if (!AccountProxyService.userService().isLogin()) {
            return false;
        }
        User user2 = this.c;
        if (user2 == null || !C10W6.LJIILL(user2) || ((user = this.c) != null && user.getNewFriendType() == 0)) {
            z = false;
        } else {
            z = true;
        }
        User user3 = this.c;
        if (user3 != null && user3.getUserNotSee() == 0 && !C10W6.LJIIJ(this.c)) {
            z2 = false;
        } else {
            z2 = true;
        }
        User user4 = this.c;
        if (user4 != null && user4.getUserNotShow() == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (this.a.isProfileCancelFollowDialogFragment() && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        Lazy lazy = ProfileMoreItemsSettings.LIZ;
        boolean zLIZ = ProfileMoreItemsSettings.LIZ();
        User user5 = this.c;
        if ((user5 == null || user5.getUserNotShow() == 0 || (!z3 && z4)) && !zLIZ) {
            return false;
        }
        User user6 = this.c;
        if (user6 != null) {
            userNotShow = user6.getUserNotShow();
        } else {
            userNotShow = -1;
        }
        String str = this.f;
        if (str != null) {
            PrivacyPermissionService.LIZIZ.LJJIIJ(userNotShow, str, "添加按钮:不让Ta看");
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ProfileMoreBlockItSeeMeAction.class.getName());
            LIZIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileMoreBlockItSeeMeAction(final C10VT helper) {
        String str;
        super(helper);
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(603));
        this.e = 1;
        if (helper instanceof ProfileMoreFragmentV3) {
            str = "个人页右上角更多";
        } else if (helper.isProfileCancelFollowDialogFragment()) {
            str = "个人页已关注";
        } else {
            str = null;
        }
        this.f = str;
        LIZJ().setEnterFrom(helper.getEnterFrom());
        LIZJ().setPreviousPage(this.b.getPreviousPage());
        LIZJ().LJJIII(new InterfaceC19304710Xq() { // from class: X.10Vi
            @Override // X.InterfaceC19304710Xq
            public final void onBlockUserFailed(User user, String str2) {
                Intrinsics.checkNotNullParameter(user, "user");
                if (this.a.b.getUser() != null) {
                    User user2 = this.a.b.getUser();
                    Intrinsics.checkNotNull(user2);
                    if (TextUtils.equals(user2.getUid(), user.getUid())) {
                        ProfileMoreBlockItSeeMeAction profileMoreBlockItSeeMeAction = this.a;
                        profileMoreBlockItSeeMeAction.b.Xl1(profileMoreBlockItSeeMeAction.e);
                    }
                }
                if (!TextUtils.isEmpty(str2)) {
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), str2).show();
                } else {
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116fed).show();
                }
                C10VT c10vt = helper;
                String uid = null;
                if (c10vt instanceof ProfileMoreFragmentV3) {
                    PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                    ProfileMoreBlockItSeeMeAction profileMoreBlockItSeeMeAction2 = this.a;
                    int i = profileMoreBlockItSeeMeAction2.e;
                    User user3 = profileMoreBlockItSeeMeAction2.c;
                    if (user3 != null) {
                        uid = user3.getUid();
                    }
                    privacyPermissionService.LJJIJIIJI(i, "个人页右上角更多", "请求失败", uid);
                    return;
                }
                if (!c10vt.isProfileCancelFollowDialogFragment()) {
                    return;
                }
                PrivacyPermissionService privacyPermissionService2 = PrivacyPermissionService.LIZIZ;
                ProfileMoreBlockItSeeMeAction profileMoreBlockItSeeMeAction3 = this.a;
                int i2 = profileMoreBlockItSeeMeAction3.e;
                User user4 = profileMoreBlockItSeeMeAction3.c;
                if (user4 != null) {
                    uid = user4.getUid();
                }
                privacyPermissionService2.LJJIJIIJI(i2, "个人页已关注", "请求失败", uid);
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
                                this.a.b.Xl1(2);
                            }
                        }
                        EventBusWrapper.post(new C19299210Vn(user, "block_user_see_me"));
                        AppContextManager appContextManager = AppContextManager.INSTANCE;
                        DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), appContextManager.getApplicationContext().getString(R.string.__res_0x7f116ea5, AnonymousClass1164.LIZIZ.LJIJI().LIZIZ(user))).show();
                        C10VT c10vt = helper;
                        if (c10vt instanceof ProfileMoreFragmentV3) {
                            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                            User user3 = this.a.c;
                            if (user3 != null) {
                                uid = user3.getUid();
                            }
                            privacyPermissionService.LJJIJIIJI(2, "个人页右上角更多", "请求成功", uid);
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
                        privacyPermissionService2.LJJIJIIJI(2, "个人页已关注", "请求成功", uid);
                        return;
                    }
                    return;
                }
                if (this.a.b.getUser() != null) {
                    User user5 = this.a.b.getUser();
                    Intrinsics.checkNotNull(user5);
                    if (TextUtils.equals(user5.getUid(), user.getUid())) {
                        this.a.b.Xl1(1);
                    }
                }
                EventBusWrapper.post(new C19299210Vn(user, "allow_user_see_me"));
                AppContextManager appContextManager2 = AppContextManager.INSTANCE;
                DmtToast.makeNeutralToast(appContextManager2.getApplicationContext(), appContextManager2.getApplicationContext().getString(R.string.__res_0x7f116d4e, AnonymousClass1164.LIZIZ.LJIJI().LIZIZ(user))).show();
                C10VT c10vt2 = helper;
                if (c10vt2 instanceof ProfileMoreFragmentV3) {
                    PrivacyPermissionService privacyPermissionService3 = PrivacyPermissionService.LIZIZ;
                    User user6 = this.a.c;
                    if (user6 != null) {
                        uid = user6.getUid();
                    }
                    privacyPermissionService3.LJJIJIIJI(1, "个人页右上角更多", "请求成功", uid);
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
                privacyPermissionService4.LJJIJIIJI(1, "个人页已关注", "请求成功", uid);
            }
        });
    }

    public final void onMobEvent(String str) {
        int followStatus;
        String uid;
        String uid2;
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new ITrackContext() { // from class: X.10Vl
        });
        String enterFrom = this.a.getEnterFrom();
        String uid3 = null;
        switch (enterFrom.hashCode()) {
            case -1286505224:
                if (!enterFrom.equals("message_fans")) {
                    return;
                }
                break;
            case 3135424:
                if (!enterFrom.equals("fans")) {
                    return;
                }
                break;
            case 639227144:
                if (!enterFrom.equals("friends_list")) {
                    return;
                }
                break;
            case 809483594:
                if (!enterFrom.equals("others_homepage")) {
                    return;
                }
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
                eventMapBuilderNewBuilder.appendParam("is_friend", ObjectExtKt.toInt(interfaceC19380410lDLIZ.LIZIZ("block_see_me", uid3)));
                TrackerAttributionWrapper.LJFF(str, eventMapBuilderNewBuilder.builder(), listListOf, "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreBlockItSeeMeAction", "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreBlockItSeeMeAction", "onMobEvent", "(Ljava/lang/String;)V");
                return;
            default:
                return;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", this.a.getEnterFrom());
        eventMapBuilderNewBuilder2.appendParam("enter_method", this.b.getEnterMethod());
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
        eventMapBuilderNewBuilder2.appendParam("is_friend", ObjectExtKt.toInt(interfaceC19380410lDLIZ2.LIZIZ("block_see_me", uid3)));
        TrackerAttributionWrapper.LJFF(str, eventMapBuilderNewBuilder2.builder(), listListOf, "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreBlockItSeeMeAction", "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreBlockItSeeMeAction", "onMobEvent", "(Ljava/lang/String;)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreBlockItSeeMeAction r15, android.view.View r16) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreBlockItSeeMeAction.LIZIZ(com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreBlockItSeeMeAction, android.view.View):void");
    }
}
