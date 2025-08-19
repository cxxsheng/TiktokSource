package com.ss.android.ugc.aweme.im.incentive_chat.impl.task;

import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IMIncentiveMangoControlSettings;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes47.dex */
public final class IncentiveTaskHelper {
    public static final IncentiveTaskHelper LIZ = new IncentiveTaskHelper();
    public static final List<String> LIZIZ = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:123:0x013d, B:27:0x0145], limit reached: 126 */
    /* JADX WARN: Path cross not found for [B:41:0x019d, B:84:0x024c], limit reached: 126 */
    /* JADX WARN: Path cross not found for [B:84:0x024c, B:41:0x019d], limit reached: 126 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00e8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x011a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0148 A[Catch: Exception -> 0x015a, TRY_LEAVE, TryCatch #2 {Exception -> 0x015a, blocks: (B:24:0x013d, B:29:0x0148), top: B:123:0x013d }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02ee A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0331  */
    /* JADX WARN: Type inference failed for: r1v30, types: [X.021I] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x02ec -> B:12:0x004e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r28, java.lang.String r29, java.lang.String r30, kotlin.coroutines.Continuation<? super java.lang.String> r31) {
        /*
            Method dump skipped, instructions count: 935
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.task.IncentiveTaskHelper.LIZ(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LIZIZ(String str, String str2, String str3, String str4, String str5) {
        if (IMIncentiveMangoControlSettings.LIZ.LIZLLL() && str.length() != 0 && str2.length() != 0 && str3.length() != 0 && str4.length() != 0) {
            IMGrowthAsyncExtKt.LIZJ(null, new IncentiveTaskHelper$requestTaskFinishAsync$1(str3, str, str2, str5, null), 3);
        }
    }
}
