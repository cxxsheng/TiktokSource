package com.ss.cast.discovery.mdns;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Logger;
import com.byted.cast.common.api.ILibraryLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.cast.discovery.mdns.nsdhelper.NsdHelper;

/* loaded from: classes43.dex */
public class NsdFactory {

    public enum Type {
        TypeNsdManager,
        TypeDnssd,
        TypeJmDNS
    }

    /* renamed from: com.ss.cast.discovery.mdns.NsdFactory$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$cast$discovery$mdns$NsdFactory$Type;

        static {
            int[] iArr = new int[Type.values().length];
            $SwitchMap$com$ss$cast$discovery$mdns$NsdFactory$Type = iArr;
            try {
                iArr[Type.TypeNsdManager.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.cas.dis.md.NsdFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$cast$discovery$mdns$NsdFactory$Type[Type.TypeDnssd.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.cas.dis.md.NsdFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$cast$discovery$mdns$NsdFactory$Type[Type.TypeJmDNS.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.cas.dis.md.NsdFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static INsdHelper createNsdHelper(Type type, Context context, NsdListener nsdListener, String str, ILibraryLoader iLibraryLoader) {
        return createNsdHelper(type, context, null, nsdListener, str, iLibraryLoader);
    }

    public static INsdHelper createNsdHelper(Type type, Context context, ContextManager.CastContext castContext, NsdListener nsdListener, String str, ILibraryLoader iLibraryLoader) {
        Type type2 = type;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createNsdHelper, type:");
        sb.append(type2);
        sb.append(", linkName:");
        sb.append(str);
        Logger.i("NsdFactory", StringBuilderCache.release(sb));
        if (Build.VERSION.SDK_INT >= 31 && type2 != Type.TypeJmDNS) {
            type2 = Type.TypeNsdManager;
            Logger.i("NsdFactory", "createNsdHelper, API LEVEL >= 31, change to NsdManager");
        }
        int i = AnonymousClass1.$SwitchMap$com$ss$cast$discovery$mdns$NsdFactory$Type[type2.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                try {
                    return (INsdHelper) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.byted.cast.jmdns.JmDNSHelper").getConstructor(Context.class, NsdListener.class, String.class).newInstance(context, nsdListener, str);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.cas.dis.md.NsdFactory", "createNsdHelper", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("jmdns library load failed:");
                    sb2.append(e.getMessage());
                    Logger.w("NsdFactory", StringBuilderCache.release(sb2));
                    return NsdHelper.createInstance(context, castContext, nsdListener, str);
                }
            }
            try {
                return (INsdHelper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.byted.cast.dnssd.helper.DnssdHelper").getMethod("createInstance", Context.class, ContextManager.CastContext.class, NsdListener.class, String.class, ILibraryLoader.class, IDnssdLogger.class), null, new Object[]{context, castContext, nsdListener, str, iLibraryLoader, new MDnsLogger()});
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.cas.dis.md.NsdFactory", "createNsdHelper", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("dnssd library load failed:");
                sb3.append(e2.getMessage());
                Logger.w("NsdFactory", StringBuilderCache.release(sb3));
                return NsdHelper.createInstance(context, castContext, nsdListener, str);
            }
        }
        return NsdHelper.createInstance(context, castContext, nsdListener, str);
    }
}
