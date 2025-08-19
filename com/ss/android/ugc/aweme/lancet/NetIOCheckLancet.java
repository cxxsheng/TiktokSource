package com.ss.android.ugc.aweme.lancet;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes.dex */
public class NetIOCheckLancet {
    public SsResponse execute() throws NoSuchFieldException, SecurityException {
        String url;
        String method = "";
        if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            return (SsResponse) Origin.call();
        }
        try {
            SsResponse ssResponse = (SsResponse) This.get();
            Field declaredField = SsResponse.class.getDeclaredField("originalRequest");
            declaredField.setAccessible(true);
            Request request = (Request) declaredField.get(ssResponse);
            url = request.getUrl();
            try {
                method = request.getMethod();
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.net64", "exe", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(O.C("UI线程执行了网络请求，请尽快处理，url#method=", url, "#", method));
            }
        } catch (Exception e2) {
            e = e2;
            url = "";
        }
        throw new RuntimeException(O.C("UI线程执行了网络请求，请尽快处理，url#method=", url, "#", method));
    }
}
