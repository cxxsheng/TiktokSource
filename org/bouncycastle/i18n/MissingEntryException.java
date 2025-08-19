package org.bouncycastle.i18n;

import com.bytedance.memoryx.StringBuilderCache;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.Locale;

/* loaded from: classes32.dex */
public class MissingEntryException extends RuntimeException {
    public String debugMsg;
    public final String key;
    public final ClassLoader loader;
    public final Locale locale;
    public final String resource;

    public MissingEntryException(String str, String str2, String str3, Locale locale, ClassLoader classLoader) {
        super(str);
        this.resource = str2;
        this.key = str3;
        this.locale = locale;
        this.loader = classLoader;
    }

    public MissingEntryException(String str, Throwable th, String str2, String str3, Locale locale, ClassLoader classLoader) {
        super(str, th);
        this.resource = str2;
        this.key = str3;
        this.locale = locale;
        this.loader = classLoader;
    }

    public ClassLoader getClassLoader() {
        return this.loader;
    }

    public String getDebugMsg() {
        if (this.debugMsg == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can not find entry ");
            sb.append(this.key);
            sb.append(" in resource file ");
            sb.append(this.resource);
            sb.append(" for the locale ");
            sb.append(this.locale);
            sb.append(".");
            this.debugMsg = StringBuilderCache.release(sb);
            ClassLoader classLoader = this.loader;
            if (classLoader instanceof URLClassLoader) {
                URL[] uRLs = ((URLClassLoader) classLoader).getURLs();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.debugMsg);
                sb2.append(" The following entries in the classpath were searched: ");
                this.debugMsg = StringBuilderCache.release(sb2);
                for (int i = 0; i != uRLs.length; i++) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(this.debugMsg);
                    sb3.append(uRLs[i]);
                    sb3.append(" ");
                    this.debugMsg = StringBuilderCache.release(sb3);
                }
            }
        }
        return this.debugMsg;
    }

    public String getKey() {
        return this.key;
    }

    public Locale getLocale() {
        return this.locale;
    }

    public String getResource() {
        return this.resource;
    }
}
