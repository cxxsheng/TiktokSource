package com.bytedance.minigame.merge.cpapi.impl.handler.reportpoints;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.event.EventReportService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.cpapi.impl.handler.reportpoints.AbsReportPointsProgramApiHandler;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ReportPointsProgramApiHandler extends AbsReportPointsProgramApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportPointsProgramApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.impl.handler.reportpoints.AbsReportPointsProgramApiHandler
    public void handleApi(AbsReportPointsProgramApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (paramParser.data != null) {
            EventReportService eventReportService = (EventReportService) getContext().getService(EventReportService.class);
            int length = paramParser.data.length();
            for (int i = 0; i < length; i++) {
                try {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(paramParser.data, i);
                    String name = JSONObjectProtectorUtils.getString(jSONObject, "name");
                    JSONObject params = JSONObjectProtectorUtils.getJSONObject(jSONObject, "params");
                    Intrinsics.checkNotNullExpressionValue(name, "name");
                    Intrinsics.checkNotNullExpressionValue(params, "params");
                    eventReportService.reportEvent(name, params);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.rep46.rep47", "hapi", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("ReportPoints", "json parse error");
                }
            }
        }
    }
}
