package com.vivo.push.util;

import android.content.Context;
import com.GlobalProxyLancet;
import java.lang.reflect.Method;

/* loaded from: classes43.dex */
public class ContextDelegate {
    public static Context mContext;
    public static volatile Method mCreateCredentialProtectedStorageContext;
    public static volatile Method mCreateDeviceProtectedStorageContext;
    public static boolean mDelegateEnable;
    public static volatile Boolean mIsFbeProject;
    public static volatile Boolean mIsFdeProject;

    public static class a {
        public static ContextDelegate a = new ContextDelegate();
    }

    public static ContextDelegate getInstance() {
        return a.a;
    }

    public static void setAppContext() {
        Context context = mContext;
        if (context == null) {
            return;
        }
        setContext(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0049 A[Catch: all -> 0x0051, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0008, B:10:0x001b, B:13:0x0043, B:17:0x0049, B:12:0x0034), top: B:23:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized boolean isFBEProject() {
        /*
            java.lang.Class<com.vivo.push.util.ContextDelegate> r4 = com.vivo.push.util.ContextDelegate.class
            monitor-enter(r4)
            java.lang.Boolean r0 = com.vivo.push.util.ContextDelegate.mIsFbeProject     // Catch: java.lang.Throwable -> L51
            r3 = 0
            if (r0 != 0) goto L43
            java.lang.String r1 = "ro.crypto.type"
            java.lang.String r0 = "unknow"
            java.lang.String r1 = com.vivo.push.util.m.a(r1, r0)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L51
            java.lang.String r0 = "file"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L51
            if (r0 == 0) goto L1a
            r0 = 1
            goto L1b
        L1a:
            r0 = 0
        L1b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L51
            com.vivo.push.util.ContextDelegate.mIsFbeProject = r0     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L51
            java.lang.String r2 = "ContextDelegate"
            java.lang.String r1 = "mIsFbeProject = "
            java.lang.Boolean r0 = com.vivo.push.util.ContextDelegate.mIsFbeProject     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L51
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L51
            java.lang.String r0 = O.O.C(r1, r0)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L51
            com.vivo.push.util.t.b(r2, r0)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L51
            goto L43
        L33:
            r0 = move-exception
            java.lang.String r2 = "ContextDelegate"
            java.lang.String r1 = "mIsFbeProject = "
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L51
            java.lang.String r0 = O.O.C(r1, r0)     // Catch: java.lang.Throwable -> L51
            com.vivo.push.util.t.a(r2, r0)     // Catch: java.lang.Throwable -> L51
        L43:
            java.lang.Boolean r0 = com.vivo.push.util.ContextDelegate.mIsFbeProject     // Catch: java.lang.Throwable -> L51
            if (r0 != 0) goto L49
            monitor-exit(r4)
            return r3
        L49:
            java.lang.Boolean r0 = com.vivo.push.util.ContextDelegate.mIsFbeProject     // Catch: java.lang.Throwable -> L51
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L51
            monitor-exit(r4)
            return r0
        L51:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.util.ContextDelegate.isFBEProject():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0049 A[Catch: all -> 0x0051, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0008, B:10:0x001b, B:13:0x0043, B:17:0x0049, B:12:0x0034), top: B:23:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized boolean isFDEProject() {
        /*
            java.lang.Class<com.vivo.push.util.ContextDelegate> r4 = com.vivo.push.util.ContextDelegate.class
            monitor-enter(r4)
            java.lang.Boolean r0 = com.vivo.push.util.ContextDelegate.mIsFdeProject     // Catch: java.lang.Throwable -> L51
            r3 = 0
            if (r0 != 0) goto L43
            java.lang.String r1 = "ro.crypto.type"
            java.lang.String r0 = "unknow"
            java.lang.String r1 = com.vivo.push.util.m.a(r1, r0)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L51
            java.lang.String r0 = "block"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L51
            if (r0 == 0) goto L1a
            r0 = 1
            goto L1b
        L1a:
            r0 = 0
        L1b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L51
            com.vivo.push.util.ContextDelegate.mIsFdeProject = r0     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L51
            java.lang.String r2 = "ContextDelegate"
            java.lang.String r1 = "mIsFdeProject = "
            java.lang.Boolean r0 = com.vivo.push.util.ContextDelegate.mIsFdeProject     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L51
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L51
            java.lang.String r0 = O.O.C(r1, r0)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L51
            com.vivo.push.util.t.b(r2, r0)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L51
            goto L43
        L33:
            r0 = move-exception
            java.lang.String r2 = "ContextDelegate"
            java.lang.String r1 = "mIsFdeProject = "
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L51
            java.lang.String r0 = O.O.C(r1, r0)     // Catch: java.lang.Throwable -> L51
            com.vivo.push.util.t.a(r2, r0)     // Catch: java.lang.Throwable -> L51
        L43:
            java.lang.Boolean r0 = com.vivo.push.util.ContextDelegate.mIsFdeProject     // Catch: java.lang.Throwable -> L51
            if (r0 != 0) goto L49
            monitor-exit(r4)
            return r3
        L49:
            java.lang.Boolean r0 = com.vivo.push.util.ContextDelegate.mIsFdeProject     // Catch: java.lang.Throwable -> L51
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L51
            monitor-exit(r4)
            return r0
        L51:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.util.ContextDelegate.isFDEProject():boolean");
    }

    public static void setEnable(boolean z) {
        mDelegateEnable = z;
        setAppContext();
    }

    public static Context getContext(Context context) {
        if ((isFBEProject() || isFDEProject()) && context != null) {
            Context context2 = mContext;
            if (context2 != null) {
                return context2;
            }
            setContext(context);
            return mContext;
        }
        return context;
    }

    public static void setContext(Context context) {
        if (!mDelegateEnable) {
            mContext = createCredentialProtectedStorageContext(context);
        } else {
            mContext = createDeviceProtectedStorageContext(context);
        }
    }

    public static synchronized Context createCredentialProtectedStorageContext(Context context) {
        try {
            if (mCreateCredentialProtectedStorageContext == null) {
                mCreateCredentialProtectedStorageContext = Context.class.getMethod("createCredentialProtectedStorageContext", new Class[0]);
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return context;
        }
        return (Context) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(mCreateCredentialProtectedStorageContext, context, new Object[0]);
    }

    public static synchronized Context createDeviceProtectedStorageContext(Context context) {
        try {
            if (mCreateDeviceProtectedStorageContext == null) {
                mCreateDeviceProtectedStorageContext = Context.class.getMethod("createDeviceProtectedStorageContext", new Class[0]);
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return context;
        }
        return (Context) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(mCreateDeviceProtectedStorageContext, context, new Object[0]);
    }
}
