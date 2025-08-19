package com.bytedance.android.livesdk.livecommerce.livereplay.presenter;

import X.C0OEQ;
import X.C0OHI;
import X.C0OHS;
import X.C0OHT;
import X.C2308241FGp;
import X.C2330211G3c;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.AbsECScrollProductCardBaseVideModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes7.dex */
public final class ECScrollProductCardPresenter extends QPresenter {
    public final String a;
    public final ViewModelProvider.Factory b;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        AbsECScrollProductCardBaseVideModel absECScrollProductCardBaseVideModelLIZ = C0OEQ.LIZ(getQContext(), this.a, this.b);
        if (absECScrollProductCardBaseVideModelLIZ == null) {
            return;
        }
        C2308241FGp.LIZ(absECScrollProductCardBaseVideModelLIZ, getQContext().lifecycleOwner(), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.livereplay.presenter.ECScrollProductCardPresenter.onBind.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0OHI) obj).LIZ);
            }
        }, new ALambdaS487S0200000_14(this, absECScrollProductCardBaseVideModelLIZ, 16));
        C2330211G3c.LIZJ(absECScrollProductCardBaseVideModelLIZ, getQContext().lifecycleOwner(), Reflection.getOrCreateKotlinClass(C0OHT.class), new ALambdaS898S0100000_14(this, 67));
        C2330211G3c.LIZJ(absECScrollProductCardBaseVideModelLIZ, getQContext().lifecycleOwner(), Reflection.getOrCreateKotlinClass(C0OHS.class), new ALambdaS898S0100000_14(this, 68));
        absECScrollProductCardBaseVideModelLIZ.cl1(getQContext().context());
    }

    public ECScrollProductCardPresenter(String enterFrom, ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.a = enterFrom;
        this.b = factory;
    }
}
