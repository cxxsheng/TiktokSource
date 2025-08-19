package com.bytedance.ies.popviewmanager;

import X.AbstractC856610XcG;
import android.view.View;
import com.bytedance.ies.popviewmanager.IPopViewTask;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public abstract class BasePopViewTask<PopView> extends AbstractC856610XcG implements IPopViewTask<PopView> {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 382));

    @Override // X.C11DT
    public boolean canShowWithOtherTriggerPop() {
        if (!Intrinsics.areEqual(this.a.getValue(), View.class) && this.a.getValue() != null) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public View getRootView(PopView popview) {
        return IPopViewTask.DefaultImpls.getRootView(this, popview);
    }
}
