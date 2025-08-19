package com.ss.android.download.api.model;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.utils.ToolUtils;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadEventModel {
    public final JSONObject mAdExtraDataObject;
    public final long mAdId;
    public String mCategory;
    public final List<String> mClickTrackUrl;
    public final int mEventSource;
    public final JSONObject mExtJson;
    public final long mExtValue;
    public final Object mExtraObject;
    public final boolean mIsAd;
    public final boolean mIsV3;
    public final String mLabel;
    public final String mLogExtra;
    public final JSONObject mParamsJson;
    public final String mRefer;
    public final String mTag;
    public final String mV3EventName;
    public final JSONObject mV3EventParams;

    public JSONObject getAdExtraDataObject() {
        return this.mAdExtraDataObject;
    }

    public long getAdId() {
        return this.mAdId;
    }

    public String getCategory() {
        return this.mCategory;
    }

    public List<String> getClickTrackUrl() {
        return this.mClickTrackUrl;
    }

    public int getEventSource() {
        return this.mEventSource;
    }

    public JSONObject getExtJson() {
        return this.mExtJson;
    }

    public long getExtValue() {
        return this.mExtValue;
    }

    public Object getExtraObject() {
        return this.mExtraObject;
    }

    public String getLabel() {
        return this.mLabel;
    }

    public String getLogExtra() {
        return this.mLogExtra;
    }

    public JSONObject getParamsJson() {
        return this.mParamsJson;
    }

    public String getRefer() {
        return this.mRefer;
    }

    public String getTag() {
        return this.mTag;
    }

    public String getV3EventName() {
        return this.mV3EventName;
    }

    public JSONObject getV3EventParams() {
        return this.mV3EventParams;
    }

    public boolean isAd() {
        return this.mIsAd;
    }

    public boolean isV3() {
        return this.mIsV3;
    }

    public String toString() {
        String string;
        String string2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("category: ");
        sb.append(this.mCategory);
        sb.append("\ttag: ");
        sb.append(this.mTag);
        sb.append("\tlabel: ");
        sb.append(this.mLabel);
        sb.append("\nisAd: ");
        sb.append(this.mIsAd);
        sb.append("\tadId: ");
        sb.append(this.mAdId);
        sb.append("\tlogExtra: ");
        sb.append(this.mLogExtra);
        sb.append("\textValue: ");
        sb.append(this.mExtValue);
        sb.append("\nextJson: ");
        sb.append(this.mExtJson);
        sb.append("\nparamsJson: ");
        sb.append(this.mParamsJson);
        sb.append("\nclickTrackUrl: ");
        List<String> list = this.mClickTrackUrl;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        if (list == null) {
            string = "";
        } else {
            string = list.toString();
        }
        sb.append(string);
        sb.append("\teventSource: ");
        sb.append(this.mEventSource);
        sb.append("\textraObject: ");
        Object obj = this.mExtraObject;
        if (obj == null) {
            string2 = "";
        } else {
            string2 = obj.toString();
        }
        sb.append(string2);
        sb.append("\nisV3: ");
        sb.append(this.mIsV3);
        sb.append("\tV3EventName: ");
        sb.append(this.mV3EventName);
        sb.append("\tV3EventParams: ");
        JSONObject jSONObject = this.mV3EventParams;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        return StringBuilderCache.release(sb);
    }

    public static class Builder {
        public JSONObject mAdExtraDataObject;
        public long mAdId;
        public String mCategory;
        public List<String> mClickTrackUrl;
        public Map<String, Object> mEventMap;
        public int mEventSource;
        public JSONObject mExtJson;
        public long mExtValue;
        public Object mExtraObject;
        public boolean mIsAd;
        public boolean mIsV3;
        public String mLabel;
        public String mLogExtra;
        public JSONObject mParamsJson;
        public String mRefer;
        public String mTag;
        public String mV3EventName;
        public JSONObject mV3EventParams;

        public DownloadEventModel build() throws JSONException {
            if (TextUtils.isEmpty(this.mCategory)) {
                this.mCategory = "umeng";
            }
            JSONObject jSONObject = new JSONObject();
            if (this.mExtJson == null) {
                this.mExtJson = new JSONObject();
            }
            try {
                Map<String, Object> map = this.mEventMap;
                if (map != null && !map.isEmpty()) {
                    for (Map.Entry<String, Object> entry : this.mEventMap.entrySet()) {
                        if (!this.mExtJson.has(entry.getKey())) {
                            this.mExtJson.putOpt(entry.getKey(), entry.getValue());
                        }
                    }
                }
                if (this.mIsV3) {
                    this.mV3EventName = this.mLabel;
                    JSONObject jSONObject2 = new JSONObject();
                    this.mV3EventParams = jSONObject2;
                    if (this.mIsAd) {
                        jSONObject2.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.mExtJson));
                    } else {
                        Iterator<String> itKeys = this.mExtJson.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            this.mV3EventParams.put(next, this.mExtJson.get(next));
                        }
                    }
                    this.mV3EventParams.put("category", this.mCategory);
                    this.mV3EventParams.put("tag", this.mTag);
                    this.mV3EventParams.put("value", this.mAdId);
                    this.mV3EventParams.put("ext_value", this.mExtValue);
                    if (!TextUtils.isEmpty(this.mRefer)) {
                        this.mV3EventParams.put("refer", this.mRefer);
                    }
                    JSONObject jSONObject3 = this.mParamsJson;
                    if (jSONObject3 != null) {
                        this.mV3EventParams = ToolUtils.mergeJson(jSONObject3, this.mV3EventParams);
                    }
                    if (this.mIsAd) {
                        if (!this.mV3EventParams.has("log_extra") && !TextUtils.isEmpty(this.mLogExtra)) {
                            this.mV3EventParams.put("log_extra", this.mLogExtra);
                        }
                        this.mV3EventParams.put("is_ad_event", ProfileManager.VERSION);
                    }
                }
                if (this.mIsAd) {
                    jSONObject.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.mExtJson));
                    if (!jSONObject.has("log_extra") && !TextUtils.isEmpty(this.mLogExtra)) {
                        jSONObject.put("log_extra", this.mLogExtra);
                    }
                    jSONObject.put("is_ad_event", ProfileManager.VERSION);
                } else {
                    jSONObject.put(MiPushMessage.KEY_EXTRA, this.mExtJson);
                    jSONObject.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.mExtJson));
                }
                if (!TextUtils.isEmpty(this.mRefer)) {
                    jSONObject.putOpt("refer", this.mRefer);
                }
                JSONObject jSONObject4 = this.mParamsJson;
                if (jSONObject4 != null) {
                    jSONObject = ToolUtils.mergeJson(jSONObject4, jSONObject);
                }
                this.mExtJson = jSONObject;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.do.api.mo.DownloadEventModel$Builder", "bu", "java/lang/Exception", ProfileManager.VERSION);
                GlobalInfo.getTTMonitor().monitorException(e, "DownloadEventModel build");
            }
            return new DownloadEventModel(this);
        }

        public Builder setAdExtraDataObject(JSONObject jSONObject) {
            this.mAdExtraDataObject = jSONObject;
            return this;
        }

        public Builder setAdId(long j) {
            this.mAdId = j;
            return this;
        }

        public Builder setCategory(String str) {
            this.mCategory = str;
            return this;
        }

        public Builder setClickTrackUrl(List<String> list) {
            this.mClickTrackUrl = list;
            return this;
        }

        public Builder setEventMap(Map<String, Object> map) {
            this.mEventMap = map;
            return this;
        }

        public Builder setEventSource(int i) {
            this.mEventSource = i;
            return this;
        }

        public Builder setExtJson(JSONObject jSONObject) {
            this.mExtJson = jSONObject;
            return this;
        }

        public Builder setExtValue(long j) {
            this.mExtValue = j;
            return this;
        }

        public Builder setExtraObject(Object obj) {
            this.mExtraObject = obj;
            return this;
        }

        public Builder setIsAd(boolean z) {
            this.mIsAd = z;
            return this;
        }

        public Builder setIsV3(boolean z) {
            this.mIsV3 = z;
            return this;
        }

        public Builder setLabel(String str) {
            this.mLabel = str;
            return this;
        }

        public Builder setLogExtra(String str) {
            this.mLogExtra = str;
            return this;
        }

        public Builder setParamsJson(JSONObject jSONObject) {
            this.mParamsJson = jSONObject;
            return this;
        }

        public Builder setRefer(String str) {
            this.mRefer = str;
            return this;
        }

        public Builder setTag(String str) {
            this.mTag = str;
            return this;
        }
    }

    public DownloadEventModel(Builder builder) {
        this.mCategory = builder.mCategory;
        this.mTag = builder.mTag;
        this.mLabel = builder.mLabel;
        this.mIsAd = builder.mIsAd;
        this.mAdId = builder.mAdId;
        this.mLogExtra = builder.mLogExtra;
        this.mExtValue = builder.mExtValue;
        this.mExtJson = builder.mExtJson;
        this.mParamsJson = builder.mParamsJson;
        this.mClickTrackUrl = builder.mClickTrackUrl;
        this.mEventSource = builder.mEventSource;
        this.mExtraObject = builder.mExtraObject;
        this.mAdExtraDataObject = builder.mAdExtraDataObject;
        this.mIsV3 = builder.mIsV3;
        this.mV3EventName = builder.mV3EventName;
        this.mV3EventParams = builder.mV3EventParams;
        this.mRefer = builder.mRefer;
    }
}
