package com.ss.ugc.aweme.creation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.Activity;
import com.ss.ugc.aweme.creation.ApiParameterAppender;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DyliteRedPacket;
import com.ss.ugc.aweme.creation.FriendStoryEntranceType;
import com.ss.ugc.aweme.creation.IMInfo;
import com.ss.ugc.aweme.creation.PoiInfo;
import com.ss.ugc.aweme.creation.TmpChunJieConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class BizData implements Parcelable, Serializable {
    public static final Parcelable.Creator<BizData> CREATOR = new Parcelable.Creator<BizData>() { // from class: X.0GtI
        @Override // android.os.Parcelable.Creator
        public final BizData[] newArray(int i) {
            return new BizData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BizData createFromParcel(Parcel parcel) {
            Integer numValueOf;
            boolean z;
            Boolean boolValueOf;
            Integer numValueOf2;
            Integer numValueOf3;
            boolean z2;
            Boolean boolValueOf2;
            boolean z3;
            Boolean boolValueOf3;
            Integer numValueOf4;
            boolean z4;
            Boolean boolValueOf4;
            FriendStoryEntranceType friendStoryEntranceTypeValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            String string3 = parcel.readString();
            int i3 = parcel.readInt();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                linkedHashMap2.put(parcel.readString(), parcel.readString());
            }
            Activity activity = (Activity) parcel.readParcelable(BizData.class.getClassLoader());
            String string4 = parcel.readString();
            PoiInfo poiInfo = (PoiInfo) parcel.readParcelable(BizData.class.getClassLoader());
            IMInfo iMInfo = (IMInfo) parcel.readParcelable(BizData.class.getClassLoader());
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            int i5 = parcel.readInt();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                linkedHashMap3.put(parcel.readString(), parcel.readString());
            }
            String string8 = parcel.readString();
            String string9 = parcel.readString();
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
            String string10 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            int i7 = parcel.readInt();
            LinkedHashMap linkedHashMap4 = new LinkedHashMap(i7);
            for (int i8 = 0; i8 != i7; i8++) {
                linkedHashMap4.put(parcel.readString(), parcel.readString());
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            String string11 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            }
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf4 = null;
            } else {
                numValueOf4 = Integer.valueOf(parcel.readInt());
            }
            TmpChunJieConfig tmpChunJieConfig = (TmpChunJieConfig) parcel.readParcelable(BizData.class.getClassLoader());
            DyliteRedPacket dyliteRedPacket = (DyliteRedPacket) parcel.readParcelable(BizData.class.getClassLoader());
            String string14 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf4 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolValueOf4 = Boolean.valueOf(z4);
            }
            String string15 = parcel.readString();
            if (parcel.readInt() == 0) {
                friendStoryEntranceTypeValueOf = null;
            } else {
                friendStoryEntranceTypeValueOf = FriendStoryEntranceType.valueOf(parcel.readString());
            }
            return new BizData(string, string2, linkedHashMap, string3, linkedHashMap2, activity, string4, poiInfo, iMInfo, string5, numValueOf, string6, string7, linkedHashMap3, string8, string9, arrayListCreateStringArrayList, boolValueOf, string10, numValueOf2, numValueOf3, linkedHashMap4, boolValueOf2, string11, boolValueOf3, string12, string13, numValueOf4, tmpChunJieConfig, dyliteRedPacket, string14, boolValueOf4, string15, friendStoryEntranceTypeValueOf, (ApiParameterAppender) parcel.readParcelable(BizData.class.getClassLoader()));
        }
    };

    @SerializedName("activity")
    public Activity activity;

    @SerializedName("api_parameter_appender")
    public ApiParameterAppender apiParameterAppender;

    @SerializedName("category_da")
    public Integer categoryDa;

    @SerializedName("chun_jie_config")
    public TmpChunJieConfig chunJieConfig;

    @SerializedName("cold_start_play_cnt")
    public Integer coldStartPlayCnt;

    @SerializedName("content_source")
    public String contentSource;

    @SerializedName("content_type")
    public String contentType;

    @SerializedName("core_track_params")
    public Map<String, String> coreTrackParams;

    @SerializedName("create_aweme_params")
    public Map<String, String> createAwemeParams;

    @SerializedName("creation_id")
    public String creationId;

    @SerializedName("custom_track_params_string")
    public String customTrackParamsString;

    @SerializedName("dy_lite_red_packet")
    public DyliteRedPacket dyLiteRedPacket;

    @SerializedName("edit_disable_next_step")
    public Boolean editDisableNextStep;

    @SerializedName("enter_from")
    public String enterFrom;

    @SerializedName("enter_method")
    public String enterMethod;

    @SerializedName("frames_task_ID")
    public String framesTaskId;

    @SerializedName("friend_story_entrance")
    public FriendStoryEntranceType friendStoryEntrance;

    @SerializedName("from_group_id")
    public String fromGroupId;

    @SerializedName("from_special_plus")
    public Boolean fromSpecialPlus;

    @SerializedName("im")
    public IMInfo im;

    @SerializedName("image_aweme_type")
    public Integer imageAwemeType;

    @SerializedName("moment_camera_frame_ratio")
    public String momentCameraFrameRatio;

    @SerializedName("music_publish_from")
    public String musicPublishFrom;

    @SerializedName("need_upload_audio_frames")
    public Boolean needUploadAudioFrames;

    @SerializedName("need_upload_original_frames")
    public Boolean needUploadOriginalFrames;

    @SerializedName("original_frames_array")
    public List<String> originalFramesArray;

    @SerializedName("pass_through")
    public Map<String, String> passThrough;

    @SerializedName("poi")
    public PoiInfo poi;

    @SerializedName("preset_track_params")
    public String presetTrackParams;

    @SerializedName("publish_track_json")
    public Map<String, String> publishTrackJson;

    @SerializedName("react_id")
    public String reactId;

    @SerializedName("shoot_enter_from")
    public String shootEnterFrom;

    @SerializedName("shoot_enter_method")
    public String shootEnterMethod;

    @SerializedName("shoot_way")
    public String shootWay;

    @SerializedName("video_aweme_type")
    public Integer videoAwemeType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.shootWay);
        dest.writeString(this.enterFrom);
        Map<String, String> map = this.coreTrackParams;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        dest.writeString(this.customTrackParamsString);
        Map<String, String> map2 = this.createAwemeParams;
        dest.writeInt(map2.size());
        for (Map.Entry<String, String> entry2 : map2.entrySet()) {
            dest.writeString(entry2.getKey());
            dest.writeString(entry2.getValue());
        }
        dest.writeParcelable(this.activity, i);
        dest.writeString(this.reactId);
        dest.writeParcelable(this.poi, i);
        dest.writeParcelable(this.im, i);
        dest.writeString(this.contentType);
        Integer num = this.categoryDa;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.creationId);
        dest.writeString(this.enterMethod);
        Map<String, String> map3 = this.passThrough;
        dest.writeInt(map3.size());
        for (Map.Entry<String, String> entry3 : map3.entrySet()) {
            dest.writeString(entry3.getKey());
            dest.writeString(entry3.getValue());
        }
        dest.writeString(this.contentSource);
        dest.writeString(this.momentCameraFrameRatio);
        dest.writeStringList(this.originalFramesArray);
        Boolean bool = this.needUploadOriginalFrames;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.framesTaskId);
        Integer num2 = this.videoAwemeType;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Integer num3 = this.imageAwemeType;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        Map<String, String> map4 = this.publishTrackJson;
        dest.writeInt(map4.size());
        for (Map.Entry<String, String> entry4 : map4.entrySet()) {
            dest.writeString(entry4.getKey());
            dest.writeString(entry4.getValue());
        }
        Boolean bool2 = this.needUploadAudioFrames;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.shootEnterFrom);
        Boolean bool3 = this.fromSpecialPlus;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.fromGroupId);
        dest.writeString(this.shootEnterMethod);
        Integer num4 = this.coldStartPlayCnt;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
        dest.writeParcelable(this.chunJieConfig, i);
        dest.writeParcelable(this.dyLiteRedPacket, i);
        dest.writeString(this.musicPublishFrom);
        Boolean bool4 = this.editDisableNextStep;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.presetTrackParams);
        FriendStoryEntranceType friendStoryEntranceType = this.friendStoryEntrance;
        if (friendStoryEntranceType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(friendStoryEntranceType.name());
        }
        dest.writeParcelable(this.apiParameterAppender, i);
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final ApiParameterAppender getApiParameterAppender() {
        return this.apiParameterAppender;
    }

    public final Integer getCategoryDa() {
        return this.categoryDa;
    }

    public final TmpChunJieConfig getChunJieConfig() {
        return this.chunJieConfig;
    }

    public final Integer getColdStartPlayCnt() {
        return this.coldStartPlayCnt;
    }

    public final String getContentSource() {
        return this.contentSource;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final Map<String, String> getCoreTrackParams() {
        return this.coreTrackParams;
    }

    public final Map<String, String> getCreateAwemeParams() {
        return this.createAwemeParams;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final String getCustomTrackParamsString() {
        return this.customTrackParamsString;
    }

    public final DyliteRedPacket getDyLiteRedPacket() {
        return this.dyLiteRedPacket;
    }

    public final Boolean getEditDisableNextStep() {
        return this.editDisableNextStep;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getFramesTaskId() {
        return this.framesTaskId;
    }

    public final FriendStoryEntranceType getFriendStoryEntrance() {
        return this.friendStoryEntrance;
    }

    public final String getFromGroupId() {
        return this.fromGroupId;
    }

    public final Boolean getFromSpecialPlus() {
        return this.fromSpecialPlus;
    }

    public final IMInfo getIm() {
        return this.im;
    }

    public final Integer getImageAwemeType() {
        return this.imageAwemeType;
    }

    public final String getMomentCameraFrameRatio() {
        return this.momentCameraFrameRatio;
    }

    public final String getMusicPublishFrom() {
        return this.musicPublishFrom;
    }

    public final Boolean getNeedUploadAudioFrames() {
        return this.needUploadAudioFrames;
    }

    public final Boolean getNeedUploadOriginalFrames() {
        return this.needUploadOriginalFrames;
    }

    public final List<String> getOriginalFramesArray() {
        return this.originalFramesArray;
    }

    public final Map<String, String> getPassThrough() {
        return this.passThrough;
    }

    public final PoiInfo getPoi() {
        return this.poi;
    }

    public final String getPresetTrackParams() {
        return this.presetTrackParams;
    }

    public final Map<String, String> getPublishTrackJson() {
        return this.publishTrackJson;
    }

    public final String getReactId() {
        return this.reactId;
    }

    public final String getShootEnterFrom() {
        return this.shootEnterFrom;
    }

    public final String getShootEnterMethod() {
        return this.shootEnterMethod;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final Integer getVideoAwemeType() {
        return this.videoAwemeType;
    }

    public BizData() {
        this(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setActivity(Activity activity) {
        this.activity = activity;
    }

    public final void setApiParameterAppender(ApiParameterAppender apiParameterAppender) {
        this.apiParameterAppender = apiParameterAppender;
    }

    public final void setCategoryDa(Integer num) {
        this.categoryDa = num;
    }

    public final void setChunJieConfig(TmpChunJieConfig tmpChunJieConfig) {
        this.chunJieConfig = tmpChunJieConfig;
    }

    public final void setColdStartPlayCnt(Integer num) {
        this.coldStartPlayCnt = num;
    }

    public final void setContentSource(String str) {
        this.contentSource = str;
    }

    public final void setContentType(String str) {
        this.contentType = str;
    }

    public final void setCreationId(String str) {
        this.creationId = str;
    }

    public final void setCustomTrackParamsString(String str) {
        this.customTrackParamsString = str;
    }

    public final void setDyLiteRedPacket(DyliteRedPacket dyliteRedPacket) {
        this.dyLiteRedPacket = dyliteRedPacket;
    }

    public final void setEditDisableNextStep(Boolean bool) {
        this.editDisableNextStep = bool;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setFramesTaskId(String str) {
        this.framesTaskId = str;
    }

    public final void setFriendStoryEntrance(FriendStoryEntranceType friendStoryEntranceType) {
        this.friendStoryEntrance = friendStoryEntranceType;
    }

    public final void setFromGroupId(String str) {
        this.fromGroupId = str;
    }

    public final void setFromSpecialPlus(Boolean bool) {
        this.fromSpecialPlus = bool;
    }

    public final void setIm(IMInfo iMInfo) {
        this.im = iMInfo;
    }

    public final void setImageAwemeType(Integer num) {
        this.imageAwemeType = num;
    }

    public final void setMomentCameraFrameRatio(String str) {
        this.momentCameraFrameRatio = str;
    }

    public final void setMusicPublishFrom(String str) {
        this.musicPublishFrom = str;
    }

    public final void setNeedUploadAudioFrames(Boolean bool) {
        this.needUploadAudioFrames = bool;
    }

    public final void setNeedUploadOriginalFrames(Boolean bool) {
        this.needUploadOriginalFrames = bool;
    }

    public final void setPoi(PoiInfo poiInfo) {
        this.poi = poiInfo;
    }

    public final void setPresetTrackParams(String str) {
        this.presetTrackParams = str;
    }

    public final void setReactId(String str) {
        this.reactId = str;
    }

    public final void setShootEnterFrom(String str) {
        this.shootEnterFrom = str;
    }

    public final void setShootEnterMethod(String str) {
        this.shootEnterMethod = str;
    }

    public final void setShootWay(String str) {
        this.shootWay = str;
    }

    public final void setVideoAwemeType(Integer num) {
        this.videoAwemeType = num;
    }

    public final void setCoreTrackParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.coreTrackParams = map;
    }

    public final void setCreateAwemeParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.createAwemeParams = map;
    }

    public final void setOriginalFramesArray(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.originalFramesArray = list;
    }

    public final void setPassThrough(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.passThrough = map;
    }

    public final void setPublishTrackJson(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.publishTrackJson = map;
    }

    public BizData(String str, String str2, Map<String, String> coreTrackParams, String str3, Map<String, String> createAwemeParams, Activity activity, String str4, PoiInfo poiInfo, IMInfo iMInfo, String str5, Integer num, String str6, String str7, Map<String, String> passThrough, String str8, String str9, List<String> originalFramesArray, Boolean bool, String str10, Integer num2, Integer num3, Map<String, String> publishTrackJson, Boolean bool2, String str11, Boolean bool3, String str12, String str13, Integer num4, TmpChunJieConfig tmpChunJieConfig, DyliteRedPacket dyliteRedPacket, String str14, Boolean bool4, String str15, FriendStoryEntranceType friendStoryEntranceType, ApiParameterAppender apiParameterAppender) {
        Intrinsics.checkNotNullParameter(coreTrackParams, "coreTrackParams");
        Intrinsics.checkNotNullParameter(createAwemeParams, "createAwemeParams");
        Intrinsics.checkNotNullParameter(passThrough, "passThrough");
        Intrinsics.checkNotNullParameter(originalFramesArray, "originalFramesArray");
        Intrinsics.checkNotNullParameter(publishTrackJson, "publishTrackJson");
        this.shootWay = str;
        this.enterFrom = str2;
        this.coreTrackParams = coreTrackParams;
        this.customTrackParamsString = str3;
        this.createAwemeParams = createAwemeParams;
        this.activity = activity;
        this.reactId = str4;
        this.poi = poiInfo;
        this.im = iMInfo;
        this.contentType = str5;
        this.categoryDa = num;
        this.creationId = str6;
        this.enterMethod = str7;
        this.passThrough = passThrough;
        this.contentSource = str8;
        this.momentCameraFrameRatio = str9;
        this.originalFramesArray = originalFramesArray;
        this.needUploadOriginalFrames = bool;
        this.framesTaskId = str10;
        this.videoAwemeType = num2;
        this.imageAwemeType = num3;
        this.publishTrackJson = publishTrackJson;
        this.needUploadAudioFrames = bool2;
        this.shootEnterFrom = str11;
        this.fromSpecialPlus = bool3;
        this.fromGroupId = str12;
        this.shootEnterMethod = str13;
        this.coldStartPlayCnt = num4;
        this.chunJieConfig = tmpChunJieConfig;
        this.dyLiteRedPacket = dyliteRedPacket;
        this.musicPublishFrom = str14;
        this.editDisableNextStep = bool4;
        this.presetTrackParams = str15;
        this.friendStoryEntrance = friendStoryEntranceType;
        this.apiParameterAppender = apiParameterAppender;
    }
}
