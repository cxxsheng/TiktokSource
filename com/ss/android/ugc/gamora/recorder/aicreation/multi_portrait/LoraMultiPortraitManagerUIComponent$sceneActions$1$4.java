package com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait;

import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryDetail;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public /* synthetic */ class LoraMultiPortraitManagerUIComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function1<AiPortraitModelStruct, Unit> {
    public LoraMultiPortraitManagerUIComponent$sceneActions$1$4(Object obj) {
        super(1, obj, LoraMultiPortraitManagerUIComponent.class, "retryPortraitModel", "retryPortraitModel(Lcom/ss/android/ugc/aweme/aigc_kmp/server/model/AiPortraitModelStruct;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AiPortraitModelStruct aiPortraitModelStruct) {
        invoke2(aiPortraitModelStruct);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AiPortraitModelStruct p0) {
        AigcRetryDetail retryDetailImpl;
        Intrinsics.checkNotNullParameter(p0, "p0");
        LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent = (LoraMultiPortraitManagerUIComponent) this.receiver;
        loraMultiPortraitManagerUIComponent.getClass();
        if (AIGCRetryConfig.LIZ() && (retryDetailImpl = p0.getRetryDetailImpl()) != null && retryDetailImpl.getRetryPolicyImpl() != null) {
            String modeIdImpl = p0.getModeIdImpl();
            if (modeIdImpl != null) {
                LifecycleOwnerKt.getLifecycleScope(loraMultiPortraitManagerUIComponent).launchWhenCreated(new LoraMultiPortraitManagerUIComponent$handleRetryWithRetryPolicy$1(p0, loraMultiPortraitManagerUIComponent, modeIdImpl, null));
                return;
            }
            return;
        }
        String modeIdImpl2 = p0.getModeIdImpl();
        if (modeIdImpl2 == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new LoraMultiPortraitManagerUIComponent$retryPortraitModel$1(modeIdImpl2, System.currentTimeMillis(), loraMultiPortraitManagerUIComponent, null), 3, null);
    }
}
