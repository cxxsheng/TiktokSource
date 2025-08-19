package com.ss.android.ugc.aweme.lite.douyinapi;

import X.C0VKO;
import X.C0VKW;
import X.C0VKZ;
import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.utils.LifecycleHelpersKt;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DouYinEntryActivity extends Activity {
    public final void LIZ() {
        finish();
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lit.douyinapi.DouYinEntryActivity", "com_ss_android_ugc_aweme_lite_douyinapi_DouYinEntryActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.lit.douyinapi.DouYinEntryActivity", "com_ss_android_ugc_aweme_lite_douyinapi_DouYinEntryActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        ExportedComposeEntry.onExportedActivityInlet(this);
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lit.douyinapi.DouYinEntryActivity", "INVOKESPECIAL_com_ss_android_ugc_aweme_lite_douyinapi_DouYinEntryActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        int i = C0VKZ.LIZJ;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        Bundle extras = intent.getExtras();
        if (extras == null) {
            LIZ();
            return;
        }
        int i2 = extras.getInt(C0VKZ.LJI);
        if (i2 == 0) {
            i2 = extras.getInt("_aweme_open_sdk_params_type");
        }
        if (i2 == C0VKZ.LJ) {
            AccountLog.LIZJ("openApi", "on send auth req");
        } else {
            if (i2 != C0VKZ.LJFF) {
                return;
            }
            LIZIZ(new C0VKO(extras));
        }
    }

    public final void LIZIZ(C0VKO c0vko) {
        boolean z;
        int i = c0vko.LIZ;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Lazy lazy = DouyinOpenCallbackManager.LIZ;
            for (Map.Entry entry : DouyinOpenCallbackManager.LIZ().entrySet()) {
                LifecycleHelpersKt.LIZIZ((LifecycleOwner) entry.getKey(), new ALambdaS544S0200000_19(entry, (Map.Entry<? extends LifecycleOwner, ? extends CopyOnWriteArrayList<C0VKW>>) c0vko, (C0VKO) 76));
            }
        } else if (i == -2) {
            for (Map.Entry entry2 : DouyinOpenCallbackManager.LIZ().entrySet()) {
                if (((LifecycleOwner) entry2.getKey()).getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
                    Iterator it = ((Iterable) entry2.getValue()).iterator();
                    while (it.hasNext()) {
                        ((C0VKW) it.next()).onCancel();
                    }
                }
            }
        } else {
            Lazy lazy2 = DouyinOpenCallbackManager.LIZ;
            for (Map.Entry entry3 : DouyinOpenCallbackManager.LIZ().entrySet()) {
                LifecycleHelpersKt.LIZIZ((LifecycleOwner) entry3.getKey(), new ALambdaS544S0200000_19(entry3, (Map.Entry<? extends LifecycleOwner, ? extends CopyOnWriteArrayList<C0VKW>>) c0vko, (C0VKO) 75));
            }
        }
        finish();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DouYinEntryActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
