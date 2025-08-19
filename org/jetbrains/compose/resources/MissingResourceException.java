package org.jetbrains.compose.resources;

import O.O;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MissingResourceException extends Exception {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MissingResourceException(String path) {
        super(O.C("Missing resource with path: ", path));
        Intrinsics.checkNotNullParameter(path, "path");
    }
}
