package com.ss.android.ugc.aweme.activitytab.title;

import X.C1FL0;
import X.C1FL7;
import X.C2236461CYn;
import com.ss.android.ugc.aweme.activitytab.ActivityTopicTabServiceImpl;
import com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTabLabelUiRes;
import com.ss.android.ugc.aweme.activitytab.data.TimeRes;
import com.ss.android.ugc.aweme.activitytab.title.ActivityTopicLabelTimeManager;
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
public final class ActivityTopicLabelTimeManager extends C1FL0 {
    public final String LJ;
    public final Function1<C1FL7, Unit> LJFF;
    public final Lazy LJI;
    public final IActivityTopicTabService LJII;

    @Override // X.C1FL0
    public final List<TimeRes> LJIIIIZZ() {
        return (List) this.LJI.getValue();
    }

    public final void LJIIJ() {
        C1FL7 c1fl7 = new C1FL7(true, this.LJ, new C2236461CYn(false, null), "ActivityTopicLabel");
        Function1<C1FL7, Unit> function1 = this.LJFF;
        if (function1 != null) {
            function1.invoke(c1fl7);
        } else {
            EventBusWrapper.post(c1fl7);
        }
    }

    @Override // X.C1FL0
    public final void LJII() {
        Object obj;
        Object next;
        if (((List) this.LJI.getValue()).isEmpty()) {
            LJIIJ();
            return;
        }
        long jLJIIIZ = LJIIIZ();
        if (jLJIIIZ <= 0) {
            return;
        }
        List list = (List) this.LJI.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            IActivityTopicTabService iActivityTopicTabService = this.LJII;
            if (true ^ iActivityTopicTabService.LJIIZILJ(((TimeRes) obj2).getStartTime(), iActivityTopicTabService.LJIIIIZZ(this.LJ))) {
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
        final ActivityTabLabelUiRes activityTabLabelUiRes = (ActivityTabLabelUiRes) next;
        if (activityTabLabelUiRes == null) {
            Iterator it2 = ((List) this.LJI.getValue()).iterator();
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
            activityTabLabelUiRes = (ActivityTabLabelUiRes) obj;
            if (activityTabLabelUiRes == null) {
                LJIIJ();
                return;
            }
        }
        long startTime = activityTabLabelUiRes.getStartTime() - jLJIIIZ;
        long endTime = activityTabLabelUiRes.getEndTime() - jLJIIIZ;
        if (startTime > 0) {
            LJIIJ();
            LJ(startTime, new Runnable() { // from class: X.1FLJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIJJI(activityTabLabelUiRes);
                }
            });
        } else {
            LJIIJJI(activityTabLabelUiRes);
        }
        if (endTime > 0) {
            LJ(endTime, new Runnable() { // from class: X.1FL8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ActivityTopicLabelTimeManager activityTopicLabelTimeManager = this.a;
                    ActivityTabLabelUiRes activityTabLabelUiRes2 = activityTabLabelUiRes;
                    activityTopicLabelTimeManager.getClass();
                    C1FL7 c1fl7 = new C1FL7(false, activityTopicLabelTimeManager.LJ, new C2236461CYn(false, activityTabLabelUiRes2), "ActivityTopicLabel");
                    Function1<C1FL7, Unit> function1 = activityTopicLabelTimeManager.LJFF;
                    if (function1 != null) {
                        function1.invoke(c1fl7);
                    } else {
                        EventBusWrapper.post(c1fl7);
                    }
                    this.a.LIZLLL();
                }
            });
        }
    }

    public final void LJIIJJI(ActivityTabLabelUiRes activityTabLabelUiRes) {
        C1FL7 c1fl7 = new C1FL7(false, this.LJ, new C2236461CYn(true, activityTabLabelUiRes), "ActivityTopicLabel");
        Function1<C1FL7, Unit> function1 = this.LJFF;
        if (function1 != null) {
            function1.invoke(c1fl7);
        } else {
            EventBusWrapper.post(c1fl7);
        }
    }

    @Override // X.C1FL0
    public final void LJI(TimeRes item) {
        Intrinsics.checkNotNullParameter(item, "item");
        IActivityTopicTabService iActivityTopicTabService = this.LJII;
        if (!iActivityTopicTabService.LJIIZILJ(item.getStartTime(), iActivityTopicTabService.LJIIIIZZ(this.LJ))) {
            IActivityTopicTabService iActivityTopicTabService2 = this.LJII;
            iActivityTopicTabService2.LJJ(item.getStartTime(), iActivityTopicTabService2.LJIIIIZZ(this.LJ));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActivityTopicLabelTimeManager(String activityTabId, Function1<? super C1FL7, Unit> function1) {
        Intrinsics.checkNotNullParameter(activityTabId, "activityTabId");
        this.LJ = activityTabId;
        this.LJFF = function1;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 120));
        IActivityTopicTabService iActivityTopicTabServiceLJJIII = ActivityTopicTabServiceImpl.LJJIII();
        Intrinsics.checkNotNullExpressionValue(iActivityTopicTabServiceLJJIII, "getService(...)");
        this.LJII = iActivityTopicTabServiceLJJIII;
    }
}
