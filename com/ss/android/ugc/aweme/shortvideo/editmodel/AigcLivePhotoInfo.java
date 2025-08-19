package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.LoraAigcLivePhotoInfoExtra;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcLivePhotoInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcLivePhotoInfo> CREATOR = new Parcelable.Creator<AigcLivePhotoInfo>() { // from class: X.0GI4
        @Override // android.os.Parcelable.Creator
        public final AigcLivePhotoInfo[] newArray(int i) {
            return new AigcLivePhotoInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcLivePhotoInfo createFromParcel(Parcel parcel) {
            boolean z;
            ArrayList arrayList;
            boolean z2;
            boolean z3;
            boolean z4;
            LoraAigcLivePhotoInfoExtra loraAigcLivePhotoInfoExtraCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i2 = parcel.readInt();
            Effect effect = (Effect) parcel.readParcelable(AigcLivePhotoInfo.class.getClassLoader());
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string3 = parcel.readString();
            LinkedHashMap linkedHashMap = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i5 = parcel.readInt();
                arrayList = new ArrayList(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    arrayList.add(AIGenerationLivePhotoInfo.CREATOR.createFromParcel(parcel));
                }
            }
            int i7 = parcel.readInt();
            String string4 = parcel.readString();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (parcel.readInt() == 0) {
                loraAigcLivePhotoInfoExtraCreateFromParcel = null;
            } else {
                loraAigcLivePhotoInfoExtraCreateFromParcel = LoraAigcLivePhotoInfoExtra.CREATOR.createFromParcel(parcel);
            }
            LoraAigcLivePhotoInfoExtra loraAigcLivePhotoInfoExtra = loraAigcLivePhotoInfoExtraCreateFromParcel;
            if (parcel.readInt() != 0) {
                int i8 = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i8);
                for (int i9 = 0; i9 != i8; i9++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
            }
            return new AigcLivePhotoInfo(i, string, string2, i2, effect, i3, i4, z, string3, arrayList, i7, string4, z2, z3, z4, loraAigcLivePhotoInfoExtra, linkedHashMap);
        }
    };

    @SerializedName("ai_type")
    public int aiType;

    @SerializedName("draft_is_auto_update")
    public boolean draftIsAutoUpdate;

    @SerializedName("effect")
    public Effect effect;

    @SerializedName("estimated_minutes")
    public int estimatedMinutes;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @SerializedName("from_task_id")
    public String fromTaskId;

    @SerializedName("aigc_requesting_use_erase")
    public boolean isAigcRequestingUseErase;

    @SerializedName("aigc_requesting_use_expand")
    public boolean isAigcRequestingUseExpand;

    @SerializedName("is_sync_to_async")
    public boolean isSyncToAsync;

    @SerializedName("live_photo_result")
    public List<AIGenerationLivePhotoInfo> livePhotoResult;

    @SerializedName("lora_aigc_info_extra")
    public LoraAigcLivePhotoInfoExtra loraAigcInfoExtra;

    @SerializedName("mode")
    public int mode;

    @SerializedName("original_image")
    public String originalImage;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("task_id")
    public String taskId;

    @SerializedName("task_progress")
    public int taskProgress;

    @SerializedName("task_status")
    public int taskStatus;

    public final AigcLivePhotoInfo copy(int i, String str, String str2, int i2, Effect effect, int i3, int i4, boolean z, String str3, List<AIGenerationLivePhotoInfo> list, int i5, String str4, boolean z2, boolean z3, boolean z4, LoraAigcLivePhotoInfoExtra loraAigcLivePhotoInfoExtra, Map<String, String> map) {
        return new AigcLivePhotoInfo(i, str, str2, i2, effect, i3, i4, z, str3, list, i5, str4, z2, z3, z4, loraAigcLivePhotoInfoExtra, map);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcLivePhotoInfo)) {
            return false;
        }
        AigcLivePhotoInfo aigcLivePhotoInfo = (AigcLivePhotoInfo) obj;
        return this.mode == aigcLivePhotoInfo.mode && Intrinsics.areEqual(this.fromTaskId, aigcLivePhotoInfo.fromTaskId) && Intrinsics.areEqual(this.taskId, aigcLivePhotoInfo.taskId) && this.taskStatus == aigcLivePhotoInfo.taskStatus && Intrinsics.areEqual(this.effect, aigcLivePhotoInfo.effect) && this.taskProgress == aigcLivePhotoInfo.taskProgress && this.estimatedMinutes == aigcLivePhotoInfo.estimatedMinutes && this.isSyncToAsync == aigcLivePhotoInfo.isSyncToAsync && Intrinsics.areEqual(this.originalImage, aigcLivePhotoInfo.originalImage) && Intrinsics.areEqual(this.livePhotoResult, aigcLivePhotoInfo.livePhotoResult) && this.aiType == aigcLivePhotoInfo.aiType && Intrinsics.areEqual(this.scene, aigcLivePhotoInfo.scene) && this.draftIsAutoUpdate == aigcLivePhotoInfo.draftIsAutoUpdate && this.isAigcRequestingUseExpand == aigcLivePhotoInfo.isAigcRequestingUseExpand && this.isAigcRequestingUseErase == aigcLivePhotoInfo.isAigcRequestingUseErase && Intrinsics.areEqual(this.loraAigcInfoExtra, aigcLivePhotoInfo.loraAigcInfoExtra) && Intrinsics.areEqual(this.extra, aigcLivePhotoInfo.extra);
    }

    public int hashCode() {
        int i = this.mode * 31;
        String str = this.fromTaskId;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.taskId;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.taskStatus) * 31;
        Effect effect = this.effect;
        int iHashCode3 = (((((((iHashCode2 + (effect == null ? 0 : effect.hashCode())) * 31) + this.taskProgress) * 31) + this.estimatedMinutes) * 31) + (this.isSyncToAsync ? 1231 : 1237)) * 31;
        String str3 = this.originalImage;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<AIGenerationLivePhotoInfo> list = this.livePhotoResult;
        int iHashCode5 = (((iHashCode4 + (list == null ? 0 : list.hashCode())) * 31) + this.aiType) * 31;
        String str4 = this.scene;
        int iHashCode6 = (((((((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.draftIsAutoUpdate ? 1231 : 1237)) * 31) + (this.isAigcRequestingUseExpand ? 1231 : 1237)) * 31) + (this.isAigcRequestingUseErase ? 1231 : 1237)) * 31;
        LoraAigcLivePhotoInfoExtra loraAigcLivePhotoInfoExtra = this.loraAigcInfoExtra;
        int iHashCode7 = (iHashCode6 + (loraAigcLivePhotoInfoExtra == null ? 0 : loraAigcLivePhotoInfoExtra.hashCode())) * 31;
        Map<String, String> map = this.extra;
        return iHashCode7 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "AigcLivePhotoInfo(mode=" + this.mode + ", fromTaskId=" + this.fromTaskId + ", taskId=" + this.taskId + ", taskStatus=" + this.taskStatus + ", effect=" + this.effect + ", taskProgress=" + this.taskProgress + ", estimatedMinutes=" + this.estimatedMinutes + ", isSyncToAsync=" + this.isSyncToAsync + ", originalImage=" + this.originalImage + ", livePhotoResult=" + this.livePhotoResult + ", aiType=" + this.aiType + ", scene=" + this.scene + ", draftIsAutoUpdate=" + this.draftIsAutoUpdate + ", isAigcRequestingUseExpand=" + this.isAigcRequestingUseExpand + ", isAigcRequestingUseErase=" + this.isAigcRequestingUseErase + ", loraAigcInfoExtra=" + this.loraAigcInfoExtra + ", extra=" + this.extra + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.mode);
        dest.writeString(this.fromTaskId);
        dest.writeString(this.taskId);
        dest.writeInt(this.taskStatus);
        dest.writeParcelable(this.effect, i);
        dest.writeInt(this.taskProgress);
        dest.writeInt(this.estimatedMinutes);
        dest.writeInt(this.isSyncToAsync ? 1 : 0);
        dest.writeString(this.originalImage);
        List<AIGenerationLivePhotoInfo> list = this.livePhotoResult;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<AIGenerationLivePhotoInfo> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        dest.writeInt(this.aiType);
        dest.writeString(this.scene);
        dest.writeInt(this.draftIsAutoUpdate ? 1 : 0);
        dest.writeInt(this.isAigcRequestingUseExpand ? 1 : 0);
        dest.writeInt(this.isAigcRequestingUseErase ? 1 : 0);
        LoraAigcLivePhotoInfoExtra loraAigcLivePhotoInfoExtra = this.loraAigcInfoExtra;
        if (loraAigcLivePhotoInfoExtra == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            loraAigcLivePhotoInfoExtra.writeToParcel(dest, i);
        }
        Map<String, String> map = this.extra;
        if (map == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
    }

    public final int getAiType() {
        return this.aiType;
    }

    public final boolean getDraftIsAutoUpdate() {
        return this.draftIsAutoUpdate;
    }

    public final Effect getEffect() {
        return this.effect;
    }

    public final int getEstimatedMinutes() {
        return this.estimatedMinutes;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final String getFromTaskId() {
        return this.fromTaskId;
    }

    public final List<AIGenerationLivePhotoInfo> getLivePhotoResult() {
        return this.livePhotoResult;
    }

    public final LoraAigcLivePhotoInfoExtra getLoraAigcInfoExtra() {
        return this.loraAigcInfoExtra;
    }

    public final int getMode() {
        return this.mode;
    }

    public final String getOriginalImage() {
        return this.originalImage;
    }

    public final String getScene() {
        return this.scene;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final int getTaskProgress() {
        return this.taskProgress;
    }

    public final int getTaskStatus() {
        return this.taskStatus;
    }

    public final boolean isAigcRequestingUseErase() {
        return this.isAigcRequestingUseErase;
    }

    public final boolean isAigcRequestingUseExpand() {
        return this.isAigcRequestingUseExpand;
    }

    public final boolean isSyncToAsync() {
        return this.isSyncToAsync;
    }

    public final boolean taskIsUpdate() {
        if (this.mode == 1) {
            return true;
        }
        return false;
    }

    public final boolean taskCanGenerateLive() {
        int i = this.mode;
        if (i == -2 || i == 1) {
            return true;
        }
        return false;
    }

    public final boolean taskIsCompleteButNotUpdate() {
        if (this.taskStatus == 3 && this.mode == -2) {
            return true;
        }
        return false;
    }

    public final boolean taskIsError() {
        if (this.taskStatus == -1) {
            return true;
        }
        return false;
    }

    public final boolean taskIsRunning() {
        if (this.taskStatus == 1 && this.mode == -2) {
            return true;
        }
        return false;
    }

    public AigcLivePhotoInfo() {
        this(0, null, null, 0, null, 0, 0, false, null, null, -1, null, true, false, false, null, null);
    }

    public final void setAiType(int i) {
        this.aiType = i;
    }

    public final void setAigcRequestingUseErase(boolean z) {
        this.isAigcRequestingUseErase = z;
    }

    public final void setAigcRequestingUseExpand(boolean z) {
        this.isAigcRequestingUseExpand = z;
    }

    public final void setDraftIsAutoUpdate(boolean z) {
        this.draftIsAutoUpdate = z;
    }

    public final void setEffect(Effect effect) {
        this.effect = effect;
    }

    public final void setEstimatedMinutes(int i) {
        this.estimatedMinutes = i;
    }

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setFromTaskId(String str) {
        this.fromTaskId = str;
    }

    public final void setLivePhotoResult(List<AIGenerationLivePhotoInfo> list) {
        this.livePhotoResult = list;
    }

    public final void setLoraAigcInfoExtra(LoraAigcLivePhotoInfoExtra loraAigcLivePhotoInfoExtra) {
        this.loraAigcInfoExtra = loraAigcLivePhotoInfoExtra;
    }

    public final void setMode(int i) {
        this.mode = i;
    }

    public final void setOriginalImage(String str) {
        this.originalImage = str;
    }

    public final void setScene(String str) {
        this.scene = str;
    }

    public final void setSyncToAsync(boolean z) {
        this.isSyncToAsync = z;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public final void setTaskProgress(int i) {
        this.taskProgress = i;
    }

    public final void setTaskStatus(int i) {
        this.taskStatus = i;
    }

    public AigcLivePhotoInfo(int i, String str, String str2, int i2, Effect effect, int i3, int i4, boolean z, String str3, List<AIGenerationLivePhotoInfo> list, int i5, String str4, boolean z2, boolean z3, boolean z4, LoraAigcLivePhotoInfoExtra loraAigcLivePhotoInfoExtra, Map<String, String> map) {
        this.mode = i;
        this.fromTaskId = str;
        this.taskId = str2;
        this.taskStatus = i2;
        this.effect = effect;
        this.taskProgress = i3;
        this.estimatedMinutes = i4;
        this.isSyncToAsync = z;
        this.originalImage = str3;
        this.livePhotoResult = list;
        this.aiType = i5;
        this.scene = str4;
        this.draftIsAutoUpdate = z2;
        this.isAigcRequestingUseExpand = z3;
        this.isAigcRequestingUseErase = z4;
        this.loraAigcInfoExtra = loraAigcLivePhotoInfoExtra;
        this.extra = map;
    }
}
