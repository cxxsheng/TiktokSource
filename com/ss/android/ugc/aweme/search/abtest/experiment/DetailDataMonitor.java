package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_detail_data_monitor")
/* loaded from: classes6.dex */
public final class DetailDataMonitor {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "search_detail_data_monitor", 31744, false)) {
            z = false;
        }
        LIZ = z;
    }

    @JvmStatic
    public static final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZ) {
            CrashlyticsWrapper.log(4, "DetailDataMonitor", msg);
        }
    }

    @JvmStatic
    public static final String LIZ(List<? extends Aweme> list) {
        List<? extends Aweme> listSubList;
        if (!LIZ) {
            return "notEnable";
        }
        if (list == null) {
            return "awemeListNull";
        }
        if (list.size() > 10) {
            listSubList = list.subList(0, 10);
        } else {
            listSubList = list;
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listSubList, "⎭", null, null, 0, null, AFLambdaS367S0000000_13.get$arr$(194), 30, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("size:");
        sb.append(list.size());
        sb.append(' ');
        sb.append(strJoinToString$default);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022 A[PHI: r1
      0x0022: PHI (r1v1 java.lang.String) = (r1v0 java.lang.String), (r1v4 java.lang.String) binds: [B:27:0x0059, B:13:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.DetailDataMonitor.LIZ
            if (r0 != 0) goto L7
            java.lang.String r0 = "notEnable"
            return r0
        L7:
            r5 = 0
            if (r6 == 0) goto L4a
            java.lang.String r0 = r6.getDesc()
            if (r0 == 0) goto L4f
            java.lang.String r1 = "\n"
            java.lang.String r2 = "␤"
            r3 = 0
            r4 = 4
            java.lang.String r1 = kotlin.text.StringsKt.replace$default(r0, r1, r2, r3, r4, r5)
            if (r1 == 0) goto L4d
            int r0 = r1.length()
            if (r0 <= 0) goto L4d
        L22:
            r0 = 20
            java.lang.String r2 = kotlin.text.StringsKt.take(r1, r0)
            if (r2 == 0) goto L4a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "aid:"
            r1.append(r0)
            if (r6 == 0) goto L39
            java.lang.String r5 = r6.getAid()
        L39:
            r1.append(r5)
            r0 = 32
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r0 != 0) goto L4c
        L4a:
            java.lang.String r0 = "awemeNull"
        L4c:
            return r0
        L4d:
            if (r6 == 0) goto L4a
        L4f:
            com.ss.android.ugc.aweme.profile.model.User r0 = r6.getAuthor()
            if (r0 == 0) goto L4a
            java.lang.String r1 = r0.getNickname()
            if (r1 == 0) goto L4a
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.abtest.experiment.DetailDataMonitor.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }
}
