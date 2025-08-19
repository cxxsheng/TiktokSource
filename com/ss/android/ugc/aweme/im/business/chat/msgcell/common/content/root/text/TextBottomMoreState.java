package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TextBottomMoreState extends C05I4 {
    public final Message msg;
    public final String schema;
    public final boolean show;
    public final String text;
    public final int type;

    public final TextBottomMoreState copy(boolean z, int i, Message message, String text, String schema) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(schema, "schema");
        return new TextBottomMoreState(z, i, message, text, schema);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextBottomMoreState)) {
            return false;
        }
        TextBottomMoreState textBottomMoreState = (TextBottomMoreState) obj;
        return this.show == textBottomMoreState.show && this.type == textBottomMoreState.type && Intrinsics.areEqual(this.msg, textBottomMoreState.msg) && Intrinsics.areEqual(this.text, textBottomMoreState.text) && Intrinsics.areEqual(this.schema, textBottomMoreState.schema);
    }

    public int hashCode() {
        int i = (((this.show ? 1231 : 1237) * 31) + this.type) * 31;
        Message message = this.msg;
        return ((((i + (message == null ? 0 : message.hashCode())) * 31) + this.text.hashCode()) * 31) + this.schema.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextBottomMoreState(show=");
        sb.append(this.show);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final String getText() {
        return this.text;
    }

    public final int getType() {
        return this.type;
    }

    public TextBottomMoreState() {
        this(false, 0, null, "", "");
    }

    public TextBottomMoreState(boolean z, int i, Message message, String text, String schema) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.show = z;
        this.type = i;
        this.msg = message;
        this.text = text;
        this.schema = schema;
    }
}
