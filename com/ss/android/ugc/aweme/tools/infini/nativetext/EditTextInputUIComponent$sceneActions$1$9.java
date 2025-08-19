package com.ss.android.ugc.aweme.tools.infini.nativetext;

import com.ss.android.ugc.aweme.tools.infini.text.util.TextMobUtilKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class EditTextInputUIComponent$sceneActions$1$9 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public EditTextInputUIComponent$sceneActions$1$9(Object obj) {
        super(1, obj, EditTextInputUIComponent.class, "changeBackgroundColor", "changeBackgroundColor(J)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        EditTextInputUIComponent editTextInputUIComponent = (EditTextInputUIComponent) this.receiver;
        editTextInputUIComponent.getClass();
        int iIndexOf = ArraysKt___ArraysKt.indexOf(EditTextInputUIComponent.z, Long.valueOf(j));
        int i = (int) j;
        editTextInputUIComponent.p1().ot(i);
        TextMobUtilKt.LJIIIZ(editTextInputUIComponent.getCreationData(), i);
        Long l = (Long) ArraysKt___ArraysKt.getOrNull(EditTextInputUIComponent.A, iIndexOf);
        if (l != null) {
            editTextInputUIComponent.p1().E70(null, null, null, Integer.valueOf((int) l.longValue()), null);
        }
    }
}
