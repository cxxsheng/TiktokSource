package com.ss.android.ugc.aweme.global.config.settings.pojo;

import java.text.SimpleDateFormat;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ResourceMaterialKt {
    public static final String getFormatTime(long j) {
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(j * 1000));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
