package com.ss.edgeai.applog;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;

/* loaded from: classes47.dex */
public class FloatValueProcessor implements ValueProcessor {
    @Override // com.ss.edgeai.applog.ValueProcessor
    public boolean process(Object obj, ParamRule paramRule, Map<String, Float> map, List<Result> list) throws NumberFormatException {
        float fFloatValue;
        if (obj == null) {
            return false;
        }
        if (obj instanceof String) {
            try {
                fFloatValue = Float.parseFloat((String) obj);
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.s.edg.app1.FloatValueProcessor", "pr", "java/lang/RuntimeException", ProfileManager.VERSION);
                return false;
            }
        } else if (obj instanceof Double) {
            fFloatValue = ((Double) obj).floatValue();
        } else {
            if (!(obj instanceof Float)) {
                return false;
            }
            fFloatValue = ((Float) obj).floatValue();
        }
        list.add(new Result(paramRule.inputName, fFloatValue));
        return true;
    }
}
