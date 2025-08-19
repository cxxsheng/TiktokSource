package com.ss.android.ugc.aweme.degrade.experiment;

import X.C1234650i7o;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes21.dex */
public final class LiveDegradeConfig {
    public static final C1234650i7o Companion = new Object() { // from class: X.0i7o
    };

    @SerializedName("live_degrade_list")
    public String[] liveDegradeList = new String[0];

    public final String[] getLiveDegradeList() {
        return this.liveDegradeList;
    }

    public final void setLiveDegradeList(String[] strArr) {
        this.liveDegradeList = strArr;
    }
}
