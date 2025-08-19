package com.ss.android.ugc.aweme.compliance_protection_common_api.common;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes22.dex */
public final class OptWindowConfigs implements Serializable {

    @SerializedName("configs")
    public final List<OptContentStruct> configs;

    @SerializedName("enter_text")
    public final String enterText = "";

    @SerializedName("exit_text")
    public final String exitText = "";

    @SerializedName("btn_type")
    public final int btnType = 1;

    public final int getBtnType() {
        return this.btnType;
    }

    public final List<OptContentStruct> getConfigs() {
        return this.configs;
    }

    public final String getEnterText() {
        return this.enterText;
    }

    public final String getExitText() {
        return this.exitText;
    }
}
