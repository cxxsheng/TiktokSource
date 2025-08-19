package com.ss.android.ugc.aweme.fund.base;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1298230jmM;
import X.C1AYN;
import X.InterfaceC1297880jln;
import X.InterfaceC1297890jlo;
import X.InterfaceC1726300uun;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.fund.base.RedPacketFullEmojiActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class RedPacketFullEmojiActivity extends AmeActivity {
    public static C1298230jmM e;
    public boolean b;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 266));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 265));

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        X3("play back pressed", false);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        e = null;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(true);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.ba.red14", "com_ss_android_ugc_aweme_fund_base_RedPacketFullEmojiActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fun.ba.red14", "com_ss_android_ugc_aweme_fund_base_RedPacketFullEmojiActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        String str;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (!this.b) {
            this.b = true;
            try {
                InterfaceC1297880jln interfaceC1297880jln = (InterfaceC1297880jln) this.d.getValue();
                if (interfaceC1297880jln != null) {
                    C1298230jmM c1298230jmM = e;
                    if (c1298230jmM != null) {
                        str = c1298230jmM.LIZ;
                    } else {
                        str = null;
                    }
                    Intrinsics.checkNotNull(str);
                    interfaceC1297880jln.LIZ(str, new InterfaceC1726300uun() { // from class: X.0jlm
                        @Override // X.InterfaceC1726300uun
                        public final void LIZ() {
                            this.LIZ.X3("success", true);
                        }

                        @Override // X.InterfaceC1726300uun
                        public final void LIZJ() {
                            this.LIZ.X3("play error", false);
                        }

                        @Override // X.InterfaceC1726300uun
                        public final void LIZIZ() {
                            InterfaceC1297890jlo interfaceC1297890jlo;
                            ((ViewStub) this.LIZ.c.getValue()).setVisibility(0);
                            C1298230jmM c1298230jmM2 = RedPacketFullEmojiActivity.e;
                            if (c1298230jmM2 != null && (interfaceC1297890jlo = c1298230jmM2.LIZLLL) != null) {
                                interfaceC1297890jlo.LJ();
                            }
                        }
                    });
                    return;
                }
                X3("emojiPlayer is null", false);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fun.ba.red14", "com_ss_android_ugc_aweme_fund_base_RedPacketFullEmojiActivity__onResume$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                X3(String.valueOf(e2.getMessage()), false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        InterfaceC1297890jlo interfaceC1297890jlo;
        String name = RedPacketFullEmojiActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0151);
        C1298230jmM c1298230jmM = e;
        String str2 = null;
        if (c1298230jmM != null) {
            str = c1298230jmM.LIZ;
        } else {
            str = null;
        }
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            try {
                InterfaceC1297880jln interfaceC1297880jln = (InterfaceC1297880jln) this.d.getValue();
                if (interfaceC1297880jln != null) {
                    C1298230jmM c1298230jmM2 = e;
                    if (c1298230jmM2 != null) {
                        str2 = c1298230jmM2.LIZ;
                    }
                    Intrinsics.checkNotNull(str2);
                    interfaceC1297880jln.LIZIZ(str2, new ALambdaS912S0100000_28(this, 144), new ALambdaS965S0100000_28(this, 12));
                    return;
                }
                return;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fun.ba.red14", "com_ss_android_ugc_aweme_fund_base_RedPacketFullEmojiActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                String message = e2.getMessage();
                if (message != null) {
                    C1AYN.LJII(message, false, e);
                }
                C1298230jmM c1298230jmM3 = e;
                if (c1298230jmM3 != null && (interfaceC1297890jlo = c1298230jmM3.LIZLLL) != null) {
                    interfaceC1297890jlo.LIZ(false);
                    return;
                }
                return;
            }
        }
        X3("emojiSourceName is null or empty", false);
    }

    public final void X3(String str, boolean z) {
        InterfaceC1297890jlo interfaceC1297890jlo;
        C1AYN.LJII(str, z, e);
        C1298230jmM c1298230jmM = e;
        if (c1298230jmM != null && (interfaceC1297890jlo = c1298230jmM.LIZLLL) != null) {
            interfaceC1297890jlo.LIZ(z);
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), RedPacketFullEmojiActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
