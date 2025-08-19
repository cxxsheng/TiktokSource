package com.ss.android.ugc.jingxuan.preview;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C2273661DsH;
import X.C2274291DtI;
import X.InterfaceC709770Rm0;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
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
import com.gyf.barlibrary.BarHide;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.EnableLargeTransactionNotReplaceIntent;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.jingxuan.preview.PreviewRootScene;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS95S0400000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class JingxuanPreviewActivity extends AppCompatActivity {
    public final Intent a = new Intent();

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
                CatcherTrace.reportThrowable(th, "c.s.a.u.jin1.pre2.JingxuanPreviewActivity", "com_ss_android_ugc_jingxuan_preview_JingxuanPreviewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.jin1.pre2.JingxuanPreviewActivity", "com_ss_android_ugc_jingxuan_preview_JingxuanPreviewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        if (EnableLargeTransaction.LIZ()) {
            Intent intent2 = new Intent();
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LIZLLL(this, intent, intent2, null, true);
            if (EnableLargeTransactionNotReplaceIntent.LIZ() && intent2.getExtras() != null) {
                intent = intent2;
            }
        }
        super.onNewIntent(intent);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            if (!EnableLargeTransaction.LIZ() || !EnableLargeTransactionNotReplaceIntent.LIZ() || this.a.getExtras() == null) {
                Intrinsics.checkNotNull(getIntent());
            }
            largeTransaction.getClass();
            LargeTransaction.LJIIL(this, outState);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        InfiniCoverEditData infiniCoverEditData;
        ReeditData reeditData;
        Object obj;
        String name = JingxuanPreviewActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.hideBar(BarHide.FLAG_HIDE_BAR);
        immersionBarWith.init();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d010b);
        Parcelable parcelableExtra = getIntent().getParcelableExtra("jignxuan_cover_data");
        Boolean bool = null;
        if (parcelableExtra instanceof InfiniCoverEditData) {
            infiniCoverEditData = (InfiniCoverEditData) parcelableExtra;
        } else {
            infiniCoverEditData = null;
        }
        Parcelable parcelableExtra2 = getIntent().getParcelableExtra("jignxuan_reedit_param_data");
        if (parcelableExtra2 instanceof ReeditData) {
            reeditData = (ReeditData) parcelableExtra2;
        } else {
            reeditData = null;
        }
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            obj = extras.get("jignxuan_cover_is_vertical");
        } else {
            obj = null;
        }
        if (obj instanceof Boolean) {
            bool = (Boolean) obj;
        }
        if (infiniCoverEditData == null) {
            finish();
            return;
        }
        C2274291DtI.LIZ(this, new ALambdaS95S0400000_17(reeditData, this, infiniCoverEditData, bool, 23));
        AlsDSLKt.LIZ(this, AFLambdaS373S0000000_17.get$arr$(363));
        if (AlsDSLKt.LIZJ(this).LJFF() == null) {
            return;
        }
        C2273661DsH c2273661DsH = new C2273661DsH(this, PreviewRootScene.class);
        c2273661DsH.LIZJ = R.id.wg1;
        c2273661DsH.LJ = new InterfaceC709770Rm0() { // from class: X.0QYy
            @Override // X.InterfaceC709770Rm0
            public final Scene LIZ(ClassLoader classLoader, String str, Bundle bundle2) {
                Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                Intrinsics.checkNotNullParameter(str, "<unused var>");
                return new PreviewRootScene();
            }
        };
        c2273661DsH.LIZLLL = false;
        c2273661DsH.LIZ();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), JingxuanPreviewActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
