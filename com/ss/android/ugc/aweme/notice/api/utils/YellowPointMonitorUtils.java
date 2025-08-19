package com.ss.android.ugc.aweme.notice.api.utils;

import X.C11I1;
import androidx.collection.RenamedLruCache;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

/* loaded from: classes37.dex */
public final class YellowPointMonitorUtils {
    public static final RenamedLruCache<Integer, List<Integer>> LIZ = new RenamedLruCache<>(5);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(779));
    public static final C11I1 LIZJ = new C11I1();

    public static boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    @JvmStatic
    public static final void LIZLLL(NoticeList noticeList, int i) {
        List<NoticeCount> items;
        if (!LIZ() || (items = noticeList.getItems()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            NoticeCount noticeCount = (NoticeCount) obj;
            if (noticeCount.getShowType() != 0 && noticeCount.getCount() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((NoticeCount) it.next()).getGroup()));
        }
        LIZ.put(Integer.valueOf(i), arrayList2);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(X.AnonymousClass1575 r6, java.lang.String r7, java.lang.Throwable r8) throws org.json.JSONException {
        /*
            java.lang.String r0 = "monitorBuilder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            if (r8 == 0) goto L47
            boolean r0 = r8 instanceof com.bytedance.retrofit2.HttpException
            if (r0 == 0) goto L23
            r0 = r8
            com.bytedance.retrofit2.HttpException r0 = (com.bytedance.retrofit2.HttpException) r0
            int r5 = r0.code()
        L17:
            r4 = 0
            if (r8 == 0) goto L4a
            java.lang.Class r0 = r8.getClass()
            java.lang.String r3 = r0.getSimpleName()
            goto L4b
        L23:
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            if (r0 == 0) goto L2f
            r0 = r8
            com.ss.android.ugc.aweme.base.api.exceptions.ApiException r0 = (com.ss.android.ugc.aweme.base.api.exceptions.ApiException) r0
            int r5 = r0.getErrorCode()
            goto L17
        L2f:
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.base.api.exceptions.local.JSONParseException
            if (r0 == 0) goto L3b
            r0 = r8
            com.ss.android.ugc.aweme.base.api.exceptions.ApiException r0 = (com.ss.android.ugc.aweme.base.api.exceptions.ApiException) r0
            int r5 = r0.getErrorCode()
            goto L17
        L3b:
            boolean r0 = r8 instanceof com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException
            if (r0 == 0) goto L47
            r0 = r8
            com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException r0 = (com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException) r0
            int r5 = r0.getStatusCode()
            goto L17
        L47:
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L17
        L4a:
            r3 = r4
        L4b:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L73
            r2.<init>()     // Catch: java.lang.Exception -> L73
            java.lang.String r1 = "group"
            java.lang.String r0 = r6.LIZ     // Catch: java.lang.Exception -> L73
            r2.put(r1, r0)     // Catch: java.lang.Exception -> L73
            java.lang.String r1 = "request_id"
            java.lang.String r0 = r6.LIZIZ     // Catch: java.lang.Exception -> L73
            r2.put(r1, r0)     // Catch: java.lang.Exception -> L73
            java.lang.String r1 = "type"
            java.lang.String r0 = r6.LIZJ     // Catch: java.lang.Exception -> L73
            r2.put(r1, r0)     // Catch: java.lang.Exception -> L73
            java.lang.String r0 = "exceptionType"
            r2.put(r0, r3)     // Catch: java.lang.Exception -> L73
            java.lang.String r0 = "code"
            r2.put(r0, r5)     // Catch: java.lang.Exception -> L73
            com.bytedance.apm.ApmAgent.monitorEvent(r7, r2, r4, r4)     // Catch: java.lang.Exception -> L73
            return
        L73:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.not.api.ut.yel"
            java.lang.String r2 = "lmo"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.catchException(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notice.api.utils.YellowPointMonitorUtils.LIZIZ(X.1575, java.lang.String, java.lang.Throwable):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0057  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse r4, int r5, java.util.concurrent.ExecutionException r6) {
        /*
            boolean r0 = LIZ()
            if (r0 != 0) goto L7
            return
        L7:
            X.11I1 r3 = com.ss.android.ugc.aweme.notice.api.utils.YellowPointMonitorUtils.LIZJ
            java.lang.String r2 = ""
            if (r4 == 0) goto L1a
            r3.getClass()
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r4.logPbBean
            if (r0 == 0) goto L1a
            java.lang.String r1 = r0.getImprId()
            if (r1 != 0) goto L1b
        L1a:
            r1 = r2
        L1b:
            java.util.Map<java.lang.Integer, java.lang.Integer> r2 = r3.LIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            java.util.LinkedHashMap r2 = (java.util.LinkedHashMap) r2
            java.lang.Object r0 = r2.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            r3 = 0
            if (r0 == 0) goto L99
            int r2 = r0.intValue()
        L30:
            if (r4 == 0) goto L3c
            java.util.List r0 = r4.getItems()
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 == 0) goto L57
        L3c:
            if (r2 <= 0) goto L4f
            java.lang.String r4 = "count_unread_list_empty"
        L40:
            java.lang.String r3 = "notice_list_abnormal_monitor_user_feel"
        L42:
            X.1575 r2 = new X.1575
            java.lang.String r0 = java.lang.String.valueOf(r5)
            r2.<init>(r0, r1, r4)
            LIZIZ(r2, r3, r6)
        L4e:
            return
        L4f:
            if (r4 != 0) goto L57
            r0 = -1
            if (r5 != r0) goto L4e
            java.lang.String r4 = "network_error"
            goto L40
        L57:
            java.util.List r0 = r4.getItems()
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 != 0) goto L77
            java.util.List r0 = r4.getItems()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r0.get(r3)
            com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r0 = (com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice) r0
            boolean r0 = r0.hasRead
            if (r0 == 0) goto L77
            if (r2 <= 0) goto L77
            java.lang.String r4 = "count_unread_list_read"
            goto L40
        L77:
            if (r2 != 0) goto L4e
            java.util.List r0 = r4.getItems()
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 != 0) goto L4e
            java.util.List r0 = r4.getItems()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r0.get(r3)
            com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r0 = (com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice) r0
            boolean r0 = r0.hasRead
            if (r0 != 0) goto L4e
            java.lang.String r4 = "count_read_list_unread"
            java.lang.String r3 = "notice_list_abnormal_monitor_user_unfeel"
            goto L42
        L99:
            r2 = 0
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notice.api.utils.YellowPointMonitorUtils.LIZJ(com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse, int, java.util.concurrent.ExecutionException):void");
    }
}
