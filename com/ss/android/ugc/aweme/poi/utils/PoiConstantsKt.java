package com.ss.android.ugc.aweme.poi.utils;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PoiConstantsKt {
    public static final String genImgInfoKevaKey(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("poi_rate_draft_img_info_");
        sb.append(creationId);
        return StringBuilderCache.release(sb);
    }
}
