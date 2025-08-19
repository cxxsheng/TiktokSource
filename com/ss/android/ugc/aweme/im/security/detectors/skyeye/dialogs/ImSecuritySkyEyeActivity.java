package com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs;

import X.AbstractActivityC1297010jkO;
import X.C0GCJ;
import X.C1098060eZV;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1754270vdu;
import X.C1831510xeU;
import X.C19249210Ch;
import X.C20541215Jf;
import X.C20541815Jl;
import X.C559630LqQ;
import Y.AObjectS175S0100000_38;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.IImSkyEyeApi;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecuritySkyEyeConversationSettingsConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.chatbar.IImSkyEyeChatBarApi;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.panel.ImSecurityCheckBoxDialog;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.panel.ImSecurityVerticalButtonDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ImSecuritySkyEyeActivity extends AbstractActivityC1297010jkO {
    public static final /* synthetic */ int k = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 392));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 385));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 382));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 383));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 381));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 391));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 393));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 384));
    public final LinkedList<C1098060eZV> i = new LinkedList<>();
    public ImBaseSecuritySkyEyeDialog j;

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sec.det3.sky1.dia14.ims11", "com_ss_android_ugc_aweme_im_security_detectors_skyeye_dialogs_ImSecuritySkyEyeActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sec.det3.sky1.dia14.ims11", "com_ss_android_ugc_aweme_im_security_detectors_skyeye_dialogs_ImSecuritySkyEyeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        String content;
        String stringExtra;
        long jLongValue;
        Long lLIZ;
        super.finish();
        C20541815Jl.LIZ();
        if (!this.i.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            C1098060eZV last = this.i.getLast();
            Intrinsics.checkNotNullExpressionValue(last, "getLast(...)");
            arrayList.add(last);
            try {
                content = GsonUtil.LJIIJJI(arrayList);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sec.det3.sky1.dia14.ims11", "fin1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dialogActions.last to content e:");
                sb.append(e);
                IMLog.i(StringBuilderCache.release(sb));
                C559630LqQ.LJI(e, false, false, 14);
                content = "";
            }
            Intent intent = getIntent();
            if (intent == null || (stringExtra = intent.getStringExtra("sky_eye_raw_info")) == null) {
                stringExtra = "empty";
            }
            if (Intrinsics.areEqual(this.a.getValue(), "chat_bar")) {
                IMLog.i("ChatBarDialog content:" + content + " interventionData:" + stringExtra);
                IImSkyEyeChatBarApi.LIZ.getClass();
                C1831510xeU.LIZJ(IImSkyEyeChatBarApi.Companion.LIZIZ.getValue().uploadInterventionResult((String) this.e.getValue(), ((Number) this.c.getValue()).longValue(), (String) this.b.getValue(), 1, content, stringExtra), new ApiObserver<BaseResponse>() { // from class: X.0UYJ
                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                    public final /* bridge */ /* synthetic */ void LIZJ(BaseResponse baseResponse) {
                    }
                }, null);
                return;
            }
            if (Intrinsics.areEqual(this.a.getValue(), "under_age")) {
                return;
            }
            String interventionCode = (String) this.d.getValue();
            String bizScene = (String) this.e.getValue();
            String oppoUserId = (String) this.b.getValue();
            long jLongValue2 = ((Number) this.c.getValue()).longValue();
            ImSecuritySkyEyeConversationSettingsConfig imSecuritySkyEyeConversationSettingsConfig = (ImSecuritySkyEyeConversationSettingsConfig) this.g.getValue();
            if (imSecuritySkyEyeConversationSettingsConfig != null && (lLIZ = imSecuritySkyEyeConversationSettingsConfig.LIZ()) != null) {
                jLongValue = lLIZ.longValue();
            } else {
                jLongValue = 0;
            }
            ((Boolean) this.h.getValue()).booleanValue();
            Intrinsics.checkNotNullParameter(interventionCode, "interventionCode");
            Intrinsics.checkNotNullParameter(bizScene, "bizScene");
            Intrinsics.checkNotNullParameter(oppoUserId, "oppoUserId");
            Intrinsics.checkNotNullParameter(content, "content");
            C20541215Jf c20541215Jf = C20541815Jl.LIZ;
            c20541215Jf.getClass();
            Keva kevaLIZ = c20541215Jf.LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c20541215Jf.LIZLLL);
            sb2.append('-');
            sb2.append(jLongValue);
            sb2.append('-');
            sb2.append(interventionCode);
            kevaLIZ.storeString(StringBuilderCache.release(sb2), bizScene);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(c20541215Jf.LJ);
            sb3.append('-');
            sb3.append(jLongValue);
            sb3.append('-');
            sb3.append(interventionCode);
            kevaLIZ.storeLong(StringBuilderCache.release(sb3), jLongValue2);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(c20541215Jf.LJFF);
            sb4.append('-');
            sb4.append(jLongValue);
            sb4.append('-');
            sb4.append(interventionCode);
            kevaLIZ.storeString(StringBuilderCache.release(sb4), oppoUserId);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(c20541215Jf.LJI);
            sb5.append('-');
            sb5.append(jLongValue);
            sb5.append('-');
            sb5.append(interventionCode);
            kevaLIZ.storeString(StringBuilderCache.release(sb5), content);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(c20541215Jf.LJII);
            sb6.append('-');
            sb6.append(jLongValue);
            sb6.append('-');
            sb6.append(interventionCode);
            kevaLIZ.storeString(StringBuilderCache.release(sb6), stringExtra);
            kevaLIZ.storeInt(c20541215Jf.LIZIZ(jLongValue, interventionCode), 1);
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(c20541215Jf.LIZIZ);
            sb7.append('-');
            sb7.append(jLongValue2);
            kevaLIZ.storeLong(StringBuilderCache.release(sb7), jCurrentTimeMillis);
            IMLog.i("SkyEyeDialog content:" + content + " interventionData:" + stringExtra);
            IImSkyEyeApi.LIZ.getClass();
            C1831510xeU.LIZJ(IImSkyEyeApi.Companion.LIZIZ.getValue().uploadInterventionResult((String) this.e.getValue(), ((Number) this.c.getValue()).longValue(), (String) this.b.getValue(), 1, content, stringExtra), new ApiObserver<BaseResponse>() { // from class: X.0UYK
                @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                public final /* bridge */ /* synthetic */ void LIZJ(BaseResponse baseResponse) {
                }
            }, null);
        }
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ImSecuritySkyEyeActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (C1754270vdu.LJI().LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 3);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d163e);
        ((C19249210Ch) ViewModelProviders.of(this).get(C19249210Ch.class)).a.observe(this, new AObjectS175S0100000_38(this, 104));
        ((C0GCJ) ViewModelProviders.of(this).get(C0GCJ.class)).a.observe(this, new AObjectS175S0100000_38(this, 105));
        ImSecurityInterventionConfig imSecurityInterventionConfig = (ImSecurityInterventionConfig) this.f.getValue();
        if (imSecurityInterventionConfig != null) {
            ImBaseSecuritySkyEyeDialog imBaseSecuritySkyEyeDialogX3 = X3(-1, imSecurityInterventionConfig);
            this.j = imBaseSecuritySkyEyeDialogX3;
            if (imBaseSecuritySkyEyeDialogX3 != null) {
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("skyEyeDialog-");
                sb.append(imSecurityInterventionConfig.LJI());
                imBaseSecuritySkyEyeDialogX3.show(supportFragmentManager, StringBuilderCache.release(sb));
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ImSecuritySkyEyeActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final ImBaseSecuritySkyEyeDialog X3(int i, ImSecurityInterventionConfig imSecurityInterventionConfig) {
        int size = this.i.size() + 1;
        Integer numLJIIJ = imSecurityInterventionConfig.LJIIJ();
        Bundle extras = null;
        if (numLJIIJ != null) {
            if (numLJIIJ.intValue() == 5) {
                Intent intent = getIntent();
                if (intent != null) {
                    extras = intent.getExtras();
                }
                return new ImSecurityVerticalButtonDialog(size, i, imSecurityInterventionConfig, extras);
            }
            if (numLJIIJ.intValue() == 6) {
                Intent intent2 = getIntent();
                if (intent2 != null) {
                    extras = intent2.getExtras();
                }
                return new ImSecurityCheckBoxDialog(size, i, imSecurityInterventionConfig, extras);
            }
            if (numLJIIJ.intValue() == 1) {
                Intent intent3 = getIntent();
                if (intent3 != null) {
                    extras = intent3.getExtras();
                }
                return new ImSSEyeOneButtonDialog(size, i, imSecurityInterventionConfig, extras);
            }
            if (numLJIIJ.intValue() == 2) {
                Intent intent4 = getIntent();
                if (intent4 != null) {
                    extras = intent4.getExtras();
                }
                return new ImSSEyeOneButtonWaitDialog(size, i, imSecurityInterventionConfig, extras);
            }
            if (numLJIIJ.intValue() == 3) {
                Intent intent5 = getIntent();
                if (intent5 != null) {
                    extras = intent5.getExtras();
                }
                return new ImSSEyeDoubleButtonDialog(size, i, imSecurityInterventionConfig, extras);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown noticeType ");
        sb.append(imSecurityInterventionConfig.LJIIJ());
        C559630LqQ.LJI(new IllegalArgumentException(StringBuilderCache.release(sb)), false, false, 14);
        return null;
    }
}
