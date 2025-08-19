package com.ss.android.ugc.aweme.external;

import X.C2188411Ae4;
import X.C2191461Aiz;
import X.C2191471Aj0;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.external.RequestParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class RequestParam implements Parcelable {
    public static final C2191461Aiz CREATOR = new Parcelable.Creator<RequestParam>() { // from class: X.1Aiz
        @Override // android.os.Parcelable.Creator
        public final RequestParam[] newArray(int i) {
            return new RequestParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RequestParam createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RequestParam(parcel);
        }
    };
    public AggregatedParams aggregatedParams;
    public String awemeAuthorUid;
    public DspScene dspScene;
    public String guideUseLunaMusicId;
    public String lunaDetailTrackId;
    public List<String> lunaTrackIdList;
    public String lunaVideoId;
    public String musicId;
    public String musicQueueName;
    public RequestType requestType;
    public int scene;
    public String secUserId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final AggregatedParams getAggregatedParams() {
        return this.aggregatedParams;
    }

    public final String getAwemeAuthorUid() {
        return this.awemeAuthorUid;
    }

    public final DspScene getDspScene() {
        return this.dspScene;
    }

    public final String getGuideUseLunaMusicId() {
        return this.guideUseLunaMusicId;
    }

    public final String getLunaDetailTrackId() {
        return this.lunaDetailTrackId;
    }

    public final List<String> getLunaTrackIdList() {
        return this.lunaTrackIdList;
    }

    public final String getLunaVideoId() {
        return this.lunaVideoId;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getMusicQueueName() {
        return this.musicQueueName;
    }

    public final RequestType getRequestType() {
        return this.requestType;
    }

    public final int getScene() {
        return this.scene;
    }

    public final String getSecUserId() {
        return this.secUserId;
    }

    public RequestParam() {
        this.musicId = "";
        this.secUserId = "";
        this.musicQueueName = "";
        this.requestType = RequestType.None;
        this.dspScene = DspScene.FULL_SONG;
    }

    public final RequestParam buildScene(int i) {
        this.scene = i;
        return this;
    }

    public final void setAggregatedParams(AggregatedParams aggregatedParams) {
        this.aggregatedParams = aggregatedParams;
    }

    public final void setAwemeAuthorUid(String str) {
        this.awemeAuthorUid = str;
    }

    public final void setGuideUseLunaMusicId(String str) {
        this.guideUseLunaMusicId = str;
    }

    public final void setLunaDetailTrackId(String str) {
        this.lunaDetailTrackId = str;
    }

    public final void setLunaTrackIdList(List<String> list) {
        this.lunaTrackIdList = list;
    }

    public final void setLunaVideoId(String str) {
        this.lunaVideoId = str;
    }

    public final void setScene(int i) {
        this.scene = i;
    }

    public final RequestParam buildDspScene(DspScene dspScene) {
        Intrinsics.checkNotNullParameter(dspScene, "dspScene");
        this.dspScene = dspScene;
        return this;
    }

    public final RequestParam buildLunaTrackId(String trackId) {
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        this.lunaDetailTrackId = trackId;
        return this;
    }

    public final RequestParam buildLunaTrackIdList(List<String> trackIdList) {
        Intrinsics.checkNotNullParameter(trackIdList, "trackIdList");
        this.lunaTrackIdList = trackIdList;
        return this;
    }

    public final RequestParam buildLunaVideoId(String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        this.lunaVideoId = videoId;
        return this;
    }

    public final RequestParam buildMusicId(String str) {
        if (str == null) {
            str = "";
        }
        this.musicId = str;
        return this;
    }

    public final RequestParam buildRequestMusicQueueName(String queueName) {
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        this.musicQueueName = queueName;
        return this;
    }

    public final RequestParam buildRequestType(RequestType requestType) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        this.requestType = requestType;
        return this;
    }

    public final RequestParam buildSecUserId(String secUserId) {
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        this.secUserId = secUserId;
        return this;
    }

    public final void setDspScene(DspScene dspScene) {
        Intrinsics.checkNotNullParameter(dspScene, "<set-?>");
        this.dspScene = dspScene;
    }

    public final void setMusicId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.musicId = str;
    }

    public final void setMusicQueueName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.musicQueueName = str;
    }

    public final void setRequestType(RequestType requestType) {
        Intrinsics.checkNotNullParameter(requestType, "<set-?>");
        this.requestType = requestType;
    }

    public final void setSecUserId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.secUserId = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RequestParam(Parcel parcel) {
        ArrayList arrayList;
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        this.musicId = string == null ? "" : string;
        String string2 = parcel.readString();
        this.secUserId = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        this.musicQueueName = string3 != null ? string3 : "";
        this.scene = parcel.readInt();
        C2191471Aj0 c2191471Aj0 = RequestType.Companion;
        int i = parcel.readInt();
        c2191471Aj0.getClass();
        RequestType requestType = RequestType.MusicDetail;
        if (i != requestType.ordinal()) {
            requestType = RequestType.MusicCollect;
            if (i != requestType.ordinal()) {
                requestType = RequestType.SearchMusic;
                if (i != requestType.ordinal()) {
                    requestType = RequestType.LunaDetail;
                    if (i != requestType.ordinal()) {
                        requestType = RequestType.LunaVideoDetail;
                        if (i != requestType.ordinal()) {
                            requestType = RequestType.LunaTrackIdList;
                            if (i != requestType.ordinal()) {
                                requestType = RequestType.None;
                            }
                        }
                    }
                }
            }
        }
        this.requestType = requestType;
        C2188411Ae4 c2188411Ae4 = DspScene.Companion;
        Integer numValueOf = Integer.valueOf(parcel.readInt());
        c2188411Ae4.getClass();
        this.dspScene = C2188411Ae4.LIZ(numValueOf);
        this.lunaDetailTrackId = parcel.readString();
        this.lunaVideoId = parcel.readString();
        Object[] array = parcel.readArray(String.class.getClassLoader());
        if (array != null) {
            arrayList = new ArrayList(array.length);
            for (Object obj : array) {
                arrayList.add(obj.toString());
            }
        } else {
            arrayList = null;
        }
        this.lunaTrackIdList = arrayList;
        this.aggregatedParams = (AggregatedParams) parcel.readParcelable(AggregatedParams.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Object[] array;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.musicId);
        parcel.writeString(this.secUserId);
        parcel.writeString(this.musicQueueName);
        parcel.writeInt(this.scene);
        parcel.writeInt(this.requestType.ordinal());
        parcel.writeInt(this.dspScene.getServerValue());
        parcel.writeString(this.lunaDetailTrackId);
        parcel.writeString(this.lunaVideoId);
        List<String> list = this.lunaTrackIdList;
        if (list != null) {
            array = list.toArray(new String[0]);
        } else {
            array = null;
        }
        parcel.writeArray(array);
        parcel.writeParcelable(this.aggregatedParams, i);
    }
}
