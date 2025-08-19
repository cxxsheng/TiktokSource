package com.ss.android.ugc.aweme.bridge;

/* loaded from: classes12.dex */
public final class SpecBridgeProvider implements ISpecBridgeProvider {
    public static volatile SpecBridgeProvider LIZ;

    public static SpecBridgeProvider LIZ() {
        if (LIZ == null) {
            synchronized (SpecBridgeProvider.class) {
                if (LIZ == null) {
                    LIZ = new SpecBridgeProvider();
                }
            }
        }
        return LIZ;
    }
}
