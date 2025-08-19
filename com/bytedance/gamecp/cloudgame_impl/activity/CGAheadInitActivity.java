package com.bytedance.gamecp.cloudgame_impl.activity;

import X.AbstractC1759200vlr;
import X.C122J;
import X.C124P;
import X.C124V;
import X.C124W;
import X.C124X;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C127V;
import X.C129D;
import X.C129P;
import X.C12A2;
import X.C1681010tjk;
import X.C19613511hi;
import X.C197347123a;
import X.C197349123c;
import X.C197358123l;
import X.C197407125i;
import X.C197433126i;
import X.C19758012Bz;
import X.C846970X4i;
import Y.AConsumerS126S0100000_39;
import Y.AObjectS176S0100000_39;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.bussiness.queue.CGAheadInitController;
import com.bytedance.gamecp.cloudgame_impl.dialog.DoubleBallLoadingDialog;
import com.bytedance.gamecp.cloudgame_impl.instance.CGInstanceManagerV2;
import com.bytedance.gamecp.cloudgame_impl.model.ActivityLifecycleState;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContextProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.dispatcher.CGRuntimeProviderDispatcher;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGInitProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGQueueProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.monitor.CGCoreMonitor;
import com.bytedance.gamecp.cloudgame_impl.utils.PreCheckUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CGAheadInitActivity extends FragmentActivity implements C12A2 {
    public static final TransmitHandler j;
    public static final Map<String, C197433126i> k;
    public static final PublishSubject<Unit> l;
    public boolean a;
    public boolean b;
    public LiveData<AbstractC1759200vlr> c;
    public CloudGameStartParam d;
    public CGAheadInitController e;
    public DoubleBallLoadingDialog f;
    public Disposable g;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(228));
    public final AObjectS176S0100000_39 i = new AObjectS176S0100000_39(this, 2);

    @Override // X.C12A2
    public final Context getContext() {
        return this;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        if (this.b) {
            D();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() throws JSONException {
        super.onPause();
        Y3(ActivityLifecycleState.ON_PAUSE);
    }

    public final C19758012Bz X3() {
        String str;
        C197358123l c197358123lLIZJ;
        CloudGameStartParam cloudGameStartParam = this.d;
        if (cloudGameStartParam != null && (str = cloudGameStartParam.LIZLLL) != null && (c197358123lLIZJ = CGInstanceManagerV2.LIZJ(str)) != null) {
            return c197358123lLIZJ.LIZ;
        }
        return null;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() throws JSONException {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        Y3(ActivityLifecycleState.ON_START);
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CGAheadInitActivity_<clinit>_uiHandles");
        j = transmitHandler;
        k = new LinkedHashMap();
        PublishSubject<Unit> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        l = publishSubjectCreate;
    }

    @Override // X.C12A2
    public final void D() {
        CGRuntimeContextProvider cGRuntimeContextProvider;
        C124V c124vLJJJLIIL;
        W3(false);
        CGAheadInitController cGAheadInitController = this.e;
        if (cGAheadInitController != null) {
            C19758012Bz c19758012BzLIZJ = cGAheadInitController.LIZJ();
            if (c19758012BzLIZJ != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012BzLIZJ.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (c124vLJJJLIIL = cGRuntimeContextProvider.LJJJLIIL()) != null) {
                c124vLJJJLIIL.LIZ();
            }
            CGInstanceManagerV2.LJFF(cGAheadInitController.LIZIZ.LIZLLL);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        CGInitProvider cGInitProvider;
        super.onDestroy();
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        C19758012Bz c19758012BzX3 = X3();
        if (c19758012BzX3 != null && (cGInitProvider = (CGInitProvider) c19758012BzX3.LIZIZ(Reflection.getOrCreateKotlinClass(CGInitProvider.class))) != null) {
            cGInitProvider.LJJJJZI(this);
        } else {
            C197347123a.LIZLLL("CGAheadInitActivity", "onDestroy, cgInitProvider is null");
        }
        Y3(ActivityLifecycleState.ON_DESTROY);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() throws JSONException {
        Object objCreateFailure;
        C197407125i c197407125i;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        try {
            if (this.a) {
                this.a = false;
                finish();
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.act.CGAheadInitActivity", "com_bytedance_gamecp_cloudgame_impl_activity_CGAheadInitActivity__onResume$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            String str = "onresume finish, err = " + thM1869exceptionOrNullimpl;
            C197347123a.LIZ("CGAheadInitActivity", str);
            C19758012Bz c19758012BzX3 = X3();
            if (c19758012BzX3 != null && (c197407125i = (C197407125i) c19758012BzX3.LIZIZ(Reflection.getOrCreateKotlinClass(C197407125i.class))) != null) {
                c197407125i.LJJLI(str);
            }
        }
        Y3(ActivityLifecycleState.ON_RESUME);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() throws JSONException {
        super.onStop();
        Y3(ActivityLifecycleState.ON_STOP);
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.act.CGAheadInitActivity", "com_bytedance_gamecp_cloudgame_impl_activity_CGAheadInitActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.g.cl.act.CGAheadInitActivity", "com_bytedance_gamecp_cloudgame_impl_activity_CGAheadInitActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        C197347123a.LIZLLL("CGAheadInitActivity", "onNewIntent");
    }

    public final void W3(boolean z) {
        CGInitProvider cGInitProvider;
        C19758012Bz c19758012BzX3 = X3();
        if (c19758012BzX3 != null && (cGInitProvider = (CGInitProvider) c19758012BzX3.LIZIZ(Reflection.getOrCreateKotlinClass(CGInitProvider.class))) != null) {
            cGInitProvider.LJJJJZI(this);
        }
        if (((C124P) this.h.getValue()).LIZ() && z) {
            this.a = true;
        } else {
            finish();
        }
    }

    @Override // X.C12A2
    public final void LLLLLLLLLL(String reason) {
        C197407125i c197407125i;
        CGRuntimeProviderDispatcher cGRuntimeProviderDispatcher;
        C129P c129p;
        CloudGameStartParam cloudGameStartParam;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (Intrinsics.areEqual(reason, "account_upgrade") && (cloudGameStartParam = this.d) != null) {
            cloudGameStartParam.LJFF(true);
        }
        CGAheadInitController cGAheadInitController = this.e;
        if (cGAheadInitController != null) {
            Lazy lazy = PreCheckUtils.LIZ;
            if (!PreCheckUtils.LIZ(cGAheadInitController.LIZIZ)) {
                C197347123a.LIZLLL(cGAheadInitController.LIZLLL, "failRetry 命中防抖动检测");
                return;
            }
            C19758012Bz c19758012BzLIZJ = cGAheadInitController.LIZJ();
            if (c19758012BzLIZJ != null) {
                c197407125i = (C197407125i) c19758012BzLIZJ.LIZIZ(Reflection.getOrCreateKotlinClass(C197407125i.class));
            } else {
                c197407125i = null;
            }
            C124W c124wLIZ = C197349123c.LIZ(cGAheadInitController.LIZIZ.LIZLLL);
            CGQueueProvider cGQueueProviderLIZIZ = cGAheadInitController.LIZIZ();
            if (cGQueueProviderLIZIZ != null) {
                cGQueueProviderLIZIZ.b = false;
            }
            if (c197407125i != null) {
                c197407125i.LJJLJ(false);
                c197407125i.LJJLIIIJJI(reason);
            }
            if (c124wLIZ != null) {
                C124X c124x = c124wLIZ.f;
                c124x.getClass();
                c124x.LIZIZ = System.currentTimeMillis();
            }
            C19758012Bz c19758012BzLIZJ2 = cGAheadInitController.LIZJ();
            if (c19758012BzLIZJ2 != null && (cGRuntimeProviderDispatcher = c19758012BzLIZJ2.LIZJ) != null && (c129p = (C129P) cGRuntimeProviderDispatcher.LIZJ.getValue()) != null) {
                c129p.LJJJIL(reason);
            }
            cGAheadInitController.LJFF();
        }
    }

    public final void Y3(ActivityLifecycleState activityLifecycleState) throws JSONException {
        JSONObject jSONObjectLJJJJZI;
        C197407125i c197407125i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current lifecycle: ");
        sb.append(activityLifecycleState.name());
        C197347123a.LIZLLL("CGAheadInitActivity", StringBuilderCache.release(sb));
        C19758012Bz c19758012BzX3 = X3();
        if (c19758012BzX3 != null && (c197407125i = (C197407125i) c19758012BzX3.LIZIZ(Reflection.getOrCreateKotlinClass(C197407125i.class))) != null) {
            jSONObjectLJJJJZI = c197407125i.LJJJJZI();
        } else {
            jSONObjectLJJJJZI = null;
        }
        String lifecycleState = activityLifecycleState.name();
        Intrinsics.checkNotNullParameter(lifecycleState, "lifecycleState");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            Result.m1866constructorimpl(jSONObject2.put("lifecycle_state", lifecycleState));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.cge", "monitorInitContainerLifecycle", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        CloudGameInternalDataProvider.U.getClass();
        C1681010tjk.LIZ("cloudgaming", "boot", "init_container_lifecycle", C19613511hi.LJIILIIL(), "", null, jSONObjectLJJJJZI, jSONObject, jSONObject2);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        C197407125i c197407125i;
        CGInitProvider cGInitProvider;
        CGRuntimeProviderDispatcher cGRuntimeProviderDispatcher;
        C127V c127vLIZ;
        String name = CGAheadInitActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("cg_ahead_queue_data_key");
        if (stringExtra == null) {
            stringExtra = "";
        }
        C197433126i c197433126iRemove = k.remove(stringExtra);
        if (c197433126iRemove == null) {
            W3(false);
            C197347123a.LIZ("CGAheadInitActivity", "onCreate passData null");
            return;
        }
        this.c = c197433126iRemove.LIZ;
        this.d = c197433126iRemove.LIZIZ;
        this.e = c197433126iRemove.LIZJ;
        Long l2 = c197433126iRemove.LIZLLL;
        if (l2 == null) {
            C197347123a.LJ("CGAheadInitActivity", "reportActLaunchDuration, but startTimestamp is null");
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis() - l2.longValue();
            C19758012Bz c19758012BzX3 = X3();
            if (c19758012BzX3 != null && (c197407125i = (C197407125i) c19758012BzX3.LIZIZ(Reflection.getOrCreateKotlinClass(C197407125i.class))) != null) {
                CGCoreMonitor cGCoreMonitor = c197407125i.d;
                JSONObject jSONObjectLJJJJZI = cGCoreMonitor.a.LJJJJZI();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", jCurrentTimeMillis);
                cGCoreMonitor.a.getClass();
                C197407125i.LJJLIL("dygame_tech_cg_init_container_launch", jSONObjectLJJJJZI, jSONObject);
            }
        }
        boolean zLIZ = C122J.LIZ(this);
        if (zLIZ) {
            C846970X4i.LIZ(getWindow());
        }
        if (((C124P) this.h.getValue()).LJ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, !zLIZ ? 1 : 0);
        }
        C19758012Bz c19758012BzX32 = X3();
        if (c19758012BzX32 != null && (cGInitProvider = (CGInitProvider) c19758012BzX32.LIZIZ(Reflection.getOrCreateKotlinClass(CGInitProvider.class))) != null) {
            if (C129D.LIZ.getValue().LJFF()) {
                cGInitProvider.d = new WeakReference<>(this);
            }
            C19758012Bz c19758012Bz = cGInitProvider.a;
            if (c19758012Bz != null && (cGRuntimeProviderDispatcher = c19758012Bz.LIZJ) != null && (c127vLIZ = cGRuntimeProviderDispatcher.LIZ()) != null) {
                c127vLIZ.LJJJJI(this);
            }
        }
        PublishSubject<Unit> publishSubject = l;
        publishSubject.onNext(Unit.INSTANCE);
        this.g = publishSubject.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 376), 99), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 377), 99));
        LiveData<AbstractC1759200vlr> liveData = this.c;
        if (liveData != null) {
            liveData.observe(this, this.i);
        }
        Y3(ActivityLifecycleState.ON_CREATE);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CGAheadInitActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
