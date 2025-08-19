package com.bytedance.xbridge.cn.gen;

import X.AbstractC1318440kIx;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class xbridge2_Creator_teenOpenAwemeDetail {
    public static IDLXBridgeMethod create() {
        return new AbstractC1318440kIx() { // from class: X.0k97
            public final C397901Zu d = new XBaseResultModel() { // from class: X.01Zu
                @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                public final Map<String, Object> convert() {
                    return MapsKt__MapsKt.emptyMap();
                }

                @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                public final JSONObject toJSON() {
                    return new JSONObject();
                }
            };

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                boolean z;
                Serializable serializable;
                String awemeId;
                InterfaceC1318400kIt params = (InterfaceC1318400kIt) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String reactId = params.getReactId();
                if (reactId != null && reactId.length() != 0 && (awemeId = params.getAwemeId()) != null && awemeId.length() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    String enterFrom = params.getEnterFrom();
                    String str = "";
                    if (Intrinsics.areEqual(enterFrom, "groot_page")) {
                        serializable = 6;
                    } else if (!Intrinsics.areEqual(enterFrom, "species_pedia_page")) {
                        serializable = "";
                    } else {
                        serializable = 7;
                    }
                    String enterFrom2 = params.getEnterFrom();
                    if (enterFrom2 == null) {
                        enterFrom2 = "";
                    }
                    Pair[] pairArr = new Pair[1];
                    String speciesId = params.getSpeciesId();
                    if (speciesId != null) {
                        str = speciesId;
                    }
                    pairArr[0] = TuplesKt.to("pedia_id", str);
                    MobParams mobParams = new MobParams(enterFrom2, MapsKt__MapsKt.hashMapOf(pairArr), new HashMap());
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), "//teen_mode_only/species_detail");
                    smartRouteBuildRoute.withParam("use_out_model", true);
                    smartRouteBuildRoute.withParam("aid", params.getAwemeId());
                    smartRouteBuildRoute.withParam("current_index", params.getCurrentIndex());
                    smartRouteBuildRoute.withParam("react_id", params.getReactId());
                    smartRouteBuildRoute.withParam("panel_type", serializable);
                    smartRouteBuildRoute.withParam("enter_from", params.getEnterFrom());
                    smartRouteBuildRoute.withParam("extra_mob", mobParams);
                    smartRouteBuildRoute.open();
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, this.d, null, 2, null);
                    return;
                }
                CrashlyticsWrapper.log(6, "TeenOpenDetailMethod", "msg: 缺少aweme_id或react_id");
                CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "reactId and awemeId must not be null or empty", null, 4, null);
            }
        };
    }
}
