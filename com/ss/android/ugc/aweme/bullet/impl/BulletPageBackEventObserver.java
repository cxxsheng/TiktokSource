package com.ss.android.ugc.aweme.bullet.impl;

import X.C407900FsH;
import android.app.Activity;
import android.net.Uri;
import android.os.Handler;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.bullet.experiments.CommonPageBackEventOptExp;
import com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class BulletPageBackEventObserver implements ByteXGenericLifecycleObserver {
    public static final Companion Companion = new Companion();
    public final Activity activity;
    public Function0<Unit> backCallback;
    public String blockBack;
    public final ContextProviderFactory contextProviderFactory;
    public Handler handler;
    public boolean isBlockBack;
    public boolean isPublishEvent;
    public boolean isSuccess;
    public final Runnable leavePageRunnable;
    public final BulletPageBackEventObserver$luckyCatOnBackEventSubscriber$1 luckyCatOnBackEventSubscriber;
    public final BulletPageBackEventObserver$onUgBackHandleEventSubscriber$1 onUgBackHandleEventSubscriber;
    public String publishEvent;
    public final Uri uri;

    public static final class Companion {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final ContextProviderFactory getContextProviderFactory() {
        return this.contextProviderFactory;
    }

    public final Uri getUri() {
        return this.uri;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        unRegisterJsEventSubscriber();
    }

    private final IBulletContainer getKitContainerApi() {
        ContextProviderFactory contextProviderFactory = this.contextProviderFactory;
        if (contextProviderFactory != null) {
            return (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class);
        }
        return null;
    }

    public final String getReactId() {
        String sessionId;
        IBulletContainer kitContainerApi = getKitContainerApi();
        if (kitContainerApi == null || (sessionId = kitContainerApi.getSessionId()) == null) {
            return "";
        }
        return sessionId;
    }

    public final void registerJsEventSubscriber() {
        CrashlyticsWrapper.log("BulletPageBackEventObserver", "registerJsEventSubscriber is called.");
        EventCenter.registerJsEventSubscriber("luckycatOnBack", this.luckyCatOnBackEventSubscriber);
        EventCenter.registerJsEventSubscriber("onUgBackHandle", this.onUgBackHandleEventSubscriber);
    }

    public final void unRegisterJsEventSubscriber() {
        Log.i("BulletPageBackEventObserver", "unRegisterJsEventSubscriber is called.");
        EventCenter.unregisterJsEventSubscriber("luckycatOnBack", this.luckyCatOnBackEventSubscriber);
        EventCenter.unregisterJsEventSubscriber("onUgBackHandle", this.onUgBackHandleEventSubscriber);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        registerJsEventSubscriber();
        Uri uri = this.uri;
        String queryParameter5 = null;
        if (uri != null) {
            queryParameter = uri.getQueryParameter("url");
        } else {
            queryParameter = null;
        }
        if (queryParameter != null) {
            try {
                Uri uri2 = Uri.parse(queryParameter);
                if (uri2 != null) {
                    queryParameter2 = uri2.getQueryParameter("is_block_back_press");
                } else {
                    queryParameter2 = null;
                }
                this.blockBack = queryParameter2;
                if (uri2 != null) {
                    queryParameter5 = uri2.getQueryParameter("is_publish_event");
                }
                this.publishEvent = queryParameter5;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.im.bul20", "oc", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        Uri uri3 = this.uri;
        if (uri3 == null || (queryParameter3 = uri3.getQueryParameter("is_block_back_press")) == null) {
            queryParameter3 = this.blockBack;
        }
        this.blockBack = queryParameter3;
        Uri uri4 = this.uri;
        if (uri4 == null || (queryParameter4 = uri4.getQueryParameter("is_publish_event")) == null) {
            queryParameter4 = this.publishEvent;
        }
        this.publishEvent = queryParameter4;
    }

    public final void handleInterceptBackEvent(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.backCallback = callback;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleInterceptBackEvent publishEvent ");
        sb.append(this.isPublishEvent);
        sb.append(" isSuccess ");
        sb.append(this.isSuccess);
        sb.append("  isBlock ");
        sb.append(this.isBlockBack);
        CrashlyticsWrapper.log("bullet", StringBuilderCache.release(sb));
        String str = this.publishEvent;
        if (str != null && str.equals(ProfileManager.VERSION)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("instance_id", getReactId());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.im.bul20", "hintbace", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("error msg = ");
                sb2.append(th.getMessage());
                ALog.e("BulletPageBackEventObserver", StringBuilderCache.release(sb2));
            }
            EventCenter.enqueueEvent(new Event("onUgBulletBackEvent", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
            if (!this.isSuccess) {
                String str2 = this.blockBack;
                if (str2 != null && str2.equals("0")) {
                    return;
                }
                QmiHandler.removeCallbacks2(this.handler, this.leavePageRunnable);
                this.handler.postDelayed(this.leavePageRunnable, ((C407900FsH) CommonPageBackEventOptExp.LIZIZ.getValue()).LIZ());
                return;
            }
            return;
        }
        Function0<Unit> function0 = this.backCallback;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final boolean checkContainerId(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkContainerId is called, containerIdFromFe = ");
        sb.append(str);
        sb.append(", containerIdFromClient = ");
        sb.append(str2);
        Log.i("BulletPageBackEventObserver", StringBuilderCache.release(sb));
        if (DefaultPathUtils.INSTANCE.isNotNullOrEmpty(str)) {
            return Intrinsics.areEqual(str, str2);
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.bullet.impl.BulletPageBackEventObserver$luckyCatOnBackEventSubscriber$1] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.bullet.impl.BulletPageBackEventObserver$onUgBackHandleEventSubscriber$1] */
    public BulletPageBackEventObserver(ContextProviderFactory contextProviderFactory, Activity activity, Uri uri) {
        this.contextProviderFactory = contextProviderFactory;
        this.activity = activity;
        this.uri = uri;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BulletPageBackEventObserver_<init>_handler");
        this.handler = transmitHandler;
        this.leavePageRunnable = new Runnable() { // from class: com.ss.android.ugc.aweme.bullet.impl.BulletPageBackEventObserver$leavePageRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Function0<Unit> function0 = this.this$0.backCallback;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        };
        this.luckyCatOnBackEventSubscriber = new JsEventSubscriber() { // from class: com.ss.android.ugc.aweme.bullet.impl.BulletPageBackEventObserver$luckyCatOnBackEventSubscriber$1
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, Object> map;
                String string;
                String string2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("luckyCatOnBackEvent is called, get Js Event, jsEvent is ");
                XReadableMap params = jsEvent.getParams();
                String string3 = null;
                if (params != null) {
                    map = params.toMap();
                } else {
                    map = null;
                }
                sb.append(map);
                Log.i("BulletPageBackEventObserver", StringBuilderCache.release(sb));
                XReadableMap params2 = jsEvent.getParams();
                BulletPageBackEventObserver bulletPageBackEventObserver = this.this$0;
                if (params2 == null || (string = params2.getString("instance_id")) == null) {
                    string = "";
                }
                String reactId = this.this$0.getReactId();
                if (reactId == null) {
                    reactId = "";
                }
                boolean zCheckContainerId = bulletPageBackEventObserver.checkContainerId(string, reactId);
                String str = this.this$0.publishEvent;
                if (str == null || str.length() == 0) {
                    BulletPageBackEventObserver bulletPageBackEventObserver2 = this.this$0;
                    if (params2 != null) {
                        string2 = Integer.valueOf(params2.getInt("is_publish_event")).toString();
                    } else {
                        string2 = null;
                    }
                    bulletPageBackEventObserver2.publishEvent = string2;
                }
                String str2 = this.this$0.blockBack;
                if (str2 == null || str2.length() == 0) {
                    BulletPageBackEventObserver bulletPageBackEventObserver3 = this.this$0;
                    if (params2 != null) {
                        string3 = Integer.valueOf(params2.getInt("is_block_back_press")).toString();
                    }
                    bulletPageBackEventObserver3.blockBack = string3;
                }
                if (!zCheckContainerId) {
                    this.this$0.publishEvent = "";
                }
                Log.i("BulletPageBackEventObserver", "luckycatTaskPageBackEvent is called");
            }
        };
        this.onUgBackHandleEventSubscriber = new JsEventSubscriber() { // from class: com.ss.android.ugc.aweme.bullet.impl.BulletPageBackEventObserver$onUgBackHandleEventSubscriber$1
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, Object> map;
                String string;
                String string2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUgBackHandleEventSubscriber is called, get Js Event, jsEvent is ");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    map = params.toMap();
                } else {
                    map = null;
                }
                sb.append(map);
                Log.i("BulletPageBackEventObserver", StringBuilderCache.release(sb));
                XReadableMap params2 = jsEvent.getParams();
                BulletPageBackEventObserver bulletPageBackEventObserver = this.this$0;
                String str = "";
                if (params2 == null || (string = params2.getString("instance_id")) == null) {
                    string = "";
                }
                String reactId = this.this$0.getReactId();
                if (reactId == null) {
                    reactId = "";
                }
                if (!bulletPageBackEventObserver.checkContainerId(string, reactId)) {
                    return;
                }
                if (params2 != null && (string2 = params2.getString("status")) != null) {
                    str = string2;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("luckycatTaskPageTriggerBackEvent is called, status = ");
                sb2.append(str);
                Log.i("BulletPageBackEventObserver", StringBuilderCache.release(sb2));
                if (Intrinsics.areEqual(str, "cancel")) {
                    BulletPageBackEventObserver bulletPageBackEventObserver2 = this.this$0;
                    QmiHandler.removeCallbacks2(bulletPageBackEventObserver2.handler, bulletPageBackEventObserver2.leavePageRunnable);
                } else {
                    if (!Intrinsics.areEqual(str, "close")) {
                        return;
                    }
                    BulletPageBackEventObserver bulletPageBackEventObserver3 = this.this$0;
                    QmiHandler.removeCallbacks2(bulletPageBackEventObserver3.handler, bulletPageBackEventObserver3.leavePageRunnable);
                    BulletPageBackEventObserver bulletPageBackEventObserver4 = this.this$0;
                    bulletPageBackEventObserver4.handler.post(bulletPageBackEventObserver4.leavePageRunnable);
                }
            }
        };
    }
}
