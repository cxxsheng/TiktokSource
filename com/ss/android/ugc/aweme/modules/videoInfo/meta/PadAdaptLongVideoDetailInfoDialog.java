package com.ss.android.ugc.aweme.modules.videoInfo.meta;

import X.C1273204rn;
import X.C2256591DDy;
import X.C2314108vI;
import X.InterfaceC2256481DDn;
import com.ss.ugc.aweme.LVideoBriefStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PadAdaptLongVideoDetailInfoDialog extends LongVideoDetailInfoDialog implements InterfaceC2256481DDn {
    public final LVideoBriefStruct briefStruct;
    public final C2314108vI panelParams;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadAdaptLongVideoDetailInfoDialog(LVideoBriefStruct briefStruct, C2314108vI panelParams) {
        super(briefStruct, panelParams);
        Intrinsics.checkNotNullParameter(briefStruct, "briefStruct");
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        this.briefStruct = briefStruct;
        this.panelParams = panelParams;
    }
}
