package com.bytedance.ttcjpaysdk.code.common.nfc;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class NfcRouteData {
    public final String LIZ;
    public final String action;
    public final String bid;
    public final Uri originSchema;
    public final String scene;
    public final Uri targetSchema;
    public final String tid;
    public final String token;

    public NfcRouteData() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NfcRouteData)) {
            return false;
        }
        NfcRouteData nfcRouteData = (NfcRouteData) obj;
        return Intrinsics.areEqual(this.LIZ, nfcRouteData.LIZ) && Intrinsics.areEqual(this.scene, nfcRouteData.scene) && Intrinsics.areEqual(this.tid, nfcRouteData.tid) && Intrinsics.areEqual(this.action, nfcRouteData.action) && Intrinsics.areEqual(this.bid, nfcRouteData.bid) && Intrinsics.areEqual(this.token, nfcRouteData.token) && Intrinsics.areEqual(this.originSchema, nfcRouteData.originSchema) && Intrinsics.areEqual(this.targetSchema, nfcRouteData.targetSchema);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.scene.hashCode()) * 31) + this.tid.hashCode()) * 31) + this.action.hashCode()) * 31) + this.bid.hashCode()) * 31) + this.token.hashCode()) * 31;
        Uri uri = this.originSchema;
        int iHashCode2 = (iHashCode + (uri == null ? 0 : uri.hashCode())) * 31;
        Uri uri2 = this.targetSchema;
        return iHashCode2 + (uri2 != null ? uri2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NfcRouteData(biz=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.scene);
        sb.append(", tid=");
        sb.append(this.tid);
        sb.append(", action=");
        sb.append(this.action);
        sb.append(", bid=");
        sb.append(this.bid);
        sb.append(", token=");
        sb.append(this.token);
        sb.append(", originSchema=");
        sb.append(this.originSchema);
        sb.append(", targetSchema=");
        sb.append(this.targetSchema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAction() {
        return this.action;
    }

    public final String getBid() {
        return this.bid;
    }

    public final String getBiz() {
        return this.LIZ;
    }

    public final Uri getOriginSchema() {
        return this.originSchema;
    }

    public final String getScene() {
        return this.scene;
    }

    public final Uri getTargetSchema() {
        return this.targetSchema;
    }

    public final String getTid() {
        return this.tid;
    }

    public final String getToken() {
        return this.token;
    }

    public /* synthetic */ NfcRouteData(int i) {
        this("", "", "", "", "", "", null, null);
    }

    public NfcRouteData(String biz, String scene, String tid, String action, String bid, String token, Uri uri, Uri uri2) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(tid, "tid");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(token, "token");
        this.LIZ = biz;
        this.scene = scene;
        this.tid = tid;
        this.action = action;
        this.bid = bid;
        this.token = token;
        this.originSchema = uri;
        this.targetSchema = uri2;
    }
}
