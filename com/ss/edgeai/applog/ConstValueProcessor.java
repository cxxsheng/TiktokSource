package com.ss.edgeai.applog;

import java.util.List;
import java.util.Map;

/* loaded from: classes47.dex */
public class ConstValueProcessor implements ValueProcessor {
    public final float value;

    public ConstValueProcessor(float f) {
        this.value = f;
    }

    @Override // com.ss.edgeai.applog.ValueProcessor
    public boolean process(Object obj, ParamRule paramRule, Map<String, Float> map, List<Result> list) {
        list.add(new Result(paramRule.inputName, this.value));
        return true;
    }
}
