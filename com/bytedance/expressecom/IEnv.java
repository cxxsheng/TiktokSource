package com.bytedance.expressecom;

import com.bytedance.ruler.baseecom.interfaces.Func;
import com.bytedance.ruler.baseecom.interfaces.IExprContext;

/* loaded from: classes44.dex */
public interface IEnv {

    public static final class DefaultImpls {
        public static IExprContext getExprContext(IEnv iEnv) {
            return null;
        }
    }

    IExprContext getExprContext();

    Func getFunc(String str);

    Object getValue(String str);
}
