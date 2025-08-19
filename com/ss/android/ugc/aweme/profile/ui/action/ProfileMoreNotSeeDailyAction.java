package com.ss.android.ugc.aweme.profile.ui.action;

import X.AnonymousClass1164;
import X.C0XNL;
import X.C10VO;
import X.C10VT;
import X.C192188100p;
import X.C19298410Vf;
import X.C19298510Vg;
import X.C1DCZ;
import X.InterfaceC19298310Ve;
import X.InterfaceC19304710Xq;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.experiment.ProfileMoreItemsSettings;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreNotSeeDailyAction;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfileMoreNotSeeDailyAction extends C10VO implements ByteXGenericLifecycleObserver {
    public final Lazy d;
    public int e;

    @Override // X.C10VR
    public final String getTag() {
        return "hide_others_daily";
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C10VR
    public final boolean isViewVisible() {
        User user;
        if (!AccountProxyService.userService().isLogin()) {
            return false;
        }
        Lazy lazy = ProfileMoreItemsSettings.LIZ;
        if (!ProfileMoreItemsSettings.LIZ()) {
            return false;
        }
        if ((!C1DCZ.LIZIZ.LIZ().LJI(this.c, "profile_more") && ((user = this.c) == null || C192188100p.LIZ(2, user) != 1 || !PrivacyPermissionService.LIZIZ.LJJ())) || AnonymousClass1164.LIZIZ.LJIIJJI().LJIILJJIL()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ProfileMoreNotSeeDailyAction.class.getName());
            LIZIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileMoreNotSeeDailyAction(C10VT helper) {
        super(helper);
        Intrinsics.checkNotNullParameter(helper, "helper");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(604));
        this.d = lazy;
        ((InterfaceC19298310Ve) lazy.getValue()).setEnterFrom("others_homepage");
        ((InterfaceC19298310Ve) lazy.getValue()).setPreviousPage(this.b.getPreviousPage());
        ((InterfaceC19298310Ve) lazy.getValue()).LJJIII(new InterfaceC19304710Xq() { // from class: X.10Vc
            @Override // X.InterfaceC19304710Xq
            public final void onBlockUserFailed(User user, String str) {
                String uid;
                if (this.a.b.getUser() != null) {
                    User user2 = this.a.b.getUser();
                    String uid2 = null;
                    if (user2 != null && user2.getUid() != null) {
                        User user3 = this.a.b.getUser();
                        if (user3 != null) {
                            uid = user3.getUid();
                        } else {
                            uid = null;
                        }
                        if (user != null) {
                            uid2 = user.getUid();
                        }
                        if (TextUtils.equals(uid, uid2)) {
                            ProfileMoreNotSeeDailyAction profileMoreNotSeeDailyAction = this.a;
                            profileMoreNotSeeDailyAction.b.Pl1(profileMoreNotSeeDailyAction.e);
                        }
                    }
                }
                if (!TextUtils.isEmpty(str)) {
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), str).show();
                } else {
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116fed).show();
                }
                this.a.getClass();
            }

            @Override // X.InterfaceC19304710Xq
            public final void onBlockUserSuccess(User user, int i) {
                User user2;
                String uid;
                User user3;
                String uid2;
                String uid3 = null;
                if (i != 0) {
                    if (i == 1) {
                        if (this.a.b.getUser() != null && (user3 = this.a.b.getUser()) != null && user3.getUid() != null) {
                            User user4 = this.a.b.getUser();
                            if (user4 != null) {
                                uid2 = user4.getUid();
                            } else {
                                uid2 = null;
                            }
                            if (user != null) {
                                uid3 = user.getUid();
                            }
                            if (TextUtils.equals(uid2, uid3)) {
                                this.a.b.Pl1(1);
                            }
                        }
                        AppContextManager appContextManager = AppContextManager.INSTANCE;
                        DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), appContextManager.getApplicationContext().getString(R.string.__res_0x7f116ea7, AnonymousClass1164.LIZIZ.LJIJI().LIZJ(this.a.c))).show();
                    }
                } else {
                    if (this.a.b.getUser() != null && (user2 = this.a.b.getUser()) != null && user2.getUid() != null) {
                        User user5 = this.a.b.getUser();
                        if (user5 != null) {
                            uid = user5.getUid();
                        } else {
                            uid = null;
                        }
                        if (user != null) {
                            uid3 = user.getUid();
                        }
                        if (TextUtils.equals(uid, uid3)) {
                            this.a.b.Pl1(0);
                        }
                    }
                    AppContextManager appContextManager2 = AppContextManager.INSTANCE;
                    DmtToast.makeNeutralToast(appContextManager2.getApplicationContext(), appContextManager2.getApplicationContext().getString(R.string.__res_0x7f116d5b, AnonymousClass1164.LIZIZ.LJIJI().LIZJ(this.a.c))).show();
                }
                this.a.getClass();
            }
        });
    }

    public static void LIZIZ(ProfileMoreNotSeeDailyAction profileMoreNotSeeDailyAction, View view) {
        int iLIZ;
        String simpleName;
        profileMoreNotSeeDailyAction.getClass();
        User user = profileMoreNotSeeDailyAction.c;
        if (user != null) {
            iLIZ = C192188100p.LIZ(2, user);
        } else {
            iLIZ = -1;
        }
        if (iLIZ != 0) {
            if (iLIZ == 1) {
                if (((InterfaceC19298310Ve) profileMoreNotSeeDailyAction.d.getValue()).LJ(0, profileMoreNotSeeDailyAction.c)) {
                    profileMoreNotSeeDailyAction.b.Pl1(0);
                    profileMoreNotSeeDailyAction.e = 1;
                }
                C19298410Vf.LIZ("hide_their_story", new C19298510Vg(profileMoreNotSeeDailyAction.c, profileMoreNotSeeDailyAction.a.getEnterFrom(), profileMoreNotSeeDailyAction.b.getEnterMethod(), false));
            }
        } else {
            if (((InterfaceC19298310Ve) profileMoreNotSeeDailyAction.d.getValue()).LJ(1, profileMoreNotSeeDailyAction.c)) {
                profileMoreNotSeeDailyAction.b.Pl1(1);
                profileMoreNotSeeDailyAction.e = 0;
            }
            C19298410Vf.LIZ("hide_their_story", new C19298510Vg(profileMoreNotSeeDailyAction.c, profileMoreNotSeeDailyAction.a.getEnterFrom(), profileMoreNotSeeDailyAction.b.getEnterMethod(), true));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(profileMoreNotSeeDailyAction.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.act1.ProfileMoreNotSeeDailyAction", "com_ss_android_ugc_aweme_profile_ui_action_ProfileMoreNotSeeDailyAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
