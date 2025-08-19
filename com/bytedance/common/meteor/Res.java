package com.bytedance.common.meteor;

import O.O;
import X.C2318361FiB;
import X.C2318371FiC;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class Res {
    public static final int $stable = 0;
    public static final Res INSTANCE = new Res();

    public static final class array {
        public static final int $stable = 0;
        public static final array INSTANCE = new array();
    }

    public static final class drawable {
        public static final int $stable = 0;
        public static final drawable INSTANCE = new drawable();
    }

    public static final class font {
        public static final int $stable = 0;
        public static final font INSTANCE = new font();
    }

    public static final class plurals {
        public static final int $stable = 0;
        public static final plurals INSTANCE = new plurals();
    }

    public static final class string {
        public static final int $stable = 0;
        public static final string INSTANCE = new string();
    }

    public final String getUri(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        C2318371FiC c2318371FiC = C2318361FiB.LIZ;
        C2318371FiC c2318371FiC2 = C2318361FiB.LIZ;
        return O.C("composeResources/", path);
    }

    public final Object readBytes(String str, Continuation<? super byte[]> continuation) {
        return C2318361FiB.LIZ(str);
    }
}
