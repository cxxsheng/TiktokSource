package com.ss.android.ugc.aweme.basic.component.mainfragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFNearbyCommonLifecycleObserverFactory implements IBaseComponentFactory {
    public static volatile MFNearbyCommonLifecycleObserverFactory LIZ;

    public static MFNearbyCommonLifecycleObserverFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFNearbyCommonLifecycleObserverFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFNearbyCommonLifecycleObserverFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 8000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MFNearbyCommonLifecycleObserver();
    }
}
