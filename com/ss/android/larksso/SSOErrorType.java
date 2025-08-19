package com.ss.android.larksso;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;

/* loaded from: classes3.dex */
public enum SSOErrorType {
    BAD_STATE(GeckoXAdapter.INVALID_BUCKET_ID),
    NO_VALID_CODE("-2"),
    CANCELLED("-3"),
    CAN_NOT_JUMP_TO_LARK("-4"),
    AUTH_FAILED("-5"),
    PARAMETER_ERROR("-6");

    public String a;

    SSOErrorType(String str) {
        this.a = str;
    }
}
