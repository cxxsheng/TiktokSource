package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0GR3;
import X.C0GR4;
import X.C0GX3;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2273761DsR;
import X.C714340RtN;
import X.InterfaceC709770Rm0;
import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.EnableLargeTransactionNotReplaceIntent;
import com.ss.android.ugc.aweme.publish.PublishPageAnimation;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishPreviewRootScene;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImagesPublishPreviewActivity extends AppCompatActivity implements C0GX3 {
    public static final /* synthetic */ int f = 0;
    public ImagesPublishPreviewRootScene a;
    public PublishPageAnimation d;
    public final List<C0GR3> b = new ArrayList();
    public final List<C0GR4> c = new ArrayList();
    public final Intent e = new Intent();

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        PublishPageAnimation publishPageAnimation = this.d;
        if (publishPageAnimation != null) {
            publishPageAnimation.LIZJ(this);
        }
    }

    public final Intent W3() {
        if (EnableLargeTransaction.LIZ() && EnableLargeTransactionNotReplaceIntent.LIZ() && this.e.getExtras() != null) {
            return this.e;
        }
        Intent intent = getIntent();
        Intrinsics.checkNotNull(intent);
        return intent;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LIZ(this);
        }
    }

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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.ImagesPublishPreviewActivity", "com_ss_android_ugc_aweme_shortvideo_ui_ImagesPublishPreviewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.ui.ImagesPublishPreviewActivity", "com_ss_android_ugc_aweme_shortvideo_ui_ImagesPublishPreviewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0GX3
    public final void LJJIJIIJIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((ArrayList) this.b).contains(listener)) {
            ((ArrayList) this.b).remove(listener);
        }
    }

    @Override // X.C0GX3
    public final void LJJLIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.b).contains(listener)) {
            ((ArrayList) this.b).add(listener);
        }
    }

    @Override // X.C0GX3
    public final void LJL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.b).contains(listener)) {
            ((ArrayList) this.b).add(0, listener);
        }
    }

    @Override // X.C0GX3
    public final void LLIIZ(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.c).contains(listener)) {
            ((ArrayList) this.c).add(listener);
        }
    }

    @Override // X.C0GX3
    public final void X(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((ArrayList) this.c).contains(listener)) {
            ((ArrayList) this.c).add(listener);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ImagesPublishPreviewActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 128);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 1024);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0106);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            Intent intent = getIntent();
            Intent intent2 = this.e;
            largeTransaction.getClass();
            LargeTransaction.LIZLLL(this, intent, intent2, bundle, true);
        }
        Intent intent3 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent3, "getIntent(...)");
        this.d = C714340RtN.LIZ(intent3);
        AlsDSLKt.LJIIIZ(this);
        ImagesPublishPreviewRootScene imagesPublishPreviewRootScene = new ImagesPublishPreviewRootScene();
        this.a = imagesPublishPreviewRootScene;
        imagesPublishPreviewRootScene.A = W3();
        C2273761DsR c2273761DsR = new C2273761DsR(this, ImagesPublishPreviewRootScene.class);
        c2273761DsR.LJ = R.id.hhk;
        c2273761DsR.LJI = new InterfaceC709770Rm0() { // from class: X.0RtM
            @Override // X.InterfaceC709770Rm0
            public final Scene LIZ(ClassLoader classLoader, String str, Bundle bundle2) {
                if (TextUtils.equals(ImagesPublishPreviewRootScene.class.getName(), str)) {
                    ImagesPublishPreviewRootScene imagesPublishPreviewRootScene2 = this.LIZ.a;
                    if (imagesPublishPreviewRootScene2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("imagesPublishPreviewRootScene");
                    } else {
                        return imagesPublishPreviewRootScene2;
                    }
                }
                return null;
            }
        };
        c2273761DsR.LJFF = false;
        c2273761DsR.LJIIIIZZ = false;
        c2273761DsR.LIZ();
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle outState, PersistableBundle outPersistentState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Intrinsics.checkNotNullParameter(outPersistentState, "outPersistentState");
        super.onSaveInstanceState(outState, outPersistentState);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            W3();
            largeTransaction.getClass();
            LargeTransaction.LJIIL(this, outState);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ImagesPublishPreviewActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            if (((C0GR3) it.next()).onKeyDown(i, keyEvent)) {
                return true;
            }
        }
        if (i == 4) {
            ImagesPublishPreviewRootScene imagesPublishPreviewRootScene = this.a;
            if (imagesPublishPreviewRootScene == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imagesPublishPreviewRootScene");
                imagesPublishPreviewRootScene = null;
            }
            imagesPublishPreviewRootScene.LLJJL("slide", false);
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("ImagesPublishPreviewActivity");
        }
        super.onActivityResult(i, i2, intent);
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext() && !((C0GR4) it.next()).onActivityResult(i, i2, intent)) {
        }
        SceneContextTracker.pop(zPush);
    }
}
