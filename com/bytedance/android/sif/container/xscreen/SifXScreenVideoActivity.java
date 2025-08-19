package com.bytedance.android.sif.container.xscreen;

import X.AbstractC1545290qCq;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1542410q8C;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.sif.Sif;
import com.bytedance.android.sif.container.xscreen.SifXScreenVideoActivity;
import com.bytedance.android.sif.loader.SifLoaderBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.info.ScreenUtils;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes20.dex */
public final class SifXScreenVideoActivity extends AppCompatActivity {
    public static SifLoaderBuilder b;
    public final Map<Integer, View> a = new LinkedHashMap();

    public final View _$_findCachedViewById(int i) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        View viewFindViewById = (View) linkedHashMap.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById == null) {
                return null;
            }
            linkedHashMap.put(Integer.valueOf(i), viewFindViewById);
        }
        return viewFindViewById;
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
                CatcherTrace.reportThrowable(th, "c.b.a.sif.con.xscreen.SifXScreenVideoActivity", "com_bytedance_android_sif_container_xscreen_SifXScreenVideoActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sif.con.xscreen.SifXScreenVideoActivity", "com_bytedance_android_sif_container_xscreen_SifXScreenVideoActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = SifXScreenVideoActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d3503);
        _$_findCachedViewById(R.id.root_layout).setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        int screenHeight = ScreenUtils.INSTANCE.getScreenHeight(this) / 2;
        ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.zd1).getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = screenHeight;
        }
        ViewGroup.LayoutParams layoutParams2 = _$_findCachedViewById(R.id.ytn).getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = screenHeight;
        }
        SifLoaderBuilder sifLoaderBuilder = b;
        if (sifLoaderBuilder != null) {
            sifLoaderBuilder.LIZIZ = new AbstractC1545290qCq() { // from class: X.0qOR
                @Override // X.AbstractC1545290qCq
                public final float LIZIZ() {
                    return 5.0f;
                }

                @Override // X.AbstractC1545290qCq
                public final SifXScreenVideoActivity LIZ() {
                    return this.LIZ;
                }

                @Override // X.AbstractC1545290qCq
                public final BottomSheetBehavior.BottomSheetCallback LIZJ() {
                    final SifXScreenVideoActivity sifXScreenVideoActivity = this.LIZ;
                    return new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0qOU
                        @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                        public final void onStateChanged(View bottomSheet, int i) {
                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        }

                        @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                        public final void onSlide(View bottomSheet, float f) {
                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            SifXScreenVideoActivity sifXScreenVideoActivity2 = sifXScreenVideoActivity;
                            sifXScreenVideoActivity2.getClass();
                            float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
                            sifXScreenVideoActivity2._$_findCachedViewById(R.id.zd1).setScaleX(1 - fCoerceIn);
                            sifXScreenVideoActivity2._$_findCachedViewById(R.id.zd1).setTranslationY(-fCoerceIn);
                        }
                    };
                }

                @Override // X.AbstractC1545290qCq
                public final void LIZLLL(Dialog dialog) {
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                    final SifXScreenVideoActivity sifXScreenVideoActivity = this.LIZ;
                    dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0qOS
                        @Override // android.content.DialogInterface.OnKeyListener
                        public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                            SifXScreenVideoActivity this$0 = sifXScreenVideoActivity;
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            if (i == 4 && keyEvent != null && keyEvent.getAction() == 1) {
                                this$0.finish();
                            }
                            return false;
                        }
                    });
                }
            };
            Lazy<Sif> lazy = Sif.LIZIZ;
            C1542410q8C.LIZIZ(sifLoaderBuilder);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SifXScreenVideoActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
