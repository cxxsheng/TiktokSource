package com.bytedance.ies.ugc.aweme.interest.utils;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;

/* loaded from: classes6.dex */
public final class ImageDownloadUtil {
    public static final ImageDownloadUtil LIZ = new ImageDownloadUtil();
    public static String LIZIZ = "";
    public static String LIZJ = "";
    public static final String LIZLLL;
    public static final String LJ;

    public static int LIZ(Cursor cursor) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex("_id");
        }
        Object[] objArr = {"_id"};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex("_id");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(312284363);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex("_id");
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Environment.DIRECTORY_PICTURES);
        sb.append('/');
        sb.append(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.app_name));
        sb.append('/');
        LIZLLL = StringBuilderCache.release(sb);
        LJ = "interest_images";
    }

    public static Uri LIZLLL(Context context, File file) throws Throwable {
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_id"}, "_data=? ", new String[]{file.getAbsolutePath()}, null);
        Throwable th = null;
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
            try {
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                    Uri uriWithAppendedPath = Uri.withAppendedPath(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, String.valueOf(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(LIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query))));
                    CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                    return uriWithAppendedPath;
                }
                if (!file.exists()) {
                    CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                    return null;
                }
                CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.int27.ut.ImageDownloadUtil", "getImageContentUri", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th2;
                        CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, th);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
        return null;
    }

    public static Object LIZIZ(FragmentActivity fragmentActivity, List list, Continuation continuation) {
        return CoroutinesUtilsKt.LIZJ(continuation, new ImageDownloadUtil$downloadImagesSequentially$2(list, fragmentActivity, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(android.content.Context r6, java.lang.String r7, kotlin.coroutines.Continuation<? super kotlin.Result<? extends android.net.Uri>> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.bytedance.ies.ugc.aweme.interest.utils.ImageDownloadUtil$downloadSingleImage$1
            if (r0 == 0) goto L3b
            r4 = r8
            com.bytedance.ies.ugc.aweme.interest.utils.ImageDownloadUtil$downloadSingleImage$1 r4 = (com.bytedance.ies.ugc.aweme.interest.utils.ImageDownloadUtil$downloadSingleImage$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3b
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L29
            if (r0 != r2) goto L41
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.Result r1 = (kotlin.Result) r1
            java.lang.Object r0 = r1.m1875unboximpl()
        L28:
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.jvm.internal.ALambdaS152S1100000_27 r1 = new kotlin.jvm.internal.ALambdaS152S1100000_27
            r0 = 0
            r1.<init>(r6, r7, r0)
            r4.label = r2
            java.lang.Object r0 = com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt.LJIILJJIL(r4, r1)
            if (r0 != r3) goto L28
            return r3
        L3b:
            com.bytedance.ies.ugc.aweme.interest.utils.ImageDownloadUtil$downloadSingleImage$1 r4 = new com.bytedance.ies.ugc.aweme.interest.utils.ImageDownloadUtil$downloadSingleImage$1
            r4.<init>(r5, r8)
            goto L12
        L41:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.interest.utils.ImageDownloadUtil.LIZJ(android.content.Context, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
