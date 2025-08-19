package com.bytedance.bdp.appbase.base.language;

import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes4.dex */
public class LocaleManager {
    public static volatile LocaleManager LIZLLL;
    public final List<WeakReference<LanguageChangeListener>> LIZ = new LinkedList();
    public Locale LIZIZ;
    public volatile boolean LIZJ;

    public Locale getCurrentHostSetLocale() {
        return this.LIZIZ;
    }

    public boolean isRTL() {
        return this.LIZJ;
    }

    public static LocaleManager getInst() {
        if (LIZLLL == null) {
            synchronized (LocaleManager.class) {
                if (LIZLLL == null) {
                    LIZLLL = new LocaleManager();
                }
            }
        }
        return LIZLLL;
    }

    public String getCurrentLang(Context context) {
        Locale currentLocale = getCurrentLocale(context);
        if (currentLocale == null) {
            return null;
        }
        return currentLocale.getLanguage();
    }

    public Locale getCurrentLocale(Context context) {
        Locale locale = this.LIZIZ;
        if (locale != null) {
            return locale;
        }
        return getSysLocale(context.getApplicationContext());
    }

    public synchronized void registerLangChangeListener(LanguageChangeListener languageChangeListener) {
        registerLangChangeListener(languageChangeListener, false);
    }

    public static Locale getSysLocale(Context context) {
        LocaleList localeList;
        if (Build.VERSION.SDK_INT >= 24 && (localeList = LocaleList.getDefault()) != null && !localeList.isEmpty()) {
            return localeList.get(0);
        }
        return Locale.getDefault();
    }

    public boolean isInCNLang(Context context) {
        try {
            return TextUtils.equals(Locale.CHINESE.getLanguage(), getCurrentLocale(context).getLanguage());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.app.ba.lan7.loc58", "isincnlan8", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("LocaleManager", "isInCNLang", th);
            return true;
        }
    }

