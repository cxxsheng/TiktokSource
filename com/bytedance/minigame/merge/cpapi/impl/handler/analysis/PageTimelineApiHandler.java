package com.bytedance.minigame.merge.cpapi.impl.handler.analysis;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsPageTimelineApiHandler;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes43.dex */
public final class PageTimelineApiHandler extends AbsPageTimelineApiHandler {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageTimelineApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsPageTimelineApiHandler
    public void handleApi(AbsPageTimelineApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpLogger.i("PageTimelineApiHandler", "handleApi", paramParser.points);
        GameTimeline gameTimeline = (GameTimeline) getContext().getService(GameTimeline.class);
        JSONArray jSONArray = paramParser.points;
        Intrinsics.checkNotNullExpressionValue(jSONArray, "paramParser.points");
        gameTimeline.feRouteEvent(jSONArray);
        callbackOk();
    }
}
