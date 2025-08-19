package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HangoutPitayaSequenceConfigData {
    public final boolean enable;
    public final String name;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), this.name};
    }

    public final HangoutPitayaSequenceConfigData copy(boolean z, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new HangoutPitayaSequenceConfigData(z, name);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HangoutPitayaSequenceConfigData) {
            return CheckNpe.checkEqual(((HangoutPitayaSequenceConfigData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("HangoutPitayaSequenceConfigData:%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final String getName() {
        return this.name;
    }

    public HangoutPitayaSequenceConfigData() {
        this(false, "rec_after_search");
    }

    public HangoutPitayaSequenceConfigData(boolean z, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.enable = z;
        this.name = name;
    }
}
