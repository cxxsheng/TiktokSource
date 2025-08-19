package com.ss.android.ugc.aweme.activitytab.title;

import X.C1BTG;
import X.C1FL0;
import X.C2309221FKj;
import X.C2309261FKn;
import X.C2309311FKs;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.activitytab.ActivityTopicTabServiceImpl;
import com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTabBubbleUiRes;
import com.ss.android.ugc.aweme.activitytab.data.TimeRes;
import com.ss.android.ugc.aweme.experiment.ActivityTabBubbleIntervalExp;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ActivityTopicBubbleTimeManager extends C1FL0 {
    public final String LJ;
    public final String LJFF;
    public final Function1<C2309311FKs, Unit> LJI;
    public final Lazy LJII;
    public final IActivityTopicTabService LJIIIIZZ;
    public final long LJIIIZ;
    public long LJIIJ;

    @Override // X.C1FL0
    public final List<TimeRes> LJIIIIZZ() {
        return (List) this.LJII.getValue();
    }

    @Override // X.C1FL0
    public final void LJII() {
        Object obj;
        Object next;
        if (((List) this.LJII.getValue()).isEmpty()) {
            return;
        }
        long jLJIIIZ = LJIIIZ();
        if (jLJIIIZ <= 0) {
            return;
        }
        List list = (List) this.LJII.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            IActivityTopicTabService iActivityTopicTabService = this.LJIIIIZZ;
            if (true ^ iActivityTopicTabService.LJFF(iActivityTopicTabService.LJIIIIZZ(this.LJ), ((ActivityTabBubbleUiRes) obj2).getCid())) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (((TimeRes) next).contains(jLJIIIZ)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        final ActivityTabBubbleUiRes activityTabBubbleUiRes = (ActivityTabBubbleUiRes) next;
        if (activityTabBubbleUiRes == null) {
            Iterator it2 = ((List) this.LJII.getValue()).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (((TimeRes) next2).getStartTime() > jLJIIIZ) {
                    obj = next2;
                    break;
                }
            }
            activityTabBubbleUiRes = (ActivityTabBubbleUiRes) obj;
            if (activityTabBubbleUiRes == null) {
                return;
            }
        }
        long startTime = activityTabBubbleUiRes.getStartTime() - jLJIIIZ;
        long endTime = activityTabBubbleUiRes.getEndTime() - jLJIIIZ;
        if (startTime > 0) {
            LJ(startTime, new Runnable() { // from class: X.1FKt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIJJI(activityTabBubbleUiRes);
                }
            });
        } else {
            LJIIJJI(activityTabBubbleUiRes);
        }
        if (endTime > 0) {
            LJ(endTime, new Runnable() { // from class: X.1FKu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL();
                }
            });
        }
    }

    @Override // X.C1FL0
    public final void LJI(TimeRes item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item instanceof ActivityTabBubbleUiRes) {
            IActivityTopicTabService iActivityTopicTabService = this.LJIIIIZZ;
            ActivityTabBubbleUiRes activityTabBubbleUiRes = (ActivityTabBubbleUiRes) item;
            if (!iActivityTopicTabService.LJFF(iActivityTopicTabService.LJIIIIZZ(this.LJ), activityTabBubbleUiRes.getCid())) {
                IActivityTopicTabService iActivityTopicTabService2 = this.LJIIIIZZ;
                iActivityTopicTabService2.LJIILJJIL(iActivityTopicTabService2.LJIIIIZZ(this.LJ), activityTabBubbleUiRes.getCid());
            }
        }
    }

    public final void LJIIJJI(ActivityTabBubbleUiRes activityTabBubbleUiRes) {
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ActivityTopicBubble] showBubble() called with: currentLabel = [");
        sb.append(activityTabBubbleUiRes);
        sb.append(']');
        c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        IActivityTopicTabService iActivityTopicTabService = this.LJIIIIZZ;
        if (iActivityTopicTabService.LJFF(iActivityTopicTabService.LJIIIIZZ(this.LJ), activityTabBubbleUiRes.getCid())) {
            c1btg.LIZLLL("ActivityTab", "[ActivityTopicBubble] showBubble() hasShown");
            return;
        }
        if (jCurrentTimeMillis - this.LJIIJ <= this.LJIIIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[ActivityTopicBubble] showBubble() frequency: ");
            sb2.append(jCurrentTimeMillis - this.LJIIJ);
            sb2.append(", ");
            sb2.append(this.LJIIIZ);
            c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb2));
            C2309221FKj.LIZJ(this.LJ, this.LJFF, activityTabBubbleUiRes.getId(), activityTabBubbleUiRes.getCid(), "bubble_frequency", false);
            return;
        }
        C2309311FKs c2309311FKs = new C2309311FKs(this.LJ, new C2309261FKn(this.LJFF, activityTabBubbleUiRes), "ActivityTopicBubble", null, null);
        Function1<C2309311FKs, Unit> function1 = this.LJI;
        if (function1 != null) {
            function1.invoke(c2309311FKs);
        } else {
            EventBusWrapper.post(c2309311FKs);
        }
    }

    public final void LJIIJ(String cid, boolean z) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        IActivityTopicTabService iActivityTopicTabService = this.LJIIIIZZ;
        iActivityTopicTabService.LJIILJJIL(iActivityTopicTabService.LJIIIIZZ(this.LJ), cid);
        if (z) {
            this.LJIIJ = System.currentTimeMillis() / 1000;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActivityTopicBubbleTimeManager(String activityTabId, String activityId, Function1<? super C2309311FKs, Unit> function1) {
        Intrinsics.checkNotNullParameter(activityTabId, "activityTabId");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        this.LJ = activityTabId;
        this.LJFF = activityId;
        this.LJI = function1;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 119));
        IActivityTopicTabService iActivityTopicTabServiceLJJIII = ActivityTopicTabServiceImpl.LJJIII();
        Intrinsics.checkNotNullExpressionValue(iActivityTopicTabServiceLJJIII, "getService(...)");
        this.LJIIIIZZ = iActivityTopicTabServiceLJJIII;
        this.LJIIIZ = ((Number) ActivityTabBubbleIntervalExp.LIZ.getValue()).longValue();
        this.LJIIJ = -1L;
    }
}
