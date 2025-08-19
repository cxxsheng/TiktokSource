package com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EcAlbumData {
    public final EcAlbumResult ecAlbumResult;
    public final int errorCode;
    public final String errorMsg;

    public final EcAlbumData copy(EcAlbumResult ecAlbumResult, int i, String str) {
        return new EcAlbumData(ecAlbumResult, i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EcAlbumData)) {
            return false;
        }
        EcAlbumData ecAlbumData = (EcAlbumData) obj;
        return Intrinsics.areEqual(this.ecAlbumResult, ecAlbumData.ecAlbumResult) && this.errorCode == ecAlbumData.errorCode && Intrinsics.areEqual(this.errorMsg, ecAlbumData.errorMsg);
    }

    public int hashCode() {
        EcAlbumResult ecAlbumResult = this.ecAlbumResult;
        int iHashCode = (((ecAlbumResult == null ? 0 : ecAlbumResult.hashCode()) * 31) + this.errorCode) * 31;
        String str = this.errorMsg;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcAlbumData(ecAlbumResult=");
        sb.append(this.ecAlbumResult);
        sb.append(", errorCode=");
        sb.append(this.errorCode);
        sb.append(", errorMsg=");
        sb.append(this.errorMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final EcAlbumResult getEcAlbumResult() {
        return this.ecAlbumResult;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public EcAlbumData(EcAlbumResult ecAlbumResult, int i, String str) {
        this.ecAlbumResult = ecAlbumResult;
        this.errorCode = i;
        this.errorMsg = str;
    }
}
