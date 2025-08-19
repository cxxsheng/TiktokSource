package com.tt.miniapp.trace;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.CommonEventHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class AppContextTracer {
    public static volatile AppContextTracer sInstance;
    public final HashSet<String> hasStart = new HashSet<>();
    public final ILifecycleObserver mLifecycleObserver = new ILifecycleObserver() { // from class: com.tt.miniapp.trace.AppContextTracer.1
        @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
        public void stateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException {
            if (!(lifecycleOwner instanceof BdpAppContext)) {
                return;
            }
            BdpAppContext bdpAppContext = (BdpAppContext) lifecycleOwner;
            String uniqueId = bdpAppContext.getUniqueId();
            if (event == Lifecycle.Event.ON_START) {
                if (!AppContextTracer.this.hasStart.contains(uniqueId)) {
                    AppContextTracer.this.hasStart.add(uniqueId);
                    AppContextTracer.this.traceAppStart(bdpAppContext);
                    return;
                }
                return;
            }
            if (event != Lifecycle.Event.ON_DESTROY) {
                return;
            }
            AppContextTracer.this.traceAppStop(bdpAppContext);
            AppContextTracer.this.watchAppContext(bdpAppContext);
            AppContextTracer.this.hasStart.remove(uniqueId);
        }
    };

    public static AppContextTracer instance() {
        if (sInstance == null) {
            synchronized (AppContextTracer.class) {
                if (sInstance == null) {
                    sInstance = new AppContextTracer();
                }
            }
        }
        return sInstance;
    }

    public <T extends BdpAppContext> T traceAppCreate(Callable<T> callable) throws Exception {
        final MemoryTracePoint memoryTracePointCreatePoint = MemoryTrace.createPoint("on_start");
        final T tCall = callable.call();
        BdpPool.postLogic(new Runnable() { // from class: com.tt.miniapp.trace.AppContextTracer.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                MemoryTraceFactory.instance().getOrCreateTrace(tCall.getUniqueId()).appendPoint(memoryTracePointCreatePoint);
            }
        });
        tCall.addLifeObserver(this.mLifecycleObserver);
        return tCall;
    }

    public void watchAppContext(BdpAppContext bdpAppContext) {
        ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).watchAppContext(bdpAppContext, "BdpAppContext#mState = DESTROYED");
    }

    public void traceAppStart(BdpAppContext bdpAppContext) {
        final String uniqueId = bdpAppContext.getUniqueId();
        BdpPool.postLogic(bdpAppContext, 30000L, new Runnable() { // from class: com.tt.miniapp.trace.AppContextTracer.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                MemoryTraceFactory.instance().getOrCreateTrace(uniqueId).appendPoint("start_after_30s");
            }
        });
        BdpPool.postLogic(bdpAppContext, 60000L, new Runnable() { // from class: com.tt.miniapp.trace.AppContextTracer.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                MemoryTraceFactory.instance().getOrCreateTrace(uniqueId).appendPoint("start_after_1min");
            }
        });
        BdpPool.postLogic(bdpAppContext, 180000L, new Runnable() { // from class: com.tt.miniapp.trace.AppContextTracer.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                MemoryTraceFactory.instance().getOrCreateTrace(uniqueId).appendPoint("start_after_3min");
            }
        });
    }

    public void traceAppStop(final BdpAppContext bdpAppContext) throws JSONException {
        final String uniqueId = bdpAppContext.getUniqueId();
        final JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mp_id", bdpAppContext.getAppInfo().getAppId());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.tra2.app75", "tra1appsto", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("AppContextTracer", "put appid fail");
        }
        EcoCoreEvent.LIZ(bdpAppContext, null, null, jSONObject);
        if (ProcessUtil.isMainProcess(bdpAppContext.getApplicationContext())) {
            BdpPool.postLogic(5000L, new Runnable() { // from class: com.tt.miniapp.trace.AppContextTracer.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    MemoryTraceFactory.instance().getOrCreateTrace(uniqueId).appendPoint("stop_after_5S");
                }
            });
            BdpPool.postLogic(30000L, new Runnable() { // from class: com.tt.miniapp.trace.AppContextTracer.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    MemoryTraceFactory.instance().getOrCreateTrace(uniqueId).appendPoint("stop_after_30S");
                    CommonEventHelper.mpHostMemoryTrace(bdpAppContext, uniqueId, jSONObject, AppContextTracer.this.calculateMemory(MemoryTraceFactory.instance().getOrCreateTrace(uniqueId).getTracePoints()));
                }
            });
        } else {
            CommonEventHelper.mpHostMemoryTrace(bdpAppContext, uniqueId, jSONObject, calculateMemory(MemoryTraceFactory.instance().getOrCreateTrace(uniqueId).getTracePoints()));
        }
    }

    public Map<String, Long> calculateMemory(List<MemoryTracePoint> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            MemoryTracePoint memoryTracePoint = (MemoryTracePoint) it.next();
            if ("on_start".equals(memoryTracePoint.getDesc())) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    MemoryTracePoint memoryTracePoint2 = (MemoryTracePoint) it2.next();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("memory point: ");
                    sb.append(memoryTracePoint2.getDesc());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb.append(memoryTracePoint2.getUsedMemory());
                    BdpLogger.i("AppContextTracer", StringBuilderCache.release(sb));
                    if (!"on_start".equals(memoryTracePoint2.getDesc())) {
                        map.put(memoryTracePoint2.getDesc(), Long.valueOf(memoryTracePoint2.getUsedMemory() - memoryTracePoint.getUsedMemory()));
                    }
                }
                return map;
            }
        }
        return map;
    }
}
