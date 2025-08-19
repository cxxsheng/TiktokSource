package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.CreationModel;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class CreationModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<CreationModel> CREATOR = new Parcelable.Creator<CreationModel>() { // from class: X.0Fm2
        @Override // android.os.Parcelable.Creator
        public final CreationModel[] newArray(int i) {
            return new CreationModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CreationModel createFromParcel(Parcel parcel) {
            Integer numValueOf;
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            String string;
            String string2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Integer numValueOf2 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            int i2 = 0;
            for (int i3 = 0; i3 != i; i3++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            boolean z3 = true;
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
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() == 0) {
                    z3 = false;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            }
            int i4 = parcel.readInt();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(i4);
            while (true) {
                string = parcel.readString();
                string2 = parcel.readString();
                if (i2 == i4) {
                    break;
                }
                linkedHashMap2.put(string, string2);
                i2++;
            }
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            return new CreationModel(numValueOf, linkedHashMap, boolValueOf, boolValueOf2, string3, string4, boolValueOf3, linkedHashMap2, string, string2, numValueOf2, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("album_config_draft_string")
    public String albumConfigDraftString;

    @SerializedName("anchor_publish_alllist_biz_map")
    public String anchorPublishAlllistBizMap;

    @SerializedName("bizData_config_draft_string")
    public String bizdataConfigDraftString;

    @SerializedName("camera_config_draft_string")
    public String cameraConfigDraftString;

    @SerializedName("create_aweme_params")
    public Map<String, String> createAwemeParams;

    @SerializedName("creation_mode")
    public Integer creationMode;

    @SerializedName("data_config_draft_string")
    public String dataConfigDraftString;

    @SerializedName("disable_add_video")
    public Boolean disableAddVideo;

    @SerializedName("disable_resource_add")
    public Boolean disableResourceAdd;

    @SerializedName("disable_resource_remove")
    public Boolean disableResourceRemove;

    @SerializedName("exchange_red_packet")
    public Map<String, String> exchangeRedPacket;

    @SerializedName("feature_config_draft_string")
    public String featureConfigDraftString;

    @SerializedName("flow_config_draft_string")
    public String flowConfigDraftString;

    @SerializedName("infini_editor_config_draft_string")
    public String infiniEditorConfigDraftString;

    @SerializedName("memory_type")
    public Integer memoryType;

    @SerializedName("passthough_effect_id")
    public String passthoughEffectId;

    @SerializedName("passthough_original_effect_id")
    public String passthoughOriginalEffectId;

    @SerializedName("preset_track_params_for_events")
    public String presetTrackParamsForEvents;

    @SerializedName("publish_config_draft_string")
    public String publishConfigDraftString;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.creationMode;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Map<String, String> map = this.createAwemeParams;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        Boolean bool = this.disableResourceAdd;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.disableResourceRemove;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.passthoughEffectId);
        dest.writeString(this.passthoughOriginalEffectId);
        Boolean bool3 = this.disableAddVideo;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Map<String, String> map2 = this.exchangeRedPacket;
        dest.writeInt(map2.size());
        for (Map.Entry<String, String> entry2 : map2.entrySet()) {
            dest.writeString(entry2.getKey());
            dest.writeString(entry2.getValue());
        }
        dest.writeString(this.featureConfigDraftString);
        dest.writeString(this.flowConfigDraftString);
        Integer num2 = this.memoryType;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.presetTrackParamsForEvents);
        dest.writeString(this.albumConfigDraftString);
        dest.writeString(this.bizdataConfigDraftString);
        dest.writeString(this.cameraConfigDraftString);
        dest.writeString(this.dataConfigDraftString);
        dest.writeString(this.infiniEditorConfigDraftString);
        dest.writeString(this.publishConfigDraftString);
        dest.writeString(this.anchorPublishAlllistBizMap);
    }

    public final String getAlbumConfigDraftString() {
        return this.albumConfigDraftString;
    }

    public final String getAnchorPublishAlllistBizMap() {
        return this.anchorPublishAlllistBizMap;
    }

    public final String getBizdataConfigDraftString() {
        return this.bizdataConfigDraftString;
    }

    public final String getCameraConfigDraftString() {
        return this.cameraConfigDraftString;
    }

    public final Map<String, String> getCreateAwemeParams() {
        return this.createAwemeParams;
    }

    public final Integer getCreationMode() {
        return this.creationMode;
    }

    public final String getDataConfigDraftString() {
        return this.dataConfigDraftString;
    }

    public final Boolean getDisableAddVideo() {
        return this.disableAddVideo;
    }

    public final Boolean getDisableResourceAdd() {
        return this.disableResourceAdd;
    }

    public final Boolean getDisableResourceRemove() {
        return this.disableResourceRemove;
    }

    public final Map<String, String> getExchangeRedPacket() {
        return this.exchangeRedPacket;
    }

    public final String getFeatureConfigDraftString() {
        return this.featureConfigDraftString;
    }

    public final String getFlowConfigDraftString() {
        return this.flowConfigDraftString;
    }

    public final String getInfiniEditorConfigDraftString() {
        return this.infiniEditorConfigDraftString;
    }

    public final Integer getMemoryType() {
        return this.memoryType;
    }

    public final String getPassthoughEffectId() {
        return this.passthoughEffectId;
    }

    public final String getPassthoughOriginalEffectId() {
        return this.passthoughOriginalEffectId;
    }

    public final String getPresetTrackParamsForEvents() {
        return this.presetTrackParamsForEvents;
    }

    public final String getPublishConfigDraftString() {
        return this.publishConfigDraftString;
    }

    public CreationModel() {
        this(null, new LinkedHashMap(), null, null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAlbumConfigDraftString(String str) {
        this.albumConfigDraftString = str;
    }

    public final void setAnchorPublishAlllistBizMap(String str) {
        this.anchorPublishAlllistBizMap = str;
    }

    public final void setBizdataConfigDraftString(String str) {
        this.bizdataConfigDraftString = str;
    }

    public final void setCameraConfigDraftString(String str) {
        this.cameraConfigDraftString = str;
    }

    public final void setCreationMode(Integer num) {
        this.creationMode = num;
    }

    public final void setDataConfigDraftString(String str) {
        this.dataConfigDraftString = str;
    }

    public final void setDisableAddVideo(Boolean bool) {
        this.disableAddVideo = bool;
    }

    public final void setDisableResourceAdd(Boolean bool) {
        this.disableResourceAdd = bool;
    }

    public final void setDisableResourceRemove(Boolean bool) {
        this.disableResourceRemove = bool;
    }

    public final void setFeatureConfigDraftString(String str) {
        this.featureConfigDraftString = str;
    }

    public final void setFlowConfigDraftString(String str) {
        this.flowConfigDraftString = str;
    }

    public final void setInfiniEditorConfigDraftString(String str) {
        this.infiniEditorConfigDraftString = str;
    }

    public final void setMemoryType(Integer num) {
        this.memoryType = num;
    }

    public final void setPassthoughEffectId(String str) {
        this.passthoughEffectId = str;
    }

    public final void setPassthoughOriginalEffectId(String str) {
        this.passthoughOriginalEffectId = str;
    }

    public final void setPresetTrackParamsForEvents(String str) {
        this.presetTrackParamsForEvents = str;
    }

    public final void setPublishConfigDraftString(String str) {
        this.publishConfigDraftString = str;
    }

    public final void setCreateAwemeParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.createAwemeParams = map;
    }

    public final void setExchangeRedPacket(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.exchangeRedPacket = map;
    }

    public CreationModel(Integer num, Map<String, String> createAwemeParams, Boolean bool, Boolean bool2, String str, String str2, Boolean bool3, Map<String, String> exchangeRedPacket, String str3, String str4, Integer num2, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        Intrinsics.checkNotNullParameter(createAwemeParams, "createAwemeParams");
        Intrinsics.checkNotNullParameter(exchangeRedPacket, "exchangeRedPacket");
        this.creationMode = num;
        this.createAwemeParams = createAwemeParams;
        this.disableResourceAdd = bool;
        this.disableResourceRemove = bool2;
        this.passthoughEffectId = str;
        this.passthoughOriginalEffectId = str2;
        this.disableAddVideo = bool3;
        this.exchangeRedPacket = exchangeRedPacket;
        this.featureConfigDraftString = str3;
        this.flowConfigDraftString = str4;
        this.memoryType = num2;
        this.presetTrackParamsForEvents = str5;
        this.albumConfigDraftString = str6;
        this.bizdataConfigDraftString = str7;
        this.cameraConfigDraftString = str8;
        this.dataConfigDraftString = str9;
        this.infiniEditorConfigDraftString = str10;
        this.publishConfigDraftString = str11;
        this.anchorPublishAlllistBizMap = str12;
    }
}
