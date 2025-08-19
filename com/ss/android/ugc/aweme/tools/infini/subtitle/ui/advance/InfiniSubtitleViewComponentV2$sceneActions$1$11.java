package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance;

import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.InfiniSubtitleData;
import com.ss.android.ugc.aweme.tools.infini.subtitle.work.InfiniSubtitleDataComponent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniSubtitleViewComponentV2$sceneActions$1$11 extends FunctionReferenceImpl implements Function0<Boolean> {
    public InfiniSubtitleViewComponentV2$sceneActions$1$11(Object obj) {
        super(0, obj, InfiniSubtitleDataComponent.class, "canMandarinTranslation", "canMandarinTranslation()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean zBooleanValue;
        Boolean enableMandarinTranslation;
        InfiniSubtitleData infiniSubtitleData = ((InfiniSubtitleDataComponent) this.receiver).i;
        if (infiniSubtitleData != null && (enableMandarinTranslation = infiniSubtitleData.getEnableMandarinTranslation()) != null) {
            zBooleanValue = enableMandarinTranslation.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }
}
