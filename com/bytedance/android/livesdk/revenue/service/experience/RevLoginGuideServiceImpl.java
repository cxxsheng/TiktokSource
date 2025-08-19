package com.bytedance.android.livesdk.revenue.service.experience;

import X.C07VH;
import X.C07WZ;
import X.C1803806vB;
import X.C1803906vC;
import com.bytedance.android.live.base.model.loginguide.LoginGuideScene;
import com.bytedance.android.live.room.api.login.ILoginGuideService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;

/* loaded from: classes34.dex */
public final class RevLoginGuideServiceImpl implements C07VH, C07WZ {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(327));

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07WZ
    public final boolean JV0() {
        return ((ILoginGuideService) this.a.getValue()).intercept(new C1803806vB(new C1803906vC(new LoginGuideScene() { // from class: X.07At
        })));
    }
}
