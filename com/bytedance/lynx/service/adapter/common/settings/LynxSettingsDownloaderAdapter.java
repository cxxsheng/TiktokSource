package com.bytedance.lynx.service.adapter.common.settings;

import X.C0HGQ;
import X.C1566820qlZ;
import X.InterfaceC1566790qlW;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.service.adapter.common.settings.LynxSettingsDownloaderAdapter;
import com.bytedance.lynx.service.model.LynxServiceConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Unit;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes26.dex */
public final class LynxSettingsDownloaderAdapter implements InterfaceC1566790qlW {
    public static final LynxSettingsDownloaderAdapter INSTANCE = new LynxSettingsDownloaderAdapter();
    public static final Gson gson = new Gson();
    public static LynxServiceConfig lynxServiceConfig;

    public enum ErrorCode {
        NOT_INIT(-1),
        CANCELED(-2),
        UNKNOWN(-3),
        EMPTY_FILE(-4),
        INVALID_DATA(-5),
        EMPTY_URL(-6);

        public final int value;

        public final int getValue() {
            return this.value;
        }

        ErrorCode(int i) {
            this.value = i;
        }
    }

    private final boolean isInitial() {
        if (lynxServiceConfig != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1566790qlW
    public boolean enabled() {
        if (!isInitial()) {
            LLog.e("LynxSettingsDownloaderAdapter", "Please init before call enabled.");
            return false;
        }
        LynxServiceConfig lynxServiceConfig2 = lynxServiceConfig;
        if (lynxServiceConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxServiceConfig");
            lynxServiceConfig2 = null;
        }
        if (lynxServiceConfig2.LJIIJJI.length() <= 0) {
            return false;
        }
        return true;
    }

    private final String getSettingsUrl() {
        boolean z;
        LynxServiceConfig lynxServiceConfig2 = lynxServiceConfig;
        LynxServiceConfig lynxServiceConfig3 = null;
        if (lynxServiceConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxServiceConfig");
            lynxServiceConfig2 = null;
        }
        String str = lynxServiceConfig2.LJIIJJI;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "";
        }
        LynxServiceConfig lynxServiceConfig4 = lynxServiceConfig;
        if (lynxServiceConfig4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxServiceConfig");
            lynxServiceConfig4 = null;
        }
        String strEncodeUrlParam = encodeUrlParam(lynxServiceConfig4.LIZLLL);
        String strEncodeUrlParam2 = encodeUrlParam(LynxEnv.inst().getLynxVersion());
        LynxServiceConfig lynxServiceConfig5 = lynxServiceConfig;
        if (lynxServiceConfig5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxServiceConfig");
            lynxServiceConfig5 = null;
        }
        String strEncodeUrlParam3 = encodeUrlParam(lynxServiceConfig5.LJ);
        LynxServiceConfig lynxServiceConfig6 = lynxServiceConfig;
        if (lynxServiceConfig6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxServiceConfig");
            lynxServiceConfig6 = null;
        }
        String strEncodeUrlParam4 = encodeUrlParam(lynxServiceConfig6.LJI);
        LynxServiceConfig lynxServiceConfig7 = lynxServiceConfig;
        if (lynxServiceConfig7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxServiceConfig");
        } else {
            lynxServiceConfig3 = lynxServiceConfig7;
        }
        String strEncodeUrlParam5 = encodeUrlParam(lynxServiceConfig3.LJIIIIZZ);
        C1566820qlZ c1566820qlZLIZJ = C1566820qlZ.LIZJ();
        c1566820qlZLIZJ.getClass();
        long j = 0;
        try {
            j = c1566820qlZLIZJ.LIZ.getLong("settings_time", 0L);
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.se.set1.LynxSettingsManager", "getSettingsTime", "java/lang/ClassCastException", ProfileManager.VERSION);
            LLog.e("LynxSettingsManager", "Lynx load local cached settings time exception " + e);
        }
        String str2 = str + "?caller_name=lynx&os_type=android&aid=" + strEncodeUrlParam + "&sdk_version=" + strEncodeUrlParam2 + "&app_version=" + strEncodeUrlParam3 + "&device_id=" + strEncodeUrlParam4 + "&channel=" + strEncodeUrlParam5 + "&settings_time=" + encodeUrlParam(String.valueOf(j));
        Intrinsics.checkNotNullExpressionValue(str2, "urlBuilder.toString()");
        return str2;
    }

    @Override // X.InterfaceC1566790qlW
    public void initLynxSettingsDownloaderAdapter(LynxServiceConfig lynxServiceConfig2) {
        Intrinsics.checkNotNullParameter(lynxServiceConfig2, "lynxServiceConfig");
        lynxServiceConfig = lynxServiceConfig2;
    }

    private final String encodeUrlParam(String str) {
        boolean z;
        if (str != null) {
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                try {
                    return URLEncoder.encode(str, "UTF-8");
                } catch (UnsupportedEncodingException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ly.se.ada.com.set1.LynxSettingsDownloaderAdapter", "encodeUrlParam", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("encoding url params error: ");
                    sb.append(e);
                    LLog.e("LynxSettingsDownloaderAdapter", StringBuilderCache.release(sb));
                    return StringsKt__StringsJVMKt.replace$default(str, " ", "%20", false, 4, (Object) null);
                }
            }
            return "";
        }
        return "";
    }

