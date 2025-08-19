package com.ss.android.ugc.aweme.lego.business.dynamic;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.scheduler.session.BaseSessionStrategy;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategyType;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SessionStrategyImpl extends BaseSessionStrategy {
    public final Lazy items$delegate;
    public final String itemsSuffix;
    public final String key;
    public final Keva repo;
    public final Lazy type$delegate;
    public final String typeSuffix;

    @Override // com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategy
    public boolean enable(long j) {
        return true;
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategy
    public SessionStrategyType type() {
        return getType();
    }

    private final List<SessionStrategyItemImpl> getItems() {
        return (List) this.items$delegate.getValue();
    }

    private final SessionStrategyType getType() {
        return (SessionStrategyType) this.type$delegate.getValue();
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategy
    public ResourceType resourceType(long j) {
        SessionStrategyItemImpl sessionStrategyItemImplItem = item(j);
        if (sessionStrategyItemImplItem != null) {
            return sessionStrategyItemImplItem.getResourceType();
        }
        return null;
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategy
    public ScheduleType scheduleType(long j) {
        SessionStrategyItemImpl sessionStrategyItemImplItem = item(j);
        if (sessionStrategyItemImplItem != null) {
            return sessionStrategyItemImplItem.getScheduleType();
        }
        return null;
    }

    private final SessionStrategyItemImpl item(long j) {
        int size = getItems().size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = ((size - i) / 2) + i;
            SessionStrategyItemImpl sessionStrategyItemImpl = getItems().get(i2);
            if (j < sessionStrategyItemImpl.getMinLevel()) {
                size = i2 - 1;
            } else if (j > sessionStrategyItemImpl.getMaxLevel()) {
                i = i2 + 1;
            } else {
                return sessionStrategyItemImpl;
            }
        }
        return null;
    }

    public SessionStrategyImpl(String key, Keva repo, String typeSuffix, String itemsSuffix) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(typeSuffix, "typeSuffix");
        Intrinsics.checkNotNullParameter(itemsSuffix, "itemsSuffix");
        this.key = key;
        this.repo = repo;
        this.typeSuffix = typeSuffix;
        this.itemsSuffix = itemsSuffix;
        this.type$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 172));
        this.items$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 171));
    }
}
