package com.ss.android.ugc.aweme.im.service.model;

import X.C1717150ug2;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class MentionData implements Serializable {
    public static final C1717150ug2 Companion = new Object() { // from class: X.0ug2
    };
    public String conversationId;
    public String id;
    public String text;
    public int type;

    public final MentionData copy(String str, String str2, String str3, int i) {
        return new MentionData(str, str2, str3, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MentionData)) {
            return false;
        }
        MentionData mentionData = (MentionData) obj;
        return Intrinsics.areEqual(this.conversationId, mentionData.conversationId) && Intrinsics.areEqual(this.text, mentionData.text) && Intrinsics.areEqual(this.id, mentionData.id) && this.type == mentionData.type;
    }

    public int hashCode() {
        String str = this.conversationId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.id;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.type;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionData(conversationId=");
        sb.append(this.conversationId);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getId() {
        return this.id;
    }

    public final String getText() {
        return this.text;
    }

    public final int getType() {
        return this.type;
    }

    public MentionData() {
        this(null, null, null, 0);
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public MentionData(String str, String str2, String str3, int i) {
        this.conversationId = str;
        this.text = str2;
        this.id = str3;
        this.type = i;
    }
}
