package com.bytedance.bdp.appbase.request.contextservice.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.request.contextservice.entity.RequestData;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class RequestData implements Parcelable {
    public static final Parcelable.Creator<RequestData> CREATOR = new Parcelable.Creator<RequestData>() { // from class: X.1C4i
        @Override // android.os.Parcelable.Creator
        public final RequestData[] newArray(int i) {
            return new RequestData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RequestData createFromParcel(Parcel parcel) {
            return new RequestData(parcel);
        }
    };
    public final byte[] bufferData;
    public final String stringData;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte[] getRawData() {
        byte[] bArr = this.bufferData;
        if (bArr != null) {
            return bArr;
        }
        String str = this.stringData;
        if (str != null) {
            return str.getBytes();
        }
        return new byte[0];
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{stringData: ");
        sb.append(this.stringData);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public RequestData(byte[] bArr) {
        this.bufferData = bArr;
    }

    public RequestData(String str) {
        this.stringData = str;
    }

    public RequestData(Parcel parcel) {
        this.stringData = parcel.readString();
        this.bufferData = parcel.createByteArray();
    }

    public RequestData(JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        this.stringData = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        this.bufferData = null;
    }

    public RequestData(String str, byte[] bArr) {
        this.stringData = str;
        this.bufferData = bArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.stringData);
        parcel.writeByteArray(this.bufferData);
    }
}
