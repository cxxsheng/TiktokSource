package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.LowPcuGuideData")
/* loaded from: classes51.dex */
public class LowPcuGuideData {

    @SerializedName("delay_time")
    public int delayTime;

    @SerializedName("enable_backup")
    public boolean enableBackup;

    @SerializedName("guide_text")
    public String guideText;

    @SerializedName("status")
    public int status;
}
