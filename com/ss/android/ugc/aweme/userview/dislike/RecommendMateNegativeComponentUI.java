package com.ss.android.ugc.aweme.userview.dislike;

import X.AbstractC19374210kD;
import X.C19357310hU;
import X.C19358010hb;
import X.C19358110hc;
import X.C19368510jI;
import X.C556800Llr;
import X.InterfaceC19371110ji;
import X.InterfaceC19371610jn;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes33.dex */
public final class RecommendMateNegativeComponentUI extends AbstractC19374210kD<InterfaceC19371610jn, C19357310hU, C19358110hc, C19358010hb, InterfaceC19371110ji> {
    @Override // X.AbstractC19374210kD, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC19374210kD
    public final void onCreate() {
        super.onCreate();
        C556800Llr.LIZ(LIZLLL(), this.a.LIZIZ, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.userview.dislike.RecommendMateNegativeComponentUI$observeStateChanged$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C19358010hb) obj).LIZIZ);
            }
        }, new ALambdaS922S0100000_38(this, 968));
        ViewExtensionFunctionsKt.onDebounceClick(500L, this.b.asView(), new ALambdaS922S0100000_38(this, 969));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendMateNegativeComponentUI(C19368510jI context, InterfaceC19371610jn view, InterfaceC19371110ji logic) {
        super(context, view, logic);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(logic, "logic");
    }
}
