package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class DiggAnimatorInfo {
    public final String lottiePath;

    private Object[] getObjects() {
        return new Object[]{this.lottiePath};
    }

    public final DiggAnimatorInfo copy(String lottiePath) {
        Intrinsics.checkNotNullParameter(lottiePath, "lottiePath");
        return new DiggAnimatorInfo(lottiePath);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DiggAnimatorInfo) {
            return CheckNpe.checkEqual(((DiggAnimatorInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DiggAnimatorInfo:%s", getObjects());
    }

    public final String getLottiePath() {
        return this.lottiePath;
    }

    public DiggAnimatorInfo(String lottiePath) {
        Intrinsics.checkNotNullParameter(lottiePath, "lottiePath");
        this.lottiePath = lottiePath;
    }
}
