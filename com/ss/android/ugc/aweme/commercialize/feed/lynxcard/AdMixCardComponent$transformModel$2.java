package com.ss.android.ugc.aweme.commercialize.feed.lynxcard;

import X.C1572910qvO;
import X.C959550ay6;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final /* synthetic */ class AdMixCardComponent$transformModel$2 extends FunctionReferenceImpl implements Function1<C959550ay6, Unit> {
    public AdMixCardComponent$transformModel$2(Object obj) {
        super(1, obj, AdMixCardComponent.class, "showAdLynxCardFail", "showAdLynxCardFail(Lcom/ss/android/ugc/aweme/ad/lynx/card/api/utils/AdLynxCardFailBackParams;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C959550ay6 c959550ay6) {
        invoke2(c959550ay6);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C959550ay6 p0) {
        QArchLiveData<C959550ay6> qArchLiveData;
        Intrinsics.checkNotNullParameter(p0, "p0");
        BaseLynxCardComponent baseLynxCardComponent = (BaseLynxCardComponent) this.receiver;
        baseLynxCardComponent.getClass();
        C1572910qvO c1572910qvO = baseLynxCardComponent.A;
        if (c1572910qvO != null && (qArchLiveData = c1572910qvO.f3439m) != null) {
            qArchLiveData.setValue(p0);
        }
    }
}
