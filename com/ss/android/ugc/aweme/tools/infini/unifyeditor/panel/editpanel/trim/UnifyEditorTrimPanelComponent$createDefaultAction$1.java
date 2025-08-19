package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final /* synthetic */ class UnifyEditorTrimPanelComponent$createDefaultAction$1 extends FunctionReferenceImpl implements Function3<Integer, Boolean, String, Unit> {
    public UnifyEditorTrimPanelComponent$createDefaultAction$1(Object obj) {
        super(3, obj, UnifyEditorTrimPanelComponent.class, "selectSlotInternal", "selectSlotInternal(IZLjava/lang/String;)V", 0);
    }

    public final void invoke(int i, boolean z, String p2) {
        Intrinsics.checkNotNullParameter(p2, "p2");
        ((UnifyEditorTrimPanelComponent) this.receiver).B0(i, p2, z);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool, String str) {
        invoke(num.intValue(), bool.booleanValue(), str);
        return Unit.INSTANCE;
    }
}
