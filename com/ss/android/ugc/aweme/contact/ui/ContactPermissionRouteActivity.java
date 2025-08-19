package com.ss.android.ugc.aweme.contact.ui;

import X.C0W32;
import X.C1146250fpE;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C19343610fH;
import X.C780060Uc5;
import X.InterfaceC19353310gq;
import X.InterfaceC19355810hF;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.contact.ui.ContactPermissionRouteActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ContactPermissionRouteActivity extends AmeSSActivity {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 398));
    public Bundle b;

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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.con21.ui.ContactPermissionRouteActivity", "com_ss_android_ugc_aweme_contact_ui_ContactPermissionRouteActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.con21.ui.ContactPermissionRouteActivity", "com_ss_android_ugc_aweme_contact_ui_ContactPermissionRouteActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        String name = ContactPermissionRouteActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0a8f);
        Intent intent = getIntent();
        String str = null;
        if (intent != null) {
            stringExtra = intent.getStringExtra("task_token");
        } else {
            stringExtra = null;
        }
        Intent intent2 = getIntent();
        if (intent2 != null) {
            stringExtra2 = intent2.getStringExtra("activity_id");
        } else {
            stringExtra2 = null;
        }
        Intent intent3 = getIntent();
        if (intent3 != null) {
            stringExtra3 = intent3.getStringExtra(MiPushMessage.KEY_TOPIC);
        } else {
            stringExtra3 = null;
        }
        Bundle bundle2 = new Bundle();
        if (StringUtilsKt.isNonNullOrEmpty(stringExtra)) {
            bundle2.putString("task_token", stringExtra);
        }
        if (StringUtilsKt.isNonNullOrEmpty(stringExtra)) {
            bundle2.putString("activity_id", stringExtra2);
        }
        if (StringUtilsKt.isNonNullOrEmpty(stringExtra)) {
            bundle2.putString(MiPushMessage.KEY_TOPIC, stringExtra3);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task_token=");
        sb.append(stringExtra);
        sb.append(", activityId=");
        sb.append(stringExtra2);
        sb.append(", topic=");
        sb.append(stringExtra3);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enter ContactPermissionRouteActivity, ");
        sb2.append(strRelease);
        C780060Uc5.LIZ("pineapple_contact", StringBuilderCache.release(sb2));
        this.b = bundle2;
        if (!HeliosOptimize.shouldSkip(102607, this)) {
            Object[] objArr = new Object[0];
            if (!HeliosOptimize.shouldSkip(102607, this, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(1431590000));
                extraInfo.setHashTokenValue(1431590000);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(102607, "com/ss/android/ugc/aweme/contact/ui/ContactPermissionRouteActivity", "checkPermission", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        if (Intrinsics.areEqual(this.a.getValue(), "task_page")) {
            str = "task_page";
        }
        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-familiar_task_request_contact_permission");
        tokenCertWith.auth("utxr");
        C1146250fpE c1146250fpE = new C1146250fpE();
        c1146250fpE.LIZJ((String) this.a.getValue());
        if (str != null && str.length() != 0) {
            c1146250fpE.LJ(str);
        }
        C0W32 c0w32 = new C0W32(this, tokenCertWith, c1146250fpE.LIZ());
        c0w32.LIZLLL = 3;
        c0w32.LJI = false;
        c0w32.LJFF = true;
        c0w32.LJII = true;
        c0w32.LJIIIIZZ = new InterfaceC19355810hF() { // from class: X.0W33
            @Override // X.InterfaceC19355810hF
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC19355810hF
            public final void LIZ() {
                if (!this.LIZ.isFinishing()) {
                    this.LIZ.finish();
                }
            }
        };
        c0w32.LJ = new InterfaceC19353310gq() { // from class: X.0W31
            @Override // X.InterfaceC19353310gq
            public final void onFail() {
            }

            @Override // X.InterfaceC19353310gq
            public final void onSuccess() {
                ContactPermissionRouteActivity contactPermissionRouteActivity = this.LIZ;
                String str2 = "task_page";
                if (!Intrinsics.areEqual(contactPermissionRouteActivity.a.getValue(), "task_page")) {
                    str2 = "empty";
                }
                InterfaceC19333710dg interfaceC19333710dgLIZ = C19343610fH.LIZIZ.LIZ();
                TokenCert tokenCertWith2 = TokenCert.Companion.with("bpea-familiar_task_enter_contact_activity");
                tokenCertWith2.auth("utxr");
                C1146250fpE c1146250fpE2 = new C1146250fpE();
                c1146250fpE2.LIZJ((String) contactPermissionRouteActivity.a.getValue());
                c1146250fpE2.LJ(str2);
                C821120W2x c821120W2x = new C821120W2x(contactPermissionRouteActivity, tokenCertWith2, c1146250fpE2.LIZ());
                c821120W2x.LJ = true;
                c821120W2x.LJFF = true;
                c821120W2x.LJI = true;
                Bundle bundle3 = contactPermissionRouteActivity.b;
                if (bundle3 != null) {
                    c821120W2x.LJII = bundle3;
                }
                interfaceC19333710dgLIZ.LJIIJ(c821120W2x.LIZ());
                this.LIZ.finish();
            }
        };
        C19343610fH.LIZIZ.LIZIZ().LJI(c0w32.LIZ());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ContactPermissionRouteActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
