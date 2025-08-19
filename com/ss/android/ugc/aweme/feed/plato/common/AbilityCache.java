package com.ss.android.ugc.aweme.feed.plato.common;

import X.C514120JzD;
import X.C788130Up6;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.feed.plato.common.AbilityCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AbilityCache<T extends IAbility> {
    public final Class<T> LIZ;
    public final Map<Activity, T> LIZIZ;

    public AbilityCache(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.LIZ = clazz;
        this.LIZIZ = new LinkedHashMap();
    }

    public final void LIZ(final FragmentActivity lifecycleOwner) {
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        Class<T> clazz = this.LIZ;
        c788130Up6.getClass();
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        LiveData liveDataLJII = C788130Up6.LJII(clazz, String.valueOf(lifecycleOwner.hashCode()));
        Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataLJII.observe(lifecycleOwner, new C514120JzD(new ALambdaS492S0200000_19((AbilityCache) this, lifecycleOwner, (FragmentActivity) 80)));
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver(this) { // from class: X.0UoC
            public final /* synthetic */ AbilityCache<T> a;

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                this.a.LIZIZ.remove(lifecycleOwner);
            }

            {
                this.a = this;
            }
        });
    }
}
