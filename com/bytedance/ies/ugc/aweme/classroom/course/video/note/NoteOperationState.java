package com.bytedance.ies.ugc.aweme.classroom.course.video.note;

import X.InterfaceC373960Eed;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class NoteOperationState implements InterfaceC373960Eed, Serializable {
    public final CloseNotePage closeNotePage;
    public final OpenNotePage openNotePage;

    public final NoteOperationState copy(OpenNotePage openNotePage, CloseNotePage closeNotePage) {
        return new NoteOperationState(openNotePage, closeNotePage);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NoteOperationState)) {
            return false;
        }
        NoteOperationState noteOperationState = (NoteOperationState) obj;
        return Intrinsics.areEqual(this.openNotePage, noteOperationState.openNotePage) && Intrinsics.areEqual(this.closeNotePage, noteOperationState.closeNotePage);
    }

    public int hashCode() {
        OpenNotePage openNotePage = this.openNotePage;
        int iHashCode = (openNotePage == null ? 0 : openNotePage.hashCode()) * 31;
        CloseNotePage closeNotePage = this.closeNotePage;
        return iHashCode + (closeNotePage != null ? closeNotePage.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoteOperationState(openNotePage=");
        sb.append(this.openNotePage);
        sb.append(", closeNotePage=");
        sb.append(this.closeNotePage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CloseNotePage getCloseNotePage() {
        return this.closeNotePage;
    }

    public final OpenNotePage getOpenNotePage() {
        return this.openNotePage;
    }

    public NoteOperationState() {
        this(null, null);
    }

    public NoteOperationState(OpenNotePage openNotePage, CloseNotePage closeNotePage) {
        this.openNotePage = openNotePage;
        this.closeNotePage = closeNotePage;
    }
}
