package com.bytedance.ies.ugc.aweme.classroom.course.video.note;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class NoteEditPageState implements Serializable {
    public final CharSequence inputText;
    public final boolean isKeyBoardOpen;
    public final boolean isPublic;
    public final boolean isSuccessCommit;
    public final DialogType showingDialog;
    public final long videoTimestamp;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.videoTimestamp), this.inputText, Boolean.valueOf(this.isPublic), Boolean.valueOf(this.isSuccessCommit), this.showingDialog, Boolean.valueOf(this.isKeyBoardOpen)};
    }

    public final NoteEditPageState copy(long j, CharSequence inputText, boolean z, boolean z2, DialogType showingDialog, boolean z3) {
        Intrinsics.checkNotNullParameter(inputText, "inputText");
        Intrinsics.checkNotNullParameter(showingDialog, "showingDialog");
        return new NoteEditPageState(j, inputText, z, z2, showingDialog, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NoteEditPageState) {
            return CheckNpe.checkEqual(((NoteEditPageState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NoteEditPageState:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final CharSequence getInputText() {
        return this.inputText;
    }

    public final DialogType getShowingDialog() {
        return this.showingDialog;
    }

    public final long getVideoTimestamp() {
        return this.videoTimestamp;
    }

    public final boolean isKeyBoardOpen() {
        return this.isKeyBoardOpen;
    }

    public final boolean isPublic() {
        return this.isPublic;
    }

    public final boolean isSuccessCommit() {
        return this.isSuccessCommit;
    }

    public NoteEditPageState() {
        this(0L, "", false, false, DialogType.NONE, false);
    }

    public NoteEditPageState(long j, CharSequence inputText, boolean z, boolean z2, DialogType showingDialog, boolean z3) {
        Intrinsics.checkNotNullParameter(inputText, "inputText");
        Intrinsics.checkNotNullParameter(showingDialog, "showingDialog");
        this.videoTimestamp = j;
        this.inputText = inputText;
        this.isPublic = z;
        this.isSuccessCommit = z2;
        this.showingDialog = showingDialog;
        this.isKeyBoardOpen = z3;
    }
}
