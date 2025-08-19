package com.tt.miniapp.video.strategy.condition;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.video.strategy.condition.ConditionConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ConditionConfigGroup {
    public static final Companion Companion = new Companion();
    public final List<ConditionConfig> configs;
    public final String name;

    public final List<JSONObject> pickAll(Param param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Iterator<T> it = this.configs.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            Pair<Integer, JSONObject> pair = ((ConditionConfig) it.next()).get(param);
            if (pair != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(pair.getSecond());
            }
        }
        return arrayList;
    }

    public final JSONObject pick(Param param) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(param, "param");
        Iterator<T> it = this.configs.iterator();
        Pair<Integer, JSONObject> pair = null;
        while (it.hasNext()) {
            Pair<Integer, JSONObject> pair2 = ((ConditionConfig) it.next()).get(param);
            if (pair2 != null) {
                int iIntValue2 = pair2.getFirst().intValue();
                if (pair != null) {
                    iIntValue = pair.getFirst().intValue();
                } else {
                    iIntValue = Integer.MIN_VALUE;
                }
                if (iIntValue2 > iIntValue) {
                    pair = pair2;
                }
            }
        }
        if (pair == null) {
            return null;
        }
        return pair.getSecond();
    }

    public ConditionConfigGroup(String name, List<ConditionConfig> configs) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(configs, "configs");
        this.name = name;
        this.configs = configs;
    }

    public static final class Companion {
        public final ConditionConfigGroup parse(String name, JSONArray data) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(data, "data");
            try {
                ArrayList arrayList = new ArrayList();
                int length = data.length();
                for (int i = 0; i < length; i++) {
                    ConditionConfig.Companion companion = ConditionConfig.Companion;
                    JSONObject jSONObjectOptJSONObject = data.optJSONObject(i);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "data.optJSONObject(i)");
                    ConditionConfig conditionConfig = companion.parse(jSONObjectOptJSONObject);
                    if (conditionConfig != null) {
                        arrayList.add(conditionConfig);
                    }
                }
                return new ConditionConfigGroup(name, arrayList);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.str.condition.ConditionConfigGroup$Companion", "pa", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
    }
}
