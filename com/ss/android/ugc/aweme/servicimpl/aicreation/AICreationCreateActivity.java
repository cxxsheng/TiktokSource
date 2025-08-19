package com.ss.android.ugc.aweme.servicimpl.aicreation;

import X.C0GQU;
import X.C0GR3;
import X.C0GR4;
import X.C0GR8;
import X.C0GV8;
import X.C0GVO;
import X.C0GX3;
import X.C1261510ip8;
import X.C1261570ipE;
import X.InterfaceC419630GQs;
import android.content.Intent;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.servicimpl.aicreation.base.BaseAICreationActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent$activityFinishListener$1;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationCreateActivity extends BaseAICreationActivity implements C0GX3, InterfaceC419630GQs {
    public boolean e;
    public C0GVO g;
    public final List<C0GR4> b = new ArrayList();
    public final List<C0GR3> c = new ArrayList();
    public final List<C0GR8> d = new ArrayList();
    public String f = "normal_custom";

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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        Iterator<C0GR8> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().onFinish();
        }
        if (AigcUgcFusionMainConfig.LIZ()) {
            overridePendingTransition(0, R.anim.__res_0x7f010460);
        } else if (!this.e && !Intrinsics.areEqual(this.f, "lora_custom")) {
            overridePendingTransition(0, 0);
        } else {
            overridePendingTransition(0, R.anim.__res_0x7f0101d8);
        }
    }

    @Override // com.ss.android.ugc.aweme.servicimpl.aicreation.base.BaseAICreationActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser1.aic.AICreationCreateActivity", "com_ss_android_ugc_aweme_servicimpl_aicreation_AICreationCreateActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ser1.aic.AICreationCreateActivity", "com_ss_android_ugc_aweme_servicimpl_aicreation_AICreationCreateActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final C0GV8 X3() {
        InteractStickerStruct interactStickerStruct;
        AICreationRetryContext aICreationRetryContext;
        boolean booleanExtra;
        String stringExtra = getIntent().getStringExtra("effect_id");
        String stringExtra2 = getIntent().getStringExtra("preset_keywords");
        String stringExtra3 = getIntent().getStringExtra("activity_extra_json");
        int intExtra = getIntent().getIntExtra("activity_video_type", 0);
        String stringExtra4 = getIntent().getStringExtra("activity_feed_json");
        boolean booleanExtra2 = getIntent().getBooleanExtra("filter_multiple_styles", false);
        boolean booleanExtra3 = getIntent().getBooleanExtra("filter_new_pipelines", false);
        Serializable serializableExtra = getIntent().getSerializableExtra("flash_mob_model");
        if (serializableExtra instanceof InteractStickerStruct) {
            interactStickerStruct = (InteractStickerStruct) serializableExtra;
        } else {
            interactStickerStruct = null;
        }
        Serializable serializableExtra2 = getIntent().getSerializableExtra("retry_context");
        if (serializableExtra2 instanceof AICreationRetryContext) {
            aICreationRetryContext = (AICreationRetryContext) serializableExtra2;
        } else {
            aICreationRetryContext = null;
        }
        boolean booleanExtra4 = getIntent().getBooleanExtra("inspire_page", false);
        Intent intent = getIntent();
        if (intent != null) {
            booleanExtra = intent.getBooleanExtra("force_dark", true);
        } else {
            booleanExtra = true;
        }
        return new C0GV8(stringExtra, stringExtra2, Integer.valueOf(intExtra), stringExtra3, stringExtra4, booleanExtra2, booleanExtra3, interactStickerStruct, aICreationRetryContext, booleanExtra4, booleanExtra);
    }

    @Override // X.InterfaceC419630GQs
    public final void A(AIGCUgcFusionToolsUIComponent$activityFinishListener$1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.d).add(listener);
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

    @Override // X.InterfaceC419630GQs
    public final void y0(AIGCUgcFusionToolsUIComponent$activityFinishListener$1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.d).remove(listener);
    }

    public final C0GQU Y3(AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams) {
        Integer numValueOf;
        String effect_source_id;
        Effect effect;
        String stringExtra = getIntent().getStringExtra("enter_from");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra("shoot_way");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        String stringExtra3 = getIntent().getStringExtra("aigc_create_way");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        String stringExtra4 = getIntent().getStringExtra("ai_create_page");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        String stringExtra5 = getIntent().getStringExtra("shoot_enter_from");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        String stringExtra6 = getIntent().getStringExtra("activity_mob_json");
        String effectId = null;
        if (getIntent().hasExtra("shoot_mode")) {
            numValueOf = Integer.valueOf(getIntent().getIntExtra("shoot_mode", 0));
        } else {
            numValueOf = null;
        }
        String stringExtra7 = getIntent().getStringExtra("creation_id");
        if (stringExtra7 != null) {
            str = stringExtra7;
        }
        if (aICreationLoraCustomBusinessParams != null && (effect = aICreationLoraCustomBusinessParams.f) != null) {
            effect_source_id = effect.getEffect_source_id();
        } else {
            effect_source_id = null;
            if (aICreationLoraCustomBusinessParams != null) {
            }
            return new C0GQU(numValueOf, stringExtra, stringExtra2, stringExtra3, stringExtra5, stringExtra6, str, effect_source_id, effectId, getIntent().getStringExtra("aigc_type"), getIntent().getStringExtra("ai_creation_queue_tab_name"), stringExtra4);
        }
        Effect effect2 = aICreationLoraCustomBusinessParams.f;
        if (effect2 != null) {
            effectId = effect2.getEffectId();
        }
        return new C0GQU(numValueOf, stringExtra, stringExtra2, stringExtra3, stringExtra5, stringExtra6, str, effect_source_id, effectId, getIntent().getStringExtra("aigc_type"), getIntent().getStringExtra("ai_creation_queue_tab_name"), stringExtra4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0412 A[PHI: r5
      0x0412: PHI (r5v8 X.0GQu) = (r5v9 X.0GQu), (r5v12 X.0GQu) binds: [B:185:0x0410, B:196:0x046b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x045e A[PHI: r5
      0x045e: PHI (r5v5 X.0GQu) = (r5v8 X.0GQu), (r5v9 X.0GQu) binds: [B:187:0x0416, B:185:0x0410] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1 */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r24v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r24v5 */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r49) {
        /*
            Method dump skipped, instructions count: 1564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreateActivity.onCreate(android.os.Bundle):void");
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

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AICreationCreateActivity.class.getName(), null);
        }
        if (i == 4 && Intrinsics.areEqual(getIntent().getStringExtra("enter_from"), "video_edit_page_tray")) {
            setResult(102);
            finish();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("AICreationCreateActivity");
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
