package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class StickerPanelUIComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function2<Integer, String, Unit> {
    public StickerPanelUIComponent$sceneActions$1$1(Object obj) {
        super(2, obj, StickerPanelUIComponent.class, "onSearchItemExposure", "onSearchItemExposure(ILjava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
        invoke(num.intValue(), str);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, String str) {
        ((StickerPanelUIComponent) this.receiver).Q0("search", LiveAudienceAvatarConfig.DEFAULT, "search", i, false, str, null, null, null);
    }
}
