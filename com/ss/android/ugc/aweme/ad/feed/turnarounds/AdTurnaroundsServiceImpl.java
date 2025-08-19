package com.ss.android.ugc.aweme.ad.feed.turnarounds;

import X.C21395618hT;
import X.C21395918hW;
import X.C21396218hZ;
import X.InterfaceC21394818hL;
import X.InterfaceC21395018hN;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdTurnaroundsServiceImpl implements IAdTurnaroundsService {
    @Override // com.ss.android.ugc.aweme.ad.feed.turnarounds.IAdTurnaroundsService
    public InterfaceC21395018hN createCNYMediaPlayer() {
        return new CNYMediaPlayerWrapper();
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.turnarounds.IAdTurnaroundsService
    public InterfaceC21394818hL createMoreTurnaroundsPresenter(C21396218hZ model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return new C21395618hT(model);
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.turnarounds.IAdTurnaroundsService
    public InterfaceC21394818hL createTurnaroundsPresenter(C21396218hZ model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return new C21395918hW(model);
    }
}
