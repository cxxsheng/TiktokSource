package com.ss.android.ugc.aweme.degrade.experiment;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes21.dex */
public final class BizDegradeConfig implements Parcelable {
    public static final Parcelable.Creator<BizDegradeConfig> CREATOR = new C445510HSg(BizDegradeConfig.class);

    @SerializedName("biz_degrade_list")
    public String[] bizDegradeList;

    @SerializedName("degrade_to_bootfinish_maintask_list")
    public String[] degradeToBootFinishMainTaskList;

    @SerializedName("degrade_to_bootfinish_task_list")
    public String[] degradeToBootFinishTaskList;

    @SerializedName("disabled_bgtask_list")
    public String[] disabledBgTaskList;

    @SerializedName("disabled_bootfinishtask_list")
    public String[] disabledBootFinishTask;

    @SerializedName("disabled_maintask_list")
    public String[] disabledMainTaskList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringArray(this.bizDegradeList);
        parcel.writeStringArray(this.disabledBgTaskList);
        parcel.writeStringArray(this.disabledMainTaskList);
        parcel.writeStringArray(this.degradeToBootFinishTaskList);
        parcel.writeStringArray(this.degradeToBootFinishMainTaskList);
        parcel.writeStringArray(this.disabledBootFinishTask);
    }

    public final String[] getBizDegradeList() {
        return this.bizDegradeList;
    }

    public final String[] getDegradeToBootFinishMainTaskList() {
        return this.degradeToBootFinishMainTaskList;
    }

    public final String[] getDegradeToBootFinishTaskList() {
        return this.degradeToBootFinishTaskList;
    }

    public final String[] getDisabledBgTaskList() {
        return this.disabledBgTaskList;
    }

    public final String[] getDisabledBootFinishTask() {
        return this.disabledBootFinishTask;
    }

    public final String[] getDisabledMainTaskList() {
        return this.disabledMainTaskList;
    }

    public BizDegradeConfig() {
        this.bizDegradeList = new String[0];
        this.disabledBgTaskList = new String[0];
        this.disabledMainTaskList = new String[0];
        this.degradeToBootFinishTaskList = new String[0];
        this.degradeToBootFinishMainTaskList = new String[0];
        this.disabledBootFinishTask = new String[0];
    }

    public final void setBizDegradeList(String[] strArr) {
        this.bizDegradeList = strArr;
    }

    public final void setDegradeToBootFinishMainTaskList(String[] strArr) {
        this.degradeToBootFinishMainTaskList = strArr;
    }

    public final void setDegradeToBootFinishTaskList(String[] strArr) {
        this.degradeToBootFinishTaskList = strArr;
    }

    public final void setDisabledBgTaskList(String[] strArr) {
        this.disabledBgTaskList = strArr;
    }

    public final void setDisabledBootFinishTask(String[] strArr) {
        this.disabledBootFinishTask = strArr;
    }

    public final void setDisabledMainTaskList(String[] strArr) {
        this.disabledMainTaskList = strArr;
    }

    public BizDegradeConfig(Parcel parcel) {
        this.bizDegradeList = new String[0];
        this.disabledBgTaskList = new String[0];
        this.disabledMainTaskList = new String[0];
        this.degradeToBootFinishTaskList = new String[0];
        this.degradeToBootFinishMainTaskList = new String[0];
        this.disabledBootFinishTask = new String[0];
        this.bizDegradeList = parcel.createStringArray();
        this.disabledBgTaskList = parcel.createStringArray();
        this.disabledMainTaskList = parcel.createStringArray();
        this.degradeToBootFinishTaskList = parcel.createStringArray();
        this.degradeToBootFinishMainTaskList = parcel.createStringArray();
        this.disabledBootFinishTask = parcel.createStringArray();
    }
}
