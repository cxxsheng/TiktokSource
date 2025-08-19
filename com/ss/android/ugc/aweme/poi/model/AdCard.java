package com.ss.android.ugc.aweme.poi.model;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class AdCard implements Serializable {
    public AwemeRawAd mAwemeRawAd;
    public List<AwemeRawAd> mAwemeRawAds;

    @SerializedName("raw_data")
    public String rawData;

    @SerializedName("raw_datas")
    public List<String> rawDatas;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public AwemeRawAd getAwemeAd() {
        return this.mAwemeRawAd;
    }

    public List<AwemeRawAd> getAwemeAds() {
        return this.mAwemeRawAds;
    }

    public String getRawData() {
        return this.rawData;
    }

    public List<String> getRawDatas() {
        return this.rawDatas;
    }

    public String getTitle() {
        if (TextUtils.isEmpty(this.title)) {
            return "";
        }
        return this.title;
    }

    public void parseRawData() {
        if (!TextUtils.isEmpty(this.rawData)) {
            this.mAwemeRawAd = getAwemeRawAd(this.rawData);
        }
        if (this.mAwemeRawAd == null && !CollectionUtils.isEmpty(this.rawDatas)) {
            Iterator<String> it = this.rawDatas.iterator();
            while (it.hasNext()) {
                AwemeRawAd awemeRawAd = getAwemeRawAd(it.next());
                if (awemeRawAd != null && !awemeRawAd.isNewStyleAd()) {
                    this.mAwemeRawAd = awemeRawAd;
                    return;
                }
            }
        }
    }

    public void setAwemeRawAds(List<AwemeRawAd> list) {
        this.mAwemeRawAds = list;
    }

    public void setRawData(String str) {
        this.rawData = str;
    }

    public static AwemeRawAd getAwemeRawAd(String str) {
        try {
            return (AwemeRawAd) new Gson().fromJson(str, new TypeToken<AwemeRawAd>() { // from class: X.02Ei
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.mo.adc11", "gawraad", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return null;
        }
    }
}
