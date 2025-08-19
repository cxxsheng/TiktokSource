package com.ss.android.ugc.aweme.closefriends;

import X.C0O4J;
import X.C8284035j;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MACloseFriendsComponentFactory implements IBaseComponentFactory {
    public static volatile MACloseFriendsComponentFactory LIZ;

    public static MACloseFriendsComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MACloseFriendsComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MACloseFriendsComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 11000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MACloseFriendsComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return C8284035j.LIZ();
    }
}
