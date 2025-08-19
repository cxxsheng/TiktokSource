package com.hihonor.mcs.media.datacenter.search;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class Recommendation implements Parcelable {
    public static final Parcelable.Creator<Recommendation> CREATOR = new Parcelable.Creator() { // from class: com.hihonor.mcs.media.datacenter.search.Recommendation.1
        @Override // android.os.Parcelable.Creator
        public Object[] newArray(int i) {
            return new Recommendation[i];
        }

        @Override // android.os.Parcelable.Creator
        public Object createFromParcel(Parcel parcel) {
            return new Recommendation(parcel);
        }
    };
    public long count;
    public String domain;
    public MediaData mediaData;
    public String value;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getCount() {
        return this.count;
    }

    public String getDomain() {
        return this.domain;
    }

    public MediaData getMediaData() {
        return this.mediaData;
    }

    public String getRecomValue() {
        return this.value;
    }

    public JSONObject toJsonObject() throws JSONException {
        JSONObject jsonObject;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("domain", this.domain);
            jSONObject.put("value", this.value);
            jSONObject.put("count", this.count);
            MediaData mediaData = this.mediaData;
            if (mediaData == null) {
                jsonObject = null;
            } else {
                jsonObject = mediaData.toJsonObject();
            }
            jSONObject.put("data", jsonObject);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public Recommendation(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        init(jSONObject);
    }

    public Recommendation(Parcel parcel) {
        String string;
        if (parcel != null && (string = parcel.readString()) != null && !string.isEmpty()) {
            try {
                init(new JSONObject(string));
            } catch (JSONException unused) {
            }
        }
    }

    private void init(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.domain = jSONObject.optString("domain", null);
        this.value = jSONObject.optString("value", null);
        this.count = jSONObject.optInt("count", -1);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject != null) {
            this.mediaData = new MediaData(jSONObjectOptJSONObject);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (parcel != null) {
            parcel.writeString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(toJsonObject()));
        }
    }

    public Recommendation(String str, String str2, long j) {
        this.domain = str;
        this.value = str2;
        this.count = j;
    }
}
