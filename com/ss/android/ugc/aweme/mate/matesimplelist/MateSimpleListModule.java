package com.ss.android.ugc.aweme.mate.matesimplelist;

import X.C0FFD;
import X.C372560EcN;
import Y.AObjectS153S0300000_8;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.friends.mate.MateSimpleListConfig;
import com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class MateSimpleListModule implements ByteXGenericLifecycleObserver {
    public final C0FFD a;
    public final MateSimpleListConfig b;
    public final Fragment c;
    public RecyclerView d;
    public View e;
    public DmtStatusView f;
    public final Lazy g;
    public final CoroutineScope h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final MateSimpleListDataVM LIZ() {
        return (MateSimpleListDataVM) this.k.getValue();
    }

    public MateSimpleListModule(C0FFD config, MateSimpleListConfig listConfig) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listConfig, "listConfig");
        this.a = config;
        this.b = listConfig;
        Fragment fragment = config.LIZIZ;
        this.c = fragment;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 381));
        this.h = C372560EcN.LIZ(fragment, "mate_list");
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 380));
        this.j = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS839S0100000_8(this, 379));
        Fragment fragment2 = config.LIZIZ;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MateSimpleListDataVM.class);
        this.k = LazyKt__LazyJVMKt.lazy(new AObjectS153S0300000_8(fragment2, orCreateKotlinClass, orCreateKotlinClass, 4));
    }
}
