package com.ss.android.ugc.aweme.servicimpl.aicreation.data;

import X.C0GQS;
import X.C421900GZl;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsAlbumImageProcessor {
    public final AIGCUgcFusionToolsImageUploader LIZ;
    public final ConcurrentHashMap<String, C0GQS> LIZIZ;

    public AIGCUgcFusionToolsAlbumImageProcessor(AIGCUgcFusionToolsImageUploader uploader) {
        Intrinsics.checkNotNullParameter(uploader, "uploader");
        this.LIZ = uploader;
        this.LIZIZ = new ConcurrentHashMap<>();
    }

    public final String LIZIZ(String absolutePath) {
        String str;
        C0GQS c0gqs;
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        C0GQS c0gqs2 = this.LIZIZ.get(absolutePath);
        if (c0gqs2 != null) {
            str = c0gqs2.LIZ;
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            return str;
        }
        if (c0gqs2 != null && c0gqs2.LIZ.length() != 0) {
            return c0gqs2.LIZ;
        }
        C421900GZl.LIZ.getClass();
        String strLJIIIIZZ = C421900GZl.LJIIIIZZ(1080, absolutePath, true);
        if (strLJIIIIZZ == null) {
            return null;
        }
        ConcurrentHashMap<String, C0GQS> concurrentHashMap = this.LIZIZ;
        if (c0gqs2 != null) {
            String serverUri1080P = c0gqs2.LIZIZ;
            Intrinsics.checkNotNullParameter(serverUri1080P, "serverUri1080P");
            c0gqs = new C0GQS(strLJIIIIZZ, serverUri1080P);
        } else {
            c0gqs = new C0GQS(strLJIIIIZZ, 2);
        }
        concurrentHashMap.put(absolutePath, c0gqs);
        return strLJIIIIZZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r9, boolean r10, kotlin.coroutines.Continuation<? super X.C0GQS> r11) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsAlbumImageProcessor.LIZ(java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
