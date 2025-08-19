package com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.calendar.model;

/* loaded from: classes40.dex */
public enum CalendarErrorCode {
    Failed(0),
    UnauthorizedInvocation(-1),
    UnregisteredMethod(-2),
    InvalidParameter(-3),
    InvalidResult(-5),
    UserRejected(2),
    UserDenied(6),
    Success(1),
    UnauthorizedAccess(-6),
    OperationCancelled(-7),
    OperationTimeout(-8),
    ArgumentError(100),
    NoAccount(1000),
    NotFound(-9),
    NotImplemented(-10),
    AlreadyExists(-11),
    Unknown(-1000);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    CalendarErrorCode(int i) {
        this.value = i;
    }
}
