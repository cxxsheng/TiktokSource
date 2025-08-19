package com.bytedance.liko.memoryexplorer.analyse.trace;

import com.bytedance.liko.memoryexplorer.util.CollectionsUtil;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* loaded from: classes49.dex */
public final class LeakTrace implements Serializable {
    public static final long serialVersionUID = -4388262227887058047L;
    public final List<LeakTraceElement> elements;

    public boolean isEmpty() {
        return CollectionsUtil.isEmpty(this.elements);
    }

    public String toString() {
        return format(false);
    }

    public LeakTraceElement getDominateElement() {
        List<LeakTraceElement> list = this.elements;
        if (list != null && list.size() > 1) {
            return this.elements.get(r1.size() - 2);
        }
        return null;
    }

    public LeakTraceElement getLeakedElement() {
        List<LeakTraceElement> list = this.elements;
        if (list != null && list.size() > 0) {
            return this.elements.get(r1.size() - 1);
        }
        return null;
    }

    public LeakTrace(List<LeakTraceElement> list) {
        this.elements = Collections.unmodifiableList(list);
    }

    public String format(boolean z) {
        StringBuilder sb = new StringBuilder();
        LeakTraceElement leakedElement = getLeakedElement();
        if (leakedElement != null) {
            sb.append(leakedElement.className);
            sb.append("\n");
        }
        int iMin = Math.min(30, this.elements.size() - 1) - 1;
        for (int i = iMin; i >= 0; i--) {
            LeakTraceElement leakTraceElement = this.elements.get(i);
            if (z) {
                for (int i2 = 0; i2 <= iMin - i; i2++) {
                    sb.append("   ");
                }
            }
            sb.append(leakTraceElement.format(true, false));
            if (i == 0) {
                break;
            }
            sb.append("\n");
        }
        if (!z) {
            sb.append("\n");
        }
        return sb.toString();
    }
}
