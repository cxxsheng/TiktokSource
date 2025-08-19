package com.ss.android.ugc.aweme.shortvideo.scan.record;

import X.AbstractC2274651Dts;
import X.InterfaceC680210QfQ;
import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ScanExitComponent extends UiComponent<ScanExitViewModel> implements InterfaceC680210QfQ {
    public final AbstractC2274651Dts g;
    public final ObjectContainer h;
    public final boolean i;
    public final Lazy j;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        B0();
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, ScanExitViewModel> x0() {
        return new ALambdaS900S0100000_16(this, 569);
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        if (!this.g.isAdded((Scene) this.j.getValue())) {
            this.g.add(R.id.vo7, (Scene) this.j.getValue(), "ScanExitComponent");
        } else {
            this.g.show((Scene) this.j.getValue());
        }
    }

    public ScanExitComponent(ObjectContainer diContainer, ScanRecordRootScene parentScene, boolean z) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.g = parentScene;
        this.h = diContainer;
        this.i = z;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 616));
    }
}
