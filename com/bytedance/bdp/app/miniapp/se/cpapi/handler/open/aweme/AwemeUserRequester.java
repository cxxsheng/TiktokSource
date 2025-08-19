package com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.aweme;

import X.C476240IfD;
import X.C476260IfF;
import android.app.Application;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeUserInfoModel;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsAwemeUserRequester;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS51S2000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class AwemeUserRequester extends AbsAwemeUserRequester {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeUserRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    public final void LIZIZ(String str, String str2, String str3, Function1<? super AwemeUserInfoModel, Unit> onSuccess, Function0<Unit> onAwemeUserNotFound, Function1<? super BaseOperateResult, Unit> onCommonFail) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onAwemeUserNotFound, "onAwemeUserNotFound");
        Intrinsics.checkNotNullParameter(onCommonFail, "onCommonFail");
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(Bdp…ass.java).hostApplication");
        TTCode code = TTCodeHolder.getCode(hostApplication);
        String code2 = code.code;
        String str4 = code.i;
        String str5 = code.v;
        Intrinsics.checkNotNullExpressionValue(code2, "code");
        C476260IfF c476260IfF = new C476260IfF(code2);
        if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
            c476260IfF.LIZIZ = str;
        }
        if (str2 != null && (!StringsKt__StringsKt.isBlank(str2)) && !Intrinsics.areEqual(str2, "0")) {
            c476260IfF.LIZJ = str2;
        }
        if (str3 != null && (!StringsKt__StringsKt.isBlank(str3))) {
            c476260IfF.LIZLLL = str3;
        }
        Chain<N> map = LIZ(new C476240IfD(c476260IfF)).map(new ALambdaS51S2000000_11(str4, str5, 2));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(70);
        map.catchJava(JSONException.class, new ICnCall() { // from class: X.0HoU
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).map(new ALambdaS331S0300000_11((Function1) onSuccess, (Function1<? super AwemeUserInfoModel, Unit>) onAwemeUserNotFound, (Function0<Unit>) onCommonFail, (Function1<? super BaseOperateResult, Unit>) 20)).start();
    }
}
