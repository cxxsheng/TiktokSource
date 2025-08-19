package com.ttnet.org.chromium.net;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.net.CronetEngine;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes41.dex */
public abstract class CronetProvider {
    public static final String TAG = "CronetProvider";
    public final Context mContext;

    public static void logReflectiveOperationException(String str, boolean z, Exception exc) {
    }

    public abstract CronetEngine.Builder createBuilder(boolean z);

    public abstract String getName();

    public abstract String getVersion();

    public abstract boolean isEnabled();

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[class=");
        sb.append(getClass().getName());
        sb.append(", name=");
        sb.append(getName());
        sb.append(", version=");
        sb.append(getVersion());
        sb.append(", enabled=");
        sb.append(isEnabled());
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public CronetProvider(Context context) {
        if (context != null) {
            this.mContext = context;
            return;
        }
        throw new IllegalArgumentException("Context must not be null");
    }

    public static List<CronetProvider> getAllProviders(Context context) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        addCronetProviderImplByClassName(context, "com.ttnet.org.chromium.net.impl.NativeCronetProvider", linkedHashSet, false);
        return Collections.unmodifiableList(new ArrayList(linkedHashSet));
    }

    public static boolean addCronetProviderFromResourceFile(Context context, Set<CronetProvider> set) {
        String string;
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "CronetProviderClassName", "string", context.getPackageName());
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier == 0 || (string = context.getResources().getString(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier)) == null || string.equals("com.google.android.gms.net.PlayServicesCronetProvider") || string.equals("com.google.android.gms.net.GmsCoreCronetProvider") || string.equals("com.ttnet.org.chromium.net.impl.JavaCronetProvider") || string.equals("com.ttnet.org.chromium.net.impl.NativeCronetProvider")) {
            return false;
        }
        addCronetProviderImplByClassName(context, string, set, true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean addCronetProviderImplByClassName(Context context, String str, Set<CronetProvider> set, boolean z) {
        try {
            set.add(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(context.getClassLoader(), str).asSubclass(CronetProvider.class).getConstructor(Context.class).newInstance(context));
            return true;
        } catch (ClassNotFoundException e) {
            logReflectiveOperationException(str, z, e);
            return false;
        } catch (IllegalAccessException e2) {
            logReflectiveOperationException(str, z, e2);
            return false;
        } catch (InstantiationException e3) {
            logReflectiveOperationException(str, z, e3);
            return false;
        } catch (NoSuchMethodException e4) {
            logReflectiveOperationException(str, z, e4);
            return false;
        } catch (InvocationTargetException e5) {
            logReflectiveOperationException(str, z, e5);
            return false;
        }
    }
}
