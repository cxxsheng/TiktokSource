package com.ss.android.ugc.aweme.im.business.chat.root;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1754270vdu;
import X.InterfaceC1738450vEO;
import X.InterfaceC1738540vEX;
import X.InterfaceC1752770vbU;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.root.HalfChatRoomActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class HalfChatRoomActivity extends ChatRoomActivity {
    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity, X.ActivityC1738430vEM, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "chat_room_half";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        InterfaceC1738450vEO interfaceC1738450vEO = this.e;
        if (interfaceC1738450vEO != null && interfaceC1738450vEO.N4()) {
            return;
        }
        this.e.w(true);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity, X.ActivityC1738430vEM, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.roo.HalfChatRoomActivity", "com_ss_android_ugc_aweme_im_business_chat_root_HalfChatRoomActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.cha.roo.HalfChatRoomActivity", "com_ss_android_ugc_aweme_im_business_chat_root_HalfChatRoomActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        super.setTheme(R.style.__res_0x7f1201a9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.fragment.app.FragmentTransaction, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // X.ActivityC1738430vEM
    public final void X3(boolean z) {
        if (this.f.getLoadingByHalfScreen()) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("HALF_CHAT_ROOM_FRAGMENT_TAG");
            InterfaceC1738450vEO interfaceC1738450vEO = fragmentFindFragmentByTag;
            if (fragmentFindFragmentByTag == null || z) {
                RipsHalfChatRoomFragment ripsHalfChatRoomFragment = new RipsHalfChatRoomFragment();
                Bundle bundle = new Bundle();
                bundle.putSerializable("key_session_info", this.f);
                ripsHalfChatRoomFragment.setArguments(bundle);
                interfaceC1738450vEO = ripsHalfChatRoomFragment;
            }
            this.e = interfaceC1738450vEO;
            ?? BeginTransaction = supportFragmentManager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(BeginTransaction, "beginTransaction(...)");
            BeginTransaction.replace(R.id.hkp, interfaceC1738450vEO, "HALF_CHAT_ROOM_FRAGMENT_TAG");
            BeginTransaction.commitAllowingStateLoss();
            ((InterfaceC1738540vEX) interfaceC1738450vEO).CL(new InterfaceC1752770vbU() { // from class: X.0vER
                @Override // X.InterfaceC1752770vbU
                public final void onHalfChatExpandStart() {
                }

                @Override // X.InterfaceC1752770vbU
                public final boolean onHalfChatRoomCloseEnd() {
                    this.a.finish();
                    return true;
                }

                @Override // X.InterfaceC1752770vbU
                public final void onHalfChatExpandFinish() {
                    HalfChatRoomActivity halfChatRoomActivity = this.a;
                    if (halfChatRoomActivity != null) {
                        ImmersionBar immersionBarWith = ImmersionBar.with(halfChatRoomActivity);
                        immersionBarWith.autoDarkModeEnable(true);
                        immersionBarWith.statusBarColor(R.color.BGPrimary);
                        immersionBarWith.fitsSystemWindows(true);
                        immersionBarWith.init();
                    }
                }

                @Override // X.InterfaceC1752770vbU
                public final void onHalfChatRoomCloseStart() {
                    HalfChatRoomActivity halfChatRoomActivity = this.a;
                    if (halfChatRoomActivity != null) {
                        ImmersionBar immersionBarWith = ImmersionBar.with(halfChatRoomActivity);
                        immersionBarWith.autoDarkModeEnable(true);
                        immersionBarWith.statusBarColor(R.color.transparent);
                        immersionBarWith.fitsSystemWindows(true);
                        immersionBarWith.transparentBar();
                        immersionBarWith.init();
                    }
                }
            });
            return;
        }
        super.X3(z);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity, X.ActivityC1738430vEM, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = HalfChatRoomActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (C1754270vdu.LJI().LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 3);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        }
        super.onCreate(bundle);
        StatusBarUtils.setTranslucent(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setBackgroundResource(R.drawable.im_bg_chat_room_transparent);
        overridePendingTransition(0, 0);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), HalfChatRoomActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
