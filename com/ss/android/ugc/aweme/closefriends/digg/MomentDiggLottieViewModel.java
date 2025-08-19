package com.ss.android.ugc.aweme.closefriends.digg;

import X.C1401940mTd;
import androidx.lifecycle.ViewModel;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.digg.MomentDiggData;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentDiggLottieViewModel extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public final Set<String> a = new LinkedHashSet();
    public final C1401940mTd b = new Object() { // from class: X.0mTd
    };
    public final Map<String, Long> c = new LinkedHashMap();
    public final Map<String, Long> d = new LinkedHashMap();

    public final void Zk1() {
        final C1401940mTd c1401940mTd = this.b;
        final String curUserId = AccountProxyService.get().userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        final ALambdaS913S0100000_29 aLambdaS913S0100000_29 = new ALambdaS913S0100000_29(this, 123);
        c1401940mTd.getClass();
        Task.call(new Callable() { // from class: X.0mTj
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1401940mTd c1401940mTd2 = c1401940mTd;
                String str = curUserId;
                c1401940mTd2.getClass();
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("momentDiggTimeCache");
                    sb.append(str);
                    return C2177331A3c.LIZJ(MomentDiggData.class, StringBuilderCache.release(sb));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.dig1.mom10", "reaffi", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return null;
                }
            }
        }, Task.BACKGROUND_EXECUTOR).continueWith(new Continuation() { // from class: X.03oH
            @Override // bolts.Continuation
            public final Object then(Task task) {
                List<MomentDiggData> list;
                Integer numValueOf = null;
                if (task != null && (list = (List) task.getResult()) != null && C1748690vUu.LIZIZ(list)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getCached cacheKey = ");
                    sb.append(curUserId);
                    sb.append(", dataSize = ");
                    if (list != null) {
                        numValueOf = Integer.valueOf(list.size());
                    }
                    sb.append(numValueOf);
                    StringBuilderCache.release(sb);
                    Function1<List<MomentDiggData>, Unit> function1 = aLambdaS913S0100000_29;
                    if (function1 != null) {
                        function1.invoke(list);
                    }
                } else {
                    Function1<List<MomentDiggData>, Unit> function12 = aLambdaS913S0100000_29;
                    if (function12 != null) {
                        function12.invoke(CollectionsKt__CollectionsKt.emptyList());
                    }
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public final long Yk1(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Long l = (Long) ((LinkedHashMap) this.d).get(aid);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }
}
