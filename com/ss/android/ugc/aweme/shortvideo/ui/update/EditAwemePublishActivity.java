package com.ss.android.ugc.aweme.shortvideo.ui.update;

import X.C0TIX;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C433820Gsz;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EditAwemePublishActivity extends AppCompatActivity implements C0TIX {
    public EditAwemePublishFragment a;
    public DmtTextView b;
    public View c;

    @Override // X.C0TIX
    public final /* bridge */ /* synthetic */ View LLLLIIIILLL() {
        return null;
    }

    @Override // X.C0TIX
    public final void q1() {
        EditAwemePublishFragment editAwemePublishFragment = this.a;
        if (editAwemePublishFragment != null) {
            editAwemePublishFragment.uV();
        }
    }

    @Override // X.C0TIX
    public final View LLLLLLJ() {
        DmtTextView dmtTextView = this.b;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDoneView");
            return null;
        }
        return dmtTextView;
    }

    @Override // X.C0TIX
    public final View getBackView() {
        View view = this.c;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBackView");
            return null;
        }
        return view;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        View view = this.c;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBackView");
            view = null;
        }
        view.performClick();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.upd.EditAwemePublishActivity", "com_ss_android_ugc_aweme_shortvideo_ui_update_EditAwemePublishActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.ui.upd.EditAwemePublishActivity", "com_ss_android_ugc_aweme_shortvideo_ui_update_EditAwemePublishActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        EditAwemePublishFragment editAwemePublishFragment;
        String name = EditAwemePublishActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (!IExternalService.Companion.isInjected()) {
            super.onCreate(bundle);
            finish();
            return;
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d019b);
        View viewFindViewById = findViewById(R.id.f_8_res_0x7f0a2d07);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.b = (DmtTextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.he7);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.c = viewFindViewById2;
        if (C433820Gsz.LIZ()) {
            findViewById(R.id.title).setVisibility(8);
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager != null) {
            Fragment fragmentFindFragmentById = supportFragmentManager.findFragmentById(R.id.hkp);
            Bundle extras = null;
            if (fragmentFindFragmentById instanceof EditAwemePublishFragment) {
                editAwemePublishFragment = (EditAwemePublishFragment) fragmentFindFragmentById;
            } else {
                editAwemePublishFragment = null;
            }
            this.a = editAwemePublishFragment;
            if (editAwemePublishFragment == null) {
                EditAwemePublishFragment editAwemePublishFragment2 = new EditAwemePublishFragment();
                this.a = editAwemePublishFragment2;
                Intent intent = getIntent();
                if (intent != null) {
                    extras = intent.getExtras();
                }
                editAwemePublishFragment2.setArguments(extras);
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                EditAwemePublishFragment editAwemePublishFragment3 = this.a;
                Intrinsics.checkNotNull(editAwemePublishFragment3);
                fragmentTransactionBeginTransaction.add(R.id.hkp, editAwemePublishFragment3);
                fragmentTransactionBeginTransaction.commit();
            }
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f061bd2);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), EditAwemePublishActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        EditAwemePublishFragment editAwemePublishFragment;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("EditAwemePublishActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.LJ(this, intent, null);
        }
        EditAwemePublishFragment editAwemePublishFragment2 = this.a;
        if (editAwemePublishFragment2 != null && editAwemePublishFragment2.isAdded() && (editAwemePublishFragment = this.a) != null) {
            editAwemePublishFragment.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }
}
