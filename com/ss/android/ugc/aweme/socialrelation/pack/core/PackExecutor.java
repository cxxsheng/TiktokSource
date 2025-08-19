package com.ss.android.ugc.aweme.socialrelation.pack.core;

import X.C381000Epz;
import X.C381230EqM;
import X.C381290EqS;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.socialrelation.pack.mob.UserPackLoadDataMob;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class PackExecutor<V> {
    public final C381290EqS<V> LIZ;
    public final C381000Epz LIZIZ;
    public final UserPackLoadDataMob LIZJ;
    public C381230EqM LIZLLL;
    public final StringBuilder LJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x06ea  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0659 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x04c9  */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.ss.android.ugc.aweme.socialrelation.pack.core.PackPageLoader] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C381320EqV<V> LIZ(kotlin.jvm.functions.Function1<? super java.lang.String, ? extends V> r27) {
        /*
            Method dump skipped, instructions count: 2256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialrelation.pack.core.PackExecutor.LIZ(kotlin.jvm.functions.Function1):X.0EqV");
    }

    public final void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ.LIZ);
        sb.append("_pack");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("loadId:");
        sb2.append(this.LIZIZ.LIZLLL.LIZIZ);
        sb2.append(", ");
        sb2.append(str);
        RelationLog.i(strRelease, StringBuilderCache.release(sb2));
    }

    public PackExecutor(C381290EqS<V> packConfig, C381000Epz inputParam, UserPackLoadDataMob packMob) {
        Intrinsics.checkNotNullParameter(packConfig, "packConfig");
        Intrinsics.checkNotNullParameter(inputParam, "inputParam");
        Intrinsics.checkNotNullParameter(packMob, "packMob");
        this.LIZ = packConfig;
        this.LIZIZ = inputParam;
        this.LIZJ = packMob;
        this.LJ = new StringBuilder();
    }
}
