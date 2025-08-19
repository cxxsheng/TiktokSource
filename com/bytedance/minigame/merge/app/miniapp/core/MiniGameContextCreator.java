package com.bytedance.minigame.merge.app.miniapp.core;

import X.C484670Iso;
import android.app.Application;
import com.bytedance.bdp.app.miniapp.core.IAppContextCreator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniGameContextCreator implements IAppContextCreator<C484670Iso> {
    public static final Companion Companion = new Companion();
    public static final Lazy<MiniGameContextCreator> instance$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(263));

    public static final MiniGameContextCreator getInstance() {
        return Companion.getInstance();
    }

    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getInstance$annotations() {
        }

        public final MiniGameContextCreator getInstance() {
            return MiniGameContextCreator.instance$delegate.getValue();
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.core.IAppContextCreator
    public C484670Iso createContext(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        return new C484670Iso(application);
    }
}
