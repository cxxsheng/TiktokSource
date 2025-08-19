package com.bytedance.express.command;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes.dex */
public enum CommandType {
    ValueCommand(0),
    IdentifierCommand(1),
    FunctionCommand(2),
    OperateCommand(3),
    Unsupported(UserPublishActiveness.INVALID_VALUE);

    public final int code;

    public final int getCode() {
        return this.code;
    }

    CommandType(int i) {
        this.code = i;
    }
}
