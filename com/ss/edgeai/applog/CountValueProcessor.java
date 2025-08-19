package com.ss.edgeai.applog;

import java.util.List;
import java.util.Map;

/* loaded from: classes47.dex */
public class CountValueProcessor implements ValueProcessor {
    @Override // com.ss.edgeai.applog.ValueProcessor
    public boolean process(Object obj, ParamRule paramRule, Map<String, Float> map, List<Result> list) {
        Float fValueOf = map.get(paramRule.inputName);
        if (fValueOf == null) {
            fValueOf = Float.valueOf(0.0f);
        }
        list.add(new Result(paramRule.inputName, Float.valueOf(fValueOf.floatValue() + 1.0f).floatValue()));
        return true;
    }
}
