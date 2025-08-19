package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren;

import X.C03K5;
import X.C1713080uZT;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes29.dex */
public final class SinglePigeonDarenTipUI extends PigeonDarenTipUI {
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.PigeonDarenTipUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public PigeonDarenTipLogic provideLogic() {
        return new SinglePigeonDarenTipLogic(getInjectionAware());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.PigeonDarenTipUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.SinglePigeonDarenTipUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1713080uZT) obj).a);
            }
        }), AFLambdaS365S0000000_12.get$arr$(311)).observe(getLifecycleOwner(), new C03K5(new ALambdaS918S0100000_34(this, 132)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SinglePigeonDarenTipUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
