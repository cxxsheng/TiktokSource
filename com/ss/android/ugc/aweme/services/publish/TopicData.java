package com.ss.android.ugc.aweme.services.publish;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class TopicData {
    public final String name;

    private Object[] getObjects() {
        return new Object[]{this.name};
    }

    public final TopicData copy(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new TopicData(name);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TopicData) {
            return CheckNpe.checkEqual(((TopicData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TopicData:%s", getObjects());
    }

    public final String getName() {
        return this.name;
    }

    public TopicData(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
    }
}
