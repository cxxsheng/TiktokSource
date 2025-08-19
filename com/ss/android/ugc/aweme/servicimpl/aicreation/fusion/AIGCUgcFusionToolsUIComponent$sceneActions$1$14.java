package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes2.dex */
public /* synthetic */ class AIGCUgcFusionToolsUIComponent$sceneActions$1$14 extends FunctionReferenceImpl implements Function0<Unit> {
    public AIGCUgcFusionToolsUIComponent$sceneActions$1$14(Object obj) {
        super(0, obj, AIGCUgcFusionToolsUIComponent.class, "onClickGenerateBtn", "onClickGenerateBtn()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent = (AIGCUgcFusionToolsUIComponent) this.receiver;
        aIGCUgcFusionToolsUIComponent.q = true;
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(aIGCUgcFusionToolsUIComponent), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AIGCUgcFusionToolsUIComponent$onClickGenerateBtn$1(aIGCUgcFusionToolsUIComponent, null), 2, null);
    }
}
