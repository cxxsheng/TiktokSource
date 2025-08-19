package com.ss.android.ugc.aweme.tools.infini.beauty.business;

import X.C698360RKt;
import X.C701020RUz;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.ui.state.MutableStateContainer;
import com.ss.android.ugc.aweme.data.CKBeautyUIChangeType;
import com.ss.android.ugc.aweme.tools.infini.beauty.InfiniBeautyPanelComponent;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class InfiniBeautyContext {
    public final LifecycleOwner LIZ;
    public final MutableStateContainer<C698360RKt> LIZIZ;
    public final MutableStateContainer<C701020RUz> LIZJ;

    public final C698360RKt LIZ() {
        return this.LIZIZ.LIZ;
    }

    public final void LIZIZ(Function1<? super C701020RUz, Unit> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZJ.LJ.observe(this.LIZ, Lifecycle.State.STARTED, new ALambdaS900S0100000_16(observer, (Function1<? super Throwable, Unit>) 1002));
    }

    public final void LIZJ(CKBeautyUIChangeType changeType) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        this.LIZJ.LIZLLL(new ALambdaS900S0100000_16(changeType, 1003));
    }

    public final void LIZLLL(C698360RKt data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZIZ.LIZLLL(new ALambdaS900S0100000_16(data, 1004));
    }

    public InfiniBeautyContext(InfiniBeautyPanelComponent lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = new MutableStateContainer<>(new C698360RKt(new ArrayList()));
        this.LIZJ = new MutableStateContainer<>(new C701020RUz(0));
    }
}
