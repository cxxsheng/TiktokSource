package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes18.dex */
public final class LiveMessage {

    @SerializedName("message")
    public String message;

    @SerializedName("prompts")
    public String prompt;

    public final String LIZ() {
        return this.message;
    }

    public final String LIZIZ() {
        return this.prompt;
    }
}
