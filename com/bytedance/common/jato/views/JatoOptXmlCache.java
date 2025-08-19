package com.bytedance.common.jato.views;

import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Array;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public class JatoOptXmlCache {
    public static <T> T reflectObject(Object obj, String str) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = obj.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            return (T) declaredField.get(obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.vie3.JatoOptXmlCache", "ref1ob", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static void expandXmlArraySize(Resources resources, int i) {
        Field declaredField;
        try {
            Object objReflectObject = reflectObject(resources, "mResourcesImpl");
            if (objReflectObject == null || (declaredField = objReflectObject.getClass().getDeclaredField("mCachedXmlBlocks")) == null) {
                return;
            }
            declaredField.setAccessible(true);
            synchronized (declaredField.get(objReflectObject)) {
                Field declaredField2 = objReflectObject.getClass().getDeclaredField("mCachedXmlBlockFiles");
                if (declaredField2 == null) {
                    return;
                }
                declaredField2.setAccessible(true);
                String[] strArr = (String[]) declaredField2.get(objReflectObject);
                if (strArr.length == 4) {
                    String[] strArr2 = new String[i];
                    Field declaredField3 = objReflectObject.getClass().getDeclaredField("mCachedXmlBlockCookies");
                    declaredField3.setAccessible(true);
                    int[] iArr = new int[i];
                    int[] iArr2 = (int[]) declaredField3.get(objReflectObject);
                    Object[] objArr = (Object[]) Array.newInstance(declaredField.getType().getComponentType(), i);
                    Object[] objArr2 = (Object[]) declaredField.get(objReflectObject);
                    int i2 = 0;
                    do {
                        strArr2[i2] = strArr[i2];
                        iArr[i2] = iArr2[i2];
                        objArr[i2] = objArr2[i2];
                        i2++;
                    } while (i2 < 4);
                    declaredField2.set(objReflectObject, strArr2);
                    declaredField3.set(objReflectObject, iArr);
                    declaredField.set(objReflectObject, objArr);
                }
            }
        } catch (IllegalAccessException | NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.vie3.JatoOptXmlCache", "expandXmlArraySize", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
