package com.bytedance.bdp.app.miniapp.se.favorite;

import X.C475900Ief;
import X.C475990Ieo;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsFavoriteRequester;
import kotlin.jvm.internal.ALambdaS142S1000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class FavoriteRequester extends AbsFavoriteRequester {
    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final String getHostSessionParam() throws ReqParamError {
        String str = ((UserInfoManager) this.LIZ.getService(UserInfoManager.class)).getHostClientUserInfo().sessionId;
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

    public final Chain<NetResult<C475990Ieo>> LIZLLL(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        return LIZ(new C475900Ief(appId)).map(new ALambdaS142S1000000_11(appId, 19));
    }
}
