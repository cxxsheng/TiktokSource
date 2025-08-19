package com.bytedance.bdp.appbase.event;

import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class EcoCoreEvent {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final JSONObject LIZ(BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo, JSONObject jSONObject) {
        return Companion.getCommonParams(bdpAppContext, schemaInfo, metaInfo, jSONObject);
    }

    @JvmStatic
    public static final Builder builder(String str, BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo) {
        return Companion.builder(str, bdpAppContext, schemaInfo, metaInfo);
    }

    public static final class Builder {
        public final BdpAppContext LIZ;
        public final BdpAppEvent.EventSender LIZIZ;
        public final BdpAppEvent.Builder LIZJ;

        public final void flush() {
            CoreEventService coreEventService;
            BdpAppEvent.Builder builder = this.LIZJ;
            BdpAppEvent.EventSender eventSender = this.LIZIZ;
            if (eventSender == null) {
                BdpAppContext bdpAppContext = this.LIZ;
                if (bdpAppContext != null && (coreEventService = (CoreEventService) bdpAppContext.getService(CoreEventService.class)) != null) {
                    eventSender = coreEventService.getEventSender();
                } else {
                    eventSender = null;
                }
            }
            builder.flush(eventSender);
        }

        public final Builder addKVJsonObject(JSONObject jSONObject) {
            this.LIZJ.addKVJsonObject(jSONObject);
            return this;
        }

        public final Builder lazyParamsBuilder(BdpAppEvent.LazyParamsBuilder lazyParamsBuilder) {
            this.LIZJ.lazyParamsBuilder(lazyParamsBuilder);
            return this;
        }

        public final Builder lazyParamsProvider(BdpAppEvent.ParamsProvider paramsProvider) {
            this.LIZJ.lazyParamsProvider(paramsProvider);
            return this;
        }

        public final Builder kv(String str, Object obj) {
            this.LIZJ.kv(str, obj);
            return this;
        }

        public /* synthetic */ Builder(String str, BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo) {
            this(str, bdpAppContext, schemaInfo, metaInfo, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [T, com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo] */
        /* JADX WARN: Type inference failed for: r0v7, types: [T, com.bytedance.bdp.bdpbase.schema.SchemaInfo] */
        public Builder(String eventName, BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo, BdpAppEvent.EventSender eventSender) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            this.LIZ = bdpAppContext;
            this.LIZIZ = eventSender;
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = schemaInfo;
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = metaInfo;
            if (schemaInfo == 0 && bdpAppContext != null) {
                objectRef.element = bdpAppContext.getAppInfo().getSchemeInfo();
            }
            if (metaInfo == 0 && bdpAppContext != null) {
                objectRef2.element = bdpAppContext.getAppInfo().getMetaInfo();
            }
            BdpAppEvent.Builder builder = new BdpAppEvent.Builder(eventName, (SchemaInfo) objectRef.element, (MetaInfo) objectRef2.element);
            this.LIZJ = builder;
            builder.commonParamsProvider(new BdpAppEvent.ParamsProvider() { // from class: X.0Ipl
                @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.ParamsProvider
                public final JSONObject getParams() {
                    return EcoCoreEvent.Companion.getCommonParams(this.LIZ.LIZ, objectRef.element, objectRef2.element, null);
                }
            });
        }
    }

    public static final class Companion {
        @JvmStatic
        public final Builder builder(String eventName, BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            return new Builder(eventName, bdpAppContext, schemaInfo, metaInfo);
        }

        @JvmStatic
        public final JSONObject getCommonParams(BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo, JSONObject jSONObject) throws JSONException {
            CoreEventService coreEventService;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                jSONObject.put("lib_version", MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionStr());
                jSONObject.put("miniapp_sdk_version", "16.0.2.1");
                jSONObject.put("report_timestamp", System.currentTimeMillis());
                jSONObject.put("plugin_ver", ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getPluginVersion());
                jSONObject.put("settings_time", MiniAppSettingsHelper.getSettingTime());
                if (bdpAppContext != null && (coreEventService = (CoreEventService) bdpAppContext.getService(CoreEventService.class)) != null) {
                    coreEventService.getCommonParams(jSONObject);
                    return jSONObject;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.ev.eco39", "gcomp", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("EcoCoreEvent", "getCommonParams error:", e);
            }
            return jSONObject;
        }

        @JvmStatic
        public final Builder builder(String eventName, BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo, BdpAppEvent.EventSender eventSender) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            return new Builder(eventName, bdpAppContext, schemaInfo, metaInfo, eventSender);
        }
    }
}
