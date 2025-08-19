package com.bytedance.im.core.abtest;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMDBReconstructSettingConfig implements Parcelable {
    public static final Parcelable.Creator<IMDBReconstructSettingConfig> CREATOR = new C445510HSg(IMDBReconstructSettingConfig.class);

    @SerializedName("allow_error_code")
    public List<Integer> allowErrorCode;

    @SerializedName("allow_error_list")
    public List<String> allowErrorList;

    @SerializedName("allow_sp_reset_time")
    public long allowSpResetTime;

    @SerializedName("continue_repair_dialog_interval")
    public long continueRepairDialogInterval;

    @SerializedName("continue_repair_dialog_max_show_times")
    public long continueRepairDialogMaxShowTimes;

    @SerializedName("dialog_interval")
    public long dialogInterval;

    @SerializedName("dialog_max_show_times")
    public long dialogMaxShowTimes;

    @SerializedName("disk_full_error_code")
    public List<Integer> diskFullErrorCode;

    @SerializedName("error_list_max_size")
    public long errorListMaxSize;

    @SerializedName("long_repair_text_show_time")
    public long longRepairTextShowTime;

    @SerializedName("longest_repair_time")
    public long longestRepairTime;

    @SerializedName("multiple_size")
    public long multipleSize;

    @SerializedName("reconstruct_min_free_space")
    public long reconstructMinFreeSpace;

    @SerializedName("reconstruct_time_need")
    public long reconstructTimeNeed;

    public final IMDBReconstructSettingConfig copy(long j, List<String> list, List<Integer> list2, long j2, long j3, long j4, List<Integer> list3, long j5, long j6, long j7, long j8, long j9, long j10, long j11) {
        return new IMDBReconstructSettingConfig(j, list, list2, j2, j3, j4, list3, j5, j6, j7, j8, j9, j10, j11);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMDBReconstructSettingConfig)) {
            return false;
        }
        IMDBReconstructSettingConfig iMDBReconstructSettingConfig = (IMDBReconstructSettingConfig) obj;
        return this.allowSpResetTime == iMDBReconstructSettingConfig.allowSpResetTime && Intrinsics.areEqual(this.allowErrorList, iMDBReconstructSettingConfig.allowErrorList) && Intrinsics.areEqual(this.allowErrorCode, iMDBReconstructSettingConfig.allowErrorCode) && this.multipleSize == iMDBReconstructSettingConfig.multipleSize && this.errorListMaxSize == iMDBReconstructSettingConfig.errorListMaxSize && this.reconstructTimeNeed == iMDBReconstructSettingConfig.reconstructTimeNeed && Intrinsics.areEqual(this.diskFullErrorCode, iMDBReconstructSettingConfig.diskFullErrorCode) && this.reconstructMinFreeSpace == iMDBReconstructSettingConfig.reconstructMinFreeSpace && this.dialogInterval == iMDBReconstructSettingConfig.dialogInterval && this.dialogMaxShowTimes == iMDBReconstructSettingConfig.dialogMaxShowTimes && this.continueRepairDialogInterval == iMDBReconstructSettingConfig.continueRepairDialogInterval && this.continueRepairDialogMaxShowTimes == iMDBReconstructSettingConfig.continueRepairDialogMaxShowTimes && this.longRepairTextShowTime == iMDBReconstructSettingConfig.longRepairTextShowTime && this.longestRepairTime == iMDBReconstructSettingConfig.longestRepairTime;
    }

    public int hashCode() {
        long j = this.allowSpResetTime;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        List<String> list = this.allowErrorList;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.allowErrorCode;
        int iHashCode2 = list2 == null ? 0 : list2.hashCode();
        long j2 = this.multipleSize;
        int i2 = (((iHashCode + iHashCode2) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.errorListMaxSize;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.reconstructTimeNeed;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        List<Integer> list3 = this.diskFullErrorCode;
        int iHashCode3 = list3 != null ? list3.hashCode() : 0;
        long j5 = this.reconstructMinFreeSpace;
        int i5 = (((i4 + iHashCode3) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.dialogInterval;
        int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.dialogMaxShowTimes;
        int i7 = (i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        long j8 = this.continueRepairDialogInterval;
        int i8 = (i7 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.continueRepairDialogMaxShowTimes;
        int i9 = (i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j10 = this.longRepairTextShowTime;
        long j11 = this.longestRepairTime;
        return ((i9 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + ((int) ((j11 >>> 32) ^ j11));
    }

    public String toString() {
        return "IMDBReconstructSettingConfig(allowSpResetTime=" + this.allowSpResetTime + ", allowErrorList=" + this.allowErrorList + ", allowErrorCode=" + this.allowErrorCode + ", multipleSize=" + this.multipleSize + ", errorListMaxSize=" + this.errorListMaxSize + ", reconstructTimeNeed=" + this.reconstructTimeNeed + ", diskFullErrorCode=" + this.diskFullErrorCode + ", reconstructMinFreeSpace=" + this.reconstructMinFreeSpace + ", dialogInterval=" + this.dialogInterval + ", dialogMaxShowTimes=" + this.dialogMaxShowTimes + ", continueRepairDialogInterval=" + this.continueRepairDialogInterval + ", continueRepairDialogMaxShowTimes=" + this.continueRepairDialogMaxShowTimes + ", longRepairTextShowTime=" + this.longRepairTextShowTime + ", longestRepairTime=" + this.longestRepairTime + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.allowSpResetTime);
        parcel.writeStringList(this.allowErrorList);
        parcel.writeList(this.allowErrorCode);
        parcel.writeLong(this.multipleSize);
        parcel.writeLong(this.errorListMaxSize);
        parcel.writeLong(this.reconstructTimeNeed);
        parcel.writeList(this.diskFullErrorCode);
        parcel.writeLong(this.reconstructMinFreeSpace);
        parcel.writeLong(this.dialogInterval);
        parcel.writeLong(this.dialogMaxShowTimes);
        parcel.writeLong(this.continueRepairDialogInterval);
        parcel.writeLong(this.continueRepairDialogMaxShowTimes);
        parcel.writeLong(this.longRepairTextShowTime);
        parcel.writeLong(this.longestRepairTime);
    }

    public final List<Integer> getAllowErrorCode() {
        return this.allowErrorCode;
    }

    public final List<String> getAllowErrorList() {
        return this.allowErrorList;
    }

    public final long getAllowSpResetTime() {
        return this.allowSpResetTime;
    }

    public final long getContinueRepairDialogInterval() {
        return this.continueRepairDialogInterval;
    }

    public final long getContinueRepairDialogMaxShowTimes() {
        return this.continueRepairDialogMaxShowTimes;
    }

    public final long getDialogInterval() {
        return this.dialogInterval;
    }

    public final long getDialogMaxShowTimes() {
        return this.dialogMaxShowTimes;
    }

    public final List<Integer> getDiskFullErrorCode() {
        return this.diskFullErrorCode;
    }

    public final long getErrorListMaxSize() {
        return this.errorListMaxSize;
    }

    public final long getLongRepairTextShowTime() {
        return this.longRepairTextShowTime;
    }

    public final long getLongestRepairTime() {
        return this.longestRepairTime;
    }

    public final long getMultipleSize() {
        return this.multipleSize;
    }

    public final long getReconstructMinFreeSpace() {
        return this.reconstructMinFreeSpace;
    }

    public final long getReconstructTimeNeed() {
        return this.reconstructTimeNeed;
    }

    public IMDBReconstructSettingConfig() {
        this(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, CollectionsKt__CollectionsKt.arrayListOf("database or disk is full", "disk I/O error", "unknown error (code 14,", "unknown error (code 10,", "unable to open database file (code 14", "database disk image is malformed", "unable to open database file"), CollectionsKt__CollectionsKt.arrayListOf(13, 4874, 11, 14, 10, 4618), 3L, 100L, 5000L, CollectionsKt__CollectionsKt.arrayListOf(13, 4874), 3145728L, 86400000L, 100L, 86400000L, 3L, 180000L, 900000L);
    }

    public final void setAllowErrorCode(List<Integer> list) {
        this.allowErrorCode = list;
    }

    public final void setAllowErrorList(List<String> list) {
        this.allowErrorList = list;
    }

    public final void setAllowSpResetTime(long j) {
        this.allowSpResetTime = j;
    }

    public final void setContinueRepairDialogInterval(long j) {
        this.continueRepairDialogInterval = j;
    }

    public final void setContinueRepairDialogMaxShowTimes(long j) {
        this.continueRepairDialogMaxShowTimes = j;
    }

    public final void setDialogInterval(long j) {
        this.dialogInterval = j;
    }

    public final void setDialogMaxShowTimes(long j) {
        this.dialogMaxShowTimes = j;
    }

    public final void setDiskFullErrorCode(List<Integer> list) {
        this.diskFullErrorCode = list;
    }

    public final void setErrorListMaxSize(long j) {
        this.errorListMaxSize = j;
    }

    public final void setLongRepairTextShowTime(long j) {
        this.longRepairTextShowTime = j;
    }

    public final void setLongestRepairTime(long j) {
        this.longestRepairTime = j;
    }

    public final void setMultipleSize(long j) {
        this.multipleSize = j;
    }

    public final void setReconstructMinFreeSpace(long j) {
        this.reconstructMinFreeSpace = j;
    }

    public final void setReconstructTimeNeed(long j) {
        this.reconstructTimeNeed = j;
    }

    public IMDBReconstructSettingConfig(Parcel parcel) {
        this(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, CollectionsKt__CollectionsKt.arrayListOf("database or disk is full", "disk I/O error", "unknown error (code 14,", "unknown error (code 10,", "unable to open database file (code 14", "database disk image is malformed", "unable to open database file"), CollectionsKt__CollectionsKt.arrayListOf(13, 4874, 11, 14, 10, 4618), 3L, 100L, 5000L, CollectionsKt__CollectionsKt.arrayListOf(13, 4874), 3145728L, 86400000L, 100L, 86400000L, 3L, 180000L, 900000L);
        this.allowSpResetTime = parcel.readLong();
        this.allowErrorList = parcel.createStringArrayList();
        this.allowErrorCode = parcel.readArrayList(IMDBReconstructSettingConfig.class.getClassLoader());
        this.multipleSize = parcel.readLong();
        this.errorListMaxSize = parcel.readLong();
        this.reconstructTimeNeed = parcel.readLong();
        this.diskFullErrorCode = parcel.readArrayList(IMDBReconstructSettingConfig.class.getClassLoader());
        this.reconstructMinFreeSpace = parcel.readLong();
        this.dialogInterval = parcel.readLong();
        this.dialogMaxShowTimes = parcel.readLong();
        this.continueRepairDialogInterval = parcel.readLong();
        this.continueRepairDialogMaxShowTimes = parcel.readLong();
        this.longRepairTextShowTime = parcel.readLong();
        this.longestRepairTime = parcel.readLong();
    }

    public IMDBReconstructSettingConfig(long j, List<String> list, List<Integer> list2, long j2, long j3, long j4, List<Integer> list3, long j5, long j6, long j7, long j8, long j9, long j10, long j11) {
        this.allowSpResetTime = j;
        this.allowErrorList = list;
        this.allowErrorCode = list2;
        this.multipleSize = j2;
        this.errorListMaxSize = j3;
        this.reconstructTimeNeed = j4;
        this.diskFullErrorCode = list3;
        this.reconstructMinFreeSpace = j5;
        this.dialogInterval = j6;
        this.dialogMaxShowTimes = j7;
        this.continueRepairDialogInterval = j8;
        this.continueRepairDialogMaxShowTimes = j9;
        this.longRepairTextShowTime = j10;
        this.longestRepairTime = j11;
    }
}
