package com.ss.android.ugc.aweme.im.sdk.module.session;

import X.C1743800vN1;
import com.bytedance.im.core.model.Message;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class LastMessageProperty implements Serializable {
    public static final C1743800vN1 Companion = new Object() { // from class: X.0vN1
    };
    public final Long create_at;
    public final String idempotent_id;
    public final String key;
    public int mark_read;
    public final Message message;
    public final String message_id;
    public final String sender_sec_uid;
    public final String sender_uid;
    public final String value;

    public final Long getCreate_at() {
        return this.create_at;
    }

    public final String getIdempotent_id() {
        return this.idempotent_id;
    }

    public final String getKey() {
        return this.key;
    }

    public final int getMark_read() {
        return this.mark_read;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final String getMessage_id() {
        return this.message_id;
    }

    public final String getSender_sec_uid() {
        return this.sender_sec_uid;
    }

    public final String getSender_uid() {
        return this.sender_uid;
    }

    public final String getValue() {
        return this.value;
    }

    public final boolean getHasMarkRead() {
        if (this.mark_read > 0) {
            return true;
        }
        return false;
    }

    public final boolean getHasNetMarkRead() {
        if (this.mark_read > 1) {
            return true;
        }
        return false;
    }

    public final void setMark_read(int i) {
        this.mark_read = i;
    }

    public LastMessageProperty(String str, String str2, Long l, String str3, String str4, String str5, String str6, Message message, int i) {
        this.key = str;
        this.idempotent_id = str2;
        this.create_at = l;
        this.value = str3;
        this.sender_uid = str4;
        this.sender_sec_uid = str5;
        this.message_id = str6;
        this.message = message;
        this.mark_read = i;
    }
}
