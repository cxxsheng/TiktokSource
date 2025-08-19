package com.bytedance.bdp.app.interactgame.util;

import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.bdpservice.StartModeConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InteractStartUpModeHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(32));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(36));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(34));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(35));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(33));

    public static StartModeConfig LIZ(SchemaInfo schemaInfo) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        StartModeConfig startModeConfig = ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).getStartModeConfig(schemaInfo);
        if (startModeConfig != null) {
            BdpLogger.i("InteractStartUpModeHelper", "use host startMode config");
            return startModeConfig;
        }
        if (schemaInfo != null) {
            JSONObject jSONObject = (JSONObject) LIZJ.getValue();
            if (jSONObject != null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject(schemaInfo.getAppId())) != null) {
                StartModeConfig startModeConfigFromJSON = StartModeConfig.fromJSON(jSONObjectOptJSONObject2);
                Intrinsics.checkNotNullExpressionValue(startModeConfigFromJSON, "fromJSON(it)");
                return startModeConfigFromJSON;
            }
            JSONObject jSONObject2 = (JSONObject) LIZLLL.getValue();
            if (jSONObject2 != null && (jSONObjectOptJSONObject = jSONObject2.optJSONObject(schemaInfo.getScene())) != null) {
                StartModeConfig startModeConfigFromJSON2 = StartModeConfig.fromJSON(jSONObjectOptJSONObject);
                Intrinsics.checkNotNullExpressionValue(startModeConfigFromJSON2, "fromJSON(it)");
                return startModeConfigFromJSON2;
            }
            JSONObject jSONObject3 = (JSONObject) LJ.getValue();
            if (jSONObject3 != null) {
                StartModeConfig startModeConfigFromJSON3 = StartModeConfig.fromJSON(jSONObject3);
                Intrinsics.checkNotNullExpressionValue(startModeConfigFromJSON3, "fromJSON(it)");
                return startModeConfigFromJSON3;
            }
        }
        return (StartModeConfig) LIZ.getValue();
    }

    public static String LIZIZ(BdpStartUpParam bdpStartUpParam, SchemaInfo schemaInfo, int i) {
        String startMode;
        if (bdpStartUpParam != null) {
            startMode = bdpStartUpParam.getStartMode();
        } else {
            startMode = null;
        }
        if (!TextUtils.isEmpty(startMode)) {
            Intrinsics.checkNotNull(startMode);
            return startMode;
        }
        String str = LIZ(schemaInfo).processMode;
        Intrinsics.checkNotNullExpressionValue(str, "{\n            getStartMo…om).processMode\n        }");
        return str;
    }
}
