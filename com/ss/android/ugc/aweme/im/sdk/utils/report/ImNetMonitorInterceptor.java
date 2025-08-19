package com.ss.android.ugc.aweme.im.sdk.utils.report;

import O.O;
import X.C1740710vI2;
import X.C20314014Tv;
import android.app.Activity;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.im.abtest.ImExceptionMonitorSetting;
import com.ss.android.ugc.aweme.im.monitor.ImExceptionMonitor;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImNetMonitorInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        String simpleName;
        String path = null;
        if (chain == null) {
            return null;
        }
        Map<String, Object> bizExtraInfo = chain.request().getMetrics().bizExtraInfo;
        Intrinsics.checkNotNullExpressionValue(bizExtraInfo, "bizExtraInfo");
        bizExtraInfo.put("biz_tag", "im");
        Map<String, Object> bizExtraInfo2 = chain.request().getMetrics().bizExtraInfo;
        Intrinsics.checkNotNullExpressionValue(bizExtraInfo2, "bizExtraInfo");
        bizExtraInfo2.put("scene_tag", ImNetSceneTagUtil.LIZ());
        Map<String, Object> bizExtraInfo3 = chain.request().getMetrics().bizExtraInfo;
        Intrinsics.checkNotNullExpressionValue(bizExtraInfo3, "bizExtraInfo");
        bizExtraInfo3.put("tag_time", Long.valueOf(ImNetSceneTagUtil.LIZIZ()));
        Map<String, Object> bizExtraInfo4 = chain.request().getMetrics().bizExtraInfo;
        Intrinsics.checkNotNullExpressionValue(bizExtraInfo4, "bizExtraInfo");
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null) {
            simpleName = activityLJ.getClass().getSimpleName();
        } else {
            simpleName = "";
        }
        bizExtraInfo4.put("activity", simpleName);
        if (ImExceptionMonitorSetting.LJFF() && C20314014Tv.LIZ) {
            ImExceptionMonitor imExceptionMonitor = ImExceptionMonitor.LIZ;
            Request request = chain.request();
            if (request != null) {
                path = request.getPath();
            }
            if (ImExceptionMonitorSetting.LJFF()) {
                try {
                    String strLJ = imExceptionMonitor.LJ(path);
                    List<String> pathList = ImExceptionMonitorSetting.LIZIZ().getPathList();
                    if (strLJ != null && strLJ.length() != 0 && pathList != null && !pathList.isEmpty() && pathList.contains(strLJ)) {
                        imExceptionMonitor.LJII(new Runnable() { // from class: X.14Tr
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                long jLongValue;
                                ImExceptionMonitor imExceptionMonitor2 = ImExceptionMonitor.LIZ;
                                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                                LruCache<Long, Long> lruCache = ImExceptionMonitor.LIZLLL;
                                Long l = lruCache.get(Long.valueOf(jCurrentTimeMillis));
                                if (l != null) {
                                    jLongValue = l.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                lruCache.put(Long.valueOf(jCurrentTimeMillis), Long.valueOf(jLongValue + 1));
                                imExceptionMonitor2.LJII(RunnableC20312914Tk.a);
                            }
                        });
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.mon.ImExceptionMonitor", "netMonitor", "java/lang/Exception", ProfileManager.VERSION);
                    IMLog2.LIZJ(IMModuleTag.IM_EXCEPTION_MONITOR, O.C("netMonitor, e:", e.getMessage()));
                }
            }
        }
        return chain.proceed(chain.request());
    }
}
