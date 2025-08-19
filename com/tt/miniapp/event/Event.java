package com.tt.miniapp.event;

import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapphost.EventHelper;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class Event {
    public static void unregisterIFeedback() {
        BdpAppEvent.unregisterIFeedback();
    }

    public static class Builder {
        public BdpAppEvent.Builder bdpAppEventBuilder;

        public void flush() {
            this.bdpAppEventBuilder.flush(MiniAppEventSender.INSTANCE);
        }

        public JSONObject getReportData() {
            return this.bdpAppEventBuilder.getReportData();
        }

        public JSONObject obtainPrintMessage() {
            return this.bdpAppEventBuilder.obtainPrintMessage();
        }

        public Builder addKVJsonObject(JSONObject jSONObject) {
            this.bdpAppEventBuilder.addKVJsonObject(jSONObject);
            return this;
        }

        public Builder lazyParamsBuilder(BdpAppEvent.LazyParamsBuilder lazyParamsBuilder) {
            this.bdpAppEventBuilder.lazyParamsBuilder(lazyParamsBuilder);
            return this;
        }

        public Builder lazyParamsProvider(BdpAppEvent.ParamsProvider paramsProvider) {
            this.bdpAppEventBuilder.lazyParamsProvider(paramsProvider);
            return this;
        }

        public Builder kv(String str, Object obj) {
            if ("__inner_handled".equals(str)) {
                this.bdpAppEventBuilder.setInnerHandle(true);
            }
            this.bdpAppEventBuilder.kv(str, obj);
            return this;
        }

        public Builder(String str, final BdpAppContext bdpAppContext, final SchemaInfo schemaInfo, final MetaInfo metaInfo) {
            if (schemaInfo == null && bdpAppContext != null) {
                schemaInfo = bdpAppContext.getAppInfo().getSchemeInfo();
            }
            if (metaInfo == null && bdpAppContext != null) {
                metaInfo = bdpAppContext.getAppInfo().getMetaInfo();
            }
            this.bdpAppEventBuilder = new BdpAppEvent.Builder(str, schemaInfo, metaInfo);
            if (bdpAppContext != null && (bdpAppContext instanceof MiniAppContext)) {
                String currentPagePath = ((MiniAppViewService) bdpAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPagePath();
                this.bdpAppEventBuilder.kv("page_path", AppConfigParser.cutHtmlSuffix(currentPagePath == null ? "" : currentPagePath));
            }
            this.bdpAppEventBuilder.commonParamsProvider(new BdpAppEvent.ParamsProvider() { // from class: com.tt.miniapp.event.Event.Builder.1
                @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.ParamsProvider
                public JSONObject getParams() {
                    return EventHelper.getCommonParams(bdpAppContext, schemaInfo, metaInfo);
                }
            });
        }
    }

    public static void registerIFeedback(BdpAppEvent.IFeedback iFeedback) {
        BdpAppEvent.registerIFeedback(iFeedback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Builder builder(String str) {
        return new Builder(str, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
    }

    public static Builder builder(String str, BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo) {
        return new Builder(str, bdpAppContext, schemaInfo, metaInfo);
    }
}
