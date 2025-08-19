package com.bytedance.bdp.appbase.strategy;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class StrategyManager {
    public static final HashMap<String, Strategy> LIZ;
    public static final HashMap<String, Strategy> LIZIZ;
    public static final LinkedList<Pair<Boolean, Function0<JSONObject>>> LIZJ;

    public static final class Strategy {
        public final String LIZ;
        public final boolean LIZIZ;
        public final JSONObject LIZJ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Strategy)) {
                return false;
            }
            Strategy strategy = (Strategy) obj;
            return Intrinsics.areEqual(this.LIZ, strategy.LIZ) && this.LIZIZ == strategy.LIZIZ && Intrinsics.areEqual(this.LIZJ, strategy.LIZJ);
        }

        public final int hashCode() {
            int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
            JSONObject jSONObject = this.LIZJ;
            return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
        }

        public final boolean getEnable() {
            return this.LIZIZ;
        }

        public final JSONObject getExtra() {
            return this.LIZJ;
        }

        public final String getName() {
            return this.LIZ;
        }

        public Strategy() {
            this("", false, null);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Strategy {name: ");
            sb.append(this.LIZ);
            sb.append(", enable: ");
            sb.append(this.LIZIZ);
            sb.append(", extra: ");
            sb.append(this.LIZJ);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public Strategy(String name, boolean z, JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.LIZ = name;
            this.LIZIZ = z;
            this.LIZJ = jSONObject;
        }
    }

    static {
        new StrategyManager();
        LIZ = new HashMap<>();
        LIZIZ = new HashMap<>();
        LIZJ = new LinkedList<>();
    }

    @JvmStatic
    public static final void LIZ(JSONObject jSONObject, boolean z) {
        JSONObject jSONObjectOptJSONObject;
        HashMap<String, Strategy> map;
        String strOptString;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("strategies")) != null) {
            if (z) {
                map = LIZIZ;
            } else {
                map = LIZ;
            }
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_client_ai_lite_ab");
            map.clear();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "strategies.keys()");
            while (true) {
                boolean z2 = false;
                if (itKeys.hasNext()) {
                    String key = itKeys.next();
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(key);
                    if (jSONObjectOptJSONObject2 != null && (strOptString = jSONObjectOptJSONObject2.optString("name")) != null) {
                        if (jSONObjectOptJSONObject2.optBoolean("enable") || (settingJson != null && settingJson.optBoolean(key))) {
                            z2 = true;
                        }
                        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(MiPushMessage.KEY_EXTRA);
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        map.put(key, new Strategy(strOptString, z2, jSONObjectOptJSONObject3));
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setConfig output (game: ");
                    sb.append(z);
                    sb.append("): ");
                    sb.append(map);
                    BdpLogger.i("StrategyManager", StringBuilderCache.release(sb));
                    return;
                }
            }
        }
    }

    @JvmStatic
    public static final Strategy getStrategy(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        LinkedList<Pair<Boolean, Function0<JSONObject>>> linkedList = LIZJ;
        if (!linkedList.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            synchronized (linkedList) {
                Iterator<Pair<Boolean, Function0<JSONObject>>> it = linkedList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "pendingConfigs.iterator()");
                while (it.hasNext()) {
                    Pair<Boolean, Function0<JSONObject>> next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
                    Pair<Boolean, Function0<JSONObject>> pair = next;
                    if (pair.getFirst().booleanValue() == z) {
                        it.remove();
                        arrayList.add(pair);
                    }
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Pair pair2 = (Pair) it2.next();
                JSONObject jSONObject = (JSONObject) ((Function0) pair2.getSecond()).invoke();
                if (jSONObject != null) {
                    LIZ(jSONObject, ((Boolean) pair2.getFirst()).booleanValue());
                }
            }
        }
        if (z) {
            return LIZIZ.get(key);
        }
        return LIZ.get(key);
    }
}
