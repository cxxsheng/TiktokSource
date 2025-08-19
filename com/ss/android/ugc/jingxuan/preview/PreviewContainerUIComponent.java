package com.ss.android.ugc.jingxuan.preview;

import X.C1758120vk7;
import X.C470420IQb;
import X.InterfaceC673980QOz;
import X.InterfaceC680210QfQ;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class PreviewContainerUIComponent extends UISlotComponent<InterfaceC673980QOz, PreviewContainerScene, C470420IQb, C1758120vk7> implements InterfaceC673980QOz, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Function0<C470420IQb> b;
    public final Function0<C1758120vk7> c;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C470420IQb> getDefaultStates() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1758120vk7> getSceneActions() {
        return this.c;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<PreviewContainerScene> getSceneInstance() {
        return new ALambdaS880S0100000_49(this, 270);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewContainerUIComponent(PreviewRootScene parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = AFLambdaS347S0000000_49.get$arr$(188);
        this.c = new ALambdaS880S0100000_49(this, 269);
    }
}
