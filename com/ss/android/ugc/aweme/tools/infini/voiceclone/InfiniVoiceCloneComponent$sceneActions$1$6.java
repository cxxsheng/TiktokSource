package com.ss.android.ugc.aweme.tools.infini.voiceclone;

import X.InterfaceC730710Seg;
import X.InterfaceC737140Sp3;
import X.InterfaceC737250SpE;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes44.dex */
public /* synthetic */ class InfiniVoiceCloneComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniVoiceCloneComponent$sceneActions$1$6(Object obj) {
        super(0, obj, InfiniVoiceCloneComponent.class, "clickUse", "clickUse()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InterfaceC730710Seg interfaceC730710Seg;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC737250SpE readTextEffectApi;
        String name;
        InfiniVoiceCloneComponent infiniVoiceCloneComponent = (InfiniVoiceCloneComponent) this.receiver;
        Effect effect = infiniVoiceCloneComponent.q;
        if (effect != null && (name = effect.getName()) != null && StringsKt__StringsJVMKt.startsWith$default(name, "我的声音", false, 2, null)) {
            infiniVoiceCloneComponent.r++;
        }
        Effect effect2 = infiniVoiceCloneComponent.q;
        if (effect2 != null && (interfaceC730710Seg = (InterfaceC730710Seg) infiniVoiceCloneComponent.e.getValue(infiniVoiceCloneComponent, InfiniVoiceCloneComponent.B[2])) != null && (interfaceC737140Sp3Hf0 = interfaceC730710Seg.hf0()) != null && (readTextEffectApi = interfaceC737140Sp3Hf0.getReadTextEffectApi()) != null) {
            readTextEffectApi.p30(effect2, true);
        }
        infiniVoiceCloneComponent.hide();
    }
}
