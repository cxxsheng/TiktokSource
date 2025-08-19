package com.bytedance.bdp.app.interactgame.core;

import android.app.Application;
import com.bytedance.bdp.app.miniapp.core.IAppContextCreator;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractGameContextCreator implements IAppContextCreator<InteractGameContext> {
    public static final Lazy<InteractGameContextCreator> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(22));

    @Override // com.bytedance.bdp.app.miniapp.core.IAppContextCreator
    public final BdpAppContext createContext(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        return new InteractGameContext(application);
    }
}
