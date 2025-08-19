package com.bytedance.android.livesdk.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class UserInfoSubTitleAnimEvent {
    public final String LIZ;
    public final int LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UserInfoSubTitleAnimEvent) {
            return CheckNpe.checkEqual(((UserInfoSubTitleAnimEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UserInfoSubTitleAnimEvent:%s,%s,%s", LIZ());
    }

    public final int getColor() {
        return this.LIZIZ;
    }

    public final String getContent() {
        return this.LIZ;
    }

    public final long getDurationInMs() {
        return this.LIZJ;
    }

    public UserInfoSubTitleAnimEvent(String content, int i, long j) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = content;
        this.LIZIZ = i;
        this.LIZJ = j;
    }
}
