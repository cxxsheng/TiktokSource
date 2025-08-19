package com.ss.android.ugc.aweme.modules.videoInfo.panel;

import X.AnonymousClass0944;
import X.C1273204rn;
import X.C2256591DDy;
import X.C2314108vI;
import X.InterfaceC2256481DDn;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PadAdaptLongVideoEpisodeDialogPanel extends LongVideoEpisodeDialogPanel implements InterfaceC2256481DDn {
    public final AnonymousClass0944 infoParams;
    public final C2314108vI panelParams;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadAdaptLongVideoEpisodeDialogPanel(AnonymousClass0944 infoParams, C2314108vI panelParams) {
        super(infoParams, panelParams);
        Intrinsics.checkNotNullParameter(infoParams, "infoParams");
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        this.infoParams = infoParams;
        this.panelParams = panelParams;
    }
}
