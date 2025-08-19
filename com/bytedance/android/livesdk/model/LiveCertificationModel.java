package com.bytedance.android.livesdk.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class LiveCertificationModel {

    @SerializedName("live_certification_setting_face_identify")
    public String LIZ = "zhima_app";

    @SerializedName("live_certification_setting_info_input")
    public String LIZIZ = "default";

    @SerializedName("live_certification_setting_show_artificial_entrance")
    public boolean LIZJ;

    @SerializedName("live_certification_setting_manual_use_ocr")
    public int LIZLLL;

    @SerializedName("live_certification_setting_use_reflection")
    public boolean LJ;

    public final boolean getArtificialEntrance() {
        return this.LIZJ;
    }

    public final String getInputInfo() {
        return this.LIZIZ;
    }

    public final int getLiveCertificationUseOcr() {
        return this.LIZLLL;
    }

    public final boolean getUseCertReflection() {
        return this.LJ;
    }
}
