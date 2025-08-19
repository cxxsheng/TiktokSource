package com.ss.android.ugc.aweme.services.social.closefriends;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class AutoShootEnableState {
    public final boolean enable;
    public final boolean takePhoto;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Boolean.valueOf(this.takePhoto)};
    }

    public final AutoShootEnableState copy(boolean z, boolean z2) {
        return new AutoShootEnableState(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AutoShootEnableState) {
            return CheckNpe.checkEqual(((AutoShootEnableState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AutoShootEnableState:%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getTakePhoto() {
        return this.takePhoto;
    }

    public AutoShootEnableState() {
        this(false, false);
    }

    public AutoShootEnableState(boolean z, boolean z2) {
        this.enable = z;
        this.takePhoto = z2;
        if (z && z2) {
            "enable & takePhoto can't be TRUE at the same time".toString();
            throw new IllegalArgumentException("enable & takePhoto can't be TRUE at the same time");
        }
    }
}
