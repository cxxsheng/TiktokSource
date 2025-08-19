package com.bytedance.timon.log.tracker;

import X.C1245500iPJ;
import com.bytedance.helios.statichook.api.ITraceTracker;
import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public class SingleThreadTraceTracker implements ITraceTracker {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(296));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(221));
    public C1245500iPJ LIZJ;

    public static final class TraceNode implements Serializable {
        public final int depth;
        public final TraceNode prev;
        public final int value;

        public final int getDepth() {
            return this.depth;
        }

        public final TraceNode getPrev() {
            return this.prev;
        }

        public final int getValue() {
            return this.value;
        }

        public final boolean overflow() {
            if (this.depth >= 10) {
                return true;
            }
            return false;
        }

        public final List<Integer> toList() {
            LinkedList linkedList = new LinkedList();
            for (TraceNode traceNode = this; traceNode != null; traceNode = traceNode.prev) {
                linkedList.addFirst(Integer.valueOf(traceNode.value));
            }
            return linkedList;
        }

        public TraceNode(int i, TraceNode traceNode, int i2) {
            this.value = i;
            this.prev = traceNode;
            this.depth = i2;
        }
    }

    @Override // com.bytedance.helios.statichook.api.ITraceTracker
    public List<Integer> getInvokeList() {
        List<Integer> list;
        TraceNode traceNode = (TraceNode) ((ThreadLocal) this.LIZ.getValue()).get();
        if (traceNode != null && (list = traceNode.toList()) != null) {
            return list;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void LIZ(TraceNode traceNode) {
        if (traceNode == null) {
            ((ThreadLocal) this.LIZ.getValue()).remove();
        } else {
            ((ThreadLocal) this.LIZ.getValue()).set(traceNode);
        }
    }

    @Override // com.bytedance.helios.statichook.api.ITraceTracker
    public void pop(int i) {
        TraceNode prev;
        int iIntValue;
        TraceNode prev2 = (TraceNode) ((ThreadLocal) this.LIZ.getValue()).get();
        if (prev2 != null) {
            if (prev2.overflow()) {
                Integer num = (Integer) ((ThreadLocal) this.LIZIZ.getValue()).get();
                if (num != null && (iIntValue = num.intValue()) > 0) {
                    ((ThreadLocal) this.LIZIZ.getValue()).set(Integer.valueOf(iIntValue - 1));
                    return;
                }
                if (prev2.getValue() != i) {
                    int value = prev2.getValue();
                    C1245500iPJ c1245500iPJ = this.LIZJ;
                    if (c1245500iPJ != null) {
                        c1245500iPJ.LIZ(value);
                    }
                }
                LIZ(prev2.getPrev());
                return;
            }
            if (prev2.getValue() != i) {
                while (prev2.getValue() != i) {
                    prev2 = prev2.getPrev();
                    if (prev2 == null) {
                        prev = null;
                        break;
                    }
                }
            }
            prev = prev2.getPrev();
        } else {
            prev = null;
            break;
        }
        LIZ(prev);
    }

    @Override // com.bytedance.helios.statichook.api.ITraceTracker
    public void push(int i) {
        TraceNode traceNode = (TraceNode) ((ThreadLocal) this.LIZ.getValue()).get();
        if (traceNode != null && traceNode.overflow()) {
            Integer num = (Integer) ((ThreadLocal) this.LIZIZ.getValue()).get();
            if (num == null) {
                ((ThreadLocal) this.LIZIZ.getValue()).set(1);
                return;
            } else {
                ((ThreadLocal) this.LIZIZ.getValue()).set(Integer.valueOf(num.intValue() + 1));
                return;
            }
        }
        int i2 = 0;
        if (traceNode != null) {
            i2 = traceNode.depth;
        }
        LIZ(new TraceNode(i, traceNode, i2 + 1));
    }
}
