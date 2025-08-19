package com.ss.android.ugc.aweme.tools.infini.previewactionbar;

import X.AbstractC2274651Dts;
import X.C05C9;
import X.C05CA;
import X.C0S0C;
import X.C0S0F;
import X.C1246504nU;
import X.InterfaceC680210QfQ;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniPreviewActionBarComponent extends UISlotComponent<C0S0C, C05C9, C05CA, C1246504nU> implements C0S0C, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final C0S0F b;
    public final Function0<C05CA> c;
    public final Function0<C1246504nU> d;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C05CA> getDefaultStates() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1246504nU> getSceneActions() {
        return this.d;
    }

    public /* synthetic */ InfiniPreviewActionBarComponent(AbstractC2274651Dts abstractC2274651Dts, ObjectContainer objectContainer) {
        this(abstractC2274651Dts, objectContainer, new C0S0F(null));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniPreviewActionBarComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer, C0S0F params) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = diContainer;
        this.b = params;
        this.c = new ALambdaS848S0100000_17(this, 667);
        this.d = new ALambdaS848S0100000_17(this, 668);
    }
}
