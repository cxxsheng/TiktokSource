package com.bytedance.timonbase;

import X.C779402uL;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import java.util.Stack;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;

/* loaded from: classes14.dex */
public final class TimonTokenStack {
    public static final TimonTokenStack INSTANCE = new TimonTokenStack();
    public static final ThreadLocal<Stack<C779402uL>> threadLocal = new ThreadLocal<>();

    public final C779402uL currentToken() {
        Stack<C779402uL> stack = threadLocal.get();
        if (stack == null || stack.empty()) {
            return null;
        }
        return stack.peek();
    }

    @JvmStatic
    public static final void push(String str) {
        push(str, MapsKt__MapsKt.emptyMap());
    }

    @JvmStatic
    public static final void pop(String str) {
        Stack<C779402uL> stack = threadLocal.get();
        if (stack != null) {
            stack.pop();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void push(final String str, final Map<String, String> map) {
        ThreadLocal<Stack<C779402uL>> threadLocal2 = threadLocal;
        Object stack = threadLocal2.get();
        if (stack == null) {
            stack = new Stack();
            threadLocal2.set(stack);
        }
        ((Stack) stack).push(new Object(str, map) { // from class: X.02uL
            public final String LIZ;
            public final Map<String, String> LIZIZ;

            public final Object[] LIZ() {
                return new Object[]{this.LIZ, this.LIZIZ};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C779402uL) {
                    return CheckNpe.checkEqual(((C779402uL) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("TimonTokenStack$TokenItem:%s,%s", LIZ());
            }

            {
                this.LIZ = str;
                this.LIZIZ = map;
            }
        });
    }
}
