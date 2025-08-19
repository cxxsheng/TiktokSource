package com.ss.android.ugc.aweme.familiar.dot;

import X.C1IWH;
import X.C1IWI;
import X.C893103Ug;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.familiar.notice.FTDListener;
import com.ss.android.ugc.aweme.familiar.notice.IFTDListenerService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FTDListenerService implements IFTDListenerService {
    public static volatile FTDListenerService LIZLLL;
    public volatile boolean LIZ;
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public final ConcurrentHashMap<FTDListener, C893103Ug> LIZJ = new ConcurrentHashMap<>();

    public static FTDListenerService LIZJ() {
        if (LIZLLL == null) {
            synchronized (FTDListenerService.class) {
                if (LIZLLL == null) {
                    LIZLLL = new FTDListenerService();
                }
            }
        }
        return LIZLLL;
    }

    public static IFTDListenerService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFTDListenerService.class, false);
        if (serviceFromMap != null) {
            return (IFTDListenerService) serviceFromMap;
        }
        return LIZJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.familiar.notice.IFTDListenerService
    public final void init() {
        if (this.LIZIZ.compareAndSet(false, true)) {
            ServiceManager.get();
            for (final FTDListener listener : MonsterSingleTon.com_ss_android_ugc_aweme_familiar_notice_FTDListener(false)) {
                final C1IWI config = C1IWH.LIZ();
                Intrinsics.checkNotNull(listener);
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(listener, "listener");
                final ConcurrentHashMap<FTDListener, C893103Ug> concurrentHashMap = this.LIZJ;
                concurrentHashMap.put(listener, new ByteXGenericLifecycleObserver(listener, config, concurrentHashMap) { // from class: X.03Ug
                    public final FTDListener a;
                    public final C1IWI b;
                    public final Map<FTDListener, C893103Ug> c;

                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        getClass();
                        this.c.remove(this.a);
                    }

                    {
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        Intrinsics.checkNotNullParameter(config, "registerConfig");
                        Intrinsics.checkNotNullParameter(concurrentHashMap, "map");
                        this.a = listener;
                        this.b = config;
                        this.c = concurrentHashMap;
                    }
                });
            }
            this.LIZ = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.IFTDListenerService
    public final void LIZ(Function1<? super FTDListener, Unit> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.LIZ) {
            init();
        }
        Iterator<Map.Entry<FTDListener, C893103Ug>> it = this.LIZJ.entrySet().iterator();
        while (it.hasNext()) {
            event.invoke(it.next().getKey());
        }
    }
}
