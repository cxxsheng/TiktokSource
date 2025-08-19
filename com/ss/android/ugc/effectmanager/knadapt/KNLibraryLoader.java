package com.ss.android.ugc.effectmanager.knadapt;

import X.InterfaceC2316051FeS;
import com.ss.android.ugc.effectmanager.DownloadableModelSupportLibraryLoader;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class KNLibraryLoader implements InterfaceC2316051FeS {
    public final DownloadableModelSupportLibraryLoader oldLibraryLoader;

    public KNLibraryLoader(DownloadableModelSupportLibraryLoader oldLibraryLoader) {
        Intrinsics.checkNotNullParameter(oldLibraryLoader, "oldLibraryLoader");
        this.oldLibraryLoader = oldLibraryLoader;
    }

    @Override // X.InterfaceC2316051FeS
    public void loadLibrary(String soName) {
        Intrinsics.checkNotNullParameter(soName, "soName");
        this.oldLibraryLoader.loadLibrary(soName);
    }
}