    public synchronized void unreigsterLangChangeListener(LanguageChangeListener languageChangeListener) {
        if (languageChangeListener == null) {
            return;
        }
        Iterator<WeakReference<LanguageChangeListener>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            LanguageChangeListener languageChangeListener2 = it.next().get();
            if (languageChangeListener2 == null) {
                it.remove();
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("LocaleManager", "recycle refer");
                }
            } else if (languageChangeListener2 == languageChangeListener) {
                it.remove();
            }
        }
    }

    public synchronized void notifyLangChange(Context context, Locale locale) {
        notifyLangChange(context, locale, false);
    }

    public synchronized void registerLangChangeListener(LanguageChangeListener languageChangeListener, boolean z) {
        if (languageChangeListener == null) {
            return;
        }
        Iterator<WeakReference<LanguageChangeListener>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            LanguageChangeListener languageChangeListener2 = it.next().get();
            if (languageChangeListener2 == null) {
                it.remove();
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("LocaleManager", "recycle refer");
                }
            } else if (languageChangeListener2 == languageChangeListener) {
                return;
            }
        }
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerLangChangeListener:");
            sb.append(languageChangeListener.getClass().getSimpleName());
            BdpLogger.d("LocaleManager", StringBuilderCache.release(sb));
        }
        WeakReference weakReference = new WeakReference(languageChangeListener);
        if (z) {
            ((LinkedList) this.LIZ).add(0, weakReference);
        } else {
            ((LinkedList) this.LIZ).add(weakReference);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021 A[Catch: all -> 0x00cd, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:10:0x0019, B:12:0x0021, B:13:0x003a, B:15:0x0045, B:17:0x0062, B:21:0x0073, B:22:0x007b, B:24:0x0081, B:26:0x008f, B:28:0x0096, B:29:0x00a2, B:31:0x00a6, B:32:0x00c7), top: B:38:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0045 A[Catch: all -> 0x00cd, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:10:0x0019, B:12:0x0021, B:13:0x003a, B:15:0x0045, B:17:0x0062, B:21:0x0073, B:22:0x007b, B:24:0x0081, B:26:0x008f, B:28:0x0096, B:29:0x00a2, B:31:0x00a6, B:32:0x00c7), top: B:38:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081 A[Catch: all -> 0x00cd, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:10:0x0019, B:12:0x0021, B:13:0x003a, B:15:0x0045, B:17:0x0062, B:21:0x0073, B:22:0x007b, B:24:0x0081, B:26:0x008f, B:28:0x0096, B:29:0x00a2, B:31:0x00a6, B:32:0x00c7), top: B:38:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void notifyLangChange(android.content.Context r9, java.util.Locale r10, boolean r11) {
        /*
            r8 = this;
            monitor-enter(r8)
            if (r11 != 0) goto L19
            java.util.Locale r0 = r8.LIZIZ     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto L19
            java.lang.String r1 = r10.toString()     // Catch: java.lang.Throwable -> Lcd
            java.util.Locale r0 = r8.LIZIZ     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lcd
            boolean r0 = android.text.TextUtils.equals(r1, r0)     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto L19
            monitor-exit(r8)
            return
        L19:
            r8.LIZIZ = r10     // Catch: java.lang.Throwable -> Lcd
            boolean r0 = com.bytedance.bdp.appbase.debug.DebugUtil.DEBUGLOG     // Catch: java.lang.Throwable -> Lcd
            r7 = 0
            r5 = 1
            if (r0 == 0) goto L3a
            java.lang.String r3 = "LocaleManager"
            java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> Lcd
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = "notifyLangChange:"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lcd
            r1.append(r10)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lcd
            r2[r7] = r0     // Catch: java.lang.Throwable -> Lcd
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r3, r2)     // Catch: java.lang.Throwable -> Lcd
        L3a:
            android.content.Context r4 = r9.getApplicationContext()     // Catch: java.lang.Throwable -> Lcd
            com.bytedance.bdp.appbase.base.language.LanguageUtils.updateResourceLocale(r4)     // Catch: java.lang.Throwable -> Lcd
            boolean r0 = com.bytedance.bdp.appbase.debug.DebugUtil.DEBUGLOG     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto L60
            java.lang.String r3 = "LocaleManager"
            java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> Lcd
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = "isRTL:"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lcd
            boolean r0 = r8.LIZJ     // Catch: java.lang.Throwable -> Lcd
            r1.append(r0)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lcd
            r2[r7] = r0     // Catch: java.lang.Throwable -> Lcd
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r3, r2)     // Catch: java.lang.Throwable -> Lcd
        L60:
            if (r4 == 0) goto L72
            android.content.res.Resources r0 = r4.getResources()     // Catch: java.lang.Throwable -> Lcd
            android.content.res.Configuration r0 = r0.getConfiguration()     // Catch: java.lang.Throwable -> Lcd
            int r0 = r0.getLayoutDirection()     // Catch: java.lang.Throwable -> Lcd
            if (r0 != r5) goto L72
            r0 = 1
            goto L73
        L72:
            r0 = 0
        L73:
            r8.LIZJ = r0     // Catch: java.lang.Throwable -> Lcd
            java.util.List<java.lang.ref.WeakReference<com.bytedance.bdp.appbase.base.language.LanguageChangeListener>> r0 = r8.LIZ     // Catch: java.lang.Throwable -> Lcd
            java.util.Iterator r6 = r0.iterator()     // Catch: java.lang.Throwable -> Lcd
        L7b:
            boolean r0 = r6.hasNext()     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto Lcb
            java.lang.Object r0 = r6.next()     // Catch: java.lang.Throwable -> Lcd
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0     // Catch: java.lang.Throwable -> Lcd
            java.lang.Object r4 = r0.get()     // Catch: java.lang.Throwable -> Lcd
            com.bytedance.bdp.appbase.base.language.LanguageChangeListener r4 = (com.bytedance.bdp.appbase.base.language.LanguageChangeListener) r4     // Catch: java.lang.Throwable -> Lcd
            if (r4 != 0) goto La2
            r6.remove()     // Catch: java.lang.Throwable -> Lcd
            boolean r0 = com.bytedance.bdp.appbase.debug.DebugUtil.DEBUGLOG     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto L7b
            java.lang.String r2 = "LocaleManager"
            java.lang.Object[] r1 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = "recycle refer"
            r1[r7] = r0     // Catch: java.lang.Throwable -> Lcd
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r2, r1)     // Catch: java.lang.Throwable -> Lcd
            goto L7b
        La2:
            boolean r0 = com.bytedance.bdp.appbase.debug.DebugUtil.DEBUGLOG     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto Lc7
            java.lang.String r3 = "LocaleManager"
            java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> Lcd
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = "listener:"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lcd
            java.lang.Class r0 = r4.getClass()     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Throwable -> Lcd
            r1.append(r0)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lcd
            r2[r7] = r0     // Catch: java.lang.Throwable -> Lcd
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r3, r2)     // Catch: java.lang.Throwable -> Lcd
        Lc7:
            r4.onLanguageChange()     // Catch: java.lang.Throwable -> Lcd
            goto L7b
        Lcb:
            monitor-exit(r8)
            return
        Lcd:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.base.language.LocaleManager.notifyLangChange(android.content.Context, java.util.Locale, boolean):void");
    }
}
