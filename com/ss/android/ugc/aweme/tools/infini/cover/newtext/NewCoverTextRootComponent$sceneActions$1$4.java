package com.ss.android.ugc.aweme.tools.infini.cover.newtext;

import X.C2274291DtI;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class NewCoverTextRootComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function0<Unit> {
    public NewCoverTextRootComponent$sceneActions$1$4(Object obj) {
        super(0, obj, NewCoverTextRootComponent.class, "mobDefaultTextTemplateTab", "mobDefaultTextTemplateTab()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        NewCoverTextRootComponent newCoverTextRootComponent = (NewCoverTextRootComponent) this.receiver;
        newCoverTextRootComponent.getClass();
        String string = C2274291DtI.LJFF(newCoverTextRootComponent).getString(R.string.__res_0x7f1171a1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        NoteMobUtils.LJJIIZI(newCoverTextRootComponent.getCreationData(), string, "default");
    }
}
