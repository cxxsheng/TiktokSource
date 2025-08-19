package com.bytedance.android.livesdk.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes35.dex */
public class NetworkApmSetting {

    @SerializedName("enable_all")
    public boolean LIZ;

    @SerializedName("interval")
    public long LIZIZ = 30000;

    @SerializedName("strategy")
    public int LIZJ = 1;

    @SerializedName("max_network_log")
    public int LIZLLL = LivePhotoEditExperiments.DEFAULT;

    @SerializedName("min_network_log")
    public int LJ = 3;

    @SerializedName("ignore_path")
    public List<String> LJFF = new ArrayList() { // from class: com.bytedance.android.livesdk.model.NetworkApmSetting.1
        {
            add("/webcast/im/fetch/");
            add("/webcast/room/ping/audience/");
        }
    };

    public long getInterval() {
        return this.LIZIZ;
    }

    public int getMaxNetworkLog() {
        return this.LIZLLL;
    }

    public int getMinNetworkLog() {
        return this.LJ;
    }

    public int getStrategy() {
        return this.LIZJ;
    }

    public boolean isEnable() {
        return this.LIZ;
    }

    public List<String> getIgnorePaths() {
        List<String> list = this.LJFF;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }
}
