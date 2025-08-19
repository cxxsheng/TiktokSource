package com.ss.android.downloadlib.downloader;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.runtime.IAdDownloadCheckerProvider;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.DownloadInsideHelper;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.depend.IDownloadCompleteHandler;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ChannelOverrideHandler implements IDownloadCompleteHandler {
    public static final String TAG = ChannelOverrideHandler.class.getName();
    public boolean localCheck;

    private Pair<Long, String> getChannelPair(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return null;
        }
        Pair<Long, String> channelPairFromExtra = getChannelPairFromExtra(downloadInfo);
        if (channelPairFromExtra == null) {
            return getChannelPairFromUrl(downloadInfo);
        }
        return channelPairFromExtra;
    }

    public static Pair<Long, String> getChannelPairFromExtra(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(downloadInfo.getExtra());
            long jOptLong = jSONObject.optLong("override_offset", -1L);
            String strOptString = jSONObject.optString("override_value");
            if (jOptLong < 0 || TextUtils.isEmpty(strOptString)) {
                return null;
            }
            return new Pair<>(Long.valueOf(jOptLong), strOptString);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.dow.ChannelOverrideHandler", "gcha2pai2fex", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static Pair<Long, String> getChannelPairFromUrl(DownloadInfo downloadInfo) {
        String queryParameter;
        if (downloadInfo == null) {
            return null;
        }
        try {
            Uri uri = Uri.parse(downloadInfo.getUrl());
            String lastPathSegment = uri.getLastPathSegment();
            if (!TextUtils.isEmpty(downloadInfo.getRedirectPartialUrlResults())) {
                TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("302之后的下载链接为:");
                sb.append(downloadInfo.getRedirectPartialUrlResults());
                tTDownloaderLogger.innerLogD(str, "getChannelPairFromUrl", StringBuilderCache.release(sb));
                lastPathSegment = downloadInfo.getRedirectPartialUrlResults();
                queryParameter = ToolUtils.getQueryMap(lastPathSegment, "append");
            } else {
                queryParameter = uri.getQueryParameter("append");
            }
            String offsetString = DownloadInsideHelper.getOffsetString(lastPathSegment);
            if (TextUtils.isEmpty(offsetString) || TextUtils.isEmpty(queryParameter)) {
                return null;
            }
            return new Pair<>(Long.valueOf(Long.parseLong(offsetString)), queryParameter);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.dow.ChannelOverrideHandler", "gcha2pai2fur", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadCompleteHandler
    public boolean needHandle(DownloadInfo downloadInfo) {
        int i;
        IAdDownloadCheckerProvider iAdDownloadCheckerProvider;
        System.currentTimeMillis();
        if (downloadInfo == null) {
            return false;
        }
        NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
        this.localCheck = false;
        if (!DownloadSettingUtils.checkIfOverrideEnabled(nativeModelByInfo)) {
            if (DownloadSettingUtils.getSetting(nativeModelByInfo).optInt("enable_check_and_write_channel", 0) != 1 || (iAdDownloadCheckerProvider = (IAdDownloadCheckerProvider) DownloadAdRuntimeProvider.getInnerService(IAdDownloadCheckerProvider.class)) == null || !iAdDownloadCheckerProvider.packageChannelNeedHandleChecker(downloadInfo)) {
                return false;
            }
            this.localCheck = true;
        }
        Pair<Long, String> channelPair = getChannelPair(downloadInfo);
        ConcurrentHashMap<String, Object> tempCacheData = downloadInfo.getTempCacheData();
        if (channelPair == null) {
            i = 1;
        } else {
            i = 2;
        }
        tempCacheData.put("channel_pair", Integer.valueOf(i));
        if (channelPair == null) {
            return false;
        }
        return true;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:59:0x010f
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:131)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:57)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ss.android.socialbase.downloader.depend.IDownloadCompleteHandler
    public void handle(com.ss.android.socialbase.downloader.model.DownloadInfo r25) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.downloader.ChannelOverrideHandler.handle(com.ss.android.socialbase.downloader.model.DownloadInfo):void");
    }
}
