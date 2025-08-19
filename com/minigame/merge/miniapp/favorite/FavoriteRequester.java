package com.minigame.merge.miniapp.favorite;

import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFavoriteRequester;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AddCollectModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AddCollectParams;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.GetCollectListModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.RemoveCollectParams;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SortCollectParams;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS142S1000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class FavoriteRequester extends AbsFavoriteRequester {
    public final Chain<NetResult<GetCollectListModel>> LIZIZ() {
        return requestGetCollectList().map(AFLambdaS424S0000000_11.get$arr$(140));
    }

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final String getHostSessionParam() throws ReqParamError {
        String str = ((UserInfoManager) ((AbsFavoriteRequester) this).appContext.getService(UserInfoManager.class)).getHostClientUserInfo().LJIIIIZZ;
        if (str != null && str.length() > 0) {
            return str;
        }
        throw new ReqParamError("host session is empty");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FavoriteRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    public final Chain<NetResult<AddCollectModel>> LIZ(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        return requestAddCollect(new AddCollectParams(appId)).map(new ALambdaS142S1000000_11(appId, 30));
    }

    public final Chain<NetResult<JSONObject>> LIZJ(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        return requestRemoveCollect(new RemoveCollectParams(appId)).map(new ALambdaS142S1000000_11(appId, 31));
    }

    public final Chain<NetResult<JSONObject>> LIZLLL(String appId, String pivotAppId, boolean z) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(pivotAppId, "pivotAppId");
        return requestSortCollect(new SortCollectParams(appId, pivotAppId, String.valueOf(z))).map(new ALambdaS142S1000000_11(appId, 32));
    }
}
