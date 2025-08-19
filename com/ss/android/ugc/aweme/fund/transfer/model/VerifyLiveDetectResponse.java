package com.ss.android.ugc.aweme.fund.transfer.model;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class VerifyLiveDetectResponse implements Serializable {
    public String code;
    public String face_content;
    public String face_recognition_type;
    public String msg;
    public String name_mask;
    public String ret_status;
    public String status;
    public String token;

    public VerifyLiveDetectResponse() {
        this("", "", "", "", "", "", "", "");
    }

    public final boolean isNeedRetry() {
        return Intrinsics.areEqual("MP060005", this.code);
    }

    public final boolean isVerifySuccess() {
        return Intrinsics.areEqual("MP000000", this.code);
    }

    public final boolean isResponseOK() {
        if (!Intrinsics.areEqual("MP000000", this.code) && !Intrinsics.areEqual("CD000000", this.code)) {
            return false;
        }
        return true;
    }

    public VerifyLiveDetectResponse(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.status = str;
        this.code = str2;
        this.msg = str3;
        this.token = str4;
        this.ret_status = str5;
        this.face_content = str6;
        this.face_recognition_type = str7;
        this.name_mask = str8;
    }
}
