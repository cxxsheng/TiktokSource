package kotlin.random;

import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PlatformRandomKt {
    public static final double doubleFromParts(int i, int i2) {
        return ((i << 27) + i2) / 9.007199254740992E15d;
    }

    public static final Random defaultPlatformRandom() {
        return PlatformImplementationsKt.IMPLEMENTATIONS.defaultPlatformRandom();
    }

    public static final java.util.Random asJavaRandom(Random random) {
        AbstractPlatformRandom abstractPlatformRandom;
        java.util.Random impl;
        Intrinsics.checkNotNullParameter(random, "<this>");
        if (!(random instanceof AbstractPlatformRandom) || (abstractPlatformRandom = (AbstractPlatformRandom) random) == null || (impl = abstractPlatformRandom.getImpl()) == null) {
            return new KotlinRandom(random);
        }
        return impl;
    }

    public static final Random asKotlinRandom(java.util.Random random) {
        KotlinRandom kotlinRandom;
        Random impl;
        Intrinsics.checkNotNullParameter(random, "<this>");
        if (!(random instanceof KotlinRandom) || (kotlinRandom = (KotlinRandom) random) == null || (impl = kotlinRandom.getImpl()) == null) {
            return new PlatformRandom(random);
        }
        return impl;
    }
}
