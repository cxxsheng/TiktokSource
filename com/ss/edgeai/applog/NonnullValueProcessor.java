package com.ss.edgeai.applog;

import java.util.List;
import java.util.Map;

/* loaded from: classes47.dex */
public class NonnullValueProcessor implements ValueProcessor {
    @Override // com.ss.edgeai.applog.ValueProcessor
    public boolean process(Object obj, ParamRule paramRule, Map<String, Float> map, List<Result> list) {
        float f;
        if (obj != null && !"".equals(obj)) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        list.add(new Result(paramRule.inputName, f));
        return true;
    }
}
