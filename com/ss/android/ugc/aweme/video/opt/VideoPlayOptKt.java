package com.ss.android.ugc.aweme.video.opt;

import X.C13S7;
import X.C13U1;
import Y.AComparatorS56S0000000_2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.video.opt.VideoPlayOptKt;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class VideoPlayOptKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(985));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(986));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(984));

    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public static final void LIZLLL(boolean z) {
        Lazy lazy = LIZJ;
        if (((Number) lazy.getValue()).intValue() <= 1) {
            return;
        }
        if (z) {
            IVideoPreloadManager iVideoPreloadManagerLIZ = C13U1.LIZ();
            if (iVideoPreloadManagerLIZ != null) {
                iVideoPreloadManagerLIZ.LJJJJI();
                return;
            }
            return;
        }
        C13S7.LJIILL(((Number) lazy.getValue()).intValue());
    }

    public static final boolean LIZIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current scope is [");
        Lazy lazy = LIZ;
        sb.append(((Number) lazy.getValue()).intValue());
        sb.append(']');
        LIZ(StringBuilderCache.release(sb));
        if (i == 0) {
            if ((((Number) lazy.getValue()).intValue() & 1) <= 0) {
                return false;
            }
            return true;
        }
        if (i != 2 || (((Number) lazy.getValue()).intValue() & 2) <= 0) {
            return false;
        }
        return true;
    }

    public static final void LIZJ(int i, final Function0<? extends List<? extends Aweme>> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (!LIZIZ(i) || ((Number) LIZIZ.getValue()).longValue() <= 0) {
            return;
        }
        MainThreadExecutor.INSTANCE.execute(new Runnable() { // from class: X.08It
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C168600e1.LIZ && !C20058113Tk.LJIIIZ()) {
                    C13U1.LIZ().cancelAll();
                }
                Lazy lazy = VideoPlayOptKt.LIZ;
                List<Aweme> listInvoke = provider.invoke();
                if (C168700e2.LIZ) {
                    if (listInvoke != null) {
                        listInvoke = CollectionsKt___CollectionsKt.sortedWith(listInvoke, new AComparatorS56S0000000_2(13));
                    } else {
                        return;
                    }
                }
                if (listInvoke != null) {
                    Iterator<T> it = listInvoke.iterator();
                    while (it.hasNext()) {
                        C13S7.LJIIJ(((Number) VideoPlayOptKt.LIZIZ.getValue()).longValue(), (Aweme) it.next());
                    }
                }
            }
        });
    }
}
