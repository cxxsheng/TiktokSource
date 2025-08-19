package com.bytedance.bdp.app.miniapp.se.business.im;

import X.C480400Ilv;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsPlatFormIMSchemaRequester;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetPlatformIMSchemaRequester extends AbsPlatFormIMSchemaRequester {
    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final String getHostSessionParam() throws ReqParamError {
        String str = ((UserInfoManager) this.LIZ.getService(UserInfoManager.class)).getHostClientUserInfo().sessionId;
        if (str != null && str.length() > 0) {
            return str;
        }
        throw new ReqParamError("host session is empty");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetPlatformIMSchemaRequester(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZIZ(String str, String imType, final AwemeService.GetPlatformIMSchemaListener listener) {
        Intrinsics.checkNotNullParameter(imType, "imType");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C480400Ilv c480400Ilv = new C480400Ilv(imType);
        if (str != null && str.length() > 0) {
            c480400Ilv.LIZJ = str;
        }
        Chain<N> map = LIZ(c480400Ilv).map(new ICnCall() { // from class: X.0Ilx
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow) {
                String str2;
                NetResult netResult = (NetResult) obj;
                T t2 = netResult.data;
                if (t2 == null) {
                    AwemeService.GetPlatformIMSchemaListener getPlatformIMSchemaListener = listener;
                    ErrorInfo errorInfo = netResult.errInfo;
                    getPlatformIMSchemaListener.onFail(errorInfo.errCode, errorInfo.msg);
                    return null;
                }
                AwemeService.GetPlatformIMSchemaListener getPlatformIMSchemaListener2 = listener;
                C480450Im0 c480450Im0 = ((C480440Ilz) t2).LIZ;
                if (c480450Im0 == null || (str2 = c480450Im0.LIZ) == null) {
                    str2 = "";
                }
                getPlatformIMSchemaListener2.onSuccess(str2);
                return null;
            }
        });
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(66);
        map.catchJava(Throwable.class, new ICnCall() { // from class: X.0HoL
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).start();
    }
}
