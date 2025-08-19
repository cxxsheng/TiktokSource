package com.ss.android.ugc.aweme.tools.infini.beauty;

import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS43S0001000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniBeautyPanelComponent$sceneActions$1$10 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public InfiniBeautyPanelComponent$sceneActions$1$10(Object obj) {
        super(1, obj, InfiniBeautyPanelComponent.class, "changeProgress", "changeProgress(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        InfiniBeautyPanelComponent infiniBeautyPanelComponent = (InfiniBeautyPanelComponent) this.receiver;
        infiniBeautyPanelComponent.ik().tt0(i * 1000, "seekTime", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
        infiniBeautyPanelComponent.setState(new ALambdaS43S0001000_29(i, 19));
    }
}
