package com.ss.android.ugc.aweme.tools.infini.slotedit;

import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS31S0001000_16;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class SlotEditComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public SlotEditComponent$sceneActions$1$2(Object obj) {
        super(1, obj, SlotEditComponent.class, "onProgressChanged", "onProgressChanged(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        SlotEditComponent slotEditComponent = (SlotEditComponent) this.receiver;
        slotEditComponent.ik().tt0(i * 1000, "slot_edit_seek", NLESeekFlag.EDITOR_SEEK_FLAG_OnGoing, null, null, null);
        slotEditComponent.setState(new ALambdaS31S0001000_16(i, 23));
    }
}
