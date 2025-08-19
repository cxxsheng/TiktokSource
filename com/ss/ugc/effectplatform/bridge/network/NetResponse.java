package com.ss.ugc.effectplatform.bridge.network;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class NetResponse {
    public int LIZ;
    public ByteReadStream LIZIZ;
    public long LIZJ;
    public String LIZLLL;
    public String LJ;
    public final Map<String, String> LJFF;
    public final Lazy LJI;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NetResponse(int i, ByteReadStream bodyStream, long j, String str) {
        this(i, bodyStream, j, str, null, null);
        Intrinsics.checkNotNullParameter(bodyStream, "bodyStream");
    }

    public NetResponse(int i, ByteReadStream bodyStream, long j, String str, String str2, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(bodyStream, "bodyStream");
        this.LIZ = i;
        this.LIZIZ = bodyStream;
        this.LIZJ = j;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = map;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 134));
    }
}
