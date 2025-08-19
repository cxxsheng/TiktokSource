package com.bytedance.bdp.app.miniapp.se.business.im;

import X.C477570IhM;
import X.C477580IhN;
import X.C478660Ij7;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.app.miniapp.se.business.im.GetIMSchemaRequester;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsGetIMSchemaRequester;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Map;
import java.util.function.BiConsumer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GetIMSchemaRequester extends AbsGetIMSchemaRequester {
    public final String LIZIZ;
    public final Lazy LIZJ;

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final String getHostSessionParam() throws ReqParamError {
        String str = ((UserInfoManager) this.LIZ.getService(UserInfoManager.class)).getHostClientUserInfo().sessionId;
        if (str != null && str.length() > 0) {
            return str;
        }
        throw new ReqParamError("host session is empty");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetIMSchemaRequester(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = "GetIMSchemaRequester";
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(context, 208));
    }

    public final void LIZIZ(String dataSet, final C478660Ij7 listener) {
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String fullPath = ((MiniAppStatusService) this.LIZ.getService(MiniAppStatusService.class)).getCurPage();
        Intrinsics.checkNotNullExpressionValue(fullPath, "fullPath");
        boolean z = false;
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, StringsKt__StringsKt.substringBefore$default(fullPath, "?", (String) null, 2, (Object) null)), TuplesKt.to("query", StringsKt__StringsKt.substringAfter(fullPath, "?", "")));
        try {
            final JSONObject jSONObject = new JSONObject(dataSet);
            mapMapOf.forEach(new BiConsumer() { // from class: X.0IhQ
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object u) throws JSONException {
                    String t2 = (String) obj;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    Intrinsics.checkNotNullParameter(u, "u");
                    jSONObject.putOpt(t2, u);
                }
            });
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "{\n            val obj = … obj.toString()\n        }");
            dataSet = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.bu.i.get15", "traptmaj", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.LIZIZ, "add params to map fail");
        }
        String str = ((TTCode) this.LIZJ.getValue()).code;
        Intrinsics.checkNotNullExpressionValue(str, "ttCode.code");
        SchemaInfo schemeInfo = this.LIZ.getAppInfo().getSchemeInfo();
        if (schemeInfo == null || !schemeInfo.getSandboxMode()) {
            z = true;
        }
        Chain<N> map = LIZ(new C477570IhM(new C477580IhN(dataSet, str, String.valueOf(z)))).map(new ICnCall() { // from class: X.0IhO
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow) {
                String strAESDecrypt;
                C477630IhS c477630IhS;
                String str2;
                int iOptInt;
                String strOptString;
                NetResult netResult = (NetResult) obj;
                String str3 = "";
                if (netResult.data == null) {
                    InterfaceC477640IhT interfaceC477640IhT = listener;
                    JSONObject jSONObject2 = netResult.origin;
                    if (jSONObject2 != null) {
                        iOptInt = jSONObject2.optInt("errcode");
                    } else {
                        iOptInt = -3;
                    }
                    JSONObject jSONObject3 = netResult.origin;
                    if (jSONObject3 != null && (strOptString = jSONObject3.optString("errmsg")) != null) {
                        str3 = strOptString;
                    }
                    interfaceC477640IhT.onFail(iOptInt, str3);
                    return null;
                }
                InterfaceC477640IhT interfaceC477640IhT2 = listener;
                GetIMSchemaRequester getIMSchemaRequester = this;
                TTCode ttCode = (TTCode) getIMSchemaRequester.LIZJ.getValue();
                C477620IhR c477620IhR = (C477620IhR) netResult.data;
                if (c477620IhR != null && (c477630IhS = c477620IhR.LIZ) != null && (str2 = c477630IhS.LIZ) != null) {
                    str3 = str2;
                }
                Intrinsics.checkNotNullParameter(ttCode, "ttCode");
                if (TextUtils.isEmpty(str3)) {
                    strAESDecrypt = null;
                } else {
                    try {
                        strAESDecrypt = SafetyUtil.AESDecrypt(ttCode.i, ttCode.v, str3);
                    } catch (Exception e2) {
                        e = e2;
                        strAESDecrypt = null;
                    }
                    try {
                        BdpLogger.d(getIMSchemaRequester.LIZIZ, "dataStr = ", strAESDecrypt);
                    } catch (Exception e3) {
                        e = e3;
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.bu.i.get15", "pa", "java/lang/Exception", ProfileManager.VERSION);
                        String str4 = getIMSchemaRequester.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("e: ");
                        sb.append(e.getMessage());
                        BdpLogger.e(str4, StringBuilderCache.release(sb));
                        interfaceC477640IhT2.onSuccess(strAESDecrypt);
                        return null;
                    }
                }
                interfaceC477640IhT2.onSuccess(strAESDecrypt);
                return null;
            }
        });
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(65);
        map.catchJava(Throwable.class, new ICnCall() { // from class: X.0HoM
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
