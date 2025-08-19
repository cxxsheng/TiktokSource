package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$49 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$49(Object obj) {
        super(1, obj, NewInfiniSubtitleViewComponent.class, "mobSelectTextStyle", "mobSelectTextStyle(I)V", 0);
    }

    public final void invoke(int i) {
        InfiniSubtitleMobKt.LJIIL(((NewInfiniSubtitleViewComponent) this.receiver).getCreationData(), i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }
}
