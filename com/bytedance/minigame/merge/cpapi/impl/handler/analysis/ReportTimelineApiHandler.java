package com.bytedance.minigame.merge.cpapi.impl.handler.analysis;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.load.WebGLLoadStateService;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ReportTimelineApiHandler extends AbsGameAsyncApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        handleApi(new ParamParser(apiInvokeInfo), apiInvokeInfo);
    }

    public static final class ParamParser {
        public final JSONObject attributes;
        public final String phase;
        public final Long timestamp;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            Object param = apiInvokeInfo.getParam("phase", String.class);
            if (param instanceof String) {
                this.phase = (String) param;
            } else {
                this.phase = null;
            }
            Object param2 = apiInvokeInfo.getParam("timestamp", Long.class);
            if (param2 instanceof Long) {
                this.timestamp = (Long) param2;
            } else {
                this.timestamp = 0L;
            }
            Object param3 = apiInvokeInfo.getParam("attributes", JSONObject.class);
            if (param3 instanceof JSONObject) {
                this.attributes = (JSONObject) param3;
            } else {
                this.attributes = null;
            }
        }
    }

    public ReportTimelineApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    private void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        WebGLLoadStateService webGLLoadStateService = (WebGLLoadStateService) getContext().getService(WebGLLoadStateService.class);
        BdpLogger.i("ReportTimelineApiHandler", "handleApi", paramParser.phase, paramParser.timestamp, paramParser.attributes);
        if ("DOMReady".equals(paramParser.phase)) {
            webGLLoadStateService.onDomReady();
        } else if ("LoadResult".equals(paramParser.phase)) {
            JSONObject jSONObject = paramParser.attributes;
            if (jSONObject != null) {
                webGLLoadStateService.onLoadResult(jSONObject.optString("result_type"), paramParser.attributes.optString("error_msg"));
            } else {
                BdpLogger.w("ReportTimelineApiHandler", "loadResult attributes is null");
                webGLLoadStateService.onLoadResult("success", "");
            }
        }
        callbackOk();
    }
}
