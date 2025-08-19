package com.ss.android.ugc.aweme.ml.ab;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class AITrainConfig implements Parcelable {
    public static final Parcelable.Creator<AITrainConfig> CREATOR = new C445510HSg(AITrainConfig.class);

    @SerializedName("balance")
    public double balance;

    @SerializedName("batch")
    public int batch;

    @SerializedName("bunch")
    public int bunch;

    @SerializedName("early_stop_enable")
    public boolean earlyStopEnable;

    @SerializedName("early_stop_version")
    public int earlyStopVersion;

    @SerializedName("enabled")
    public boolean enabled;

    @SerializedName("epoch")
    public int epoch;

    @SerializedName("itrs")
    public int itrs;

    @SerializedName("max_train_buffer_size")
    public int maxTrainBufferSize;

    @SerializedName("max_val_buffer_size")
    public int maxValBufferSize;

    @SerializedName("ocean_size")
    public int oceanSize;

    @SerializedName("patience")
    public int patience;

    @SerializedName("total_stop_threshold")
    public int totalStopThreshold;

    @SerializedName("useless_stop_threshold")
    public int uselessStopThreshold;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.enabled ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.bunch);
        parcel.writeInt(this.batch);
        parcel.writeInt(this.epoch);
        parcel.writeDouble(this.balance);
        parcel.writeInt(this.patience);
        parcel.writeInt(this.itrs);
        parcel.writeInt(this.oceanSize);
        parcel.writeInt(this.maxTrainBufferSize);
        parcel.writeInt(this.maxValBufferSize);
        parcel.writeByte(this.earlyStopEnable ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.uselessStopThreshold);
        parcel.writeInt(this.totalStopThreshold);
        parcel.writeInt(this.earlyStopVersion);
    }

    public final double getBalance() {
        return this.balance;
    }

    public final int getBatch() {
        return this.batch;
    }

    public final int getBunch() {
        return this.bunch;
    }

    public final boolean getEarlyStopEnable() {
        return this.earlyStopEnable;
    }

    public final int getEarlyStopVersion() {
        return this.earlyStopVersion;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final int getEpoch() {
        return this.epoch;
    }

    public final int getItrs() {
        return this.itrs;
    }

    public final int getMaxTrainBufferSize() {
        return this.maxTrainBufferSize;
    }

    public final int getMaxValBufferSize() {
        return this.maxValBufferSize;
    }

    public final int getOceanSize() {
        return this.oceanSize;
    }

    public final int getPatience() {
        return this.patience;
    }

    public final int getTotalStopThreshold() {
        return this.totalStopThreshold;
    }

    public final int getUselessStopThreshold() {
        return this.uselessStopThreshold;
    }

    public String toString() {
        return super.toString();
    }

    public AITrainConfig() {
        this.bunch = 5;
        this.batch = 1;
        this.epoch = 10;
        this.balance = 0.9d;
        this.patience = 3;
        this.itrs = 5;
        this.oceanSize = 512;
        this.maxTrainBufferSize = 256;
        this.maxValBufferSize = 13;
        this.uselessStopThreshold = 5;
        this.totalStopThreshold = 100000;
    }

    public final void setBalance(double d) {
        this.balance = d;
    }

    public final void setBatch(int i) {
        this.batch = i;
    }

    public final void setBunch(int i) {
        this.bunch = i;
    }

    public final void setEarlyStopEnable(boolean z) {
        this.earlyStopEnable = z;
    }

    public final void setEarlyStopVersion(int i) {
        this.earlyStopVersion = i;
    }

    public final void setEnabled(boolean z) {
        this.enabled = z;
    }

    public final void setEpoch(int i) {
        this.epoch = i;
    }

    public final void setItrs(int i) {
        this.itrs = i;
    }

    public final void setMaxTrainBufferSize(int i) {
        this.maxTrainBufferSize = i;
    }

    public final void setMaxValBufferSize(int i) {
        this.maxValBufferSize = i;
    }

    public final void setOceanSize(int i) {
        this.oceanSize = i;
    }

    public final void setPatience(int i) {
        this.patience = i;
    }

    public final void setTotalStopThreshold(int i) {
        this.totalStopThreshold = i;
    }

    public final void setUselessStopThreshold(int i) {
        this.uselessStopThreshold = i;
    }

    public AITrainConfig(Parcel parcel) {
        boolean z;
        this.bunch = 5;
        this.batch = 1;
        this.epoch = 10;
        this.balance = 0.9d;
        this.patience = 3;
        this.itrs = 5;
        this.oceanSize = 512;
        this.maxTrainBufferSize = 256;
        this.maxValBufferSize = 13;
        this.uselessStopThreshold = 5;
        this.totalStopThreshold = 100000;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enabled = z;
        this.bunch = parcel.readInt();
        this.batch = parcel.readInt();
        this.epoch = parcel.readInt();
        this.balance = parcel.readDouble();
        this.patience = parcel.readInt();
        this.itrs = parcel.readInt();
        this.oceanSize = parcel.readInt();
        this.maxTrainBufferSize = parcel.readInt();
        this.maxValBufferSize = parcel.readInt();
        this.earlyStopEnable = parcel.readByte() != 0;
        this.uselessStopThreshold = parcel.readInt();
        this.totalStopThreshold = parcel.readInt();
        this.earlyStopVersion = parcel.readInt();
    }
}
