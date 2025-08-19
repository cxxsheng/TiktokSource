package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.ShootModel;
import com.ss.ugc.aweme.creative.ShootPic2VideoInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class ShootModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<ShootModel> CREATOR = new Parcelable.Creator<ShootModel>() { // from class: X.0Fta
        @Override // android.os.Parcelable.Creator
        public final ShootModel[] newArray(int i) {
            return new ShootModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ShootModel createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(ShootModel.class.getClassLoader()));
            }
            String string = parcel.readString();
            int i3 = parcel.readInt();
            ShootPic2VideoInfo shootPic2VideoInfo = (ShootPic2VideoInfo) parcel.readParcelable(ShootModel.class.getClassLoader());
            String string2 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            String string3 = parcel.readString();
            int i4 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i4);
            for (int i5 = 0; i5 != i4; i5++) {
                arrayList2.add(Integer.valueOf(parcel.readInt()));
            }
            return new ShootModel(arrayList, string, i3, shootPic2VideoInfo, string2, arrayListCreateStringArrayList, boolValueOf, string3, arrayList2, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("ar_text")
    public List<String> arText;

    @SerializedName("camera_ids")
    public String cameraIds;

    @SerializedName("camera_lens_info")
    public List<String> cameraLensInfo;

    @SerializedName("count_down_modes")
    public List<Integer> countDownModes;

    @SerializedName("cur_filer_labels")
    public String curFilerLabels;

    @SerializedName("cur_filter_ids")
    public String curFilterIds;

    @SerializedName("customized_business_extra")
    public String customizedBusinessExtra;

    @SerializedName("customized_prop_icon_path")
    public String customizedPropIconPath;

    @SerializedName("customized_prop_id")
    public String customizedPropId;

    @SerializedName("customized_prop_path")
    public String customizedPropPath;

    @SerializedName("diy_type")
    public String diyType;

    @SerializedName("last_camera_position")
    public int lastCameraPosition;

    @SerializedName("message_bubble_text")
    public List<String> messageBubbleText;

    @SerializedName("pic2video_source")
    public String pic2videoSource;

    @SerializedName("pic2video_text")
    public ShootPic2VideoInfo pic2videoText;

    @SerializedName("segment")
    public List<FragmentInfo> segment;

    @SerializedName("sticker_id")
    public String stickerId;

    @SerializedName("support_retake")
    public Boolean supportRetake;

    @SerializedName("template_prop_id")
    public String templatePropId;

    @SerializedName("video_segmentsDesc")
    public String videoSegmentsdesc;

    @SerializedName("video_speed")
    public String videoSpeed;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<FragmentInfo> list = this.segment;
        dest.writeInt(list.size());
        Iterator<FragmentInfo> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeString(this.videoSegmentsdesc);
        dest.writeInt(this.lastCameraPosition);
        dest.writeParcelable(this.pic2videoText, i);
        dest.writeString(this.stickerId);
        dest.writeStringList(this.cameraLensInfo);
        Boolean bool = this.supportRetake;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
        dest.writeString(this.pic2videoSource);
        List<Integer> list2 = this.countDownModes;
        dest.writeInt(list2.size());
        Iterator<Integer> it2 = list2.iterator();
        while (it2.hasNext()) {
            dest.writeInt(it2.next().intValue());
        }
        dest.writeString(this.curFilerLabels);
        dest.writeString(this.curFilterIds);
        dest.writeString(this.videoSpeed);
        dest.writeString(this.cameraIds);
        dest.writeStringList(this.messageBubbleText);
        dest.writeStringList(this.arText);
        dest.writeString(this.templatePropId);
        dest.writeString(this.customizedPropId);
        dest.writeString(this.customizedPropIconPath);
        dest.writeString(this.customizedPropPath);
        dest.writeString(this.diyType);
        dest.writeString(this.customizedBusinessExtra);
    }

    public final List<String> getArText() {
        return this.arText;
    }

    public final String getCameraIds() {
        return this.cameraIds;
    }

    public final List<String> getCameraLensInfo() {
        return this.cameraLensInfo;
    }

    public final List<Integer> getCountDownModes() {
        return this.countDownModes;
    }

    public final String getCurFilerLabels() {
        return this.curFilerLabels;
    }

    public final String getCurFilterIds() {
        return this.curFilterIds;
    }

    public final String getCustomizedBusinessExtra() {
        return this.customizedBusinessExtra;
    }

    public final String getCustomizedPropIconPath() {
        return this.customizedPropIconPath;
    }

    public final String getCustomizedPropId() {
        return this.customizedPropId;
    }

    public final String getCustomizedPropPath() {
        return this.customizedPropPath;
    }

    public final String getDiyType() {
        return this.diyType;
    }

    public final int getLastCameraPosition() {
        return this.lastCameraPosition;
    }

    public final List<String> getMessageBubbleText() {
        return this.messageBubbleText;
    }

    public final String getPic2videoSource() {
        return this.pic2videoSource;
    }

    public final ShootPic2VideoInfo getPic2videoText() {
        return this.pic2videoText;
    }

    public final List<FragmentInfo> getSegment() {
        return this.segment;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final Boolean getSupportRetake() {
        return this.supportRetake;
    }

    public final String getTemplatePropId() {
        return this.templatePropId;
    }

    public final String getVideoSegmentsdesc() {
        return this.videoSegmentsdesc;
    }

    public final String getVideoSpeed() {
        return this.videoSpeed;
    }

    public ShootModel() {
        this(new ArrayList(), null, 0, null, null, new ArrayList(), null, null, new ArrayList(), null, null, null, null, new ArrayList(), new ArrayList(), null, null, null, null, null, null);
    }

    public final void setCameraIds(String str) {
        this.cameraIds = str;
    }

    public final void setCurFilerLabels(String str) {
        this.curFilerLabels = str;
    }

    public final void setCurFilterIds(String str) {
        this.curFilterIds = str;
    }

    public final void setCustomizedBusinessExtra(String str) {
        this.customizedBusinessExtra = str;
    }

    public final void setCustomizedPropIconPath(String str) {
        this.customizedPropIconPath = str;
    }

    public final void setCustomizedPropId(String str) {
        this.customizedPropId = str;
    }

    public final void setCustomizedPropPath(String str) {
        this.customizedPropPath = str;
    }

    public final void setDiyType(String str) {
        this.diyType = str;
    }

    public final void setLastCameraPosition(int i) {
        this.lastCameraPosition = i;
    }

    public final void setPic2videoSource(String str) {
        this.pic2videoSource = str;
    }

    public final void setPic2videoText(ShootPic2VideoInfo shootPic2VideoInfo) {
        this.pic2videoText = shootPic2VideoInfo;
    }

    public final void setStickerId(String str) {
        this.stickerId = str;
    }

    public final void setSupportRetake(Boolean bool) {
        this.supportRetake = bool;
    }

    public final void setTemplatePropId(String str) {
        this.templatePropId = str;
    }

    public final void setVideoSegmentsdesc(String str) {
        this.videoSegmentsdesc = str;
    }

    public final void setVideoSpeed(String str) {
        this.videoSpeed = str;
    }

    public final void setArText(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.arText = list;
    }

    public final void setCameraLensInfo(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.cameraLensInfo = list;
    }

    public final void setCountDownModes(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.countDownModes = list;
    }

    public final void setMessageBubbleText(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.messageBubbleText = list;
    }

    public final void setSegment(List<FragmentInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.segment = list;
    }

    public ShootModel(List<FragmentInfo> segment, String str, int i, ShootPic2VideoInfo shootPic2VideoInfo, String str2, List<String> cameraLensInfo, Boolean bool, String str3, List<Integer> countDownModes, String str4, String str5, String str6, String str7, List<String> messageBubbleText, List<String> arText, String str8, String str9, String str10, String str11, String str12, String str13) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(cameraLensInfo, "cameraLensInfo");
        Intrinsics.checkNotNullParameter(countDownModes, "countDownModes");
        Intrinsics.checkNotNullParameter(messageBubbleText, "messageBubbleText");
        Intrinsics.checkNotNullParameter(arText, "arText");
        this.segment = segment;
        this.videoSegmentsdesc = str;
        this.lastCameraPosition = i;
        this.pic2videoText = shootPic2VideoInfo;
        this.stickerId = str2;
        this.cameraLensInfo = cameraLensInfo;
        this.supportRetake = bool;
        this.pic2videoSource = str3;
        this.countDownModes = countDownModes;
        this.curFilerLabels = str4;
        this.curFilterIds = str5;
        this.videoSpeed = str6;
        this.cameraIds = str7;
        this.messageBubbleText = messageBubbleText;
        this.arText = arText;
        this.templatePropId = str8;
        this.customizedPropId = str9;
        this.customizedPropIconPath = str10;
        this.customizedPropPath = str11;
        this.diyType = str12;
        this.customizedBusinessExtra = str13;
    }
}
