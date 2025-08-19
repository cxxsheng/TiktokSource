package com.oplus.pantanal.seedling.constants;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class Constants {
    public static final Uri LIZ;
    public static final Uri LIZIZ;
    public static final Uri LIZJ;

    static {
        Uri uri = Uri.parse("content://com.oplus.pantanal.ums.IntentProvider");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(\"content://${Const…ENT_PROVIDER_AUTHORITY}\")");
        LIZ = uri;
        LIZIZ = Uri.parse("content://intelligent_data_expositor/switch");
        LIZJ = Uri.parse("content://com.oplus.pantanal.ums.statictis");
    }
}
