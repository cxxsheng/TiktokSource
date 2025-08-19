package com.bytedance.ies.powerpreload.retrofit;

import X.C1882240yyJ;
import X.InterfaceC1882210yyG;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.powerpreload.task.Task;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;

/* loaded from: classes32.dex */
public final class RetrofitTask extends Task<InterfaceC1882210yyG<Object, ?>> {
    public static final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(100));
    public CallbackRunnable _d_p;
    public final IRetrofitFactory g;

    @Override // com.bytedance.ies.powerpreload.task.Task
    public final Object LIZIZ() {
        try {
            return ((InterfaceC1882210yyG) this.c).preload(this.e, new ALambdaS921S0100000_37(this, 98));
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.powerpreload.retrofit.RetrofitTask", "exe", "java/io/IOException", ProfileManager.VERSION);
            return Boolean.valueOf(((InterfaceC1882210yyG) this.c).handleException(e));
        }
    }

    public RetrofitTask(InterfaceC1882210yyG<Object, ?> interfaceC1882210yyG, C1882240yyJ c1882240yyJ, Bundle bundle, IRetrofitFactory iRetrofitFactory) {
        super(interfaceC1882210yyG, c1882240yyJ, bundle);
        this.g = iRetrofitFactory;
    }
}
