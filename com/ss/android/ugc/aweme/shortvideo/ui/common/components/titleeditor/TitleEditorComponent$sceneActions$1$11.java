package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor;

import X.InterfaceC747680TEl;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class TitleEditorComponent$sceneActions$1$11 extends FunctionReferenceImpl implements Function1<List<? extends TextExtraStruct>, Unit> {
    public TitleEditorComponent$sceneActions$1$11(Object obj) {
        super(1, obj, TitleEditorComponent.class, "onContentChangedListener", "onContentChangedListener(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends TextExtraStruct> list) {
        invoke2(list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<? extends TextExtraStruct> list) {
        TitleEditorComponent titleEditorComponent = (TitleEditorComponent) this.receiver;
        InterfaceC747680TEl interfaceC747680TEl = (InterfaceC747680TEl) titleEditorComponent.h.getValue(titleEditorComponent, TitleEditorComponent.N[6]);
        if (interfaceC747680TEl != null) {
            interfaceC747680TEl.L60();
        }
    }
}
