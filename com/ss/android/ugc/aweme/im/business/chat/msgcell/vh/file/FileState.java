package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.file;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FileState extends C05I4 {
    public final FileContent content;
    public final Message message;

    public final FileState copy(FileContent fileContent, Message message) {
        return new FileState(fileContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FileState)) {
            return false;
        }
        FileState fileState = (FileState) obj;
        return Intrinsics.areEqual(this.content, fileState.content) && Intrinsics.areEqual(this.message, fileState.message);
    }

    public int hashCode() {
        FileContent fileContent = this.content;
        int iHashCode = (fileContent == null ? 0 : fileContent.hashCode()) * 31;
        Message message = this.message;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FileState(content=");
        sb.append(this.content);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FileContent getContent() {
        return this.content;
    }

    public final Message getMessage() {
        return this.message;
    }

    public FileState() {
        this(null, null);
    }

    public FileState(FileContent fileContent, Message message) {
        this.content = fileContent;
        this.message = message;
    }
}
