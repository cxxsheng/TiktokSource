package com.bytedance.lynx.service.security;

import X.C1524710pfe;

/* loaded from: classes26.dex */
public enum LynxSecurityErrorCode {
    LynxSecurityErrorCodeOk(0),
    LynxSecurityErrorCodeUnSigned(1),
    LynxSecurityErrorCodeErrorSign(2),
    LynxSecurityErrorCodeReadBlockFailed(3),
    LynxSecurityErrorCodePKNotFound(4);

    public static final C1524710pfe Companion = new Object() { // from class: X.0pfe
    };
    public final int code;

    public final int getCode() {
        return this.code;
    }

    LynxSecurityErrorCode(int i) {
        this.code = i;
    }
}
