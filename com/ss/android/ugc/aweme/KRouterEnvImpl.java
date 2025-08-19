package com.ss.android.ugc.aweme;

import com.bytedance.kmp.krouter.IKRouterEnv;

/* loaded from: classes12.dex */
public final class KRouterEnvImpl implements IKRouterEnv {
    public static volatile KRouterEnvImpl LIZ;

    public static KRouterEnvImpl LJJLIIJ() {
        if (LIZ == null) {
            synchronized (KRouterEnvImpl.class) {
                if (LIZ == null) {
                    LIZ = new KRouterEnvImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.kmp.krouter.IKRouterEnv
    public final void LJJIJ() {
    }

    @Override // com.bytedance.kmp.krouter.IKRouterEnv
    public final void isDebug() {
    }
}
