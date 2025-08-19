package com.ss.bduploader.util;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bduploader.BDUploadUtil;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes3.dex */
public class BDUrlDispatch {
    public static volatile BDUrlDispatch mInstance;
    public final ReentrantReadWriteLock mDispatchlock = new ReentrantReadWriteLock();
    public long mDispatchDuration = -1;
    public String mTncTag = null;

    public static BDUrlDispatch inst() {
        if (mInstance == null) {
            synchronized (BDUrlDispatch.class) {
                if (mInstance == null) {
                    mInstance = new BDUrlDispatch();
                }
            }
        }
        return mInstance;
    }

    public String getDispatchUrl(String str, String str2) {
        String strDoDispatchUrl;
        this.mDispatchlock.writeLock().lock();
        this.mDispatchDuration = -1L;
        try {
            strDoDispatchUrl = doOkHttpDispatchPrivate(str, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.bdu.uti.BDUrlDispatch", "getDispatchUrl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (BDUploadUtil.urlDispatch != null) {
                strDoDispatchUrl = BDUploadUtil.urlDispatch.doDispatchUrl(str, str2);
            } else {
                strDoDispatchUrl = null;
            }
        }
        this.mDispatchlock.writeLock().unlock();
        return strDoDispatchUrl;
    }

    private String doOkHttpDispatchPrivate(String str, String str2) throws Exception {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.URLDispatcher");
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("inst", new Class[0]), null, new Object[0]);
        Boolean bool = (Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("isDispatchActionsEmpty", new Class[0]), objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[0]);
        this.mTncTag = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getTncEtag", new Class[0]), objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[0]);
        if (!bool.booleanValue()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.URLRequest");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getDispatchResultForUrl", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2), objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[]{clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getConstructor(String.class, String.class).newInstance(str, str2)});
            this.mDispatchDuration = System.currentTimeMillis() - jCurrentTimeMillis;
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 != null) {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.DispatchResult");
                String str3 = (String) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3.getField("mDispatchedURL").get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2);
                if (!str.equals(str3)) {
                    List list = (List) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3.getField("mActionRuleIdList").get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2);
                    if (str3.isEmpty() && !list.isEmpty()) {
                        throw new Exception("ERR_TTNET_TRAFFIC_CONTROL_DROP, -555");
                    }
                    if (UrlUtils.isValidUrl(str3)) {
                        return str3;
                    }
                }
            }
        } else {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            String str4 = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("handleHostMapping", String.class), objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[]{str});
            this.mDispatchDuration = System.currentTimeMillis() - jCurrentTimeMillis2;
            if (!str.equals(str4) && UrlUtils.isValidUrl(str4)) {
                return str4;
            }
        }
        return str;
    }
}
