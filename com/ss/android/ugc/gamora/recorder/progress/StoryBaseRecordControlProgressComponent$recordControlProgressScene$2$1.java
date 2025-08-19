package com.ss.android.ugc.gamora.recorder.progress;

import com.ss.android.ugc.aweme.creationtool.StickerArbiterKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class StoryBaseRecordControlProgressComponent$recordControlProgressScene$2$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    public StoryBaseRecordControlProgressComponent$recordControlProgressScene$2$1(Object obj) {
        super(0, obj, StoryBaseRecordControlProgressComponent.class, "enableRecordOverStickerPanel", "enableRecordOverStickerPanel()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(StickerArbiterKt.LIZIZ(((StoryBaseRecordControlProgressComponent) this.receiver).getShortVideoContext()));
    }
}
