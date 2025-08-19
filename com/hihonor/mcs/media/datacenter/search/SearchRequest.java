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
public class SearchRequest implements Parcelable {
    public static final Parcelable.Creator<SearchRequest> CREATOR = new Parcelable.Creator() { // from class: com.hihonor.mcs.media.datacenter.search.SearchRequest.1
        @Override // android.os.Parcelable.Creator
        public Object[] newArray(int i) {
            return new SearchRequest[i];
        }

        @Override // android.os.Parcelable.Creator
        public Object createFromParcel(Parcel parcel) {
            return new SearchRequest(parcel);
        }
    };
    public boolean cover;
    public String[] excludeMimeType;
    public int limit;
    public List<Recommendation> list;
    public int mediaType;
    public String[] mimeType;
    public int searchScope;
    public int searchType;
    public String searchWord;
    public int start;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String[] getExcludeMimeType() {
        return this.excludeMimeType;
    }

    public int getLimit() {
        return this.limit;
    }

    public List<Recommendation> getList() {
        return this.list;
    }

    public int getMediaType() {
        return this.mediaType;
    }

    public String[] getMimeType() {
        return this.mimeType;
    }

    public int getSearchScope() {
        return this.searchScope;
    }

    public int getSearchType() {
        return this.searchType;
    }

    public String getSearchWord() {
        return this.searchWord;
    }

    public int getStart() {
        return this.start;
    }

    public boolean isCover() {
        return this.cover;
    }

    public static class Builder {
        public boolean cover;
        public String[] excludeMimeType;
        public int limit;
        public List<Recommendation> list;
        public String[] mimeType;
        public int searchType;
        public String searchWord;
        public int start;
        public int mediaType = 10;
        public int searchScope = 1;

        public SearchRequest build() {
            return new SearchRequest(this);
        }

        public Builder setCover(boolean z) {
            this.cover = z;
            return this;
        }

        public Builder setExcludeMimeType(String[] strArr) {
            this.excludeMimeType = strArr;
            return this;
        }

        public Builder setLimit(int i) {
            this.limit = i;
            return this;
        }

        public Builder setMediaType(int i) {
            this.mediaType = i;
            return this;
        }

        public Builder setMimeType(String[] strArr) {
            this.mimeType = strArr;
            return this;
        }

        public Builder setRecommendation(List<Recommendation> list) {
            this.list = list;
            return this;
        }

        public Builder setSearchScope(int i) {
            this.searchScope = i;
            return this;
        }

        public Builder setSearchType(int i) {
            this.searchType = i;
            return this;
        }

        public Builder setSearchWord(String str) {
            this.searchWord = str;
            return this;
        }

        public Builder setStart(int i) {
            this.start = i;
            return this;
        }
    }

    public SearchRequest(Builder builder) {
        this.searchType = builder.searchType;
        this.mediaType = builder.mediaType;
        this.searchWord = builder.searchWord;
        this.list = builder.list;
        this.cover = builder.cover;
        this.start = builder.start;
        this.limit = builder.limit;
        this.searchScope = builder.searchScope;
        this.mimeType = builder.mimeType;
        this.excludeMimeType = builder.excludeMimeType;
    }

    public SearchRequest(Parcel parcel) {
        String string;
        int length;
        int length2;
        if (parcel != null && (string = parcel.readString()) != null && !string.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                this.searchType = jSONObject.optInt("searchType", -1);
                this.mediaType = jSONObject.optInt("mediaType", -1);
                this.searchWord = jSONObject.optString("word", "");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("recommend");
                int i = 0;
                if (jSONArrayOptJSONArray != null) {
                    int length3 = jSONArrayOptJSONArray.length();
                    if (length3 == 0) {
                        this.list = Collections.emptyList();
                    } else if (length3 > 0) {
                        this.list = new ArrayList(length3);
                        int i2 = 0;
                        do {
                            this.list.add(new Recommendation(JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i2)));
                            i2++;
                        } while (i2 < length3);
                    }
                }
                this.cover = jSONObject.optBoolean("cover", false);
                this.start = jSONObject.optInt("start", -1);
                this.limit = jSONObject.optInt("limit", -1);
                this.searchScope = jSONObject.optInt("scope", -1);
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("mime_type");
                if (jSONArrayOptJSONArray2 != null && (length2 = jSONArrayOptJSONArray2.length()) > 0) {
                    this.mimeType = new String[length2];
                    int i3 = 0;
                    do {
                        this.mimeType[i3] = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray2, i3);
                        i3++;
                    } while (i3 < length2);
                }
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("exclude_mime_type");
                if (jSONArrayOptJSONArray3 != null && (length = jSONArrayOptJSONArray3.length()) > 0) {
                    this.excludeMimeType = new String[length];
                    do {
                        this.excludeMimeType[i] = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray3, i);
                        i++;
                    } while (i < length);
                }
            } catch (JSONException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) throws JSONException {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        if (parcel != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("searchType", this.searchType);
                jSONObject.put("mediaType", this.mediaType);
                jSONObject.put("word", this.searchWord);
                JSONArray jSONArray3 = null;
                if (this.list != null) {
                    jSONArray = new JSONArray();
                    Iterator<Recommendation> it = this.list.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next().toJsonObject());
                    }
                } else {
                    jSONArray = null;
                }
                jSONObject.put("recommend", jSONArray);
                jSONObject.put("cover", this.cover);
                jSONObject.put("start", this.start);
                jSONObject.put("limit", this.limit);
                jSONObject.put("scope", this.searchScope);
                if (this.mimeType != null) {
                    jSONArray2 = new JSONArray(this.mimeType);
                } else {
                    jSONArray2 = null;
                }
                jSONObject.put("mime_type", jSONArray2);
                if (this.excludeMimeType != null) {
                    jSONArray3 = new JSONArray(this.excludeMimeType);
                }
                jSONObject.put("exclude_mime_type", jSONArray3);
            } catch (JSONException unused) {
            }
            parcel.writeString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }
}
