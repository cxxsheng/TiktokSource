package com.hihonor.mcs.media.datacenter.search;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class SearchResult implements Parcelable {
    public static final Parcelable.Creator<SearchResult> CREATOR = new Parcelable.Creator() { // from class: com.hihonor.mcs.media.datacenter.search.SearchResult.1
        @Override // android.os.Parcelable.Creator
        public Object[] newArray(int i) {
            return new SearchResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public Object createFromParcel(Parcel parcel) {
            return new SearchResult(parcel);
        }
    };
    public int mCount;
    public int mErrorCode;
    public List<MediaData> mMediaDataList;
    public List<Recommendation> mRecommendationList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCount() {
        return this.mCount;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public List<MediaData> getMediaDataList() {
        return this.mMediaDataList;
    }

    public List<Recommendation> getRecommendationList() {
        return this.mRecommendationList;
    }

    public SearchResult(int i) {
        this.mErrorCode = i;
    }

    public SearchResult(Parcel parcel) {
        String string;
        if (parcel != null && (string = parcel.readString()) != null && !string.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                this.mErrorCode = jSONObject.optInt("code", -1);
                this.mCount = jSONObject.optInt("count", -1);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("recommendat");
                int i = 0;
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    if (length == 0) {
                        this.mRecommendationList = Collections.emptyList();
                    } else if (length > 0) {
                        this.mRecommendationList = new ArrayList(length);
                        int i2 = 0;
                        do {
                            this.mRecommendationList.add(new Recommendation(JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i2)));
                            i2++;
                        } while (i2 < length);
                    }
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("mediaData");
                if (jSONArrayOptJSONArray2 != null) {
                    int length2 = jSONArrayOptJSONArray2.length();
                    if (length2 == 0) {
                        this.mMediaDataList = Collections.emptyList();
                    } else if (length2 > 0) {
                        this.mMediaDataList = new ArrayList(length2);
                        do {
                            this.mMediaDataList.add(new MediaData(JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray2, i)));
                            i++;
                        } while (i < length2);
                    }
                }
            } catch (JSONException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) throws JSONException {
        JSONArray jSONArray;
        if (parcel != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("code", this.mErrorCode);
                jSONObject.put("count", this.mCount);
                JSONArray jSONArray2 = null;
                if (this.mRecommendationList != null) {
                    jSONArray = new JSONArray();
                    Iterator<Recommendation> it = this.mRecommendationList.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next().toJsonObject());
                    }
                } else {
                    jSONArray = null;
                }
                jSONObject.put("recommendat", jSONArray);
                if (this.mMediaDataList != null) {
                    jSONArray2 = new JSONArray();
                    Iterator<MediaData> it2 = this.mMediaDataList.iterator();
                    while (it2.hasNext()) {
                        jSONArray2.put(it2.next().toJsonObject());
                    }
                }
                jSONObject.put("mediaData", jSONArray2);
            } catch (JSONException unused) {
            }
            parcel.writeString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }
}
