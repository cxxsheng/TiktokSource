package com.bytedance.ies.ugc.aweme.dito.request;

import X.C1294720jgh;
import com.bytedance.ies.abmock.ABManager;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.io.InputStream;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DitoChunkData extends ChunkData {
    public static final C1294720jgh Companion = new Object() { // from class: X.0jgh
    };
    public static final String TAG = "DitoChunkData";
    public static final boolean enableSIMD;
    public static final boolean enableSIMDDiff;
    public final Lazy defaultGson$delegate;

    private final Gson getDefaultGson() {
        return (Gson) this.defaultGson$delegate.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0jgh] */
    static {
        boolean z;
        boolean z2 = true;
        if (ABManager.getInstance().getIntValue(true, "dito_lynx_data_serialization_3", 31744, 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        enableSIMD = z;
        if (ABManager.getInstance().getIntValue(true, "dito_lynx_data_serialization_3", 31744, 0) != 2) {
            z2 = false;
        }
        enableSIMDDiff = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0148 A[Catch: Exception -> 0x02c9, all -> 0x02e5, TryCatch #8 {Exception -> 0x02c9, blocks: (B:39:0x011f, B:49:0x0142, B:51:0x0148, B:52:0x018d, B:48:0x0138, B:53:0x0192, B:74:0x0233, B:76:0x0239, B:77:0x027e, B:73:0x0229, B:78:0x0282), top: B:101:0x011f, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0239 A[Catch: Exception -> 0x02c9, all -> 0x02e5, TryCatch #8 {Exception -> 0x02c9, blocks: (B:39:0x011f, B:49:0x0142, B:51:0x0148, B:52:0x018d, B:48:0x0138, B:53:0x0192, B:74:0x0233, B:76:0x0239, B:77:0x027e, B:73:0x0229, B:78:0x0282), top: B:101:0x011f, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02c7 A[ORIG_RETURN, RETURN] */
    @Override // com.bytedance.ies.ugc.aweme.dito.request.ChunkData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> T covert(com.google.gson.Gson r22, java.lang.Class<T> r23) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 750
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.request.DitoChunkData.covert(com.google.gson.Gson, java.lang.Class):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DitoChunkData(int i, InputStream originStream, String str, Map<String, Object> extra) {
        super(i, originStream, str, extra);
        Intrinsics.checkNotNullParameter(originStream, "originStream");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.defaultGson$delegate = LazyKt__LazyJVMKt.lazy((DitoChunkData$defaultGson$2) new Function0<Gson>() { // from class: com.bytedance.ies.ugc.aweme.dito.request.DitoChunkData$defaultGson$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Gson invoke() {
                Gson gson;
                GsonProvider gsonProviderLIZIZ = GsonHolder.LIZIZ();
                if (gsonProviderLIZIZ == null || (gson = gsonProviderLIZIZ.getGson()) == null) {
                    return new Gson();
                }
                return gson;
            }
        });
    }
}
