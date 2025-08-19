package com.bytedance.bdp.app.minigame.lynx.bdpservice.impl;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import com.bytedance.bdp.app.minigame.lynx.GameBullet;
import com.bytedance.bdp.app.minigame.lynx.env.BdpAnnieXIniter;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.minigame.merge.miniapp.lynx.BdpGameBulletService;
import com.tt.miniapp.lynx.EventSubscriber;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import com.tt.miniapp.lynx.MiniGameBulletStartUpParam;
import com.tt.miniapp.util.ProcessUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS159S1200000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class BdpGameBulletServiceImpl implements BdpGameBulletService {
    public final ConcurrentHashMap<String, ConcurrentHashMap<String, JsEventSubscriber>> a = new ConcurrentHashMap<>();
    public volatile boolean b;

    @Override // com.minigame.merge.miniapp.lynx.BdpGameBulletService
    public final boolean supportBullet() {
        return true;
    }

    @Override // com.minigame.merge.miniapp.lynx.BdpGameBulletService
    public final String closeMiniAppDynamicContainer(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        return GameBullet.LIZ(containerId);
    }

    @Override // com.minigame.merge.miniapp.lynx.BdpGameBulletService
    public void ensureEnvInit(Application applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        if (this.b) {
            return;
        }
        synchronized (this) {
            if (this.b) {
                return;
            }
            BdpAnnieXIniter.LIZ.LIZ(applicationContext, ProcessUtils.isMainProcess());
            this.b = true;
        }
    }

    @Override // com.minigame.merge.miniapp.lynx.BdpGameBulletService
    public final boolean unregisterEventSubscriber(String str, String eventName) {
        JsEventSubscriber jsEventSubscriberRemove;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ConcurrentHashMap<String, JsEventSubscriber> concurrentHashMap = this.a.get(str);
        if (concurrentHashMap != null && (jsEventSubscriberRemove = concurrentHashMap.remove(eventName)) != null) {
            EventCenter.unregisterJsEventSubscriber(eventName, jsEventSubscriberRemove);
            return true;
        }
        return false;
    }

    @Override // com.minigame.merge.miniapp.lynx.BdpGameBulletService
    public final void openCommonBulletContainer(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        BulletSdk bulletSdk = BulletSdk.INSTANCE;
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
        RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
        routerOpenConfig.setGlobalProps(routerOpenConfig.getGlobalProps());
        bulletSdk.open(context, uri, routerOpenConfig, "default_bid");
    }

    @Override // com.minigame.merge.miniapp.lynx.BdpGameBulletService
    public final void openMiniGameDynamicContainer(BdpAppContext context, MiniGameBulletStartUpParam startUpParam, IBulletLifecycleListener iBulletLifecycleListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(startUpParam, "startUpParam");
        GameBullet.LIZIZ(context, startUpParam, iBulletLifecycleListener);
    }

    @Override // com.minigame.merge.miniapp.lynx.BdpGameBulletService
    public final void publishBulletEvent(boolean z, String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        BdpPool.runOnAsyncIfMain(new ALambdaS159S1200000_31(jSONObject, this, eventName, 2));
    }

    @Override // com.minigame.merge.miniapp.lynx.BdpGameBulletService
    public final void registerEventSubscriber(String str, String eventName, final EventSubscriber listener) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (str == null) {
            return;
        }
        JsEventSubscriber jsEventSubscriber = new JsEventSubscriber() { // from class: X.0esh
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, ? extends Object> map;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                EventSubscriber eventSubscriber = listener;
                String eventName2 = jsEvent.getEventName();
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    map = params.toMap();
                } else {
                    map = null;
                }
                eventSubscriber.onReceiveEvent(eventName2, map);
            }
        };
        ConcurrentHashMap<String, JsEventSubscriber> concurrentHashMap = this.a.get(str);
        if (concurrentHashMap == null) {
            ConcurrentHashMap<String, ConcurrentHashMap<String, JsEventSubscriber>> concurrentHashMap2 = this.a;
            ConcurrentHashMap<String, JsEventSubscriber> concurrentHashMap3 = new ConcurrentHashMap<>();
            concurrentHashMap3.put(eventName, jsEventSubscriber);
            concurrentHashMap2.put(str, concurrentHashMap3);
        } else {
            concurrentHashMap.put(eventName, jsEventSubscriber);
        }
        EventCenter.registerJsEventSubscriber(eventName, jsEventSubscriber);
    }
}
