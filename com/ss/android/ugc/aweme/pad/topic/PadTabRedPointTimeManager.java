package com.ss.android.ugc.aweme.pad.topic;

import X.C1830160xcJ;
import X.C1FF6;
import X.C1FFA;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.activitytab.title.ActivityTimeManager;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PadTabRedPointTimeManager extends ActivityTimeManager {
    public final String LIZJ;
    public final C1FFA LIZLLL;
    public final Lazy LJ;
    public boolean LJFF;

    @Override // com.ss.android.ugc.aweme.activitytab.title.ActivityTimeManager
    public final void LIZLLL() {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: com.ss.android.ugc.aweme.pad.topic.PadTabRedPointTimeManager$loopNext$1
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:43:0x0113  */
            /* JADX WARN: Type inference failed for: r4v27, types: [T, java.lang.Object] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 622
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad.topic.PadTabRedPointTimeManager$loopNext$1.run():void");
            }
        });
    }

    public final void LJFF() {
        long jLIZLLL;
        long jLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tabId: ");
        sb.append(this.LIZJ);
        sb.append(", curTime: ");
        sb.append(jLIZJ);
        sb.append(" enter tab, isShowing: ");
        sb.append(this.LJFF);
        sb.append(", redPointConfigs: ");
        sb.append(this.LJ.getValue());
        ALog.i("PadRedPointTimeManager", StringBuilderCache.release(sb));
        LinkedList linkedList = (LinkedList) this.LJ.getValue();
        if (linkedList != null) {
            int iLJ = 0;
            if (this.LJFF) {
                this.LJFF = false;
                C1830160xcJ.LIZ("yellow_dot", this.LIZJ);
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    topTabAbility.hideRedPointOrBadge(this.LIZJ, 0, false);
                }
            }
            C1FF6 c1ff6 = (C1FF6) linkedList.peek();
            if (c1ff6 != null) {
                jLIZLLL = c1ff6.LIZLLL();
            } else {
                jLIZLLL = 0;
            }
            if (jLIZJ >= jLIZLLL) {
                C1FF6 c1ff62 = (C1FF6) linkedList.poll();
                if (c1ff62 != null) {
                    iLJ = c1ff62.LJ();
                }
                Lazy lazy = PadTopicTabDataManager.LIZ;
                PadTopicTabDataManager.LIZLLL(iLJ, this.LIZJ);
            }
        }
    }

    public PadTabRedPointTimeManager(String tabId, C1FFA c1ffa) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.LIZJ = tabId;
        this.LIZLLL = c1ffa;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 251));
    }

    public final void LJI(int i, long j, long j2, C1FF6 c1ff6) {
        if (i == 0 || i == 1) {
            this.LJFF = true;
            C1830160xcJ.LIZIZ("yellow_dot", this.LIZJ);
            Lazy lazy = PadTopicTabDataManager.LIZ;
            String tabId = this.LIZJ;
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Keva kevaLIZ = PadTopicTabDataManager.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tabId);
            sb.append("_key_cur_show_red_point_end_time");
            kevaLIZ.storeLong(StringBuilderCache.release(sb), j2);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tabId: ");
        sb2.append(this.LIZJ);
        sb2.append(", curTime: ");
        sb2.append(j);
        sb2.append(" match config: ");
        sb2.append(c1ff6);
        sb2.append(", try show red point, result: ");
        sb2.append(i);
        ALog.i("PadRedPointTimeManager", StringBuilderCache.release(sb2));
    }
}
