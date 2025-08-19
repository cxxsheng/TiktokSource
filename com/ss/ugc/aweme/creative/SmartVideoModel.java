package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.smartvideo.SVMediaItem;
import com.ss.ugc.aweme.creative.SmartVideoModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class SmartVideoModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<SmartVideoModel> CREATOR = new Parcelable.Creator<SmartVideoModel>() { // from class: X.0Fm0
        @Override // android.os.Parcelable.Creator
        public final SmartVideoModel[] newArray(int i) {
            return new SmartVideoModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SmartVideoModel createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(SmartVideoModel.class.getClassLoader()));
            }
            int i3 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i5 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                arrayList2.add(parcel.readParcelable(SmartVideoModel.class.getClassLoader()));
            }
            String string3 = parcel.readString();
            int i7 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new SmartVideoModel(arrayList, linkedHashMap, string, string2, arrayList2, string3, i7, z);
        }
    };

    @SerializedName("smart_video_music_has_changed")
    public boolean smartVideoMusicHasChanged;

    @SerializedName("smart_video_type")
    public int smartVideoType;

    @SerializedName("sv_extra")
    public Map<String, String> svExtra;

    @SerializedName("sv_recommend_template_list")
    public String svRecommendTemplateList;

    @SerializedName("sv_selected_media")
    public List<MediaModel> svSelectedMedia;

    @SerializedName("sv_selected_template")
    public String svSelectedTemplate;

    @SerializedName("sv_selected_template_media_item_list")
    public List<SVMediaItem> svSelectedTemplateMediaItemList;

    @SerializedName("sv_selected_template_text_item_list")
    public String svSelectedTemplateTextItemList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<MediaModel> list = this.svSelectedMedia;
        dest.writeInt(list.size());
        Iterator<MediaModel> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        Map<String, String> map = this.svExtra;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        dest.writeString(this.svRecommendTemplateList);
        dest.writeString(this.svSelectedTemplate);
        List<SVMediaItem> list2 = this.svSelectedTemplateMediaItemList;
        dest.writeInt(list2.size());
        Iterator<SVMediaItem> it2 = list2.iterator();
        while (it2.hasNext()) {
            dest.writeParcelable(it2.next(), i);
        }
        dest.writeString(this.svSelectedTemplateTextItemList);
        dest.writeInt(this.smartVideoType);
        dest.writeInt(this.smartVideoMusicHasChanged ? 1 : 0);
    }

    public final boolean getSmartVideoMusicHasChanged() {
        return this.smartVideoMusicHasChanged;
    }

    public final int getSmartVideoType() {
        return this.smartVideoType;
    }

    public final Map<String, String> getSvExtra() {
        return this.svExtra;
    }

    public final String getSvRecommendTemplateList() {
        return this.svRecommendTemplateList;
    }

    public final List<MediaModel> getSvSelectedMedia() {
        return this.svSelectedMedia;
    }

    public final String getSvSelectedTemplate() {
        return this.svSelectedTemplate;
    }

    public final List<SVMediaItem> getSvSelectedTemplateMediaItemList() {
        return this.svSelectedTemplateMediaItemList;
    }

    public final String getSvSelectedTemplateTextItemList() {
        return this.svSelectedTemplateTextItemList;
    }

    public SmartVideoModel() {
        this(new ArrayList(), new LinkedHashMap(), null, null, new ArrayList(), null, -1, false);
    }

    public final void setSmartVideoMusicHasChanged(boolean z) {
        this.smartVideoMusicHasChanged = z;
    }

    public final void setSmartVideoType(int i) {
        this.smartVideoType = i;
    }

    public final void setSvRecommendTemplateList(String str) {
        this.svRecommendTemplateList = str;
    }

    public final void setSvSelectedTemplate(String str) {
        this.svSelectedTemplate = str;
    }

    public final void setSvSelectedTemplateTextItemList(String str) {
        this.svSelectedTemplateTextItemList = str;
    }

    public final void setSvExtra(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.svExtra = map;
    }

    public final void setSvSelectedMedia(List<MediaModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.svSelectedMedia = list;
    }

    public final void setSvSelectedTemplateMediaItemList(List<SVMediaItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.svSelectedTemplateMediaItemList = list;
    }

    public SmartVideoModel(List<MediaModel> svSelectedMedia, Map<String, String> svExtra, String str, String str2, List<SVMediaItem> svSelectedTemplateMediaItemList, String str3, int i, boolean z) {
        Intrinsics.checkNotNullParameter(svSelectedMedia, "svSelectedMedia");
        Intrinsics.checkNotNullParameter(svExtra, "svExtra");
        Intrinsics.checkNotNullParameter(svSelectedTemplateMediaItemList, "svSelectedTemplateMediaItemList");
        this.svSelectedMedia = svSelectedMedia;
        this.svExtra = svExtra;
        this.svRecommendTemplateList = str;
        this.svSelectedTemplate = str2;
        this.svSelectedTemplateMediaItemList = svSelectedTemplateMediaItemList;
        this.svSelectedTemplateTextItemList = str3;
        this.smartVideoType = i;
        this.smartVideoMusicHasChanged = z;
    }
}
