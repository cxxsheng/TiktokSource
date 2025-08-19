package com.ss.android.ugc.aweme.shortvideo.subtitle;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public final /* synthetic */ class EditSubtitleScene$initView$3 extends FunctionReferenceImpl implements Function2<Integer, Boolean, Unit> {
    public EditSubtitleScene$initView$3(Object obj) {
        super(2, obj, EditSubtitleScene.class, "enterEditView", "enterEditView(IZ)V", 0);
    }

    public final void invoke(int i, boolean z) {
        ((EditSubtitleScene) this.receiver).LLJJJIL(i, z);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool) {
        invoke(num.intValue(), bool.booleanValue());
        return Unit.INSTANCE;
    }
}
