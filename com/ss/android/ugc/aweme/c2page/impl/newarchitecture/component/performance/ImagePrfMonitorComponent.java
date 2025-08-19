package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance;

import X.C1886810z5g;
import X.C1B8J;
import X.InterfaceC1230340i0r;
import android.os.Bundle;
import android.view.View;
import com.facebook.cache.common.CacheKey;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ImagePrfMonitorComponent extends C1B8J implements InterfaceC1230340i0r {
    public final ConcurrentHashMap<CacheKey, Map<String, Object>> b = new ConcurrentHashMap<>();

    @Override // X.C1B8J
    public final void onDestroy() {
        Intrinsics.checkNotNullParameter(this, "provider");
        C1886810z5g.LIZ.remove(this);
        this.b.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ea A[PHI: r4
      0x00ea: PHI (r4v1 boolean) = (r4v0 boolean), (r4v5 boolean) binds: [B:60:0x00e6, B:28:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ef A[PHI: r1 r4
      0x00ef: PHI (r1v13 boolean) = (r1v12 boolean), (r1v18 boolean) binds: [B:63:0x00eb, B:31:0x006f] A[DONT_GENERATE, DONT_INLINE]
      0x00ef: PHI (r4v2 boolean) = (r4v1 boolean), (r4v4 boolean) binds: [B:63:0x00eb, B:31:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f1  */
    @Override // X.InterfaceC1230340i0r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> LJIIIZ(com.facebook.cache.common.CacheKey r10) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.ImagePrfMonitorComponent.LJIIIZ(com.facebook.cache.common.CacheKey):java.util.Map");
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(this, "provider");
        C1886810z5g.LIZ.add(this);
    }
}
