package com.ss.android.ugc.aweme.familiar.snackbar;

import X.C0LNH;
import X.C11AM;
import X.C11AN;
import X.InterfaceC19335410dx;
import X.InterfaceC2209471BSs;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.service.TabChangeServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.ref.SoftReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SnackbarQueueManager implements InterfaceC19335410dx, ByteXGenericLifecycleObserver {
    public static SoftReference<C11AN> b;
    public static final SnackbarQueueManager a = new SnackbarQueueManager();
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS336S0000000_38.get$arr$(235));
    public static final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(236));

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @Override // X.InterfaceC19335410dx
    public final Object LIZ() {
        C11AN c11an;
        SoftReference<C11AN> softReference = b;
        if (softReference != null && (c11an = softReference.get()) != null) {
            return c11an.LIZ();
        }
        return null;
    }

    public static void LJFF() {
        FragmentActivity fragmentActivity;
        if (SettingsManager.getInstance().getBooleanValue("snack_bar_queue_manager_fix_index_out_of_bounds", true)) {
            return;
        }
        Activity mainActivity = ActivityStack.getMainActivity();
        if ((mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null) {
            ALog.i("SnackbarQueueManager", "unregisterMainBottomTabChangedListener and removeScrollSwitchListenerIfNeed");
            TabChangeServiceImpl.LIZJ().LIZ(fragmentActivity).Wh((InterfaceC2209471BSs) c.getValue());
            C0LNH.LIZ(fragmentActivity).removeOnPageChangeListener((C11AM) d.getValue());
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        C11AN c11an;
        SoftReference<C11AN> softReference;
        C11AN c11an2;
        C11AN c11an3;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        SoftReference<C11AN> softReference2 = b;
        if (softReference2 != null && (c11an3 = softReference2.get()) != null && (lifecycleOwner = c11an3.getLifecycleOwner()) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        SoftReference<C11AN> softReference3 = b;
        if (softReference3 != null && (c11an = softReference3.get()) != null && c11an.LIZIZ() && (softReference = b) != null && (c11an2 = softReference.get()) != null) {
            c11an2.hide();
        }
        b = null;
    }

    @Override // X.InterfaceC19335410dx
    public final void LIZIZ(C11AN curSnackbar) {
        Intrinsics.checkNotNullParameter(curSnackbar, "curSnackbar");
        LIZLLL(curSnackbar);
    }

    public final void LIZLLL(C11AN curSnackbar) {
        LifecycleOwner lifecycleOwner;
        C11AN c11an;
        Lifecycle lifecycle;
        C11AN c11an2;
        LifecycleOwner lifecycleOwner2;
        Lifecycle lifecycle2;
        C11AN c11an3;
        Intrinsics.checkNotNullParameter(curSnackbar, "curSnackbar");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add(), cur=");
        sb.append(curSnackbar.LIZ());
        sb.append(", old=");
        sb.append(LIZ());
        ALog.i("SnackbarQueueManager", StringBuilderCache.release(sb));
        SoftReference<C11AN> softReference = b;
        b = new SoftReference<>(curSnackbar);
        LifecycleOwner lifecycleOwner3 = curSnackbar.getLifecycleOwner();
        if (softReference != null && (c11an3 = softReference.get()) != null) {
            lifecycleOwner = c11an3.getLifecycleOwner();
        } else {
            lifecycleOwner = null;
        }
        if (!Intrinsics.areEqual(lifecycleOwner3, lifecycleOwner)) {
            if (softReference != null && (c11an2 = softReference.get()) != null && (lifecycleOwner2 = c11an2.getLifecycleOwner()) != null && (lifecycle2 = lifecycleOwner2.getLifecycle()) != null) {
                lifecycle2.removeObserver(this);
            }
            LifecycleOwner lifecycleOwner4 = curSnackbar.getLifecycleOwner();
            if (lifecycleOwner4 != null && (lifecycle = lifecycleOwner4.getLifecycle()) != null) {
                lifecycle.addObserver(this);
            }
            Activity topActivity = ActivityStack.getTopActivity();
            if ((topActivity instanceof IMainActivity) && (topActivity instanceof FragmentActivity)) {
                ALog.i("SnackbarQueueManager", "registerBottomTabChangedListener and addScrollSwitchListenerIfNeed");
                FragmentActivity fragmentActivity = (FragmentActivity) topActivity;
                TabChangeServiceImpl.LIZJ().LIZ(fragmentActivity).x7((InterfaceC2209471BSs) c.getValue());
                C0LNH.LIZ(fragmentActivity).addOnPageChangeListener((C11AM) d.getValue());
            }
        }
        if (softReference != null && (c11an = softReference.get()) != null) {
            c11an.hide();
        }
    }

    @Override // X.InterfaceC19335410dx
    public final void LIZJ(Object obj, boolean z) {
        LJ(obj, z);
    }

    public final void LJ(Object obj, boolean z) {
        SoftReference<C11AN> softReference;
        C11AN c11an;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove() start, cur=");
        sb.append(LIZ());
        sb.append(", hid=");
        sb.append(obj);
        ALog.i("SnackbarQueueManager", StringBuilderCache.release(sb));
        if (obj == null || Intrinsics.areEqual(LIZ(), obj)) {
            if (z && (softReference = b) != null && (c11an = softReference.get()) != null) {
                c11an.hide();
            }
            b = null;
            LJFF();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("remove() end, cur=");
        sb2.append(LIZ());
        ALog.i("SnackbarQueueManager", StringBuilderCache.release(sb2));
    }
}
