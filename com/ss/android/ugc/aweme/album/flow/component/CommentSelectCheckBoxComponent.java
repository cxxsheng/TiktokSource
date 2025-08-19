package com.ss.android.ugc.aweme.album.flow.component;

import X.AbstractC2274651Dts;
import X.C0QOT;
import X.C0QV7;
import X.C0QV8;
import X.C0QV9;
import X.InterfaceC680210QfQ;
import android.widget.LinearLayout;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CommentSelectCheckBoxComponent extends UISlotComponent<C0QOT, C0QV7, C0QV9, C0QV8> implements C0QOT, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final C0QV7 b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<C0QV7> getSceneInstance() {
        return new ALambdaS847S0100000_16(this, 182);
    }

    @Override // X.C0QOT
    public final DmtTextView OJ() {
        DmtTextView dmtTextView = this.b.c;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indexTxt");
            return null;
        }
        return dmtTextView;
    }

    @Override // X.C0QOT
    public final LinearLayout QT0() {
        LinearLayout linearLayout = this.b.b;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectLayout");
            return null;
        }
        return linearLayout;
    }

    @Override // X.C0QOT
    public final DmtTextView UR0() {
        DmtTextView dmtTextView = this.b.d;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tipTxt");
            return null;
        }
        return dmtTextView;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0QV9> getDefaultStates() {
        return AFLambdaS314S0000000_16.get$arr$(75);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0QV8> getSceneActions() {
        return AFLambdaS314S0000000_16.get$arr$(76);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentSelectCheckBoxComponent(AbstractC2274651Dts parent, ObjectContainer diContainer) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        C0QV7 c0qv7 = new C0QV7(parent, diContainer);
        attachStateAndAction(c0qv7);
        this.b = c0qv7;
    }
}
