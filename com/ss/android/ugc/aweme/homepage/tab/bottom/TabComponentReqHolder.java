package com.ss.android.ugc.aweme.homepage.tab.bottom;

import X.C1BTG;
import X.C21326318Re;
import X.C2207811BMi;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS95S1000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class TabComponentReqHolder {
    public final String LIZ;
    public final String LIZIZ;
    public final List<C21326318Re> LIZJ;
    public boolean LIZLLL;

    public final void LIZLLL() {
        if (this.LIZLLL) {
            LIZIZ("runAllTask", "destroyed, doNothing");
            return;
        }
        LIZJ("runAllTask", "run Task start");
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            C21326318Re c21326318Re = (C21326318Re) it.next();
            c21326318Re.LIZ.invoke();
            LIZJ(c21326318Re.LIZIZ, "run Task");
        }
        LIZJ("runAllTask", "run Task end");
        ((ArrayList) this.LIZJ).clear();
        this.LIZLLL = true;
    }

    public TabComponentReqHolder(String business) {
        Intrinsics.checkNotNullParameter(business, "business");
        this.LIZ = business;
        this.LIZIZ = "TabComponentReqHolder";
        this.LIZJ = new ArrayList();
    }

    public final void LIZIZ(String str, String str2) {
        if (Intrinsics.areEqual(this.LIZ, "top_tab")) {
            C1BTG c1btg = C1BTG.LIZIZ;
            String str3 = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tag=");
            sb.append(str);
            sb.append(", ");
            sb.append(str2);
            c1btg.LIZ(str3, StringBuilderCache.release(sb));
            return;
        }
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        String str4 = this.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tag=");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(str2);
        c2207811BMi.LIZ(str4, StringBuilderCache.release(sb2));
    }

    public final void LIZJ(String str, String str2) {
        if (Intrinsics.areEqual(this.LIZ, "top_tab")) {
            C1BTG c1btg = C1BTG.LIZIZ;
            String str3 = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tag=");
            sb.append(str);
            sb.append(", ");
            sb.append(str2);
            c1btg.LIZLLL(str3, StringBuilderCache.release(sb));
            return;
        }
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        String str4 = this.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tag=");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(str2);
        c2207811BMi.LIZLLL(str4, StringBuilderCache.release(sb2));
    }

    public final void LIZ(final String tag, final Function0<Unit> task, final boolean z) {
        boolean zRemoveIf;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(task, "task");
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            LIZIZ(tag, "run not in mainThread, post run");
            Throwable th = new Throwable();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tag);
            sb.append(" run not in main");
            Ensure.ensureNotReachHereWithLogType("HomeSideBar", th, StringBuilderCache.release(sb));
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.19fI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ(tag, task, z);
                }
            });
            return;
        }
        if (this.LIZLLL) {
            LIZIZ(tag, "destroyed, do nothing");
            return;
        }
        if (z) {
            List<C21326318Re> list = this.LIZJ;
            if (Build.VERSION.SDK_INT >= 24) {
                final ALambdaS95S1000000_44 aLambdaS95S1000000_44 = new ALambdaS95S1000000_44(tag, 7);
                zRemoveIf = ((ArrayList) list).removeIf(new Predicate(aLambdaS95S1000000_44) { // from class: X.19fH
                    public final /* synthetic */ Function1 LIZ;

                    {
                        Intrinsics.checkNotNullParameter(aLambdaS95S1000000_44, "function");
                        this.LIZ = aLambdaS95S1000000_44;
                    }

                    @Override // java.util.function.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.LIZ.invoke(obj)).booleanValue();
                    }
                });
            } else {
                Iterator it = ((ArrayList) list).iterator();
                zRemoveIf = false;
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((C21326318Re) it.next()).LIZIZ, tag)) {
                        it.remove();
                        zRemoveIf = true;
                    }
                }
            }
            if (zRemoveIf) {
                LIZJ(tag, "remove task");
            }
        }
        LIZJ(tag, "commit task");
        ((ArrayList) this.LIZJ).add(new C21326318Re(task, tag));
    }
}
