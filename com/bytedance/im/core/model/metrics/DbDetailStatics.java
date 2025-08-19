package com.bytedance.im.core.model.metrics;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class DbDetailStatics {
    public final FixedSizeQueue<SqlDetail> LIZ;

    public DbDetailStatics() {
        this(new FixedSizeQueue(CameraPositionSearchWaitTime.DEFAULT), new FixedSizeQueue(CameraPositionSearchWaitTime.DEFAULT));
    }

    public DbDetailStatics(FixedSizeQueue<SqlDetail> submitSql, FixedSizeQueue<SqlDetail> executedSql) {
        Intrinsics.checkNotNullParameter(submitSql, "submitSql");
        Intrinsics.checkNotNullParameter(executedSql, "executedSql");
        this.LIZ = submitSql;
    }
}
