package com.ss.android.ugc.aweme.sticker.panel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class AwemeStickerPanelUiComponent$onCreate$8$2$7 extends FunctionReferenceImpl implements Function0<Unit> {
    public AwemeStickerPanelUiComponent$onCreate$8$2$7(Object obj) {
        super(0, obj, AwemeStickerPanelUiComponent.class, "updateMusicBGMIfNeeded", "updateMusicBGMIfNeeded()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        AwemeStickerPanelUiComponent awemeStickerPanelUiComponent = (AwemeStickerPanelUiComponent) this.receiver;
        if (awemeStickerPanelUiComponent.y.LJJJ()) {
            awemeStickerPanelUiComponent.l0().getMediaController().LJJLIIIJLJLI(awemeStickerPanelUiComponent.y.b.LJ(), awemeStickerPanelUiComponent.y.LJII(), awemeStickerPanelUiComponent.y.getMusicPath(), awemeStickerPanelUiComponent.y.b.E);
        }
    }
}
