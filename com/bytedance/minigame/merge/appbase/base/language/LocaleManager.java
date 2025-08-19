package com.bytedance.minigame.merge.appbase.base.language;

import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes4.dex */
public class LocaleManager {
    public static volatile LocaleManager sInstance;
    public Locale currentHostSetLocale;
    public volatile boolean isRTL;
    public List<WeakReference<LanguageChangeListener>> listeners = new LinkedList();

    public Locale getCurrentHostSetLocale() {
        return this.currentHostSetLocale;
    }

    public boolean isRTL() {
        return this.isRTL;
    }

    public static LocaleManager getInst() {
        if (sInstance == null) {
            synchronized (LocaleManager.class) {
                if (sInstance == null) {
                    sInstance = new LocaleManager();
                }
            }
        }
        return sInstance;
    }

    public String getCurrentLang(Context context) {
        Locale currentLocale = getCurrentLocale(context);
        if (currentLocale == null) {
            return null;
        }
        return currentLocale.getLanguage();
    }

    public Locale getCurrentLocale(Context context) {
        Locale locale = this.currentHostSetLocale;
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

    public static boolean isRTL(Context context) {
        if (context == null || context.getResources().getConfiguration().getLayoutDirection() != 1) {
            return false;
        }
        return true;
    }

    private boolean contains(LanguageChangeListener languageChangeListener) {
        Iterator<WeakReference<LanguageChangeListener>> it = this.listeners.iterator();
        while (it.hasNext()) {
            LanguageChangeListener languageChangeListener2 = it.next().get();
            if (languageChangeListener2 == null) {
                it.remove();
                AppBrandLogger.d("LocaleManager", "recycle refer");
            }
            if (languageChangeListener2 == languageChangeListener) {
                return true;
            }
        }
        return false;
    }

    public boolean isInCNLang(Context context) {
        try {
            return TextUtils.equals(Locale.CHINESE.getLanguage(), getCurrentLocale(context).getLanguage());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.app.ba.lan7.loc58", "isincnlan8", "java/lang/Throwable", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("LocaleManager", "isInCNLang", th);
            return true;
        }
    }

    public synchronized void unreigsterLangChangeListener(LanguageChangeListener languageChangeListener) {
        if (languageChangeListener == null) {
            return;
        }
        Iterator<WeakReference<LanguageChangeListener>> it = this.listeners.iterator();
        while (it.hasNext()) {
            LanguageChangeListener languageChangeListener2 = it.next().get();
            if (languageChangeListener2 == null) {
                it.remove();
                AppBrandLogger.d("LocaleManager", "recycle refer");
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
        if (contains(languageChangeListener)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerLangChangeListener:");
        sb.append(languageChangeListener.getClass().getSimpleName());
        AppBrandLogger.d("LocaleManager", StringBuilderCache.release(sb));
        WeakReference<LanguageChangeListener> weakReference = new WeakReference<>(languageChangeListener);
        if (z) {
            this.listeners.add(0, weakReference);
        } else {
            this.listeners.add(weakReference);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a A[Catch: all -> 0x00ae, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:10:0x0019, B:11:0x0064, B:13:0x006a, B:15:0x0078, B:16:0x0087), top: B:22:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void notifyLangChange(android.content.Context r9, java.util.Locale r10, boolean r11) {
        /*
            r8 = this;
            monitor-enter(r8)
            if (r11 != 0) goto L19
            java.util.Locale r0 = r8.currentHostSetLocale     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto L19
            java.lang.String r1 = r10.toString()     // Catch: java.lang.Throwable -> Lae
            java.util.Locale r0 = r8.currentHostSetLocale     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lae
            boolean r0 = android.text.TextUtils.equals(r1, r0)     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto L19
            monitor-exit(r8)
            return
        L19:
            r8.currentHostSetLocale = r10     // Catch: java.lang.Throwable -> Lae
            java.lang.String r3 = "LocaleManager"
            r5 = 1
            java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> Lae
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = "notifyLangChange:"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lae
            r1.append(r10)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lae
            r7 = 0
            r2[r7] = r0     // Catch: java.lang.Throwable -> Lae
            com.tt.miniapphost.AppBrandLogger.d(r3, r2)     // Catch: java.lang.Throwable -> Lae
            android.content.Context r4 = r9.getApplicationContext()     // Catch: java.lang.Throwable -> Lae
            com.bytedance.minigame.merge.appbase.base.language.LanguageUtils.updateResourceLocale(r4)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r3 = "LocaleManager"
            java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> Lae
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = "isRTL:"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lae
            boolean r0 = r8.isRTL     // Catch: java.lang.Throwable -> Lae
            r1.append(r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lae
            r2[r7] = r0     // Catch: java.lang.Throwable -> Lae
            com.tt.miniapphost.AppBrandLogger.d(r3, r2)     // Catch: java.lang.Throwable -> Lae
            boolean r0 = isRTL(r4)     // Catch: java.lang.Throwable -> Lae
            r8.isRTL = r0     // Catch: java.lang.Throwable -> Lae
            java.util.List<java.lang.ref.WeakReference<com.bytedance.minigame.merge.appbase.base.language.LanguageChangeListener>> r0 = r8.listeners     // Catch: java.lang.Throwable -> Lae
            java.util.Iterator r6 = r0.iterator()     // Catch: java.lang.Throwable -> Lae
        L64:
            boolean r0 = r6.hasNext()     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto Lac
            java.lang.Object r0 = r6.next()     // Catch: java.lang.Throwable -> Lae
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0     // Catch: java.lang.Throwable -> Lae
            java.lang.Object r4 = r0.get()     // Catch: java.lang.Throwable -> Lae
            com.bytedance.minigame.merge.appbase.base.language.LanguageChangeListener r4 = (com.bytedance.minigame.merge.appbase.base.language.LanguageChangeListener) r4     // Catch: java.lang.Throwable -> Lae
            if (r4 != 0) goto L87
            r6.remove()     // Catch: java.lang.Throwable -> Lae
            java.lang.String r2 = "LocaleManager"
            java.lang.Object[] r1 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = "recycle refer"
            r1[r7] = r0     // Catch: java.lang.Throwable -> Lae
            com.tt.miniapphost.AppBrandLogger.d(r2, r1)     // Catch: java.lang.Throwable -> Lae
            goto L64
        L87:
            java.lang.String r3 = "LocaleManager"
            java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> Lae
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = "listener:"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.Class r0 = r4.getClass()     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Throwable -> Lae
            r1.append(r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lae
            r2[r7] = r0     // Catch: java.lang.Throwable -> Lae
            com.tt.miniapphost.AppBrandLogger.d(r3, r2)     // Catch: java.lang.Throwable -> Lae
            r4.onLanguageChange()     // Catch: java.lang.Throwable -> Lae
            goto L64
        Lac:
            monitor-exit(r8)
            return
        Lae:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.appbase.base.language.LocaleManager.notifyLangChange(android.content.Context, java.util.Locale, boolean):void");
    }
}
