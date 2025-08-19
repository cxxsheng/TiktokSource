package com.ss.android.ugc.aweme.music.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes51.dex */
public final class FoldMediaLoadOption {

    @SerializedName("count")
    public final int count;

    @SerializedName("cursor")
    public final int cursor;

    @SerializedName("load_type")
    public final int loadType;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.loadType), Integer.valueOf(this.cursor), Integer.valueOf(this.count)};
    }

    public final FoldMediaLoadOption copy(int i, int i2, int i3) {
        return new FoldMediaLoadOption(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FoldMediaLoadOption) {
            return CheckNpe.checkEqual(((FoldMediaLoadOption) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FoldMediaLoadOption:%s,%s,%s", getObjects());
    }

    public final int getCount() {
        return this.count;
    }

    public final int getCursor() {
        return this.cursor;
    }

    public final int getLoadType() {
        return this.loadType;
    }

    public FoldMediaLoadOption() {
        this(1, 0, 10);
    }

    public FoldMediaLoadOption(int i, int i2, int i3) {
        this.loadType = i;
        this.cursor = i2;
        this.count = i3;
    }
}
