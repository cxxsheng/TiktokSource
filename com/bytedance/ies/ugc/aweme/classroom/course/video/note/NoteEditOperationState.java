package com.bytedance.ies.ugc.aweme.classroom.course.video.note;

import X.InterfaceC373960Eed;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class NoteEditOperationState implements InterfaceC373960Eed, Serializable {
    public final Unit captureVideoShot;
    public final Unit clearNoteContent;
    public final Unit editContainerScrollToTop;

    public final NoteEditOperationState copy(Unit unit, Unit unit2, Unit unit3) {
        return new NoteEditOperationState(unit, unit2, unit3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NoteEditOperationState)) {
            return false;
        }
        NoteEditOperationState noteEditOperationState = (NoteEditOperationState) obj;
        return Intrinsics.areEqual(this.captureVideoShot, noteEditOperationState.captureVideoShot) && Intrinsics.areEqual(this.clearNoteContent, noteEditOperationState.clearNoteContent) && Intrinsics.areEqual(this.editContainerScrollToTop, noteEditOperationState.editContainerScrollToTop);
    }

    public int hashCode() {
        Unit unit = this.captureVideoShot;
        int iHashCode = (unit == null ? 0 : unit.hashCode()) * 31;
        Unit unit2 = this.clearNoteContent;
        int iHashCode2 = (iHashCode + (unit2 == null ? 0 : unit2.hashCode())) * 31;
        Unit unit3 = this.editContainerScrollToTop;
        return iHashCode2 + (unit3 != null ? unit3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoteEditOperationState(captureVideoShot=");
        sb.append(this.captureVideoShot);
        sb.append(", clearNoteContent=");
        sb.append(this.clearNoteContent);
        sb.append(", editContainerScrollToTop=");
        sb.append(this.editContainerScrollToTop);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Unit getCaptureVideoShot() {
        return this.captureVideoShot;
    }

    public final Unit getClearNoteContent() {
        return this.clearNoteContent;
    }

    public final Unit getEditContainerScrollToTop() {
        return this.editContainerScrollToTop;
    }

    public NoteEditOperationState() {
        this(null, null, null);
    }

    public NoteEditOperationState(Unit unit, Unit unit2, Unit unit3) {
        this.captureVideoShot = unit;
        this.clearNoteContent = unit2;
        this.editContainerScrollToTop = unit3;
    }
}
