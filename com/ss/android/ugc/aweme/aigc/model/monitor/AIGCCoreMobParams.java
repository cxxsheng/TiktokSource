package com.ss.android.ugc.aweme.aigc.model.monitor;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCCoreMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcSceneMobEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcSourceMobEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcTypeMobEnum;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCCoreMobParams implements Serializable, Parcelable {
    public static final Parcelable.Creator<AIGCCoreMobParams> CREATOR = new Parcelable.Creator<AIGCCoreMobParams>() { // from class: X.0GJr
        @Override // android.os.Parcelable.Creator
        public final AIGCCoreMobParams[] newArray(int i) {
            return new AIGCCoreMobParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIGCCoreMobParams createFromParcel(Parcel parcel) {
            AigcSourceMobEnum aigcSourceMobEnumValueOf;
            AigcTypeMobEnum aigcTypeMobEnumValueOf;
            AigcSceneMobEnum aigcSceneMobEnumValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            Integer numValueOf = null;
            if (parcel.readInt() == 0) {
                aigcSourceMobEnumValueOf = null;
            } else {
                aigcSourceMobEnumValueOf = AigcSourceMobEnum.valueOf(parcel.readString());
            }
            if (parcel.readInt() == 0) {
                aigcTypeMobEnumValueOf = null;
            } else {
                aigcTypeMobEnumValueOf = AigcTypeMobEnum.valueOf(parcel.readString());
            }
            if (parcel.readInt() == 0) {
                aigcSceneMobEnumValueOf = null;
            } else {
                aigcSceneMobEnumValueOf = AigcSceneMobEnum.valueOf(parcel.readString());
            }
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new AIGCCoreMobParams(string, string2, aigcSourceMobEnumValueOf, aigcTypeMobEnumValueOf, aigcSceneMobEnumValueOf, string3, numValueOf, parcel.readString());
        }
    };

    @SerializedName(Scene.SCENE_SERVICE)
    public AigcSceneMobEnum aigcScene;

    @SerializedName("aigc_source")
    public AigcSourceMobEnum aigcSource;

    @SerializedName("aigc_sub_scene")
    public String aigcSubScene;

    @SerializedName("aigc_type")
    public AigcTypeMobEnum aigcType;

    @SerializedName("loki_biz_param")
    public String lokiBizParam;

    @SerializedName("sticker_id")
    public String stickerId;

    @SerializedName("sticker_name")
    public String stickerName;

    @SerializedName("ugc_version")
    public Integer ugcVersion;

    public final AIGCCoreMobParams copy(String stickerId, String stickerName, AigcSourceMobEnum aigcSourceMobEnum, AigcTypeMobEnum aigcTypeMobEnum, AigcSceneMobEnum aigcSceneMobEnum, String str, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        Intrinsics.checkNotNullParameter(stickerName, "stickerName");
        return new AIGCCoreMobParams(stickerId, stickerName, aigcSourceMobEnum, aigcTypeMobEnum, aigcSceneMobEnum, str, num, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIGCCoreMobParams)) {
            return false;
        }
        AIGCCoreMobParams aIGCCoreMobParams = (AIGCCoreMobParams) obj;
        return Intrinsics.areEqual(this.stickerId, aIGCCoreMobParams.stickerId) && Intrinsics.areEqual(this.stickerName, aIGCCoreMobParams.stickerName) && this.aigcSource == aIGCCoreMobParams.aigcSource && this.aigcType == aIGCCoreMobParams.aigcType && this.aigcScene == aIGCCoreMobParams.aigcScene && Intrinsics.areEqual(this.lokiBizParam, aIGCCoreMobParams.lokiBizParam) && Intrinsics.areEqual(this.ugcVersion, aIGCCoreMobParams.ugcVersion) && Intrinsics.areEqual(this.aigcSubScene, aIGCCoreMobParams.aigcSubScene);
    }

    public int hashCode() {
        int iHashCode = ((this.stickerId.hashCode() * 31) + this.stickerName.hashCode()) * 31;
        AigcSourceMobEnum aigcSourceMobEnum = this.aigcSource;
        int iHashCode2 = (iHashCode + (aigcSourceMobEnum == null ? 0 : aigcSourceMobEnum.hashCode())) * 31;
        AigcTypeMobEnum aigcTypeMobEnum = this.aigcType;
        int iHashCode3 = (iHashCode2 + (aigcTypeMobEnum == null ? 0 : aigcTypeMobEnum.hashCode())) * 31;
        AigcSceneMobEnum aigcSceneMobEnum = this.aigcScene;
        int iHashCode4 = (iHashCode3 + (aigcSceneMobEnum == null ? 0 : aigcSceneMobEnum.hashCode())) * 31;
        String str = this.lokiBizParam;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.ugcVersion;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.aigcSubScene;
        return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCCoreMobParams(stickerId=");
        sb.append(this.stickerId);
        sb.append(", stickerName=");
        sb.append(this.stickerName);
        sb.append(", aigcSource=");
        sb.append(this.aigcSource);
        sb.append(", aigcType=");
        sb.append(this.aigcType);
        sb.append(", aigcScene=");
        sb.append(this.aigcScene);
        sb.append(", lokiBizParam=");
        sb.append(this.lokiBizParam);
        sb.append(", ugcVersion=");
        sb.append(this.ugcVersion);
        sb.append(", aigcSubScene=");
        sb.append(this.aigcSubScene);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.stickerId);
        dest.writeString(this.stickerName);
        AigcSourceMobEnum aigcSourceMobEnum = this.aigcSource;
        if (aigcSourceMobEnum == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(aigcSourceMobEnum.name());
        }
        AigcTypeMobEnum aigcTypeMobEnum = this.aigcType;
        if (aigcTypeMobEnum == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(aigcTypeMobEnum.name());
        }
        AigcSceneMobEnum aigcSceneMobEnum = this.aigcScene;
        if (aigcSceneMobEnum == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(aigcSceneMobEnum.name());
        }
        dest.writeString(this.lokiBizParam);
        Integer num = this.ugcVersion;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.aigcSubScene);
    }

    public final AigcSceneMobEnum getAigcScene() {
        return this.aigcScene;
    }

    public final AigcSourceMobEnum getAigcSource() {
        return this.aigcSource;
    }

    public final String getAigcSubScene() {
        return this.aigcSubScene;
    }

    public final AigcTypeMobEnum getAigcType() {
        return this.aigcType;
    }

    public final String getLokiBizParam() {
        return this.lokiBizParam;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final String getStickerName() {
        return this.stickerName;
    }

    public final Integer getUgcVersion() {
        return this.ugcVersion;
    }

    public AIGCCoreMobParams() {
        this("", "", null, null, null, null, null, null);
    }

    public final void setAigcScene(AigcSceneMobEnum aigcSceneMobEnum) {
        this.aigcScene = aigcSceneMobEnum;
    }

    public final void setAigcSource(AigcSourceMobEnum aigcSourceMobEnum) {
        this.aigcSource = aigcSourceMobEnum;
    }

    public final void setAigcSubScene(String str) {
        this.aigcSubScene = str;
    }

    public final void setAigcType(AigcTypeMobEnum aigcTypeMobEnum) {
        this.aigcType = aigcTypeMobEnum;
    }

    public final void setLokiBizParam(String str) {
        this.lokiBizParam = str;
    }

    public final void setUgcVersion(Integer num) {
        this.ugcVersion = num;
    }

    public final void setStickerId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.stickerId = str;
    }

    public final void setStickerName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.stickerName = str;
    }

    public AIGCCoreMobParams(String stickerId, String stickerName, AigcSourceMobEnum aigcSourceMobEnum, AigcTypeMobEnum aigcTypeMobEnum, AigcSceneMobEnum aigcSceneMobEnum, String str, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        Intrinsics.checkNotNullParameter(stickerName, "stickerName");
        this.stickerId = stickerId;
        this.stickerName = stickerName;
        this.aigcSource = aigcSourceMobEnum;
        this.aigcType = aigcTypeMobEnum;
        this.aigcScene = aigcSceneMobEnum;
        this.lokiBizParam = str;
        this.ugcVersion = num;
        this.aigcSubScene = str2;
    }
}
