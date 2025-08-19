package com.huawei.hms.kit.awareness.internal.communication;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.kit.awareness.b.a.c;
import com.huawei.hms.kit.awareness.b.e;
import com.huawei.hms.kit.awareness.barrier.BarrierUpdateRequest;
import com.huawei.hms.kit.awareness.barrier.internal.f;
import com.huawei.hms.kit.awareness.barrier.internal.g;
import com.huawei.hms.kit.awareness.internal.communication.IInnerKitRequest;

/* loaded from: classes30.dex */
public final class InnerKitRequest implements IInnerKitRequest {
    public static final Parcelable.Creator<InnerKitRequest> CREATOR = new Parcelable.Creator<InnerKitRequest>() { // from class: com.huawei.hms.kit.awareness.internal.communication.InnerKitRequest.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InnerKitRequest createFromParcel(Parcel parcel) {
            try {
                g gVar = (g) parcel.readParcelable(f.class.getClassLoader());
                AppInfo appInfo = (AppInfo) parcel.readParcelable(AppInfo.class.getClassLoader());
                String string = parcel.readString();
                if (gVar == null || appInfo == null) {
                    return null;
                }
                return new InnerKitRequest(string, appInfo, gVar);
            } catch (BadParcelableException unused) {
                c.d("InnerKitRequest", "parse InnerKitRequest error.", new Object[0]);
                return null;
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InnerKitRequest[] newArray(int i) {
            return new InnerKitRequest[i];
        }
    };
    public final AppInfo mAppInfo;
    public final String mKey;
    public final g mRequest;
    public int mUid = -1;

    public InnerKitRequest(String str, AppInfo appInfo, g gVar) {
        this.mKey = str;
        this.mAppInfo = appInfo;
        this.mRequest = gVar;
    }

    public static InnerKitRequest generate(BarrierUpdateRequest barrierUpdateRequest, String str, AppInfo appInfo) {
        if (barrierUpdateRequest instanceof f) {
            return new InnerKitRequest(str, appInfo, (f) barrierUpdateRequest);
        }
        return null;
    }

    @Override // com.huawei.hms.kit.awareness.internal.communication.IInnerKitRequest
    public final /* synthetic */ InnerKitResponse buildResponse(int i) {
        return IInnerKitRequest.CC.$default$buildResponse(this, i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.huawei.hms.kit.awareness.internal.communication.IInnerKitRequest
    public AppInfo getAppInfo() {
        return this.mAppInfo;
    }

    @Override // com.huawei.hms.kit.awareness.internal.communication.IInnerKitRequest
    public String getKey() {
        return this.mKey;
    }

    @Override // com.huawei.hms.kit.awareness.internal.communication.IInnerKitRequest
    public g getRequest() {
        return this.mRequest;
    }

    @Override // com.huawei.hms.kit.awareness.internal.communication.IInnerKitRequest
    public int getUid() {
        return this.mUid;
    }

    public void setCpInfo(int i) {
        this.mUid = i;
        if (this.mRequest instanceof f) {
            ((f) this.mRequest).a(new e(this.mAppInfo.mClientAppId, "", this.mUid, ""));
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.mRequest, i);
        parcel.writeParcelable(this.mAppInfo, i);
        parcel.writeString(this.mKey);
    }
}
