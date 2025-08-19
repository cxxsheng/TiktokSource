package com.bytedance.user.engagement.hw.search.donate.service.impl;

import X.C440780HAb;
import X.C463080Hz5;
import X.C463490Hzk;
import Y.ARunnableS38S1000000_10;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class SearchIndexDataRequestServiceImpl {
    public static final SearchIndexDataRequestServiceImpl LIZ = new SearchIndexDataRequestServiceImpl();
    public static int LIZIZ;
    public static int LIZJ;
    public static long LIZLLL;
    public static long LJ;

    public static void LIZ(long j, String str, String str2) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onRequestFailed]reason:");
        sb.append(str);
        sb.append(" retryInterval:");
        sb.append(j);
        C463080Hz5.LIZIZ("SearchIndexDataRequestServiceImpl", StringBuilderCache.release(sb));
        C463490Hzk.a.onRequestHwSearchDonationEvent(false, str, str2, null);
        if (j > 0) {
            C440780HAb.LIZIZ().LIZJ(new ARunnableS38S1000000_10(str2, 3), j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e0 A[Catch: all -> 0x032a, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x002c, B:8:0x003c, B:10:0x0042, B:11:0x0046, B:13:0x0055, B:15:0x0064, B:18:0x00a4, B:20:0x00bf, B:21:0x00c1, B:23:0x00d7, B:26:0x00e4, B:32:0x0129, B:34:0x012f, B:38:0x0144, B:41:0x0173, B:42:0x01aa, B:44:0x01d0, B:46:0x01dd, B:47:0x01e3, B:49:0x01e9, B:53:0x0228, B:55:0x0274, B:58:0x02a1, B:62:0x02d9, B:66:0x02fe, B:25:0x00e0, B:52:0x0215, B:37:0x013f, B:27:0x00f0, B:29:0x00ff, B:30:0x010b, B:31:0x0126), top: B:76:0x0001, inners: #0, #1, #3 }] */
    /* JADX WARN: Type inference failed for: r0v46, types: [T, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZIZ(boolean r23, X.C463520Hzn r24, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 813
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.user.engagement.hw.search.donate.service.impl.SearchIndexDataRequestServiceImpl.LIZIZ(boolean, X.0Hzn, java.lang.String):void");
    }
}
