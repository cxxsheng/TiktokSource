package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component;

import X.C419170GOy;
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
public /* synthetic */ class AIProfilePortraitArchivesUIComponent$sceneActions$1$8 extends FunctionReferenceImpl implements Function1<AiPortraitModelStruct, Unit> {
    public AIProfilePortraitArchivesUIComponent$sceneActions$1$8(Object obj) {
        super(1, obj, C419170GOy.class, "retryPortraitModel", "retryPortraitModel(Lcom/ss/android/ugc/aweme/aigc_kmp/server/model/AiPortraitModelStruct;)V", 0);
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
        C419170GOy c419170GOy = (C419170GOy) this.receiver;
        c419170GOy.getClass();
        if (AIGCRetryConfig.LIZ() && (retryDetailImpl = p0.getRetryDetailImpl()) != null && retryDetailImpl.getRetryPolicyImpl() != null) {
            String modeIdImpl = p0.getModeIdImpl();
            if (modeIdImpl != null) {
                LifecycleOwnerKt.getLifecycleScope(c419170GOy).launchWhenCreated(new AIProfilePortraitArchivesUIComponent$handleRetryWithRetryPolicy$1(p0, c419170GOy, modeIdImpl, null));
                return;
            }
            return;
        }
        String modeIdImpl2 = p0.getModeIdImpl();
        if (modeIdImpl2 == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AIProfilePortraitArchivesUIComponent$retryPortraitModel$1(modeIdImpl2, System.currentTimeMillis(), c419170GOy, null), 3, null);
    }
}
