package com.ss.android.ugc.aweme.main.service;

import X.C1259950imc;
import X.C997103oM;
import com.ss.android.ugc.aweme.api.IMainActivityEventService;

/* loaded from: classes21.dex */
public final class DefaultEventImpl implements IMainActivityEventService {
    public static volatile DefaultEventImpl LIZIZ;

    public static DefaultEventImpl LIZLLL() {
        if (LIZIZ == null) {
            synchronized (DefaultEventImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new DefaultEventImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.IMainActivityEventService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.api.IMainActivityEventService
    public final void LIZ() {
        C1259950imc c1259950imc = C997103oM.LIZ;
        c1259950imc.LJI("cold_boot_main_create_to_resume", true);
        c1259950imc.LIZLLL("cold_boot_main_resume_duration", true);
    }

    @Override // com.ss.android.ugc.aweme.api.IMainActivityEventService
    public final void LIZJ() {
        C1259950imc c1259950imc = C997103oM.LIZ;
        c1259950imc.LJI("cold_boot_main_resume_duration", true);
        c1259950imc.LIZLLL("cold_boot_main_resume_to_focus", true);
        c1259950imc.LIZLLL("cold_boot_main_resume_to_measure", false);
    }
}
