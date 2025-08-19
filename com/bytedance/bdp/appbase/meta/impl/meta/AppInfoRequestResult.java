package com.bytedance.bdp.appbase.meta.impl.meta;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.bdp.appbase.meta.impl.meta.AppInfoRequestResult;
import java.util.ArrayList;

/* loaded from: classes30.dex */
public class AppInfoRequestResult implements Parcelable {
    public static final Parcelable.Creator<AppInfoRequestResult> CREATOR = new Parcelable.Creator<AppInfoRequestResult>() { // from class: X.0vi2
        @Override // android.os.Parcelable.Creator
        public final AppInfoRequestResult[] newArray(int i) {
            return new AppInfoRequestResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AppInfoRequestResult createFromParcel(Parcel parcel) {
            return new AppInfoRequestResult(parcel);
        }
    };
    public String appId;
    public String encryIV;
    public String encryKey;
    public String fromProcess;
    public long generateMetaParamsBegin;
    public long generateMetaParamsBeginCpuTime;
    public long generateMetaParamsEnd;
    public long generateMetaParamsEndCpuTime;
    public ArrayList<RequestMetaRecord> requestRecordList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static class RequestMetaRecord implements Parcelable {
        public static final Parcelable.Creator<RequestMetaRecord> CREATOR = new Parcelable.Creator<RequestMetaRecord>() { // from class: X.0vi1
            @Override // android.os.Parcelable.Creator
            public final AppInfoRequestResult.RequestMetaRecord[] newArray(int i) {
                return new AppInfoRequestResult.RequestMetaRecord[i];
            }

            @Override // android.os.Parcelable.Creator
            public final AppInfoRequestResult.RequestMetaRecord createFromParcel(Parcel parcel) {
                return new AppInfoRequestResult.RequestMetaRecord(parcel);
            }
        };
        public int code;
        public String data;
        public String message;
        public long startCpuTime;
        public long startTimeStamp;
        public long stopCpuTime;
        public long stopTimeStamp;
        public String throwable;
        public String url;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public RequestMetaRecord() {
        }

        public RequestMetaRecord(Parcel parcel) {
            this.url = parcel.readString();
            this.startTimeStamp = parcel.readLong();
            this.startCpuTime = parcel.readLong();
            this.stopTimeStamp = parcel.readLong();
            this.stopCpuTime = parcel.readLong();
            this.code = parcel.readInt();
            this.data = parcel.readString();
            this.message = parcel.readString();
            this.throwable = parcel.readString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.url);
            parcel.writeLong(this.startTimeStamp);
            parcel.writeLong(this.startCpuTime);
            parcel.writeLong(this.stopTimeStamp);
            parcel.writeLong(this.stopCpuTime);
            parcel.writeInt(this.code);
            parcel.writeString(this.data);
            parcel.writeString(this.message);
            parcel.writeString(this.throwable);
        }
    }

    public AppInfoRequestResult() {
        this.requestRecordList = new ArrayList<>();
    }

    public AppInfoRequestResult(Parcel parcel) {
        this.requestRecordList = new ArrayList<>();
        this.appId = parcel.readString();
        this.encryKey = parcel.readString();
        this.encryIV = parcel.readString();
        this.generateMetaParamsBegin = parcel.readLong();
        this.generateMetaParamsEnd = parcel.readLong();
        this.generateMetaParamsBeginCpuTime = parcel.readLong();
        this.generateMetaParamsEndCpuTime = parcel.readLong();
        this.fromProcess = parcel.readString();
        this.requestRecordList = parcel.createTypedArrayList(RequestMetaRecord.CREATOR);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.appId);
        parcel.writeString(this.encryKey);
        parcel.writeString(this.encryIV);
        parcel.writeLong(this.generateMetaParamsBegin);
        parcel.writeLong(this.generateMetaParamsEnd);
        parcel.writeLong(this.generateMetaParamsBeginCpuTime);
        parcel.writeLong(this.generateMetaParamsEndCpuTime);
        parcel.writeString(this.fromProcess);
        parcel.writeTypedList(this.requestRecordList);
    }
}
