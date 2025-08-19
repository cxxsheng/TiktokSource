package com.bytedance.android.livesdk.livecommerce.livereplay.presenter;

import X.C0OEQ;
import X.C0OHI;
import X.C2308241FGp;
import X.C321390Cc2;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.AbsECScrollProductCardBaseVideModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes7.dex */
public final class ECTopButtonUIPresenter extends QPresenter {
    public final String a;
    public final ViewModelProvider.Factory b;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        AbsECScrollProductCardBaseVideModel absECScrollProductCardBaseVideModelLIZ = C0OEQ.LIZ(getQContext(), this.a, this.b);
        if (absECScrollProductCardBaseVideModelLIZ == null) {
            return;
        }
        C2308241FGp.LIZ(absECScrollProductCardBaseVideModelLIZ, getQContext().lifecycleOwner(), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.livereplay.presenter.ECTopButtonUIPresenter.onBind.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0OHI) obj).LIZ);
            }
        }, new ALambdaS487S0200000_14(this, absECScrollProductCardBaseVideModelLIZ, 17));
        C321390Cc2.LIZ(getQuery(), new ALambdaS898S0100000_14(absECScrollProductCardBaseVideModelLIZ, 69));
    }

    public ECTopButtonUIPresenter(String enterFrom, ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.a = enterFrom;
        this.b = factory;
    }
}
