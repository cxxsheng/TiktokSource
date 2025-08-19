package com.tt.miniapp.event;

import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.event.CoreEventService;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapphost.EventHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppCoreEventService extends CoreEventService {
    @Override // com.bytedance.bdp.appbase.event.CoreEventService
    public BdpAppEvent.EventSender getEventSender() {
        return MiniAppEventSender.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppCoreEventService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.bdp.appbase.event.CoreEventService
    public JSONObject getCommonParams(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String currentPagePath = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPagePath();
        if (currentPagePath == null) {
            currentPagePath = "";
        }
        jSONObject.put("page_path", AppConfigParser.cutHtmlSuffix(currentPagePath));
        JSONObject commonParams = EventHelper.getCommonParams(getAppContext(), getAppContext().getAppInfo().getSchemeInfo(), getAppContext().getAppInfo().getMetaInfo(), jSONObject);
        Intrinsics.checkNotNullExpressionValue(commonParams, "getCommonParams(\n       …     jsonObject\n        )");
        return commonParams;
    }
}
