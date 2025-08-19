package com.ss.android.ugc.aweme.lego.utils;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.nimbleworker.helper.ReflectHelper;
import java.util.List;

/* loaded from: classes21.dex */
public class AppMessageUtils {
    public static Message findFirstMessage() {
        try {
            MessageQueue messageQueue = messageQueue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            if (messageQueue != null) {
                return (Message) ReflectHelper.getInstanceField(messageQueue.getClass(), "mMessages", messageQueue);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ut.app12", "finfirme", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static MessageQueue messageQueue(Looper looper) {
        return looper.getQueue();
    }

    public static Message findNextMessage(Message message) {
        try {
            return (Message) ReflectHelper.getInstanceField(message.getClass(), "next", message);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ut.app12", "finnexme", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static ActivityInfo getActivityInfoFromLaunchActivityItem(Object obj) {
        if (obj != null) {
            try {
                return (ActivityInfo) ReflectHelper.getInstanceField(obj.getClass(), "mInfo", obj);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ut.app12", "getActivityInfoFromLaunchActivityItem", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static Intent getIntentFromLaunchActivityItem(Object obj) {
        if (obj != null) {
            try {
                return (Intent) ReflectHelper.getInstanceField(obj.getClass(), "mIntent", obj);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ut.app12", "getIntentFromLaunchActivityItem", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static Intent getIntentFromMessage100(Message message) {
        try {
            return (Intent) ReflectHelper.getInstanceField(message.obj.getClass(), "intent", message.obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ut.app12", "gint2fmes5", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static Intent getIntentFromMessage113(Message message) {
        try {
            return (Intent) ReflectHelper.getInstanceField(message.obj.getClass(), "intent", message.obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ut.app12", "gint2fmes8", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static Intent getIntentFromMessage115(Message message) {
        try {
            return (Intent) ReflectHelper.getInstanceField(message.obj.getClass(), "args", message.obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ut.app12", "gint2fmes6", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static Intent getIntentFromMessage121(Message message) {
        try {
            return (Intent) ReflectHelper.getInstanceField(message.obj.getClass(), "intent", message.obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ut.app12", "gint2fmes7", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static String getReferrerFromLaunchActivityItem(Object obj) {
        if (obj != null) {
            try {
                return (String) ReflectHelper.getInstanceField(obj.getClass(), "mReferrer", obj);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ut.app12", "getReferrerFromLaunchActivityItem", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static Intent getIntentFromMessage159(Message message) {
        try {
            Object launchActivityItemFromMessage159 = getLaunchActivityItemFromMessage159(message);
            if (launchActivityItemFromMessage159 == null) {
                return null;
            }
            return (Intent) ReflectHelper.getInstanceField(launchActivityItemFromMessage159.getClass(), "mIntent", launchActivityItemFromMessage159);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ut.app12", "gint2fmes3", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static Object getLaunchActivityItemFromMessage159(Message message) {
        try {
            List list = (List) ReflectHelper.getInstanceField(message.obj.getClass(), "mActivityCallbacks", message.obj);
            if (list == null || list.size() == 0) {
                list = (List) ReflectHelper.getInstanceField(message.obj.getClass(), "mTransactionItems", message.obj);
            }
            if (list == null || list.size() <= 0) {
                return null;
            }
            return list.get(0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ut.app12", "getLaunchActivityItemFromMessage159", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
