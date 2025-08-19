package com.tt.miniapphost.bcauth;

import X.C477210Igm;
import X.C477220Ign;
import android.app.Application;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.json.JsonFieldConstraintException;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsBusinessCustomerAuthRequester;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS51S2000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BusinessCustomerAuthRequester extends AbsBusinessCustomerAuthRequester {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BusinessCustomerAuthRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    public final Chain<NetResult<? extends BCRelationModel>> queryBCRelation(String capacityName, String awemeId) {
        Intrinsics.checkNotNullParameter(capacityName, "capacityName");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(Bdp…ass.java).hostApplication");
        TTCode code = TTCodeHolder.getCode(hostApplication);
        String code2 = code.code;
        String str = code.i;
        String str2 = code.v;
        Intrinsics.checkNotNullExpressionValue(code2, "code");
        SchemaInfo schemeInfo = ((AbsBusinessCustomerAuthRequester) this).appContext.getAppInfo().getSchemeInfo();
        boolean z = true;
        if (schemeInfo != null && schemeInfo.getSandboxMode()) {
            z = false;
        }
        Chain<N> map = requestQueryBCRelation(new C477210Igm(new C477220Ign(code2, capacityName, awemeId, String.valueOf(z)))).map(new ALambdaS51S2000000_11(str, str2, 3));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(233);
        return map.catchJava(JsonFieldConstraintException.class, new ICnCall() { // from class: com.tt.miniapphost.bcauth.BusinessCustomerAuthRequester$queryBCRelation$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(JsonFieldConstraintException param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        });
    }
}
