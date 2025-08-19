package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui;

import X.C0SHF;
import Y.AObjectS166S0100000_29;
import androidx.lifecycle.LiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class StickerPanelUIComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function0<Unit> {
    public StickerPanelUIComponent$sceneActions$1$5(Object obj) {
        super(0, obj, StickerPanelUIComponent.class, "onSceneCreate", "onSceneCreate()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        LiveData<String> liveDataB3;
        StickerPanelUIComponent stickerPanelUIComponent = (StickerPanelUIComponent) this.receiver;
        stickerPanelUIComponent.O0();
        C0SHF c0shf = (C0SHF) stickerPanelUIComponent.f13484m.getValue(stickerPanelUIComponent, StickerPanelUIComponent.z[5]);
        if (c0shf != null && (liveDataB3 = c0shf.B3()) != null) {
            liveDataB3.observe(stickerPanelUIComponent, new AObjectS166S0100000_29(stickerPanelUIComponent, 229));
        }
    }
}
