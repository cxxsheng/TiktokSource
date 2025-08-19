package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch;

import X.C0GR3;
import X.C0GR4;
import X.C0GX3;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2273761DsR;
import X.C420790GVe;
import X.InterfaceC709770Rm0;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCreatePortraitOnly;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraMobParams;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.base.BaseAICreationActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch.LoraMultiPortraitSwitchPanelActivity;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationMobHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LoraMultiPortraitSwitchPanelActivity extends BaseAICreationActivity implements C0GX3 {
    public final List<C0GR4> b = new ArrayList();
    public final List<C0GR3> c = new ArrayList();

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        finish();
        AICreationMobHelper.LJ("back", null, null, null, null, null);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser1.aic.lor.switch.LoraMultiPortraitSwitchPanelActivity", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_switch_LoraMultiPortraitSwitchPanelActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ser1.aic.lor.switch.LoraMultiPortraitSwitchPanelActivity", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_switch_LoraMultiPortraitSwitchPanelActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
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
        String name = LoraMultiPortraitSwitchPanelActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT != 26) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        }
        overridePendingTransition(0, 0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d02bc);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(false);
        immersionBarWith.navigationBarColor(R.color.__res_0x7f060311);
        immersionBarWith.autoNavigationBarDarkModeEnable(true);
        immersionBarWith.init();
        C2273761DsR c2273761DsR = new C2273761DsR(this, C420790GVe.class);
        c2273761DsR.LJ = R.id.wvs;
        c2273761DsR.LJI = new InterfaceC709770Rm0() { // from class: X.0GPU
            @Override // X.InterfaceC709770Rm0
            public final Scene LIZ(ClassLoader classLoader, String str, Bundle bundle2) {
                Effect effect;
                ShortVideoContext shortVideoContext;
                AICreationLoraCreatePortraitOnly aICreationLoraCreatePortraitOnly;
                AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams;
                AiProfileModelResponse aiProfileModelResponse;
                AiPortraitModelListResponse aiPortraitModelListResponse;
                Effect effect2;
                String strLJIIJ;
                Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                Intrinsics.checkNotNullParameter(str, "<unused var>");
                LoraMultiPortraitSwitchPanelActivity loraMultiPortraitSwitchPanelActivity = this.LIZ;
                String stringExtra = loraMultiPortraitSwitchPanelActivity.getIntent().getStringExtra("ai_creation_queue_sticker_id");
                String str2 = "";
                if (stringExtra == null) {
                    stringExtra = "";
                }
                String stringExtra2 = loraMultiPortraitSwitchPanelActivity.getIntent().getStringExtra("ai_creation_queue_style_id");
                if (stringExtra2 != null) {
                    str2 = stringExtra2;
                }
                Parcelable parcelableExtra = loraMultiPortraitSwitchPanelActivity.getIntent().getParcelableExtra("ai_creation_queue_effect");
                String strLJJ = null;
                if (parcelableExtra instanceof Effect) {
                    effect = (Effect) parcelableExtra;
                } else {
                    effect = null;
                }
                Parcelable parcelableExtra2 = loraMultiPortraitSwitchPanelActivity.getIntent().getParcelableExtra("key_short_video_context");
                if (parcelableExtra2 instanceof ShortVideoContext) {
                    shortVideoContext = (ShortVideoContext) parcelableExtra2;
                } else {
                    shortVideoContext = null;
                }
                Parcelable parcelableExtra3 = loraMultiPortraitSwitchPanelActivity.getIntent().getParcelableExtra("create_portrait_only_data");
                if (parcelableExtra3 instanceof AICreationLoraCreatePortraitOnly) {
                    aICreationLoraCreatePortraitOnly = (AICreationLoraCreatePortraitOnly) parcelableExtra3;
                } else {
                    aICreationLoraCreatePortraitOnly = null;
                }
                Parcelable parcelableExtra4 = loraMultiPortraitSwitchPanelActivity.getIntent().getParcelableExtra("lora_custom_params");
                if (parcelableExtra4 instanceof AICreationLoraCustomBusinessParams) {
                    aICreationLoraCustomBusinessParams = (AICreationLoraCustomBusinessParams) parcelableExtra4;
                } else {
                    aICreationLoraCustomBusinessParams = null;
                }
                Parcelable parcelableExtra5 = loraMultiPortraitSwitchPanelActivity.getIntent().getParcelableExtra("ai_creation_lora_portrait_data");
                if (parcelableExtra5 instanceof AiProfileModelResponse) {
                    aiProfileModelResponse = (AiProfileModelResponse) parcelableExtra5;
                } else {
                    aiProfileModelResponse = null;
                }
                Parcelable parcelableExtra6 = loraMultiPortraitSwitchPanelActivity.getIntent().getParcelableExtra("ai_creation_multi_lora_portrait_data");
                if (parcelableExtra6 instanceof AiPortraitModelListResponse) {
                    aiPortraitModelListResponse = (AiPortraitModelListResponse) parcelableExtra6;
                } else {
                    aiPortraitModelListResponse = null;
                }
                if (aICreationLoraCustomBusinessParams == null) {
                    aICreationLoraCustomBusinessParams = new AICreationLoraCustomBusinessParams(aiProfileModelResponse, null, null, false, false, null, null, false, null, aiPortraitModelListResponse, null, null, null, 7556);
                }
                AICreationLoraBusinessParams aICreationLoraBusinessParams = new AICreationLoraBusinessParams(stringExtra, str2, effect, shortVideoContext, aICreationLoraCreatePortraitOnly, aICreationLoraCustomBusinessParams);
                LoraMultiPortraitSwitchPanelActivity loraMultiPortraitSwitchPanelActivity2 = this.LIZ;
                String stringExtra3 = loraMultiPortraitSwitchPanelActivity2.getIntent().getStringExtra("ai_creation_queue_tab_name");
                String stringExtra4 = loraMultiPortraitSwitchPanelActivity2.getIntent().getStringExtra("enter_from");
                Parcelable parcelableExtra7 = loraMultiPortraitSwitchPanelActivity2.getIntent().getParcelableExtra("ai_creation_queue_effect");
                if (parcelableExtra7 instanceof Effect) {
                    effect2 = (Effect) parcelableExtra7;
                } else {
                    effect2 = null;
                }
                String stringExtra5 = loraMultiPortraitSwitchPanelActivity2.getIntent().getStringExtra("ai_entrance");
                String stringExtra6 = loraMultiPortraitSwitchPanelActivity2.getIntent().getStringExtra("aigc_type");
                String stringExtra7 = loraMultiPortraitSwitchPanelActivity2.getIntent().getStringExtra("ai_role_enter_method");
                if (effect2 != null && (strLJIIJ = C418540GMn.LJIIJ(effect2)) != null) {
                    stringExtra6 = strLJIIJ;
                } else {
                    if (effect2 != null) {
                    }
                    return new C420790GVe(aICreationLoraBusinessParams, new AICreationLoraMobParams(stringExtra3, stringExtra4, stringExtra6, strLJJ, stringExtra5, stringExtra7), (IAIGCLoraService.MultiPortraitMobParam) this.LIZ.getIntent().getParcelableExtra("ai_lora_multi_portrait_mob"));
                }
                strLJJ = C418540GMn.LJJ(effect2);
                return new C420790GVe(aICreationLoraBusinessParams, new AICreationLoraMobParams(stringExtra3, stringExtra4, stringExtra6, strLJJ, stringExtra5, stringExtra7), (IAIGCLoraService.MultiPortraitMobParam) this.LIZ.getIntent().getParcelableExtra("ai_lora_multi_portrait_mob"));
            }
        };
        c2273761DsR.LJFF = false;
        c2273761DsR.LJII = "LoraMultiPortraitSwitchPanelActivity";
        c2273761DsR.LIZ();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LoraMultiPortraitSwitchPanelActivity.class.getName(), null);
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
            BackgroundStateDetectUtil.callOnActivityResult("LoraMultiPortraitSwitchPanelActivity");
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
