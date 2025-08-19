package com.bytedance.android.window.shop.innerflow.holder.element.presenter;

import com.bytedance.android.window.shop.innerflow.widget.ControllerState;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes7.dex */
public /* synthetic */ class ECWindowInnerFlowVideoElementPresenter$ecVideoViewPlayable$2$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    public ECWindowInnerFlowVideoElementPresenter$ecVideoViewPlayable$2$1(Object obj) {
        super(0, obj, ECWindowInnerFlowVideoElementPresenter.class, "isVolumeOn", "isVolumeOn()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z;
        Object value = ((QLiveData) ((ECWindowInnerFlowVideoElementPresenter) this.receiver).g.getValue()).getValue();
        if (value != null && value != ControllerState.ENABLED) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
