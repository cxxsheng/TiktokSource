package com.bytedance.im.core.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CmdReceivedVersionRangeManager extends MultiInstanceBaseObject {
    public final Lazy a;

    public final RangeList i3() {
        return (RangeList) this.a.getValue();
    }

    public final boolean j3() {
        return i3().isRangeListNullOrEmpty();
    }

    public final long h3() {
        if (!j3()) {
            Range maxRange = i3().getMaxRange();
            Range minRange = i3().getMinRange();
            if (maxRange != null && minRange != null) {
                return (maxRange.end - minRange.start) + 1;
            }
            return 0L;
        }
        return 0L;
    }

    public final synchronized void l3() {
        try {
            try {
                String json = GsonUtil.getGson().toJson(new ArrayList(i3().ranges));
                if (json == null) {
                    json = "";
                }
                SPUtils sPUtils = getSPUtils();
                String strG4 = sPUtils.g4(1, "cmd_received_version_range");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMSDK_SPUtils setCmdReceivedVersionRange key=");
                sb.append(strG4);
                sb.append("va value=");
                sb.append(json);
                sPUtils.logi(StringBuilderCache.release(sb));
                sPUtils.a.putString(strG4, json);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.mo.cmd1", "per6ranli", "java/lang/Throwable", ProfileManager.VERSION);
                loge("inner persistenceRangeList failed!", th);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.i.co.mo.cmd1", "per6ranli", "java/lang/Throwable", ProfileManager.VERSION);
            loge("persistenceRangeList failed!", th2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.ArrayList] */
    public final CheckCmdReceivedCompleteInfo g3() {
        boolean z;
        List listEmptyList;
        int i = 0;
        if (!j3() && i3().ranges.size() != 1) {
            z = false;
        } else {
            z = true;
        }
        long jH3 = h3();
        long jH32 = h3();
        long length = 0;
        if (!j3()) {
            List<Range> ranges = i3().ranges;
            Intrinsics.checkNotNullExpressionValue(ranges, "ranges");
            Iterator it = ranges.iterator();
            while (it.hasNext()) {
                length += ((Range) it.next()).length();
            }
        }
        long j = jH32 - length;
        if (!j3() && !j3() && i3().ranges.size() != 1) {
            listEmptyList = new ArrayList();
            int size = i3().ranges.size() - 2;
            if (size >= 0) {
                while (true) {
                    int i2 = i + 1;
                    listEmptyList.add(new Range(i3().ranges.get(i).end + 1, i3().ranges.get(i2).start - 1));
                    if (i == size) {
                        break;
                    }
                    i = i2;
                }
            }
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return new CheckCmdReceivedCompleteInfo(z, jH3, j, listEmptyList);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CmdReceivedVersionRangeManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 82));
    }

    public final synchronized void k3(Range newRange) {
        Intrinsics.checkNotNullParameter(newRange, "newRange");
        i3().merge(newRange);
    }

    public final synchronized void m3(Long l) {
        if (l != null) {
            if (l.longValue() > 0) {
                i3().merge(new Range(l.longValue(), l.longValue()));
            }
            l3();
        } else {
            l3();
        }
    }
}
