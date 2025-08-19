package com.ss.android.ugc.aweme.qrcode.view;

import X.C1261510ip8;
import X.C1261570ipE;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;

/* loaded from: classes23.dex */
public class TextQRCodeActivity extends AmeSSActivity {
    public static final /* synthetic */ int g = 0;
    public View a;
    public TextView b;
    public String c;
    public View d;
    public View e;
    public DmtTextView f;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.qr.v.TextQRCodeActivity", "com_ss_android_ugc_aweme_qrcode_view_TextQRCodeActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.qr.v.TextQRCodeActivity", "com_ss_android_ugc_aweme_qrcode_view_TextQRCodeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0089  */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r4) {
        /*
            r3 = this;
            java.lang.Class r0 = r3.getClass()
            java.lang.String r2 = r0.getName()
            androidx.fragment.app.FixSpecialEffectControllerSetting r0 = androidx.fragment.app.FixSpecialEffectControllerSetting.INSTANCE
            java.util.List r1 = r0.getActivityList()
            if (r1 == 0) goto L23
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L23
            boolean r0 = r1.contains(r2)
            if (r0 == 0) goto L23
            androidx.fragment.app.FragmentManager r0 = r3.getSupportFragmentManager()
            androidx.fragment.app.IgnoreAttachWindowSpecialEffectController.setController(r0)
        L23:
            super.onCreate(r4)
            r0 = 2131558766(0x7f0d016e, float:1.8742857E38)
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(r3, r0)
            r0 = 2131379272(0x7f0a4448, float:1.83788E38)
            android.view.View r0 = r3.findViewById(r0)
            r3.e = r0
            r0 = 2131400835(0x7f0a9883, float:1.8422535E38)
            android.view.View r0 = r3.findViewById(r0)
            r3.a = r0
            r0 = 2131408395(0x7f0ab60b, float:1.8437868E38)
            android.view.View r0 = r3.findViewById(r0)
            r3.d = r0
            r0 = 2131399142(0x7f0a91e6, float:1.8419101E38)
            android.view.View r0 = r3.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r3.b = r0
            android.view.View r1 = r3.a
            r0 = 8
            r1.setVisibility(r0)
            r0 = 2131409677(0x7f0abb0d, float:1.8440469E38)
            android.view.View r0 = r3.findViewById(r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r0
            r3.f = r0
            android.content.Intent r1 = r3.getIntent()
            if (r1 == 0) goto L72
            java.lang.String r0 = "intent_extra_content"
            java.lang.String r0 = r1.getStringExtra(r0)
            r3.c = r0
        L72:
            android.widget.TextView r1 = r3.b
            java.lang.String r0 = r3.c
            r1.setText(r0)
            java.lang.String r1 = r3.c
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto Lb2
            java.lang.String r0 = "aweme://webview/"
            boolean r0 = r1.startsWith(r0)
            if (r0 == 0) goto Lb2
        L89:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r3.f
            android.content.res.Resources r1 = r3.getResources()
            r0 = 2131851147(0x7f11778b, float:1.9335876E38)
            java.lang.CharSequence r0 = r1.getText(r0)
            r2.setText(r0)
        L99:
            android.view.View r2 = r3.d
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 3615(0xe1f, float:5.066E-42)
            r1.<init>(r3, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            android.view.View r2 = r3.e
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 3616(0xe20, float:5.067E-42)
            r1.<init>(r3, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            return
        Lb2:
            java.lang.String r1 = r3.c
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L99
            java.lang.String r0 = "snssdk1128"
            boolean r0 = r1.startsWith(r0)
            if (r0 != 0) goto L89
            java.lang.String r0 = "snssdk2329"
            boolean r0 = r1.startsWith(r0)
            if (r0 != 0) goto L89
            java.lang.String r0 = "sslocal"
            boolean r0 = r1.startsWith(r0)
            if (r0 == 0) goto L99
            goto L89
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.qrcode.view.TextQRCodeActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
