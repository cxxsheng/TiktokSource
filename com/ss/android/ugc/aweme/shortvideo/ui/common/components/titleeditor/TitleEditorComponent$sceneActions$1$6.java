package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor;

import com.bytedance.als.ui.UIStateComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class TitleEditorComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function0<Unit> {
    public TitleEditorComponent$sceneActions$1$6(Object obj) {
        super(0, obj, TitleEditorComponent.class, "onTitleEditComplete", "onTitleEditComplete()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        UIStateComponent uIStateComponent = (UIStateComponent) this.receiver;
        uIStateComponent.getClass();
        uIStateComponent.setState(AFLambdaS375S0000000_18.get$arr$(124));
    }
}
