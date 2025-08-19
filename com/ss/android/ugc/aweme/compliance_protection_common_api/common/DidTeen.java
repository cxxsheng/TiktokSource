package com.ss.android.ugc.aweme.compliance_protection_common_api.common;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class DidTeen implements Serializable {

    @SerializedName("has_passport")
    public final boolean hasPassport;

    @SerializedName("state")
    public final int state;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.state), Boolean.valueOf(this.hasPassport)};
    }

    public final DidTeen copy(int i, boolean z) {
        return new DidTeen(i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DidTeen) {
            return CheckNpe.checkEqual(((DidTeen) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DidTeen:%s,%s", getObjects());
    }

    public final boolean getHasPassport() {
        return this.hasPassport;
    }

    public final int getState() {
        return this.state;
    }

    public DidTeen() {
        this(0, false);
    }

    public final boolean isTeenage() {
        AppContextManager.INSTANCE.getApplicationContext();
        if (this.state == 1) {
            return true;
        }
        return false;
    }

    public DidTeen(int i, boolean z) {
        this.state = i;
        this.hasPassport = z;
    }
}
