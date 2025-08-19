package com.vivo.push.util;

import android.content.Context;
import com.GlobalProxyLancet;

/* loaded from: classes37.dex */
public class NotifyUtil {
    public static BaseNotifyDataAdapter sNotifyData = null;
    public static String sNotifyDataAdapter = "com.vivo.push.util.NotifyDataAdapter";
    public static BaseNotifyLayoutAdapter sNotifyLayout = null;
    public static String sNotifyLayoutAdapter = "com.vivo.push.util.NotifyLayoutAdapter";

    public static BaseNotifyDataAdapter getNotifyDataAdapter(Context context) {
        initAdapter(context);
        return sNotifyData;
    }

    public static BaseNotifyLayoutAdapter getNotifyLayoutAdapter(Context context) {
        initAdapter(context);
        return sNotifyLayout;
    }

    public static synchronized void initAdapter(Context context) {
        if (sNotifyData == null) {
            BaseNotifyDataAdapter baseNotifyDataAdapter = (BaseNotifyDataAdapter) getObjectByReflect(sNotifyDataAdapter, new k());
            sNotifyData = baseNotifyDataAdapter;
            baseNotifyDataAdapter.init(context);
        }
        if (sNotifyLayout == null) {
            BaseNotifyLayoutAdapter baseNotifyLayoutAdapter = (BaseNotifyLayoutAdapter) getObjectByReflect(sNotifyLayoutAdapter, new l());
            sNotifyLayout = baseNotifyLayoutAdapter;
            baseNotifyLayoutAdapter.init(context);
        }
    }

    public static Object getObjectByReflect(String str, Object obj) throws IllegalAccessException, InstantiationException {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        Object objNewInstance = null;
        try {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
        } catch (Exception unused) {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
        }
        if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
            try {
                objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
            } catch (Exception unused2) {
            }
        }
        if (objNewInstance != null) {
            return objNewInstance;
        }
        return obj;
    }
}
