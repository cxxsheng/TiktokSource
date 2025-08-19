package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance;

import com.ss.android.ugc.aweme.tools.infini.subtitle.work.InfiniSubtitleDataComponent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniSubtitleViewComponentV2$sceneActions$1$6 extends FunctionReferenceImpl implements Function0<Boolean> {
    public InfiniSubtitleViewComponentV2$sceneActions$1$6(Object obj) {
        super(0, obj, InfiniSubtitleDataComponent.class, "needUpdateSubtitle", "needUpdateSubtitle()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z;
        InfiniSubtitleDataComponent infiniSubtitleDataComponent = (InfiniSubtitleDataComponent) this.receiver;
        if (!infiniSubtitleDataComponent.B0() && !infiniSubtitleDataComponent.D0()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
