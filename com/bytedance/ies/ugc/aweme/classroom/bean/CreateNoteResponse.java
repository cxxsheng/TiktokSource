package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CreateNoteResponse implements Serializable {

    @SerializedName("note_id")
    public final String noteId;

    public final CreateNoteResponse copy(String str) {
        return new CreateNoteResponse(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CreateNoteResponse) && Intrinsics.areEqual(this.noteId, ((CreateNoteResponse) obj).noteId);
    }

    public int hashCode() {
        String str = this.noteId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreateNoteResponse(noteId=");
        sb.append(this.noteId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getNoteId() {
        return this.noteId;
    }

    public CreateNoteResponse() {
        this(null);
    }

    public CreateNoteResponse(String str) {
        this.noteId = str;
    }
}
