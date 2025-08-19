package com.tt.miniapp.video.common;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.event.Event;
import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.net.URI;

/* loaded from: classes43.dex */
public class VideoInetAddress {

    public static class VideoData {
        public String logTag;
        public String mpId;
        public String mpName;
        public String pageUrl;
        public int timeout;
        public String videoUrl;
        public WeakReference<MiniAppContext> weakContext;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoData{videoUrl='");
            sb.append(this.videoUrl);
            sb.append('\'');
            sb.append(", mpName='");
            sb.append(this.mpName);
            sb.append('\'');
            sb.append(", mpId='");
            sb.append(this.mpId);
            sb.append('\'');
            sb.append(", pageUrl='");
            sb.append(this.pageUrl);
            sb.append('\'');
            sb.append(", timeout=");
            sb.append(this.timeout);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public static void print(final VideoData videoData) {
        if (videoData == null || TextUtils.isEmpty(videoData.videoUrl)) {
            return;
        }
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onIO();
        builder.runnable(new Runnable() { // from class: com.tt.miniapp.video.common.VideoInetAddress.1
            public CallbackRunnable _d_p;

            /* renamed from: com_tt_miniapp_video_common_VideoInetAddress$1_-1632042532_java_net_InetAddress_getHostAddress, reason: not valid java name */
            public static String m1070xe394be59(InetAddress inetAddress) {
                if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
                    return inetAddress.getHostAddress();
                }
                Object[] objArr = new Object[0];
                if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
                    return inetAddress.getHostAddress();
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                extraInfo.setHashTokenValue(-1632042532);
                extraInfo.psm = 1;
                Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return (String) resultPreInvoke.getReturnValue();
                }
                String hostAddress = inetAddress.getHostAddress();
                heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
                return hostAddress;
            }

            @Override // java.lang.Runnable
            public void run() {
                String strM1070xe394be59;
                long jElapsedRealtime;
                long jElapsedRealtime2;
                InetAddress byName;
                boolean zIsReachable = false;
                String message = null;
                try {
                    String host = URI.create(videoData.videoUrl).getHost();
                    jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    byName = InetAddress.getByName(host);
                    strM1070xe394be59 = m1070xe394be59(byName);
                } catch (Throwable th) {
                    th = th;
                    strM1070xe394be59 = null;
                }
                try {
                    zIsReachable = byName.isReachable(videoData.timeout);
                    jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                } catch (Throwable th2) {
                    th = th2;
                    CatcherTrace.reportThrowable(th, "c.tt.m.vi.com.VideoInetAddress$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    message = th.getMessage();
                    jElapsedRealtime = 0;
                    VideoInetAddress.report(videoData, strM1070xe394be59, zIsReachable, jElapsedRealtime, message);
                }
                VideoInetAddress.report(videoData, strM1070xe394be59, zIsReachable, jElapsedRealtime, message);
            }
        });
        builder.build().start();
    }

    public static void report(VideoData videoData, String str, boolean z, long j, String str2) {
        String str3 = videoData.logTag;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoInetAddress, ip: ");
        sb.append(str);
        sb.append(", isReachable: ");
        sb.append(z);
        sb.append(", cost: ");
        sb.append(j);
        sb.append(", errorMsg: ");
        sb.append(str2);
        sb.append(", videoData: ");
        sb.append(videoData.toString());
        BdpLogger.i(str3, StringBuilderCache.release(sb));
        WeakReference<MiniAppContext> weakReference = videoData.weakContext;
        if (weakReference == null) {
            return;
        }
        MiniAppContext miniAppContext = weakReference.get();
        if (miniAppContext == null) {
            BdpLogger.w(videoData.logTag, "VideoInetAddress, miniAppContext is null");
            return;
        }
        Event.Builder builder = Event.builder("mp_video_ip_resolve", miniAppContext, null, null);
        builder.kv("ip", str);
        builder.kv("isReachable", String.valueOf(z));
        builder.kv("cost", Long.valueOf(j));
        builder.kv("errorMsg", str2);
        builder.kv("mpName", videoData.mpName);
        builder.kv("mpId", videoData.mpId);
        builder.kv("pageUrl", videoData.pageUrl);
        builder.kv("videoUrl", videoData.videoUrl);
        builder.flush();
    }
}
