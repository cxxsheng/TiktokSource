package com.ss.android.ugc.aweme.effect;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import java.io.Serializable;

/* loaded from: classes10.dex */
public class EffectPointModel implements Serializable, Parcelable, Cloneable {
    public static final Parcelable.Creator<EffectPointModel> CREATOR = new Parcelable.Creator<EffectPointModel>() { // from class: X.0Rti
        @Override // android.os.Parcelable.Creator
        public final EffectPointModel[] newArray(int i) {
            return new EffectPointModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EffectPointModel createFromParcel(Parcel parcel) {
            return new EffectPointModel(parcel);
        }
    };
    public String adjustParams;
    public String category;
    public String challenge;
    public int duration;
    public int endPoint;
    public String extra;
    public int index;
    public boolean isFromEnd;
    public Boolean isNewEngineEffect;
    public String key;
    public String name;
    public int originalEndTime;
    public int originalStartTime;
    public String resDir;
    public String resourceId;
    public String selectFrom;
    public int selectedColor;
    public int startPoint;
    public int type;
    public int uiEndPoint;
    public int uiStartPoint;
    public String uuid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAdjustParams() {
        return this.adjustParams;
    }

    public String getCategory() {
        return this.category;
    }

    public String getChallenge() {
        return this.challenge;
    }

    public int getDuration() {
        return this.duration;
    }

    public int getEndPoint() {
        return this.endPoint;
    }

    public String getExtra() {
        return this.extra;
    }

    public int getIndex() {
        return this.index;
    }

    public Boolean getIsNewEngineEffect() {
        return this.isNewEngineEffect;
    }

    public String getKey() {
        return this.key;
    }

    public String getName() {
        return this.name;
    }

    public int getOriginalEndTime() {
        return this.originalEndTime;
    }

    public int getOriginalStartTime() {
        return this.originalStartTime;
    }

    public String getResDir() {
        return this.resDir;
    }

    public String getResourceId() {
        return this.resourceId;
    }

    public String getSelectFrom() {
        return this.selectFrom;
    }

    public int getSelectedColor() {
        return this.selectedColor;
    }

    public int getStartPoint() {
        return this.startPoint;
    }

    public int getType() {
        return this.type;
    }

    public int getUiEndPoint() {
        return this.uiEndPoint;
    }

    public int getUiStartPoint() {
        return this.uiStartPoint;
    }

    public String getUuid() {
        return this.uuid;
    }

    public boolean isFromEnd() {
        return this.isFromEnd;
    }

    public EffectPointModel() {
        this.selectFrom = "";
        this.key = "0";
        this.category = "filter";
        this.isNewEngineEffect = Boolean.FALSE;
        this.resourceId = "";
        this.challenge = "";
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public EffectPointModel m830clone() {
        try {
            return (EffectPointModel) super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ef.eff41", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            throw new AssertionError();
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectPointModel{index=");
        sb.append(this.index);
        sb.append(", startPoint=");
        sb.append(this.startPoint);
        sb.append(", endPoint=");
        sb.append(this.endPoint);
        sb.append(", uiStartPoint=");
        sb.append(this.uiStartPoint);
        sb.append(", uiEndPoint=");
        sb.append(this.uiEndPoint);
        sb.append(", selectedColor=");
        sb.append(this.selectedColor);
        sb.append(", key='");
        sb.append(this.key);
        sb.append('\'');
        sb.append(", select_from='");
        sb.append(this.selectFrom);
        sb.append('\'');
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", isFromEnd=");
        sb.append(this.isFromEnd);
        sb.append(", resDir='");
        sb.append(this.resDir);
        sb.append('\'');
        sb.append(", name='");
        sb.append(this.name);
        sb.append('\'');
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", category='");
        sb.append(this.category);
        sb.append('\'');
        sb.append(", extra='");
        sb.append(this.extra);
        sb.append('\'');
        sb.append(", challenge='");
        sb.append(this.challenge);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAdjustParams(String str) {
        this.adjustParams = str;
    }

    public void setCategory(String str) {
        this.category = str;
    }

    public void setChallenge(String str) {
        this.challenge = str;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public void setEndPoint(int i) {
        this.endPoint = i;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setFromEnd(boolean z) {
        this.isFromEnd = z;
    }

    public EffectPointModel setIndex(int i) {
        this.index = i;
        return this;
    }

    public void setIsNewEngineEffect(Boolean bool) {
        this.isNewEngineEffect = bool;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOriginalEndTime(int i) {
        this.originalEndTime = i;
    }

    public void setOriginalStartTime(int i) {
        this.originalStartTime = i;
    }

    public void setResDir(String str) {
        this.resDir = str;
    }

    public void setResourceId(String str) {
        this.resourceId = str;
    }

    public void setSelectFrom(String str) {
        this.selectFrom = str;
    }

    public void setSelectedColor(int i) {
        this.selectedColor = i;
    }

    public void setStartPoint(int i) {
        this.startPoint = i;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUiEndPoint(int i) {
        this.uiEndPoint = i;
    }

    public void setUiStartPoint(int i) {
        this.uiStartPoint = i;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public EffectPointModel(Parcel parcel) {
        boolean z;
        this.selectFrom = "";
        this.key = "0";
        this.category = "filter";
        this.isNewEngineEffect = Boolean.FALSE;
        this.resourceId = "";
        this.challenge = "";
        this.startPoint = parcel.readInt();
        this.endPoint = parcel.readInt();
        this.uiStartPoint = parcel.readInt();
        this.uiEndPoint = parcel.readInt();
        this.selectedColor = parcel.readInt();
        this.key = parcel.readString();
        this.selectFrom = parcel.readString();
        this.type = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isFromEnd = z;
        this.resDir = parcel.readString();
        this.name = parcel.readString();
        this.category = parcel.readString();
        this.duration = parcel.readInt();
        this.extra = parcel.readString();
        this.adjustParams = parcel.readString();
        this.isNewEngineEffect = Boolean.valueOf(parcel.readByte() != 0);
        this.uuid = parcel.readString();
        this.resourceId = parcel.readString();
        this.challenge = parcel.readString();
        this.index = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.startPoint);
        parcel.writeInt(this.endPoint);
        parcel.writeInt(this.uiStartPoint);
        parcel.writeInt(this.uiEndPoint);
        parcel.writeInt(this.selectedColor);
        parcel.writeString(this.key);
        parcel.writeString(this.selectFrom);
        parcel.writeInt(this.type);
        parcel.writeByte(this.isFromEnd ? (byte) 1 : (byte) 0);
        parcel.writeString(this.resDir);
        parcel.writeString(this.name);
        parcel.writeString(this.category);
        parcel.writeInt(this.duration);
        parcel.writeString(this.extra);
        parcel.writeString(this.adjustParams);
        parcel.writeByte(this.isNewEngineEffect.booleanValue() ? (byte) 1 : (byte) 0);
        parcel.writeString(this.uuid);
        parcel.writeString(this.resourceId);
        parcel.writeString(this.challenge);
        parcel.writeInt(this.index);
    }
}
