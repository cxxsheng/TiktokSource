package com.ss.android.ugc.aweme.im.share.sharelist.data;

import X.AbstractC391050FEu;
import X.C1856690yJ6;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class ExternalDataSourceManager {
    public static final ExternalDataSourceManager LIZ = new ExternalDataSourceManager();
    public static final ConcurrentHashMap<String, AbstractC391050FEu> LIZIZ = new ConcurrentHashMap<>();

    public static void LIZ(List sourceList) {
        Intrinsics.checkNotNullParameter(sourceList, "sourceList");
        C1856690yJ6.LIZLLL(new ExternalDataSourceManager$addExternalDataSource$1(sourceList, null));
    }

    public static void LIZJ(List sourceList) {
        Intrinsics.checkNotNullParameter(sourceList, "sourceList");
        C1856690yJ6.LIZLLL(new ExternalDataSourceManager$removeExternalDataSource$1(sourceList, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x017a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.AbstractC391050FEu r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.data.ExternalDataSourceManager.LIZIZ(X.0FEu, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