    @Override // X.InterfaceC1566790qlW
    public void fetchSettings(final Function6<? super Boolean, ? super String, ? super Integer, ? super String, ? super String, ? super Long, Unit> callback) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!isInitial()) {
            LLog.e("LynxSettingsDownloaderAdapter", "Please init before call fetchSettings.");
            callback.invoke(Boolean.FALSE, null, Integer.valueOf(ErrorCode.NOT_INIT.getValue()), "Please init before call fetchSettings.", null, 0L);
            return;
        }
        final String settingsUrl = getSettingsUrl();
        if (settingsUrl.length() == 0) {
            LLog.e("LynxSettingsDownloaderAdapter", "Empty settings url");
            callback.invoke(Boolean.FALSE, null, Integer.valueOf(ErrorCode.EMPTY_URL.getValue()), "Empty settings url.", null, 0L);
            return;
        }
        LynxServiceConfig lynxServiceConfig2 = null;
        try {
            if (settingsUrl.length() > 0) {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                Charset charsetForName = Charset.forName("UTF-8");
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(charsetName)");
                byte[] bytes = settingsUrl.getBytes(charsetForName);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                messageDigest.update(bytes);
                String strLIZ = C0HGQ.LIZ(messageDigest.digest());
                if (strLIZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    LynxServiceConfig lynxServiceConfig3 = lynxServiceConfig;
                    if (lynxServiceConfig3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lynxServiceConfig");
                        lynxServiceConfig3 = null;
                    }
                    sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(lynxServiceConfig3.LIZ).getAbsolutePath());
                    sb.append(File.separator);
                    sb.append("lynx_settings_downloader");
                    String strRelease = StringBuilderCache.release(sb);
                    final File file = new File(strRelease, strLIZ);
                    AbsDownloadListener absDownloadListener = new AbsDownloadListener() { // from class: X.0qQF
                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onCanceled(DownloadInfo downloadInfo) {
                            super.onCanceled(downloadInfo);
                            callback.invoke(Boolean.FALSE, settingsUrl, Integer.valueOf(LynxSettingsDownloaderAdapter.ErrorCode.CANCELED.getValue()), "Request be canceled", null, 0L);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:26:0x00a8 A[Catch: all -> 0x00b1, TRY_LEAVE, TryCatch #0 {all -> 0x00b1, blocks: (B:14:0x004e, B:16:0x0069, B:18:0x0075, B:20:0x0081, B:22:0x0087, B:24:0x0094, B:25:0x009f, B:26:0x00a8), top: B:46:0x004e }] */
                        /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Throwable] */
                        /* JADX WARN: Type inference failed for: r1v3 */
                        /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Throwable] */
                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onSuccessed(com.ss.android.socialbase.downloader.model.DownloadInfo r17) {
                            /*
                                Method dump skipped, instructions count: 310
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1553600qQF.onSuccessed(com.ss.android.socialbase.downloader.model.DownloadInfo):void");
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                            String string;
                            int value;
                            String string2;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Download failed: ");
                            String str = "Unknown error.";
                            if (baseException == null || (string = baseException.toString()) == null) {
                                string = "Unknown error.";
                            }
                            sb2.append(string);
                            LLog.e("LynxSettingsDownloaderAdapter", StringBuilderCache.release(sb2));
                            super.onFailed(downloadInfo, baseException);
                            Function6<Boolean, String, Integer, String, String, Long, Unit> function6 = callback;
                            Boolean bool = Boolean.FALSE;
                            String str2 = settingsUrl;
                            if (baseException != null) {
                                value = baseException.getErrorCode();
                            } else {
                                value = LynxSettingsDownloaderAdapter.ErrorCode.UNKNOWN.getValue();
                            }
                            Integer numValueOf = Integer.valueOf(value);
                            if (baseException != null && (string2 = baseException.toString()) != null) {
                                str = string2;
                            }
                            function6.invoke(bool, str2, numValueOf, str, null, 0L);
                        }
                    };
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Start fetch settings with url: ");
                    sb2.append(settingsUrl);
                    LLog.i("LynxSettingsDownloaderAdapter", StringBuilderCache.release(sb2));
                    LynxServiceConfig lynxServiceConfig4 = lynxServiceConfig;
                    if (lynxServiceConfig4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lynxServiceConfig");
                    } else {
                        lynxServiceConfig2 = lynxServiceConfig4;
                    }
                    DownloadTask downloadTaskWith = BaseDownloader.with(lynxServiceConfig2.LIZ);
                    downloadTaskWith.url(settingsUrl);
                    downloadTaskWith.name(strLIZ);
                    downloadTaskWith.savePath(strRelease);
                    downloadTaskWith.addListenerToSameTask(true);
                    downloadTaskWith.deleteCacheIfCheckFailed(true);
                    downloadTaskWith.retryCount(2);
                    downloadTaskWith.autoSetHashCodeForSameTask(true);
                    downloadTaskWith.ttnetProtectTimeout(20000L);
                    downloadTaskWith.subThreadListener(absDownloadListener);
                    downloadTaskWith.download();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.se.ada.com.ut.dig", "mdhex", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
