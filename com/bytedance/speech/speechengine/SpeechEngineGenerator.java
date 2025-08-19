package com.bytedance.speech.speechengine;

import X.C1E45;
import X.C20350614dJ;
import android.content.Context;

/* loaded from: classes46.dex */
public class SpeechEngineGenerator {
    public static synchronized SpeechEngine getInstance() {
        return new C1E45();
    }

    public static synchronized boolean isEngineSupported(String str) {
        C20350614dJ c20350614dJ = C1E45.LJIIJJI;
        return SpeechEngineLoader.getInstance().createBridge().isEngineSupportedToNative(str);
    }

    public static synchronized void initMonitor(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        initMonitor(context, str, str2, str3, str4, str5, str6, "");
    }

    public static synchronized void initMonitor(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        if (C1E45.LIZLLL() == null) {
            C20350614dJ c20350614dJ = new C20350614dJ();
            c20350614dJ.LIZIZ(context, str, str2, SpeechEngineLoader.getInstance().createBridge().getVersionToNative(), str3, str4, str5, str6, str7);
            C1E45.LIZ(c20350614dJ);
        }
    }
}
