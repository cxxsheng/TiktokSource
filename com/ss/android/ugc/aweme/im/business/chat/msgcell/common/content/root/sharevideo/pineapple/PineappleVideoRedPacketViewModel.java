package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.pineapple;

import X.C0MYF;
import X.C1732540v4r;
import X.C1732720v59;
import X.InterfaceC1732600v4x;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PineappleVideoRedPacketViewModel extends ViewModel {
    public static final /* synthetic */ int f = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 496));
    public final CompositeDisposable b = new CompositeDisposable();
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(380));
    public LifecycleOwner d;
    public RecyclerView e;

    public final InterfaceC1732600v4x Yk1() {
        return (InterfaceC1732600v4x) this.a.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void al1(C1732720v59 c1732720v59) {
        RecyclerView.Adapter adapter;
        int adapterPosition;
        String itemId;
        ShareAwemeContent shareAwemeContent;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRedPacketInfo ");
        sb.append(c1732720v59.LIZ);
        IMLog.i(StringBuilderCache.release(sb));
        String str = c1732720v59.LIZ;
        if (str != null) {
            HashSet hashSet = (HashSet) this.c.getValue();
            ArrayList arrayList = new ArrayList();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                C0MYF c0myf = ((C1732540v4r) next).o5;
                if (c0myf != null && (shareAwemeContent = (ShareAwemeContent) c0myf.LIZIZ) != null) {
                    itemId = shareAwemeContent.getItemId();
                } else {
                    itemId = null;
                }
                if (Intrinsics.areEqual(itemId, str)) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                BasicViewHolder basicViewHolder = (BasicViewHolder) it2.next();
                RecyclerView recyclerView = this.e;
                if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                    RecyclerView.ViewHolder viewHolder = basicViewHolder.B4;
                    if (viewHolder != null) {
                        adapterPosition = viewHolder.getAdapterPosition();
                    } else {
                        adapterPosition = basicViewHolder.getAdapterPosition();
                    }
                    adapter.notifyItemChanged(adapterPosition);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair Zk1(com.bytedance.im.core.model.Message r8, com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent r9) {
        /*
            r7 = this;
            r6 = 0
            java.lang.String r2 = r9.getItemId()     // Catch: java.lang.Throwable -> Lc0
            java.lang.String r1 = ""
            if (r2 != 0) goto La
            r2 = r1
        La:
            int r0 = r2.length()     // Catch: java.lang.Throwable -> Lc0
            if (r0 != 0) goto L11
            return r6
        L11:
            X.0Ub9 r0 = com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryOptExperiment.LIZ()     // Catch: java.lang.Throwable -> Lc0
            boolean r0 = r0.LIZ()     // Catch: java.lang.Throwable -> Lc0
            if (r0 == 0) goto L22
            X.0v01 r0 = X.ComponentCallbacks2C1729540v01.a     // Catch: java.lang.Throwable -> Lc0
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r0.LIZ(r2)     // Catch: java.lang.Throwable -> Lc0
            goto L28
        L22:
            com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryCacheModel r0 = com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryCacheModel.a     // Catch: java.lang.Throwable -> Lc0
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r0.LIZ(r2)     // Catch: java.lang.Throwable -> Lc0
        L28:
            if (r5 != 0) goto L2b
            return r6
        L2b:
            boolean r0 = X.C1732620v4z.LIZ(r5)     // Catch: java.lang.Throwable -> Lc0
            if (r0 != 0) goto L32
            return r6
        L32:
            X.0v4x r0 = r7.Yk1()     // Catch: java.lang.Throwable -> Lc0
            com.aweme.im.platform.host.business.relation.wrapper.RPTypeStub r4 = r0.LJIIL(r5)     // Catch: java.lang.Throwable -> Lc0
            com.aweme.im.platform.host.business.relation.wrapper.RPTypeStub r0 = com.aweme.im.platform.host.business.relation.wrapper.RPTypeStub.NIL     // Catch: java.lang.Throwable -> Lc0
            if (r4 != r0) goto L3f
            return r6
        L3f:
            X.0v4x r0 = r7.Yk1()     // Catch: java.lang.Throwable -> Lc0
            boolean r0 = r0.LJIIIZ(r5)     // Catch: java.lang.Throwable -> Lc0
            if (r0 != 0) goto L4a
            return r6
        L4a:
            java.lang.String r0 = r9.getItemId()     // Catch: java.lang.Throwable -> Lc0
            if (r0 == 0) goto L51
            r1 = r0
        L51:
            int r0 = r1.length()     // Catch: java.lang.Throwable -> Lc0
            if (r0 == 0) goto L8e
            X.0Ub9 r0 = com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryOptExperiment.LIZ()     // Catch: java.lang.Throwable -> Lc0
            boolean r0 = r0.LIZ()     // Catch: java.lang.Throwable -> Lc0
            if (r0 == 0) goto L76
            X.0v01 r0 = X.ComponentCallbacks2C1729540v01.a     // Catch: java.lang.Throwable -> Lc0
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.LIZ(r1)     // Catch: java.lang.Throwable -> Lc0
        L67:
            boolean r0 = X.C1732620v4z.LIZ(r1)     // Catch: java.lang.Throwable -> Lc0
            if (r0 == 0) goto L8e
            X.0v4x r0 = r7.Yk1()     // Catch: java.lang.Throwable -> Lc0
            X.0v59 r3 = r0.LJJII(r1)     // Catch: java.lang.Throwable -> Lc0
            goto L7d
        L76:
            com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryCacheModel r0 = com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryCacheModel.a     // Catch: java.lang.Throwable -> Lc0
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.LIZ(r1)     // Catch: java.lang.Throwable -> Lc0
            goto L67
        L7d:
            if (r3 == 0) goto L8f
            int r1 = r3.LIZIZ     // Catch: java.lang.Throwable -> Lc0
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ     // Catch: java.lang.Throwable -> Lc0
            X.0y4o r0 = r0.getRelation()     // Catch: java.lang.Throwable -> Lc0
            r0.LJJLIIIJ()     // Catch: java.lang.Throwable -> Lc0
            r0 = -1
            if (r1 != r0) goto Lba
            return r6
        L8e:
            r3 = r6
        L8f:
            java.lang.String r2 = r5.getAid()     // Catch: java.lang.Throwable -> Lc0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lc0
            java.lang.String r0 = "queryRedPacketAsync "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc0
            r1.append(r2)     // Catch: java.lang.Throwable -> Lc0
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lc0
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)     // Catch: java.lang.Throwable -> Lc0
            X.0v4x r2 = r7.Yk1()     // Catch: java.lang.Throwable -> Lc0
            kotlin.jvm.internal.ALambdaS918S0100000_34 r1 = new kotlin.jvm.internal.ALambdaS918S0100000_34     // Catch: java.lang.Throwable -> Lc0
            r0 = 612(0x264, float:8.58E-43)
            r1.<init>(r7, r0)     // Catch: java.lang.Throwable -> Lc0
            io.reactivex.disposables.Disposable r1 = r2.LJIILL(r5, r1)     // Catch: java.lang.Throwable -> Lc0
            io.reactivex.disposables.CompositeDisposable r0 = r7.b     // Catch: java.lang.Throwable -> Lc0
            r0.add(r1)     // Catch: java.lang.Throwable -> Lc0
        Lba:
            kotlin.Pair r0 = new kotlin.Pair     // Catch: java.lang.Throwable -> Lc0
            r0.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lc0
            return r0
        Lc0:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.sha167.pin1.pin9"
            java.lang.String r2 = "qredpac2i"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = r4.getLocalizedMessage()
            java.lang.String r0 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ(r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.pineapple.PineappleVideoRedPacketViewModel.Zk1(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent):kotlin.Pair");
    }
}
