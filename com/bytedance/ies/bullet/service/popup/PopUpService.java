package com.bytedance.ies.bullet.service.popup;

import X.C1535000pwF;
import X.C1540170q4a;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IBulletPopupFragment;
import com.bytedance.ies.bullet.service.base.IPopUpService;
import com.bytedance.ies.bullet.service.base.IPopupConfig;
import com.bytedance.ies.bullet.service.base.IPreRenderCallback;
import com.bytedance.ies.bullet.service.base.IPreRenderService;
import com.bytedance.ies.bullet.service.base.IPreRenderServiceWithBundle;
import com.bytedance.ies.bullet.service.base.PoolResult;
import com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.api.UIShowConfig;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.popup.ActivityFinishedException;
import com.bytedance.ies.bullet.service.popup.PopUpService;
import com.bytedance.ies.bullet.service.popup.PopupFragmentConfig;
import com.bytedance.ies.bullet.service.popup.PreRenderFailedException;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PopUpService extends BaseBulletService implements IPopUpService {
    public Application.ActivityLifecycleCallbacks activityLifeCycleCallBacks;
    public volatile UIShowConfig config;
    public final IPopupConfig popupConfig;
    public volatile PopupFragmentConfig popupFragmentConfig;
    public volatile boolean showNext;
    public static final C1535000pwF Companion = new C1535000pwF();
    public static final String TAG = "PopUpService";
    public static final String EVENT_PAGE_READY = "pageReady";
    public static final List<AbsPopupFragment> popupsStack = new ArrayList();
    public static final List<AbsPopupFragment> pendingDestroyPopupsStack = new ArrayList();

    @Override // com.bytedance.ies.bullet.service.base.IPopUpService
    public IPopupConfig getPopupConfig() {
        return this.popupConfig;
    }

    public PopUpService() {
        this(null);
    }

    @Override // com.bytedance.ies.bullet.service.base.IPopUpService
    public List<AbsPopupFragment> getPopupStack() {
        Companion.getClass();
        return C1535000pwF.LIZLLL();
    }

    public PopUpService(IPopupConfig iPopupConfig) {
        this.popupConfig = iPopupConfig;
    }

    @Override // com.bytedance.ies.bullet.service.base.IPopUpService
    public boolean dismiss(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Companion.getClass();
        AbsPopupFragment absPopupFragmentLIZIZ = C1535000pwF.LIZIZ(containerId);
        if (absPopupFragmentLIZIZ == null && (absPopupFragmentLIZIZ = C1535000pwF.LIZJ(containerId)) == null) {
            return false;
        }
        absPopupFragmentLIZIZ.dismissAllowingStateLoss();
        return true;
    }

    private final Uri appendViewCacheKeyIfNeed(Uri uri, String str) {
        BulletContext context = BulletContextManager.Companion.getInstance().getContext(str);
        if (context != null && Intrinsics.areEqual(new BooleanParam(context.getSchemaModelUnion().LIZ, "show_on_success", Boolean.FALSE).getValue(), Boolean.TRUE) && SchemaUtilsKt.getQueryParameterSafely(uri, "view_cache_key") == null) {
            Uri uriBuild = uri.buildUpon().appendQueryParameter("view_cache_key", UUID.randomUUID().toString()).build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "schema.buildUpon()\n     …                 .build()");
            return uriBuild;
        }
        return uri;
    }

    @Override // com.bytedance.ies.bullet.service.base.IPopUpService
    public boolean adjustHeight(int i, boolean z, boolean z2) {
        if (getPopupStack().isEmpty()) {
            return false;
        }
        return getPopupStack().get(CollectionsKt__CollectionsKt.getLastIndex(getPopupStack())).adjustHeight(i, z, z2);
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IBulletUIService
    public boolean show(final Context context, Uri schemaOrigin, final UIShowConfig config) {
        boolean z;
        Application application;
        IPreRenderService iPreRenderService;
        IPreRenderServiceWithBundle iPreRenderServiceWithBundle;
        Activity activity;
        Activity activity2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schemaOrigin, "schemaOrigin");
        Intrinsics.checkNotNullParameter(config, "config");
        final Uri uriAppendViewCacheKeyIfNeed = appendViewCacheKeyIfNeed(schemaOrigin, config.getSessionId());
        final PopupFragmentConfig popupFragmentConfig = new PopupFragmentConfig(getBid(), uriAppendViewCacheKeyIfNeed, config.getBundle(), context);
        final LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("session_id", config.getSessionId());
        loggerContext.pushStage("callId", config.getCallId());
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("isScanOpen", Boolean.valueOf(popupFragmentConfig.isScanOpen()));
        pairArr[1] = TuplesKt.to("isDelayOpen", Boolean.valueOf(popupFragmentConfig.isDelayOpen()));
        boolean z2 = context instanceof Activity;
        if (z2 && (activity2 = (Activity) context) != null && activity2.isFinishing()) {
            z = true;
        } else {
            z = false;
        }
        pairArr[2] = TuplesKt.to("isActivityFinish", Boolean.valueOf(z));
        pairArr[3] = TuplesKt.to("isShowOnSuccess", Boolean.valueOf(popupFragmentConfig.showOnSuccess()));
        hybridLogger.i("XPopup", "popup service show", MapsKt__MapsKt.mapOf(pairArr), loggerContext);
        if (popupFragmentConfig.isScanOpen() || popupFragmentConfig.isDelayOpen() || (z2 && (activity = (Activity) context) != null && activity.isFinishing())) {
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lazy show ");
            sb.append(uriAppendViewCacheKeyIfNeed);
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPopup");
            Context applicationContext = context.getApplicationContext();
            if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                this.showNext = true;
                this.popupFragmentConfig = popupFragmentConfig;
                this.config = config;
                if (this.activityLifeCycleCallBacks == null) {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: X.0pwG
                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityCreated(Activity activity3, Bundle bundle) {
                            Intrinsics.checkNotNullParameter(activity3, "activity");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityDestroyed(Activity activity3) {
                            Intrinsics.checkNotNullParameter(activity3, "activity");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityPaused(Activity activity3) {
                            Intrinsics.checkNotNullParameter(activity3, "activity");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivitySaveInstanceState(Activity activity3, Bundle outState) {
                            Intrinsics.checkNotNullParameter(activity3, "activity");
                            Intrinsics.checkNotNullParameter(outState, "outState");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStarted(Activity activity3) {
                            Intrinsics.checkNotNullParameter(activity3, "activity");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStopped(Activity activity3) {
                            Intrinsics.checkNotNullParameter(activity3, "activity");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityResumed(Activity activity3) {
                            Intrinsics.checkNotNullParameter(activity3, "activity");
                            if (this.a.showNext) {
                                PopupFragmentConfig popupFragmentConfig2 = this.a.popupFragmentConfig;
                                if (popupFragmentConfig2 != null) {
                                    PopUpService popUpService = this.a;
                                    Uri uri = uriAppendViewCacheKeyIfNeed;
                                    popupFragmentConfig2.updateWithContext(activity3);
                                    UIShowConfig uIShowConfig = popUpService.config;
                                    if (uIShowConfig != null) {
                                        popUpService.showInner(activity3, uri, uIShowConfig, popupFragmentConfig2);
                                    }
                                }
                                this.a.showNext = false;
                                this.a.popupFragmentConfig = null;
                                this.a.config = null;
                            }
                        }
                    };
                    this.activityLifeCycleCallBacks = activityLifecycleCallbacks;
                    application.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
                }
                hybridLogger.i("XRouter", "create popup container successfully", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("schema", uriAppendViewCacheKeyIfNeed.toString())), loggerContext);
                return true;
            }
            hybridLogger.e("XRouter", "create popup container failed", MapsKt__MapsKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, "application is null"), TuplesKt.to("schema", uriAppendViewCacheKeyIfNeed.toString())), loggerContext);
            return false;
        }
        if (popupFragmentConfig.showOnSuccess() && (iPreRenderService = (IPreRenderService) StandardServiceManager.INSTANCE.get(getBid(), IPreRenderService.class)) != null) {
            if ((iPreRenderService instanceof IPreRenderServiceWithBundle) && (iPreRenderServiceWithBundle = (IPreRenderServiceWithBundle) iPreRenderService) != null) {
                hybridLogger.i("XRouter", "popup with show_on_success, start preRender", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("schema", uriAppendViewCacheKeyIfNeed.toString())), loggerContext);
                iPreRenderServiceWithBundle.preRender(uriAppendViewCacheKeyIfNeed, config.getBundle(), context, new IPreRenderCallback() { // from class: X.0pwM
                    @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
                    public final void onSuccess(String sessinId) {
                        Activity activity3;
                        Intrinsics.checkNotNullParameter(sessinId, "sessinId");
                        HybridLogger.INSTANCE.i("XRouter", "popup with show_on_success, preRender success", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("schema", uriAppendViewCacheKeyIfNeed.toString())), loggerContext);
                        Context context2 = context;
                        if ((context2 instanceof Activity) && (activity3 = (Activity) context2) != null && activity3.isFinishing()) {
                            IBulletUILifecycleListener lifecycleListener = config.getLifecycleListener();
                            if (lifecycleListener != null) {
                                lifecycleListener.onLoadFailed(null, new ActivityFinishedException());
                                return;
                            }
                            return;
                        }
                        String str = PopUpService.EVENT_PAGE_READY;
                        final Uri uri = uriAppendViewCacheKeyIfNeed;
                        final LoggerContext loggerContext2 = loggerContext;
                        final PopupFragmentConfig popupFragmentConfig2 = popupFragmentConfig;
                        final PopUpService popUpService = this;
                        final Context context3 = context;
                        final UIShowConfig uIShowConfig = config;
                        EventCenter.registerJsEventSubscriber(str, new JsEventSubscriber() { // from class: X.0pwL
                            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                                String string;
                                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                                XReadableMap params = jsEvent.getParams();
                                if (params == null || (string = params.getString("code")) == null) {
                                    string = "0";
                                }
                                HybridLogger.INSTANCE.i("XRouter", "popup with show_on_success, receive pageReady event", MapsKt__MapsKt.mapOf(TuplesKt.to("schema", uri.toString()), TuplesKt.to("code", string)), loggerContext2);
                                if (Intrinsics.areEqual(ProfileManager.VERSION, string)) {
                                    popupFragmentConfig2.getBundle().putString("prerender", ProfileManager.VERSION);
                                    popUpService.showInner(context3, uri, uIShowConfig, popupFragmentConfig2);
                                }
                                EventCenter.unregisterJsEventSubscriber(PopUpService.EVENT_PAGE_READY, this);
                            }
                        }, sessinId);
                    }

                    @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
                    public final void onFailed(PoolResult result, String str) {
                        String str2;
                        Intrinsics.checkNotNullParameter(result, "result");
                        HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                        Pair[] pairArr2 = new Pair[2];
                        if (str == null) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        pairArr2[0] = TuplesKt.to("errorMsg", str2);
                        pairArr2[1] = TuplesKt.to("schema", uriAppendViewCacheKeyIfNeed.toString());
                        hybridLogger2.i("XRouter", "popup with show_on_success, preRender failed", MapsKt__MapsKt.mapOf(pairArr2), loggerContext);
                        IBulletUILifecycleListener lifecycleListener = config.getLifecycleListener();
                        if (lifecycleListener != null) {
                            lifecycleListener.onLoadFailed(null, new PreRenderFailedException(str));
                        }
                    }
                });
                return true;
            }
            IBulletUILifecycleListener lifecycleListener = config.getLifecycleListener();
            if (lifecycleListener != null) {
                lifecycleListener.onLoadFailed(null, new RuntimeException("invalid IPreRenderServiceWithBundle"));
            }
            return false;
        }
        return showInner(context, uriAppendViewCacheKeyIfNeed, config, popupFragmentConfig);
    }

    public final void adjustHeight(int i, boolean z, boolean z2, Function1<? super Boolean, Unit> function1) {
        if (getPopupStack().isEmpty()) {
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        getPopupStack().get(CollectionsKt__CollectionsKt.getLastIndex(getPopupStack())).adjustHeight(i, z, z2, function1);
    }

    public final boolean showInner(final Context context, Uri uri, UIShowConfig uIShowConfig, PopupFragmentConfig popupFragmentConfig) {
        FragmentActivity fragmentActivity;
        Object obj;
        AbsPopupFragment absPopupFragmentLIZ;
        Class<? extends IBulletPopupFragment> fragmentClazz;
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("session_id", uIShowConfig.getSessionId());
        loggerContext.pushStage("callId", uIShowConfig.getCallId());
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        hybridLogger.i("XPopup", "PopUpService showInner", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("schema", uri.toString())), loggerContext);
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity == null) {
            hybridLogger.i("XPopup", "create popup container failed", MapsKt__MapsKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, "fragmentActivity is null"), TuplesKt.to("schema", uri.toString())), loggerContext);
            IBulletUILifecycleListener lifecycleListener = uIShowConfig.getLifecycleListener();
            if (lifecycleListener != null) {
                lifecycleListener.onLoadFailed(null, new NonFragmentActivityException());
            }
            if (BulletEnv.Companion.getInstance().LIZ) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "PopUpService_showInner");
                transmitHandler.post(new Runnable() { // from class: X.0WB5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, "popup show with non-act", 0));
                    }
                });
            }
            return false;
        }
        try {
            IPopupConfig popupConfig = getPopupConfig();
            if (popupConfig != null && (fragmentClazz = popupConfig.getFragmentClazz()) != null) {
                if (!AbsPopupFragment.class.isAssignableFrom(fragmentClazz)) {
                    return false;
                }
                C1540170q4a c1540170q4a = AbsPopupFragment.Companion;
                IBulletUILifecycleListener lifecycleListener2 = uIShowConfig.getLifecycleListener();
                c1540170q4a.getClass();
                absPopupFragmentLIZ = C1540170q4a.LIZ(popupFragmentConfig, lifecycleListener2, fragmentClazz);
            } else {
                C1540170q4a c1540170q4a2 = AbsPopupFragment.Companion;
                IBulletUILifecycleListener lifecycleListener3 = uIShowConfig.getLifecycleListener();
                c1540170q4a2.getClass();
                absPopupFragmentLIZ = C1540170q4a.LIZ(popupFragmentConfig, lifecycleListener3, null);
            }
            absPopupFragmentLIZ.show(fragmentActivity.getSupportFragmentManager(), "BulletPopUp");
            hybridLogger.i("XPopup", "create popup container successfully", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("schema", uri.toString())), loggerContext);
            Result.m1866constructorimpl(absPopupFragmentLIZ);
            obj = absPopupFragmentLIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.po.pop27", "sinn", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        return Result.m1873isSuccessimpl(obj);
    }
}
