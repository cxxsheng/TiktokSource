package com.ss.android.ugc.aweme.shortvideo.vechoosecover;

import X.C0T1S;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1546650qF2;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C718120RzT;
import X.InterfaceC718180RzZ;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.Window;
import androidx.activity.result.ActivityResultCaller;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImagesChooseCoverActivity extends AppCompatActivity implements C0T1S {
    public static final /* synthetic */ int d = 0;
    public Fragment a;
    public final C718120RzT b;
    public final Lazy c;

    @Override // X.C0T1S
    public final PublishData LLLLIILLL() {
        return (PublishData) this.c.getValue();
    }

    public final boolean W3() {
        if (getIntent().hasExtra("KEY_IMAGE_PUBLISH_EDIT_MODEL")) {
            return true;
        }
        return false;
    }

    @Override // android.app.Activity
    public final void finish() {
        ImagesChooseCoverFragment imagesChooseCoverFragment;
        super.finish();
        Fragment fragment = this.a;
        if ((fragment instanceof ImagesChooseCoverFragment) && (imagesChooseCoverFragment = (ImagesChooseCoverFragment) fragment) != null) {
            imagesChooseCoverFragment.finish();
        }
        overridePendingTransition(R.anim.bottom_in, R.anim.bottom_out);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        ActivityResultCaller activityResultCaller = this.a;
        if (activityResultCaller != null && (activityResultCaller instanceof InterfaceC718180RzZ)) {
            Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.vechoosecover.OnBackPressable");
            ((InterfaceC718180RzZ) activityResultCaller).kw(new ALambdaS901S0100000_17(this, 204));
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

    public ImagesChooseCoverActivity() {
        C2268221DjV.LIZ().LJIIZILJ().LJJIJIL();
        this.b = new C718120RzT(new ALambdaS848S0100000_17(this, 236));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 235));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.vec1.ImagesChooseCoverActivity", "com_ss_android_ugc_aweme_shortvideo_vechoosecover_ImagesChooseCoverActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.vec1.ImagesChooseCoverActivity", "com_ss_android_ugc_aweme_shortvideo_vechoosecover_ImagesChooseCoverActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        if (!W3()) {
            this.b.LJ(this, outState);
        }
    }

    @Override // X.C0T1S
    public final void LLLIILIL(boolean z) {
        int i;
        Intent intent = new Intent();
        PublishData publishDataLLLLIILLL = LLLLIILLL();
        if (publishDataLLLLIILLL instanceof EditModelPublishData) {
            intent.putExtra("KEY_IMAGE_COVER_CHOOSE_RESULT", (Serializable) ((EditModelPublishData) publishDataLLLLIILLL).getEditModel());
        } else if (publishDataLLLLIILLL instanceof CreationDataPublishData) {
            CreationData creationData = ((CreationDataPublishData) publishDataLLLLIILLL).getCreationData();
            Intrinsics.checkNotNull(creationData, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("KEY_IMAGE_COVER_CHOOSE_RESULT", (Parcelable) creationData);
        } else {
            throw new IllegalStateException();
        }
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        if (!W3() && EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJII(this, i, intent);
        } else {
            setResult(i, intent);
        }
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Window window;
        String name = ImagesChooseCoverActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (!W3()) {
            this.b.LIZLLL(this, bundle);
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 128);
        getWindow().setSoftInputMode(32);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d017a);
        if (!C1546650qF2.LIZ(this) && (window = getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), MessageConstant.MessageType.MESSAGE_LAUNCH_ALARM);
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f061bd2);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
        C2317371Fga.LJ();
        Bundle bundle2 = new Bundle();
        if (!W3()) {
            C718120RzT c718120RzT = this.b;
            c718120RzT.getClass();
            bundle2.putString("enter_from", c718120RzT.LIZJ().getStringExtra("enter_from"));
        } else {
            bundle2.putString("enter_from", getIntent().getStringExtra("enter_from"));
        }
        if (bundle != null && getSupportFragmentManager().findFragmentByTag("images_cover") == null) {
            this.a = getSupportFragmentManager().findFragmentByTag("images_cover");
        } else {
            this.a = new ImagesChooseCoverFragment();
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            Fragment fragment = this.a;
            Intrinsics.checkNotNull(fragment);
            fragmentTransactionBeginTransaction.add(R.id.oio, fragment, "images_cover");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        Fragment fragment2 = this.a;
        if (fragment2 != null) {
            Intrinsics.checkNotNull(fragment2);
            fragment2.setArguments(bundle2);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ImagesChooseCoverActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
