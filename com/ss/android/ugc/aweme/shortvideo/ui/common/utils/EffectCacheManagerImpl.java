package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import X.C0GU1;
import androidx.collection.RenamedLruCache;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.services.video.IEffectCacheManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.EffectCacheManagerImpl;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EffectCacheManagerImpl implements IEffectCacheManager {
    public static final IEffectCacheManager.EffectInfo LJ = new IEffectCacheManager.EffectInfo("", "");
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(586));
    public final RenamedLruCache<String, IEffectCacheManager.EffectInfo> LIZIZ = new RenamedLruCache<>(30);
    public final Map<String, IEffectCacheManager.LazyNotifier> LIZJ = Collections.synchronizedMap(new HashMap());
    public final Object LIZLLL = new Object();

    @Override // com.ss.android.ugc.aweme.services.video.IEffectCacheManager
    public final IEffectCacheManager.EffectInfo getEffectInfo(String id) {
        IEffectCacheManager.EffectInfo effectInfo;
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.LIZLLL) {
            IEffectCacheManager.EffectInfo effectInfo2 = this.LIZIZ.get(id);
            if (!(!Intrinsics.areEqual(effectInfo2, LJ))) {
                effectInfo2 = null;
            }
            effectInfo = effectInfo2;
        }
        return effectInfo;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IEffectCacheManager
    public final void preloadEffectInfo(final String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.LIZLLL) {
            if (this.LIZIZ.get(id) != null) {
                return;
            }
            this.LIZIZ.put(id, LJ);
            ((C0GU1) this.LIZ.getValue()).LIZ(CollectionsKt__CollectionsJVMKt.listOf(id), null, new IFetchEffectListByIdsListener() { // from class: X.0JlT
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                public final void onFail(ExceptionResult exceptionResult) {
                    EffectCacheManagerImpl effectCacheManagerImpl = this.LIZ;
                    Object obj = effectCacheManagerImpl.LIZLLL;
                    String str = id;
                    synchronized (obj) {
                        effectCacheManagerImpl.LIZIZ.remove(str);
                        effectCacheManagerImpl.LIZJ.remove(str);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectListResponse effectListResponse) {
                    List<Effect> data;
                    Object next;
                    IEffectCacheManager.LazyNotifier lazyNotifierRemove;
                    EffectListResponse effectListResponse2 = effectListResponse;
                    if (effectListResponse2 != null && (data = effectListResponse2.getData()) != null) {
                        String str = id;
                        Iterator<T> it = data.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((Effect) next).getOriginal_effect_id(), str)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        Effect effect = (Effect) next;
                        if (effect != null) {
                            IEffectCacheManager.EffectInfo effectInfo = new IEffectCacheManager.EffectInfo(effect.getId(), effect.getName());
                            EffectCacheManagerImpl effectCacheManagerImpl = this.LIZ;
                            Object obj = effectCacheManagerImpl.LIZLLL;
                            String str2 = id;
                            synchronized (obj) {
                                effectCacheManagerImpl.LIZIZ.put(str2, effectInfo);
                                lazyNotifierRemove = effectCacheManagerImpl.LIZJ.remove(str2);
                            }
                            if (lazyNotifierRemove != null) {
                                lazyNotifierRemove.onEffectInfoLoaded(effectInfo);
                                return;
                            }
                            return;
                        }
                    }
                    EffectCacheManagerImpl effectCacheManagerImpl2 = this.LIZ;
                    Object obj2 = effectCacheManagerImpl2.LIZLLL;
                    String str3 = id;
                    synchronized (obj2) {
                        effectCacheManagerImpl2.LIZIZ.remove(str3);
                        effectCacheManagerImpl2.LIZJ.remove(str3);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.services.video.IEffectCacheManager
    public final IEffectCacheManager.EffectInfo observeEffectLoad(LifecycleOwner owner, final String id, IEffectCacheManager.LazyNotifier lazyNotifier) {
        IEffectCacheManager.EffectInfo effectInfo;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(lazyNotifier, "lazyNotifier");
        synchronized (this.LIZLLL) {
            effectInfo = this.LIZIZ.get(id);
            if (effectInfo == null || Intrinsics.areEqual(effectInfo, LJ)) {
                if (Intrinsics.areEqual(effectInfo, LJ)) {
                    Map<String, IEffectCacheManager.LazyNotifier> lazyNotifiers = this.LIZJ;
                    Intrinsics.checkNotNullExpressionValue(lazyNotifiers, "lazyNotifiers");
                    lazyNotifiers.put(id, lazyNotifier);
                    owner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0JlP
                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            if (event == Lifecycle.Event.ON_DESTROY) {
                                onDestroy();
                            }
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                        public final void onDestroy() {
                            this.a.LIZJ.remove(id);
                        }
                    });
                }
                effectInfo = null;
            }
        }
        return effectInfo;
    }
}
