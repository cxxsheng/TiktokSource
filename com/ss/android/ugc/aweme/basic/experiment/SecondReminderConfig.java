package com.ss.android.ugc.aweme.basic.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class SecondReminderConfig {

    @SerializedName("skip_check_first")
    public final boolean skipCheckFirst;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.skipCheckFirst)};
    }

    public final SecondReminderConfig copy(boolean z) {
        return new SecondReminderConfig(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SecondReminderConfig) {
            return CheckNpe.checkEqual(((SecondReminderConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SecondReminderConfig:%s", getObjects());
    }

    public final boolean getSkipCheckFirst() {
        return this.skipCheckFirst;
    }

    public SecondReminderConfig() {
        this(false);
    }

    public SecondReminderConfig(boolean z) {
        this.skipCheckFirst = z;
    }
}
