package com.bytedance.im.core.model;

import com.bytedance.im.core.exp.IMSdkCmdV2ArchOpAB;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CmdMsgChainV2ReceivedVersionRangeManager extends BaseInboxTypeRangeManager {
    @Override // com.bytedance.im.core.model.BaseInboxTypeRangeManager
    public final String k3() {
        return "CmdMsgChainV2ReceivedVersionRangeManager";
    }

    public final String s3() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cmd_message_chain_v2_receive_range_");
        IMSdkCmdV2ArchOpAB iMSdkCmdV2ArchOpAB = IMSdkCmdV2ArchOpAB.LIZ;
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkCmdV2ArchOpAB.getClass();
        sb.append(IMSdkCmdV2ArchOpAB.LIZIZ(iMSdkContext).LIZ());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CmdMsgChainV2ReceivedVersionRangeManager(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.im.core.model.BaseInboxTypeRangeManager
    public final String i3(int i) {
        Object objQ3 = getSPUtils().Q3(i, "", s3());
        Intrinsics.checkNotNullExpressionValue(objQ3, "getValueWithInbox(...)");
        return (String) objQ3;
    }

    public final synchronized void p3(int i) {
        if (!IMSdkCmdV2ArchOpAB.LIZ(this.imSdkContext)) {
            return;
        }
        j3(i).ranges.clear();
        n3(i);
    }

    public final long t3(int i) {
        RangeList rangeListJ3 = j3(i);
        if (rangeListJ3.isRangeListNullOrEmpty()) {
            return 0L;
        }
        Range maxRange = rangeListJ3.getMaxRange();
        Range minRange = rangeListJ3.getMinRange();
        if (maxRange == null || minRange == null) {
            return 0L;
        }
        return (maxRange.end - minRange.start) + 1;
    }

    public final synchronized CheckCmdReceivedCompleteInfo q3(int i) {
        boolean z;
        if (!IMSdkCmdV2ArchOpAB.LIZ(this.imSdkContext)) {
            return new CheckCmdReceivedCompleteInfo(true, 0L, 0L, CollectionsKt__CollectionsKt.emptyList());
        }
        List<Range> list = j3(i).ranges;
        if (!list.isEmpty() && list.size() != 1) {
            z = false;
        } else {
            z = true;
        }
        long jT3 = t3(i);
        long jT32 = t3(i);
        RangeList rangeListJ3 = j3(i);
        long length = 0;
        if (!rangeListJ3.isRangeListNullOrEmpty()) {
            List<Range> ranges = rangeListJ3.ranges;
            Intrinsics.checkNotNullExpressionValue(ranges, "ranges");
            Iterator<T> it = ranges.iterator();
            while (it.hasNext()) {
                length += ((Range) it.next()).length();
            }
        }
        return new CheckCmdReceivedCompleteInfo(z, jT3, jT32 - length, r3(i));
    }

    public final List<Range> r3(int i) {
        RangeList rangeListJ3 = j3(i);
        if (!rangeListJ3.isRangeListNullOrEmpty()) {
            List<Range> list = j3(i).ranges;
            int i2 = 0;
            if (!list.isEmpty() && list.size() != 1) {
                ArrayList arrayList = new ArrayList();
                int size = rangeListJ3.ranges.size() - 2;
                if (size < 0) {
                    return arrayList;
                }
                while (true) {
                    int i3 = i2 + 1;
                    arrayList.add(new Range(rangeListJ3.ranges.get(i2).end + 1, rangeListJ3.ranges.get(i3).start - 1));
                    if (i2 != size) {
                        i2 = i3;
                    } else {
                        return arrayList;
                    }
                }
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.im.core.model.BaseInboxTypeRangeManager
    public final void o3(int i, String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        getSPUtils().X4(i, jsonString, s3());
    }

    public final synchronized void u3(int i, MessageBody messageBody) {
        Intrinsics.checkNotNullParameter(messageBody, "messageBody");
        if (!IMSdkCmdV2ArchOpAB.LIZ(this.imSdkContext)) {
            return;
        }
        Long l = messageBody.cmd_message_chain_v2_index;
        if (l != null) {
            long jLongValue = l.longValue();
            m3(i, new Range(jLongValue, jLongValue));
            n3(i);
        }
    }
}
