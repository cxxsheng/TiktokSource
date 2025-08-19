package com.bytedance.bdp.app.miniapp.core;

import android.app.Application;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.base.MiniAppContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppContextCreator implements IAppContextCreator<MiniAppContext> {
    public static final Lazy<MiniAppContextCreator> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(75));

    @Override // com.bytedance.bdp.app.miniapp.core.IAppContextCreator
    public final BdpAppContext createContext(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        return new MiniAppContext(application);
    }
}
