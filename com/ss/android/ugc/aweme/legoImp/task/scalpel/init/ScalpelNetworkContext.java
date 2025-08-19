package com.ss.android.ugc.aweme.legoImp.task.scalpel.init;

import X.C1274250j9g;
import X.InterfaceC1272780j7J;
import android.os.SystemClock;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.client.Header;
import com.ss.android.common.util.NetworkUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ScalpelNetworkContext implements InterfaceC1272780j7J {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.legoImp.task.scalpel.init.ScalpelNetworkContext$bootTime$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            return Long.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime());
        }
    });
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 206));

    @Override // X.InterfaceC1272780j7J
    public final C1274250j9g LIZ() {
        return new C1274250j9g();
    }

    @Override // X.InterfaceC1272780j7J
    public final boolean LIZJ() {
        return NetworkUtils.isWifi(ApplicationHolder.getApplication());
    }

    @Override // X.InterfaceC1272780j7J
    public final List<Header> LIZLLL() {
        return (ArrayList) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1272780j7J
    public final Object LIZIZ(Class clz, String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(clz, "clz");
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(host).build().create(clz);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return objCreate;
    }
}
