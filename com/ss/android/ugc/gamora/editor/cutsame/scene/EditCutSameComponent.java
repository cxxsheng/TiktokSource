package com.ss.android.ugc.gamora.editor.cutsame.scene;

import X.AbstractC2274651Dts;
import X.InterfaceC680210QfQ;
import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.cutsame.viewModel.CutSameShowViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditCutSameComponent extends UiComponent<CutSameShowViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final Lazy j;
    public final Function1<Lifecycle, CutSameShowViewModel> k;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, CutSameShowViewModel> x0() {
        return this.k;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        ALambdaS848S0100000_17 aLambdaS848S0100000_17 = new ALambdaS848S0100000_17(this, 896);
        if (!this.h.isAdded((Scene) this.j.getValue())) {
            this.h.add(this.i, (Scene) this.j.getValue(), "CutSameRootScene");
            aLambdaS848S0100000_17.invoke();
        } else {
            aLambdaS848S0100000_17.invoke();
        }
    }

    public EditCutSameComponent(ObjectContainer diContainer, EditRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.ojy;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 895));
        this.k = AFLambdaS373S0000000_17.get$arr$(282);
    }
}
