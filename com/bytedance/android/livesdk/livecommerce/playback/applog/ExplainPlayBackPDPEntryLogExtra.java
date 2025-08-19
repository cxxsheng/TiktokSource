package com.bytedance.android.livesdk.livecommerce.playback.applog;

import X.C620660OFx;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ExplainPlayBackPDPEntryLogExtra implements Serializable {
    public static final C620660OFx Companion = new Object() { // from class: X.0OFx
    };
    public static final long serialVersionUID = 1;
    public String entranceForm;
    public String isFloat;

    public final String getEntranceForm() {
        return this.entranceForm;
    }

    public final String isFloat() {
        return this.isFloat;
    }

    public ExplainPlayBackPDPEntryLogExtra() {
        this(null, null);
    }

    public final void setEntranceForm(String str) {
        this.entranceForm = str;
    }

    public final void setFloat(String str) {
        this.isFloat = str;
    }

    public ExplainPlayBackPDPEntryLogExtra(String str, String str2) {
        this.isFloat = str;
        this.entranceForm = str2;
    }
}
