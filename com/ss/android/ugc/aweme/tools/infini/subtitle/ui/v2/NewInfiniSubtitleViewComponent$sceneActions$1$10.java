package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$10 extends FunctionReferenceImpl implements Function4<Integer, Integer, String, Integer, Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$10(Object obj) {
        super(4, obj, NewInfiniSubtitleViewComponent.class, "changeSubtitlesStyle", "changeSubtitlesStyle(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;I)V", 0);
    }

    public final void invoke(Integer num, Integer num2, String str, int i) {
        ((NewInfiniSubtitleViewComponent) this.receiver).u0(num, num2, str, i);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, String str, Integer num3) {
        invoke(num, num2, str, num3.intValue());
        return Unit.INSTANCE;
    }
}
