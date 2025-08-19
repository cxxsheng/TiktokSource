package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import X.C0GJP;
import X.C0GQV;
import X.C419480GQd;
import X.C419560GQl;
import X.C419570GQm;
import X.InterfaceC419650GQu;
import X.InterfaceC419670GQw;
import X.InterfaceC568000M9j;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.repository.api.IMediaItem;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.InspirationRecommendRequest;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes2.dex */
public /* synthetic */ class AIGCUgcFusionToolsUIComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function1<InterfaceC419670GQw, Unit> {
    public AIGCUgcFusionToolsUIComponent$sceneActions$1$6(Object obj) {
        super(1, obj, AIGCUgcFusionToolsUIComponent.class, "onClickQuickSelectorItem", "onClickQuickSelectorItem(Lcom/ss/android/ugc/aweme/servicimpl/aicreation/model/IAIGCUgcFusionToolsPageQuickSelectorData;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC419670GQw interfaceC419670GQw) {
        invoke2(interfaceC419670GQw);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC419670GQw p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent = (AIGCUgcFusionToolsUIComponent) this.receiver;
        aIGCUgcFusionToolsUIComponent.getClass();
        if (p0 instanceof C419560GQl) {
            InterfaceC568000M9j interfaceC568000M9j = ((C419560GQl) p0).a;
            if (!(interfaceC568000M9j instanceof IMediaItem)) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(aIGCUgcFusionToolsUIComponent), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AIGCUgcFusionToolsUIComponent$onClickQuickSelectorItem$1(aIGCUgcFusionToolsUIComponent, interfaceC568000M9j, null), 2, null);
            return;
        }
        if (!(p0 instanceof C419480GQd)) {
            return;
        }
        aIGCUgcFusionToolsUIComponent.setState(new ALambdaS893S0100000_9(p0, 357));
        Keva keva = C0GJP.LIZ;
        C419480GQd c419480GQd = (C419480GQd) p0;
        C0GJP.LJIIIIZZ(c419480GQd.a.getModeIdImpl());
        C0GQV c0gqvU0 = aIGCUgcFusionToolsUIComponent.u0();
        InspirationRecommendRequest.Part part = InspirationRecommendRequest.Part.PORTRAIT;
        C419570GQm c419570GQm = InspirationRecommendRequest.Gender.Companion;
        AiPortraitModelStruct aiPortraitModelStruct = c419480GQd.a;
        c419570GQm.getClass();
        c0gqvU0.dA(new InspirationRecommendRequest(part, C419570GQm.LIZIZ(aiPortraitModelStruct)));
        aIGCUgcFusionToolsUIComponent.u0().js((InterfaceC419650GQu) p0, null);
        aIGCUgcFusionToolsUIComponent.W0("aigc_role");
    }
}
