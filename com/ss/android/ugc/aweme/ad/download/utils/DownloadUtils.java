package com.ss.android.ugc.aweme.ad.download.utils;

import X.InterfaceC19571411av;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.downloadad.api.AdWebViewDownloadManager;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.download.utils.DownloadUtils;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class DownloadUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static ITTDownloader LIZIZ() {
        ITTDownloader iTTDownloaderLJIIJ = AppDownloadServiceDelegate.LJIIL().LJIIJ();
        Intrinsics.checkNotNullExpressionValue(iTTDownloaderLJIIJ, "getAdDownloader(...)");
        return iTTDownloaderLJIIJ;
    }

    public static TTDownloader LIZLLL() {
        TTDownloader tTDownloader = AppDownloadServiceDelegate.LJIIL().getTTDownloader();
        Intrinsics.checkNotNullExpressionValue(tTDownloader, "getTTDownloader(...)");
        return tTDownloader;
    }

    public static AdWebViewDownloadManager LJ() {
        AdWebViewDownloadManager webViewDownloadManager = AppDownloadServiceDelegate.LJIIL().getWebViewDownloadManager();
        Intrinsics.checkNotNullExpressionValue(webViewDownloadManager, "getWebViewDownloadManager(...)");
        return webViewDownloadManager;
    }

    public static void LJFF(String str) {
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("douyin: ");
        sb.append(str);
        tTDownloaderLogger.logD(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final int LIZJ(InterfaceC19571411av adDownloadParams) {
        int iIntValue;
        Integer intOrNull;
        int iIntValue2;
        Object obj;
        String string;
        Integer intOrNull2;
        Intrinsics.checkNotNullParameter(adDownloadParams, "adDownloadParams");
        Bundle bundleLIZ = adDownloadParams.LIZ();
        if (bundleLIZ != null && (obj = bundleLIZ.get("call_scene")) != null && (string = obj.toString()) != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(string)) != null) {
            iIntValue = intOrNull2.intValue();
        } else {
            iIntValue = -1;
        }
        if (adDownloadParams.getBaseUrl().length() > 0) {
            Uri uri = Uri.parse(adDownloadParams.getBaseUrl());
            if (uri.isHierarchical()) {
                try {
                    String queryParameter = uri.getQueryParameter("call_scene");
                    if (queryParameter != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter)) != null && (iIntValue2 = intOrNull.intValue()) >= 0) {
                        iIntValue = iIntValue2;
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    return iIntValue;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.do.ut.DownloadUtils", "gcalsce", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        return iIntValue;
    }

    public static void LIZ(final Context context, final String str, final String str2, final String str3, final JSONObject jSONObject, final boolean z) {
        if (!(context instanceof Activity)) {
            return;
        }
        TimonMedia.withWritePermission((Activity) context, "bpea-crossplatform_web_download_request_storage", new TimonMediaCallback<Unit>() { // from class: X.11bP
            @Override // com.bytedance.timon.permission.storage.callback.TimonMediaCallback
            public final /* bridge */ /* synthetic */ void LIZ(int i, Unit unit, String str4) {
            }
        }, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.ad.download.utils.DownloadUtils$checkPermissionForWebViewDownload$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:66:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    Method dump skipped, instructions count: 293
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.download.utils.DownloadUtils$checkPermissionForWebViewDownload$2.invoke():java.lang.Object");
            }
        });
    }

    @Deprecated(message = "")
    public static AlertDialog LJI(final Context context, final String str, final String str2, final String str3, final JSONObject jSONObject, boolean z, final boolean z2) {
        if (context == null || StringUtils.isEmpty(str)) {
            return null;
        }
        if (z) {
            LIZ(context, str, str2, str3, jSONObject, z2);
            return null;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(str);
        builder.setMessage(R.string.__res_0x7f11307a);
        builder.setNegativeButton(R.string.__res_0x7f114fc0, (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(R.string.__res_0x7f114fc2, new DialogInterface.OnClickListener() { // from class: X.11bI
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DownloadUtils.LIZ(context, str, str2, str3, jSONObject, z2);
            }
        });
        return builder.show();
    }
}
