package com.ss.android.ugc.aweme.helper;

import X.C0IUY;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;

/* loaded from: classes4.dex */
public final class SearchRequestMonitorHelper {
    public static final Lazy<SearchRequestMonitorHelper> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(409));
    public final Set<WeakReference<C0IUY>> LIZ = new LinkedHashSet();

    public final void LIZ(SearchResultShowEvent searchResultShowEvent) {
        final ALambdaS895S0100000_11 aLambdaS895S0100000_11 = new ALambdaS895S0100000_11(searchResultShowEvent, 90);
        SearchTool.LJIILJJIL(new Runnable() { // from class: X.0IUL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Iterator<WeakReference<C0IUY>> it = this.a.LIZ.iterator();
                    while (it.hasNext()) {
                        C0IUY c0iuy = it.next().get();
                        if (c0iuy == null) {
                            it.remove();
                        } else {
                            aLambdaS895S0100000_11.invoke(c0iuy);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.h.SearchRequestMonitorHelper$notifyAllListenersInMainThread$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
