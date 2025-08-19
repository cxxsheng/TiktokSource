package com.ss.android.ugc.aweme.ad.download.depend;

import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.ss.android.download.api.model.DownloadEventModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameCpDownloadEventSender {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(335));

    public static void LIZ(DownloadEventModel eventModel) {
        String strOptString;
        IGameCPService gameCPService;
        Intrinsics.checkNotNullParameter(eventModel, "eventModel");
        if (((List) LIZ.getValue()).contains(eventModel.getV3EventName())) {
            JSONObject v3EventParams = eventModel.getV3EventParams();
            if (v3EventParams != null) {
                strOptString = v3EventParams.optString("product_type");
            } else {
                strOptString = null;
            }
            if (Intrinsics.areEqual(strOptString, "live_union") && (gameCPService = GameCPManager.getGameCPService()) != null) {
                gameCPService.handleSendV3Event(eventModel.getV3EventName(), eventModel.getV3EventParams());
            }
        }
    }
}
