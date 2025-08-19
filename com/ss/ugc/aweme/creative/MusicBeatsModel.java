package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.MusicBeatsModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class MusicBeatsModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<MusicBeatsModel> CREATOR = new Parcelable.Creator<MusicBeatsModel>() { // from class: X.03WX
        @Override // android.os.Parcelable.Creator
        public final MusicBeatsModel[] newArray(int i) {
            return new MusicBeatsModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MusicBeatsModel createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList.add(Double.valueOf(parcel.readDouble()));
            }
            int i5 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                linkedHashMap.put(parcel.readString(), Double.valueOf(parcel.readDouble()));
            }
            int i7 = parcel.readInt();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(i7);
            for (int i8 = 0; i8 != i7; i8++) {
                linkedHashMap2.put(parcel.readString(), Double.valueOf(parcel.readDouble()));
            }
            return new MusicBeatsModel(i, i2, z, arrayList, linkedHashMap, linkedHashMap2);
        }
    };

    @SerializedName("beats_array")
    public List<Double> beatsArray;

    @SerializedName("is_music_beats_available")
    public boolean isMusicBeatsAvailable;

    @SerializedName("music_beat_result")
    public int musicBeatResult;

    @SerializedName("music_beat_status")
    public int musicBeatStatus;

    @SerializedName("project_music_time_map")
    public Map<String, Double> projectMusicTimeMap;

    @SerializedName("project_time_interval_map")
    public Map<String, Double> projectTimeIntervalMap;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.musicBeatStatus);
        dest.writeInt(this.musicBeatResult);
        dest.writeInt(this.isMusicBeatsAvailable ? 1 : 0);
        List<Double> list = this.beatsArray;
        dest.writeInt(list.size());
        Iterator<Double> it = list.iterator();
        while (it.hasNext()) {
            dest.writeDouble(it.next().doubleValue());
        }
        Map<String, Double> map = this.projectTimeIntervalMap;
        dest.writeInt(map.size());
        for (Map.Entry<String, Double> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeDouble(entry.getValue().doubleValue());
        }
        Map<String, Double> map2 = this.projectMusicTimeMap;
        dest.writeInt(map2.size());
        for (Map.Entry<String, Double> entry2 : map2.entrySet()) {
            dest.writeString(entry2.getKey());
            dest.writeDouble(entry2.getValue().doubleValue());
        }
    }

    public final List<Double> getBeatsArray() {
        return this.beatsArray;
    }

    public final int getMusicBeatResult() {
        return this.musicBeatResult;
    }

    public final int getMusicBeatStatus() {
        return this.musicBeatStatus;
    }

    public final Map<String, Double> getProjectMusicTimeMap() {
        return this.projectMusicTimeMap;
    }

    public final Map<String, Double> getProjectTimeIntervalMap() {
        return this.projectTimeIntervalMap;
    }

    public final boolean isMusicBeatsAvailable() {
        return this.isMusicBeatsAvailable;
    }

    public MusicBeatsModel() {
        this(0, 0, false, new ArrayList(), new LinkedHashMap(), new LinkedHashMap());
    }

    public final void setMusicBeatResult(int i) {
        this.musicBeatResult = i;
    }

    public final void setMusicBeatStatus(int i) {
        this.musicBeatStatus = i;
    }

    public final void setMusicBeatsAvailable(boolean z) {
        this.isMusicBeatsAvailable = z;
    }

    public final void setBeatsArray(List<Double> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.beatsArray = list;
    }

    public final void setProjectMusicTimeMap(Map<String, Double> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.projectMusicTimeMap = map;
    }

    public final void setProjectTimeIntervalMap(Map<String, Double> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.projectTimeIntervalMap = map;
    }

    public MusicBeatsModel(int i, int i2, boolean z, List<Double> beatsArray, Map<String, Double> projectTimeIntervalMap, Map<String, Double> projectMusicTimeMap) {
        Intrinsics.checkNotNullParameter(beatsArray, "beatsArray");
        Intrinsics.checkNotNullParameter(projectTimeIntervalMap, "projectTimeIntervalMap");
        Intrinsics.checkNotNullParameter(projectMusicTimeMap, "projectMusicTimeMap");
        this.musicBeatStatus = i;
        this.musicBeatResult = i2;
        this.isMusicBeatsAvailable = z;
        this.beatsArray = beatsArray;
        this.projectTimeIntervalMap = projectTimeIntervalMap;
        this.projectMusicTimeMap = projectMusicTimeMap;
    }
}
