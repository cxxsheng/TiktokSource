package com.ss.android.ugc.aweme.errorhandler;

import X.C2309591FLu;
import X.C790970Utg;
import X.C792860Uwj;
import X.InterfaceC790980Uth;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.errorhandler.HPErrorHandlerService;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class HPErrorHandlerService implements IHPErrorHandlerService {
    public static volatile HPErrorHandlerService LIZIZ;
    public final ConcurrentHashMap<String, WeakReference<InterfaceC790980Uth>> LIZ = new ConcurrentHashMap<>();

    public static HPErrorHandlerService LIZJ() {
        if (LIZIZ == null) {
            synchronized (HPErrorHandlerService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HPErrorHandlerService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.errorhandler.IHPErrorHandlerService
    public final void LIZIZ(String sceneId) {
        InterfaceC790980Uth interfaceC790980Uth;
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        WeakReference<InterfaceC790980Uth> weakReference = this.LIZ.get(sceneId);
        if (weakReference != null && (interfaceC790980Uth = weakReference.get()) != null) {
            interfaceC790980Uth.onClear();
        }
        this.LIZ.remove(sceneId);
    }

    @Override // com.ss.android.ugc.aweme.errorhandler.IHPErrorHandlerService
    public final InterfaceC790980Uth LIZ(C2309591FLu config, final LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(config, "config");
        String[] strArr = HPErrorHandlerBlackList.LIZ;
        String sceneId = config.LIZ;
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        if (ArraysKt___ArraysKt.contains((String[]) HPErrorHandlerBlackList.LIZIZ.getValue(), sceneId)) {
            C790970Utg.LIZIZ.LJIIIIZZ("HPErrorHandlerService", "inBlacklist");
            return null;
        }
        C792860Uwj c792860Uwj = new C792860Uwj(config);
        this.LIZ.put(config.LIZ, new WeakReference<>(c792860Uwj));
        if (lifecycleOwner != null) {
            Lifecycle lifecycle = lifecycleOwner.getLifecycle();
            final String str = config.LIZ;
            lifecycle.addObserver(new LifecycleEventObserver(this, lifecycleOwner, str) { // from class: X.0UqE
                public final LifecycleOwner a;
                public final String b;
                public final /* synthetic */ HPErrorHandlerService c;

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                        this.c.LIZIZ(this.b);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(lifecycleOwner, "mOwner");
                    Intrinsics.checkNotNullParameter(str, "sceneId");
                    this.c = this;
                    this.a = lifecycleOwner;
                    this.b = str;
                }
            });
        }
        return c792860Uwj;
    }
}
