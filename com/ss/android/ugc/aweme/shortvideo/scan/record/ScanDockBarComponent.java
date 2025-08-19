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
public final class ScanDockBarComponent extends UiComponent<ScanDockBarViewModel> implements InterfaceC680210QfQ {
    public final AbstractC2274651Dts g;
    public final ObjectContainer h;
    public final Lazy i;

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
    public final Function1<Lifecycle, ScanDockBarViewModel> x0() {
        return new ALambdaS900S0100000_16(this, 567);
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        if (!this.g.isAdded((Scene) this.i.getValue())) {
            this.g.add(R.id.vo7, (Scene) this.i.getValue(), "ScanDockBarComponent");
        } else {
            this.g.show((Scene) this.i.getValue());
        }
    }

    public ScanDockBarComponent(ScanRecordRootScene parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.g = parentScene;
        this.h = diContainer;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 613));
    }
}
