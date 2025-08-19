package com.ss.android.ugc.aweme.teen.base.activity;

import X.ActivityC1298470jmk;
import X.InterfaceC1304000jvf;
import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS32S0102000_28;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;

/* loaded from: classes22.dex */
public abstract class TeenBaseComponentActivity extends ActivityC1298470jmk {
    public SparseArray<InterfaceC1304000jvf> a;

    public SparseArray<InterfaceC1304000jvf> Y3() {
        return new SparseArray<>();
    }

    public void com_ss_android_ugc_aweme_teen_base_activity_TeenBaseComponentActivity__onStop$___twin___() {
        super.onStop();
        SparseArray<InterfaceC1304000jvf> sparseArray = this.a;
        if (sparseArray != null) {
            ModelExtKt.LJ(sparseArray, AFLambdaS386S0000000_28.get$arr$(159));
        }
    }

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        SparseArray<InterfaceC1304000jvf> sparseArray = this.a;
        if (sparseArray != null) {
            ModelExtKt.LJ(sparseArray, AFLambdaS384S0000000_26.get$arr$(106));
        }
        super.finish();
    }

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        SparseArray<InterfaceC1304000jvf> sparseArray = this.a;
        if (sparseArray != null) {
            ModelExtKt.LJ(sparseArray, AFLambdaS386S0000000_28.get$arr$(154));
        }
        SparseArray<InterfaceC1304000jvf> sparseArray2 = this.a;
        if (sparseArray2 != null) {
            sparseArray2.clear();
        }
        this.a = null;
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        SparseArray<InterfaceC1304000jvf> sparseArray = this.a;
        if (sparseArray != null) {
            ModelExtKt.LJ(sparseArray, AFLambdaS386S0000000_28.get$arr$(155));
        }
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        SparseArray<InterfaceC1304000jvf> sparseArray = this.a;
        if (sparseArray != null) {
            ModelExtKt.LJ(sparseArray, AFLambdaS386S0000000_28.get$arr$(156));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        SparseArray<InterfaceC1304000jvf> sparseArray = this.a;
        if (sparseArray != null) {
            ModelExtKt.LJ(sparseArray, AFLambdaS386S0000000_28.get$arr$(157));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        SparseArray<InterfaceC1304000jvf> sparseArray = this.a;
        if (sparseArray != null) {
            ModelExtKt.LJ(sparseArray, AFLambdaS386S0000000_28.get$arr$(158));
        }
    }

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_ss_android_ugc_aweme_teen_base_activity_TeenBaseComponentActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.ba.act.TeenBaseComponentActivity", "com_ss_android_ugc_aweme_teen_base_activity_TeenBaseComponentActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void com_ss_android_ugc_aweme_teen_base_activity_TeenBaseComponentActivity__onCreate$___twin___(Bundle bundle) {
        this.a = Y3();
        super.onCreate(bundle);
        SparseArray<InterfaceC1304000jvf> sparseArray = this.a;
        if (sparseArray != null) {
            ModelExtKt.LJ(sparseArray, new ALambdaS501S0200000_28(this, bundle, 79));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        SparseArray<InterfaceC1304000jvf> sparseArray = this.a;
        if (sparseArray != null) {
            ModelExtKt.LJ(sparseArray, new ALambdaS912S0100000_28(intent, 406));
        }
    }

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        com_ss_android_ugc_aweme_teen_base_activity_TeenBaseComponentActivity__onCreate$___twin___(bundle);
    }

    public void com_ss_android_ugc_aweme_teen_base_activity_TeenBaseComponentActivity__onActivityResult$___twin___(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        SparseArray<InterfaceC1304000jvf> sparseArray = this.a;
        if (sparseArray != null) {
            ModelExtKt.LJ(sparseArray, new ALambdaS32S0102000_28(i, i2, intent, 0));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        com_ss_android_ugc_aweme_teen_base_activity_TeenBaseComponentActivity__onActivityResult$___twin___(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }
}
