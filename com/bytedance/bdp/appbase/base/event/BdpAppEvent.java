package com.bytedance.bdp.appbase.base.event;

import X.C486480Ivj;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.event.BdpAppEventHelper;
import com.bytedance.bdp.appbase.base.event.ICallHostEvent;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.BlockALog;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.defaults.event.BdpEventService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BdpAppEvent {
    public static volatile EventSender sEventSender;
    public static IFeedback sIFeedback;
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;
    public final ParamsProvider[] LIZLLL;
    public EventSender curEventSender;
    public final String eventName;

    public interface EventSender {
        void sendEvent(String str, JSONObject jSONObject);
    }

    public interface IFeedback {
        void onLogEvent(String str, JSONObject jSONObject);
    }

    public interface ParamsProvider {
        JSONObject getParams();
    }

    public static void unregisterIFeedback() {
        sIFeedback = null;
    }

    public static class ParamsBuilder implements ParamsProvider {
        public JSONObject json;

        @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.ParamsProvider
        public JSONObject getParams() {
            return this.json;
        }

        public ParamsBuilder addKVJsonObject(JSONObject jSONObject) {
            if (this.json == null) {
                this.json = new JSONObject();
            }
            BdpAppEvent.putAll(this.json, jSONObject);
            return this;
        }

        public ParamsBuilder kv(String str, Object obj) {
            if (str != null && obj != null) {
                try {
                    if (this.json == null) {
                        this.json = new JSONObject();
                    }
                    this.json.put(str, obj);
                    return this;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ev.bdp74", "kv", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(e);
                }
            }
            return this;
        }
    }

    public String getEventName() {
        return this.eventName;
    }

    public static class Builder {
        public final long LIZ;
        public final String LIZIZ;
        public final ParamsProvider LIZJ;
        public final SchemaInfo LIZLLL;
        public final MetaInfo LJ;
        public C486480Ivj LJFF;
        public ParamsProvider LJI;
        public final ParamsBuilder LJII;
        public ParamsProvider LJIIIIZZ;
        public boolean LJIIIZ;

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0Ivj] */
        public Builder addNetworkCommonParams() {
            this.LJFF = new ParamsProvider() { // from class: X.0Ivj
                @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.ParamsProvider
                public final JSONObject getParams() {
                    return BdpAppEventHelper.getNetworkCommonParams();
                }
            };
            return this;
        }

        public void flush() {
            flush(null);
        }

        public JSONObject obtainPrintMessage() {
            return this.LJII.getParams();
        }

        public JSONObject getReportData() {
            return build().getReportData();
        }

        public BdpAppEvent build() {
            return new BdpAppEvent(this.LIZ, this.LIZIZ, BdpAppEventHelper.isMicroGame(this.LJ, this.LIZLLL), this.LJIIIZ, new ParamsProvider[]{this.LIZJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ});
        }

        public Builder commonParamsProvider(ParamsProvider paramsProvider) {
            this.LJI = paramsProvider;
            return this;
        }

        public Builder lazyParamsBuilder(LazyParamsBuilder lazyParamsBuilder) {
            lazyParamsProvider(lazyParamsBuilder);
            return this;
        }

        public Builder lazyParamsProvider(ParamsProvider paramsProvider) {
            this.LJIIIIZZ = paramsProvider;
            return this;
        }

        public void setInnerHandle(boolean z) {
            this.LJIIIZ = z;
        }

        public Builder addKVJsonObject(JSONObject jSONObject) {
            this.LJII.addKVJsonObject(jSONObject);
            return this;
        }

        public void flush(EventSender eventSender) {
            build().flush(eventSender);
        }

        public Builder kv(String str, Object obj) {
            this.LJII.kv(str, obj);
            return this;
        }

        public Builder(String str, ParamsProvider paramsProvider) {
            this.LIZ = System.currentTimeMillis();
            this.LIZIZ = str;
            this.LIZJ = paramsProvider;
            this.LJII = new ParamsBuilder();
        }

        public Builder(String str, final IAppInfo iAppInfo) {
            this(str, new ParamsProvider() { // from class: X.0Ivi
                @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.ParamsProvider
                public final JSONObject getParams() {
                    return BdpAppEventHelper.getCommonParamsJSON(iAppInfo);
                }
            });
        }

        public Builder(String str, final SchemaInfo schemaInfo, final MetaInfo metaInfo) {
            this(str, new ParamsProvider() { // from class: X.0Ivh
                @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.ParamsProvider
                public final JSONObject getParams() {
                    return BdpAppEventHelper.getCommonParamsJSON(schemaInfo, metaInfo);
                }
            });
            this.LIZLLL = schemaInfo;
            this.LJ = metaInfo;
        }
    }

    public static abstract class LazyParamsBuilder extends ParamsBuilder {
        public abstract void lazyParams();

        @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.ParamsBuilder, com.bytedance.bdp.appbase.base.event.BdpAppEvent.ParamsProvider
        public final JSONObject getParams() {
            lazyParams();
            return super.getParams();
        }
    }

    public void flush() {
        flush(null);
    }

    public JSONObject getReportData() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (ParamsProvider paramsProvider : this.LIZLLL) {
                if (paramsProvider != null) {
                    putAll(jSONObject, paramsProvider.getParams());
                }
            }
            jSONObject.put("report_timestamp", this.LIZJ);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.app.ba.ev.bdp60", "grd", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.printStacktrace(th);
            return jSONObject;
        }
    }

    public static void registerIFeedback(IFeedback iFeedback) {
        sIFeedback = iFeedback;
    }

    public void flush(EventSender eventSender) {
        this.curEventSender = eventSender;
        if (TextUtils.isEmpty(this.eventName)) {
            BdpLogger.w("Event", "#flush empty eventName");
            return;
        }
        if (!this.LIZIZ || (!this.LIZ && !"mp_load_result".equals(this.eventName) && !"mp_load_start".equals(this.eventName))) {
            Lazy lazy = BlockALog.LIZ;
            Object value = BlockALog.LJFF.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-whiteEventMap>(...)");
            if (!((Set) value).contains(getEventName()) && BlockALog.LJIILJJIL > SystemClock.elapsedRealtime() && BlockALog.LJIILIIL.offer(this)) {
                return;
            }
        }
        BdpLogger.i("Event", "#flush", "(1)", "start", this.eventName);
        BdpPoolUtils.postEventTask(new Runnable() { // from class: X.0Ivk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                JSONObject reportData = this.a.getReportData();
                BdpAppEvent.EventSender eventSender2 = this.a.curEventSender;
                if (eventSender2 == null) {
                    if (BdpAppEvent.sEventSender == null) {
                        synchronized (BdpAppEvent.class) {
                            if (BdpAppEvent.sEventSender == null) {
                                if (ProcessUtil.isMainProcess(BdpBaseApp.getApplication())) {
                                    BdpAppEvent.sEventSender = new BdpAppEvent.EventSender() { // from class: X.0Ivm
                                        @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.EventSender
                                        public final void sendEvent(String str, JSONObject jSONObject) {
                                            ((BdpEventService) BdpManager.getInst().getService(BdpEventService.class)).sendEventV3(str, jSONObject);
                                        }
                                    };
                                } else {
                                    BdpAppEvent.sEventSender = new BdpAppEvent.EventSender() { // from class: X.0Ivl
                                        public ICallHostEvent LIZ;

                                        @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.EventSender
                                        public final void sendEvent(String str, JSONObject jSONObject) {
                                            if (this.LIZ == null) {
                                                synchronized (this) {
                                                    if (this.LIZ == null) {
                                                        this.LIZ = (ICallHostEvent) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(ICallHostEvent.class);
                                                    }
                                                }
                                            }
                                            this.LIZ.sendEventV3Async(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                        }
                                    };
                                }
                            }
                        }
                    }
                    eventSender2 = BdpAppEvent.sEventSender;
                }
                eventSender2.sendEvent(this.a.eventName, reportData);
                BdpAppEvent.IFeedback iFeedback = BdpAppEvent.sIFeedback;
                if (iFeedback != null) {
                    iFeedback.onLogEvent(this.a.eventName, reportData);
                }
            }
        });
    }

    public static Builder builder(String str, AppInfo appInfo) {
        return new Builder(str, appInfo);
    }

    public static void putAll(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null && jSONObject2 != null) {
            try {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObject2.get(next));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.app.ba.ev.bdp60", "pual", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.printStacktrace(th);
            }
        }
    }

    public static void combineBaseCommonParamsToJson(SchemaInfo schemaInfo, MetaInfo metaInfo, JSONObject jSONObject) {
        BdpAppEventHelper.combineCommonParamsToJson(schemaInfo, metaInfo, jSONObject);
    }

    public static Builder builder(String str, SchemaInfo schemaInfo, MetaInfo metaInfo) {
        return new Builder(str, schemaInfo, metaInfo);
    }

    public BdpAppEvent(long j, String str, boolean z, boolean z2, ParamsProvider[] paramsProviderArr) {
        this.LIZIZ = z;
        this.LIZ = z2;
        this.LIZJ = j;
        this.eventName = str;
        this.LIZLLL = paramsProviderArr;
    }
}
