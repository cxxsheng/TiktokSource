package com.ss.android.ugc.aweme.feed.danmaku.model;

import X.C0X8C;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean;
import java.util.List;

/* loaded from: classes14.dex */
public final class DanmakuConfigResp extends BaseDanmakuResp {

    @SerializedName("conf_list")
    public final List<ConfigContentBean> danmakuConfigList;

    @SerializedName("guide_danmaku_list")
    public final List<C0X8C> guideDanmakuList;
    public boolean inPowerMode;

    public final List<ConfigContentBean> getDanmakuConfigList() {
        return this.danmakuConfigList;
    }

    public final List<C0X8C> getGuideDanmakuList() {
        return this.guideDanmakuList;
    }

    public final boolean getInPowerMode() {
        return this.inPowerMode;
    }

    public final void setInPowerMode(boolean z) {
        this.inPowerMode = z;
    }
}
