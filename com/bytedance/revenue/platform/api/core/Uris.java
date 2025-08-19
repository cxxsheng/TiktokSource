package com.bytedance.revenue.platform.api.core;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class Uris {
    public static final Uris INSTANCE = new Uris();

    public final Uri parse(String schemeString) {
        Intrinsics.checkNotNullParameter(schemeString, "schemeString");
        Uri uri = Uri.parse(schemeString);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(schemeString)");
        return uri;
    }
}
