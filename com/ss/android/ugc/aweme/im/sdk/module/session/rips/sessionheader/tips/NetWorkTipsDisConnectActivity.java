package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1497205mp;
import X.C1497305mq;
import X.C1865690yXc;
import X.InterfaceC1847080y3b;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.KeyEvent;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImMessageTabShowLoadingSetting;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public final class NetWorkTipsDisConnectActivity extends AppCompatActivity {
    public LinearLayout a;

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.mod.ses.ri.ses8.tip.NetWorkTipsDisConnectActivity", "com_ss_android_ugc_aweme_im_sdk_module_session_rips_sessionheader_tips_NetWorkTipsDisConnectActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.mod.ses.ri.ses8.tip.NetWorkTipsDisConnectActivity", "com_ss_android_ugc_aweme_im_sdk_module_session_rips_sessionheader_tips_NetWorkTipsDisConnectActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = NetWorkTipsDisConnectActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1bb4);
        this.a = (LinearLayout) findViewById(R.id.lpe);
        ((ImTextTitleBar) findViewById(R.id.title_bar)).setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.05mo
            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void R3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void S3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void T3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void U3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void V3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void W3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void X3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void Y3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZIZ() {
                this.LIZ.finish();
            }
        });
        C1497205mp[] c1497205mpArrLIZIZ = ((C1497305mq) ImMessageTabShowLoadingSetting.LIZIZ.getValue()).LIZIZ();
        if (c1497205mpArrLIZIZ != null) {
            for (C1497205mp c1497205mp : c1497205mpArrLIZIZ) {
                DuxTextView duxTextView = new DuxTextView(this, null, 0);
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.TextPrimary));
                duxTextView.setTextSize(2, 17.0f);
                AhaUtil.Companion.getClass();
                duxTextView.setLineHeight(C1865690yXc.LIZ(20.0f));
                String strLIZIZ = c1497205mp.LIZIZ();
                String[] strArrLIZ = c1497205mp.LIZ();
                if (strLIZIZ != null && strArrLIZ != null) {
                    SpannableString spannableString = new SpannableString(strLIZIZ);
                    Iterator it = ArrayIteratorKt.iterator(strArrLIZ);
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLIZIZ, str, 0, false, 6, (Object) null);
                        while (iIndexOf$default != -1) {
                            int length = iIndexOf$default + str.length();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), iIndexOf$default, length, 33);
                            iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLIZIZ, str, length, false, 4, (Object) null);
                        }
                    }
                    duxTextView.setText(spannableString);
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                AhaUtil.Companion.getClass();
                layoutParams.setMarginEnd(C1865690yXc.LIZ(8.0f));
                layoutParams.setMarginStart(C1865690yXc.LIZ(8.0f));
                layoutParams.topMargin = C1865690yXc.LIZ(16.0f);
                LinearLayout linearLayout = this.a;
                if (linearLayout != null) {
                    linearLayout.addView(duxTextView, layoutParams);
                }
            }
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.fitsSystemWindows(true);
        immersionBarWith.statusBarDarkFont(!PlatformAbility.LIZIZ.getApplication().isNightMode());
        immersionBarWith.init();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), NetWorkTipsDisConnectActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
