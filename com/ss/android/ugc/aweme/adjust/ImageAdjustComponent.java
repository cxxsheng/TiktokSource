package com.ss.android.ugc.aweme.adjust;

import X.AbstractC2274651Dts;
import X.C1AOW;
import X.InterfaceC680210QfQ;
import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ui_component.UiComponent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImageAdjustComponent extends UiComponent<ImageAdjustViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final ImageAdjustScene j;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, ImageAdjustViewModel> x0() {
        return AFLambdaS373S0000000_17.get$arr$(1);
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        if (this.h.isShowing(this.j)) {
            this.h.hide(this.j);
        }
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        if (!this.h.isAdded(this.j)) {
            this.h.add(this.i, this.j, "ImageAdjustScene");
        }
        if (!this.h.isShowing(this.j)) {
            this.h.show(this.j);
        }
    }

    public ImageAdjustComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, int i, C1AOW config) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(config, "config");
        this.g = diContainer;
        this.h = parentScene;
        this.i = i;
        this.j = new ImageAdjustScene(diContainer, config);
    }
}
