package com.ss.android.anywheredoor_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class AnyDoorAppInfo {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final boolean LJII;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnyDoorAppInfo{appId='");
        sb.append(this.LIZ);
        sb.append("', userId='");
        sb.append((Object) this.LIZIZ);
        sb.append("', deviceId='");
        sb.append((Object) this.LIZJ);
        sb.append("', deviceVersion='");
        sb.append((Object) this.LIZLLL);
        sb.append("', deviceName='");
        sb.append(this.LJ);
        sb.append("', osVersion='");
        sb.append((Object) this.LJFF);
        sb.append("', ssoEmail='");
        sb.append((Object) this.LJI);
        sb.append("', isBoe='");
        sb.append(this.LJII);
        sb.append("'}");
        return StringBuilderCache.release(sb);
    }

    public AnyDoorAppInfo(String appId, String str, String str2, String str3, String deviceName, String str4, String str5, boolean z) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        this.LIZ = appId;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = deviceName;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = z;
    }
}
