package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui;

import X.InterfaceC1379410ltI;
import com.ss.android.ugc.aweme.sticker.CustomStickerList;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.model.StickerListLoadState;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.model.StickerListType;
import kotlin.jvm.internal.ALambdaS913S0100000_29;

/* loaded from: classes24.dex */
public final class StickerPanelUIComponent$innerRefreshCustomStickerList$1 implements InterfaceC1379410ltI {
    public final /* synthetic */ StickerPanelUIComponent LIZ;

    @Override // X.InterfaceC1379410ltI
    public final void onFail() {
        this.LIZ.a1(StickerListLoadState.LOAD_ERROR, StickerListType.MY_STICKER, null);
    }

    public StickerPanelUIComponent$innerRefreshCustomStickerList$1(StickerPanelUIComponent stickerPanelUIComponent) {
        this.LIZ = stickerPanelUIComponent;
    }

    @Override // X.InterfaceC1379410ltI
    public final void LIZ(CustomStickerList customStickerList) {
        if (customStickerList != null) {
            this.LIZ.setState(new ALambdaS913S0100000_29(customStickerList, 1030));
        }
    }
}
