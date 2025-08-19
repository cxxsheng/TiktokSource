package com.ss.android.ugc.aweme.homepage.tab.preload;

/* loaded from: classes12.dex */
public final class DrawableProviderDefaultImpl implements IDrawableProvider {
    public static volatile DrawableProviderDefaultImpl LIZ;

    public static DrawableProviderDefaultImpl LIZ() {
        if (LIZ == null) {
            synchronized (DrawableProviderDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new DrawableProviderDefaultImpl();
                }
            }
        }
        return LIZ;
    }
}
