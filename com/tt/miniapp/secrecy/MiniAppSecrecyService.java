package com.tt.miniapp.secrecy;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.base.thread.ThreadPools;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.AudioUtils;
import com.tt.miniapp.thread.ThreadUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MiniAppSecrecyService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public final Object mDefaultLock;
    public final SparseArray<List<WeakReference<SecrecyChangedListener>>> mListeners;
    public final Lazy mSegmentLocks$delegate;
    public final SparseBooleanArray mUsingTable;
    public final Lazy sensitivePermissionHolder$delegate;

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    private final SensitivePermissionHolderFlavor getSensitivePermissionHolder() {
        return (SensitivePermissionHolderFlavor) this.sensitivePermissionHolder$delegate.getValue();
    }

    public final SparseArray<Object> getMSegmentLocks() {
        return (SparseArray) this.mSegmentLocks$delegate.getValue();
    }

    public final void onBackground() {
        getSensitivePermissionHolder().reportMonitorSensitivePermissionInfo(getAppContext());
    }

    public final boolean isSecrecyDenied(int i) {
        AuthorizeManager authorizeManager = ((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeManager();
        if (!authorizeManager.isGranted(i) && authorizeManager.hasRequestedBefore(i)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppSecrecyService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.mListeners = new SparseArray<>();
        this.mUsingTable = new SparseBooleanArray();
        this.mSegmentLocks$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(appContext, 430));
        this.mDefaultLock = new Object();
        this.sensitivePermissionHolder$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(269));
    }

    private final List<WeakReference<SecrecyChangedListener>> ensureList(int i) {
        List<WeakReference<SecrecyChangedListener>> list = this.mListeners.get(i);
        if (list != null) {
            return list;
        }
        synchronized (this) {
            List<WeakReference<SecrecyChangedListener>> list2 = this.mListeners.get(i);
            List<WeakReference<SecrecyChangedListener>> list3 = list2;
            if (list2 != null) {
                Intrinsics.checkNotNull(list3);
                return list3;
            }
            LinkedList linkedList = new LinkedList();
            this.mListeners.put(i, linkedList);
            return linkedList;
        }
    }

    public final boolean notifyStateStart(int i) {
        Object lock = getMSegmentLocks().get(i, this.mDefaultLock);
        Intrinsics.checkNotNullExpressionValue(lock, "lock");
        synchronized (lock) {
            if (this.mUsingTable.get(i, false)) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("MiniAppSecrecyService", "notifyStateStart: repeated!!!");
                }
                return false;
            }
            this.mUsingTable.put(i, true);
            notifyStateChanged(i, true);
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyStateStart: ");
                sb.append(i);
                BdpLogger.d("MiniAppSecrecyService", StringBuilderCache.release(sb));
            }
            return true;
        }
    }

    public final boolean notifyStateStop(int i) {
        Object lock = getMSegmentLocks().get(i, this.mDefaultLock);
        Intrinsics.checkNotNullExpressionValue(lock, "lock");
        synchronized (lock) {
            if (!this.mUsingTable.get(i, true)) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("MiniAppSecrecyService", "notifyStateStop: no value!!!");
                }
                return false;
            }
            this.mUsingTable.put(i, false);
            notifyStateChanged(i, false);
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyStateStop: ");
                sb.append(i);
                BdpLogger.d("MiniAppSecrecyService", StringBuilderCache.release(sb));
            }
            return true;
        }
    }

    private final void callback(Runnable runnable, boolean z) {
        if (!z) {
            runnable.run();
        } else {
            BdpThreadUtil.runOnUIThread(runnable);
        }
    }

    private final boolean markNull(WeakReference<SecrecyChangedListener> weakReference, List<WeakReference<SecrecyChangedListener>> list) {
        if (weakReference.get() == null) {
            return list.add(weakReference);
        }
        return false;
    }

    private final void notifyStateChanged(int i, boolean z) {
        List<WeakReference<SecrecyChangedListener>> list = this.mListeners.get(i);
        if (list != null) {
            notifyListeners(list, i, z);
        }
        List<WeakReference<SecrecyChangedListener>> list2 = this.mListeners.get(-1);
        if (list2 != null) {
            notifyListeners(list2, i, z);
        }
    }

    public final void secrecyPermissionChanged(final int i, boolean z) {
        if (z) {
            return;
        }
        ThreadUtil.runOnWorkThread(new Runnable() { // from class: com.tt.miniapp.secrecy.MiniAppSecrecyService$secrecyPermissionChanged$act$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object lock = this.this$0.getMSegmentLocks().get(i, this.this$0.mDefaultLock);
                Intrinsics.checkNotNullExpressionValue(lock, "lock");
                MiniAppSecrecyService miniAppSecrecyService = this.this$0;
                int i2 = i;
                synchronized (lock) {
                    if (!miniAppSecrecyService.mUsingTable.get(i2, true)) {
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d("MiniAppSecrecyService", "secrecyPermissionChanged: not using");
                        }
                    } else {
                        if (MiniAppPermissions.RECORD_AUDIO.getPermissionId() == i) {
                            AudioUtils.stopAudio(this.this$0.getAppContext());
                        }
                        this.this$0.notifyStateStop(i);
                    }
                }
            }
        }, ThreadPools.longIO(), false);
    }

    public final void registerListener(int i, SecrecyChangedListener secrecyChangedListener) {
        Object objValueOf;
        if (secrecyChangedListener == null) {
            return;
        }
        List<WeakReference<SecrecyChangedListener>> listEnsureList = ensureList(i);
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (WeakReference<SecrecyChangedListener> weakReference : listEnsureList) {
            SecrecyChangedListener secrecyChangedListener2 = weakReference.get();
            if (!markNull(weakReference, arrayList) && Intrinsics.areEqual(secrecyChangedListener2, secrecyChangedListener)) {
                z = true;
            }
        }
        listEnsureList.removeAll(arrayList);
        if (z) {
            return;
        }
        listEnsureList.add(new WeakReference<>(secrecyChangedListener));
        if (DebugUtil.DEBUGLOG) {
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
            sb.append(listEnsureList.size());
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.d("MiniAppSecrecyService", objArr);
        }
    }

    public final void unregisterListener(int i, SecrecyChangedListener secrecyChangedListener) {
        List<WeakReference<SecrecyChangedListener>> list;
        Object objValueOf;
        if (secrecyChangedListener == null || (list = this.mListeners.get(i)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (WeakReference<SecrecyChangedListener> weakReference : list) {
            SecrecyChangedListener secrecyChangedListener2 = weakReference.get();
            if (!markNull(weakReference, arrayList) && Intrinsics.areEqual(secrecyChangedListener2, secrecyChangedListener)) {
                arrayList.add(weakReference);
            }
        }
        list.removeAll(arrayList);
        if (DebugUtil.DEBUGLOG) {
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
            BdpLogger.d("MiniAppSecrecyService", objArr);
        }
    }

    private final void notifyListeners(List<WeakReference<SecrecyChangedListener>> list, final int i, final boolean z) {
        ArrayList arrayList = new ArrayList();
        for (WeakReference<SecrecyChangedListener> weakReference : list) {
            final SecrecyChangedListener secrecyChangedListener = weakReference.get();
            if (!markNull(weakReference, arrayList)) {
                Runnable runnable = new Runnable() { // from class: com.tt.miniapp.secrecy.MiniAppSecrecyService.notifyListeners.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (z) {
                            SecrecyChangedListener secrecyChangedListener2 = secrecyChangedListener;
                            Intrinsics.checkNotNull(secrecyChangedListener2);
                            secrecyChangedListener2.onStart(i);
                        } else {
                            SecrecyChangedListener secrecyChangedListener3 = secrecyChangedListener;
                            Intrinsics.checkNotNull(secrecyChangedListener3);
                            secrecyChangedListener3.onStop(i);
                        }
                    }
                };
                Intrinsics.checkNotNull(secrecyChangedListener);
                callback(runnable, secrecyChangedListener.callOnMainThread());
            }
        }
        getSensitivePermissionHolder().onSecrecyChanged(i, z);
        list.removeAll(arrayList);
    }
}
