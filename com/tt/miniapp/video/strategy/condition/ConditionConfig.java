package com.tt.miniapp.video.strategy.condition;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.video.strategy.condition.Param;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ConditionConfig {
    public static final Companion Companion = new Companion();
    public final List<Condition> conditions;
    public final JSONObject config;

    public static final class Companion {
        public final ConditionConfig parse(JSONObject data) {
            Iterator<String> itKeys;
            String next;
            Condition condition;
            Intrinsics.checkNotNullParameter(data, "data");
            try {
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArrayOptJSONArray = data.optJSONArray("condition");
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null && itKeys.hasNext() && (next = itKeys.next()) != null && (condition = Condition.Companion.parse(next, jSONObjectOptJSONObject.optJSONObject(next))) != null) {
                            arrayList.add(condition);
                        }
                    }
                }
                JSONObject jSONObjectOptJSONObject2 = data.optJSONObject("config");
                if (jSONObjectOptJSONObject2 == null) {
                    jSONObjectOptJSONObject2 = new JSONObject();
                }
                return new ConditionConfig(arrayList, jSONObjectOptJSONObject2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.str.condition.ConditionConfig$Companion", "pa", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
    }

    public final Pair<Integer, JSONObject> get(Param param) {
        Intrinsics.checkNotNullParameter(param, "param");
        for (Condition condition : this.conditions) {
            List<String> list = param.get(condition.getKey());
            if (list == null || !condition.match(list)) {
                return null;
            }
        }
        Param.Logger logger = param.getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("match condition: ");
            sb.append(this.conditions);
            sb.append(", config: ");
            sb.append(this.config);
            logger.log(StringBuilderCache.release(sb));
        }
        List<Condition> list2 = this.conditions;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((Condition) it.next()).getKey());
        }
        return TuplesKt.to(Integer.valueOf(param.calculatePriority(arrayList)), this.config);
    }

    public ConditionConfig(List<Condition> conditions, JSONObject config) {
        Intrinsics.checkNotNullParameter(conditions, "conditions");
        Intrinsics.checkNotNullParameter(config, "config");
        this.conditions = conditions;
        this.config = config;
    }
}
