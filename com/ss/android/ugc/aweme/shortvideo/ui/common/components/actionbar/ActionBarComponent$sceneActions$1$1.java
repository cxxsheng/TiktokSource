package com.ss.android.ugc.aweme.shortvideo.ui.common.components.actionbar;

import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class ActionBarComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public ActionBarComponent$sceneActions$1$1(Object obj) {
        super(0, obj, ActionBarComponent.class, "onBackClick", "onBackClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() throws UnsupportedBranchException {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() throws UnsupportedBranchException {
        ((ActionBarComponent) this.receiver).B0();
    }
}
