package com.ss.android.ugc.aweme.activitytab.title;

import X.C1FL0;
import X.C2301631EwI;
import X.C2309301FKr;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.activitytab.ActivityTopicTabServiceImpl;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTabBarConfig;
import com.ss.android.ugc.aweme.activitytab.data.TimeRes;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ActivityTopicTitleTimeManager extends C1FL0 {
    public final String LJ;
    public final Function1<C2309301FKr, Unit> LJFF;
    public final ActivityTabBarConfig LJI;
    public final Lazy LJII;

    @Override // X.C1FL0
    public final void LJI(TimeRes item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.C1FL0
    public final List<TimeRes> LJIIIIZZ() {
        return (List) this.LJII.getValue();
    }

    public final void LJIIJ() {
        String title;
        ALog.d("ActivityTopicTitle", "hideHint()");
        String str = this.LJ;
        ActivityTabBarConfig activityTabBarConfig = this.LJI;
        if (activityTabBarConfig == null || (title = activityTabBarConfig.getTitle()) == null) {
            title = "";
        }
        C2309301FKr c2309301FKr = new C2309301FKr(str, new C2301631EwI(false, title, null));
        Function1<C2309301FKr, Unit> function1 = this.LJFF;
        if (function1 != null) {
            function1.invoke(c2309301FKr);
        } else {
            EventBusWrapper.post(c2309301FKr);
        }
    }

    @Override // X.C1FL0
    public final void LJII() {
        Object obj;
        Object next;
        ALog.d("ActivityTopicTitle", "getNextTimer() called");
        if (((List) this.LJII.getValue()).isEmpty()) {
            LJIIJ();
            return;
        }
        long jLJIIIZ = LJIIIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前时间 server时间 ");
        sb.append(jLJIIIZ);
        sb.append(" 系统时间");
        sb.append(System.currentTimeMillis() / 1000);
        ALog.d("ActivityTopicTitle", StringBuilderCache.release(sb));
        if (jLJIIIZ <= 0) {
            return;
        }
        Iterator it = ((List) this.LJII.getValue()).iterator();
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
        final ActivityTabBarConfig.ActivityTabBarUiRes activityTabBarUiRes = (ActivityTabBarConfig.ActivityTabBarUiRes) next;
        if (activityTabBarUiRes == null) {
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
            activityTabBarUiRes = (ActivityTabBarConfig.ActivityTabBarUiRes) obj;
            if (activityTabBarUiRes == null) {
                LJIIJ();
                return;
            }
        }
        long startTime = activityTabBarUiRes.getStartTime() - jLJIIIZ;
        long endTime = activityTabBarUiRes.getEndTime() - jLJIIIZ;
        if (startTime > 0) {
            LJIIJ();
            LJ(startTime, new Runnable() { // from class: X.1FLK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIJJI(activityTabBarUiRes);
                }
            });
        } else {
            LJIIJJI(activityTabBarUiRes);
        }
        if (endTime > 0) {
            LJ(endTime, new Runnable() { // from class: X.1FL2
                public CallbackRunnable _d_p;

                /* JADX WARN: Code restructure failed: missing block: B:10:0x005a, code lost:
                
                    r0 = r0.getTitle();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:11:0x005e, code lost:
                
                    if (r0 != null) goto L13;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:12:0x0060, code lost:
                
                    r0 = "";
                 */
                /* JADX WARN: Code restructure failed: missing block: B:13:0x0062, code lost:
                
                    r3 = new X.C2309301FKr(r2, new X.C2301631EwI(false, r0, r4));
                    r0 = r5.LJFF;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:14:0x006a, code lost:
                
                    if (r0 == null) goto L18;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:15:0x006c, code lost:
                
                    r0.invoke(r3);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:18:0x0075, code lost:
                
                    com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r3);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:8:0x002f, code lost:
                
                    r5 = r9.a;
                    r4 = r2;
                    r5.getClass();
                    r1 = com.bytedance.memoryx.StringBuilderCache.get();
                    r1.append("hideHint() called with: currentTime = [");
                    r1.append(r4);
                    r1.append(']');
                    com.ss.android.agilelogger.ALog.d("ActivityTopicTitle", com.bytedance.memoryx.StringBuilderCache.release(r1));
                    r2 = r5.LJ;
                    r0 = r5.LJI;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:9:0x0058, code lost:
                
                    if (r0 == null) goto L12;
                 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r9 = this;
                        com.ss.android.ugc.aweme.activitytab.title.ActivityTopicTitleTimeManager r0 = r9.a
                        kotlin.Lazy r0 = r0.LJII
                        java.lang.Object r0 = r0.getValue()
                        java.util.List r0 = (java.util.List) r0
                        com.ss.android.ugc.aweme.activitytab.data.ActivityTabBarConfig$ActivityTabBarUiRes r8 = r2
                        java.util.Iterator r7 = r0.iterator()
                    L10:
                        boolean r0 = r7.hasNext()
                        r6 = 0
                        if (r0 == 0) goto L2f
                        java.lang.Object r5 = r7.next()
                        r2 = r5
                        com.ss.android.ugc.aweme.activitytab.data.TimeRes r2 = (com.ss.android.ugc.aweme.activitytab.data.TimeRes) r2
                        long r3 = r8.getEndTime()
                        r0 = 1
                        long r3 = r3 + r0
                        long r1 = r2.getStartTime()
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 != 0) goto L10
                        if (r5 != 0) goto L6f
                    L2f:
                        com.ss.android.ugc.aweme.activitytab.title.ActivityTopicTitleTimeManager r5 = r9.a
                        com.ss.android.ugc.aweme.activitytab.data.ActivityTabBarConfig$ActivityTabBarUiRes r4 = r2
                        r5.getClass()
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "hideHint() called with: currentTime = ["
                        r1.append(r0)
                        r1.append(r4)
                        r0 = 93
                        r1.append(r0)
                        java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.lang.String r0 = "ActivityTopicTitle"
                        com.ss.android.agilelogger.ALog.d(r0, r1)
                        X.1FKr r3 = new X.1FKr
                        java.lang.String r2 = r5.LJ
                        X.1EwI r1 = new X.1EwI
                        com.ss.android.ugc.aweme.activitytab.data.ActivityTabBarConfig r0 = r5.LJI
                        if (r0 == 0) goto L60
                        java.lang.String r0 = r0.getTitle()
                        if (r0 != 0) goto L62
                    L60:
                        java.lang.String r0 = ""
                    L62:
                        r1.<init>(r6, r0, r4)
                        r3.<init>(r2, r1)
                        kotlin.jvm.functions.Function1<X.1FKr, kotlin.Unit> r0 = r5.LJFF
                        if (r0 == 0) goto L75
                        r0.invoke(r3)
                    L6f:
                        com.ss.android.ugc.aweme.activitytab.title.ActivityTopicTitleTimeManager r0 = r9.a
                        r0.LIZLLL()
                        return
                    L75:
                        com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r3)
                        goto L6f
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1FL2.run():void");
                }
            });
        }
    }

    public final void LJIIJJI(ActivityTabBarConfig.ActivityTabBarUiRes activityTabBarUiRes) {
        String title;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showHint() called with: currentTime = [");
        sb.append(activityTabBarUiRes);
        sb.append(']');
        ALog.d("ActivityTopicTitle", StringBuilderCache.release(sb));
        String str = this.LJ;
        ActivityTabBarConfig activityTabBarConfig = this.LJI;
        if (activityTabBarConfig == null || (title = activityTabBarConfig.getTitle()) == null) {
            title = "";
        }
        C2309301FKr c2309301FKr = new C2309301FKr(str, new C2301631EwI(true, title, activityTabBarUiRes));
        Function1<C2309301FKr, Unit> function1 = this.LJFF;
        if (function1 != null) {
            function1.invoke(c2309301FKr);
        } else {
            EventBusWrapper.post(c2309301FKr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActivityTopicTitleTimeManager(String activityTabId, Function1<? super C2309301FKr, Unit> function1) {
        Intrinsics.checkNotNullParameter(activityTabId, "activityTabId");
        this.LJ = activityTabId;
        this.LJFF = function1;
        this.LJI = ActivityTopicTabServiceImpl.LJJIII().LJII(activityTabId);
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, BuildConfig.VERSION_CODE));
    }
}
