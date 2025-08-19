package com.bytedance.ies.argus.strategy;

import X.C1522490pc4;
import X.C1523700pe1;
import X.C1524400pf9;
import X.C1524470pfG;
import X.C1524490pfI;
import X.C1524500pfJ;
import X.C1524950pg2;
import com.bytedance.ies.argus.repository.ArgusConfigManager;
import com.bytedance.ies.argus.strategy.provider.ttm.ITTMStrategyManager;
import com.bytedance.ies.argus.util.ArgusGsonUtils;
import com.bytedance.ies.argus.util.CommonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class GlobalStrategyManager {
    public static final GlobalStrategyManager LIZ = new GlobalStrategyManager();
    public static Map<String, C1523700pe1> LIZIZ = MapsKt__MapsKt.emptyMap();
    public static final Map<String, Map<String, C1524470pfG>> LIZJ = new LinkedHashMap();

    public static void LIZJ() {
        Lazy<ArgusConfigManager> lazy = ArgusConfigManager.LJIIJJI;
        ArgusConfigManager argusConfigManagerLIZ = C1522490pc4.LIZ();
        AFLambdaS389S0000000_31 collector = AFLambdaS389S0000000_31.get$arr$(24);
        argusConfigManagerLIZ.getClass();
        Intrinsics.checkNotNullParameter(collector, "collector");
        C1524490pfI c1524490pfI = argusConfigManagerLIZ.LJ;
        c1524490pfI.getClass();
        c1524490pfI.LIZIZ.add(collector);
        ArgusConfigManager argusConfigManagerLIZ2 = C1522490pc4.LIZ();
        AFLambdaS389S0000000_31 collector2 = AFLambdaS389S0000000_31.get$arr$(25);
        argusConfigManagerLIZ2.getClass();
        Intrinsics.checkNotNullParameter(collector2, "collector");
        C1524400pf9 c1524400pf9 = argusConfigManagerLIZ2.LIZLLL;
        c1524400pf9.getClass();
        c1524400pf9.LIZIZ.add(collector2);
    }

    public static void LIZ(JSONObject jSONObject) {
        String strLIZIZ;
        String strLIZJ;
        String strLIZ;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("strategy");
        if (jSONObjectOptJSONObject == null) {
            C1524950pg2.LIZIZ("GlobalStrategy", "strategy is null", null, 12);
            return;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rules");
        if (jSONObjectOptJSONObject2 == null) {
            C1524950pg2.LIZIZ("GlobalStrategy", "strategy rules is null", null, 12);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "rulesData.keys()");
        while (itKeys.hasNext()) {
            String ruleName = itKeys.next();
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(ruleName);
            if (jSONObjectOptJSONObject3 != null) {
                Iterator<String> itKeys2 = jSONObjectOptJSONObject3.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "ruleData.keys()");
                while (itKeys2.hasNext()) {
                    String version = itKeys2.next();
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject(version);
                    Intrinsics.checkNotNullExpressionValue(ruleName, "ruleName");
                    Intrinsics.checkNotNullExpressionValue(version, "version");
                    if (jSONObjectOptJSONObject4 == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("parse ");
                        sb.append(ruleName);
                        sb.append(" failed");
                        C1524950pg2.LIZIZ("GlobalStrategy", StringBuilderCache.release(sb), null, 12);
                    } else {
                        Lazy lazy = ArgusGsonUtils.LIZ;
                        C1524500pfJ c1524500pfJ = (C1524500pfJ) ArgusGsonUtils.LIZIZ(C1524500pfJ.class, jSONObjectOptJSONObject4);
                        if (c1524500pfJ != null) {
                            strLIZIZ = c1524500pfJ.LIZIZ();
                            strLIZJ = c1524500pfJ.LIZJ();
                            strLIZ = c1524500pfJ.LIZ();
                        } else {
                            strLIZIZ = null;
                            strLIZJ = null;
                            strLIZ = null;
                        }
                        C1524470pfG c1524470pfG = new C1524470pfG(ruleName, version, strLIZIZ, strLIZJ, strLIZ);
                        LIZ.getClass();
                        String str = c1524470pfG.LIZ;
                        Map<String, Map<String, C1524470pfG>> map = LIZJ;
                        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
                        if (linkedHashMap.get(str) == null) {
                            map.put(str, new LinkedHashMap());
                        }
                        Map map2 = (Map) linkedHashMap.get(str);
                        if (map2 != null) {
                            map2.put(c1524470pfG.LIZIZ, c1524470pfG);
                        }
                        LIZIZ(c1524470pfG);
                    }
                }
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("finish update strategy rule cost: ");
        sb2.append(jCurrentTimeMillis2);
        C1524950pg2.LIZJ("GlobalStrategy", StringBuilderCache.release(sb2));
    }

    public static void LIZIZ(C1524470pfG rule) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(rule, "rule");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = rule.LIZJ;
        if (str != null) {
            LIZ.getClass();
            String str2 = rule.LIZLLL;
            CommonUtils.LIZ.getClass();
            String strLJIIIZ = CommonUtils.LJIIIZ(str);
            if (Intrinsics.areEqual(str2, strLJIIIZ)) {
                ITTMStrategyManager iTTMStrategyManager = ArgusTTMStrategyManagerWrapper.LIZJ.getValue().LIZIZ;
                if (iTTMStrategyManager != null) {
                    rule.LJFF = Long.valueOf(iTTMStrategyManager.processTTMRuleByteCodeLong(str, 0L));
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parseOnlineByteCode mismatch md5: expectedMd5 is ");
                sb.append(str2);
                sb.append(", but expr is ");
                sb.append(strLJIIIZ);
                C1524950pg2.LIZIZ("GlobalStrategy", StringBuilderCache.release(sb), null, 12);
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("parse ttm byte code failed: rule.expr is null ");
            sb2.append(rule);
            C1524950pg2.LIZIZ("GlobalStrategy", StringBuilderCache.release(sb2), null, 12);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("parseRuleByteCodeAddress cost: ");
        sb3.append(jCurrentTimeMillis2);
        sb3.append(" ms, ");
        sb3.append(rule);
        C1524950pg2.LIZ("GlobalStrategy", StringBuilderCache.release(sb3));
    }
}
