package com.ss.android.ugc.aweme.interceptor.strategy;

import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.interceptor.IPrefetchInterceptorService;
import com.ss.android.ugc.aweme.interceptor.PrefetchInterceptorServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes12.dex */
public final class LifeServiceUseTraceCore implements ILifeServiceUseTrace {
    public static volatile LifeServiceUseTraceCore LIZJ;
    public boolean LIZ;
    public long LIZIZ;

    public static LifeServiceUseTraceCore LIZJ() {
        if (LIZJ == null) {
            synchronized (LifeServiceUseTraceCore.class) {
                if (LIZJ == null) {
                    LIZJ = new LifeServiceUseTraceCore();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.interceptor.strategy.ILifeServiceUseTrace
    public final long LIZ() {
        if (this.LIZIZ == 0) {
            this.LIZIZ = Keva.getRepo("life_service_use_trace").getLong("last_use_ts", 0L);
        }
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.interceptor.strategy.ILifeServiceUseTrace
    public final void LIZIZ() {
        IPrefetchInterceptorService iPrefetchInterceptorServiceLIZLLL;
        List<BcmRawChain.Item> list;
        BcmRawChain.Item item;
        String btm;
        if (!this.LIZ) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPrefetchInterceptorService.class, false);
            if (serviceFromMap != null) {
                iPrefetchInterceptorServiceLIZLLL = (IPrefetchInterceptorService) serviceFromMap;
            } else {
                iPrefetchInterceptorServiceLIZLLL = PrefetchInterceptorServiceImpl.LIZLLL();
            }
            if (iPrefetchInterceptorServiceLIZLLL.enable()) {
                try {
                    BcmRawChain bcmChainByFinder = BtmSDK.INSTANCE.getBcmChainByFinder((PageFinder) null, 20, false);
                    if (bcmChainByFinder != null && (list = bcmChainByFinder.getList()) != null && (item = (BcmRawChain.Item) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null && (btm = item.getBtm()) != null && StringsKt__StringsKt.contains$default((CharSequence) btm, (CharSequence) "a2552", false, 2, (Object) null)) {
                        this.LIZ = true;
                        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.03aB
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LIZIZ = System.currentTimeMillis();
                                Keva.getRepo("life_service_use_trace").storeLong("last_use_ts", this.a.LIZIZ);
                            }
                        });
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.int2.str.LifeServiceUseTraceCore", "onTrackUpdate", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }
}
