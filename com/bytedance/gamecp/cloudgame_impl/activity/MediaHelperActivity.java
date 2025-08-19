package com.bytedance.gamecp.cloudgame_impl.activity;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C197347123a;
import android.net.Uri;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.KeyEvent;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts$GetContent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.gamecp.host_api.cloudgame.CGUploadMediaType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MediaHelperActivity extends AppCompatActivity {
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLowMemory, ");
        sb.append(this);
        C197347123a.LIZLLL("CGMediaHelperActivity", StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause, ");
        sb.append(this);
        C197347123a.LIZLLL("CGMediaHelperActivity", StringBuilderCache.release(sb));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy, ");
        sb.append(this);
        sb.append(", ");
        sb.append(isFinishing());
        C197347123a.LIZLLL("CGMediaHelperActivity", StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume, ");
        sb.append(this);
        C197347123a.LIZLLL("CGMediaHelperActivity", StringBuilderCache.release(sb));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart, ");
        sb.append(this);
        C197347123a.LIZLLL("CGMediaHelperActivity", StringBuilderCache.release(sb));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStop, ");
        sb.append(this);
        C197347123a.LIZLLL("CGMediaHelperActivity", StringBuilderCache.release(sb));
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.act.MediaHelperActivity", "com_bytedance_gamecp_cloudgame_impl_activity_MediaHelperActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.g.cl.act.MediaHelperActivity", "com_bytedance_gamecp_cloudgame_impl_activity_MediaHelperActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSaveInstanceState, ");
        sb.append(this);
        C197347123a.LIZLLL("CGMediaHelperActivity", StringBuilderCache.release(sb));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTrimMemory, ");
        sb.append(i);
        sb.append(", ");
        sb.append(this);
        C197347123a.LIZLLL("CGMediaHelperActivity", StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        String name = MediaHelperActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        final int intExtra = getIntent().getIntExtra("mediaType", 0);
        String stringExtra = getIntent().getStringExtra("gameId");
        if (stringExtra == null) {
            stringExtra = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate ");
        sb.append(this);
        sb.append(", mediaType=");
        sb.append(intExtra);
        sb.append(", gameId=");
        sb.append(stringExtra);
        C197347123a.LIZLLL("CGMediaHelperActivity", StringBuilderCache.release(sb));
        ActivityResultContracts$GetContent activityResultContracts$GetContent = new ActivityResultContracts$GetContent();
        ActivityResultCallback<Uri> activityResultCallback = new ActivityResultCallback<Uri>() { // from class: X.0wLc
            public AsyncContext _async_context;

            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Uri uri) {
                Uri uri2 = uri;
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(uri2);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Uri uri) {
                if (uri != null) {
                    try {
                        this.LIZ.getApplication().getContentResolver().takePersistableUriPermission(uri, 1);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.g.cl.act.MediaHelperActivity$onCreate$resultLauncher$1", "com_bytedance_gamecp_cloudgame_impl_activity_MediaHelperActivity$onCreate$resultLauncher$1_fork_by_transmit_onActivityResult", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                C1478570oTE.LIZ().LIZIZ(new C1781380wLd(intExtra, uri));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onActivityResult uri=");
                sb2.append(uri);
                C197347123a.LIZLLL("CGMediaHelperActivity", StringBuilderCache.release(sb2));
                this.LIZ.finish();
            }
        };
        CallbackContextCarrier.captureAndSet(activityResultCallback);
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(activityResultContracts$GetContent, activityResultCallback);
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        CGUploadMediaType.Companion.getClass();
        if (intExtra == CGUploadMediaType.IMAGE.getType()) {
            str = "image/*";
        } else if (intExtra == CGUploadMediaType.VIDEO.getType()) {
            str = "video/*";
        } else {
            str = "application/json";
        }
        activityResultLauncherRegisterForActivityResult.launch(str);
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        super.onRestoreInstanceState(bundle, persistableBundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRestoreInstanceState, ");
        sb.append(this);
        C197347123a.LIZLLL("CGMediaHelperActivity", StringBuilderCache.release(sb));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MediaHelperActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle outState, PersistableBundle outPersistentState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Intrinsics.checkNotNullParameter(outPersistentState, "outPersistentState");
        super.onSaveInstanceState(outState, outPersistentState);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSaveInstanceState, ");
        sb.append(this);
        C197347123a.LIZLLL("CGMediaHelperActivity", StringBuilderCache.release(sb));
    }
}
