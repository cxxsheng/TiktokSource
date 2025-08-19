package com.bytedance.pitaya.api.feature.store;

import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PTYFeatureGroupQuery implements ReflectionCall {
    public final String groupName;
    public final List<PTYFeatureQuery> queries;

    private Object[] getObjects() {
        return new Object[]{this.groupName, this.queries};
    }

    public final PTYFeatureGroupQuery copy(String groupName, List<PTYFeatureQuery> queries) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(queries, "queries");
        return new PTYFeatureGroupQuery(groupName, queries);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PTYFeatureGroupQuery) {
            return CheckNpe.checkEqual(((PTYFeatureGroupQuery) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PTYFeatureGroupQuery:%s,%s", getObjects());
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final List<PTYFeatureQuery> getQueries() {
        return this.queries;
    }

    public PTYFeatureGroupQuery(String groupName, List<PTYFeatureQuery> queries) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(queries, "queries");
        this.groupName = groupName;
        this.queries = queries;
    }
}
