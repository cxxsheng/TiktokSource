package com.ss.android.ugc.aweme.services.external.poi.content;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CommentImageEvent {
    public final int action;
    public final String creationId;

    public final CommentImageEvent copy(String str, int i) {
        return new CommentImageEvent(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentImageEvent)) {
            return false;
        }
        CommentImageEvent commentImageEvent = (CommentImageEvent) obj;
        return Intrinsics.areEqual(this.creationId, commentImageEvent.creationId) && this.action == commentImageEvent.action;
    }

    public int hashCode() {
        String str = this.creationId;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.action;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentImageEvent(creationId=");
        sb.append(this.creationId);
        sb.append(", action=");
        sb.append(this.action);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAction() {
        return this.action;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public CommentImageEvent(String str, int i) {
        this.creationId = str;
        this.action = i;
    }
}
