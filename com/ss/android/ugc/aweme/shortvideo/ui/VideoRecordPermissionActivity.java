package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0RZ0;
import X.C0RZI;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1339120kqJ;
import X.C1339650krA;
import X.C1G59;
import X.C2317371Fga;
import X.C682710QjS;
import X.C683690Ql2;
import X.C683740Ql7;
import X.C683750Ql8;
import X.C683760Ql9;
import X.C702060RYz;
import X.HandlerC285100Azh;
import X.InterfaceC497690JWy;
import Y.AObjectS110S0000000_16;
import Y.AObjectS307S0100000_16;
import Y.AObjectS496S0100000_16;
import Y.ARunnableS352S0100000_16;
import Y.ATListenerS612S0100000_1;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.ShootScanConfig;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewPageEnable;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.permission.RecordPermissionConfig;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import defpackage.v2;
import dmt.av.video.router.CreativeRouterBlockManager;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class VideoRecordPermissionActivity extends AbsActivityAdaptationActivity {
    public static final /* synthetic */ int k = 0;
    public final HandlerC285100Azh d;
    public boolean e;
    public String f;
    public String g;
    public String h;
    public RecordPermissionConfig i;
    public EditReportModel j;

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity
    public final int getStatusBarColor() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.uikit_transparent);
    }

    public VideoRecordPermissionActivity() {
        HandlerC285100Azh handlerC285100Azh = new HandlerC285100Azh(this);
        QmiHandler.setName2(handlerC285100Azh, "VideoRecordPermissionActivity_<init>_handler");
        this.d = handlerC285100Azh;
        this.e = false;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
    }

    public final void j4() {
        this.i = C683750Ql8.LIZJ(this);
        CreativePermissionManager.LJJIIJ();
        C683760Ql9.LIZ(this.i, this);
        this.d.LJI(new ARunnableS352S0100000_16(this, 19));
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LIZ(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onPause();
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.utils.PageStackManager");
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("sLastPage");
            declaredField.setAccessible(true);
            declaredField.set(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, getClass());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.vid59", "opau", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.vid59", "com_ss_android_ugc_aweme_shortvideo_ui_VideoRecordPermissionActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.ui.vid59", "com_ss_android_ugc_aweme_shortvideo_ui_VideoRecordPermissionActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity
    public final void setStatusBarColor() {
        int i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), Integer.MIN_VALUE);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        C2317371Fga.LJJIII.getUiService().getClass();
        if (TiktokSkinHelper.isNightMode()) {
            i = 0;
        } else {
            i = 8192;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, i | 1024);
        getWindow().setStatusBarColor(getStatusBarColor());
    }

    public final void k4() {
        IExternalService orNull;
        if (this.e && (orNull = IExternalService.Companion.getOrNull()) != null) {
            orNull.openPlatformRecordEventService().postOpenPlatformEvent(new C683740Ql7("Success"));
        }
        if (getIntent().getExtras() != null && "theme".equals(getIntent().getExtras().getString("request_permission_from"))) {
            Intent intent = new Intent();
            intent.putExtra("permission_ok", true);
            setResult(-1, intent);
            finish();
            return;
        }
        AVPerformance.a.step("av_video_record_init", "startVideoRecordActivity");
        if (!isFinishing() && !this.c && !isDestroyed()) {
            C2317371Fga.LJ();
            if (SearchVisionScanNewPageEnable.INSTANCE.getEnable()) {
                Bundle extras = getIntent().getExtras();
                if (extras.containsKey("shoot_scan_config") && ((ShootScanConfig) extras.getSerializable("shoot_scan_config")).getEnterScan()) {
                    C0RZ0.LIZIZ(this, getIntent(), new AObjectS307S0100000_16(this, 18));
                    return;
                }
            }
            C702060RYz.LIZIZ(this, getIntent(), new AObjectS307S0100000_16(this, 10));
            return;
        }
        RuntimeBehaviorManager.LIZJ("2");
    }

    public static boolean q4(Intent intent) {
        if (intent == null || !intent.getBooleanExtra("enter_record_from_other_platform", false)) {
            return false;
        }
        return true;
    }

    public static boolean n4(Intent intent) {
        if (intent != null && "main".equals(intent.getStringExtra("from"))) {
            return true;
        }
        return false;
    }

    public static boolean o4(Intent intent) {
        BaseShareContext baseShareContext;
        if (intent == null || (baseShareContext = (BaseShareContext) intent.getSerializableExtra("extra_share_context")) == null || baseShareContext.getEnterIntoType() != BaseShareContext.EnterIntoType.ENTER_INTO_RECORD) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.LJ(this, intent, null);
        }
        if (q4(intent)) {
            j4();
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            getIntent();
            largeTransaction.getClass();
            LargeTransaction.LJIIL(this, bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.LJ(this, getIntent(), bundle);
        }
        if (getIntent() != null && getIntent().getExtras() != null) {
            Parcelable parcelableExtra = getIntent().getParcelableExtra("EXTRA_PUBLISH_EXTERNAL_MODEL");
            if (parcelableExtra instanceof PublishExternalModel) {
                this.f = ((PublishExternalModel) parcelableExtra).getActivityMobContent();
            }
            this.g = getIntent().getExtras().getString("creation_id");
            Serializable serializable = getIntent().getExtras().getSerializable("EXTRA_EDIT_REPORT_MODEL");
            if (serializable instanceof EditReportModel) {
                EditReportModel editReportModel = (EditReportModel) serializable;
                this.h = editReportModel.getShootWay();
                this.j = editReportModel;
            }
        }
        if (!CreativeRouterBlockManager.LIZ("VideoRecordPermissionActivity", this.h)) {
            finish();
            return;
        }
        new AObjectS496S0100000_16(this, 20);
        C683690Ql2.LIZ(this.f, this.j, this.g);
        this.e = o4(getIntent());
        if (CreativeLoginDSLKt.LJIIIIZZ()) {
            CreativeLoginDSLKt.LIZ(new AObjectS307S0100000_16(this, 11));
        } else {
            l4(this, getIntent(), new AObjectS496S0100000_16(this, 23), new AObjectS496S0100000_16(this, 28));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, new FrameLayout(this) { // from class: X.04F7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this, null, 0);
                    Intrinsics.checkNotNullParameter(this, "context");
                    setImportantForAccessibility(2);
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ATListenerS612S0100000_1(this, 3));
                }

                @Override // android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.VideoRecordPermissionView", "com_ss_android_ugc_aweme_shortvideo_ui_VideoRecordPermissionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void l4(Activity activity, Intent intent, Function0<Unit> function0, Function0<Unit> function02) {
        boolean z;
        IExternalService orNull;
        IExternalService orNull2;
        IExternalService orNull3;
        IExternalService orNull4;
        IExternalService orNull5;
        boolean zEquals = "shortcut".equals(intent.getStringExtra("shoot_way"));
        if (C2317371Fga.LJIJI.isTeenModeOn()) {
            RuntimeBehaviorManager.LIZ("TE");
            if (zEquals) {
                CreativeStyleToastFactory.LIZJ(activity.getApplicationContext(), activity.getString(R.string.__res_0x7f1188ce));
            } else {
                CreativeStyleToastFactory.LIZJ(activity.getApplicationContext(), activity.getString(R.string.__res_0x7f1188ca));
            }
            function02.invoke();
            return;
        }
        if (intent.hasExtra("creation")) {
            intent.getSerializableExtra("creation");
        }
        boolean booleanExtra = intent.getBooleanExtra("enter_record_directly_from_system", false);
        boolean booleanExtra2 = intent.getBooleanExtra("recreate_record_activity_support", false);
        boolean booleanExtra3 = intent.getBooleanExtra("extra_recreate_record_activity", false);
        boolean booleanExtra4 = intent.getBooleanExtra("extra_retake_from_advanced", false);
        if (TextUtils.equals(intent.getStringExtra("request_permission_from"), "theme") && C682710QjS.LIZ) {
            z = true;
        } else {
            z = false;
        }
        if (booleanExtra) {
            if (o4(intent) && (orNull5 = IExternalService.Companion.getOrNull()) != null) {
                orNull5.openPlatformRecordEventService().postOpenPlatformEvent(new C683740Ql7("Another video is currently uploading"));
            }
            RuntimeBehaviorManager.LIZLLL("camera_error", "2", "recording");
            function02.invoke();
            return;
        }
        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).xRtcSDKAbilityService().getClass();
        if (XrtcProxyServiceImpl.LJJIJ().LJIIJJI()) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1124ad, activity.getApplicationContext());
            function02.invoke();
            return;
        }
        if (((C1339650krA) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).xRtcSDKAbilityService()).LIZ()) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1124ac, activity.getApplicationContext());
            function02.invoke();
            return;
        }
        if (C2317371Fga.LJFF()) {
            if (o4(intent) && (orNull4 = IExternalService.Companion.getOrNull()) != null) {
                orNull4.openPlatformRecordEventService().postOpenPlatformEvent(new C683740Ql7(activity.getString(R.string.__res_0x7f1174fe)));
            }
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1174fe, activity.getApplicationContext());
            RuntimeBehaviorManager.LIZLLL("camera_error", "2", "living");
            function02.invoke();
            return;
        }
        if (q4(intent) && C0RZI.LIZ()) {
            if (o4(intent) && (orNull3 = IExternalService.Companion.getOrNull()) != null) {
                orNull3.openPlatformRecordEventService().postOpenPlatformEvent(new C683740Ql7("Another video is currently uploading"));
            }
            RuntimeBehaviorManager.LIZLLL("camera_error", "2", "recording");
            function02.invoke();
            return;
        }
        if (!n4(intent) && !q4(intent) && C0RZI.LIZ() && !booleanExtra2 && !booleanExtra3 && !booleanExtra4 && !z && !C0RZI.LIZ) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Recording status:");
            sb.append(C2317371Fga.LIZIZ());
            sb.append(" recreatedSupport: ");
            sb.append(booleanExtra2);
            C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
            CreativeMonitorExperiment.LJIIJ("record", new AObjectS110S0000000_16(10));
            InterfaceC497690JWy interfaceC497690JWy = C2317371Fga.LJIJI;
            if (interfaceC497690JWy != null && interfaceC497690JWy.getCurrentUser() != null && interfaceC497690JWy.getCurrentUser().LIZ()) {
                if (o4(intent) && (orNull2 = IExternalService.Companion.getOrNull()) != null) {
                    orNull2.openPlatformRecordEventService().postOpenPlatformEvent(new C683740Ql7(activity.getString(R.string.__res_0x7f1174fe)));
                }
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1174fe, activity.getApplicationContext());
            } else {
                if (o4(intent) && (orNull = IExternalService.Companion.getOrNull()) != null) {
                    orNull.openPlatformRecordEventService().postOpenPlatformEvent(new C683740Ql7("Another video is currently uploading"));
                }
                if (!zEquals) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1132d6, activity.getApplicationContext());
                }
            }
            RuntimeBehaviorManager.LIZLLL("camera_error", "2", "recording");
            function02.invoke();
            return;
        }
        IExternalService orNull6 = IExternalService.Companion.getOrNull();
        if (orNull6 != null && orNull6.publishService().checkIsAlreadyPublished(activity)) {
            function0.invoke();
            return;
        }
        CreativeMonitorExperiment.LJIIJ("record", new AObjectS110S0000000_16(11));
        if (o4(intent) && orNull6 != null) {
            orNull6.openPlatformRecordEventService().postOpenPlatformEvent(new C683740Ql7("Another video is currently uploading"));
        }
        RuntimeBehaviorManager.LIZLLL("camera_error", "2", "publishing");
        function02.invoke();
    }
}
