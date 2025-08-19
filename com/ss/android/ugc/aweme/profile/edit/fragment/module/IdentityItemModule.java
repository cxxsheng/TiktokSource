package com.ss.android.ugc.aweme.profile.edit.fragment.module;

import X.C0XNL;
import X.C107V;
import X.C107W;
import X.C511290Jue;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.edit.ProfileEditItemView;
import com.ss.android.ugc.aweme.profile.edit.fragment.module.IdentityItemModule;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditIdFragment;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Date;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class IdentityItemModule extends C107W {
    public boolean f;

    @Override // X.C107W
    public final boolean LJIIJ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return true;
    }

    @Override // X.C107W
    public final void LJIIIIZZ() {
        LIZLLL().g.observe(LIZIZ().getViewLifecycleOwner(), new C511290Jue(new ALambdaS922S0100000_38(this, 672)));
        LIZLLL().h.observe(LIZIZ(), new C511290Jue(new ALambdaS922S0100000_38(this, 673)));
        LIZIZ().getViewLifecycleOwner().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.107R
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                IdentityItemModule identityItemModule = this.a;
                if (identityItemModule.f) {
                    identityItemModule.f = false;
                    IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                    final IdentityItemModule identityItemModule2 = this.a;
                    iAccountUserServiceUserService.queryVerifyStatus(new InterfaceC796550V6k() { // from class: X.107S
                        @Override // X.InterfaceC796550V6k
                        public final void LLJ(int i, String str) {
                            if (i == 2) {
                                identityItemModule2.LIZ().LIZJ();
                            }
                        }
                    }, false);
                }
            }
        });
    }

    @Override // X.C107W, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIIJJI(this, view);
        } else {
            OperateMonitor.onClick(view, IdentityItemModule.class.getName());
            LJIIJJI(this, view);
        }
    }

    @Override // X.C107W
    public final void LJI(User user) {
        String uniqueId;
        Intrinsics.checkNotNullParameter(user, "user");
        LIZJ().setLeftText(LJ(R.string.__res_0x7f1105e2));
        LIZJ().setHintText("");
        ProfileEditItemView profileEditItemViewLIZJ = LIZJ();
        if (TextUtils.isEmpty(user.getUniqueId())) {
            uniqueId = user.getShortId();
        } else {
            uniqueId = user.getUniqueId();
        }
        profileEditItemViewLIZJ.setRightText(uniqueId);
        LJII("edit_profile_id_show");
    }

    public static void LJIIJJI(final IdentityItemModule identityItemModule, View view) {
        boolean z;
        String simpleName;
        FragmentManager supportFragmentManager;
        identityItemModule.LJII("edit_profile_id_click");
        int iAbs = Math.abs((int) ((new Date().getTime() - new Date(AccountProxyService.userService().getCurUser().getHandleModified() * 1000).getTime()) / 86400000));
        String string = identityItemModule.LIZJ().getTextRight().toString();
        if (iAbs > 30) {
            z = true;
        } else {
            z = false;
        }
        ProfileEditIdFragment profileEditIdFragmentNewInstance = ProfileEditIdFragment.newInstance(z, string);
        profileEditIdFragmentNewInstance.setUserVisibleHint(true);
        profileEditIdFragmentNewInstance.setOnIdUpdatedListener(new C107V() { // from class: X.107T
            @Override // X.C107V
            public final void LIZ(String str) {
                if (str != null) {
                    this.LIZ.LIZ().LJIIIIZZ(str);
                }
            }
        });
        FragmentActivity activity = identityItemModule.LIZIZ().getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            profileEditIdFragmentNewInstance.show(supportFragmentManager, "IdEditDialog");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(identityItemModule.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.mod.IdentityItemModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_IdentityItemModule_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
