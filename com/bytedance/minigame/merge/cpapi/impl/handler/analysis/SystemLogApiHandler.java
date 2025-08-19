package com.bytedance.minigame.merge.cpapi.impl.handler.analysis;

import X.C484670Iso;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.event.EventReportService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSystemLogApiHandler;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class SystemLogApiHandler extends AbsSystemLogApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemLogApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSystemLogApiHandler
    public void handleApi(final AbsSystemLogApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        final GameTimeline gameTimeline = (GameTimeline) getContext().getService(GameTimeline.class);
        JSONObject jSONObject = paramParser.data;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject.put("route_id", gameTimeline.getCurRouteId());
        EventReportService eventReportService = (EventReportService) getContext().getService(EventReportService.class);
        String str = paramParser.tag;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.tag");
        eventReportService.reportEvent(str, jSONObject);
        if (gameTimeline.isPerformanceTest()) {
            Runnable runnable = new Runnable() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.analysis.SystemLogApiHandler$handleApi$runnable$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    JSONObject jSONObject2 = paramParser.data;
                    if (jSONObject2 != null && jSONObject2.has("initial_memory")) {
                        GameTimeline gameTimeline2 = gameTimeline;
                        JSONObject jSONObject3 = new JSONObject();
                        float f = 1024;
                        jSONObject3.put("unity_heap", Float.valueOf(((paramParser.data.optLong("initial_memory", 0L) * 1.0f) / f) / f));
                        gameTimeline2.sendGamePerformanceToIDE(jSONObject3);
                    }
                }
            };
            if (Intrinsics.areEqual(paramParser.tag, "mp_wasm_initial_memory") || Intrinsics.areEqual(paramParser.tag, "mp_wasm_initial_memory_grow")) {
                runnable.run();
            }
        }
        callbackOk();
        if (getContext() instanceof C484670Iso) {
            FeedDirectPlayCardService feedDirectPlayCardService = (FeedDirectPlayCardService) getContext().getService(FeedDirectPlayCardService.class);
            String str2 = paramParser.tag;
            Intrinsics.checkNotNullExpressionValue(str2, "paramParser.tag");
            feedDirectPlayCardService.notifyHostGameSceneEvent(str2, paramParser.data);
        }
    }
}
