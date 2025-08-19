package com.ss.android.ttve.nativePort;

import X.C444730HPg;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttffmpeg.FFmpegLibLoaderWrapper;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes30.dex */
public final class TECodecNativeLibsLoader {
    public static volatile LoadStatus LIZ = LoadStatus.NOT_LOAD;
    public static final C444730HPg LIZIZ = new C444730HPg();
    public static final ArrayList<Object> LIZJ = new ArrayList<>();

    /* loaded from: classes13.dex */
    public enum LoadStatus {
        NOT_LOAD,
        LOADING,
        LOADED
    }

    public static synchronized void LIZJ() {
        LIZIZ();
    }

    public static List<String> LIZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("c++_shared");
        arrayList.add("iesapplogger");
        arrayList.add("bytevc0");
        arrayList.add("ByteVC1_dec");
        arrayList.add("bvcparser");
        arrayList.add("fdk-aac");
        arrayList.add("sscronet");
        arrayList.addAll(FFmpegLibLoaderWrapper.LIZ());
        arrayList.add("yuv");
        arrayList.add("ttheif_dec");
        arrayList.add("ttheif_enc");
        arrayList.add("ttvesdk");
        arrayList.add("bytebench");
        return arrayList;
    }

    public static void LIZIZ() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ttve.nativePort.TENativeLibsLoader").getDeclaredMethod("loadAllLibs", new Class[0]), null, new Object[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttve.nativePort.TECodecNativeLibsLoader", "loadAllLibs", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (LIZ == LoadStatus.LOADED) {
                return;
            }
            List<String> listLIZ = LIZ();
            ArrayList arrayList = (ArrayList) listLIZ;
            arrayList.size();
            for (int i = 0; i < arrayList.size(); i++) {
                if (!((String) arrayList.get(i)).contentEquals("c++_shared") && !((String) arrayList.get(i)).contentEquals("ttboringssl") && !((String) arrayList.get(i)).contentEquals("ttcrypto")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("lib");
                    sb.append((String) arrayList.get(i));
                    sb.append(".so");
                    StringBuilderCache.release(sb);
                }
            }
            LIZ = LoadStatus.LOADING;
            if (!LIZIZ.LIZ(listLIZ)) {
                LIZ = LoadStatus.NOT_LOAD;
            } else {
                LIZ = LoadStatus.LOADED;
            }
        }
    }
}
