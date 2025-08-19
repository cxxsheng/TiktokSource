package com.ss.android.ugc.bytex.async.stack.broken_chain;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.async.stack.event.EventReporter;
import java.lang.reflect.Field;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class TransmitDelegateUtil {
    public static final TransmitDelegateUtil INSTANCE = new TransmitDelegateUtil();

    @JvmStatic
    public static final <T> T getDelegateOrThis(T t2, String str) {
        if (t2 == null) {
            return null;
        }
        if (!ConfigCenter.enable) {
            return t2;
        }
        try {
            Field field = t2.getClass().getField(str);
            Intrinsics.checkExpressionValueIsNotNull(field, "thisOrClass.javaClass.getField(fieldName)");
            T t3 = (T) field.get(t2);
            if (t3 != null) {
                return t3;
            }
            return t2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.byt9.asy.stack.broken_chain.TransmitDelegateUtil", "getDelegateOrThis", "java/lang/Throwable", ProfileManager.VERSION);
            if (ConfigCenter.isLocalTest) {
                EventReporter.INSTANCE.reportException(th, O.C("TransmitDelegateUtil.getDelegateOrThis error: ", th.getMessage(), ", thisOrClass = ", t2.getClass().getName(), ", fieldName = ", str), MapsKt__MapsKt.emptyMap());
            }
            return t2;
        }
    }

    @JvmStatic
    public static final <T> T setDelegateAndReturn(T t2, String str, T t3) {
        if (t2 == null) {
            return null;
        }
        if (!ConfigCenter.enable) {
            return t2;
        }
        try {
            Field field = t2.getClass().getField(str);
            Intrinsics.checkExpressionValueIsNotNull(field, "thisOrClass.javaClass.getField(fieldName)");
            field.set(t2, t3);
            return t3;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.byt9.asy.stack.broken_chain.TransmitDelegateUtil", "setDelegateAndReturn", "java/lang/Throwable", ProfileManager.VERSION);
            if (ConfigCenter.isLocalTest) {
                EventReporter.INSTANCE.reportException(th, "TransmitDelegateUtil.setDelegateAndReturn error: " + th.getMessage() + ", thisOrClass = " + t2.getClass() + ", fieldName = " + str + ", fieldVal = " + t3, MapsKt__MapsKt.emptyMap());
            }
            return t2;
        }
    }
}
