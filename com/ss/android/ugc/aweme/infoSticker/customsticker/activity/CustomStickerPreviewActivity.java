package com.ss.android.ugc.aweme.infoSticker.customsticker.activity;

import X.AbstractActivityC706820RhF;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1AO0;
import X.C2273651DsG;
import X.C2273761DsR;
import X.InterfaceC709770Rm0;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.infoSticker.customsticker.EditPreviewStickerViewModel;
import com.ss.android.ugc.aweme.infoSticker.customsticker.scene.CustomStickerRootSceneV2;
import com.ss.android.ugc.aweme.infoSticker.customsticker.scene.EditPreviewStickerSceneV2;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CustomStickerPreviewActivity extends AbstractActivityC706820RhF {
    public static final /* synthetic */ int s = 0;
    public CustomStickerRootSceneV2 j;
    public EditPreviewStickerViewModel k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f10913m;
    public String n;
    public String o;
    public String p;
    public int q = 10004;
    public Boolean r;

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        overridePendingTransition(0, 0);
        super.onPause();
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // X.AbstractActivityC706820RhF, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inf2.cus3.act.CustomStickerPreviewActivity", "com_ss_android_ugc_aweme_infoSticker_customsticker_activity_CustomStickerPreviewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.inf2.cus3.act.CustomStickerPreviewActivity", "com_ss_android_ugc_aweme_infoSticker_customsticker_activity_CustomStickerPreviewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        CustomStickerRootSceneV2 customStickerRootSceneV2 = this.j;
        EditPreviewStickerViewModel editPreviewStickerViewModel = null;
        if (customStickerRootSceneV2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootSceneV2");
            customStickerRootSceneV2 = null;
        }
        if (((EditPreviewStickerSceneV2) customStickerRootSceneV2.c.getValue()).f10921Y == 2) {
            super.onBackPressed();
            return;
        }
        CustomStickerRootSceneV2 customStickerRootSceneV22 = this.j;
        if (customStickerRootSceneV22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootSceneV2");
            customStickerRootSceneV22 = null;
        }
        if (((EditPreviewStickerSceneV2) customStickerRootSceneV22.c.getValue()).f10921Y == 1) {
            EditPreviewStickerViewModel editPreviewStickerViewModel2 = this.k;
            if (editPreviewStickerViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("customStickerViewModel");
            } else {
                editPreviewStickerViewModel = editPreviewStickerViewModel2;
            }
            editPreviewStickerViewModel.cl1();
            return;
        }
        super.onBackPressed();
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = CustomStickerPreviewActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00e4);
        this.l = getIntent().getStringExtra("shoot_way");
        this.f10913m = getIntent().getStringExtra("content_source");
        this.n = getIntent().getStringExtra("content_type");
        this.o = getIntent().getStringExtra("creation_id");
        this.p = getIntent().getStringExtra("entrance");
        this.q = getIntent().getIntExtra("requestCode", 10004);
        this.r = Boolean.valueOf(getIntent().getBooleanExtra("is_social_camera", false));
        Parcelable parcelableExtra = getIntent().getParcelableExtra("preview_sticker_params");
        Intrinsics.checkNotNull(parcelableExtra);
        this.j = new CustomStickerRootSceneV2((MediaModel) parcelableExtra, (Effect) getIntent().getParcelableExtra("custom_sticker"), this.l, this.f10913m, this.n, this.o, this.p, this.r, this.q);
        C2273761DsR c2273761DsRLIZ = C2273651DsG.LIZ(this, CustomStickerRootSceneV2.class);
        c2273761DsRLIZ.LJFF = false;
        c2273761DsRLIZ.LJI = new InterfaceC709770Rm0() { // from class: X.0RbI
            @Override // X.InterfaceC709770Rm0
            public final Scene LIZ(ClassLoader classLoader, String className, Bundle bundle2) {
                Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                Intrinsics.checkNotNullParameter(className, "className");
                if (Intrinsics.areEqual(CustomStickerRootSceneV2.class.getName(), className)) {
                    CustomStickerRootSceneV2 customStickerRootSceneV2 = this.LIZ.j;
                    if (customStickerRootSceneV2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootSceneV2");
                    } else {
                        return customStickerRootSceneV2;
                    }
                }
                return null;
            }
        };
        c2273761DsRLIZ.LIZJ = false;
        c2273761DsRLIZ.LIZLLL = false;
        c2273761DsRLIZ.LJ = R.id.r6y;
        c2273761DsRLIZ.LIZ();
        JediViewModel jediViewModelLIZ = C1AO0.LIZ(this).LIZ(EditPreviewStickerViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ, "get(...)");
        EditPreviewStickerViewModel editPreviewStickerViewModel = (EditPreviewStickerViewModel) jediViewModelLIZ;
        this.k = editPreviewStickerViewModel;
        if (editPreviewStickerViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customStickerViewModel");
            editPreviewStickerViewModel = null;
        }
        editPreviewStickerViewModel.hl1((MediaModel) getIntent().getParcelableExtra("preview_sticker_params"));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CustomStickerPreviewActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
