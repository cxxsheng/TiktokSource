package com.ss.android.ugc.aweme.account.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.account.experiment.AccountHotsoonQQDialogFixSettings;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAAccountQQComponentFactory implements IBaseComponentFactory {
    public static volatile MAAccountQQComponentFactory LIZ;

    public static MAAccountQQComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAAccountQQComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAAccountQQComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 3000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MAAccountQQComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return ((Boolean) AccountHotsoonQQDialogFixSettings.LIZ.getValue()).booleanValue();
    }
}
