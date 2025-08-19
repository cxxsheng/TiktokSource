package com.hihonor.mcs.media.datacenter.search;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class MediaData implements Parcelable {
    public static final Parcelable.Creator<MediaData> CREATOR = new Parcelable.Creator() { // from class: com.hihonor.mcs.media.datacenter.search.MediaData.1
        @Override // android.os.Parcelable.Creator
        public Object[] newArray(int i) {
            return new MediaData[i];
        }

        @Override // android.os.Parcelable.Creator
        public Object createFromParcel(Parcel parcel) {
            return new MediaData(parcel);
        }
    };
    public String data;
    public long duration;
    public int id;
    public int mediaType;
    public int mpId;
    public long startTime = -1;
    public String thumbRawKey;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getData() {
        return this.data;
    }

    public long getDuration() {
        return this.duration;
    }

    public int getId() {
        return this.id;
    }

    public int getMediaType() {
        return this.mediaType;
    }

    public int getMpId() {
        return this.mpId;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public String getThumbRawKey() {
        return this.thumbRawKey;
    }

    public JSONObject toJsonObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.id);
            jSONObject.put("mpId", this.mpId);
            jSONObject.put("data", this.data);
            jSONObject.put("mediaType", this.mediaType);
            jSONObject.put("thumbRawKey", this.thumbRawKey);
            jSONObject.put("startTime", this.startTime);
            jSONObject.put("duration", this.duration);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public MediaData(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        init(jSONObject);
    }

    public MediaData(Parcel parcel) {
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
        this.id = jSONObject.optInt("id", -1);
        this.mpId = jSONObject.optInt("mpId", -1);
        this.data = jSONObject.optString("data", null);
        this.mediaType = jSONObject.optInt("mediaType", -1);
        this.thumbRawKey = jSONObject.optString("thumbRawKey", null);
        this.startTime = jSONObject.optLong("startTime", -1L);
        this.duration = jSONObject.optLong("duration", -1L);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (parcel != null) {
            parcel.writeString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(toJsonObject()));
        }
    }
}
