package com.ss.ugc.aweme.poi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.poi.PoiTaskModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class PoiTaskModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<PoiTaskModel> CREATOR = new Parcelable.Creator<PoiTaskModel>() { // from class: X.0T67
        @Override // android.os.Parcelable.Creator
        public final PoiTaskModel[] newArray(int i) {
            return new PoiTaskModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PoiTaskModel createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new PoiTaskModel(string, numValueOf, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("task_content")
    public String taskContent;

    @SerializedName("task_extra")
    public String taskExtra;

    @SerializedName("task_id")
    public String taskId;

    @SerializedName("task_name")
    public String taskName;

    @SerializedName("task_order_id")
    public String taskOrderId;

    @SerializedName("task_type")
    public Integer taskType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.taskId);
        Integer num = this.taskType;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeString(this.taskName);
        dest.writeString(this.taskOrderId);
        dest.writeString(this.taskExtra);
        dest.writeString(this.taskContent);
    }

    public final String getTaskContent() {
        return this.taskContent;
    }

    public final String getTaskExtra() {
        return this.taskExtra;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTaskName() {
        return this.taskName;
    }

    public final String getTaskOrderId() {
        return this.taskOrderId;
    }

    public final Integer getTaskType() {
        return this.taskType;
    }

    public PoiTaskModel() {
        this(null, null, null, null, null, null);
    }

    public final void setTaskContent(String str) {
        this.taskContent = str;
    }

    public final void setTaskExtra(String str) {
        this.taskExtra = str;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public final void setTaskName(String str) {
        this.taskName = str;
    }

    public final void setTaskOrderId(String str) {
        this.taskOrderId = str;
    }

    public final void setTaskType(Integer num) {
        this.taskType = num;
    }

    public PoiTaskModel(String str, Integer num, String str2, String str3, String str4, String str5) {
        this.taskId = str;
        this.taskType = num;
        this.taskName = str2;
        this.taskOrderId = str3;
        this.taskExtra = str4;
        this.taskContent = str5;
    }
}
