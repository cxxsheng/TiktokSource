package com.ss.android.ugc.aweme.homepage.api.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes53.dex */
public final class ActiveHighFollowResultSettings {

    @SerializedName("need_guide")
    public boolean needGuide;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.needGuide)};
    }

    public final ActiveHighFollowResultSettings copy(boolean z) {
        return new ActiveHighFollowResultSettings(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ActiveHighFollowResultSettings) {
            return CheckNpe.checkEqual(((ActiveHighFollowResultSettings) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ActiveHighFollowResultSettings:%s", getObjects());
    }

    public final boolean getNeedGuide() {
        return this.needGuide;
    }

    public ActiveHighFollowResultSettings() {
        this(false);
    }

    public final void setNeedGuide(boolean z) {
        this.needGuide = z;
    }

    public ActiveHighFollowResultSettings(boolean z) {
        this.needGuide = z;
    }
}
