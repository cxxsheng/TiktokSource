package com.bytedance.pitaya.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PTYCustomURLHost implements ReflectionCall {
    public final String authURLHost;
    public final String urlHost;

    public final PTYCustomURLHost copy(String str, String str2) {
        return new PTYCustomURLHost(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PTYCustomURLHost)) {
            return false;
        }
        PTYCustomURLHost pTYCustomURLHost = (PTYCustomURLHost) obj;
        return Intrinsics.areEqual(this.urlHost, pTYCustomURLHost.urlHost) && Intrinsics.areEqual(this.authURLHost, pTYCustomURLHost.authURLHost);
    }

    public int hashCode() {
        String str = this.urlHost;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.authURLHost;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PTYCustomURLHost(urlHost=");
        sb.append(this.urlHost);
        sb.append(", authURLHost=");
        sb.append(this.authURLHost);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAuthURLHost() {
        return this.authURLHost;
    }

    public final String getUrlHost() {
        return this.urlHost;
    }

    public PTYCustomURLHost(String str, String str2) {
        this.urlHost = str;
        this.authURLHost = str2;
    }
}
