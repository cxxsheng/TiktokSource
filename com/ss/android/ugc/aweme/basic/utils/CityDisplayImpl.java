package com.ss.android.ugc.aweme.basic.utils;

import X.C994340bsD;
import com.ss.android.ugc.aweme.feed.utils.CityDisplayService;
import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class CityDisplayImpl implements CityDisplayService {
    public static volatile CityDisplayImpl LIZIZ;
    public final boolean LIZ;

    public static CityDisplayImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (CityDisplayImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CityDisplayImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.utils.CityDisplayService
    public final boolean LIZ() {
        return this.LIZ;
    }

    public CityDisplayImpl() {
        MainPageExperimentServiceImpl.LJI().LJFF();
        this.LIZ = Intrinsics.areEqual(C994340bsD.LIZ(), "full");
    }
}
