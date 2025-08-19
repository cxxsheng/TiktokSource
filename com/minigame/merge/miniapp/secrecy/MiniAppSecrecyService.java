package com.minigame.merge.miniapp.secrecy;

import X.AbstractC1793400wf1;
import X.C0J9U;
import X.C1793390wf0;
import X.C1793420wf3;
import X.C473260IaP;
import X.InterfaceC1793410wf2;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.service.protocol.media.RecorderService;
import com.minigame.merge.miniapp.secrecy.MiniAppSecrecyService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MiniAppSecrecyService extends ContextService<BdpAppContext> {
    public static final C1793420wf3 Companion = new Object() { // from class: X.0wf3
    };
    public final SparseArray<List<WeakReference<InterfaceC1793410wf2>>> a;
    public final Lazy b;
    public final Lazy c;
    public final Object mDefaultLock;
    public final SparseBooleanArray mUsingTable;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final SparseArray<Object> getMSegmentLocks() {
        return (SparseArray) this.b.getValue();
    }

    public final void onBackground() {
        AbstractC1793400wf1 abstractC1793400wf1 = (AbstractC1793400wf1) this.c.getValue();
        BdpAppContext appContext = getAppContext();
        abstractC1793400wf1.getClass();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Iterator it = ((CopyOnWriteArrayList) abstractC1793400wf1.LIZ).iterator();
        while (it.hasNext()) {
            C1793390wf0 c1793390wf0 = (C1793390wf0) it.next();
            if (c1793390wf0.LIZJ) {
                C473260IaP c473260IaP = new C473260IaP("mp_sensitive_report", appContext, null, null);
                c473260IaP.LIZ.kv("permission_name", c1793390wf0.LIZIZ);
                c473260IaP.LIZ();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppSecrecyService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = new SparseArray<>();
        this.mUsingTable = new SparseBooleanArray();
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(appContext, 222));
        this.mDefaultLock = new Object();
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(82));
    }

    public final boolean notifyStateStart(int i) {
        Object lock = getMSegmentLocks().get(i, this.mDefaultLock);
        Intrinsics.checkNotNullExpressionValue(lock, "lock");
        synchronized (lock) {
            if (this.mUsingTable.get(i, false)) {
                AppBrandLogger.d("MiniAppSecrecyService", "notifyStateStart: repeated!!!");
                return false;
            }
            this.mUsingTable.put(i, true);
            List<WeakReference<InterfaceC1793410wf2>> list = this.a.get(i);
            if (list != null) {
                notifyListeners(list, i, true);
            }
            List<WeakReference<InterfaceC1793410wf2>> list2 = this.a.get(-1);
            if (list2 != null) {
                notifyListeners(list2, i, true);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyStateStart: ");
            sb.append(i);
            AppBrandLogger.d("MiniAppSecrecyService", StringBuilderCache.release(sb));
            return true;
        }
    }

    public final boolean notifyStateStop(int i) {
        Object lock = getMSegmentLocks().get(i, this.mDefaultLock);
        Intrinsics.checkNotNullExpressionValue(lock, "lock");
        synchronized (lock) {
            if (!this.mUsingTable.get(i, true)) {
                AppBrandLogger.d("MiniAppSecrecyService", "notifyStateStop: no value!!!");
                return false;
            }
            this.mUsingTable.put(i, false);
            List<WeakReference<InterfaceC1793410wf2>> list = this.a.get(i);
            if (list != null) {
                notifyListeners(list, i, false);
            }
            List<WeakReference<InterfaceC1793410wf2>> list2 = this.a.get(-1);
            if (list2 != null) {
                notifyListeners(list2, i, false);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyStateStop: ");
            sb.append(i);
            AppBrandLogger.d("MiniAppSecrecyService", StringBuilderCache.release(sb));
            return true;
        }
    }

    public final boolean isSecrecyDenied(BdpAppContext bdpAppContext, int i) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        AuthorizeManager authorizeManager = ((AuthorizationService) bdpAppContext.getService(AuthorizationService.class)).getAuthorizeManager();
        if (!authorizeManager.isGranted(i) && authorizeManager.hasRequestedBefore(i)) {
            return true;
        }
        return false;
    }

    public final void unregisterListener(int i, InterfaceC1793410wf2 interfaceC1793410wf2) {
        List<WeakReference<InterfaceC1793410wf2>> list;
        Object objValueOf;
        if (interfaceC1793410wf2 == null || (list = this.a.get(i)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (WeakReference<InterfaceC1793410wf2> weakReference : list) {
            Object obj = weakReference.get();
            if (weakReference.get() != null || !arrayList.add(weakReference)) {
                if (Intrinsics.areEqual(obj, interfaceC1793410wf2)) {
                    arrayList.add(weakReference);
                }
            }
        }
        list.removeAll(arrayList);
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unregisterListener: ");
        if (-1 == i) {
            objValueOf = "all";
        } else {
            objValueOf = Integer.valueOf(i);
        }
        sb.append(objValueOf);
        sb.append(" list=");
        sb.append(list.size());
        objArr[0] = StringBuilderCache.release(sb);
        AppBrandLogger.d("MiniAppSecrecyService", objArr);
    }

    public final void registerListener(int i, InterfaceC1793410wf2 interfaceC1793410wf2) {
        List<WeakReference<InterfaceC1793410wf2>> linkedList;
        Object objValueOf;
        if (interfaceC1793410wf2 == null) {
            return;
        }
        List<WeakReference<InterfaceC1793410wf2>> list = this.a.get(i);
        if (list != null) {
            linkedList = list;
        } else {
            synchronized (this) {
                List<WeakReference<InterfaceC1793410wf2>> list2 = this.a.get(i);
                linkedList = list2;
                if (list2 != null) {
                    Intrinsics.checkNotNull(linkedList);
                } else {
                    linkedList = new LinkedList<>();
                    this.a.put(i, linkedList);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (WeakReference<InterfaceC1793410wf2> weakReference : linkedList) {
            Object obj = weakReference.get();
            if (weakReference.get() != null || !arrayList.add(weakReference)) {
                if (Intrinsics.areEqual(obj, interfaceC1793410wf2)) {
                    z = true;
                }
            }
        }
        linkedList.removeAll(arrayList);
        if (z) {
            return;
        }
        linkedList.add(new WeakReference<>(interfaceC1793410wf2));
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerListener: ");
        if (-1 != i) {
            objValueOf = Integer.valueOf(i);
        } else {
            objValueOf = "all";
        }
        sb.append(objValueOf);
        sb.append(" list=");
        sb.append(linkedList.size());
        objArr[0] = StringBuilderCache.release(sb);
        AppBrandLogger.d("MiniAppSecrecyService", objArr);
    }

    public final void secrecyPermissionChanged(final BdpAppContext bdpAppContext, final int i, boolean z) {
        if (z) {
            return;
        }
        C0J9U.LJFF(new Runnable() { // from class: X.0weq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object lock = this.a.getMSegmentLocks().get(i, this.a.mDefaultLock);
                Intrinsics.checkNotNullExpressionValue(lock, "lock");
                MiniAppSecrecyService miniAppSecrecyService = this.a;
                int i2 = i;
                synchronized (lock) {
                    if (!miniAppSecrecyService.mUsingTable.get(i2, true)) {
                        AppBrandLogger.d("MiniAppSecrecyService", "secrecyPermissionChanged: not using");
                        return;
                    }
                    if (MiniGamePermissions.RECORD_AUDIO.getPermissionId() == i) {
                        ((RecorderService) bdpAppContext.getService(RecorderService.class)).operateRecorder(RecorderService.Companion.getCOMMAND_STOP(), new Object[0]);
                    }
                    this.a.notifyStateStop(i);
                }
            }
        }, ThreadPools.longIO(), false);
    }

    public final void notifyListeners(List<WeakReference<InterfaceC1793410wf2>> list, final int i, final boolean z) {
        ArrayList arrayList = new ArrayList();
        for (WeakReference<InterfaceC1793410wf2> weakReference : list) {
            final InterfaceC1793410wf2 interfaceC1793410wf2 = (InterfaceC1793410wf2) weakReference.get();
            if (weakReference.get() != null || !arrayList.add(weakReference)) {
                Runnable runnable = new Runnable() { // from class: X.0wez
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (z) {
                            InterfaceC1793410wf2 interfaceC1793410wf22 = interfaceC1793410wf2;
                            Intrinsics.checkNotNull(interfaceC1793410wf22);
                            interfaceC1793410wf22.onStart(i);
                        } else {
                            InterfaceC1793410wf2 interfaceC1793410wf23 = interfaceC1793410wf2;
                            Intrinsics.checkNotNull(interfaceC1793410wf23);
                            interfaceC1793410wf23.onStop(i);
                        }
                    }
                };
                Intrinsics.checkNotNull(interfaceC1793410wf2);
                if (!interfaceC1793410wf2.callOnMainThread()) {
                    runnable.run();
                } else {
                    BdpThreadUtil.runOnUIThread(runnable);
                }
            }
        }
        Iterator it = ((CopyOnWriteArrayList) ((AbstractC1793400wf1) this.c.getValue()).LIZ).iterator();
        while (it.hasNext()) {
            C1793390wf0 c1793390wf0 = (C1793390wf0) it.next();
            if (i == c1793390wf0.LIZ) {
                c1793390wf0.LIZJ = z;
            }
        }
        list.removeAll(arrayList);
    }
}
