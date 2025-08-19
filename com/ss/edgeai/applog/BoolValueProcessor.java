package com.ss.edgeai.applog;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.List;
import java.util.Map;

/* loaded from: classes47.dex */
public class BoolValueProcessor implements ValueProcessor {
    @Override // com.ss.edgeai.applog.ValueProcessor
    public boolean process(Object obj, ParamRule paramRule, Map<String, Float> map, List<Result> list) {
        float f;
        if (!ProfileManager.VERSION.equals(obj) && !"true".equals(obj) && !Boolean.TRUE.equals(obj) && !new Integer(1).equals(obj)) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        list.add(new Result(paramRule.inputName, f));
        return true;
    }
}
