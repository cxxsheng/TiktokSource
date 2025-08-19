package com.ss.android.ugc.aweme.notice.api.utils;

import X.AnonymousClass1561;
import X.C205079156k;
import Y.AComparatorS91S0000000_41;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.MultiNoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class NoticeLogger$ListLogger {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String str) {
        if (str == null) {
            str = "";
        }
        Lazy lazy = NoticeManager.LIZ;
        NoticeManager.LIZJ().logNoticeList(str);
    }

    @JvmStatic
    public static final void LIZJ(NoticeResponse noticeResponse) {
        String str;
        Integer numValueOf;
        Boolean boolValueOf;
        Integer numValueOf2;
        Long lValueOf;
        List<BaseNotice> list;
        if (noticeResponse == null) {
            str = "== null";
        } else {
            BaseResponse.ServerTimeExtra serverTimeExtra = noticeResponse.extra;
            if (serverTimeExtra == null || (str = serverTimeExtra.logid) == null) {
                str = "unknown";
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Get notice/list response\r\nresponse ");
        sb.append(str);
        sb.append(", items.size=");
        Long lValueOf2 = null;
        if (noticeResponse != null && (list = noticeResponse.items) != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", hasMore=");
        if (noticeResponse != null) {
            boolValueOf = Boolean.valueOf(noticeResponse.hasMore);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", total=");
        if (noticeResponse != null) {
            numValueOf2 = Integer.valueOf(noticeResponse.total);
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(", maxTime=");
        if (noticeResponse != null) {
            lValueOf = Long.valueOf(noticeResponse.maxTime);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", minTime=");
        if (noticeResponse != null) {
            lValueOf2 = Long.valueOf(noticeResponse.minTime);
        }
        sb.append(lValueOf2);
        LIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJFF(int i, String session) {
        Intrinsics.checkNotNullParameter(session, "session");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Delete notice session(");
        sb.append(i);
        sb.append(", ");
        sb.append(session);
        sb.append(") in IM list.");
        LIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJI(int i, boolean z) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Notice session(");
        sb.append(i);
        sb.append(") in IM list is");
        if (z) {
            str = " ";
        } else {
            str = " not ";
        }
        sb.append(str);
        sb.append("deleted.");
        LIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZLLL(List<? extends C205079156k> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Try to fetch notice/multi with fetchAll:");
        sb.append(z);
        sb.append(",list:");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS91S0000000_41(9)), ", ", "[", "]", 0, null, AFLambdaS399S0000000_41.get$arr$(58), 24, null));
        LIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJ(MultiNoticeResponse multiNoticeResponse, String str) {
        String str2;
        List<AnonymousClass1561> listLJJLIIIJLJLI;
        String strJoinToString$default;
        String str3;
        if (multiNoticeResponse == null) {
            str2 = "== null";
            listLJJLIIIJLJLI = null;
        } else {
            BaseResponse.ServerTimeExtra serverTimeExtra = multiNoticeResponse.extra;
            if (serverTimeExtra == null || (str2 = serverTimeExtra.logid) == null) {
                str2 = "unknown";
            }
            listLJJLIIIJLJLI = multiNoticeResponse.LJJLIIIJLJLI();
            if (listLJJLIIIJLJLI != null && !listLJJLIIIJLJLI.isEmpty()) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listLJJLIIIJLJLI, "; ", "{", "}", 0, null, AFLambdaS399S0000000_41.get$arr$(59), 24, null);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("source = ");
            sb.append(str);
            sb.append(" Get notice/multi response\r\nresponse ");
            sb.append(str2);
            sb.append("\r\nitems ");
            sb.append(strJoinToString$default);
            LIZ(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("is empty, ");
        if (listLJJLIIIJLJLI == null) {
            str3 = "null";
        } else {
            str3 = "empty";
        }
        sb2.append(str3);
        sb2.append(" items, ");
        sb2.append(multiNoticeResponse);
        strJoinToString$default = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("source = ");
        sb3.append(str);
        sb3.append(" Get notice/multi response\r\nresponse ");
        sb3.append(str2);
        sb3.append("\r\nitems ");
        sb3.append(strJoinToString$default);
        LIZ(StringBuilderCache.release(sb3));
    }

    @JvmStatic
    public static final void LIZIZ(long j, long j2, int i, int i2, Integer num, int i3, int i4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Try to fetch notice/list with [maxTime=");
        sb.append(j);
        sb.append(", minTime=");
        sb.append(j2);
        sb.append(", count=");
        sb.append(i);
        sb.append(", noticeType=");
        sb.append(i2);
        sb.append(", topGroup=");
        sb.append(num);
        sb.append(", markRead=");
        sb.append(1);
        sb.append(", addressBookAccess=");
        sb.append(i3);
        sb.append(", gpsAccess=");
        sb.append(i4);
        sb.append(']');
        LIZ(StringBuilderCache.release(sb));
    }
}
