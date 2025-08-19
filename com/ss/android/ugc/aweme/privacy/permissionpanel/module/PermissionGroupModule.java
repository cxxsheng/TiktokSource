package com.ss.android.ugc.aweme.privacy.permissionpanel.module;

import X.AbstractC2255671DAk;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public abstract class PermissionGroupModule extends AbstractC2255671DAk {
    public final List<AbstractC2255671DAk> LIZIZ;

    @Override // X.AbstractC2255671DAk, X.C0WTE
    public final void onCreate() {
        LIZLLL(AFLambdaS407S0000000_48.get$arr$(BuildConfig.VERSION_CODE));
    }

    @Override // X.AbstractC2255671DAk, X.C0WTE
    public final void onDestroyView() {
        LIZLLL(AFLambdaS407S0000000_48.get$arr$(122));
    }

    @Override // X.AbstractC2255671DAk, X.C0WTE
    public final void onStart() {
        LIZLLL(AFLambdaS407S0000000_48.get$arr$(123));
    }

    @Override // X.AbstractC2255671DAk, X.C0WTE
    public final void onStop() {
        LIZLLL(AFLambdaS407S0000000_48.get$arr$(124));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionGroupModule(PermissionPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ = new ArrayList();
    }

    public final void LIZLLL(Function1<? super AbstractC2255671DAk, Unit> function1) {
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    public final void LJ(AbstractC2255671DAk module) {
        Intrinsics.checkNotNullParameter(module, "module");
        if (!((ArrayList) this.LIZIZ).contains(module)) {
            ((ArrayList) this.LIZIZ).add(module);
        }
    }
}
