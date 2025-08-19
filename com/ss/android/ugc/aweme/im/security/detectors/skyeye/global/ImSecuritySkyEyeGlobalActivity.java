package com.ss.android.ugc.aweme.im.security.detectors.skyeye.global;

import X.AbstractActivityC1297010jkO;
import X.C10CP;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C15KU;
import X.C15KV;
import X.C1754270vdu;
import X.C1831510xeU;
import X.C20543315Ka;
import X.C559630LqQ;
import Y.AObjectS175S0100000_38;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.IImSkyEyeGlobalApi;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.panel.ImSecurityCheckBoxGlobalDialog;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.panel.ImSecurityStandardGlobalDialog;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeContentConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ImSecuritySkyEyeGlobalActivity extends AbstractActivityC1297010jkO {
    public static final /* synthetic */ int i = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 390));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 391));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 387));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 388));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 395));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 389));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 394));
    public ImBaseSecurityGlobalDialog h;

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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sec.det3.sky1.glo.ims16", "com_ss_android_ugc_aweme_im_security_detectors_skyeye_global_ImSecuritySkyEyeGlobalActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sec.det3.sky1.glo.ims16", "com_ss_android_ugc_aweme_im_security_detectors_skyeye_global_ImSecuritySkyEyeGlobalActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        String content;
        super.finish();
        C15KV.LIZ.getClass();
        C15KV.LIZIZ();
        ArrayList arrayList = (ArrayList) ((C10CP) this.g.getValue()).a;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(CollectionsKt___CollectionsKt.last((List) arrayList));
            try {
                content = GsonUtil.LJIIJJI(arrayList2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sec.det3.sky1.glo.ims16", "fin1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dialogActions.last to content e:");
                sb.append(e);
                IMLog.i(StringBuilderCache.release(sb));
                C559630LqQ.LJI(e, false, false, 14);
                content = "";
            }
            if (Intrinsics.areEqual(this.f.getValue(), "floater")) {
                C15KU.LIZIZ(((Number) this.c.getValue()).longValue(), (String) this.a.getValue(), (String) this.b.getValue(), (String) this.d.getValue(), content);
                return;
            }
            String scene = (String) this.a.getValue();
            final String toastCode = (String) this.b.getValue();
            final long jLongValue = ((Number) this.c.getValue()).longValue();
            String extra = (String) this.d.getValue();
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(toastCode, "toastCode");
            Intrinsics.checkNotNullParameter(extra, "extra");
            Intrinsics.checkNotNullParameter(content, "content");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("scene(");
            sb2.append(scene);
            sb2.append(") toastCode(");
            sb2.append(toastCode);
            sb2.append(") bizId(");
            sb2.append(jLongValue);
            sb2.append(") content(");
            sb2.append(content);
            sb2.append(')');
            IMLog.i(StringBuilderCache.release(sb2));
            C20543315Ka c20543315Ka = C15KV.LIZIZ;
            c20543315Ka.getClass();
            Keva kevaLIZIZ = c20543315Ka.LIZIZ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(c20543315Ka.LJ);
            sb3.append('-');
            sb3.append(toastCode);
            sb3.append('-');
            sb3.append(jLongValue);
            kevaLIZIZ.storeString(StringBuilderCache.release(sb3), content);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(c20543315Ka.LIZLLL);
            sb4.append('-');
            sb4.append(toastCode);
            sb4.append('-');
            sb4.append(jLongValue);
            kevaLIZIZ.storeInt(StringBuilderCache.release(sb4), 1);
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(c20543315Ka.LJFF);
            sb5.append('-');
            sb5.append(toastCode);
            sb5.append('-');
            sb5.append(jLongValue);
            kevaLIZIZ.storeLong(StringBuilderCache.release(sb5), jCurrentTimeMillis);
            kevaLIZIZ.storeLong(c20543315Ka.LIZJ, System.currentTimeMillis());
            IImSkyEyeGlobalApi.LIZ.getClass();
            C1831510xeU.LIZJ(IImSkyEyeGlobalApi.Companion.LIZ().uploadDialogResult(scene, toastCode, jLongValue, extra, 1, content), new ApiObserver<BaseResponse>() { // from class: X.15KS
                @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                public final void LIZJ(BaseResponse baseResponse) {
                    BaseResponse baseResponse2 = baseResponse;
                    if (baseResponse2 != null && baseResponse2.status_code == 0) {
                        IMLog.i("report result done");
                        C20543315Ka c20543315Ka2 = C15KV.LIZIZ;
                        String toastCode2 = toastCode;
                        long j = jLongValue;
                        c20543315Ka2.getClass();
                        Intrinsics.checkNotNullParameter(toastCode2, "toastCode");
                        Keva kevaLIZIZ2 = c20543315Ka2.LIZIZ();
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(c20543315Ka2.LIZLLL);
                        sb6.append('-');
                        sb6.append(toastCode2);
                        sb6.append('-');
                        sb6.append(j);
                        kevaLIZIZ2.storeInt(StringBuilderCache.release(sb6), 2);
                        c20543315Ka2.LIZJ(jLongValue, toastCode);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super((LifecycleOwner) null);
                }
            }, null);
        }
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ImSecuritySkyEyeGlobalActivity.class.getName();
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
        ((C10CP) this.g.getValue()).b.observe(this, new AObjectS175S0100000_38(this, 106));
        SkyEyeContentConfig skyEyeContentConfig = (SkyEyeContentConfig) this.e.getValue();
        if (skyEyeContentConfig != null) {
            ImBaseSecurityGlobalDialog imBaseSecurityGlobalDialogX3 = X3(1, skyEyeContentConfig, (String) this.d.getValue());
            this.h = imBaseSecurityGlobalDialogX3;
            if (imBaseSecurityGlobalDialogX3 != null) {
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("skyEyeGlobalDialog-");
                sb.append(skyEyeContentConfig.LIZ());
                imBaseSecurityGlobalDialogX3.show(supportFragmentManager, StringBuilderCache.release(sb));
            }
            if (this.h != null && ((String) this.f.getValue()).length() <= 0) {
                C15KV c15kv = C15KV.LIZ;
                String scene = (String) this.a.getValue();
                String toastCode = (String) this.b.getValue();
                long jLongValue = ((Number) this.c.getValue()).longValue();
                String extra = (String) this.d.getValue();
                c15kv.getClass();
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(toastCode, "toastCode");
                Intrinsics.checkNotNullParameter(extra, "extra");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("scene(");
                sb2.append(scene);
                sb2.append(") toastCode(");
                sb2.append(toastCode);
                sb2.append(") bizId(");
                sb2.append(jLongValue);
                sb2.append(')');
                IMLog.i(StringBuilderCache.release(sb2));
                IImSkyEyeGlobalApi.LIZ.getClass();
                C1831510xeU.LIZJ(IImSkyEyeGlobalApi.Companion.LIZ().uploadDialogResult(scene, toastCode, jLongValue, extra, 2, ""), new ApiObserver<BaseResponse>() { // from class: X.15Kg
                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                    public final /* bridge */ /* synthetic */ void LIZJ(BaseResponse baseResponse) {
                    }
                }, null);
            }
            if (this.h == null) {
                finish();
                if (Unit.INSTANCE != null) {
                    return;
                }
            } else {
                return;
            }
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i2);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ImSecuritySkyEyeGlobalActivity.class.getName(), null);
        }
        return super.onKeyDown(i2, keyEvent);
    }

    public final ImBaseSecurityGlobalDialog X3(int i2, SkyEyeContentConfig skyEyeContentConfig, String str) {
        Integer numLIZLLL = skyEyeContentConfig.LIZLLL();
        if (numLIZLLL != null) {
            if (numLIZLLL.intValue() == 2000) {
                return new ImSecurityStandardGlobalDialog((String) this.b.getValue(), i2, skyEyeContentConfig, str);
            }
            if (numLIZLLL.intValue() == 2001) {
                return new ImSecurityCheckBoxGlobalDialog((String) this.b.getValue(), i2, skyEyeContentConfig, str);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown uiType ");
        sb.append(skyEyeContentConfig.LIZLLL());
        Logger.throwException(new IllegalArgumentException(StringBuilderCache.release(sb)));
        return null;
    }
}
