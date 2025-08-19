package com.bytedance.bdp.app.miniapp.se.schema;

import X.C0J08;
import X.C0J09;
import android.content.Context;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsSchemaChecker;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.util.ChannelUtil;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS85S2100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SchemaCheckerRequester extends AbsSchemaChecker {
    public final void LIZIZ(Context context, String schema, String callStack) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(callStack, "callStack");
        boolean zIsLocalTest = ChannelUtil.isLocalTest();
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(schema);
        if (schemaInfo != null) {
            if (zIsLocalTest) {
                JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_schema_check_config");
                if (settings == null || settings.optInt("enable_check_inhouse", 0) != 1) {
                    return;
                }
            } else {
                JSONObject settings2 = MiniAppSettingsHelper.getSettings("bdp_schema_check_config");
                if (settings2 == null || settings2.optInt("enable_check_online", 0) != 1) {
                    return;
                }
            }
            String appId = BdpAppInfoUtil.getInstance().getAppId();
            Intrinsics.checkNotNullExpressionValue(appId, "getInstance().appId");
            long j = Long.parseLong(appId);
            String schema2 = schemaInfo.toSchema();
            String versionName = BdpAppInfoUtil.getInstance().getVersionName();
            Intrinsics.checkNotNullExpressionValue(versionName, "getInstance().versionName");
            Chain<N> map = LIZ(new C0J08(new C0J09(j, schema2, versionName, !zIsLocalTest))).map(new ALambdaS85S2100000_11(schemaInfo.getAppId(), schemaInfo, callStack, 9));
            final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(76);
            map.catchJava(Throwable.class, new ICnCall() { // from class: X.0HoY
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
}
