package com.bytedance.locallife.poi.dito.container.ui;

import X.C1910330zhc;
import X.InterfaceC1906270zb4;
import android.content.Context;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.AFLambdaS436S0000000_23;

/* loaded from: classes17.dex */
public final class DitoSketchViewAgent implements InterfaceC1906270zb4 {
    public final Function2<Context, C1910330zhc, BaseDitoView<?>> LIZ = AFLambdaS417S0000000_4.get$arr$(27);
    public final Function2<DitoViewModel, C1910330zhc, BaseDitoModel<?>> LIZIZ = AFLambdaS436S0000000_23.get$arr$(20);

    @Override // X.InterfaceC1906270zb4
    public final String getSubType() {
        return "dito_container_sketch";
    }

    @Override // X.InterfaceC1906290zb6
    public final Function2<Context, C1910330zhc, BaseDitoView<?>> LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1906290zb6
    public final Function2<DitoViewModel, C1910330zhc, BaseDitoModel<?>> LIZIZ() {
        return this.LIZIZ;
    }
}
