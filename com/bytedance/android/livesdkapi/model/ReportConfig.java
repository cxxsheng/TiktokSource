package com.bytedance.android.livesdkapi.model;

import X.C077C;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes34.dex */
public class ReportConfig {

    @SerializedName("enable_more")
    public boolean enableMore = true;

    @SerializedName("long_press")
    public List<String> longPressShowList;

    @SerializedName("personal_card")
    public C077C personalCardConfig;

    public ReportConfig() {
        C077C c077c = new C077C();
        this.personalCardConfig = c077c;
        c077c.LIZ = true;
        c077c.LJ = false;
        c077c.LJFF = false;
        this.longPressShowList = Arrays.asList("dislike", "follow", "pk_feedback", "report", "clear_screen", "message", "screen_record", "live_optimise");
    }
}
