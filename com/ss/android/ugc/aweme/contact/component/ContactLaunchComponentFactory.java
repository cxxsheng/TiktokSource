package com.ss.android.ugc.aweme.contact.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class ContactLaunchComponentFactory implements IBaseComponentFactory {
    public static volatile ContactLaunchComponentFactory LIZ;

    public static ContactLaunchComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (ContactLaunchComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new ContactLaunchComponentFactory();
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
        return 5000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new ContactLaunchComponent();
    }
}
