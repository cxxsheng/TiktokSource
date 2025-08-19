package com.bytedance.ies.bullet.prefetchv2;

import X.C1563960qgx;
import X.C1563980qgz;
import X.InterfaceC523830KZm;
import com.bytedance.ies.bullet.prefetchv2.INetworkExecutor;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes26.dex */
public final class PrefetchTask {
    public final SchemaModel LIZ;
    public final PrefetchRequestConfig LIZIZ;
    public final PrefetchRequest LIZJ;
    public final PrefetchConfig LIZLLL;
    public Callback LJ;
    public boolean LJFF;
    public final Object LJI;

    public interface Callback {
        void onFailure(PrefetchRequest prefetchRequest, Throwable th);

        void onSuccess(PrefetchRequest prefetchRequest, PrefetchResult prefetchResult);
    }

    public final synchronized void LIZ() {
        C1563980qgz.LIZ(this.LIZJ);
        this.LJFF = true;
    }

    public final synchronized PrefetchResult LIZJ() {
        PrefetchResult prefetchResultLIZIZ;
        C1563960qgx prefetchCache$anniex_release = PrefetchV2.INSTANCE.getPrefetchCache$anniex_release();
        if (prefetchCache$anniex_release != null) {
            prefetchResultLIZIZ = prefetchCache$anniex_release.LIZIZ(this.LIZJ);
        } else {
            prefetchResultLIZIZ = null;
        }
        return prefetchResultLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0qgw, com.bytedance.ies.bullet.prefetchv2.INetworkExecutor$Callback] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.prefetchv2.PrefetchTask.LIZLLL():void");
    }

    public static String LIZIZ(INetworkExecutor.HttpResponse httpResponse) {
        Intrinsics.checkNotNullParameter(httpResponse, "<this>");
        String str = httpResponse.LIZIZ;
        if (str != null) {
            return str;
        }
        byte[] bArr = httpResponse.LIZ;
        if (bArr != null) {
            httpResponse.setBodyString(new String(bArr, Charsets.UTF_8));
        }
        return httpResponse.LIZIZ;
    }

    public final void observe(Callback callback) {
        PrefetchResult prefetchResultLIZIZ;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LJFF) {
            C1563960qgx prefetchCache$anniex_release = PrefetchV2.INSTANCE.getPrefetchCache$anniex_release();
            Boolean boolValueOf = null;
            if (prefetchCache$anniex_release != null) {
                prefetchResultLIZIZ = prefetchCache$anniex_release.LIZIZ(this.LIZJ);
                if (prefetchResultLIZIZ != null) {
                    if (!prefetchResultLIZIZ.LIZ()) {
                        callback.onSuccess(this.LIZJ, prefetchResultLIZIZ);
                        return;
                    }
                    boolValueOf = Boolean.valueOf(prefetchResultLIZIZ.LIZ());
                }
            } else {
                prefetchResultLIZIZ = null;
            }
            PrefetchRequest prefetchRequest = this.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("边界错误，cache: ");
            sb.append(prefetchResultLIZIZ);
            sb.append(", cache expire: ");
            sb.append(boolValueOf);
            callback.onFailure(prefetchRequest, new PrefetchException(StringBuilderCache.release(sb)));
            return;
        }
        this.LJ = callback;
        if (!(callback instanceof InterfaceC523830KZm)) {
            return;
        }
        synchronized (this.LJI) {
            PrefetchResult prefetchResultLIZJ = LIZJ();
            if (prefetchResultLIZJ != null) {
                ((InterfaceC523830KZm) callback).LIZ(this.LIZJ, prefetchResultLIZJ);
            }
        }
    }

    public PrefetchTask(PrefetchRequestConfig config, PrefetchRequest request, SchemaModel schemaModel, PrefetchConfig prefetchConfig) {
        Intrinsics.checkNotNullParameter(schemaModel, "schemaModel");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(prefetchConfig, "prefetchConfig");
        this.LIZ = schemaModel;
        this.LIZIZ = config;
        this.LIZJ = request;
        this.LIZLLL = prefetchConfig;
        this.LJI = new Object();
    }
}
