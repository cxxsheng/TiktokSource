package com.ss.android.ugc.aweme.requestcombine;

import X.InterfaceC1294900jgz;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ColdLaunchRequestCombinerImpl implements IColdLaunchRequestCombiner {
    public static volatile ColdLaunchRequestCombinerImpl LIZIZ;
    public final /* synthetic */ ColdLaunchRequestCombiner LIZ = ColdLaunchRequestCombiner.LIZ;

    public static ColdLaunchRequestCombinerImpl LIZLLL() {
        if (LIZIZ == null) {
            synchronized (ColdLaunchRequestCombinerImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ColdLaunchRequestCombinerImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.requestcombine.IColdLaunchRequestCombiner
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.requestcombine.IColdLaunchRequestCombiner
    public final void LIZIZ(InterfaceC1294900jgz interfaceC1294900jgz) {
        this.LIZ.LIZIZ(interfaceC1294900jgz);
    }

    @Override // com.ss.android.ugc.aweme.requestcombine.IColdLaunchRequestCombiner
    public final BaseCombineMode getResponse(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return this.LIZ.getResponse(url);
    }

    public static IColdLaunchRequestCombiner LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IColdLaunchRequestCombiner.class, false);
        if (serviceFromMap != null) {
            return (IColdLaunchRequestCombiner) serviceFromMap;
        }
        return LIZLLL();
    }
}
