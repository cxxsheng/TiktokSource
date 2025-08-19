package com.squareup.wire;

/* loaded from: classes21.dex */
public final class Preconditions {
    public static void checkNotNull(Object obj, String str) {
        if (obj != null) {
        } else {
            throw new NullPointerException(str);
        }
    }
}
