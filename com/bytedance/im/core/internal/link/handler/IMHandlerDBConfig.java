package com.bytedance.im.core.internal.link.handler;

import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMHandlerDBConfig {
    public final DbAction LIZ;
    public final DbExePriority LIZIZ;
    public final DbType LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IMHandlerDBConfig) {
            return CheckNpe.checkEqual(((IMHandlerDBConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMHandlerDBConfig:%s,%s,%s", LIZ());
    }

    public IMHandlerDBConfig(DbAction dbAction, DbExePriority priority, DbType dbType) {
        Intrinsics.checkNotNullParameter(dbAction, "dbAction");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(dbType, "dbType");
        this.LIZ = dbAction;
        this.LIZIZ = priority;
        this.LIZJ = dbType;
    }
}
