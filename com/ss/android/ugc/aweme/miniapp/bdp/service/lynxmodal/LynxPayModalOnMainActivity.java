package com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.pay.LynxModalEventHelper;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.BdpLynxModalService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.LynxModalCallback;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.miniapp.bdp.ipc.AwemePayIPCProvider;
import com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal.LynxPayModalOnMainActivity;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessManager;
import java.lang.ref.WeakReference;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class LynxPayModalOnMainActivity extends AppCompatActivity {
    public static final Companion c = new Companion(0);
    public static final ConcurrentHashMap<String, JsEventSubscriber> d = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, String> e = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, WeakReference<LynxPayModalOnMainActivity>> f = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, BulletViewModal> g = new ConcurrentHashMap<>();
    public static final Lazy<Integer> h = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(107));
    public static final Lazy<Integer> i = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(108));
    public String a;
    public boolean b;

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }

        public static void LIZJ(String uniqueId, String from) {
            String str;
            LynxPayModalOnMainActivity lynxPayModalOnMainActivity;
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(from, "from");
            WeakReference<LynxPayModalOnMainActivity> weakReferenceRemove = LynxPayModalOnMainActivity.f.remove(uniqueId);
            if (weakReferenceRemove != null && (lynxPayModalOnMainActivity = weakReferenceRemove.get()) != null && !lynxPayModalOnMainActivity.isFinishing()) {
                lynxPayModalOnMainActivity.finish();
            }
            String strRemove = LynxPayModalOnMainActivity.e.remove(uniqueId);
            if (!TextUtils.isEmpty(strRemove)) {
                BulletViewModal bulletViewModal = (BulletViewModal) TypeIntrinsics.asMutableMap(LynxPayModalOnMainActivity.g).remove(strRemove);
                if (!Intrinsics.areEqual(from, "onBulletViewRelease")) {
                    BdpPool.postMain(new ALambdaS878S0100000_47(bulletViewModal, 192));
                }
                if (bulletViewModal == null || (str = bulletViewModal.LJ) == null) {
                    str = "";
                }
                if (strRemove == null) {
                    strRemove = "";
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("containerId", strRemove).put("eventName", "host_event_close"));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                LIZLLL(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, new IpcBaseCallback<String>() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal.LynxPayModalOnMainActivity$Companion$sendCloseMsgToJsCore$1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i, String str2, String str3) {
                    }
                });
            }
        }

        public static void LIZLLL(final String mpId, final String data, final IpcBaseCallback ipcBaseCallback) {
            Intrinsics.checkNotNullParameter(mpId, "mpId");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(ipcBaseCallback, "ipcBaseCallback");
            final LaunchInfo bindLaunchInfo = ProcessManager.getBindLaunchInfo(mpId);
            if (bindLaunchInfo != null) {
                BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal.LynxPayModalOnMainActivity$Companion$sendMsgToJsCore$1$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((AwemePayIPCProvider) bindLaunchInfo.getProcessMonitor().getBdpIpc().create(AwemePayIPCProvider.class)).sendMsgToJsCore(mpId, "onLxModalEvent", data, ipcBaseCallback);
                    }
                });
            }
        }

        public static void LJ(Activity activity, Intent intent, BdpActivityResultRequest.Callback callback) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intrinsics.checkNotNullParameter(callback, "callback");
            intent.setClass(activity, LynxPayModalOnMainActivity.class);
            new BdpActivityResultRequest(activity).startForResult(intent, callback);
        }

        public final BulletCardView LIZIZ(Context context, final String mpId, final String schema, final int i, final String uniqueId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(mpId, "mpId");
            Intrinsics.checkNotNullParameter(schema, "schema");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            synchronized (this) {
                ConcurrentHashMap<String, JsEventSubscriber> concurrentHashMap = LynxPayModalOnMainActivity.d;
                if (concurrentHashMap.get(mpId) == null) {
                    JsEventSubscriber jsEventSubscriber = new JsEventSubscriber() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal.LynxPayModalOnMainActivity$Companion$registerSubscribeEventIfNeed$subscriber$1
                        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                            XReadableMap params = jsEvent.getParams();
                            if (params != null) {
                                String str = mpId;
                                try {
                                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(params.toMap()));
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.lynxmodal.LynxPayModalOnMainActivity$Companion$registerSubscribeEventIfNeed$subscriber$1", "orec1jse", "java/lang/Exception", ProfileManager.VERSION);
                                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
                                }
                                Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                LynxPayModalOnMainActivity.Companion companion = LynxPayModalOnMainActivity.c;
                                IpcBaseCallback<String> ipcBaseCallback = new IpcBaseCallback<String>() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal.LynxPayModalOnMainActivity$Companion$registerSubscribeEventIfNeed$subscriber$1$onReceiveJsEvent$1$1
                                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                                    public void onResponse(int i2, String str2, String str3) {
                                    }
                                };
                                companion.getClass();
                                LynxPayModalOnMainActivity.Companion.LIZLLL(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, ipcBaseCallback);
                            }
                        }
                    };
                    concurrentHashMap.put(mpId, jsEventSubscriber);
                    EventCenter.registerJsEventSubscriber("ma_send_lx_modal_event", jsEventSubscriber);
                }
            }
            final BulletCardView bulletCardView = new BulletCardView(context, null, 0);
            final ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
            Uri uri = Uri.parse(schema);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            bulletCardView.loadUri(uri, null, contextProviderFactory, new IBulletLifeCycle.Base() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal.LynxPayModalOnMainActivity$Companion$createBulletCardView$1
                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
                public final void onClose() {
                    onBulletViewRelease();
                    super.onClose();
                    LynxModalEventHelper.LIZ(null, LynxPayModalOnMainActivity.e.get(uniqueId), schema, LynxModalEventHelper.OPERATIONTYPE.OPEN, LynxModalEventHelper.STAGE.CLOSE, null, null);
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
                public final void onOpen() {
                    super.onOpen();
                    LynxModalEventHelper.LIZ(null, LynxPayModalOnMainActivity.e.get(uniqueId), schema, LynxModalEventHelper.OPERATIONTYPE.OPEN, LynxModalEventHelper.STAGE.OPEN, null, null);
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
                public final void onBulletViewRelease() {
                    JsEventSubscriber jsEventSubscriberRemove;
                    LynxPayModalOnMainActivity.Companion companion = LynxPayModalOnMainActivity.c;
                    String str = uniqueId;
                    companion.getClass();
                    LynxPayModalOnMainActivity.Companion.LIZJ(str, "onBulletViewRelease");
                    String mpId2 = mpId;
                    synchronized (companion) {
                        Intrinsics.checkNotNullParameter(mpId2, "mpId");
                        ConcurrentHashMap<String, LynxPayModalOnMainActivity.BulletViewModal> concurrentHashMap2 = LynxPayModalOnMainActivity.g;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<String, LynxPayModalOnMainActivity.BulletViewModal> entry : concurrentHashMap2.entrySet()) {
                            if (Intrinsics.areEqual(entry.getValue().LJ, mpId2)) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        if (linkedHashMap.isEmpty() && (jsEventSubscriberRemove = LynxPayModalOnMainActivity.d.remove(mpId2)) != null) {
                            EventCenter.unregisterJsEventSubscriber("ma_send_lx_modal_event", jsEventSubscriberRemove);
                        }
                    }
                    super.onBulletViewRelease();
                    LynxModalEventHelper.LIZ(null, LynxPayModalOnMainActivity.e.get(uniqueId), schema, LynxModalEventHelper.OPERATIONTYPE.OPEN, LynxModalEventHelper.STAGE.ONBULLETVIEWRELEASE, null, null);
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadFail(Uri uri2, Throwable e) {
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    Intrinsics.checkNotNullParameter(e, "e");
                    onBulletViewRelease();
                    super.onLoadFail(uri2, e);
                    LynxModalEventHelper.LIZ(null, LynxPayModalOnMainActivity.e.get(uniqueId), schema, LynxModalEventHelper.OPERATIONTYPE.OPEN, LynxModalEventHelper.STAGE.FAILED, Log.getStackTraceString(e), null);
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadUriSuccess(Uri uri2, IKitViewService iKitViewService) {
                    Boolean bool;
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    String sessionId = bulletCardView.getSessionId();
                    ConcurrentHashMap<String, String> concurrentHashMap2 = LynxPayModalOnMainActivity.e;
                    concurrentHashMap2.put(uniqueId, sessionId);
                    ConcurrentHashMap<String, LynxPayModalOnMainActivity.BulletViewModal> concurrentHashMap3 = LynxPayModalOnMainActivity.g;
                    int i2 = i;
                    if (i2 == 1) {
                        bool = Boolean.TRUE;
                    } else if (i2 == 0) {
                        bool = Boolean.FALSE;
                    } else {
                        bool = null;
                    }
                    concurrentHashMap3.put(sessionId, new LynxPayModalOnMainActivity.BulletViewModal(bool, bulletCardView, uniqueId, schema, mpId, new WeakReference(contextProviderFactory)));
                    super.onLoadUriSuccess(uri2, iKitViewService);
                    LynxModalEventHelper.LIZ(null, concurrentHashMap2.get(uniqueId), schema, LynxModalEventHelper.OPERATIONTYPE.OPEN, LynxModalEventHelper.STAGE.LOADSUCCESS, null, null);
                }
            });
            return bulletCardView;
        }

        public final void LIZ(int i, String mpId, String schema, int i2, final String uniqueId, final IpcBaseCallback<String> callback) throws InterruptedException {
            boolean z;
            Runnable runnable;
            Intrinsics.checkNotNullParameter(mpId, "mpId");
            Intrinsics.checkNotNullParameter(schema, "schema");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(callback, "callback");
            int i3 = 0;
            for (Map.Entry<String, BulletViewModal> entry : LynxPayModalOnMainActivity.g.entrySet()) {
                if (Intrinsics.areEqual(entry.getValue().LJ, mpId)) {
                    if (entry.getValue().LIZ != null) {
                        i3++;
                    }
                } else if (ProcessManager.getBindLaunchInfo(entry.getValue().LJ) == null) {
                    BdpPool.postMain(new ALambdaS878S0100000_47(entry, (Map.Entry<String, BulletViewModal>) 191));
                }
            }
            Lazy<Integer> lazy = LynxPayModalOnMainActivity.i;
            if (i3 >= lazy.getValue().intValue()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                callback.onResponse(4, String.valueOf(lazy.getValue().intValue()), null);
                return;
            }
            if (i2 != 0) {
                if (i2 == 1) {
                    callback.onResponse(2, "lynx is not exist", null);
                }
            } else {
                Context hostActivity = HostAppInfoUtil.getHostActivity();
                if (hostActivity == null) {
                    hostActivity = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
                }
                Intrinsics.checkNotNull(hostActivity);
                LIZIZ(hostActivity, mpId, schema, i2, uniqueId);
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            if (LynxPayModalOnMainActivity.e.get(uniqueId) == null) {
                runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal.LynxPayModalOnMainActivity$Companion$checkLynxNotExistAndGetContainerId$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (atomicBoolean.compareAndSet(false, true)) {
                            LynxPayModalOnMainActivity.Companion companion = LynxPayModalOnMainActivity.c;
                            String str = uniqueId;
                            companion.getClass();
                            LynxPayModalOnMainActivity.Companion.LIZJ(str, "failCall");
                            callback.onResponse(1, "long time not response", null);
                        }
                    }
                };
                BdpPool.postMain(i * 1000, runnable);
            } else {
                runnable = null;
            }
            while (true) {
                ConcurrentHashMap<String, String> concurrentHashMap = LynxPayModalOnMainActivity.e;
                if (concurrentHashMap.get(uniqueId) == null) {
                    if (!atomicBoolean.get()) {
                        Thread.sleep(100L);
                    } else {
                        return;
                    }
                } else {
                    BdpPool.cancelRunnable(runnable);
                    if (atomicBoolean.compareAndSet(false, true)) {
                        callback.onResponse(100, concurrentHashMap.get(uniqueId), null);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final BulletViewModal X3() {
        String str;
        String str2 = this.a;
        if (str2 != null && (str = e.get(str2)) != null) {
            return g.get(str);
        }
        return null;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        BulletCardView bulletCardView;
        super.onPause();
        BulletViewModal bulletViewModalX3 = X3();
        if (bulletViewModalX3 != null && (bulletCardView = bulletViewModalX3.LIZIZ) != null) {
            bulletCardView.onEnterBackground();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        BulletViewModal bulletViewModalX3 = X3();
        if (bulletViewModalX3 != null && bulletViewModalX3.LIZ != null) {
            bulletViewModalX3.LIZ = Boolean.FALSE;
        }
        super.onDestroy();
        BdpPool.postMain(new ALambdaS878S0100000_47(this, 194));
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(true);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BulletCardView bulletCardView;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        BulletViewModal bulletViewModalX3 = X3();
        if (bulletViewModalX3 != null && bulletViewModalX3.LIZ != null) {
            bulletViewModalX3.LIZ = Boolean.TRUE;
        }
        super.onResume();
        BulletViewModal bulletViewModalX32 = X3();
        if (bulletViewModalX32 != null && (bulletCardView = bulletViewModalX32.LIZIZ) != null) {
            bulletCardView.onEnterForeground();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.m.bd.se.lynxmodal.LynxPayModalOnMainActivity", "com_ss_android_ugc_aweme_miniapp_bdp_service_lynxmodal_LynxPayModalOnMainActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.m.bd.se.lynxmodal.LynxPayModalOnMainActivity", "com_ss_android_ugc_aweme_miniapp_bdp_service_lynxmodal_LynxPayModalOnMainActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() throws JSONException, Resources.NotFoundException, NoSuchAlgorithmException {
        BulletViewModal bulletViewModalX3;
        BulletCardView bulletCardView;
        String sessionId;
        final ALambdaS878S0100000_47 aLambdaS878S0100000_47 = new ALambdaS878S0100000_47(this, 193);
        if (this.b && (bulletViewModalX3 = X3()) != null && (bulletCardView = bulletViewModalX3.LIZIZ) != null && (sessionId = bulletCardView.getSessionId()) != null) {
            BdpLynxModalService bdpLynxModalService = (BdpLynxModalService) BdpManager.getInst().getService(BdpLynxModalService.class);
            Boolean bool = Boolean.FALSE;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("containerID", sessionId);
            bdpLynxModalService.sendLynxEvent(bool, this, "bulletOnBackPressAction", sessionId, jSONObject, new LynxModalCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal.LynxPayModalOnMainActivity$onBackPressed$1$2
                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.LynxModalCallback
                public final void onResponse(Integer num, String str) {
                    if (num == null || num.intValue() != 100) {
                        BdpLogger.e("LynxPayModalActivity", str);
                        aLambdaS878S0100000_47.invoke();
                    }
                }
            });
            return;
        }
        aLambdaS878S0100000_47.invoke();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.onWindowFocusChanged(z);
            BulletViewModal bulletViewModalX3 = X3();
            if (bulletViewModalX3 != null) {
                if (z) {
                    BulletCardView bulletCardView = bulletViewModalX3.LIZIZ;
                    if (bulletCardView != null) {
                        bulletCardView.onEnterForeground();
                        return;
                    }
                    return;
                }
                BulletCardView bulletCardView2 = bulletViewModalX3.LIZIZ;
                if (bulletCardView2 == null) {
                    return;
                }
                bulletCardView2.onEnterBackground();
                return;
            }
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        super.onWindowFocusChanged(z);
        BulletViewModal bulletViewModalX32 = X3();
        if (bulletViewModalX32 == null) {
            return;
        }
        if (z) {
            BulletCardView bulletCardView3 = bulletViewModalX32.LIZIZ;
            if (bulletCardView3 == null) {
                return;
            }
            bulletCardView3.onEnterForeground();
            return;
        }
        BulletCardView bulletCardView4 = bulletViewModalX32.LIZIZ;
        if (bulletCardView4 == null) {
            return;
        }
        bulletCardView4.onEnterBackground();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        String stringExtra2;
        boolean zBooleanValue;
        BulletCardView bulletCardViewLIZIZ;
        ViewGroup viewGroup;
        BooleanParam booleanParamLIZLLL;
        Boolean value;
        String name = LynxPayModalOnMainActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(false);
        String stringExtra3 = getIntent().getStringExtra("containerId");
        boolean z = !TextUtils.isEmpty(stringExtra3);
        if (z) {
            BulletViewModal bulletViewModal = g.get(stringExtra3);
            if (bulletViewModal != null) {
                stringExtra = bulletViewModal.LIZLLL;
            } else {
                stringExtra = null;
            }
            BulletViewModal bulletViewModal2 = g.get(stringExtra3);
            if (bulletViewModal2 != null) {
                stringExtra2 = bulletViewModal2.LIZJ;
            } else {
                stringExtra2 = null;
            }
        } else {
            stringExtra = getIntent().getStringExtra("schema");
            stringExtra2 = getIntent().getStringExtra("uniqueId");
        }
        this.a = stringExtra2;
        if (!TextUtils.isEmpty(stringExtra) && !TextUtils.isEmpty(this.a)) {
            SchemaService.Companion companion = SchemaService.Companion;
            SchemaService companion2 = companion.getInstance();
            SchemaService companion3 = companion.getInstance();
            Uri uri = Uri.parse(stringExtra);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            BDXContainerModel bDXContainerModel = (BDXContainerModel) companion2.generateSchemaModel(companion3.generateSchemaData(null, uri), BDXContainerModel.class);
            if (bDXContainerModel != null && (booleanParamLIZLLL = bDXContainerModel.LIZLLL()) != null && (value = booleanParamLIZLLL.getValue()) != null) {
                zBooleanValue = value.booleanValue();
            } else {
                zBooleanValue = false;
            }
            this.b = zBooleanValue;
            ConcurrentHashMap<String, WeakReference<LynxPayModalOnMainActivity>> concurrentHashMap = f;
            String str = this.a;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            concurrentHashMap.put(str, new WeakReference<>(this));
            int intExtra = getIntent().getIntExtra("isShowInt", -2);
            if (z) {
                BulletViewModal bulletViewModalX3 = X3();
                if (bulletViewModalX3 != null) {
                    bulletCardViewLIZIZ = bulletViewModalX3.LIZIZ;
                }
                BdpLogger.e("LynxPayModalActivity", "bulletCardView is null");
                finish();
                return;
            }
            Companion companion4 = c;
            String stringExtra4 = getIntent().getStringExtra("mpId");
            if (stringExtra4 == null) {
                stringExtra4 = "";
            }
            if (stringExtra == null) {
                stringExtra = "";
            }
            String str3 = this.a;
            if (str3 != null) {
                str2 = str3;
            }
            bulletCardViewLIZIZ = companion4.LIZIZ(this, stringExtra4, stringExtra, intExtra, str2);
            if (bulletCardViewLIZIZ != null) {
                ViewParent parent = bulletCardViewLIZIZ.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, bulletCardViewLIZIZ);
                }
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, bulletCardViewLIZIZ);
                return;
            }
            BdpLogger.e("LynxPayModalActivity", "bulletCardView is null");
            finish();
            return;
        }
        BdpLogger.e("LynxPayModalActivity", "schema is null and uniqueId is null");
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i2);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LynxPayModalOnMainActivity.class.getName(), null);
        }
        return super.onKeyDown(i2, keyEvent);
    }

    public static final class BulletViewModal {
        public Boolean LIZ;
        public final BulletCardView LIZIZ;
        public final String LIZJ;
        public final String LIZLLL;
        public final String LJ;
        public final WeakReference<ContextProviderFactory> LJFF;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BulletViewModal)) {
                return false;
            }
            BulletViewModal bulletViewModal = (BulletViewModal) obj;
            return Intrinsics.areEqual(this.LIZ, bulletViewModal.LIZ) && Intrinsics.areEqual(this.LIZIZ, bulletViewModal.LIZIZ) && Intrinsics.areEqual(this.LIZJ, bulletViewModal.LIZJ) && Intrinsics.areEqual(this.LIZLLL, bulletViewModal.LIZLLL) && Intrinsics.areEqual(this.LJ, bulletViewModal.LJ) && Intrinsics.areEqual(this.LJFF, bulletViewModal.LJFF);
        }

        public final int hashCode() {
            Boolean bool = this.LIZ;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            BulletCardView bulletCardView = this.LIZIZ;
            return ((((((((iHashCode + (bulletCardView != null ? bulletCardView.hashCode() : 0)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode();
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BulletViewModal(isShow=");
            sb.append(this.LIZ);
            sb.append(", bulletCardView=");
            sb.append(this.LIZIZ);
            sb.append(", uniqueId=");
            sb.append(this.LIZJ);
            sb.append(", schema=");
            sb.append(this.LIZLLL);
            sb.append(", mpId=");
            sb.append(this.LJ);
            sb.append(", contextProviderFactory=");
            sb.append(this.LJFF);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public BulletViewModal(Boolean bool, BulletCardView bulletCardView, String uniqueId, String schema, String mpId, WeakReference<ContextProviderFactory> contextProviderFactory) {
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(schema, "schema");
            Intrinsics.checkNotNullParameter(mpId, "mpId");
            Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
            this.LIZ = bool;
            this.LIZIZ = bulletCardView;
            this.LIZJ = uniqueId;
            this.LIZLLL = schema;
            this.LJ = mpId;
            this.LJFF = contextProviderFactory;
        }
    }
}
