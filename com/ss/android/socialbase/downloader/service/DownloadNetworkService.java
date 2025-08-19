package com.ss.android.socialbase.downloader.service;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.ss.android.socialbase.downloader.network.IDownloadHttpService;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadNetworkService implements IDownloadNetworkService {
    private boolean enableTTNetIpRequest(DownloadInfo downloadInfo) {
        JSONObject jSONObjectOptJSONObject;
        if (downloadInfo == null || (jSONObjectOptJSONObject = DownloadSetting.obtain(downloadInfo.getId()).optJSONObject("segment_config")) == null || jSONObjectOptJSONObject.optInt("enable_ttnet_ip_request", 0) <= 0) {
            return false;
        }
        return true;
    }

    private IDownloadHttpService getHttpServiceInternal(int i) {
        if (2 == i) {
            IDownloadHttpService httpService = DownloadComponentManager.getHttpService();
            if (httpService == null) {
                return DownloadComponentManager.getDefaultHttpService();
            }
            return httpService;
        }
        if (i == 1) {
            return DownloadComponentManager.getHttpService();
        }
        return DownloadComponentManager.getDefaultHttpService();
    }

    private int[] getDownloadNetLibs(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        return new int[]{1, 0};
                    }
                    return new int[]{2};
                }
                return new int[]{0, 1};
            }
            return new int[]{1};
        }
        return new int[]{0};
    }

    @Override // com.ss.android.socialbase.downloader.service.IDownloadNetworkService
    public IDownloadHttpConnection downloadWithConnection(boolean z, int i, String str, List<HttpHeader> list) {
        return downloadWithConnection(z, i, str, null, list, 0, false, null);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:27:0x0051
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:131)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:57)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    private com.ss.android.socialbase.downloader.network.IDownloadHttpConnection downloadWithConnectionImpl(int r17, java.lang.String r18, java.lang.String r19, java.util.List<com.ss.android.socialbase.downloader.model.HttpHeader> r20, int r21, boolean r22, com.ss.android.socialbase.downloader.model.DownloadInfo r23) {
        /*
            r16 = this;
            r13 = r21
            r0 = r16
            com.ss.android.socialbase.downloader.network.IDownloadHttpService r0 = r0.getHttpServiceInternal(r13)
            if (r0 == 0) goto L52
            r7 = 0
            r14 = 0
            r5 = 0
            r15 = r23
            r9 = r19
            r8 = r18
            if (r22 == 0) goto L1f
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d
            goto L1f
        L1b:
            r0 = move-exception
            goto L47
        L1d:
            r4 = move-exception
            goto L35
        L1f:
            r1 = r20
            r2 = r17
            com.ss.android.socialbase.downloader.network.IDownloadHttpConnection r7 = r0.downloadWithConnection(r2, r8, r1)     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L41
            if (r22 == 0) goto L33
            long r10 = java.lang.System.currentTimeMillis()
            long r10 = r10 - r5
            java.lang.String r12 = "get"
            com.ss.android.socialbase.downloader.monitor.DownloadMonitorHelper.monitorDownloadConnect(r7, r8, r9, r10, r12, r13, r14, r15)
        L33:
            return r7
        L34:
            r4 = move-exception
        L35:
            java.lang.String r3 = "c.s.a.soc26.dow.se.DownloadNetworkService"
            java.lang.String r2 = "downloadWithConnectionImpl"
            java.lang.String r1 = "java/io/IOException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L41
            throw r4     // Catch: java.lang.Throwable -> L43
        L41:
            r0 = move-exception
            goto L45
        L43:
            r0 = move-exception
            r14 = r4
        L45:
            if (r22 == 0) goto L51
        L47:
            long r10 = java.lang.System.currentTimeMillis()
            long r10 = r10 - r5
            java.lang.String r12 = "get"
            com.ss.android.socialbase.downloader.monitor.DownloadMonitorHelper.monitorDownloadConnect(r7, r8, r9, r10, r12, r13, r14, r15)
        L51:
            throw r0
        L52:
            com.ss.android.socialbase.downloader.exception.BaseException r3 = new com.ss.android.socialbase.downloader.exception.BaseException
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "httpService not exist, netLib = "
            r1.append(r0)
            r1.append(r13)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            r0 = 1022(0x3fe, float:1.432E-42)
            r3.<init>(r0, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.service.DownloadNetworkService.downloadWithConnectionImpl(int, java.lang.String, java.lang.String, java.util.List, int, boolean, com.ss.android.socialbase.downloader.model.DownloadInfo):com.ss.android.socialbase.downloader.network.IDownloadHttpConnection");
    }

    @Override // com.ss.android.socialbase.downloader.service.IDownloadNetworkService
    public IDownloadHttpConnection downloadWithConnection(boolean z, int i, String str, String str2, List<HttpHeader> list, int i2, boolean z2, DownloadInfo downloadInfo) throws Exception {
        IDownloadHttpConnection iDownloadHttpConnectionDownloadWithConnectionImpl;
        int i3 = i2;
        List<HttpHeader> arrayList = list;
        if (!TextUtils.isEmpty(str2)) {
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(new HttpHeader("ss_d_request_host_ip_114", str2));
            if (!enableTTNetIpRequest(downloadInfo)) {
                i3 = 1;
            }
        } else if (!z) {
            i3 = 2;
        }
        Exception e = null;
        for (int i4 : getDownloadNetLibs(i3)) {
            try {
                iDownloadHttpConnectionDownloadWithConnectionImpl = downloadWithConnectionImpl(i, str, str2, arrayList, i4, z2, downloadInfo);
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.se.DownloadNetworkService", "dowwcon12", "java/lang/Exception", ProfileManager.VERSION);
                if (downloadInfo != null && downloadInfo.isExpiredRedownload() && DownloadUtils.isResponseCode304Error(e)) {
                    if (DownloadUtils.hasDownloadCacheHeader(arrayList)) {
                        throw e;
                    }
                } else {
                    continue;
                }
            }
            if (iDownloadHttpConnectionDownloadWithConnectionImpl != null) {
                return iDownloadHttpConnectionDownloadWithConnectionImpl;
            }
        }
        if (e == null) {
            return null;
        }
        throw e;
    }
}
