package com.ss.android.ugc.dynamic.ui;

import X.AbstractActivityC706820RhF;
import X.AbstractC707570RiS;
import X.C0GU1;
import X.C0QZ9;
import X.C0RBG;
import X.C0TJT;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1388880m8Z;
import X.C1FEY;
import X.C1FEZ;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2317371Fga;
import X.C2382801I9j;
import X.C535150Ks2;
import X.C701580RXd;
import X.C701690RXo;
import X.C702680RaZ;
import X.C704300RdB;
import X.C706130Rg8;
import X.C706140Rg9;
import X.C706280RgN;
import X.C707560RiR;
import X.InterfaceC687550QrG;
import X.InterfaceC692890Qzs;
import X.InterfaceC697230RGk;
import Y.AConsumerS103S0100000_16;
import Y.AObjectS209S0300000_16;
import Y.AObjectS286S0100000_16;
import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.sysoptimizer.fdleak.BuildConfig;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.dynamic.commerce.core.DynamicRecordContext;
import com.ss.android.ugc.dynamic.network.api.ActivityInfoApi;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS61S0301000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class DynamicVideoRecordActivity extends AbstractActivityC706820RhF {
    public boolean q;
    public boolean r;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1116));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1125));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1123));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13800m = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(818));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1118));
    public final C706280RgN o = new C706280RgN();
    public DynamicRecordContext p = new DynamicRecordContext(0);
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1126));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13801t = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1122));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1114));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1117));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 370));
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 367));
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1121));
    public final Lazy z = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1120));
    public final Lazy A = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, BuildConfig.VERSION_CODE));
    public final Lazy B = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1124));

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
    }

    public final InterfaceC692890Qzs B4() {
        return (InterfaceC692890Qzs) this.l.getValue();
    }

    public final ActivityInfoApi.ActivityInfo v4() {
        return (ActivityInfoApi.ActivityInfo) this.x.getValue();
    }

    public final InterfaceC687550QrG w4() {
        return (InterfaceC687550QrG) this.j.getValue();
    }

    @Override // X.AbstractActivityC706820RhF, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        C706280RgN c706280RgN = this.o;
        Intrinsics.checkNotNullParameter(c706280RgN, "<this>");
        C1388880m8Z.LJIIIIZZ(c706280RgN, "lynxViewAppear", null);
    }

    public final boolean E4() {
        ActivityInfoApi.ActivityInfo activityInfoV4;
        ActivityInfoApi.CommonConfig commonConfig;
        ActivityInfoApi.TemplateConfig templateConfig;
        if (v4() == null || ((activityInfoV4 = v4()) != null && (commonConfig = activityInfoV4.getCommonConfig()) != null && (templateConfig = commonConfig.getTemplateConfig()) != null && templateConfig.getTemplateType() == 0)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
        AVScreenAdaptPresenter.LIZ.LIZJ(576, 1024, w4().G());
        ViewGroup.LayoutParams layoutParams = w4().G().getLayoutParams();
        C706140Rg9 c706140Rg9 = (C706140Rg9) this.z.getValue();
        int i = layoutParams.width;
        int i2 = layoutParams.height;
        c706140Rg9.getClass();
        if (i != 0 && i2 != 0) {
            c706140Rg9.i = i;
            c706140Rg9.j = i2;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (!this.r && !isFinishing()) {
            this.r = true;
            C706280RgN c706280RgN = this.o;
            Intrinsics.checkNotNullParameter(c706280RgN, "<this>");
            C1388880m8Z.LJIIIIZZ(c706280RgN, "appWillResignActive", null);
        }
        if (E4()) {
            ((InterfaceC697230RGk) this.k.getValue()).De().LIZIZ();
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.dy.ui.DynamicVideoRecordActivity", "com_ss_android_ugc_dynamic_ui_DynamicVideoRecordActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.dy.ui.DynamicVideoRecordActivity", "com_ss_android_ugc_dynamic_ui_DynamicVideoRecordActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ((C0GU1) this.n.getValue()).destroy();
        C0RBG.LIZ.clear();
        C0RBG.LIZIZ.clear();
        C701690RXo.LJ().LIZLLL = null;
        C701690RXo.LJ().LJFF = null;
        C2268221DjV.LIZ().getCommerceService().removeStarAtlasInfo();
        C701580RXd.LIZ = null;
        ((InterfaceC697230RGk) this.k.getValue()).De().LIZIZ();
        this.B.getValue().getClass();
        FileUtils.LJIJ(C1FEY.LJI);
        Iterator it = ((ArrayList) C706130Rg8.LIZ).iterator();
        while (it.hasNext()) {
            FileUtils.LJIJI(((File) it.next()).getAbsolutePath());
        }
        ((ArrayList) C706130Rg8.LIZ).clear();
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        PublishModel publishModel;
        EditContextModel editContextModel;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        String creationId = null;
        if (this.r && !isFinishing()) {
            this.r = false;
            C706280RgN c706280RgN = this.o;
            Intrinsics.checkNotNullParameter(c706280RgN, "<this>");
            C1388880m8Z.LJIIIIZZ(c706280RgN, "appDidBecomeActive", null);
        }
        String strLJ = C2268221DjV.LIZ().LJIIJJI().LJ();
        if (strLJ.length() > 0 && (publishModel = C2268221DjV.LIZ().LJIIJJI().getPublishModel(strLJ)) != null) {
            VideoPublishEditModel videoPublishEditModel = this.p.f;
            if (videoPublishEditModel != null && (editContextModel = videoPublishEditModel.getEditContextModel()) != null) {
                creationId = editContextModel.getCreationId();
            }
            if (Intrinsics.areEqual(creationId, publishModel.getCreationId()) && publishModel.getPrePublishType() == 0) {
                if (!this.p.u) {
                    C2317371Fga.LIZJ.getClass();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, new Intent(this, (Class<?>) MainActivity.class));
                }
                if (this.p.i) {
                    Intent intent = getIntent();
                    intent.setComponent(new ComponentName(this, (Class<?>) DynamicPublishActivity.class));
                    intent.putExtra("dynamic_publish_id", strLJ);
                    intent.putExtra("dynamic_sticker_id", this.p.a);
                    intent.putExtra("dynamic_record_video_path", this.p.j);
                    intent.putExtra("dynamic_record_context", this.p);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
                }
                finish();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0TJT event) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(event, "event");
        VideoPublishEditModel videoPublishEditModel = this.p.f;
        if (videoPublishEditModel != null) {
            VideoPublishEditModelExt.LJIILL(videoPublishEditModel, event);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0QZ9 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        finish();
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        DynamicRecordContext dynamicRecordContext = (DynamicRecordContext) savedInstanceState.getParcelable("dynamic_record_context");
        if (dynamicRecordContext == null) {
            dynamicRecordContext = this.p;
        }
        this.p = dynamicRecordContext;
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.remove("android:fragments");
        outState.putParcelable("dynamic_record_context", this.p);
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        boolean zOptBoolean;
        boolean z2;
        boolean returnSourcePageAfterPublish;
        int i;
        ActivityInfoApi.CommonConfig commonConfig;
        ActivityInfoApi.TemplateConfig templateConfig;
        ActivityInfoApi.CommonConfig commonConfig2;
        ActivityInfoApi.TemplateConfig templateConfig2;
        String activityConfig;
        String name = DynamicVideoRecordActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        C704300RdB.LIZ(application);
        C2268221DjV.LIZ().LJJJJLL().initVESDK();
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        DynamicRecordContext dynamicRecordContext = new DynamicRecordContext(0);
        dynamicRecordContext.a = intent.getStringExtra("dynamic_sticker_id");
        if (getIntent().getIntExtra("publish_page_disable", 0) == 0) {
            z = true;
        } else {
            z = false;
        }
        ActivityInfoApi.ActivityInfo activityInfoV4 = v4();
        if (activityInfoV4 != null && (activityConfig = activityInfoV4.getActivityConfig()) != null) {
            zOptBoolean = new JSONObject(activityConfig).optBoolean("publish_end.enable", false);
        } else {
            zOptBoolean = true;
        }
        if (z && zOptBoolean) {
            z2 = true;
        } else {
            z2 = false;
        }
        dynamicRecordContext.i = z2;
        dynamicRecordContext.d = intent.getStringExtra("dynamic_activity_id");
        dynamicRecordContext.e = intent.getStringExtra("schema_mode_id");
        dynamicRecordContext.k = v4();
        dynamicRecordContext.l = intent.getStringExtra("dynamic_router_schema");
        EditReportModel editReportModelLIZIZ = C702680RaZ.LIZIZ(intent);
        dynamicRecordContext.f13796m = editReportModelLIZIZ.getEnterFrom();
        dynamicRecordContext.n = editReportModelLIZIZ.getShootWay();
        dynamicRecordContext.p = intent.getStringExtra("poi_id");
        dynamicRecordContext.q = intent.getStringExtra("poi_name");
        dynamicRecordContext.r = intent.getStringArrayListExtra("hashtags");
        dynamicRecordContext.f13797t = intent.getStringExtra("activity_anchor_itemid");
        ActivityInfoApi.ActivityInfo activityInfo = dynamicRecordContext.k;
        if (activityInfo != null && (commonConfig2 = activityInfo.getCommonConfig()) != null && (templateConfig2 = commonConfig2.getTemplateConfig()) != null) {
            returnSourcePageAfterPublish = templateConfig2.getReturnSourcePageAfterPublish();
        } else {
            returnSourcePageAfterPublish = false;
        }
        dynamicRecordContext.u = returnSourcePageAfterPublish;
        this.p = dynamicRecordContext;
        C2274291DtI.LIZ(this, new ALambdaS900S0100000_16(this, 1182));
        Intent intent2 = getIntent();
        CameraComponentModel cameraComponentModel = new CameraComponentModel();
        cameraComponentModel.j = C1FEZ.LIZ();
        cameraComponentModel.b = 180000L;
        cameraComponentModel.c = 1000L;
        if (SettingsManager.getInstance().getBooleanValue("dynamic_record_resolution_android", false)) {
            C2317371Fga.LJIILJJIL.LIZ();
            cameraComponentModel.d = C2382801I9j.LIZ;
            C2317371Fga.LJIILJJIL.LIZ();
            cameraComponentModel.e = C2382801I9j.LIZIZ;
        } else {
            cameraComponentModel.d = 576;
            cameraComponentModel.e = 1024;
        }
        cameraComponentModel.g = new ShortVideoSegments();
        cameraComponentModel.G = true;
        cameraComponentModel.L = true;
        cameraComponentModel.I = intent2.getStringExtra("creation_id");
        AlsDSLKt.LIZ(this, new ALambdaS489S0200000_16(this, cameraComponentModel, 394));
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d01a0);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.fullScreen(true);
        immersionBarWith.init();
        ((ViewGroup) this.s.getValue()).addView(w4().Of1().getCkCameraViewLikeFunction().getView());
        ActivityInfoApi.ActivityInfo activityInfoV42 = v4();
        if (activityInfoV42 == null || (commonConfig = activityInfoV42.getCommonConfig()) == null || (templateConfig = commonConfig.getTemplateConfig()) == null || templateConfig.getTemplateType() != 2) {
            Ref.LongRef longRef = new Ref.LongRef();
            Ref.LongRef longRef2 = new Ref.LongRef();
            B4().AC0().observe(this, new AObjectS209S0300000_16(this, longRef, longRef2, 8));
            B4().Xq().observe(this, new AObjectS209S0300000_16(this, longRef2, longRef, 9));
            B4().sg0().observe(this, new AObjectS286S0100000_16(this, 587));
        }
        w4().oS0().observe(this, new AObjectS286S0100000_16(this, 588));
        ((InterfaceC697230RGk) this.k.getValue()).J5().subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 1184), 74));
        ((C707560RiR) this.y.getValue()).LJIILL((AbstractC707570RiS) this.z.getValue());
        ((C707560RiR) this.y.getValue()).LJIJ(false);
        this.v.getValue();
        ALambdaS881S0100000_50 aLambdaS881S0100000_50 = new ALambdaS881S0100000_50(this, 378);
        ArrayList arrayList = new ArrayList();
        int iIntValue = ((Number) this.w.getValue()).intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                arrayList.addAll(C535150Ks2.LIZLLL(v4()));
                i = 10;
            } else {
                arrayList.add("storage");
                arrayList.add("android.permission.CAMERA");
                i = 5;
            }
        } else {
            arrayList.add("storage");
            arrayList.add("android.permission.CAMERA");
            arrayList.add("android.permission.RECORD_AUDIO");
            i = 6;
        }
        List listLIZJ = C535150Ks2.LIZJ(this, i, arrayList);
        ArrayList arrayList2 = (ArrayList) listLIZJ;
        if (arrayList2.isEmpty()) {
            aLambdaS881S0100000_50.invoke();
        } else {
            C535150Ks2.LJ(this, new ALambdaS847S0100000_16(this, 1119), new ALambdaS61S0301000_12(this, (DynamicVideoRecordActivity) listLIZJ, (List<String>) i, (int) aLambdaS881S0100000_50, (Function0<Unit>) 1), (String[]) arrayList2.toArray(new String[0]));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DynamicVideoRecordActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (((Number) this.w.getValue()).intValue() == 1) {
            return super.onKeyUp(i, keyEvent);
        }
        if (this.q && i == 4) {
            C706280RgN c706280RgN = this.o;
            Intrinsics.checkNotNullParameter(c706280RgN, "<this>");
            C1388880m8Z.LJIIIIZZ(c706280RgN, "onBackPressed", null);
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }
}
