package com.ss.android.ugc.aweme.userview.mate;

import X.AbstractC19374210kD;
import X.C19345910fe;
import X.C19360110hw;
import X.C19366110iu;
import X.C19368510jI;
import X.C556800Llr;
import X.InterfaceC19367210j5;
import X.InterfaceC19368310jG;
import X.InterfaceC19370110jY;
import X.InterfaceC19371010jh;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes33.dex */
public final class AddMateUI extends AbstractC19374210kD<InterfaceC19367210j5, C19345910fe, C19360110hw, C19366110iu, InterfaceC19371010jh> {
    public final InterfaceC19370110jY d;
    public final String e;

    @Override // X.AbstractC19374210kD, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddMateUI(C19368510jI context, InterfaceC19367210j5 view, InterfaceC19370110jY listener, InterfaceC19371010jh logic) {
        super(context, view, logic);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(logic, "logic");
        this.d = listener;
        this.e = "Social_Relation_AddMateUI";
        RelationLog.i("Social_Relation_AddMateUI", "AddMateUI init");
        RelationLog.i("Social_Relation_AddMateUI", "observeStateChanged called");
        C556800Llr.LIZ(LIZLLL(), this.a.LIZIZ, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.userview.mate.AddMateUI$observeStateChanged$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19366110iu) obj).LIZIZ;
            }
        }, new ALambdaS922S0100000_38(this, 977));
        InterfaceC19368310jG interfaceC19368310jGLIZ = logic.LJI().LIZ();
        if (interfaceC19368310jGLIZ != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, view.asView(), new ALambdaS511S0200000_38(this, interfaceC19368310jGLIZ, 168));
        }
    }
}
