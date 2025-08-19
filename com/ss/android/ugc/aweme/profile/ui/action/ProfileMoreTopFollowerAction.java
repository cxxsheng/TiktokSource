package com.ss.android.ugc.aweme.profile.ui.action;

import X.C0XNL;
import X.C10VO;
import X.C10VT;
import X.C1115400f1T;
import X.C19315810an;
import X.C3192015n;
import X.C985103mQ;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.IFollowRelationService;
import com.ss.android.ugc.aweme.profile.model.User;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfileMoreTopFollowerAction extends C10VO implements ByteXGenericLifecycleObserver {
    public Disposable d;

    @Override // X.C10VR
    public final String getTag() {
        return "top_following";
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C10VR
    public final boolean isViewVisible() {
        User user;
        int followStatus;
        if (C3192015n.LIZ && !this.b.Bl1()) {
            return false;
        }
        if ((C1115400f1T.LIZIZ() && !this.b.Bl1()) || !AccountProxyService.userService().isLogin() || (user = this.c) == null || ((followStatus = user.getFollowStatus()) != 1 && followStatus != 2)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileMoreTopFollowerAction(C10VT helper) {
        super(helper);
        Intrinsics.checkNotNullParameter(helper, "helper");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ProfileMoreTopFollowerAction.class.getName());
            LIZIZ(this, view);
        }
    }

    public static void LIZIZ(ProfileMoreTopFollowerAction profileMoreTopFollowerAction, View view) throws Resources.NotFoundException {
        String uid;
        User user;
        String secUid;
        final String string;
        String str;
        String simpleName = null;
        if (profileMoreTopFollowerAction.a.getWindowContext() != null) {
            User user2 = profileMoreTopFollowerAction.c;
            if (user2 != null && (uid = user2.getUid()) != null && uid.length() != 0 && (user = profileMoreTopFollowerAction.c) != null && (secUid = user.getSecUid()) != null && secUid.length() != 0) {
                User user3 = profileMoreTopFollowerAction.c;
                Intrinsics.checkNotNull(user3);
                final boolean z = !user3.isTop;
                User user4 = profileMoreTopFollowerAction.c;
                if (user4 != null && user4.newFriendType == 1) {
                    string = profileMoreTopFollowerAction.a.getWindowContext().getResources().getString(R.string.__res_0x7f1170e2);
                } else {
                    string = profileMoreTopFollowerAction.a.getWindowContext().getResources().getString(R.string.__res_0x7f1170e3, C1115400f1T.LIZ());
                }
                Intrinsics.checkNotNull(string);
                if (z && C1115400f1T.LIZIZ()) {
                    DmtToast.makeNeutralToast(profileMoreTopFollowerAction.a.getWindowContext(), string, 1).show();
                } else {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", profileMoreTopFollowerAction.a.getEnterFrom());
                    User user5 = profileMoreTopFollowerAction.c;
                    Intrinsics.checkNotNull(user5);
                    eventMapBuilderNewBuilder.appendParam("to_user_id", user5.getUid());
                    User user6 = profileMoreTopFollowerAction.c;
                    Intrinsics.checkNotNull(user6);
                    eventMapBuilderNewBuilder.appendParam("relation_tag", user6.getFollowStatus());
                    if (z) {
                        str = "top";
                    } else {
                        str = "untop";
                    }
                    eventMapBuilderNewBuilder.appendParam("button_type", str);
                    eventMapBuilderNewBuilder.appendParam("enter_method", profileMoreTopFollowerAction.b.getEnterMethod());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("top_following", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreTopFollowerAction", "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreTopFollowerAction", "com_ss_android_ugc_aweme_profile_ui_action_ProfileMoreTopFollowerAction__onClick$___twin___", "(Landroid/view/View;)V", "0");
                    IFollowRelationService iFollowRelationService = C985103mQ.LIZ;
                    User user7 = profileMoreTopFollowerAction.c;
                    Intrinsics.checkNotNull(user7);
                    String uid2 = user7.getUid();
                    String str2 = "";
                    if (uid2 == null) {
                        uid2 = "";
                    }
                    User user8 = profileMoreTopFollowerAction.c;
                    Intrinsics.checkNotNull(user8);
                    String secUid2 = user8.getSecUid();
                    if (secUid2 != null) {
                        str2 = secUid2;
                    }
                    profileMoreTopFollowerAction.d = iFollowRelationService.LJIL(uid2, str2, z ? 1 : 0, profileMoreTopFollowerAction.a.getWindowContext(), profileMoreTopFollowerAction.a.getEnterFrom(), new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreTopFollowerAction.onClick.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            ProfileMoreTopFollowerAction profileMoreTopFollowerAction2 = ProfileMoreTopFollowerAction.this;
                            User user9 = profileMoreTopFollowerAction2.c;
                            if (user9 != null) {
                                user9.isTop = z;
                            }
                            profileMoreTopFollowerAction2.b.Al1().setValue(Boolean.valueOf(z));
                            ProfileMoreTopFollowerAction profileMoreTopFollowerAction3 = ProfileMoreTopFollowerAction.this;
                            User user10 = profileMoreTopFollowerAction3.c;
                            if (user10 != null && !(!user10.isTop) && !C19315810an.LIZJ(user10)) {
                                Object obj = profileMoreTopFollowerAction3.a;
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialogFragment");
                                if (((Fragment) obj).getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                                    String enterFrom = profileMoreTopFollowerAction3.a.getEnterFrom();
                                    if (TextUtils.equals(enterFrom, "others_homepage")) {
                                        IFollowRelationService iFollowRelationService2 = C985103mQ.LIZ;
                                        Object obj2 = profileMoreTopFollowerAction3.a;
                                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialogFragment");
                                        iFollowRelationService2.LIZLLL((BottomSheetDialogFragment) obj2, profileMoreTopFollowerAction3.a.getWindowContext(), enterFrom, new ALambdaS869S0100000_38(profileMoreTopFollowerAction3, 629));
                                    }
                                }
                            }
                            if (!z && C1115400f1T.LIZIZ()) {
                                DmtToast.makeNeutralToast(ProfileMoreTopFollowerAction.this.a.getWindowContext(), string, 1).show();
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            } else {
                DmtToast.makeNeutralToast(profileMoreTopFollowerAction.a.getWindowContext(), "参数错误", 1).show();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(profileMoreTopFollowerAction.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.act1.ProfileMoreTopFollowerAction", "com_ss_android_ugc_aweme_profile_ui_action_ProfileMoreTopFollowerAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
