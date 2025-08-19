package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import java.util.Arrays;

/* loaded from: classes19.dex */
public class VEEffectFilterParam extends VEBaseFilterParam {
    public static final Parcelable.Creator<VEEffectFilterParam> CREATOR = new Parcelable.Creator<VEEffectFilterParam>() { // from class: X.0eX7
        @Override // android.os.Parcelable.Creator
        public final VEEffectFilterParam[] newArray(int i) {
            return new VEEffectFilterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEEffectFilterParam createFromParcel(Parcel parcel) {
            return new VEEffectFilterParam(parcel);
        }
    };
    public long commandID;
    public String[] composerTags;
    public float[] composerValues;
    public EffectFilterType effectFilterType;
    public String effectPath;
    public boolean isSyncLoadResource;
    public long longRequestId;
    public long longStickerId;
    public boolean multicamMode;
    public boolean needReload;
    public int reqId;
    public String stickerExtraKey;
    public int stickerId;
    public String stickerTag;
    public int timeout;
    public boolean useLongId;

    /* loaded from: classes11.dex */
    public enum EffectFilterType {
        DEFAULT,
        MUSIC,
        AUDIO_SPEED,
        MIMO
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VEEffectFilterParam() {
        this.effectFilterType = EffectFilterType.DEFAULT;
        this.filterName = "filter effect";
        this.filterType = 8;
        this.effectPath = "";
        this.stickerTag = "";
        this.stickerExtraKey = "";
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEEffectFilterParam{effectPath='");
        sb.append(this.effectPath);
        sb.append('\'');
        sb.append(", stickerId=");
        sb.append(this.stickerId);
        sb.append(", longStickerId=");
        sb.append(this.longStickerId);
        sb.append(", reqId=");
        sb.append(this.reqId);
        sb.append(", longReqId=");
        sb.append(this.longRequestId);
        sb.append(", useLongId=");
        sb.append(this.useLongId);
        sb.append(", timeout=");
        sb.append(this.timeout);
        sb.append(", needReload=");
        sb.append(this.needReload);
        sb.append(", stickerTag='");
        sb.append(this.stickerTag);
        sb.append('\'');
        sb.append(", isSyncLoadResource=");
        sb.append(this.isSyncLoadResource);
        sb.append(", composerTags=");
        sb.append(Arrays.toString(this.composerTags));
        sb.append(", composerValues=");
        sb.append(Arrays.toString(this.composerValues));
        sb.append(", filterType=");
        sb.append(this.filterType);
        sb.append(", filterName='");
        sb.append(this.filterName);
        sb.append('\'');
        sb.append(", filterDurationType=");
        sb.append(this.filterDurationType);
        sb.append('\'');
        sb.append(", effectFilterType=");
        sb.append(this.effectFilterType.ordinal());
        sb.append(", multicamMode=");
        sb.append(this.multicamMode);
        sb.append(", stickerExtraKey=");
        sb.append(this.stickerExtraKey);
        sb.append(", commandId=");
        sb.append(this.commandID);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VEEffectFilterParam(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        super(parcel);
        this.effectFilterType = EffectFilterType.DEFAULT;
        this.effectPath = parcel.readString();
        this.stickerId = parcel.readInt();
        this.longStickerId = parcel.readLong();
        this.reqId = parcel.readInt();
        this.longRequestId = parcel.readLong();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.useLongId = z;
        this.timeout = parcel.readInt();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.needReload = z2;
        this.stickerTag = parcel.readString();
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.isSyncLoadResource = z3;
        this.composerTags = parcel.createStringArray();
        this.composerValues = parcel.createFloatArray();
        this.effectFilterType = EffectFilterType.values()[parcel.readInt()];
        this.multicamMode = parcel.readByte() != 0;
        this.stickerExtraKey = parcel.readString();
        this.commandID = parcel.readLong();
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.effectPath);
        parcel.writeInt(this.stickerId);
        parcel.writeLong(this.longStickerId);
        parcel.writeInt(this.reqId);
        parcel.writeLong(this.longRequestId);
        parcel.writeByte(this.useLongId ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.timeout);
        parcel.writeByte(this.needReload ? (byte) 1 : (byte) 0);
        parcel.writeString(this.stickerTag);
        parcel.writeByte(this.isSyncLoadResource ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.composerTags);
        parcel.writeFloatArray(this.composerValues);
        parcel.writeInt(this.effectFilterType.ordinal());
        parcel.writeByte(this.multicamMode ? (byte) 1 : (byte) 0);
        parcel.writeString(this.stickerExtraKey);
        parcel.writeLong(this.commandID);
    }
}
