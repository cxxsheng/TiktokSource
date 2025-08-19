package com.ss.edgeai.applog;

import com.ss.edgeai.utils.EventParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes47.dex */
public class ApplogEventProcessor {
    public final Map<String, List<ParamRule>> paramsRules;

    public ApplogEventProcessor(Map<String, List<ParamRule>> map) {
        this.paramsRules = map;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.edgeai.applog.ApplogEventProcessor create(java.util.List<com.ss.edgeai.remote.Response.EventRule> r8) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.edgeai.applog.ApplogEventProcessor.create(java.util.List):com.ss.edgeai.applog.ApplogEventProcessor");
    }

    public List<Result> process(String str, EventParams eventParams, Map<String, Float> map) {
        String str2;
        ArrayList arrayList = new ArrayList();
        List<ParamRule> list = this.paramsRules.get(str);
        if (list == null) {
            return arrayList;
        }
        for (ParamRule paramRule : list) {
            Iterator<ItemFilter> it = paramRule.filters.iterator();
            while (true) {
                if (it.hasNext()) {
                    ItemFilter next = it.next();
                    String str3 = next.name;
                    if (str3 == null || (str2 = next.value) == null || !str2.equals(eventParams.optString(str3))) {
                        break;
                    }
                } else {
                    paramRule.valueProcessor.process(eventParams.opt(paramRule.paramName), paramRule, map, arrayList);
                    break;
                }
            }
        }
        return arrayList;
    }
}
