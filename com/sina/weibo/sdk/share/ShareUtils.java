package com.sina.weibo.sdk.share;

import android.database.Cursor;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* loaded from: classes3.dex */
public final class ShareUtils {
    /* renamed from: com_sina_weibo_sdk_share_ShareUtils_-1526861593_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m751x23a81b82(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1526861593);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ad A[Catch: Exception -> 0x0133, all -> 0x014e, TryCatch #12 {Exception -> 0x0133, all -> 0x014e, blocks: (B:3:0x0003, B:6:0x0013, B:30:0x00a7, B:32:0x00ad, B:36:0x00c4, B:37:0x00cb, B:29:0x00a4, B:23:0x0098, B:24:0x009b, B:27:0x009f), top: B:87:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0108 A[Catch: all -> 0x012d, Exception -> 0x0130, TryCatch #13 {Exception -> 0x0130, all -> 0x012d, blocks: (B:38:0x00e4, B:40:0x0108, B:41:0x010b), top: B:85:0x00e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011b A[Catch: Exception -> 0x012b, all -> 0x014b, LOOP:0: B:43:0x0114->B:45:0x011b, LOOP_END, TryCatch #1 {Exception -> 0x012b, blocks: (B:42:0x0112, B:43:0x0114, B:45:0x011b, B:46:0x0120), top: B:76:0x0112 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0157 A[Catch: Exception -> 0x015a, TRY_LEAVE, TryCatch #12 {Exception -> 0x015a, blocks: (B:68:0x0152, B:70:0x0157), top: B:83:0x0152 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0152 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0120 A[EDGE_INSN: B:91:0x0120->B:46:0x0120 BREAK  A[LOOP:0: B:43:0x0114->B:45:0x011b], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String copyFileToWeiboTem(android.content.Context r10, android.net.Uri r11, int r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sina.weibo.sdk.share.ShareUtils.copyFileToWeiboTem(android.content.Context, android.net.Uri, int):java.lang.String");
    }
}
