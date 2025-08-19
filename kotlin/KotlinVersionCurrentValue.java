package kotlin;

import kotlin.jvm.JvmStatic;

/* loaded from: classes21.dex */
public final class KotlinVersionCurrentValue {
    public static final KotlinVersionCurrentValue INSTANCE = new KotlinVersionCurrentValue();

    @JvmStatic
    public static final KotlinVersion get() {
        return new KotlinVersion(2, 0, 0);
    }
}
