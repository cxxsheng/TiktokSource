package com.bytedance.common.jato.gfx;

import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;

/* loaded from: classes21.dex */
public class LooperUtil {
    public static MessageQueue mMainQueue;
    public static Field mMessagesField;
    public static Field mNextMessageField;

    public static MessageQueue getMainMessageQueue() {
        if (mMainQueue == null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != null) {
            Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            if (looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper == Looper.myLooper()) {
                mMainQueue = Looper.myQueue();
            } else {
                mMainQueue = looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper.getQueue();
            }
        }
        return mMainQueue;
    }

    public static Message getMessageObject(MessageQueue messageQueue) throws NoSuchFieldException, SecurityException {
        Field field = mMessagesField;
        if (field == null) {
            try {
                Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.MessageQueue").getDeclaredField("mMessages");
                mMessagesField = declaredField;
                declaredField.setAccessible(true);
                return (Message) mMessagesField.get(messageQueue);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.gfx.LooperUtil", "gmeob", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        try {
            return (Message) field.get(messageQueue);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.com.jat5.gfx.LooperUtil", "gmeob", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static Message getNextMessage(Message message) throws NoSuchFieldException, SecurityException {
        Field field = mNextMessageField;
        if (field == null) {
            try {
                Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Message").getDeclaredField("next");
                mNextMessageField = declaredField;
                declaredField.setAccessible(true);
                return (Message) mNextMessageField.get(message);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.gfx.LooperUtil", "gnexme", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        try {
            return (Message) field.get(message);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.com.jat5.gfx.LooperUtil", "gnexme", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
