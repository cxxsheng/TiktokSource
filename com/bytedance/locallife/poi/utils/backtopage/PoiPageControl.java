package com.bytedance.locallife.poi.utils.backtopage;

import X.C1334450kim;
import X.C1908740zf3;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.locallife.dito.utils.ApplicationUtil;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

/* loaded from: classes32.dex */
public final class PoiPageControl implements ByteXGenericLifecycleObserver {
    public static final Lazy<Integer> b = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(267));
    public static final Lazy<PageStackLifecycle> c = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(268));
    public static volatile boolean d;
    public final Context a;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            destroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void destroy() {
        if (d) {
            Context context = this.a;
            if ((context instanceof AppCompatActivity) && context != null) {
                ApplicationUtil.LIZ().unregisterActivityLifecycleCallbacks(C1908740zf3.LIZ());
                C1908740zf3.LIZ().LIZ().clear();
                d = false;
            }
        }
    }

    public PoiPageControl(FragmentActivity fragmentActivity) {
        boolean z;
        this.a = fragmentActivity;
        if (!d && ((z = fragmentActivity instanceof AppCompatActivity)) && fragmentActivity != null) {
            fragmentActivity.getLifecycle().addObserver(this);
            ApplicationUtil.LIZ().registerActivityLifecycleCallbacks(C1908740zf3.LIZ());
            PageStackLifecycle pageStackLifecycleLIZ = C1908740zf3.LIZ();
            pageStackLifecycleLIZ.getClass();
            if (z) {
                pageStackLifecycleLIZ.LIZ().clear();
                pageStackLifecycleLIZ.LIZ().add(new C1334450kim(pageStackLifecycleLIZ, fragmentActivity, null));
                fragmentActivity.getSupportFragmentManager().registerFragmentLifecycleCallbacks((FragmentManager.FragmentLifecycleCallbacks) pageStackLifecycleLIZ.e.getValue(), false);
            }
            d = true;
        }
    }
}
