package com.ss.android.ugc.aweme.location.permission.guide;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1439990nT0;
import X.C159700ca;
import X.C15LY;
import X.C20547015Ll;
import X.C20547515Lq;
import X.InterfaceC1148190fsM;
import X.InterfaceC20545415Kv;
import X.InterfaceC20547115Lm;
import X.InterfaceC20547615Lr;
import Y.ACListenerS75S0100000_38;
import android.app.Activity;
import android.app.UiModeManager;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.permission_keeper.PermissionKeeperBusinessService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.location.permission.guide.FloatGuideInSettingActivity;
import com.ss.android.ugc.aweme.location.permission.guide.GuideAnimUtil;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.poi.RequestLocationPermissionHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS141S0101000_42;
import kotlin.jvm.internal.ALambdaS89S1000000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class FloatGuideInSettingActivity extends AmeSSActivity {
    public static WeakReference<Activity> e;
    public static WeakReference<Activity> f;
    public static final C20547515Lq g = new C20547515Lq();
    public String a;
    public GuideAnimUtil.AnimType b;
    public final C20547515Lq c = new C20547515Lq();
    public Disposable d;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        f = null;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        String str;
        super.onBackPressed();
        String str2 = this.a;
        if (str2 != null) {
            if (GuideAnimUtil.AnimType.SERVICE == this.b) {
                str = "location_inapp_serve_sys_guidance_click";
            } else {
                str = "location_inapp_permission_sys_guidance_click";
            }
            C15LY.LIZIZ(str, str2, new ALambdaS89S1000000_38("back", 8));
        }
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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.loc2.per.gu.FloatGuideInSettingActivity", "com_ss_android_ugc_aweme_location_permission_guide_FloatGuideInSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.loc2.per.gu.FloatGuideInSettingActivity", "com_ss_android_ugc_aweme_location_permission_guide_FloatGuideInSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [X.108J] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        Serializable serializableExtra;
        GuideAnimUtil.AnimType animType;
        String str;
        final Activity activity;
        String str2;
        UiModeManager uiModeManager;
        String name = FloatGuideInSettingActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        f = new WeakReference<>(this);
        Window window = getWindow();
        if (window != null) {
            window.requestFeature(1);
        }
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.hide();
        }
        android.app.ActionBar actionBar = getActionBar();
        if (actionBar != null) {
            actionBar.hide();
        }
        Window window2 = getWindow();
        String stringExtra = null;
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 32);
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            attributes.gravity = 80;
            Object systemService = getSystemService("uimode");
            if ((systemService instanceof UiModeManager) && (uiModeManager = (UiModeManager) systemService) != null && uiModeManager.getNightMode() == 2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getApplicationContext(), R.color.transparent));
            }
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), R.layout.__res_0x7f0d2869, null, false);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Intent intent = getIntent();
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("anim_type");
        } else {
            serializableExtra = null;
        }
        if (serializableExtra instanceof GuideAnimUtil.AnimType) {
            animType = (GuideAnimUtil.AnimType) serializableExtra;
        } else {
            animType = null;
        }
        this.b = animType;
        if (animType == null) {
            finish();
            return;
        }
        Intent intent2 = getIntent();
        if (intent2 != null) {
            stringExtra = intent2.getStringExtra("enter_from");
        }
        this.a = stringExtra;
        TextView textView = (TextView) findViewById(R.id.tv_title);
        if (textView != null) {
            if (this.b == GuideAnimUtil.AnimType.SERVICE) {
                str2 = "打开定位服务";
            } else {
                str2 = "授权定位信息";
            }
            textView.setText(str2);
        }
        View viewFindViewById = findViewById(R.id.bex);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS75S0100000_38(this, 20));
        }
        WeakReference<Activity> weakReference = e;
        if (weakReference != null && (activity = weakReference.get()) != null) {
            this.c.a = new InterfaceC20547615Lr() { // from class: X.15Lp
                @Override // X.InterfaceC20547615Lr
                public final void onStop(Activity stoppedActivity) {
                    Intrinsics.checkNotNullParameter(stoppedActivity, "stoppedActivity");
                }

                @Override // X.InterfaceC20547615Lr
                public final void onStart(Activity startedActivity) {
                    Intrinsics.checkNotNullParameter(startedActivity, "startedActivity");
                    if (!Intrinsics.areEqual(startedActivity, this.LIZ)) {
                        activity.getApplication().unregisterActivityLifecycleCallbacks(this.LIZ.c);
                    }
                    if (Intrinsics.areEqual(startedActivity, activity)) {
                        Lazy<RequestLocationPermissionHelper> lazy = RequestLocationPermissionHelper.LIZJ;
                        if (C1488460ojB.LIZ().LIZ) {
                            this.LIZ.finish();
                        }
                    }
                }
            };
            activity.getApplication().registerActivityLifecycleCallbacks(this.c);
        }
        GuideAnimUtil.AnimType animType2 = this.b;
        if (animType2 == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setAlpha(0.01f);
        InterfaceC20545415Kv interfaceC20545415Kv = GuideAnimUtil.LIZ;
        View viewFindViewById2 = findViewById(R.id.m4t);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        SmartImageView imageView = (SmartImageView) viewFindViewById2;
        final ?? r2 = new InterfaceC20547115Lm() { // from class: X.108J
            @Override // X.InterfaceC20547115Lm
            public final void onFail() {
                this.finish();
                FloatGuideInSettingActivity floatGuideInSettingActivity = this;
                FloatGuideInSettingActivity.Companion.LIZIZ(floatGuideInSettingActivity.a, floatGuideInSettingActivity.b, 5);
            }

            @Override // X.InterfaceC20547115Lm
            public final void onSuccess() {
                String str3;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setAlpha(1.0f);
                FloatGuideInSettingActivity floatGuideInSettingActivity = this;
                String str4 = floatGuideInSettingActivity.a;
                if (str4 != null) {
                    if (GuideAnimUtil.AnimType.SERVICE == floatGuideInSettingActivity.b) {
                        str3 = "location_inapp_serve_sys_guidance_show";
                    } else {
                        str3 = "location_inapp_permission_sys_guidance_show";
                    }
                    C15LY.LIZIZ(str3, str4, null);
                }
                FloatGuideInSettingActivity floatGuideInSettingActivity2 = this;
                FloatGuideInSettingActivity.Companion.LIZIZ(floatGuideInSettingActivity2.a, floatGuideInSettingActivity2.b, 1);
                Long lValueOf = Long.valueOf(SettingsManager.getInstance().getLongValue("nearby_delay_close_system_float_guide_setting", -1L));
                if (lValueOf.longValue() > 0) {
                    final FloatGuideInSettingActivity floatGuideInSettingActivity3 = this;
                    floatGuideInSettingActivity3.d = AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.108I
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            System.currentTimeMillis();
                            floatGuideInSettingActivity3.finish();
                        }

                        {
                            System.currentTimeMillis();
                        }
                    }, lValueOf.longValue(), TimeUnit.MILLISECONDS);
                }
            }
        };
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        InterfaceC20545415Kv interfaceC20545415Kv2 = GuideAnimUtil.LIZ;
        if (interfaceC20545415Kv2 == null) {
            return;
        }
        int i = C20547015Ll.LIZ[animType2.ordinal()];
        if (i != 1) {
            if (i == 2) {
                str = "location_service_inapp_dialog_guide_anim.webp";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str = "location_permission_inapp_dialog_guide_anim.webp";
        }
        interfaceC20545415Kv2.LIZLLL(str, imageView, 0, 0, true, new InterfaceC1148190fsM() { // from class: X.15Ln
            @Override // X.InterfaceC1148190fsM
            public final void onFail() {
                r2.onFail();
            }

            @Override // X.InterfaceC1148190fsM
            public final void onSuccess() {
                r2.onSuccess();
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), FloatGuideInSettingActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static final class Companion {
        public static void LIZIZ(String str, GuideAnimUtil.AnimType animType, int i) {
            if (str == null) {
                str = "undefined";
            }
            C15LY.LIZIZ("location_system_float_guide_show_result", str, new ALambdaS141S0101000_42(animType, i, 2));
        }

        public static void LIZ(final Activity activity, final GuideAnimUtil.AnimType animType, final String str) {
            if (!C159700ca.LIZ) {
                LIZIZ(str, animType, 2);
                return;
            }
            if (PadCommonServiceImpl.LIZJ().isPad()) {
                LIZIZ(str, animType, 3);
                return;
            }
            Iterator it = ((Set) BlackListManager.LIZIZ.getValue()).iterator();
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    if (StringsKt__StringsJVMKt.equals(BlackListManager.LIZ.LIZ, (String) next, true)) {
                        break;
                    }
                } else {
                    Iterator it2 = ((Set) BlackListManager.LIZJ.getValue()).iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Object next2 = it2.next();
                            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                            String str2 = (String) next2;
                            try {
                                if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) Constants.WAVE_SEPARATOR, false, 2, (Object) null)) {
                                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.WAVE_SEPARATOR}, false, 0, 6, (Object) null);
                                    C1439990nT0 c1439990nT0 = BlackListManager.LIZ;
                                    if (c1439990nT0.LIZIZ >= Integer.parseInt((String) listSplit$default.get(0)) && c1439990nT0.LIZIZ <= Integer.parseInt((String) listSplit$default.get(1))) {
                                        break;
                                    }
                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                } else {
                                    if (BlackListManager.LIZ.LIZIZ == Integer.parseInt(str2)) {
                                        break;
                                    }
                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.loc2.per.gu.bla5", "issysblo2", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        } else {
                            for (Object obj : (Set) BlackListManager.LIZLLL.getValue()) {
                                Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                                if (StringsKt__StringsJVMKt.equals(BlackListManager.LIZ.LIZJ, (String) obj, true)) {
                                }
                            }
                            if (PermissionKeeperBusinessService.LIZ().isEnable()) {
                                LIZIZ(str, animType, 6);
                                return;
                            }
                            InterfaceC20547615Lr interfaceC20547615Lr = new InterfaceC20547615Lr() { // from class: X.15Lo
                                @Override // X.InterfaceC20547615Lr
                                public final void onStart(Activity startedActivity) {
                                    Intrinsics.checkNotNullParameter(startedActivity, "startedActivity");
                                }

                                @Override // X.InterfaceC20547615Lr
                                public final void onStop(Activity stoppedActivity) {
                                    Intrinsics.checkNotNullParameter(stoppedActivity, "stoppedActivity");
                                    activity.getApplication().unregisterActivityLifecycleCallbacks(FloatGuideInSettingActivity.g);
                                    if (Intrinsics.areEqual(stoppedActivity, activity)) {
                                        Lazy<RequestLocationPermissionHelper> lazy = RequestLocationPermissionHelper.LIZJ;
                                        if (C1488460ojB.LIZ().LIZ) {
                                            Intent intent = new Intent(stoppedActivity, (Class<?>) FloatGuideInSettingActivity.class);
                                            GuideAnimUtil.AnimType animType2 = animType;
                                            String str3 = str;
                                            intent.putExtra("anim_type", animType2);
                                            intent.putExtra("enter_from", str3);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(stoppedActivity, intent);
                                        }
                                    }
                                }
                            };
                            C20547515Lq c20547515Lq = FloatGuideInSettingActivity.g;
                            c20547515Lq.a = interfaceC20547615Lr;
                            activity.getApplication().registerActivityLifecycleCallbacks(c20547515Lq);
                            FloatGuideInSettingActivity.e = new WeakReference<>(activity);
                            return;
                        }
                    }
                }
            }
            LIZIZ(str, animType, 4);
        }
    }
}
