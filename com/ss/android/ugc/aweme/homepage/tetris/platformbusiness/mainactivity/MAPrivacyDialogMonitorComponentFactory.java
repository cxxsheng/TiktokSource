package com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAPrivacyDialogMonitorComponentFactory implements IBaseComponentFactory {
    public static volatile MAPrivacyDialogMonitorComponentFactory LIZ;

    public static MAPrivacyDialogMonitorComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAPrivacyDialogMonitorComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAPrivacyDialogMonitorComponentFactory();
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
        return 9000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MAPrivacyDialogMonitorComponent();
    }
}
