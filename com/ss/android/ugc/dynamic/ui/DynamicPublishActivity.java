package com.ss.android.ugc.dynamic.ui;

import X.C0TKB;
import X.C0TTR;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1388880m8Z;
import X.C1FHE;
import X.C2268221DjV;
import X.C23658098r;
import X.C706280RgN;
import X.InterfaceC679930Qey;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS49S0100000_12;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.facebook.drawee.view.SimpleDraweeView;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.dynamic.network.api.ActivityInfoApi;
import com.ss.android.ugc.dynamic.ui.PublishState;
import com.ss.android.ugc.dynamic.utils.DynamicToolsHelperKt;
import com.ss.android.ugc.tools.view.widget.CircularProgressView;
import com.ss.ugc.aweme.creative.PublishModel;
import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes47.dex */
public final class DynamicPublishActivity extends AbsActivityAdaptationActivity implements CoroutineScope {
    public String k;
    public ActivityInfoApi.ActivityInfo n;
    public boolean p;
    public C1FHE r;

    /* renamed from: t, reason: collision with root package name */
    public String f13799t;
    public final /* synthetic */ CoroutineScope d = CoroutineScopeKt.MainScope();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 374));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 375));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 376));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 377));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 371));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 372));
    public final C706280RgN l = new C706280RgN();

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13798m = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 373));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 365));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1113));
    public final boolean s = true;
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 366));

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.d.getCoroutineContext();
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity
    public final boolean isRegisterEventBus() {
        return true;
    }

    public final CircularProgressView j4() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CircularProgressView) value;
    }

    public final CircularProgressView k4() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CircularProgressView) value;
    }

    public final DmtTextView l4() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final DmtTextView n4() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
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

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        ActivityInfoApi.ActivityInfo activityInfo;
        ActivityInfoApi.CommonConfig commonConfig;
        String drawAwardInfo;
        if (this.p && (activityInfo = this.n) != null && (commonConfig = activityInfo.getCommonConfig()) != null && (drawAwardInfo = commonConfig.getDrawAwardInfo()) != null && drawAwardInfo.length() != 0) {
            C706280RgN c706280RgN = this.l;
            Intrinsics.checkNotNullParameter(c706280RgN, "<this>");
            C1388880m8Z.LJIIIIZZ(c706280RgN, "onBackPressed", null);
            return;
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.dy.ui.dyn33", "com_ss_android_ugc_dynamic_ui_DynamicPublishActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.dy.ui.dyn33", "com_ss_android_ugc_dynamic_ui_DynamicPublishActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
    
        r0 = r16.n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
    
        if (r0 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
    
        r0 = r0.getCommonConfig();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0061, code lost:
    
        if (r0 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0063, code lost:
    
        r0 = r0.getLynxPkgSchema();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        if (r0 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0069, code lost:
    
        r0 = r0.getPublishEndTest();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006d, code lost:
    
        if (r0 != null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006f, code lost:
    
        r0 = r16.n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0071, code lost:
    
        if (r0 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0073, code lost:
    
        r0 = r0.getCommonConfig();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        if (r0 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0079, code lost:
    
        r0 = r0.getLynxPkgSchema();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007d, code lost:
    
        if (r0 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
    
        r0 = r0.getTotalTest();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        if (r0 != null) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o4() {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.dynamic.ui.DynamicPublishActivity.o4():void");
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        BaseShortVideoContext editModel;
        PublishModel publishModel;
        String coverImagePath;
        ActivityInfoApi.ActivityInfo activityInfo;
        String name = DynamicPublishActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0144);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.fullScreen(true);
        immersionBarWith.init();
        String stringExtra = getIntent().getStringExtra("dynamic_publish_id");
        if (stringExtra != null) {
            this.k = stringExtra;
            this.r = new C1FHE(this, stringExtra);
            C0TKB c0tkbLJIIJJI = C2268221DjV.LIZ().LJIIJJI();
            String str = this.k;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishId");
                str = null;
            }
            if (c0tkbLJIIJJI.LJII(str) instanceof C0TTR) {
                q4(PublishState.Success.a);
            }
            if (this.s) {
                findViewById(R.id.t_z_res_0x7f0a84e2).setVisibility(8);
                findViewById(R.id.u53).setVisibility(8);
            } else {
                ACListenerS49S0100000_12 aCListenerS49S0100000_12 = new ACListenerS49S0100000_12(this, 64);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.llv), aCListenerS49S0100000_12);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.llw), aCListenerS49S0100000_12);
                ACListenerS42S0100000_4 aCListenerS42S0100000_4 = new ACListenerS42S0100000_4(this, 589);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.u6t), aCListenerS42S0100000_4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.u6u), aCListenerS42S0100000_4);
                C0TKB c0tkbLJIIJJI2 = C2268221DjV.LIZ().LJIIJJI();
                String str2 = this.k;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publishId");
                    str2 = null;
                }
                com.ss.android.ugc.aweme.shortvideo.publish.PublishModel publishModel2 = c0tkbLJIIJJI2.getPublishModel(str2);
                if (publishModel2 != null && (editModel = publishModel2.getEditModel()) != null && (publishModel = editModel.getPublishModel()) != null && (coverImagePath = publishModel.getCoverImagePath()) != null) {
                    Object value = this.i.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    ((SimpleDraweeView) value).setImageURI(Uri.fromFile(new File(coverImagePath)).toString());
                    Object value2 = this.j.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    ((SimpleDraweeView) value2).setImageURI(Uri.fromFile(new File(coverImagePath)).toString());
                } else {
                    BuildersKt__Builders_commonKt.launch$default(this, null, null, new DynamicPublishActivity$initCoverView$2(this, null), 3, null);
                }
            }
            if (getIntent().hasExtra("dynamic_record_activity_info")) {
                activityInfo = (ActivityInfoApi.ActivityInfo) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), getIntent().getStringExtra("dynamic_record_activity_info"), ActivityInfoApi.ActivityInfo.class);
            } else {
                activityInfo = (ActivityInfoApi.ActivityInfo) getIntent().getParcelableExtra("activity_info");
            }
            this.n = activityInfo;
            if (activityInfo != null) {
                o4();
                return;
            }
            String stringExtra2 = getIntent().getStringExtra("schema_mode_id");
            if (stringExtra2 == null) {
                stringExtra2 = getIntent().getStringExtra("dynamic_record_schema_mode_id");
            }
            String str3 = (String) this.o.getValue();
            if (str3 == null || stringExtra2 == null) {
                return;
            }
            InterfaceC679930Qey interfaceC679930QeyLIZ = C23658098r.LIZ(this);
            interfaceC679930QeyLIZ.show();
            DynamicToolsHelperKt.LIZ(str3, stringExtra2, new ALambdaS522S0200000_50(this, interfaceC679930QeyLIZ, 58), new ALambdaS946S0100000_9(interfaceC679930QeyLIZ, 89));
            return;
        }
        throw new RuntimeException("publish_id should not be null");
    }

    public final void q4(PublishState publishState) {
        if (publishState instanceof PublishState.Success) {
            j4().setVisibility(8);
            k4().setVisibility(8);
            l4().setVisibility(8);
            n4().setVisibility(8);
            findViewById(R.id.u6v).setVisibility(8);
            findViewById(R.id.u6w).setVisibility(8);
            findViewById(R.id.ll6).setVisibility(0);
            findViewById(R.id.ll7).setVisibility(0);
            findViewById(R.id.u6x).setVisibility(0);
            findViewById(R.id.u6y).setVisibility(0);
            return;
        }
        if (publishState instanceof PublishState.Failure) {
            j4().setVisibility(8);
            k4().setVisibility(8);
            l4().setVisibility(8);
            n4().setVisibility(8);
            findViewById(R.id.u6v).setVisibility(8);
            findViewById(R.id.u6w).setVisibility(8);
            findViewById(R.id.llz).setVisibility(0);
            findViewById(R.id.ll0).setVisibility(0);
            findViewById(R.id.u6t).setVisibility(0);
            findViewById(R.id.u6u).setVisibility(0);
            return;
        }
        if (publishState instanceof PublishState.Start) {
            j4().setVisibility(0);
            k4().setVisibility(0);
            l4().setVisibility(0);
            n4().setVisibility(0);
            findViewById(R.id.u6v).setVisibility(0);
            findViewById(R.id.u6w).setVisibility(0);
            findViewById(R.id.llz).setVisibility(8);
            findViewById(R.id.ll0).setVisibility(8);
            findViewById(R.id.u6t).setVisibility(8);
            findViewById(R.id.u6u).setVisibility(8);
            j4().setProgress(0.0f);
            k4().setProgress(0.0f);
            l4().setText(getString(R.string.__res_0x7f1129b0, 0));
            n4().setText(getString(R.string.__res_0x7f1129b0, 0));
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DynamicPublishActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
