package com.bytedance.ruler.base.interfaces;

import com.bytedance.ruler.base.models.ExprException;
import java.util.List;

/* loaded from: classes.dex */
public abstract class Operator {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public abstract Object execute(List<? extends Object> list);

    public final int getArgsLength() {
        return this.LIZJ;
    }

    public final int getPriority() {
        return this.LIZIZ;
    }

    public final String getSymbol() {
        return this.LIZ;
    }

    public final String getParamsType(List<? extends Object> list) {
        if (list != null && !list.isEmpty()) {
            int i = this.LIZJ;
            boolean z = true;
            boolean z2 = true;
            boolean z3 = false;
            for (int i2 = 0; i2 < i; i2++) {
                Object obj = list.get(i2);
                if (!(obj instanceof Number)) {
                    z = false;
                }
                if (!(obj instanceof Boolean)) {
                    z2 = false;
                }
                if ((obj instanceof Float) || (obj instanceof Double)) {
                    z3 = true;
                }
            }
            if (z) {
                if (z3) {
                    return "param_type_double";
                }
                return "param_type_number";
            }
            if (z2) {
                return "param_type_boolean";
            }
            return "param_type_other";
        }
        return "param_type_other";
    }

    public final void validateParams(List<? extends Object> list, boolean z) throws ExprException {
        boolean z2;
        if (list != null && !list.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            int size = list.size();
            int i = this.LIZJ;
            if (size >= i) {
                if (z) {
                    for (int i2 = 0; i2 < i; i2++) {
                        if (list.get(i2) == null) {
                            throw new ExprException(101, "params error: param is null");
                        }
                    }
                    return;
                }
                return;
            }
            throw new ExprException(101, "params error: params.size() < operator.argsLength");
        }
        throw new ExprException(101, "params error: params isNullOrEmpty");
    }

    public Operator(String str, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
