package com.ss.android.ugc.aweme.bizmodule.common.preload;

import X.InterfaceC989970blA;
import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bytekn.foundation.logger.Log;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public abstract class BasePreloadService implements InterfaceC989970blA, IColdStartPreloadService {
    public static volatile BasePreloadService LIZJ;
    public boolean LIZ;
    public boolean LIZIZ;

    public BasePreloadService() {
        this(0);
    }

    public static BasePreloadService LJII() {
        if (LIZJ == null) {
            synchronized (BasePreloadService.class) {
                if (LIZJ == null) {
                    LIZJ = new BasePreloadService();
                }
            }
        }
        return LIZJ;
    }

    public boolean LJFF() {
        return !this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.common.preload.IColdStartPreloadService
    public final void LIZ() {
        if (!LJFF()) {
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("团购预加载的任务【");
            sb.append(name());
            sb.append("】已经在团购页做过了预加载，冷启不再触发预加载");
            log.d("CommonColdStartPreloadLegoTask", StringBuilderCache.release(sb));
            return;
        }
        this.LIZIZ = true;
        LIZJ();
    }

    public BasePreloadService(int i) {
        this.LIZ = false;
        this.LIZIZ = false;
        AppContextManager.INSTANCE.getApplicationContext().registerComponentCallbacks(new ComponentCallbacks() { // from class: X.02ff
            @Override // android.content.ComponentCallbacks
            public final void onConfigurationChanged(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            }

            @Override // android.content.ComponentCallbacks
            public final void onLowMemory() {
                this.a.LIZLLL();
            }
        });
    }

    public boolean LJI(Fragment fragment, NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        return !this.LIZIZ;
    }

    public final void LJIIIIZZ(final Fragment fragment, final NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        if (!LJI(fragment, nearbyPageType)) {
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("团购预加载的任务【");
            sb.append(name());
            sb.append("】已经在冷启做过了预加载，进页面不再触发预加载");
            log.d("CommonColdStartPreloadLegoTask", StringBuilderCache.release(sb));
            return;
        }
        this.LIZ = true;
        if (fragment instanceof NearbyC2BaseFragment) {
            ((NearbyC2BaseFragment) fragment).GV().c.addObserver(new ByteXGenericLifecycleObserver(this) { // from class: X.0bl9
                public final /* synthetic */ InterfaceC989970blA a;

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    this.a.LIZIZ(fragment, nearbyPageType);
                }

                {
                    this.a = this;
                }
            });
            LJ(fragment, nearbyPageType);
        }
    }
}
