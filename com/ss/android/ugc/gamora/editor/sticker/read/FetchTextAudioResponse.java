package com.ss.android.ugc.gamora.editor.sticker.read;

import com.ss.android.ugc.effectmanager.common.model.BaseNetResponse;

/* loaded from: classes32.dex */
public final class FetchTextAudioResponse extends BaseNetResponse {
    public final TextAudioData data;
    public TextAudioExtra extra;
    public String status_msg;

    public final TextAudioData getData() {
        return this.data;
    }

    public final TextAudioExtra getExtra() {
        return this.extra;
    }

    public final String getStatus_msg() {
        return this.status_msg;
    }

    public final void setExtra(TextAudioExtra textAudioExtra) {
        this.extra = textAudioExtra;
    }

    public final void setStatus_msg(String str) {
        this.status_msg = str;
    }
}
