package com.ss.android.newmedia.message;

import android.content.Intent;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes20.dex */
public class SmartIntentUtil {
    public static boolean getBooleanExtra(Intent intent, String str, boolean z) {
        Object obj;
        Bundle extras = intent.getExtras();
        if (extras == null || (obj = extras.get(str)) == null) {
            return z;
        }
        if (obj instanceof String) {
            try {
                return Boolean.parseBoolean((String) obj);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.new3.mes.sma8", "gbooex", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return z;
            }
        }
        try {
            return ((Boolean) obj).booleanValue();
        } catch (ClassCastException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.new3.mes.sma8", "gbooex", "java/lang/ClassCastException", ProfileManager.VERSION);
            return z;
        }
    }

    public static int getIntExtra(Intent intent, String str, int i) {
        Object obj;
        Bundle extras = intent.getExtras();
        if (extras == null || (obj = extras.get(str)) == null) {
            return i;
        }
        if (obj instanceof String) {
            try {
                return Integer.parseInt((String) obj);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.new3.mes.sma8", "gint3ex", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return i;
            }
        }
        try {
            return ((Integer) obj).intValue();
        } catch (ClassCastException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.new3.mes.sma8", "gint3ex", "java/lang/ClassCastException", ProfileManager.VERSION);
            return i;
        }
    }
}
