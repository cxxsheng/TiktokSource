package com.bytedance.hotfix;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes30.dex */
public class PatchProxy {
    public static final Object[] EMPTY_ARGS = new Object[0];
    public static final PatchProxyResult EMPTY_RESULT = new PatchProxyResult();
    public static int enable;

    public static Object[] getEmptyArgs() {
        if (isEnableV1()) {
            return EMPTY_ARGS;
        }
        return new Object[0];
    }

    public static boolean isEnableV1() {
        if ((enable & 1) != 0) {
            return true;
        }
        return false;
    }

    public static boolean isEnableV2() {
        if ((enable & 2) != 0) {
            return true;
        }
        return false;
    }

    public static void setEnable(int i) {
        enable = i;
    }

    public static boolean isEnable(ChangeQuickRedirect changeQuickRedirect) {
        if (isEnableV2() && changeQuickRedirect == null) {
            return false;
        }
        return true;
    }

    public static String getClassMethod(boolean z, int i) {
        try {
            return "::" + z + Constants.COLON_SEPARATOR + i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hot3.PatchProxy", "getClassMethod", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static Object[] getObjects(Object[] objArr, Object obj, boolean z) {
        Object[] objArr2;
        if (objArr == null) {
            return null;
        }
        int length = objArr.length;
        if (z) {
            objArr2 = new Object[length];
        } else {
            objArr2 = new Object[length + 1];
        }
        int i = 0;
        while (i < length) {
            objArr2[i] = objArr[i];
            i++;
        }
        if (!z) {
            objArr2[i] = obj;
        }
        return objArr2;
    }

    public static PatchProxyResult proxy(Object[] objArr, Object obj, ChangeQuickRedirect changeQuickRedirect, boolean z, int i) {
        if (isEnableV1() && changeQuickRedirect == null) {
            return EMPTY_RESULT;
        }
        PatchProxyResult patchProxyResult = new PatchProxyResult();
        if (changeQuickRedirect != null && isSupport(objArr, obj, changeQuickRedirect, z, i, null, null)) {
            patchProxyResult.isSupported = true;
            patchProxyResult.result = accessDispatch(objArr, obj, changeQuickRedirect, z, i, null, null);
        }
        return patchProxyResult;
    }

    public static Object accessDispatch(Object[] objArr, Object obj, ChangeQuickRedirect changeQuickRedirect, boolean z, int i, Class[] clsArr, Class cls) {
        if (changeQuickRedirect == null) {
            return null;
        }
        String classMethod = getClassMethod(z, i);
        if (TextUtils.isEmpty(classMethod)) {
            return null;
        }
        return changeQuickRedirect.accessDispatch(classMethod, getObjects(objArr, obj, z));
    }

    public static void accessDispatchVoid(Object[] objArr, Object obj, ChangeQuickRedirect changeQuickRedirect, boolean z, int i, Class[] clsArr, Class cls) {
        if (changeQuickRedirect == null) {
            return;
        }
        String classMethod = getClassMethod(z, i);
        if (TextUtils.isEmpty(classMethod)) {
            return;
        }
        changeQuickRedirect.accessDispatch(classMethod, getObjects(objArr, obj, z));
    }

    public static boolean isSupport(Object[] objArr, Object obj, ChangeQuickRedirect changeQuickRedirect, boolean z, int i, Class[] clsArr, Class cls) {
        String classMethod = getClassMethod(z, i);
        if (TextUtils.isEmpty(classMethod)) {
            return false;
        }
        try {
            return changeQuickRedirect.isSupport(classMethod, getObjects(objArr, obj, z));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.hot3.PatchProxy", "issup", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
