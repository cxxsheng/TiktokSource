package com.ss.android.ugc.aweme.minigame_api.merge.settings;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes26.dex */
public final class CommonInteractiveAbConfig {

    @SerializedName("predefine_ab_open")
    public final Boolean predefineAbOpen;

    public Class getGsonSetClass() {
        return CommonInteractiveAbConfig.class;
    }

    public void setGsonField(String str, Object obj) {
        if (str.equals("predefine_ab_open")) {
            this.predefineAbOpen = C02TQ.LIZIZ(obj);
        }
    }

    public final Boolean getPredefineAbOpen() {
        return this.predefineAbOpen;
    }
}
