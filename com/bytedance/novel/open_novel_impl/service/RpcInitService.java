package com.bytedance.novel.open_novel_impl.service;

import android.app.Application;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.novel.open_novel_api.service.IRpcInitService;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;

/* loaded from: classes43.dex */
public final class RpcInitService implements IRpcInitService {
    public static volatile boolean LIZ;
    public static volatile RpcInitService LIZIZ;

    static {
        new Companion(0);
    }

    public static RpcInitService LIZ() {
        if (LIZIZ == null) {
            synchronized (RpcInitService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new RpcInitService();
                }
            }
        }
        return LIZIZ;
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.novel.open_novel_api.service.IRpcInitService
    public final void tryInitRpc() {
        if (LIZ) {
            ALog.i(FunctoolsKt.LIZIZ(this), "Rpc already init ");
            return;
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if ((applicationContext instanceof Application) && applicationContext != null) {
            LIZ = true;
        }
    }
}
