package com.ss.android.ugc.gamora.scene;

import X.C0GR3;
import X.C0GX3;
import X.InterfaceC680210QfQ;
import X.InterfaceC740980SvF;
import android.content.ComponentCallbacks2;
import android.os.Bundle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public abstract class KeyEventScene extends Scene implements InterfaceC680210QfQ {
    public final Lazy a;
    public final Lazy b;

    public abstract boolean onBackPressed();

    @Override // com.bytedance.scene.Scene
    public void onDestroyView() {
        C0GX3 c0gx3;
        InterfaceC740980SvF interfaceC740980SvF = (InterfaceC740980SvF) this.a.getValue();
        if (interfaceC740980SvF == null) {
            ComponentCallbacks2 activity = getActivity();
            if ((activity instanceof C0GX3) && (c0gx3 = (C0GX3) activity) != null) {
                c0gx3.LJJIJIIJIL((C0GR3) this.b.getValue());
            }
        } else {
            interfaceC740980SvF.LJJIJIIJIL((C0GR3) this.b.getValue());
        }
        super.onDestroyView();
    }

    public KeyEventScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1320));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1321));
    }

    @Override // com.bytedance.scene.Scene
    public void onActivityCreated(Bundle bundle) {
        C0GX3 c0gx3;
        super.onActivityCreated(bundle);
        InterfaceC740980SvF interfaceC740980SvF = (InterfaceC740980SvF) this.a.getValue();
        if (interfaceC740980SvF == null) {
            ComponentCallbacks2 activity = getActivity();
            if ((activity instanceof C0GX3) && (c0gx3 = (C0GX3) activity) != null) {
                c0gx3.LJJLIL((C0GR3) this.b.getValue());
                return;
            }
            return;
        }
        interfaceC740980SvF.LJJLIL((C0GR3) this.b.getValue());
    }
}
