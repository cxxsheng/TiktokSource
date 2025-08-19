package com.ss.android.ugc.gamora.editor.image.service;

import com.ss.android.ugc.aweme.spi.ICreativeComponentRegisterService;

/* loaded from: classes12.dex */
public final class CreativeComponentRegisterServiceImpl implements ICreativeComponentRegisterService {
    public static volatile CreativeComponentRegisterServiceImpl LIZ;

    public static CreativeComponentRegisterServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (CreativeComponentRegisterServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CreativeComponentRegisterServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.spi.ICreativeComponentRegisterService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.spi.ICreativeComponentRegisterService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.spi.ICreativeComponentRegisterService
    public final void LIZJ() {
    }
}
