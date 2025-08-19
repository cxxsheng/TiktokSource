package com.ss.android.ugc.aweme.payment.adcharge;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.io.Serializable;

/* loaded from: classes28.dex */
public final class PlayletDetailGuideResponse implements Serializable {

    @SerializedName("data")
    public PlayletDetailGuideData data;

    @SerializedName("status_code")
    public Integer statusCode;

    public final PlayletDetailGuideData getData() {
        return this.data;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final PlayletDetailGuideUIConfig getPanelConfig() {
        PlayletDetailGuideData playletDetailGuideData = this.data;
        if (playletDetailGuideData != null) {
            return playletDetailGuideData.getPanelConfig();
        }
        return null;
    }

    public final String getToast() {
        PlayletDetailGuideData playletDetailGuideData = this.data;
        if (playletDetailGuideData != null) {
            return playletDetailGuideData.getToast();
        }
        return null;
    }

    public final Aweme getAweme() {
        String awemeStr;
        PlayletDetailGuideData playletDetailGuideData = this.data;
        if (playletDetailGuideData != null && playletDetailGuideData.getAwemeStr() != null) {
            try {
                Gson gson = GsonProvider.CC.get().getGson();
                PlayletDetailGuideData playletDetailGuideData2 = this.data;
                if (playletDetailGuideData2 != null) {
                    awemeStr = playletDetailGuideData2.getAwemeStr();
                } else {
                    awemeStr = null;
                }
                return (Aweme) gson.fromJson(awemeStr, Aweme.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.pla70", "gaw", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public final void setData(PlayletDetailGuideData playletDetailGuideData) {
        this.data = playletDetailGuideData;
    }

    public final void setStatusCode(Integer num) {
        this.statusCode = num;
    }
}
