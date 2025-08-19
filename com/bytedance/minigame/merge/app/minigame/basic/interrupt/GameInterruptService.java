package com.bytedance.minigame.merge.app.minigame.basic.interrupt;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GameInterruptService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public final ArrayList<IInterrupted> mInterruptList;
    public final HashSet<Integer> mRemovedSet;

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        this.mInterruptList.clear();
        this.mRemovedSet.clear();
    }

    public final void onPause() {
        synchronized (this.mInterruptList) {
            if (this.mInterruptList.isEmpty()) {
                return;
            }
            triggerOnInterrupt(CollectionsKt__CollectionsKt.getLastIndex(this.mInterruptList), 0);
        }
    }

    public final void onResume() {
        synchronized (this.mInterruptList) {
            if (this.mInterruptList.isEmpty()) {
                return;
            }
            triggerOnContinue(CollectionsKt__CollectionsKt.getLastIndex(this.mInterruptList), 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameInterruptService(BdpAppContext ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.mInterruptList = new ArrayList<>();
        this.mRemovedSet = new HashSet<>();
    }

    private final int filterInvalid(int i) {
        int i2 = -1;
        while (-1 < i) {
            if (this.mInterruptList.get(i).isValid()) {
                if (i2 < 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("filterInvalid: saved ");
                    sb.append(i);
                    AppBrandLogger.d("GameInterruptService", StringBuilderCache.release(sb));
                    i2 = i;
                }
            } else {
                this.mRemovedSet.add(Integer.valueOf(i));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("filterInvalid: remove ");
                sb2.append(i);
                AppBrandLogger.d("GameInterruptService", StringBuilderCache.release(sb2));
            }
            i--;
        }
        return i2;
    }

    private final Pair<Integer, Integer> realRemove(int i) {
        int role = this.mInterruptList.get(i).getRole();
        int i2 = i;
        while (i2 >= 0 && this.mRemovedSet.contains(Integer.valueOf(i2))) {
            role = this.mInterruptList.get(i2).getRole();
            this.mInterruptList.remove(i2);
            this.mRemovedSet.remove(Integer.valueOf(i2));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("realRemove: ");
            sb.append(i);
            AppBrandLogger.d("GameInterruptService", StringBuilderCache.release(sb));
            i2--;
        }
        return new Pair<>(Integer.valueOf(i2), Integer.valueOf(role));
    }

    public final int remove(int i) {
        if (i < 0) {
            return -2;
        }
        synchronized (this.mInterruptList) {
            if (i > CollectionsKt__CollectionsKt.getLastIndex(this.mInterruptList)) {
                return -2;
            }
            AppBrandLogger.d("GameInterruptService", "remove:", Integer.valueOf(i));
            this.mRemovedSet.add(Integer.valueOf(i));
            if (i == CollectionsKt__CollectionsKt.getLastIndex(this.mInterruptList) || !((IInterrupted) CollectionsKt___CollectionsKt.last((List) this.mInterruptList)).isValid()) {
                Pair<Integer, Integer> pairRealRemove = realRemove(CollectionsKt__CollectionsKt.getLastIndex(this.mInterruptList));
                int iIntValue = pairRealRemove.getFirst().intValue();
                int iIntValue2 = pairRealRemove.getSecond().intValue();
                if (iIntValue >= 0) {
                    triggerOnContinue(iIntValue, iIntValue2);
                }
            }
            return -1;
        }
    }

    private final void triggerOnContinue(int i, int i2) {
        int iFilterInvalid = filterInvalid(i);
        if (iFilterInvalid >= 0 && iFilterInvalid < this.mInterruptList.size()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("triggerOnContinue:");
            sb.append(i);
            sb.append(" -> ");
            sb.append(iFilterInvalid);
            AppBrandLogger.d("GameInterruptService", StringBuilderCache.release(sb));
            this.mInterruptList.get(iFilterInvalid).onContinue(i2);
        }
    }

    private final void triggerOnInterrupt(int i, int i2) {
        int iFilterInvalid = filterInvalid(i);
        if (iFilterInvalid >= 0 && iFilterInvalid < this.mInterruptList.size()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("triggerOnInterrupt:");
            sb.append(i);
            sb.append(" -> ");
            sb.append(iFilterInvalid);
            AppBrandLogger.d("GameInterruptService", StringBuilderCache.release(sb));
            this.mInterruptList.get(iFilterInvalid).onInterrupt(i2);
        }
    }

    public final int push(IInterrupted e, int i) {
        int lastIndex;
        Intrinsics.checkNotNullParameter(e, "e");
        synchronized (this.mInterruptList) {
            AppBrandLogger.d("GameInterruptService", "push:", Integer.valueOf(i));
            remove(i);
            if (!this.mInterruptList.isEmpty()) {
                triggerOnInterrupt(CollectionsKt__CollectionsKt.getLastIndex(this.mInterruptList), e.getRole());
            }
            if (this.mInterruptList.add(e)) {
                this.mRemovedSet.remove(Integer.valueOf(CollectionsKt__CollectionsKt.getLastIndex(this.mInterruptList)));
                lastIndex = CollectionsKt__CollectionsKt.getLastIndex(this.mInterruptList);
            } else {
                lastIndex = -1;
            }
        }
        return lastIndex;
    }
}
