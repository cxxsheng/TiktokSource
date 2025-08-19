package com.ss.android.ugc.aweme.follow.preload;

import X.C1179530ggu;
import X.C1180380giH;
import X.C143X;
import X.C2234501CQz;
import X.C673850QOm;
import X.C779010UaO;
import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedFollowAsyncInflater extends C1180380giH {
    static {
        new Object() { // from class: X.14DQ
        };
    }

    public final void LJIIIZ() {
        C143X.LIZJ("preloadFollowFeedViews start");
        C673850QOm c673850QOmLJ = LJ();
        for (int i : C779010UaO.LIZ()) {
            c673850QOmLJ.LIZ(i, 1);
        }
        c673850QOmLJ.LIZIZ.LIZLLL(c673850QOmLJ, 0L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedFollowAsyncInflater(Activity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.c = Long.MAX_VALUE;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [com.ss.android.ugc.aweme.follow.preload.FeedFollowAsyncInflater$asyncInflate$run$1] */
    @Override // X.C1180380giH, X.AbstractC673860QOn
    public final void LIZLLL(final C673850QOm target, long j) {
        Intrinsics.checkNotNullParameter(target, "target");
        final ?? r3 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.follow.preload.FeedFollowAsyncInflater$asyncInflate$run$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                if (!this.this$0.a.isFinishing()) {
                    try {
                        C673850QOm c673850QOm = target;
                        FeedFollowAsyncInflater feedFollowAsyncInflater = this.this$0;
                        Iterator it = ((ArrayList) c673850QOm.LIZ).iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            Object first = pair.getFirst();
                            int iIntValue = ((Number) pair.getSecond()).intValue();
                            int iIntValue2 = ((Number) first).intValue();
                            LinkedList<View> linkedList = feedFollowAsyncInflater.b.get(Integer.valueOf(iIntValue2));
                            if (linkedList == null) {
                                linkedList = new LinkedList<>();
                                feedFollowAsyncInflater.b.put(Integer.valueOf(iIntValue2), linkedList);
                            }
                            for (int i = 0; i < iIntValue; i++) {
                                View viewLIZIZ = C2234501CQz.LIZIZ(feedFollowAsyncInflater.a, iIntValue2, new FrameLayout(feedFollowAsyncInflater.a), false, -1);
                                synchronized (linkedList) {
                                    linkedList.offer(viewLIZIZ);
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.pre1.FeedFollowAsyncInflater$asyncInflate$run$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                return Unit.INSTANCE;
            }
        };
        if (j > 0) {
            C1179530ggu.LIZ.postDelayed(new Runnable(r3) { // from class: X.14DH
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(r3, "function");
                    this.a = r3;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            }, j);
        } else {
            C1179530ggu.LIZ.post(new Runnable(r3) { // from class: X.14DH
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(r3, "function");
                    this.a = r3;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
    }
}
