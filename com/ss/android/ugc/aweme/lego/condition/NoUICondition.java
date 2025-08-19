package com.ss.android.ugc.aweme.lego.condition;

import com.ss.android.ugc.nimbleworker.condition.SimpleCondition;

/* loaded from: classes21.dex */
public final class NoUICondition extends SimpleCondition {
    public static final NoUICondition INSTANCE = new NoUICondition();

    public NoUICondition() {
        super(5, 0);
    }

    public final void updateOnce(int i) {
        if ((getState() & 2) == 0) {
            update(i);
        }
    }
}
