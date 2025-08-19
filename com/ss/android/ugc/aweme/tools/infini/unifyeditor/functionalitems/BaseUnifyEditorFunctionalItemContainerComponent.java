package com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems;

import X.C059P;
import X.C767950Txe;
import X.InterfaceC680210QfQ;
import X.InterfaceC767910Txa;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class BaseUnifyEditorFunctionalItemContainerComponent<T> extends UIStateComponent<T, C767950Txe, C059P> implements InterfaceC680210QfQ, InterfaceC767910Txa {
    public final ObjectContainer a;
    public final Function1<InterfaceC767910Txa, List<AbsUnifyEditorFunctionalItem>> b;

    @Override // X.InterfaceC680210QfQ
    public ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C767950Txe> getDefaultStates() {
        return new ALambdaS849S0100000_18(this, 818);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C059P> getSceneActions() {
        return new ALambdaS849S0100000_18(this, 819);
    }

    @Override // com.bytedance.als.LogicComponent
    public void onCreate() {
        super.onCreate();
        Iterator<T> it = getState().LIZ.iterator();
        while (it.hasNext()) {
            ((AbsUnifyEditorFunctionalItem) it.next()).LIZ();
        }
    }

    public BaseUnifyEditorFunctionalItemContainerComponent(Function1 installInternalItems, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(installInternalItems, "installInternalItems");
        this.a = diContainer;
        this.b = installInternalItems;
    }
}
