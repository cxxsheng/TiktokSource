package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance;

import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.InfiniSubtitleData;
import com.ss.android.ugc.aweme.tools.infini.subtitle.work.InfiniSubtitleDataComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniSubtitleViewComponentV2$sceneActions$1$10 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public InfiniSubtitleViewComponentV2$sceneActions$1$10(Object obj) {
        super(1, obj, InfiniSubtitleDataComponent.class, "setUsingMandarin", "setUsingMandarin(Z)V", 0);
    }

    public final void invoke(boolean z) {
        InfiniSubtitleData infiniSubtitleData = ((InfiniSubtitleDataComponent) this.receiver).i;
        if (infiniSubtitleData != null) {
            infiniSubtitleData.setMandarinTranslation(Boolean.valueOf(z));
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
