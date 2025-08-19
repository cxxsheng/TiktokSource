package com.bytedance.bdp.appbase.base.event;

import X.C496570JSq;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.event.BdpAppBatchEventUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Event;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.defaults.event.BdpEventService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BdpAppBatchEventUtils {
    public static final boolean LIZ = ProcessUtil.isMainProcess(BdpBaseApp.getApplication());
    public static final BdpEventService LIZIZ = (BdpEventService) BdpManager.getInst().getService(BdpEventService.class);
    public static final BdpTask LIZJ;
    public static final Queue<JSONObject> LIZLLL;
    public static volatile Integer LJ;

    @RemoteInterface(implementClass = ICallHostBatchEventImpl.class)
    public interface ICallHostBatchEvent extends IpcInterface {
        @Event
        void batchSendEventV3(String str, String str2);
    }

    static {
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.group(new GroupConfig(1));
        builder.onCPU();
        LIZJ = builder.build();
        LIZLLL = new ConcurrentLinkedQueue();
        LJ = null;
    }

    public static class ICallHostBatchEventImpl implements ICallHostBatchEvent {
        @Override // com.bytedance.bdp.appbase.base.event.BdpAppBatchEventUtils.ICallHostBatchEvent
        public void batchSendEventV3(final String str, final String str2) {
            BdpTask.Builder builderNewBuilder = BdpAppBatchEventUtils.LIZJ.newBuilder();
            builderNewBuilder.runnable(new Runnable() { // from class: X.0JSp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final JSONObject jSONObjectSafeToJsonObj = JsonUtils.safeToJsonObj(str2);
                    final JSONArray jSONArraySafeToJsonArray = JsonUtils.safeToJsonArray(str);
                    int length = jSONArraySafeToJsonArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArraySafeToJsonArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            ((ConcurrentLinkedQueue) BdpAppBatchEventUtils.LIZLLL).offer(jSONObjectOptJSONObject);
                        }
                    }
                    Runnable runnable = new Runnable() { // from class: X.0JSo
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i2 = 0;
                            do {
                                JSONObject jSONObject = (JSONObject) ((ConcurrentLinkedQueue) BdpAppBatchEventUtils.LIZLLL).poll();
                                if (jSONObject == null) {
                                    break;
                                }
                                try {
                                    String string = JSONObjectProtectorUtils.getString(jSONObject, "__batch_event_name__");
                                    JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "__batch_event_params__");
                                    JsonUtils.safePutAll(jSONObject2, jSONObjectSafeToJsonObj);
                                    BdpAppBatchEventUtils.LIZIZ.sendEventV3(string, jSONObject2);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ev.BdpAppBatchEventUtils$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("#batchSendEventV3Impl (catch err) index=");
                                    sb.append(i2);
                                    sb.append(" nameParamsJa=");
                                    sb.append(jSONArraySafeToJsonArray);
                                    sb.append(" commonParamsJo=");
                                    sb.append(jSONObjectSafeToJsonObj);
                                    BdpLogger.e("BdpAppBatchEventUtils", StringBuilderCache.release(sb), e);
                                }
                                i2++;
                            } while (i2 < 100);
                            Queue<JSONObject> queue = BdpAppBatchEventUtils.LIZLLL;
                            synchronized (queue) {
                                if (((ConcurrentLinkedQueue) queue).isEmpty()) {
                                    BdpAppBatchEventUtils.LJ = null;
                                } else {
                                    BdpTask.Builder builder = new BdpTask.Builder();
                                    builder.onCPU();
                                    builder.delayedMillis(300L);
                                    builder.runnable(this);
                                    BdpAppBatchEventUtils.LJ = Integer.valueOf(builder.start());
                                }
                            }
                        }
                    };
                    synchronized (BdpAppBatchEventUtils.LIZLLL) {
                        if (BdpAppBatchEventUtils.LJ == null) {
                            BdpTask.Builder builder = new BdpTask.Builder();
                            builder.onCPU();
                            builder.delayedMillis(10L);
                            builder.runnable(runnable);
                            BdpAppBatchEventUtils.LJ = Integer.valueOf(builder.start());
                        }
                    }
                }
            });
            builderNewBuilder.start();
        }
    }

    public static void batchSendEvent(List<? extends Pair<String, JSONObject>> list, JSONObject jSONObject) throws JSONException {
        if (LIZ) {
            for (Pair<String, JSONObject> pair : list) {
                try {
                    String str = (String) pair.first;
                    JSONObject jSONObject2 = (JSONObject) pair.second;
                    JsonUtils.safePutAll(jSONObject2, jSONObject);
                    LIZIZ.sendEventV3(str, jSONObject2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ev.bdp52", "batseneinmaipr", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#batchSendEventInMainProcess (catch err) pair=");
                    sb.append(pair);
                    sb.append(" commonParamsJo=");
                    sb.append(jSONObject);
                    BdpLogger.e("BdpAppBatchEventUtils", StringBuilderCache.release(sb), e);
                }
            }
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (Pair<String, JSONObject> pair2 : list) {
            try {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("__batch_event_name__", pair2.first);
                jSONObject3.put("__batch_event_params__", pair2.second);
                jSONArray.put(jSONObject3);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bd.app.ba.ev.bdp52", "war3beipc", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("BdpAppBatchEventUtils", "#warp (catch err)", e2);
            }
        }
        C496570JSq.LIZ.batchSendEventV3(jSONArray.toString(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }
}
