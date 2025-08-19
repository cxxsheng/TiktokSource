package com.ss.edgeai.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.edgeai.remote.Response;
import java.util.List;
import java.util.Set;

/* loaded from: classes47.dex */
public class EventRuleUtil {
    public static void addInputName(Set<String> set, Response.EventRule eventRule) {
        List<String> list;
        if (eventRule == null) {
            return;
        }
        if (eventRule.type != "one_hot") {
            set.add(eventRule.inputName);
            return;
        }
        Response.OneHotValueRuleContent oneHotValueRuleContent = eventRule.oneHotRule;
        if (oneHotValueRuleContent != null && (list = oneHotValueRuleContent.enums) != null) {
            for (String str : list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(eventRule.inputName);
                sb.append("_");
                sb.append(str);
                set.add(StringBuilderCache.release(sb));
            }
        }
    }
}
