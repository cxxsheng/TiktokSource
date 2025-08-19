package com.tt.miniapp.manager.basebundle.prettrequest;

import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes43.dex */
public final class PrefetchCache {
    public final boolean diskCache;
    public final ConcurrentHashMap<String, List<PrefetchRuleList>> prefetchRuleListsMap = new ConcurrentHashMap<>();
    public static final Companion Companion = new Companion();
    public static final PrefetchCache runtime = new PrefetchCache(false);
    public static final PrefetchCache disk = new PrefetchCache(true);

    public static final class Companion {
        public static /* synthetic */ void getDisk$annotations() {
        }

        public static /* synthetic */ void getRuntime$annotations() {
        }
    }

    public final boolean getDiskCache() {
        return this.diskCache;
    }

    public final void clearIfNeed() {
        for (Map.Entry<String, List<PrefetchRuleList>> entry : this.prefetchRuleListsMap.entrySet()) {
            entry.getKey();
            List<PrefetchRuleList> value = entry.getValue();
            synchronized (value) {
                Iterator<PrefetchRuleList> it = value.iterator();
                while (it.hasNext()) {
                    PrefetchRuleList next = it.next();
                    if (this.diskCache) {
                        if (next.clearIfExpiredOrFileNotExists()) {
                            it.remove();
                        }
                    } else if (next.clearIfExpiredOrNotConsumed()) {
                        it.remove();
                    }
                }
            }
        }
    }

    public PrefetchCache(boolean z) {
        this.diskCache = z;
    }

    public final List<PrefetchRuleList> getPrefetchRuleLists(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        return this.prefetchRuleListsMap.get(appId);
    }

    public final boolean hasPrefetchResponse(String str) {
        if (str == null) {
            return false;
        }
        return this.prefetchRuleListsMap.containsKey(str);
    }

    public final void removePrefetchResponse(String str) {
        if (str == null) {
            return;
        }
        List<PrefetchRuleList> listRemove = this.prefetchRuleListsMap.remove(str);
        if (listRemove != null) {
            synchronized (listRemove) {
                for (PrefetchRuleList prefetchRuleList : listRemove) {
                    synchronized (prefetchRuleList.getPrefetchRules()) {
                        Iterator<T> it = prefetchRuleList.getPrefetchRules().iterator();
                        while (it.hasNext()) {
                            PrefetchResponse respWarp = ((PrefetchRule) it.next()).getRespWarp();
                            if (respWarp != null) {
                                respWarp.unlock();
                            }
                        }
                    }
                }
            }
        }
        PrefetchFileUtil.INSTANCE.deleteAllPrefetchFilesByAppId(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
    public final void addPrefetchRuleList(final PrefetchRuleList prefetchRuleList, boolean z) {
        Intrinsics.checkNotNullParameter(prefetchRuleList, "prefetchRuleList");
        if (!prefetchRuleList.isPrefetching() && prefetchRuleList.getPrefetchRules().isEmpty()) {
            return;
        }
        long expiredTime = PrefetchSettings.INSTANCE.getExpiredTime() - (System.currentTimeMillis() - prefetchRuleList.getRequestTime());
        if (expiredTime <= 0) {
            return;
        }
        if (this.diskCache && z) {
            PrefetchFileUtil.INSTANCE.writePrefetchFile(prefetchRuleList, true);
            prefetchRuleList.setAllResponseNull();
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = prefetchRuleList.getAppId();
        synchronized (this.prefetchRuleListsMap) {
            List<PrefetchRuleList> arrayList = this.prefetchRuleListsMap.get(objectRef.element);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.prefetchRuleListsMap.put(objectRef.element, arrayList);
            }
            arrayList.add(prefetchRuleList);
        }
        Runnable runnable = new Runnable() { // from class: com.tt.miniapp.manager.basebundle.prettrequest.PrefetchCache$addPrefetchRuleList$task$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<PrefetchRuleList> list;
                List<PrefetchRuleList> list2;
                if (this.this$0.getDiskCache()) {
                    if (prefetchRuleList.clearIfExpiredOrFileNotExists() && (list2 = this.this$0.prefetchRuleListsMap.get(objectRef.element)) != null) {
                        list2.remove(prefetchRuleList);
                        return;
                    }
                    return;
                }
                if (!prefetchRuleList.clearIfExpiredOrNotConsumed() || (list = this.this$0.prefetchRuleListsMap.get(objectRef.element)) == null) {
                    return;
                }
                list.remove(prefetchRuleList);
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.nonCancel();
        builder.onLogic();
        builder.delayedMillis(expiredTime);
        builder.runnable(runnable);
        builder.start();
    }
}
