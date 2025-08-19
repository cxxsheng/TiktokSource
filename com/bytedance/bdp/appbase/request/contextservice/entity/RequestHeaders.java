package com.bytedance.bdp.appbase.request.contextservice.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.request.contextservice.entity.RequestHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class RequestHeaders implements Parcelable {
    public static final Parcelable.Creator<RequestHeaders> CREATOR = new Parcelable.Creator<RequestHeaders>() { // from class: X.1C4M
        @Override // android.os.Parcelable.Creator
        public final RequestHeaders[] newArray(int i) {
            return new RequestHeaders[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RequestHeaders createFromParcel(Parcel parcel) {
            return new RequestHeaders(parcel);
        }
    };
    public final List<Header> a = new ArrayList();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static class Header {
        public final String key;
        public String value;

        public String getName() {
            return this.key;
        }

        public String getValue() {
            return this.value;
        }

        public Header(String str, String str2) {
            this.key = str;
            this.value = str2;
        }
    }

    public List<Header> getHeaderList() {
        return this.a;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{header: ");
        sb.append(toJson());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public JSONObject toJson() {
        int size = this.a.size();
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        for (int i = 0; i < size; i++) {
            Header header = this.a.get(i);
            sandboxJsonObject.put(header.key, header.value);
        }
        return sandboxJsonObject.toJson();
    }

    public void replace(RequestHeaders requestHeaders) {
        this.a.clear();
        this.a.addAll(requestHeaders.a);
    }

    public RequestHeaders(Parcel parcel) {
        LIZ(new SandboxJsonObject(parcel.readString()).toJson());
    }

    public RequestHeaders(JSONObject jSONObject) {
        LIZ(new SandboxJsonObject(jSONObject).toJson());
    }

    public final void LIZ(JSONObject jSONObject) {
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next != null) {
                    this.a.add(new Header(next, jSONObject.optString(next)));
                }
            }
        }
    }

    public void replace(List<BdpNetHeaders.Header> list) {
        this.a.clear();
        for (BdpNetHeaders.Header header : list) {
            this.a.add(new Header(header.getName(), header.getValue()));
        }
    }

    public RequestHeaders(String str) {
        LIZ(new SandboxJsonObject(str).toJson());
    }

    public RequestHeaders(Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null) {
                    this.a.add(new Header(key, value));
                }
            }
        }
    }

    public RequestHeaders(BdpNetHeaders bdpNetHeaders) {
        if (bdpNetHeaders != null) {
            for (BdpNetHeaders.Header header : bdpNetHeaders.getHeaderList()) {
                this.a.add(new Header(header.getName(), header.getValue()));
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(toJson()));
    }
}
