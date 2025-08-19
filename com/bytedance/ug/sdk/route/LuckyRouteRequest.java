package com.bytedance.ug.sdk.route;

import X.InterfaceC1155530g4C;
import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyRouteRequest {
    public boolean LIZ = false;
    public final InterfaceC1155530g4C LIZIZ;
    public final JSONObject LIZJ;
    public String LIZLLL;
    public final Context context;
    public boolean enableAppendCommonParams;
    public final boolean isAsync;
    public final String originUrl;
    public final long requestTimeMillis;
    public final IRouteRequestCallback routeRequestCallback;

    public String getUrl() {
        return this.LIZLLL;
    }

    public static final class Builder {
        public final Context LIZ;
        public final String LIZIZ;
        public boolean LIZJ;
        public IRouteRequestCallback LIZLLL;
        public InterfaceC1155530g4C LJ;
        public boolean LJFF;
        public long LJI;
        public JSONObject LJII;

        public LuckyRouteRequest build() {
            return new LuckyRouteRequest(this.LIZ, this.LIZIZ, this.LIZLLL, this.LJ, this.LIZJ, this.LJI, this.LJFF, this.LJII);
        }

        public Builder setAppendCommonParams(boolean z) {
            this.LIZJ = z;
            return this;
        }

        public Builder setAsync(boolean z) {
            this.LJFF = z;
            return this;
        }

        public Builder setRequestTimeMillis(long j) {
            this.LJI = j;
            return this;
        }

        public Builder setRouteRequestCallback(IRouteRequestCallback iRouteRequestCallback) {
            this.LIZLLL = iRouteRequestCallback;
            return this;
        }

        public Builder(Context context, String str) {
            this.LIZ = context;
            this.LIZIZ = str;
        }
    }

    public void setUrl(String str) {
        this.LIZLLL = str;
    }

    public LuckyRouteRequest(Context context, String str, IRouteRequestCallback iRouteRequestCallback, InterfaceC1155530g4C interfaceC1155530g4C, boolean z, long j, boolean z2, JSONObject jSONObject) {
        this.context = context;
        this.originUrl = str;
        this.routeRequestCallback = iRouteRequestCallback;
        this.LIZIZ = interfaceC1155530g4C;
        this.enableAppendCommonParams = z;
        this.isAsync = z2;
        this.requestTimeMillis = j;
        this.LIZJ = jSONObject;
        this.LIZLLL = str;
    }
}
