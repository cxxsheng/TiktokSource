package com.ss.android.ugc.aweme.lego.condition;

import com.ss.android.ugc.nimbleworker.Task;
import com.ss.android.ugc.nimbleworker.condition.SimpleCondition;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* loaded from: classes21.dex */
public final class BootFinishCondition extends SimpleCondition {
    public static final BootFinishCondition INSTANCE = new BootFinishCondition();

    @Deprecated(message = "No use.", replaceWith = @ReplaceWith(expression = "0", imports = {}))
    public final int getPriority(Task<?> task) {
        return 0;
    }

    public BootFinishCondition() {
        super(1, 0);
    }
}
