package com.ss.android.ugc.aweme.awemeservice;

import X.C1EIE;
import X.InterfaceC1121400fB9;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class AwemeCollectEventDispatcherServiceImp implements IAwemeCollectEventDispatcher {
    public static volatile AwemeCollectEventDispatcherServiceImp LIZIZ;
    public final /* synthetic */ AwemeCollectEventDispatcher LIZ = AwemeCollectEventDispatcher.LIZ;

    public static AwemeCollectEventDispatcherServiceImp LIZLLL() {
        if (LIZIZ == null) {
            synchronized (AwemeCollectEventDispatcherServiceImp.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AwemeCollectEventDispatcherServiceImp();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher
    public final Function0<Unit> LIZ(InterfaceC1121400fB9 listener, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        return this.LIZ.LIZ(listener, lifecycleOwner);
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher
    public final Function0<Unit> LIZIZ(String awemeId, C1EIE listener, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        return this.LIZ.LIZIZ(awemeId, listener, lifecycleOwner);
    }

    public static IAwemeCollectEventDispatcher LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAwemeCollectEventDispatcher.class, false);
        if (serviceFromMap != null) {
            return (IAwemeCollectEventDispatcher) serviceFromMap;
        }
        return LIZLLL();
    }
}
