package com.bytedance.bdp.serviceapi.hostimpl.businessmethod;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.bdp.bdpbase.util.ParcelUtils;
import com.bytedance.bdp.serviceapi.hostimpl.businessmethod.IHostBusinessMethodExecutor;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public interface IHostBusinessMethodExecutor {

    public static final class DefaultImpls {
        public static void executeAsync(IHostBusinessMethodExecutor iHostBusinessMethodExecutor, JSONObject jSONObject, IHostBusinessMethodCallback iHostBusinessMethodCallback) {
        }

        public static BusinessMethodResult executeSync(IHostBusinessMethodExecutor iHostBusinessMethodExecutor, JSONObject jSONObject) {
            return null;
        }
    }

    public interface IHostBusinessMethodCallback {
        void onResponse(BusinessMethodResult businessMethodResult);
    }

    void executeAsync(JSONObject jSONObject, IHostBusinessMethodCallback iHostBusinessMethodCallback);

    BusinessMethodResult executeSync(JSONObject jSONObject);

    public static final class BusinessMethodResult implements Parcelable {
        public final JSONObject data;
        public final int errCode;
        public final String errMsg;
        public final int errNo;
        public final String errType;
        public final int status;
        public static final Companion Companion = new Companion();
        public static final Parcelable.Creator<BusinessMethodResult> CREATOR = new Parcelable.Creator<BusinessMethodResult>() { // from class: com.bytedance.bdp.serviceapi.hostimpl.businessmethod.IHostBusinessMethodExecutor$BusinessMethodResult$Companion$CREATOR$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public IHostBusinessMethodExecutor.BusinessMethodResult[] newArray(int i) {
                return new IHostBusinessMethodExecutor.BusinessMethodResult[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public IHostBusinessMethodExecutor.BusinessMethodResult createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new IHostBusinessMethodExecutor.BusinessMethodResult(parcel);
            }
        };

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final JSONObject getData() {
            return this.data;
        }

        public final int getErrCode() {
            return this.errCode;
        }

        public final String getErrMsg() {
            return this.errMsg;
        }

        public final int getErrNo() {
            return this.errNo;
        }

        public final String getErrType() {
            return this.errType;
        }

        public final int getStatus() {
            return this.status;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BusinessMethodResult{status=");
            sb.append(this.status);
            sb.append(", errType=");
            sb.append(this.errType);
            sb.append(", errCode=");
            sb.append(this.errCode);
            sb.append(", errNo=");
            sb.append(this.errNo);
            sb.append(", errMsg=");
            sb.append(this.errMsg);
            sb.append(", data=");
            sb.append(this.data);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public static final class Companion {
            public final BusinessMethodResult createNotFoundResult(JSONObject jSONObject) {
                return new BusinessMethodResult(1, jSONObject, 0, 0, null, null);
            }

            public final BusinessMethodResult createSuccessResult(JSONObject jSONObject) {
                return new BusinessMethodResult(0, jSONObject, 0, 0, null, null);
            }

            public final BusinessMethodResult createFailResult(int i, int i2, String str, String str2, JSONObject jSONObject) {
                return new BusinessMethodResult(2, jSONObject, i, i2, str, str2);
            }
        }

        public BusinessMethodResult(Parcel parcel) {
            this(parcel.readInt(), ParcelUtils.readJSONObject(parcel), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.writeInt(this.status);
            ParcelUtils.writeJSONObject(parcel, this.data);
            parcel.writeInt(this.errCode);
            parcel.writeInt(this.errNo);
            parcel.writeString(this.errType);
            parcel.writeString(this.errMsg);
        }

        public BusinessMethodResult(int i, JSONObject jSONObject, int i2, int i3, String str, String str2) {
            this.status = i;
            this.data = jSONObject;
            this.errCode = i2;
            this.errNo = i3;
            this.errType = str;
            this.errMsg = str2;
        }
    }
}
