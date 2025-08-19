package com.ss.android.ugc.aweme.lego.business.live;

import com.ss.android.ugc.nimbleworker.condition.SimpleCondition;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes21.dex */
public final class LiveAdvancedInitCondition extends SimpleCondition {
    public static final LiveAdvancedInitCondition INSTANCE = new LiveAdvancedInitCondition();
    public static final AtomicBoolean active = new AtomicBoolean(false);

    public LiveAdvancedInitCondition() {
        super(999, 0);
    }

    public final void active() {
        if (active.compareAndSet(false, true)) {
            update(1);
        }
    }
}
