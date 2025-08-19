package com.ss.android.ugc.aweme.tools.infini.nativetext;

import com.ss.android.ugc.aweme.nativetext.NativeStylePanelTab;
import com.ss.android.ugc.aweme.tools.infini.text.util.TextMobUtilKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class EditTextInputUIComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function1<NativeStylePanelTab, Unit> {
    public EditTextInputUIComponent$sceneActions$1$3(Object obj) {
        super(1, obj, EditTextInputUIComponent.class, "onTabClick", "onTabClick(Lcom/ss/android/ugc/aweme/nativetext/NativeStylePanelTab;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(NativeStylePanelTab nativeStylePanelTab) {
        invoke2(nativeStylePanelTab);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(NativeStylePanelTab p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        EditTextInputUIComponent editTextInputUIComponent = (EditTextInputUIComponent) this.receiver;
        editTextInputUIComponent.getClass();
        editTextInputUIComponent.setState(new ALambdaS490S0200000_17(p0, editTextInputUIComponent, 359));
        boolean z = true;
        TextMobUtilKt.LIZIZ(editTextInputUIComponent.getCreationData(), EditTextInputUIComponent.t1(p0), true);
        if (p0 != NativeStylePanelTab.KEYBOARD) {
            z = false;
        }
        editTextInputUIComponent.o1(z);
    }
}
