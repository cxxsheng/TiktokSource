package com.ss.android.socialbase.downloader.exception;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;

/* loaded from: classes35.dex */
public class BaseException extends Exception implements Parcelable {
    public static final Parcelable.Creator<BaseException> CREATOR = new Parcelable.Creator<BaseException>() { // from class: com.ss.android.socialbase.downloader.exception.BaseException.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BaseException[] newArray(int i) {
            return new BaseException[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BaseException createFromParcel(Parcel parcel) {
            return new BaseException(parcel);
        }
    };
    public int errorCode;
    public String errorMsg;
    public String extraInfo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMessage() {
        return this.errorMsg;
    }

    public String getExtraInfo() {
        return this.extraInfo;
    }

    public BaseException() {
        this.extraInfo = "";
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseException{errorCode=");
        sb.append(this.errorCode);
        sb.append(", errorMsg='");
        sb.append(this.errorMsg);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public void setExtraInfo(String str) {
        this.extraInfo = str;
    }

    public BaseException(Parcel parcel) {
        this.extraInfo = "";
        readFromParcel(parcel);
    }

    public void readFromParcel(Parcel parcel) {
        this.errorCode = parcel.readInt();
        this.errorMsg = parcel.readString();
        this.extraInfo = parcel.readString();
    }

    public BaseException(int i, Throwable th) {
        this(i, DownloadUtils.getThrowableMsg(th));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.errorCode);
        parcel.writeString(this.errorMsg);
        parcel.writeString(this.extraInfo);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseException(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[d-ex]:");
        sb.append(str);
        super(StringBuilderCache.release(sb));
        this.extraInfo = "";
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[d-ex]:");
        sb2.append(str);
        this.errorMsg = StringBuilderCache.release(sb2);
        this.errorCode = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseException(int i, String str, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[d-ex]:");
        sb.append(str);
        super(StringBuilderCache.release(sb), th);
        this.extraInfo = "";
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[d-ex]:");
        sb2.append(str);
        this.errorMsg = StringBuilderCache.release(sb2);
        this.errorCode = i;
    }
}
