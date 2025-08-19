package com.ss.android.ugc.aweme.homepage.tab;

import com.ss.android.ugc.aweme.homepage.api.IHomeDataHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.HandlerHub;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class HomeDataHandlerImpl implements IHomeDataHandler {
    public static volatile HomeDataHandlerImpl LIZIZ;
    public IHandler LIZ;

    public static HomeDataHandlerImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (HomeDataHandlerImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HomeDataHandlerImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataHandler
    public final synchronized IHandler LIZ() {
        IHandler iHandler;
        if (this.LIZ == null) {
            this.LIZ = HandlerHub.INSTANCE.createHandler("home_data_service");
        }
        iHandler = this.LIZ;
        Intrinsics.checkNotNull(iHandler);
        return iHandler;
    }
}
