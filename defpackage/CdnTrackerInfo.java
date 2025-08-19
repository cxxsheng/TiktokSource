package defpackage;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CdnTrackerInfo {
    public final List<Condition> conditions;

    public final CdnTrackerInfo copy(List<Condition> list) {
        return new CdnTrackerInfo(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CdnTrackerInfo) && Intrinsics.areEqual(this.conditions, ((CdnTrackerInfo) obj).conditions);
    }

    public int hashCode() {
        List<Condition> list = this.conditions;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CdnTrackerInfo(conditions=");
        sb.append(this.conditions);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Condition> getConditions() {
        return this.conditions;
    }

    public CdnTrackerInfo() {
        this(new ArrayList());
    }

    public CdnTrackerInfo(List<Condition> list) {
        this.conditions = list;
    }

    public final Condition getConditionByKey(String strategyname) {
        Intrinsics.checkNotNullParameter(strategyname, "strategyname");
        List<Condition> list = this.conditions;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((Condition) next).getStrategyName(), strategyname)) {
                obj = next;
                break;
            }
        }
        return (Condition) obj;
    }
}
