package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement;

import X.C1316930kGW;
import X.C1317190kGw;
import X.C1317590kHa;
import X.C1317600kHb;
import X.C1317700kHl;
import X.C1317720kHn;
import X.C1317780kHt;
import X.C1317790kHu;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindType;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RuleTypeV2;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util.RemindIdentifierUtilsKt;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.SortedSet;
import java.util.TimeZone;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS42S0001000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* loaded from: classes22.dex */
public final class RemindFrequencyController {
    public final C1317600kHb LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public final C1317720kHn LIZIZ() {
        return (C1317720kHn) this.LIZIZ.getValue();
    }

    public final boolean LJI() {
        C1317600kHb c1317600kHb = this.LIZ;
        c1317600kHb.LIZ();
        int i = c1317600kHb.LJJIZ;
        if (i <= 0) {
            i = 6;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemindFrequencyController 其他系统策略兜底频控 threshold ");
        sb.append(i);
        C1316930kGW.LJ(StringBuilderCache.release(sb));
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        calendar.set(13, 0);
        calendar.set(12, 0);
        calendar.set(11, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        long millis = TimeUnit.HOURS.toMillis(24L) + timeInMillis;
        RuleTypeV2 ruleTypeV2 = RuleTypeV2.SystemNormal;
        LongRange longRange = new LongRange(timeInMillis, millis);
        Collection<C1317780kHt> collectionEmptyList = LIZIZ().LIZIZ;
        if (collectionEmptyList == null) {
            collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        int i2 = 0;
        for (C1317780kHt c1317780kHt : collectionEmptyList) {
            if (c1317780kHt != null) {
                if (c1317780kHt.LIZLLL() < longRange.getFirst()) {
                    break;
                }
                if (C1317590kHa.LIZIZ(c1317780kHt.LIZJ()) == ruleTypeV2) {
                    long first = longRange.getFirst();
                    long last = longRange.getLast();
                    long jLIZLLL = c1317780kHt.LIZLLL();
                    if (first <= jLIZLLL && jLIZLLL <= last) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("RemindFrequencyController, getRuleV2ShowTimes >>> found record in ");
                        sb2.append(longRange);
                        sb2.append(" => ");
                        sb2.append(c1317780kHt);
                        C1316930kGW.LJ(StringBuilderCache.release(sb2));
                        i2++;
                    }
                }
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("RemindFrequencyController, getRemindShownTimes >>> ruleType=");
        sb3.append(ruleTypeV2);
        sb3.append(", shownTime=");
        sb3.append(i2);
        sb3.append(", timeRange=");
        sb3.append(longRange);
        C1316930kGW.LJ(StringBuilderCache.release(sb3));
        if (i2 < i) {
            return false;
        }
        return true;
    }

    public RemindFrequencyController(C1317600kHb displayStatePersistence) {
        Intrinsics.checkNotNullParameter(displayStatePersistence, "displayStatePersistence");
        this.LIZ = displayStatePersistence;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 134));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 132));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 133));
    }

    public final boolean LIZLLL(int i) {
        Platform.LIZ.getClass();
        LongRange longRangeLIZLLL = Platform.LIZLLL(0, System.currentTimeMillis());
        long first = longRangeLIZLLL.getFirst() - TimeUnit.DAYS.toMillis(0L);
        long last = longRangeLIZLLL.getLast();
        RemindType.Companion.getClass();
        if (LIZJ(C1317190kGw.LIZ(i), new LongRange(first, last), new ALambdaS42S0001000_28(i, 0)) < 1) {
            return false;
        }
        return true;
    }

    public final void LIZ(RemindEvent remindEvent) {
        Intrinsics.checkNotNullParameter(remindEvent, "remindEvent");
        Platform.LIZ.getClass();
        C1317790kHu c1317790kHu = new C1317790kHu(remindEvent.LJIIIZ(), remindEvent.LIZLLL(), remindEvent.LJFF(), System.currentTimeMillis());
        if (remindEvent.LJIIIZ() == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("push事件展示 精确的提醒历史记录 ");
            sb.append(c1317790kHu);
            sb.append(", all ");
            Object objEmptyList = ((C1317700kHl) this.LIZJ.getValue()).LIZIZ;
            if (objEmptyList == null) {
                objEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            sb.append(objEmptyList);
            C1316930kGW.LJ(StringBuilderCache.release(sb));
        }
        C1317700kHl c1317700kHl = (C1317700kHl) this.LIZJ.getValue();
        c1317700kHl.getClass();
        if (c1317700kHl.LIZJ.containsKey(c1317790kHu.LIZIZ())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("already record history 精确的提醒历史记录: ");
            sb2.append(c1317790kHu);
            ALog.i("RemindFrequencyController", StringBuilderCache.release(sb2));
        } else {
            C1317700kHl c1317700kHl2 = (C1317700kHl) this.LIZJ.getValue();
            synchronized (c1317700kHl2) {
                c1317700kHl2.LIZ(c1317790kHu);
                c1317700kHl2.LIZIZ = new TreeSet<>((SortedSet) c1317700kHl2.LIZ);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("add record ");
                sb3.append(c1317790kHu);
                ALog.i("AccurateRemindRecordHistory", StringBuilderCache.release(sb3));
            }
            C1317600kHb c1317600kHb = this.LIZ;
            Iterable records = ((C1317700kHl) this.LIZJ.getValue()).LIZIZ;
            if (records == null) {
                records = CollectionsKt__CollectionsKt.emptyList();
            }
            c1317600kHb.getClass();
            Intrinsics.checkNotNullParameter(records, "records");
            Keva sRepo = C1317600kHb.LJJJJJ;
            Intrinsics.checkNotNullExpressionValue(sRepo, "sRepo");
            String str = c1317600kHb.LJJIII;
            List list = CollectionsKt___CollectionsKt.toList(records);
            if (list == null) {
                sRepo.erase(str);
            } else {
                sRepo.storeString(str, GsonUtil.toJson(list));
            }
        }
        C1317780kHt c1317780kHt = new C1317780kHt(remindEvent.LJIIIZ(), remindEvent.LIZLLL(), remindEvent.LJFF(), System.currentTimeMillis());
        if (remindEvent.LJIIIZ() == 1) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("push事件展示 ");
            sb4.append(c1317780kHt);
            C1316930kGW.LJ(StringBuilderCache.release(sb4));
        }
        C1317720kHn c1317720kHnLIZIZ = LIZIZ();
        c1317720kHnLIZIZ.getClass();
        if (c1317720kHnLIZIZ.LIZJ.containsKey(c1317780kHt.LIZIZ())) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("already record history: ");
            sb5.append(c1317780kHt);
            ALog.i("RemindFrequencyController", StringBuilderCache.release(sb5));
            return;
        }
        LIZIZ().LIZ(c1317780kHt);
        C1317600kHb c1317600kHb2 = this.LIZ;
        Iterable records2 = LIZIZ().LIZIZ;
        if (records2 == null) {
            records2 = CollectionsKt__CollectionsKt.emptyList();
        }
        c1317600kHb2.getClass();
        Intrinsics.checkNotNullParameter(records2, "records");
        Keva sRepo2 = C1317600kHb.LJJJJJ;
        Intrinsics.checkNotNullExpressionValue(sRepo2, "sRepo");
        String str2 = c1317600kHb2.LJJII;
        List list2 = CollectionsKt___CollectionsKt.toList(records2);
        if (list2 == null) {
            sRepo2.erase(str2);
        } else {
            sRepo2.storeString(str2, GsonUtil.toJson(list2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x029f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(int r25) {
        /*
            Method dump skipped, instructions count: 1037
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.RemindFrequencyController.LJFF(int):boolean");
    }

    public final int LIZJ(String tag, LongRange timeRange, Function1<? super C1317780kHt, Boolean> predict) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(timeRange, "timeRange");
        Intrinsics.checkNotNullParameter(predict, "predict");
        Collection<C1317780kHt> collectionEmptyList = LIZIZ().LIZIZ;
        if (collectionEmptyList == null) {
            collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        int i = 0;
        for (C1317780kHt c1317780kHt : collectionEmptyList) {
            if (c1317780kHt != null) {
                if (c1317780kHt.LIZLLL() < timeRange.getFirst()) {
                    break;
                }
                if (predict.invoke(c1317780kHt).booleanValue()) {
                    long first = timeRange.getFirst();
                    long last = timeRange.getLast();
                    long jLIZLLL = c1317780kHt.LIZLLL();
                    if (first <= jLIZLLL && jLIZLLL <= last) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("RemindFrequencyController, getRemindShownTimes >>> found record in ");
                        sb.append(timeRange);
                        sb.append(" => ");
                        sb.append(c1317780kHt);
                        C1316930kGW.LJ(StringBuilderCache.release(sb));
                        i++;
                    }
                }
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("RemindFrequencyController, getRemindShownTimes >>> info=");
        sb2.append(tag);
        sb2.append(", shownTime=");
        sb2.append(i);
        sb2.append(", timeRange=");
        sb2.append(timeRange);
        C1316930kGW.LJ(StringBuilderCache.release(sb2));
        return i;
    }

    public final boolean LJ(int i, int i2, int i3, int i4, int i5) {
        Platform platform = Platform.LIZ;
        Date date = new Date();
        platform.getClass();
        LongRange longRangeLIZIZ = Platform.LIZIZ(date, i, i2, i3, i4);
        if (longRangeLIZIZ == null) {
            return false;
        }
        String str = RemindIdentifierUtilsKt.LIZLLL(longRangeLIZIZ).LIZ;
        int iLIZJ = LIZJ("OnTimeVideo", longRangeLIZIZ, AFLambdaS386S0000000_28.get$arr$(34));
        if (iLIZJ < i5) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("【整点区间避让】在统计周期[");
            sb.append(str);
            sb.append("]内，整点报时次数为 ");
            sb.append(iLIZJ);
            sb.append(" < ");
            sb.append(i5);
            sb.append(" 次，需要 其他系统提醒策略 避让 整点报时视频");
            C1316930kGW.LJ(StringBuilderCache.release(sb));
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("【整点区间避让】在统计周期[");
        sb2.append(str);
        sb2.append("]内，整点报时次数为 ");
        sb2.append(iLIZJ);
        sb2.append(" >= ");
        sb2.append(i5);
        sb2.append(" 次，其他系统提醒策略 正常展示");
        C1316930kGW.LJ(StringBuilderCache.release(sb2));
        return true;
    }
}
