package com.minigame.merge.miniapp.gameclub;

import X.C479010Ijg;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCommonRequester;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GameClubRequester extends AbsCommonRequester {
    public final Chain<NetResult<C479010Ijg>> LIZ() {
        return AbsCommonRequester.requestNetApi$default(this, "getGameClubData", "/mgplatform/api/apps/circle/activity_data", "GET", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Constants.APP_ID, getAppIdParam())), null, false, (GameClubRequester$requestGameClubData$1) new Function1<JSONObject, Integer>() { // from class: com.minigame.merge.miniapp.gameclub.GameClubRequester$requestGameClubData$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(JSONObject jSONObject) {
                JSONObject it = jSONObject;
                Intrinsics.checkNotNullParameter(it, "it");
                return Integer.valueOf(it.optInt("err_no"));
            }
        }, AFLambdaS363S0000000_10.get$arr$(27), AFLambdaS364S0000000_11.get$arr$(65), 104, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameClubRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
