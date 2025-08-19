package com.ss.android.ugc.aweme.servicimpl.aicreation.lora;

import X.C0GR3;
import X.C0GR4;
import X.C0GVP;
import X.C0GX3;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2273761DsR;
import X.InterfaceC709770Rm0;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.Window;
import android.view.WindowInsetsController;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.servicimpl.aicreation.base.BaseAICreationActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationLoraPortraitManageActivity;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.AICreationLoraChooseModelParams;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.AICreationLoraPortraitManageParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationLoraPortraitManageActivity extends BaseAICreationActivity implements C0GX3 {
    public final List<C0GR4> b = new ArrayList();
    public final List<C0GR3> c = new ArrayList();

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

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

    @Override // com.ss.android.ugc.aweme.servicimpl.aicreation.base.BaseAICreationActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser1.aic.lor.AICreationLoraPortraitManageActivity", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_AICreationLoraPortraitManageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ser1.aic.lor.AICreationLoraPortraitManageActivity", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_AICreationLoraPortraitManageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        boolean zIsNightMode;
        int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility;
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060311));
        Intent intent = getIntent();
        if (intent != null) {
            zIsNightMode = intent.getBooleanExtra("force_dark", TiktokSkinHelper.isNightMode());
        } else {
            zIsNightMode = TiktokSkinHelper.isNightMode();
        }
        Window window = getWindow();
        if (Build.VERSION.SDK_INT >= 30) {
            WindowInsetsController insetsController = window.getInsetsController();
            if (insetsController != null) {
                if (zIsNightMode) {
                    insetsController.setSystemBarsAppearance(0, 8);
                    return;
                } else {
                    insetsController.setSystemBarsAppearance(8, 8);
                    return;
                }
            }
            return;
        }
        if (zIsNightMode) {
            iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) & (-8193);
        } else {
            iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) | 8192;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility);
    }

    @Override // X.C0GX3
    public final void LJJIJIIJIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.c).remove(listener);
    }

    @Override // X.C0GX3
    public final void LJJLIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.c).add(listener);
    }

    @Override // X.C0GX3
    public final void LJL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.c).add(0, listener);
    }

    @Override // X.C0GX3
    public final void LLIIZ(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.b).add(listener);
    }

    @Override // X.C0GX3
    public final void X(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.b).remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = AICreationLoraPortraitManageActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT != 26) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        }
        overridePendingTransition(0, 0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d02f9);
        setStatusBarColor();
        C2273761DsR c2273761DsR = new C2273761DsR(this, C0GVP.class);
        c2273761DsR.LJ = R.id.wvs;
        c2273761DsR.LJI = new InterfaceC709770Rm0() { // from class: X.0GQO
            @Override // X.InterfaceC709770Rm0
            public final Scene LIZ(ClassLoader classLoader, String str, Bundle bundle2) {
                AiProfileModelResponse aiProfileModelResponse;
                AiPortraitModelListResponse aiPortraitModelListResponse;
                AICreationLoraChooseModelParams aICreationLoraChooseModelParams;
                Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                Intrinsics.checkNotNullParameter(str, "<unused var>");
                AICreationLoraPortraitManageActivity aICreationLoraPortraitManageActivity = this.LIZ;
                Parcelable parcelableExtra = aICreationLoraPortraitManageActivity.getIntent().getParcelableExtra("ai_creation_lora_portrait_data");
                if (parcelableExtra instanceof AiProfileModelResponse) {
                    aiProfileModelResponse = (AiProfileModelResponse) parcelableExtra;
                } else {
                    aiProfileModelResponse = null;
                }
                boolean booleanExtra = aICreationLoraPortraitManageActivity.getIntent().getBooleanExtra("ai_creation_lora_portrait_show_delete", false);
                String stringExtra = aICreationLoraPortraitManageActivity.getIntent().getStringExtra("enter_from");
                String str2 = "";
                if (stringExtra == null) {
                    stringExtra = "";
                }
                String stringExtra2 = aICreationLoraPortraitManageActivity.getIntent().getStringExtra("shoot_way");
                if (stringExtra2 == null) {
                    stringExtra2 = "";
                }
                Parcelable parcelableExtra2 = aICreationLoraPortraitManageActivity.getIntent().getParcelableExtra("ai_creation_multi_lora_portrait_data");
                if (parcelableExtra2 instanceof AiPortraitModelListResponse) {
                    aiPortraitModelListResponse = (AiPortraitModelListResponse) parcelableExtra2;
                } else {
                    aiPortraitModelListResponse = null;
                }
                String stringExtra3 = aICreationLoraPortraitManageActivity.getIntent().getStringExtra("ai_entrance");
                if (stringExtra3 != null) {
                    str2 = stringExtra3;
                }
                AICreationLoraPortraitManageParams aICreationLoraPortraitManageParams = new AICreationLoraPortraitManageParams(aiProfileModelResponse, aiPortraitModelListResponse, Boolean.valueOf(booleanExtra), stringExtra, stringExtra2, str2, aICreationLoraPortraitManageActivity.getIntent().getStringExtra("aigc_type"));
                Parcelable parcelableExtra3 = this.LIZ.getIntent().getParcelableExtra("extra_choose_model_callback_data");
                if (!(parcelableExtra3 instanceof AICreationLoraChooseModelParams) || (aICreationLoraChooseModelParams = (AICreationLoraChooseModelParams) parcelableExtra3) == null) {
                    aICreationLoraChooseModelParams = new AICreationLoraChooseModelParams(null, null);
                }
                return new C0GVP(aICreationLoraPortraitManageParams, aICreationLoraChooseModelParams);
            }
        };
        c2273761DsR.LJFF = false;
        c2273761DsR.LJII = "AICreationLoraPortraitManageActivity";
        c2273761DsR.LIZ();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AICreationLoraPortraitManageActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            if (((C0GR3) it.next()).onKeyDown(i, keyEvent)) {
                return true;
            }
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("AICreationLoraPortraitManageActivity");
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (true) {
            if (it.hasNext()) {
                if (((C0GR4) it.next()).onActivityResult(i, i2, intent)) {
                    break;
                }
            } else {
                super.onActivityResult(i, i2, intent);
                break;
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
