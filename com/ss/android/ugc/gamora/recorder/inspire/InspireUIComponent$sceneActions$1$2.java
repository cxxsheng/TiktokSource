package com.ss.android.ugc.gamora.recorder.inspire;

import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public /* synthetic */ class InspireUIComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public InspireUIComponent$sceneActions$1$2(Object obj) {
        super(0, obj, InspireUIComponent.class, "fetchPanels", "fetchPanels()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InspireUIComponent inspireUIComponent = (InspireUIComponent) this.receiver;
        inspireUIComponent.getClass();
        inspireUIComponent.setState(AFLambdaS362S0000000_9.get$arr$(612));
        inspireUIComponent.s0().v60();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InspireUIComponent$fetchPanels$2(inspireUIComponent, null), 3, null);
    }
}
