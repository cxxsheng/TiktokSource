package com.ss.android.downloadlib.addownload;

import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadPercentHelper {
    public static DownloadShortInfo handleDownloadShortInfoSize(DownloadShortInfo downloadShortInfo) {
        if (downloadShortInfo != null && enable((int) downloadShortInfo.id)) {
            downloadShortInfo.currentBytes = getCurrBytes((int) downloadShortInfo.id, downloadShortInfo.currentBytes, downloadShortInfo.totalBytes);
        }
        return downloadShortInfo;
    }

    public static boolean enable(int i) {
        NativeDownloadModel nativeModelByInfoId = ModelManager.getInstance().getNativeModelByInfoId(i);
        if (nativeModelByInfoId != null && DownloadInsideHelper.isGameUnionLive(nativeModelByInfoId.getModel())) {
            JSONObject adSettingJson = DownloadSettingUtils.getAdSettingJson();
            if (adSettingJson != null) {
                if (adSettingJson.optInt("pause_optimise_pretend_download_percent_switch", 0) == 1 && adSettingJson.optInt("pause_optimise_switch", 0) == 1) {
                    return true;
                }
                return false;
            }
            if (DownloadSettingUtils.getSetting(nativeModelByInfoId).optInt("pause_optimise_pretend_download_percent_switch", 0) == 1 && DownloadSettingUtils.getSetting(nativeModelByInfoId).optInt("pause_optimise_switch", 0) == 1) {
                return true;
            }
            return false;
        }
        if (DownloadSetting.obtain(i).optInt("pause_optimise_pretend_download_percent_switch", 0) == 1 && DownloadSetting.obtain(i).optInt("pause_optimise_switch", 0) == 1) {
            return true;
        }
        return false;
    }

    public static long getCurrBytes(int i, long j, long j2) {
        if (!enable(i)) {
            return j;
        }
        if (j <= 0) {
            return 0L;
        }
        if (j2 <= 0) {
            return j;
        }
        return (j2 * handlePercent(i, (int) ((j * 100) / j2), j2)) / 100;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d9 A[LOOP:0: B:54:0x00d7->B:55:0x00d9, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int handlePercent(int r9, int r10, long r11) {
        /*
            com.ss.android.downloadlib.addownload.model.ModelManager r0 = com.ss.android.downloadlib.addownload.model.ModelManager.getInstance()
            com.ss.android.downloadad.api.model.NativeDownloadModel r2 = r0.getNativeModelByInfoId(r9)
            r3 = 100
            r7 = 1
            r5 = 0
            r4 = r10
            if (r2 == 0) goto Lbf
            boolean r0 = com.ss.android.downloadlib.addownload.DownloadInsideHelper.checkProgressOptOpen(r2)
            if (r0 == 0) goto L24
            com.ss.android.download.api.config.DownloadProgressHandleFactory r0 = com.ss.android.downloadlib.addownload.GlobalInfo.getDownloadProgressHandleFactory()
            if (r0 == 0) goto L24
            com.ss.android.download.api.config.DownloadProgressHandleFactory r0 = com.ss.android.downloadlib.addownload.GlobalInfo.getDownloadProgressHandleFactory()
            int r0 = r0.handleProgress(r4, r11)
            return r0
        L24:
            if (r4 != 0) goto L44
            java.util.concurrent.atomic.AtomicBoolean r0 = r2.hasDoRandomClickStartPercent
            boolean r0 = r0.compareAndSet(r5, r7)
            if (r0 == 0) goto L44
            boolean r0 = com.ss.android.downloadlib.addownload.DownloadInsideHelper.checkEnableRandomClickStartPercent(r2, r11)
            if (r0 == 0) goto L44
            int r1 = com.ss.android.downloadlib.addownload.DownloadInsideHelper.getRandomClickStartPercentStrategy(r2)
            com.ss.android.downloadlib.utils.DownloadProgressOptHelper r0 = com.ss.android.downloadlib.utils.DownloadProgressOptHelper.getInstance()
            int r0 = r0.getRandomStartPercent(r1, r4)
            r2.setRandomClickStartPercent(r0)
            return r0
        L44:
            boolean r0 = com.ss.android.downloadlib.addownload.DownloadInsideHelper.checkDownloadPretendNewStrategyEnable(r2)
            if (r0 == 0) goto Laa
            int r0 = r2.getRandomClickStartPercent()
            if (r4 < r0) goto Laa
            if (r4 <= 0) goto Laa
            if (r4 >= r3) goto Laa
            int r0 = com.ss.android.downloadlib.addownload.DownloadInsideHelper.getDownloadPretendNewStrategy(r2)
            if (r0 <= 0) goto Lc3
            if (r0 == r7) goto L99
            r1 = 2
            if (r0 == r1) goto L88
            r1 = 3
            if (r0 == r1) goto L7a
            r3 = 4
            if (r0 != r3) goto L79
            int r6 = com.ss.android.downloadlib.addownload.DownloadInsideHelper.getDownloadPretendNewFirstHalfStrategy(r2)
            int r8 = com.ss.android.downloadlib.addownload.DownloadInsideHelper.getDownloadPretendNewStrategyFirstHalfRoundsValue(r2)
            int r7 = com.ss.android.downloadlib.addownload.DownloadInsideHelper.getDownloadPretendNewSecondHalfStrategy(r2)
            com.ss.android.downloadlib.utils.DownloadProgressOptHelper r2 = com.ss.android.downloadlib.utils.DownloadProgressOptHelper.getInstance()
            int r5 = r2.getOptProgress(r3, r4, r5, r6, r7, r8)
        L79:
            return r5
        L7a:
            com.ss.android.downloadlib.utils.DownloadProgressOptHelper r0 = com.ss.android.downloadlib.utils.DownloadProgressOptHelper.getInstance()
            r2 = r4
            r3 = r5
            r4 = r5
            r5 = r5
            r6 = r5
            int r5 = r0.getOptProgress(r1, r2, r3, r4, r5, r6)
            return r5
        L88:
            int r3 = com.ss.android.downloadlib.addownload.DownloadInsideHelper.getDownloadPretendNewStrategyRoundsValue(r2)
            com.ss.android.downloadlib.utils.DownloadProgressOptHelper r0 = com.ss.android.downloadlib.utils.DownloadProgressOptHelper.getInstance()
            r2 = r4
            r4 = r5
            r5 = r5
            r6 = r5
            int r5 = r0.getOptProgress(r1, r2, r3, r4, r5, r6)
            return r5
        L99:
            int r9 = com.ss.android.downloadlib.addownload.DownloadInsideHelper.getDownloadPretendNewStrategyRoundsValue(r2)
            com.ss.android.downloadlib.utils.DownloadProgressOptHelper r6 = com.ss.android.downloadlib.utils.DownloadProgressOptHelper.getInstance()
            r8 = r4
            r10 = r5
            r11 = r5
            r12 = r5
            int r5 = r6.getOptProgress(r7, r8, r9, r10, r11, r12)
            return r5
        Laa:
            int r0 = r2.getRandomClickStartPercent()
            if (r4 >= r0) goto Lb5
            int r0 = r2.getRandomClickStartPercent()
            return r0
        Lb5:
            com.ss.android.socialbase.downloader.setting.DownloadSetting r1 = com.ss.android.socialbase.downloader.setting.DownloadSetting.obtain(r9)
            java.lang.String r0 = "pause_optimise_pretend_download_percent_rounds"
            int r7 = r1.optInt(r0, r7)
        Lbf:
            if (r4 <= 0) goto Ld5
            if (r4 >= r3) goto Ld5
        Lc3:
            boolean r0 = enable(r9)
            if (r0 == 0) goto Ld5
            if (r2 == 0) goto Ld6
            com.ss.android.downloadad.api.download.AdDownloadModel r0 = r2.getModel()
            boolean r0 = com.ss.android.downloadlib.addownload.DownloadInsideHelper.isGameUnionLive(r0)
            if (r0 == 0) goto Ld6
        Ld5:
            return r4
        Ld6:
            double r2 = (double) r4
        Ld7:
            if (r5 >= r7) goto Le3
            double r2 = java.lang.Math.sqrt(r2)
            r0 = 4621819117588971520(0x4024000000000000, double:10.0)
            double r2 = r2 * r0
            int r5 = r5 + 1
            goto Ld7
        Le3:
            int r0 = (int) r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.addownload.DownloadPercentHelper.handlePercent(int, int, long):int");
    }
}
