package com.tt.miniapp.event;

import android.util.Pair;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.event.BdpAppBatchEventUtils;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapphost.EventHelper;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BatchEvent {

    public static class Builder {
        public BdpAppContext mAppContext;
        public List<? extends Pair<String, JSONObject>> mNameParamsList;

        public void flush() {
            Runnable runnable = new Runnable() { // from class: com.tt.miniapp.event.BatchEvent.Builder.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    BdpAppContext bdpAppContext = Builder.this.mAppContext;
                    SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
                    MetaInfo metaInfo = bdpAppContext.getAppInfo().getMetaInfo();
                    JSONObject commonParams = EventHelper.getCommonParams(bdpAppContext, schemeInfo, metaInfo);
                    BdpAppEvent.combineBaseCommonParamsToJson(schemeInfo, metaInfo, commonParams);
                    if (bdpAppContext instanceof MiniAppContext) {
                        String currentPagePath = ((MiniAppViewService) bdpAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPagePath();
                        if (currentPagePath == null) {
                            currentPagePath = "";
                        }
                        JsonUtils.safePutStr(commonParams, "page_path", AppConfigParser.cutHtmlSuffix(currentPagePath));
                    }
                    BdpAppBatchEventUtils.batchSendEvent(Builder.this.mNameParamsList, commonParams);
                }
            };
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.onCPU();
            builder.priority(10);
            builder.trace("BatchEvent#flush");
            builder.runnable(runnable);
            builder.build().start();
        }

        public Builder(List<? extends Pair<String, JSONObject>> list, BdpAppContext bdpAppContext) {
            this.mNameParamsList = list;
            this.mAppContext = bdpAppContext;
        }
    }

    public static Builder newBuilder(List<? extends Pair<String, JSONObject>> list, BdpAppContext bdpAppContext) {
        return new Builder(list, bdpAppContext);
    }
}
