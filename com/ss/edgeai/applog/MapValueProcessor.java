package com.ss.edgeai.applog;

import java.util.List;
import java.util.Map;

/* loaded from: classes47.dex */
public class MapValueProcessor implements ValueProcessor {
    public List<String> keys;
    public List<Float> values;

    public MapValueProcessor(List<String> list, List<Float> list2) {
        this.keys = list;
        this.values = list2;
    }

    @Override // com.ss.edgeai.applog.ValueProcessor
    public boolean process(Object obj, ParamRule paramRule, Map<String, Float> map, List<Result> list) {
        int iIndexOf;
        if (obj == null || (iIndexOf = this.keys.indexOf(obj.toString())) < 0) {
            return false;
        }
        list.add(new Result(paramRule.inputName, this.values.get(iIndexOf).floatValue()));
        return true;
    }
}
