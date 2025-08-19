package com.ss.android.ugc.aweme.profile.edit.fragment.module;

import X.C0L1I;
import X.C0XNL;
import X.C107W;
import X.C107Z;
import X.C10M9;
import X.C511300Juf;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditNicknameFragment;
import com.ss.android.ugc.aweme.profile.util.ProfileDynamicTextHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class NickNameItemModule extends C107W {
    public ProfileEditNicknameFragment f;

    @Override // X.C107W
    public final boolean LJIIJ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return true;
    }

    @Override // X.C107W
    public final void LJIIIIZZ() {
        LIZLLL().g.observe(LIZIZ().getViewLifecycleOwner(), new C511300Juf(new ALambdaS922S0100000_38(this, 676)));
        LIZLLL().c.observe(LIZIZ(), new C511300Juf(new ALambdaS922S0100000_38(this, 677)));
    }

    @Override // X.C107W, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIIJJI(this, view);
        } else {
            OperateMonitor.onClick(view, NickNameItemModule.class.getName());
            LJIIJJI(this, view);
        }
    }

    @Override // X.C107W
    public final void LJI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        LIZJ().setLeftText(LJ(R.string.__res_0x7f11019f));
        LIZJ().setHintText(LJ(R.string.__res_0x7f1101a0));
        if (user.nicknameUpdateReminder()) {
            LIZJ().setRightText(ProfileDynamicTextHelper.LIZ(ProfileDynamicTextHelper.ProfileDynamicText.EDIT_NICKNAME));
        } else {
            LIZJ().setRightText(user.getNickname());
        }
        LJII("edit_profile_nickname_show");
    }

    public static void LJIIJJI(final NickNameItemModule nickNameItemModule, View view) {
        String simpleName;
        FragmentManager supportFragmentManager;
        nickNameItemModule.LJII("edit_profile_nickname_click");
        User curUser = AccountProxyService.userService().getCurUser();
        if (!C10M9.LIZ(nickNameItemModule.LIZIZ().getContext(), curUser, true)) {
            ProfileEditNicknameFragment profileEditNicknameFragmentNewInstance = ProfileEditNicknameFragment.newInstance(curUser.getNickname(), false);
            nickNameItemModule.f = profileEditNicknameFragmentNewInstance;
            profileEditNicknameFragmentNewInstance.setUserVisibleHint(true);
            profileEditNicknameFragmentNewInstance.setOnNicknameUpdateListener(new C0L1I() { // from class: X.107Y
                @Override // X.C0L1I
                public final void LIZ(String str, List<String> list) {
                    if (str != null) {
                        this.LIZ.LIZ().LJI(str, list);
                    }
                }
            });
            profileEditNicknameFragmentNewInstance.setUpdateNicknameUIListener(new C107Z() { // from class: X.107X
                @Override // X.C107Z
                public final void LIZ(String str) {
                    if (str == null) {
                        return;
                    }
                    AnonymousClass1082 anonymousClass1082LIZ = this.LIZ.LIZ();
                    anonymousClass1082LIZ.getClass();
                    anonymousClass1082LIZ.e.setNickname(str);
                    this.LIZ.LIZJ().setRightText(str);
                }
            });
            FragmentActivity activity = nickNameItemModule.LIZIZ().getActivity();
            if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
                profileEditNicknameFragmentNewInstance.show(supportFragmentManager, "EditNicknameDialog");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(nickNameItemModule.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.mod.NickNameItemModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_NickNameItemModule_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
