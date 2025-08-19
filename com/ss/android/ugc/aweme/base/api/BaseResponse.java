package com.ss.android.ugc.aweme.base.api;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.model.VerifyCaptchaData;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes21.dex */
public class BaseResponse extends ModelChecker {
    public static final Parcelable.Creator<BaseResponse> CREATOR = new C445510HSg(BaseResponse.class);
    public int error_code;
    public ServerTimeExtra extra;
    public volatile Map<String, Object> mLocalExtra;
    public String message;
    public String prompts;
    public int status_code;
    public String status_msg;

    @SerializedName("verify_captcha_data")
    public VerifyCaptchaData verify_data;

    public BaseResponse(Parcel parcel) {
        super(parcel);
        this.status_code = parcel.readInt();
        this.error_code = parcel.readInt();
        this.message = parcel.readString();
        this.status_msg = parcel.readString();
        this.prompts = parcel.readString();
        this.mLocalExtra = parcel.readHashMap(BaseResponse.class.getClassLoader());
        this.extra = (ServerTimeExtra) parcel.readParcelable(ServerTimeExtra.class.getClassLoader());
        this.verify_data = (VerifyCaptchaData) parcel.readParcelable(VerifyCaptchaData.class.getClassLoader());
    }

    @Override // com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.status_code);
        parcel.writeInt(this.error_code);
        parcel.writeString(this.message);
        parcel.writeString(this.status_msg);
        parcel.writeString(this.prompts);
        parcel.writeMap(this.mLocalExtra);
        parcel.writeParcelable(this.extra, i);
        parcel.writeParcelable(this.verify_data, i);
    }

    /* loaded from: classes54.dex */
    public static class ServerTimeExtra implements Parcelable {
        public static final Parcelable.Creator<ServerTimeExtra> CREATOR = new C445510HSg(ServerTimeExtra.class);
        public String logid;
        public long now;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.now);
            parcel.writeString(this.logid);
        }

        public ServerTimeExtra() {
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{now=");
            sb.append(this.now);
            sb.append(", logid='");
            sb.append(this.logid);
            sb.append('\'');
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public ServerTimeExtra(Parcel parcel) {
            this.now = parcel.readLong();
            this.logid = parcel.readString();
        }
    }

    public BaseResponse() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.base.api.ModelChecker
    public <T> T checkValid() {
        checkStatusCode();
        super.checkValid();
        return this;
    }

    private void checkStatusCode() {
        if (this.status_code == 0) {
            return;
        }
        ApiServerException apiServerException = new ApiServerException(this.status_code);
        apiServerException.setErrorMsg(this.status_msg);
        apiServerException.setPrompt(this.prompts);
        apiServerException.setResponse(this);
        throw apiServerException;
    }

    public Map<String, Object> getLocalExtra() {
        if (this.mLocalExtra != null) {
            return this.mLocalExtra;
        }
        synchronized (this) {
            if (this.mLocalExtra == null) {
                this.mLocalExtra = new ConcurrentHashMap(4);
            }
        }
        return this.mLocalExtra;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseResponse{status_code=");
        sb.append(this.status_code);
        sb.append(", message='");
        sb.append(this.message);
        sb.append('\'');
        sb.append(", status_msg='");
        sb.append(this.status_msg);
        sb.append('\'');
        sb.append(", prompts='");
        sb.append(this.prompts);
        sb.append('\'');
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
