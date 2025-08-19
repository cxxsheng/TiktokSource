package com.ss.android.ugc.aweme.ml.video.channel.newarch.repository;

import X.C1B4R;
import X.C1B7X;
import X.C21331418Td;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class OutFlowFastLoadMoreCacheManager {
    public static final OutFlowFastLoadMoreCacheManager LIZ = new OutFlowFastLoadMoreCacheManager();
    public static final List<Aweme> LIZIZ = new ArrayList();
    public static final TransmitHandler LIZJ;
    public static C1B7X LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;
    public static Function1<? super List<? extends Aweme>, Unit> LJII;

    public final synchronized List LIZIZ() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        List<Aweme> list = LIZIZ;
        if (!((ArrayList) list).isEmpty()) {
            arrayList.addAll(list);
            ((ArrayList) list).clear();
        }
        return arrayList;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OutFlowFastLoadMoreCacheManager_<clinit>_handler");
        LIZJ = transmitHandler;
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(480));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(478));
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(479));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<Aweme> LIZ(List<? extends Aweme> source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!((Boolean) LJ.getValue()).booleanValue()) {
            return source;
        }
        C1B7X c1b7x = LIZLLL;
        if (c1b7x != null) {
            QmiHandler.removeCallbacks2(LIZJ, c1b7x);
            LIZLLL = null;
        }
        ArrayList arrayList = new ArrayList();
        List<Aweme> list = LIZIZ;
        if (!((ArrayList) list).isEmpty()) {
            TriggerType triggerType = TriggerType.LoadMore;
            arrayList.addAll(LIZIZ());
        }
        int size = source.size();
        Lazy lazy = LJFF;
        if (size > ((Number) lazy.getValue()).intValue()) {
            List listSubList = source.subList(0, source.size() - ((Number) lazy.getValue()).intValue());
            List listSubList2 = source.subList(source.size() - ((Number) lazy.getValue()).intValue(), source.size());
            arrayList.addAll(listSubList);
            synchronized (this) {
                ((ArrayList) list).addAll(listSubList2);
                Function1<? super List<? extends Aweme>, Unit> function1 = LJII;
                if (function1 != null) {
                    function1.invoke(listSubList2);
                }
            }
        } else {
            arrayList.addAll(source);
        }
        C1B4R.LJ = arrayList.size() - source.size();
        C21331418Td.LIZ("--------------MLChannelRepository after processLoadMoreData---------------", arrayList);
        return arrayList;
    }
}
