package com.ss.android.ugc.aweme.tools.infini.nativetext;

import com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent;
import com.ss.android.ugc.aweme.nativetext.NativeStylePanelTab;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class EditTextInputUIComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public EditTextInputUIComponent$sceneActions$1$4(Object obj) {
        super(1, obj, EditTextInputUIComponent.class, "onPageSelected", "onPageSelected(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        boolean z;
        BaseNativeTextInputUIComponent baseNativeTextInputUIComponent = (BaseNativeTextInputUIComponent) this.receiver;
        NativeStylePanelTab nativeStylePanelTab = (NativeStylePanelTab) CollectionsKt___CollectionsKt.getOrNull(baseNativeTextInputUIComponent.getState().LJI, i);
        if (nativeStylePanelTab != null) {
            baseNativeTextInputUIComponent.setState(new ALambdaS901S0100000_17(nativeStylePanelTab, 626));
            if (nativeStylePanelTab == NativeStylePanelTab.KEYBOARD) {
                z = true;
            } else {
                z = false;
            }
            baseNativeTextInputUIComponent.o1(z);
        }
    }
}
