package com.bytedance.osfix.fdleak.bridge;

import X.C783480Uhb;
import X.InterfaceC778060UXh;
import android.content.Context;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.osfix.fdleak.TrackerConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class FdJniBridge {
    public static ArrayList<InterfaceC778060UXh> mCallBackList = new ArrayList<>();

    public static native void account();

    public static native ArrayList<BackTrace> getFdDumpList();

    public static native void setAlogFuncAddr(long j);

    public static native void startTrack(TrackerConfig trackerConfig);

    public static native void stopTrack();

    public static native void testLeak();

    public static void registOnDump(InterfaceC778060UXh interfaceC778060UXh) {
        mCallBackList.add(interfaceC778060UXh);
    }

    public static boolean loadOptimizerOnNeed(Context context) {
        if (C783480Uhb.LIZ(context) && ByteHook.init() == 0) {
            return true;
        }
        return false;
    }

    public static synchronized void account(Context context) {
        if (loadOptimizerOnNeed(context)) {
            account();
        }
    }

    public static synchronized ArrayList<BackTrace> getFdDumpList(Context context) {
        if (loadOptimizerOnNeed(context)) {
            return getFdDumpList();
        }
        return null;
    }

    public static synchronized void stopTrack(Context context) {
        if (loadOptimizerOnNeed(context)) {
            stopTrack();
        }
    }

    public static synchronized void testLeak(Context context) {
        if (loadOptimizerOnNeed(context)) {
            testLeak();
        }
    }

    public static void onDump(ArrayList<BackTrace> arrayList) {
        ArrayList<InterfaceC778060UXh> arrayList2 = mCallBackList;
        if (arrayList2 != null) {
            Iterator<InterfaceC778060UXh> it = arrayList2.iterator();
            while (it.hasNext()) {
                try {
                    it.next().LIZ();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.osfix.fdleak.br.FdJniBridge", "onDump", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    public static synchronized void startTrack(Context context, TrackerConfig trackerConfig) {
        if (loadOptimizerOnNeed(context)) {
            startTrack(trackerConfig);
        }
    }
}
