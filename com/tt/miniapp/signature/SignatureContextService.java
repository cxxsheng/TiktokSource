package com.tt.miniapp.signature;

import X.C480250Ilg;
import X.C480270Ili;
import X.C480280Ilj;
import X.C480300Ill;
import X.C480320Iln;
import X.C480340Ilp;
import android.net.Uri;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.page.MiniAppViewService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SignatureContextService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public final Lazy isEnabled$delegate;
    public final Lazy maxQueryLength$delegate;
    public Flow requestGenerateSchemaSignFlow;
    public Flow requestValidateSchemaSignFlow;
    public final Lazy requester$delegate;
    public AbsentValue<String> signAbsentValue;
    public final Lazy signConfig$delegate;
    public final Map<String, Boolean> signToValid;
    public final Lazy waitTime$delegate;

    public static final class Companion {
    }

    public final AbsentValue<String> getSignatureAbsentValue() {
        return this.signAbsentValue;
    }

    private final int getMaxQueryLength() {
        return ((Number) this.maxQueryLength$delegate.getValue()).intValue();
    }

    private final SignatureRequester getRequester() {
        return (SignatureRequester) this.requester$delegate.getValue();
    }

    public final JSONObject getSignConfig() {
        return (JSONObject) this.signConfig$delegate.getValue();
    }

    public final long getWaitTime() {
        return ((Number) this.waitTime$delegate.getValue()).longValue();
    }

    public final boolean isEnabled() {
        return ((Boolean) this.isEnabled$delegate.getValue()).booleanValue();
    }

    public final String getSignature() {
        AbsentValue<String>.Value<String> value;
        String v;
        AbsentValue<String> absentValue = this.signAbsentValue;
        if (absentValue == null || (value = absentValue.getValue()) == null || (v = value.getV()) == null) {
            return "";
        }
        return v;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        Flow flow = this.requestGenerateSchemaSignFlow;
        if (flow != null) {
            flow.cancel();
        }
        Flow flow2 = this.requestValidateSchemaSignFlow;
        if (flow2 != null) {
            flow2.cancel();
        }
    }

    public final void validateSchemaSign() {
        SchemaInfo schemeInfo;
        JSONObject bdpLog;
        String strOptString;
        String strRemoveSuffix;
        String startPage;
        if (isEnabled() && (schemeInfo = getAppContext().getAppInfo().getSchemeInfo()) != null && (bdpLog = schemeInfo.getBdpLog()) != null && (strOptString = bdpLog.optString("xxig")) != null && strOptString.length() != 0 && !this.signToValid.containsKey(strOptString)) {
            Flow flow = this.requestValidateSchemaSignFlow;
            if (flow != null) {
                flow.cancel();
            }
            SchemaInfo schemeInfo2 = getAppContext().getAppInfo().getSchemeInfo();
            if (schemeInfo2 == null || (startPage = schemeInfo2.getStartPage()) == null || (strRemoveSuffix = StringsKt__StringsKt.removeSuffix(startPage, (CharSequence) "?")) == null) {
                strRemoveSuffix = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start request validate schema sign, sign str: ");
            sb.append(strRemoveSuffix);
            BdpLogger.i("SignatureContextService", StringBuilderCache.release(sb));
            SignatureRequester requester = getRequester();
            C480320Iln c480320Iln = new C480320Iln();
            c480320Iln.LIZ = strRemoveSuffix;
            c480320Iln.LIZIZ = strOptString;
            Chain<NetResult<C480300Ill>> chainRequestValidateSchemaSign = requester.requestValidateSchemaSign(new C480270Ili(c480320Iln));
            chainRequestValidateSchemaSign.runOnMain();
            Chain chainCatchCancel = chainRequestValidateSchemaSign.map(new ALambdaS230S1100000_11(this, strOptString, 113)).catchCancel(AFLambdaS424S0000000_11.get$arr$(218));
            final AnonymousClass4 anonymousClass4 = (AnonymousClass4) new Function2<Flow, Throwable, Unit>() { // from class: com.tt.miniapp.signature.SignatureContextService.validateSchemaSign.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Flow flow2, Throwable th) {
                    Throwable it = th;
                    Intrinsics.checkNotNullParameter(flow2, "$this$catch");
                    Intrinsics.checkNotNullParameter(it, "it");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("request validate schema sign error: ");
                    sb2.append(it);
                    BdpLogger.e("SignatureContextService", StringBuilderCache.release(sb2));
                    return Unit.INSTANCE;
                }
            };
            this.requestValidateSchemaSignFlow = chainCatchCancel.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.signature.SignatureContextService$validateSchemaSign$$inlined$catch$1
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final R call(Throwable param, Flow flow2) {
                    Function2 function2 = anonymousClass4;
                    Intrinsics.checkNotNullExpressionValue(flow2, "flow");
                    Intrinsics.checkNotNullExpressionValue(param, "param");
                    return (R) function2.invoke(flow2, param);
                }
            }).start();
        }
    }

    private final String getFormattedSignStr(String str) {
        String strDecode = Uri.decode(str);
        Intrinsics.checkNotNullExpressionValue(strDecode, "decode(signStr)");
        return StringsKt__StringsKt.removeSuffix(strDecode, (CharSequence) "?");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignatureContextService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.signConfig$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS307S0000000_11.get$arr$(617));
        this.isEnabled$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS842S0100000_11(this, 655));
        this.waitTime$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS842S0100000_11(this, 658));
        this.maxQueryLength$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS842S0100000_11(this, 656));
        this.requester$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS842S0100000_11(context, 657));
        this.signToValid = new LinkedHashMap();
    }

    public final void requestGenerateSchemaSign(String signStr) {
        Intrinsics.checkNotNullParameter(signStr, "signStr");
        if (!isEnabled()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start request generate schema sign, sign str: ");
        sb.append(signStr);
        BdpLogger.i("SignatureContextService", StringBuilderCache.release(sb));
        Flow flow = this.requestGenerateSchemaSignFlow;
        if (flow != null) {
            flow.cancel();
        }
        this.signAbsentValue = new AbsentValue<>();
        SignatureRequester requester = getRequester();
        C480340Ilp c480340Ilp = new C480340Ilp();
        c480340Ilp.LIZ = getFormattedSignStr(signStr);
        Chain<NetResult<C480250Ilg>> chainRequestGenerateSchemaSign = requester.requestGenerateSchemaSign(new C480280Ilj(c480340Ilp));
        chainRequestGenerateSchemaSign.runOnMain();
        Chain chainCatchCancel = chainRequestGenerateSchemaSign.map(new ALambdaS948S0100000_11(this, 615)).catchCancel(new ALambdaS948S0100000_11(this, 616));
        final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(this, 617);
        this.requestGenerateSchemaSignFlow = chainCatchCancel.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.signature.SignatureContextService$requestGenerateSchemaSign$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow2) {
                Function2 function2 = aLambdaS948S0100000_11;
                Intrinsics.checkNotNullExpressionValue(flow2, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow2, param);
            }
        }).start();
    }

    public final String appendSignatureParamsToSchema(String str) {
        SchemaInfo schemaInfo;
        String strOptString;
        String str2;
        if (!isEnabled() || (schemaInfo = SchemaInfo.Companion.parse(str)) == null) {
            return str;
        }
        JSONObject bdpLog = schemaInfo.getBdpLog();
        if (bdpLog != null) {
            strOptString = bdpLog.optString("xxig");
        } else {
            strOptString = null;
        }
        String str3 = "";
        if (strOptString == null) {
            strOptString = "";
        }
        Boolean bool = this.signToValid.get(strOptString);
        if (strOptString.length() == 0) {
            return str;
        }
        String lastPagePath = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getLastPagePath();
        String lastPageUrl = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getLastPageUrl();
        if (lastPageUrl == null) {
            lastPageUrl = "";
        }
        String query = Uri.parse(lastPageUrl).getQuery();
        if (query == null) {
            query = "";
        }
        if (query.length() >= getMaxQueryLength()) {
            query = "";
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
        builder.bdpLogField("xxig", strOptString);
        if (bool == null) {
            str2 = "0";
        } else if (bool.booleanValue()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "2";
        }
        builder.bdpLogField("xxic", str2);
        if (lastPagePath != null) {
            str3 = lastPagePath;
        }
        builder.bdpLogField("last_path", str3);
        builder.bdpLogField("last_query", query);
        builder.bdpLogField("mp_where_launchFrom", schemaInfo.getLaunchFrom());
        builder.bdpLogField("mp_where_location", schemaInfo.getLocation());
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild == null) {
            return null;
        }
        return schemaInfoBuild.toSchema();
    }
}
