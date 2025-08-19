package com.bytedance.im.core.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CmdExecutedVersionRangeManager extends MultiInstanceBaseObject {
    public final Lazy a;

    public final synchronized ArrayList<Range> g3() {
        return new ArrayList<>(((RangeList) this.a.getValue()).ranges);
    }

    public final synchronized long h3() {
        long j;
        List<Range> ranges = ((RangeList) this.a.getValue()).ranges;
        Intrinsics.checkNotNullExpressionValue(ranges, "ranges");
        Range range = (Range) CollectionsKt___CollectionsKt.lastOrNull((List) ranges);
        if (range != null) {
            j = range.end;
        } else {
            j = 0;
        }
        return j;
    }

    public final synchronized void j3() {
        try {
            try {
                String json = GsonUtil.getGson().toJson(new ArrayList(((RangeList) this.a.getValue()).ranges));
                if (json == null) {
                    json = "";
                }
                SPUtils sPUtils = getSPUtils();
                String strG4 = sPUtils.g4(1, "cmd_executed_version_range_4");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMSDK_SPUtils setCmdExecutedVersionRange key=");
                sb.append(strG4);
                sb.append("va value=");
                sb.append(json);
                sPUtils.logi(StringBuilderCache.release(sb));
                sPUtils.a.putString(strG4, json);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.mo.cmd", "per6ranli", "java/lang/Throwable", ProfileManager.VERSION);
                loge("inner persistenceRangeList failed!", th);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.i.co.mo.cmd", "per6ranli", "java/lang/Throwable", ProfileManager.VERSION);
            loge("persistenceRangeList failed!", th2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CmdExecutedVersionRangeManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 81));
    }

    public final synchronized void i3(Range range) {
        Intrinsics.checkNotNullParameter(range, "range");
        ((RangeList) this.a.getValue()).merge(range);
    }
}
