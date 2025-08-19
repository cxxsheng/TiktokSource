package com.ss.android.ugc.aweme.ml.video.channel.repository.filter;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DataIllegalFilter implements IDataFilter {
    public static volatile DataIllegalFilter LIZ;

    public static DataIllegalFilter LIZJ() {
        if (LIZ == null) {
            synchronized (DataIllegalFilter.class) {
                if (LIZ == null) {
                    LIZ = new DataIllegalFilter();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.filter.IDataFilter
    public final boolean isMeetCondition(Aweme source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.filter.IDataFilter
    public final List<String> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf("0");
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0058, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) != false) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e0  */
    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.filter.IDataFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r9) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.repository.filter.DataIllegalFilter.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }
}
