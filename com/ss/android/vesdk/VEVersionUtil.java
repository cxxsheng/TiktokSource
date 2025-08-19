package com.ss.android.vesdk;

import X.C633802Sn;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import java.util.ArrayList;
import org.eclipse.mat.hprof.IHprofParserHandler;

/* loaded from: classes.dex */
public class VEVersionUtil {
    public static String getVESDKVersion() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append("d");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("19.6.0.282");
        sb2.append(strRelease);
        return StringBuilderCache.release(sb2);
    }

    public static String[] getAllVersionInfos() throws IllegalAccessException, IllegalArgumentException {
        String vESDKVersion = getVESDKVersion();
        ArrayList arrayList = new ArrayList();
        arrayList.add("VESDK-VERSION");
        arrayList.add(vESDKVersion);
        for (Field field : C633802Sn.class.getDeclaredFields()) {
            if (field.getName().contains(IHprofParserHandler.VERSION)) {
                try {
                    Object obj = field.get(C633802Sn.class);
                    if (obj != null && obj.getClass() == String.class) {
                        arrayList.add(field.getName());
                        arrayList.add(obj);
                    }
                } catch (IllegalAccessException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.VEVersionUtil", "getAllVersionInfos", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }
}
