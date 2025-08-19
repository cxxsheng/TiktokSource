package com.tt.miniapp.reader.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class NovelDataUpdateOption {
    public final int contentsStartIndex;
    public final int contentsTotalLength;
    public final int contentsUpdateLength;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.contentsTotalLength), Integer.valueOf(this.contentsStartIndex), Integer.valueOf(this.contentsUpdateLength)};
    }

    public final NovelDataUpdateOption copy(int i, int i2, int i3) {
        return new NovelDataUpdateOption(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NovelDataUpdateOption) {
            return CheckNpe.checkEqual(((NovelDataUpdateOption) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NovelDataUpdateOption:%s,%s,%s", getObjects());
    }

    public final int getContentsStartIndex() {
        return this.contentsStartIndex;
    }

    public final int getContentsTotalLength() {
        return this.contentsTotalLength;
    }

    public final int getContentsUpdateLength() {
        return this.contentsUpdateLength;
    }

    public NovelDataUpdateOption(int i, int i2, int i3) {
        this.contentsTotalLength = i;
        this.contentsStartIndex = i2;
        this.contentsUpdateLength = i3;
    }
}
