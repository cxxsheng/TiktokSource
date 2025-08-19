package com.bytedance.ies.bullet.service.base.utils;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class Identifier {
    public final Uri LIZ;
    public String LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;

    public abstract String LIZIZ();

    public abstract KitType getKitType();

    public final String LIZ() {
        String string = this.LIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
        return string;
    }

    public Identifier(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = uri;
    }
}
