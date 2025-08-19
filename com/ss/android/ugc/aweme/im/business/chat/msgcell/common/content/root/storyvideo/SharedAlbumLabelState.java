package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo;

import X.C05I4;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class SharedAlbumLabelState extends C05I4 {
    public final boolean show;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.show)};
    }

    public final SharedAlbumLabelState copy(boolean z) {
        return new SharedAlbumLabelState(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SharedAlbumLabelState) {
            return CheckNpe.checkEqual(((SharedAlbumLabelState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SharedAlbumLabelState:%s", getObjects());
    }

    public final boolean getShow() {
        return this.show;
    }

    public SharedAlbumLabelState() {
        this(false);
    }

    public SharedAlbumLabelState(boolean z) {
        this.show = z;
    }
}
