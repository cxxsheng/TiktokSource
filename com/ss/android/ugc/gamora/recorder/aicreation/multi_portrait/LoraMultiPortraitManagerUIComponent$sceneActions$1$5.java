package com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait;

import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public /* synthetic */ class LoraMultiPortraitManagerUIComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public LoraMultiPortraitManagerUIComponent$sceneActions$1$5(Object obj) {
        super(1, obj, LoraMultiPortraitManagerUIComponent.class, "selectDefaultPortraitModel", "selectDefaultPortraitModel(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent = (LoraMultiPortraitManagerUIComponent) this.receiver;
        loraMultiPortraitManagerUIComponent.getClass();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new LoraMultiPortraitManagerUIComponent$selectDefaultPortraitModel$1(p0, System.currentTimeMillis(), loraMultiPortraitManagerUIComponent, null), 3, null);
    }
}
