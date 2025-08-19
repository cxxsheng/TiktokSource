package com.bytedance.contactsKit.service;

import com.bytedance.contactsKit.service.param.UploadContactsResponse;

/* loaded from: classes49.dex */
public final class UploadContactsApiServerException extends RuntimeException {
    public final int errorCode;
    public final String prompt;
    public final int statusCode;
    public final String statusMsg;

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getPrompt() {
        return this.prompt;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public UploadContactsApiServerException(UploadContactsResponse uploadContactsResponse) {
        this.statusCode = uploadContactsResponse.getStatus_code();
        this.statusMsg = uploadContactsResponse.getStatus_msg();
        this.prompt = uploadContactsResponse.getPrompts();
        this.errorCode = uploadContactsResponse.getError_code();
    }
}
