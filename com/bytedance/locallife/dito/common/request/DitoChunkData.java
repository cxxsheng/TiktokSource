package com.bytedance.locallife.dito.common.request;

import X.C1294730jgi;
import X.C1294740jgj;
import com.google.gson.Gson;
import java.io.InputStream;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DitoChunkData extends ChunkData {
    public static final C1294730jgi Companion = new Object() { // from class: X.0jgi
    };
    public static final String TAG = "DitoChunkData";
    public static final boolean enableSIMD = C1294740jgj.LIZ();
    public static final boolean enableSIMDDiff = C1294740jgj.LIZIZ();
    public final Lazy defaultGson$delegate;

    private final Gson getDefaultGson() {
        return (Gson) this.defaultGson$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016a A[Catch: Exception -> 0x02e5, all -> 0x0301, TryCatch #8 {Exception -> 0x02e5, blocks: (B:51:0x0141, B:61:0x0164, B:63:0x016a, B:60:0x015a, B:64:0x01b1, B:85:0x0252, B:87:0x0258, B:84:0x0248, B:88:0x029e), top: B:105:0x0141, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0258 A[Catch: Exception -> 0x02e5, all -> 0x0301, TryCatch #8 {Exception -> 0x02e5, blocks: (B:51:0x0141, B:61:0x0164, B:63:0x016a, B:60:0x015a, B:64:0x01b1, B:85:0x0252, B:87:0x0258, B:84:0x0248, B:88:0x029e), top: B:105:0x0141, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02e3 A[ORIG_RETURN, RETURN] */
    @Override // com.bytedance.locallife.dito.common.request.ChunkData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> T covert(com.google.gson.Gson r22, java.lang.Class<T> r23) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 778
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.dito.common.request.DitoChunkData.covert(com.google.gson.Gson, java.lang.Class):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DitoChunkData(int i, InputStream originStream, String str, Map<String, Object> extra) {
        super(i, originStream, str, extra);
        Intrinsics.checkNotNullParameter(originStream, "originStream");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.defaultGson$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(216));
    }
}
