package com.ss.android.ugc.aweme.sandbox.activity;

import X.AbstractC21421318lc;
import X.C1252804oV;
import X.C1261510ip8;
import X.C1261570ipE;
import Y.ACallableS431S0100000_44;
import android.net.Uri;
import android.view.KeyEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class DebugScanAuthActivity extends BaseScanAuthActivity {
    public static final /* synthetic */ int g = 0;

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

    @Override // com.ss.android.ugc.aweme.sandbox.activity.BaseScanAuthActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.san.act.DebugScanAuthActivity", "com_ss_android_ugc_aweme_sandbox_activity_DebugScanAuthActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.san.act.DebugScanAuthActivity", "com_ss_android_ugc_aweme_sandbox_activity_DebugScanAuthActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.sandbox.activity.BaseScanAuthActivity
    public final void X3() {
        Uri data = getIntent().getData();
        this.d = data;
        if (data == null) {
            ALog.e("DebugScanAuthActivity", "bad case ,no uri data,finish it");
            return;
        }
        final Uri uri = this.d;
        this.e = new AbstractC21421318lc(uri) { // from class: X.18lZ
            public final Integer LJIIIZ;
            public final Integer LJIIJ;

            @Override // X.AbstractC21421318lc
            public final int LIZ() {
                Integer num = this.LJIIJ;
                if (num != null) {
                    return num.intValue();
                }
                return 1;
            }

            @Override // X.AbstractC21421318lc
            public final int LIZIZ() {
                Integer num = this.LJIIIZ;
                if (num != null) {
                    return num.intValue();
                }
                return 1;
            }

            @Override // X.AbstractC21421318lc
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DebugScanAuthInfo");
                sb.append(super.toString());
                return StringBuilderCache.release(sb);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                Integer numValueOf;
                super(uri);
                Intrinsics.checkNotNullParameter(uri, "uri");
                String queryParameter = uri.getQueryParameter("didType");
                if (queryParameter != null) {
                    numValueOf = Integer.valueOf(Integer.parseInt(queryParameter));
                } else {
                    numValueOf = null;
                }
                this.LJIIIZ = numValueOf;
                String queryParameter2 = uri.getQueryParameter("appType");
                this.LJIIJ = queryParameter2 != null ? Integer.valueOf(Integer.parseInt(queryParameter2)) : null;
            }
        };
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initData, origin: ");
        sb.append(this.d.toString());
        sb.append(", authInfo:  ");
        sb.append(this.e);
        ALog.i("DebugScanAuthActivity", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.sandbox.activity.BaseScanAuthActivity
    public final C1252804oV Y3() {
        String str;
        Task.callInBackground(new ACallableS431S0100000_44(this, 11));
        if (this.e.LIZ() != 2 && this.e.LIZ() != 7) {
            str = "小程序";
        } else {
            str = "小游戏";
        }
        return C1252804oV.vV(String.format(getString(R.string.__res_0x7f1106c2), str), String.format(getString(R.string.__res_0x7f1106d4), str));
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
