package com.bytedance.ies.ugc.aweme.script.core.method.buildin;

import com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* loaded from: classes.dex */
public class MathScriptMethodModule extends AbsScriptMethodModule {
    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public String name() {
        return "Math";
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public void loadModule() {
        registerMethod("ceil", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.MathScriptMethodModule.1
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                if (list != null && list.size() == 1) {
                    Object obj = list.get(0);
                    if (obj instanceof Number) {
                        return Double.valueOf(Math.ceil(((Number) obj).doubleValue()));
                    }
                    throw new IllegalArgumentException("args must be number");
                }
                throw new IllegalArgumentException("args must be 1");
            }
        });
        registerMethod("floor", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.MathScriptMethodModule.2
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                if (list != null && list.size() == 1) {
                    Object obj = list.get(0);
                    if (obj instanceof Number) {
                        return Double.valueOf(Math.floor(((Number) obj).doubleValue()));
                    }
                    throw new IllegalArgumentException("args must be number");
                }
                throw new IllegalArgumentException("args must be 1");
            }
        });
        registerMethod("round", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.MathScriptMethodModule.3
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                if (list != null && list.size() == 1) {
                    Object obj = list.get(0);
                    if (obj instanceof Number) {
                        return Long.valueOf(Math.round(((Number) obj).doubleValue()));
                    }
                    throw new IllegalArgumentException("args must be number");
                }
                throw new IllegalArgumentException("args must be 1");
            }
        });
        registerMethod("random", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.MathScriptMethodModule.4
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                if (list != null && !list.isEmpty()) {
                    throw new IllegalArgumentException("args size must be 0");
                }
                return Double.valueOf(new Random().nextDouble());
            }
        });
        registerMethod("min", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.MathScriptMethodModule.5
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                Double dValueOf;
                if (list != null && !list.isEmpty()) {
                    double dDoubleValue = UserPublishActiveness.INVALID_VALUE;
                    Iterator<?> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (!(next instanceof Number)) {
                            dDoubleValue = Double.NaN;
                            break;
                        }
                        Number number = (Number) next;
                        if (number != null && (dValueOf = Double.valueOf(number.doubleValue())) != null && dValueOf.doubleValue() < dDoubleValue) {
                            dDoubleValue = dValueOf.doubleValue();
                        }
                    }
                    return Double.valueOf(dDoubleValue);
                }
                return Double.valueOf(Double.POSITIVE_INFINITY);
            }
        });
        registerMethod("max", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.MathScriptMethodModule.6
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                Double dValueOf;
                if (list != null && !list.isEmpty()) {
                    double dDoubleValue = Integer.MIN_VALUE;
                    Iterator<?> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (!(next instanceof Number)) {
                            dDoubleValue = Double.NaN;
                            break;
                        }
                        Number number = (Number) next;
                        if (number != null && (dValueOf = Double.valueOf(number.doubleValue())) != null && dValueOf.doubleValue() > dDoubleValue) {
                            dDoubleValue = dValueOf.doubleValue();
                        }
                    }
                    return Double.valueOf(dDoubleValue);
                }
                return Double.valueOf(Double.NEGATIVE_INFINITY);
            }
        });
    }
}
