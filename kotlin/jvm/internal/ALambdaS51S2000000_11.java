package kotlin.jvm.internal;

import X.C0J6U;
import X.C476230IfC;
import X.C476730Ig0;
import X.C477190Igk;
import X.C484870It8;
import X.C484910ItC;
import X.C497660JWv;
import com.bytedance.bdp.app.miniapp.se.account.NameOrCodeEmptyError;
import com.bytedance.bdp.app.miniapp.se.account.NetworkError;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeUserInfoModel;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.bcauth.BCRelationModelBuilder;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS51S2000000_11 extends Lambda implements Function2 {
    public final int $t;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S2000000_11(String str, String str2, int i) {
        super(2);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS51S2000000_11 aLambdaS51S2000000_11, Object obj, Object obj2) {
        String str;
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        C477190Igk c477190Igk = (C477190Igk) param.data;
        if (c477190Igk != null && (str = c477190Igk.LIZ) != null) {
            return new NetResult(new BCRelationModelBuilder(JsonUtils.Companion.safeToJsonObj(SafetyUtil.AESDecrypt(aLambdaS51S2000000_11.s1, aLambdaS51S2000000_11.s0, str))).data, param.errInfo);
        }
        return new NetResult(null, param.errInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS51S2000000_11 aLambdaS51S2000000_11, Object obj, Object obj2) {
        C484870It8 c484870It8;
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        C484910ItC c484910ItC = (C484910ItC) param.data;
        C0J6U c0j6u = null;
        if (c484910ItC != null && (c484870It8 = c484910ItC.LIZ) != null) {
            String str = aLambdaS51S2000000_11.s1;
            String str2 = aLambdaS51S2000000_11.s0;
            JSONObject jSONObject = c484870It8.LIZ.LIZ;
            String str3 = c484870It8.LIZIZ;
            String str4 = c484870It8.LIZLLL;
            String str5 = c484870It8.LJ;
            String str6 = c484870It8.LIZJ;
            String str7 = c484870It8.LJI;
            if (str7 == null || !(!StringsKt__StringsKt.isBlank(str7))) {
                str7 = null;
            }
            String strAESDecrypt = SafetyUtil.AESDecrypt(str, str2, c484870It8.LJFF);
            if (strAESDecrypt == null || !(!StringsKt__StringsKt.isBlank(strAESDecrypt))) {
                strAESDecrypt = null;
            }
            c0j6u = new C0J6U(str3, str4, str5, str6, str7, strAESDecrypt, jSONObject, 128);
        }
        return new NetResult(c0j6u, param.errInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS51S2000000_11 aLambdaS51S2000000_11, Object obj, Object obj2) throws NetworkError, NameOrCodeEmptyError {
        Object objCreateFailure;
        String strOptString;
        String strOptString2;
        Flow map = (Flow) obj;
        NetResult netResult = (NetResult) obj2;
        String str = "";
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(netResult, "netResult");
        C476730Ig0 c476730Ig0 = (C476730Ig0) netResult.data;
        if (c476730Ig0 != null) {
            try {
                String strAESDecrypt = SafetyUtil.AESDecrypt(aLambdaS51S2000000_11.s1, aLambdaS51S2000000_11.s0, c476730Ig0.LIZ.LIZ);
                if (strAESDecrypt == null) {
                    strAESDecrypt = "";
                }
                objCreateFailure = new JSONObject(strAESDecrypt);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.cp.ha.ac.GetIdentityInfoApiHandler$requestIdentityInfoForShow$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            JSONObject jSONObject = (JSONObject) objCreateFailure;
            if (jSONObject == null || (strOptString = jSONObject.optString("name")) == null) {
                strOptString = "";
            }
            if (jSONObject != null && (strOptString2 = jSONObject.optString("code")) != null) {
                str = strOptString2;
            }
            if (strOptString.length() != 0 && str.length() != 0) {
                return new C497660JWv(strOptString, str);
            }
            throw NameOrCodeEmptyError.INSTANCE;
        }
        throw new NetworkError(netResult.errInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS51S2000000_11 aLambdaS51S2000000_11, Object obj, Object obj2) {
        String str;
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        T t2 = it.data;
        C476230IfC c476230IfC = (C476230IfC) t2;
        AwemeUserInfoModel awemeUserInfoModel = null;
        if (c476230IfC != null) {
            str = c476230IfC.LIZ;
        } else {
            str = null;
        }
        C476230IfC c476230IfC2 = (C476230IfC) t2;
        if (c476230IfC2 != null && c476230IfC2.LIZ != null) {
            JSONObject jSONObjectSafeToJsonObj = JsonUtils.Companion.safeToJsonObj(SafetyUtil.AESDecrypt(aLambdaS51S2000000_11.s1, aLambdaS51S2000000_11.s0, str));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("query user info success:");
            sb.append(jSONObjectSafeToJsonObj);
            BdpLogger.d("AwemeUserRequester", StringBuilderCache.release(sb));
            awemeUserInfoModel = new AwemeUserInfoModel(jSONObjectSafeToJsonObj);
        }
        return new NetResult(awemeUserInfoModel, it.errInfo);
    }
}
