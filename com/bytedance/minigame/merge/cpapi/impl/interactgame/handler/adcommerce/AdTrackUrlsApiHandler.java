package com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.adcommerce;

import com.bytedance.bdp.appbase.adsite.contextservice.AdSiteService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsAdTrackUrlsApiHandler;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class AdTrackUrlsApiHandler extends AbsAdTrackUrlsApiHandler {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdTrackUrlsApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsAdTrackUrlsApiHandler
    public void handleApi(AbsAdTrackUrlsApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = paramParser.urls;
        if (jSONArray != null) {
            Intrinsics.checkNotNull(jSONArray);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    JSONArray jSONArray2 = paramParser.urls;
                    Intrinsics.checkNotNull(jSONArray2);
                    String string = JSONArrayProtectorUtils.getString(jSONArray2, i);
                    Intrinsics.checkNotNullExpressionValue(string, "paramParser.urls!!.getString(i)");
                    arrayList.add(string);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.int4.ha.adc8.adt8", "hapi", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("AdTrackUrlsApiHandler", e);
                }
            }
        }
        AdSiteService adSiteService = (AdSiteService) getContext().getService(AdSiteService.class);
        JSONObject jSONObject = paramParser.params;
        Intrinsics.checkNotNull(jSONObject);
        if (adSiteService.adTrackUrls(arrayList, jSONObject)) {
            callbackOk();
        } else {
            callbackFeatureNotSupport();
        }
    }
}
