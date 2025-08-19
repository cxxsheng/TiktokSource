package com.ss.android.ugc.nimbleworker.condition;

import com.ss.android.ugc.nimbleworker.Condition;
import java.util.Set;

/* loaded from: classes21.dex */
public class SimpleCondition extends Condition {
    @Override // com.ss.android.ugc.nimbleworker.Condition
    public int onSelfUpdate(int i) {
        setState(i);
        return i;
    }

    @Override // com.ss.android.ugc.nimbleworker.Condition
    public boolean onSelfCollect(Set<Integer> set) {
        if (needReschedule()) {
            set.add(Integer.valueOf(getId()));
            return true;
        }
        return false;
    }

    public SimpleCondition(int i, int i2) {
        super(i, i2);
    }
}
