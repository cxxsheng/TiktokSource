package com.ss.android.ugc.aweme.lego.business.dynamic;

import com.ss.android.ugc.aweme.lego.condition.BaseDynamicCondition;
import com.ss.android.ugc.nimbleworker.condition.DynamicCondition;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;
import com.ss.android.ugc.nimbleworker.scheduler.DynamicConditionInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DynamicConditionInfoImpl implements DynamicConditionInfo, CacheWrapper.DynamicConditionProvider {
    public final Lazy condition$delegate;
    public final String name;

    @Override // com.ss.android.ugc.nimbleworker.scheduler.DynamicConditionInfo
    public DynamicCondition condition() {
        BaseDynamicCondition condition = getCondition();
        if (condition != null) {
            return new BaseDynamicCondition(condition);
        }
        return null;
    }

    private final BaseDynamicCondition getCondition() {
        return (BaseDynamicCondition) this.condition$delegate.getValue();
    }

    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper.DynamicConditionProvider
    public DynamicCondition getCondition(String str) {
        BaseDynamicCondition condition = getCondition();
        if (condition != null) {
            return new BaseDynamicCondition(condition);
        }
        return null;
    }

    public DynamicConditionInfoImpl(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.condition$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 162));
    }
}
