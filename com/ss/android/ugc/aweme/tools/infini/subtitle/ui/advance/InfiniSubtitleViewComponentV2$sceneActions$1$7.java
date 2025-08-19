package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance;

import com.ss.android.ugc.aweme.tools.infini.subtitle.work.InfiniSubtitleDataComponent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniSubtitleViewComponentV2$sceneActions$1$7 extends FunctionReferenceImpl implements Function0<Boolean> {
    public InfiniSubtitleViewComponentV2$sceneActions$1$7(Object obj) {
        super(0, obj, InfiniSubtitleDataComponent.class, "needReloadMix", "needReloadMix()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(((InfiniSubtitleDataComponent) this.receiver).D0());
    }
}
