package com.bytedance.expressecom.command;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes47.dex */
public enum Primitive {
    NULL(0),
    BOOL(1),
    INT(2),
    LONG(3),
    FLOAT(4),
    DOUBLE(5),
    CHAR(6),
    STRING(7),
    COLLECTION(8),
    UNSUPPORTED(UserPublishActiveness.INVALID_VALUE);

    public final int code;

    public final int getCode() {
        return this.code;
    }

    Primitive(int i) {
        this.code = i;
    }
}
