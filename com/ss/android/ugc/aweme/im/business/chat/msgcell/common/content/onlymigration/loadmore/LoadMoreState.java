package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.loadmore;

import X.C05I4;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class LoadMoreState extends C05I4 {
    public final boolean show;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.show)};
    }

    public final LoadMoreState copy(boolean z) {
        return new LoadMoreState(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LoadMoreState) {
            return CheckNpe.checkEqual(((LoadMoreState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LoadMoreState:%s", getObjects());
    }

    public final boolean getShow() {
        return this.show;
    }

    public LoadMoreState() {
        this(false);
    }

    public LoadMoreState(boolean z) {
        this.show = z;
    }
}
