package com.ss.android.ugc.aweme.profile.effect;

import X.InterfaceC553750Lgw;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import java.util.HashMap;

/* loaded from: classes12.dex */
public final class EffectDetailPageOperatorServiceImpl implements IDetailPageOperatorService {
    public static volatile EffectDetailPageOperatorServiceImpl LIZ;

    public static EffectDetailPageOperatorServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (EffectDetailPageOperatorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new EffectDetailPageOperatorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        return null;
    }
}
