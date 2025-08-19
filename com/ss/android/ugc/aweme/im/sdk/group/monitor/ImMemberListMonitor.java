package com.ss.android.ugc.aweme.im.sdk.group.monitor;

import X.C1842700xwX;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C503630JiI;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ImMemberListMonitor {
    public static final ConcurrentHashMap<Integer, C1842700xwX> LIZ = new ConcurrentHashMap<>();
    public static final Function6<Integer, RecyclerView, Integer, Long, String, Integer, Unit> LIZIZ = (ImMemberListMonitor$enterMemberListNeedTraceRunnable$1) new Function6<Integer, RecyclerView, Integer, Long, String, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.monitor.ImMemberListMonitor$enterMemberListNeedTraceRunnable$1
        @Override // kotlin.jvm.functions.Function6
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, RecyclerView recyclerView, Integer num2, Long l, String str, Integer num3) {
            LinearLayoutManager linearLayoutManager;
            int iIntValue = num.intValue();
            RecyclerView recyclerView2 = recyclerView;
            int iIntValue2 = num2.intValue();
            long jLongValue = l.longValue();
            String endFrom = str;
            int iIntValue3 = num3.intValue();
            Intrinsics.checkNotNullParameter(endFrom, "endFrom");
            C1842700xwX c1842700xwX = ImMemberListMonitor.LIZ.get(Integer.valueOf(iIntValue));
            long j = 0;
            if (c1842700xwX != null && c1842700xwX.LIZ > 0) {
                RecyclerView.LayoutManager layoutManager = null;
                if (recyclerView2 != null) {
                    layoutManager = recyclerView2.getLayoutManager();
                }
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    if (iIntValue3 > 0) {
                        j = iIntValue3 - 1;
                    }
                    if (Math.min(j, linearLayoutManager.findLastVisibleItemPosition()) == iIntValue2) {
                        ImMemberListMonitor.LIZ(iIntValue, jLongValue, endFrom);
                    }
                }
            }
            return Unit.INSTANCE;
        }
    };

    public static void LIZIZ(int i) {
        if (i != 2 && i != 21 && i != 49) {
            return;
        }
        ConcurrentHashMap<Integer, C1842700xwX> concurrentHashMap = LIZ;
        C1842700xwX c1842700xwX = concurrentHashMap.get(Integer.valueOf(i));
        if (c1842700xwX == null) {
            c1842700xwX = new C1842700xwX();
        }
        c1842700xwX.LIZ = 0L;
        c1842700xwX.LIZIZ = 0L;
        c1842700xwX.LIZJ = 0;
        c1842700xwX.LIZLLL = 0;
        c1842700xwX.LIZ = System.currentTimeMillis();
        concurrentHashMap.put(Integer.valueOf(i), c1842700xwX);
    }

    public static void LIZ(final int i, long j, final String endFrom) {
        final long jCurrentTimeMillis = j;
        Intrinsics.checkNotNullParameter(endFrom, "endFrom");
        C1842700xwX c1842700xwX = LIZ.get(Integer.valueOf(i));
        if (c1842700xwX == null || c1842700xwX.LIZ <= 0) {
            return;
        }
        if (jCurrentTimeMillis <= 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        final long j2 = c1842700xwX.LIZ;
        C503630JiI.LIZIZ("ImMemberListMonitor_enterMemberListEndTrace", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.monitor.ImMemberListMonitor$enterMemberListEndTrace$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                int i2 = i;
                long j3 = j2;
                long j4 = jCurrentTimeMillis;
                String str = endFrom;
                C1842700xwX c1842700xwX2 = ImMemberListMonitor.LIZ.get(Integer.valueOf(i2));
                if (c1842700xwX2 != null && i2 >= 0 && j3 > 0 && j4 > 0 && j3 == c1842700xwX2.LIZ) {
                    long j5 = j4 - j3;
                    if (j5 > 0) {
                        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                        c1849320y7D.LJIL(i2, "type");
                        c1849320y7D.LJIJJLI(j5, "duration");
                        c1849320y7D.LJIL(c1842700xwX2.LIZJ, "error_code");
                        c1849320y7D.LJIL(c1842700xwX2.LIZLLL, "data_from");
                        long j6 = c1842700xwX2.LIZIZ;
                        long j7 = j6 - c1842700xwX2.LIZ;
                        if (j6 > 0 && j7 > 0) {
                            c1849320y7D.LJIJJLI(j7, "notify_duration");
                        }
                        c1849320y7D.LJJIFFI("end_from", str);
                        C1866710yZG.LJFF("im_enter_member_list_event", c1849320y7D.builder());
                    }
                    c1842700xwX2.LIZ = 0L;
                    c1842700xwX2.LIZIZ = 0L;
                    c1842700xwX2.LIZJ = 0;
                    c1842700xwX2.LIZLLL = 0;
                }
                return Unit.INSTANCE;
            }
        });
    }
}
