package com.ss.android.ugc.aweme.aigc;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey;
import com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse;
import com.ss.android.ugc.aweme.aigc.LocalAigcResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LocalAigcProcessResponse implements Parcelable, Serializable {
    public static final Parcelable.Creator<LocalAigcProcessResponse> CREATOR = new Parcelable.Creator<LocalAigcProcessResponse>() { // from class: X.0GFC
        @Override // android.os.Parcelable.Creator
        public final LocalAigcProcessResponse[] newArray(int i) {
            return new LocalAigcProcessResponse[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LocalAigcProcessResponse createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            AigcProcessResponse aigcProcessResponse = (AigcProcessResponse) parcel.readParcelable(LocalAigcProcessResponse.class.getClassLoader());
            AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse = (AigcProcessTaskInfoResponse) parcel.readParcelable(LocalAigcProcessResponse.class.getClassLoader());
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            for (int i2 = 0; i2 != i; i2++) {
                AIGCResourceMapKey aIGCResourceMapKeyValueOf = AIGCResourceMapKey.valueOf(parcel.readString());
                int i3 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList2.add(LocalAigcResource.CREATOR.createFromParcel(parcel));
                }
                linkedHashMap.put(aIGCResourceMapKeyValueOf, arrayList2);
            }
            String string = parcel.readString();
            Effect effect = (Effect) parcel.readParcelable(LocalAigcProcessResponse.class.getClassLoader());
            Effect effect2 = (Effect) parcel.readParcelable(LocalAigcProcessResponse.class.getClassLoader());
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i5 = parcel.readInt();
                arrayList = new ArrayList(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    arrayList.add(LocalAigcResource.CREATOR.createFromParcel(parcel));
                }
            }
            return new LocalAigcProcessResponse(aigcProcessResponse, aigcProcessTaskInfoResponse, linkedHashMap, string, effect, effect2, string2, arrayList);
        }
    };

    @SerializedName("download_resources")
    public Map<AIGCResourceMapKey, ? extends List<LocalAigcResource>> downloadResourceMap;

    @SerializedName("static_cover_url")
    public String downloadStaticFirstFramePath;

    @SerializedName("download_ugc_effect")
    public Effect downloadUgcEffect;

    @SerializedName("post_process_effect")
    public Effect preloadPostFirstProcessEffect;

    @SerializedName("download_lora_pic")
    public String publishLoraPicPath;

    @SerializedName("query_response")
    public AigcProcessTaskInfoResponse queryResponse;

    @SerializedName("raw_image_list")
    public List<LocalAigcResource> rawImageList;

    @SerializedName("response")
    public final AigcProcessResponse response;

    public final LocalAigcProcessResponse copy(AigcProcessResponse aigcProcessResponse, AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse, Map<AIGCResourceMapKey, ? extends List<LocalAigcResource>> downloadResourceMap, String str, Effect effect, Effect effect2, String str2, List<LocalAigcResource> list) {
        Intrinsics.checkNotNullParameter(downloadResourceMap, "downloadResourceMap");
        return new LocalAigcProcessResponse(aigcProcessResponse, aigcProcessTaskInfoResponse, downloadResourceMap, str, effect, effect2, str2, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalAigcProcessResponse)) {
            return false;
        }
        LocalAigcProcessResponse localAigcProcessResponse = (LocalAigcProcessResponse) obj;
        return Intrinsics.areEqual(this.response, localAigcProcessResponse.response) && Intrinsics.areEqual(this.queryResponse, localAigcProcessResponse.queryResponse) && Intrinsics.areEqual(this.downloadResourceMap, localAigcProcessResponse.downloadResourceMap) && Intrinsics.areEqual(this.downloadStaticFirstFramePath, localAigcProcessResponse.downloadStaticFirstFramePath) && Intrinsics.areEqual(this.downloadUgcEffect, localAigcProcessResponse.downloadUgcEffect) && Intrinsics.areEqual(this.preloadPostFirstProcessEffect, localAigcProcessResponse.preloadPostFirstProcessEffect) && Intrinsics.areEqual(this.publishLoraPicPath, localAigcProcessResponse.publishLoraPicPath) && Intrinsics.areEqual(this.rawImageList, localAigcProcessResponse.rawImageList);
    }

    public int hashCode() {
        AigcProcessResponse aigcProcessResponse = this.response;
        int iHashCode = (aigcProcessResponse == null ? 0 : aigcProcessResponse.hashCode()) * 31;
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse = this.queryResponse;
        int iHashCode2 = (((iHashCode + (aigcProcessTaskInfoResponse == null ? 0 : aigcProcessTaskInfoResponse.hashCode())) * 31) + this.downloadResourceMap.hashCode()) * 31;
        String str = this.downloadStaticFirstFramePath;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Effect effect = this.downloadUgcEffect;
        int iHashCode4 = (iHashCode3 + (effect == null ? 0 : effect.hashCode())) * 31;
        Effect effect2 = this.preloadPostFirstProcessEffect;
        int iHashCode5 = (iHashCode4 + (effect2 == null ? 0 : effect2.hashCode())) * 31;
        String str2 = this.publishLoraPicPath;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<LocalAigcResource> list = this.rawImageList;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalAigcProcessResponse(response=");
        sb.append(this.response);
        sb.append(", queryResponse=");
        sb.append(this.queryResponse);
        sb.append(", downloadResourceMap=");
        sb.append(this.downloadResourceMap);
        sb.append(", downloadStaticFirstFramePath=");
        sb.append(this.downloadStaticFirstFramePath);
        sb.append(", downloadUgcEffect=");
        sb.append(this.downloadUgcEffect);
        sb.append(", preloadPostFirstProcessEffect=");
        sb.append(this.preloadPostFirstProcessEffect);
        sb.append(", publishLoraPicPath=");
        sb.append(this.publishLoraPicPath);
        sb.append(", rawImageList=");
        sb.append(this.rawImageList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.response, i);
        dest.writeParcelable(this.queryResponse, i);
        Map<AIGCResourceMapKey, ? extends List<LocalAigcResource>> map = this.downloadResourceMap;
        dest.writeInt(map.size());
        for (Map.Entry<AIGCResourceMapKey, ? extends List<LocalAigcResource>> entry : map.entrySet()) {
            dest.writeString(entry.getKey().name());
            List<LocalAigcResource> value = entry.getValue();
            dest.writeInt(value.size());
            Iterator<LocalAigcResource> it = value.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        dest.writeString(this.downloadStaticFirstFramePath);
        dest.writeParcelable(this.downloadUgcEffect, i);
        dest.writeParcelable(this.preloadPostFirstProcessEffect, i);
        dest.writeString(this.publishLoraPicPath);
        List<LocalAigcResource> list = this.rawImageList;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<LocalAigcResource> it2 = list.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, i);
        }
    }

    public final Map<AIGCResourceMapKey, List<LocalAigcResource>> getDownloadResourceMap() {
        return this.downloadResourceMap;
    }

    public final String getDownloadStaticFirstFramePath() {
        return this.downloadStaticFirstFramePath;
    }

    public final Effect getDownloadUgcEffect() {
        return this.downloadUgcEffect;
    }

    public final Effect getPreloadPostFirstProcessEffect() {
        return this.preloadPostFirstProcessEffect;
    }

    public final String getPublishLoraPicPath() {
        return this.publishLoraPicPath;
    }

    public final AigcProcessTaskInfoResponse getQueryResponse() {
        return this.queryResponse;
    }

    public final List<LocalAigcResource> getRawImageList() {
        return this.rawImageList;
    }

    public final AigcProcessResponse getResponse() {
        return this.response;
    }

    public LocalAigcProcessResponse() {
        this(null, null, MapsKt__MapsKt.emptyMap(), null, null, null, null, null);
    }

    public final void setDownloadStaticFirstFramePath(String str) {
        this.downloadStaticFirstFramePath = str;
    }

    public final void setDownloadUgcEffect(Effect effect) {
        this.downloadUgcEffect = effect;
    }

    public final void setPreloadPostFirstProcessEffect(Effect effect) {
        this.preloadPostFirstProcessEffect = effect;
    }

    public final void setPublishLoraPicPath(String str) {
        this.publishLoraPicPath = str;
    }

    public final void setQueryResponse(AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse) {
        this.queryResponse = aigcProcessTaskInfoResponse;
    }

    public final void setRawImageList(List<LocalAigcResource> list) {
        this.rawImageList = list;
    }

    public final void setDownloadResourceMap(Map<AIGCResourceMapKey, ? extends List<LocalAigcResource>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.downloadResourceMap = map;
    }

    public LocalAigcProcessResponse(AigcProcessResponse aigcProcessResponse, AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse, Map<AIGCResourceMapKey, ? extends List<LocalAigcResource>> downloadResourceMap, String str, Effect effect, Effect effect2, String str2, List<LocalAigcResource> list) {
        Intrinsics.checkNotNullParameter(downloadResourceMap, "downloadResourceMap");
        this.response = aigcProcessResponse;
        this.queryResponse = aigcProcessTaskInfoResponse;
        this.downloadResourceMap = downloadResourceMap;
        this.downloadStaticFirstFramePath = str;
        this.downloadUgcEffect = effect;
        this.preloadPostFirstProcessEffect = effect2;
        this.publishLoraPicPath = str2;
        this.rawImageList = list;
    }
}
