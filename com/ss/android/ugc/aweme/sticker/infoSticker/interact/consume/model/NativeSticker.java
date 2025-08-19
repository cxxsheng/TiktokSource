package com.ss.android.ugc.aweme.sticker.infoSticker.interact.consume.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class NativeSticker {

    @SerializedName("is_Native")
    public final boolean is_Native;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.is_Native)};
    }

    public final NativeSticker copy(boolean z) {
        return new NativeSticker(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NativeSticker) {
            return CheckNpe.checkEqual(((NativeSticker) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NativeSticker:%s", getObjects());
    }

    public final boolean is_Native() {
        return this.is_Native;
    }

    public NativeSticker(boolean z) {
        this.is_Native = z;
    }
}
