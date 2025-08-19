package com.ss.android.ugc.aweme.enterprise.rifle.container;

import X.AbstractC1554610qRs;
import X.C1554630qRu;
import X.C2319408w9;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.android.rifle.container.ContainerActivityStrategy;
import com.bytedance.ies.android.rifle.container.ILoadContainerStrategy;
import com.ss.android.ugc.aweme.enterprise.rifle.EnterpriseRifleStage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes26.dex */
public final class EnterpriseActivityRifleContainer extends AbstractC1554610qRs {
    public Function0<Unit> p;

    @Override // X.AbstractC1554610qRs, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onRiflePreRenderContainerActivityDestroyed();
        }
    }

    @Override // X.AbstractC1554610qRs
    public final void LIZIZ() {
        C2319408w9.LIZ(this.f3425m, this.n, new EnterpriseActivityRifleContainer$afterShow$1(this, null));
        CoroutineScope coroutineScope = this.n;
        if (coroutineScope == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new EnterpriseActivityRifleContainer$afterShow$2(this, null), 3, null);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onRiflePreRenderContainerActivityDestroyed() {
        EnterpriseRifleStage enterpriseRifleStage = EnterpriseRifleStage.Empty;
        Intrinsics.checkNotNullParameter(enterpriseRifleStage, "<set-?>");
        this.g = enterpriseRifleStage;
        Function0<Unit> function0 = this.p;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // X.AbstractC1554610qRs
    public final ILoadContainerStrategy LIZLLL(final Context context, C1554630qRu config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        return new ContainerActivityStrategy() { // from class: X.0qS6
            @Override // com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
            public final Context getContext() {
                return context;
            }
        };
    }
}
