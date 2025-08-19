package com.ss.android.ugc.gamora.recorder.aicreation.portrait;

import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public /* synthetic */ class LoraPortraitManagerUIComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public LoraPortraitManagerUIComponent$sceneActions$1$1(Object obj) {
        super(0, obj, LoraPortraitManagerUIComponent.class, "deleteAIPortraitModel", "deleteAIPortraitModel()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        LoraPortraitManagerUIComponent loraPortraitManagerUIComponent = (LoraPortraitManagerUIComponent) this.receiver;
        loraPortraitManagerUIComponent.getClass();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new LoraPortraitManagerUIComponent$deleteAIPortraitModel$1(loraPortraitManagerUIComponent, null), 3, null);
    }
}
