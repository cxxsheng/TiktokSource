package com.ss.android.ugc.aweme.tools.infini.cover.text;

import com.ss.android.ugc.aweme.note.NoteMobUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverTextRootComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function2<Integer, String, Unit> {
    public CoverTextRootComponent$sceneActions$1$6(Object obj) {
        super(2, obj, CoverTextRootComponent.class, "mobSelectRecommendedTitle", "mobSelectRecommendedTitle(ILjava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
        invoke(num.intValue(), str);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, String p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        CoverTextRootComponent coverTextRootComponent = (CoverTextRootComponent) this.receiver;
        coverTextRootComponent.getClass();
        NoteMobUtils.LJJIL(coverTextRootComponent.getCreationData(), i, p1);
    }
}
