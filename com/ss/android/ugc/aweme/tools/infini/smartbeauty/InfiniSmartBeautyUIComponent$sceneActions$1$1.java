package com.ss.android.ugc.aweme.tools.infini.smartbeauty;

import X.AbstractC769320Tzr;
import X.C0SM6;
import X.C1374340ll7;
import X.C1776250wDM;
import X.C1G59;
import X.C769310Tzq;
import X.C769330Tzs;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniSmartBeautyUIComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniSmartBeautyUIComponent$sceneActions$1$1(Object obj) {
        super(0, obj, InfiniSmartBeautyUIComponent.class, "applySmartBeauty", "applySmartBeauty()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        CompositeDisposable compositeDisposable;
        InfiniSmartBeautyUIComponent infiniSmartBeautyUIComponent = (InfiniSmartBeautyUIComponent) this.receiver;
        infiniSmartBeautyUIComponent.getClass();
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applySmartBeauty: ");
        sb.append(infiniSmartBeautyUIComponent.A0().r5().getData().getSmartBeautyData().isSmartBeauty());
        C1G59.LIZLLL(c1776250wDM, "InfiniSmartBeauty", StringBuilderCache.release(sb));
        if (!infiniSmartBeautyUIComponent.A0().r5().getData().getSmartBeautyData().isSmartBeauty()) {
            infiniSmartBeautyUIComponent.A0().r5().getData().getSmartBeautyData().setSmartBeauty(true);
            infiniSmartBeautyUIComponent.A0().rV("smart beauty", true);
            C0SM6 c0sm6 = (C0SM6) infiniSmartBeautyUIComponent.g.getValue(infiniSmartBeautyUIComponent, InfiniSmartBeautyUIComponent.f13464t[5]);
            if (c0sm6 != null && c0sm6.Th() && (CreationReviewerExtKt.j(infiniSmartBeautyUIComponent.getCreationData()) || CreationReviewerExtKt.LLLLLJIL(infiniSmartBeautyUIComponent.getCreationData()))) {
                AbstractC769320Tzr abstractC769320Tzr = infiniSmartBeautyUIComponent.n;
                C769310Tzq c769310Tzq = C769310Tzq.LIZ;
                if (Intrinsics.areEqual(abstractC769320Tzr, c769310Tzq)) {
                    infiniSmartBeautyUIComponent.o = c769310Tzq;
                    infiniSmartBeautyUIComponent.p = true;
                    InfiniProgressBarApi infiniProgressBarApi = infiniSmartBeautyUIComponent.f13465m;
                    if (infiniProgressBarApi != null) {
                        infiniProgressBarApi.Lb(C769330Tzs.LIZ);
                    }
                }
            }
            CompositeDisposable compositeDisposable2 = infiniSmartBeautyUIComponent.l;
            if (compositeDisposable2 != null && !compositeDisposable2.isDisposed() && (compositeDisposable = infiniSmartBeautyUIComponent.l) != null) {
                compositeDisposable.dispose();
            }
            infiniSmartBeautyUIComponent.l = new CompositeDisposable();
            infiniSmartBeautyUIComponent.setState(AFLambdaS387S0000000_29.get$arr$(345));
            C1374340ll7 c1374340ll7 = infiniSmartBeautyUIComponent.q;
            if (c1374340ll7 != null) {
                c1374340ll7.LIZJ = "color";
            }
            infiniSmartBeautyUIComponent.s0(false);
        }
    }
}
