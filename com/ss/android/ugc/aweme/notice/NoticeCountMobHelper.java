package com.ss.android.ugc.aweme.notice;

import X.C157A;
import X.C157B;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;

/* loaded from: classes37.dex */
public final class NoticeCountMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(C157B c157b) {
        String strRelease;
        StringBuilder sb = new StringBuilder("Get keep-alive message response\r\n");
        if (c157b != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("noticeGroup=");
            sb2.append(c157b.LJII());
            sb2.append(", noticeCount=");
            sb2.append(c157b.LJI());
            sb2.append(", msgId=");
            sb2.append(c157b.LJ());
            sb2.append(", strangerMessage=");
            sb2.append(c157b.LJIIJJI());
            sb2.append(", noticeType=");
            sb2.append(c157b.LJIIIIZZ());
            sb2.append(", authorId=");
            sb2.append(c157b.LIZ());
            sb2.append(", itemId=");
            sb2.append(c157b.LIZLLL());
            sb2.append(", groupId=");
            sb2.append(c157b.LIZJ());
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = null;
        }
        sb.append(strRelease);
        C157A.LIZIZ(sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0094 A[PHI: r19
      0x0094: PHI (r19v1 java.lang.String) = (r19v3 java.lang.String), (r19v4 java.lang.String) binds: [B:17:0x0025, B:15:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ca  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(com.ss.android.ugc.aweme.notice.api.bean.NoticeList r23) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notice.NoticeCountMobHelper.LIZIZ(com.ss.android.ugc.aweme.notice.api.bean.NoticeList):void");
    }
}
