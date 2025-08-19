package com.bytedance.storagehandler;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.storagehandlerapi.StorageCheckListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes21.dex */
public class StorageFilter {
    public static final Object LIZ;
    public static volatile List<StorageCheckListener> LIZIZ;

    public static native void configStack(int i, boolean z);

    public static native void init(String str);

    public static native void test();

    static {
        ByteHook.init();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("storagehandlerlib");
        LIZ = new Object();
    }

    public static boolean onMkdir(String str) {
        List<StorageCheckListener> list = LIZIZ;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                StorageCheckListener storageCheckListener = (StorageCheckListener) it.next();
                if (storageCheckListener != null) {
                    storageCheckListener.LJII();
                }
            }
            return true;
        }
        return true;
    }

    public static boolean onOpen(String str) {
        List<StorageCheckListener> list = LIZIZ;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                StorageCheckListener storageCheckListener = (StorageCheckListener) it.next();
                if (storageCheckListener != null) {
                    storageCheckListener.onOpen();
                }
            }
            return true;
        }
        return true;
    }

    public static void LIZ(Context context) {
        String packageName = context.getPackageName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(".*");
        sb.append(packageName.replaceAll("\\.", "\\\\."));
        sb.append(".*/lib/.*\\.so$");
        init(StringBuilderCache.release(sb));
    }

    public static boolean onDelete(String str) {
        List<StorageCheckListener> list = LIZIZ;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                StorageCheckListener storageCheckListener = (StorageCheckListener) it.next();
                if (storageCheckListener != null && !storageCheckListener.LIZJ(str)) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public static boolean onMkdirNative(String str, String str2) {
        List<StorageCheckListener> list = LIZIZ;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                StorageCheckListener storageCheckListener = (StorageCheckListener) it.next();
                if (storageCheckListener != null) {
                    storageCheckListener.LJ();
                }
            }
            return true;
        }
        return true;
    }

    public static boolean onMkfifoNative(String str, String str2) {
        List<StorageCheckListener> list = LIZIZ;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                StorageCheckListener storageCheckListener = (StorageCheckListener) it.next();
                if (storageCheckListener != null) {
                    storageCheckListener.LJFF();
                }
            }
            return true;
        }
        return true;
    }

    public static boolean onOpenNative(String str, String str2) {
        List<StorageCheckListener> list = LIZIZ;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                StorageCheckListener storageCheckListener = (StorageCheckListener) it.next();
                if (storageCheckListener != null) {
                    storageCheckListener.LIZIZ();
                }
            }
            return true;
        }
        return true;
    }

    public static boolean onDeleteNative(String str, String str2) {
        List<StorageCheckListener> list = LIZIZ;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                StorageCheckListener storageCheckListener = (StorageCheckListener) it.next();
                if (storageCheckListener != null && !storageCheckListener.LIZLLL(str, str2)) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public static boolean onLinkNative(String str, String str2, String str3) {
        List<StorageCheckListener> list = LIZIZ;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                StorageCheckListener storageCheckListener = (StorageCheckListener) it.next();
                if (storageCheckListener != null) {
                    storageCheckListener.LJIIIIZZ();
                }
            }
            return true;
        }
        return true;
    }

    public static boolean onRenameNative(String str, String str2, String str3) {
        List<StorageCheckListener> list = LIZIZ;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                StorageCheckListener storageCheckListener = (StorageCheckListener) it.next();
                if (storageCheckListener != null) {
                    storageCheckListener.LJI();
                }
            }
            return true;
        }
        return true;
    }

    public static void onIntercepted(String str, String str2, String str3, int i, int i2) {
        boolean z;
        List<StorageCheckListener> list = LIZIZ;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                StorageCheckListener storageCheckListener = (StorageCheckListener) it.next();
                if (storageCheckListener != null) {
                    StorageCheckListener.Operate operate = StorageCheckListener.Operate.values()[i];
                    if (i2 >= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    storageCheckListener.LIZ(str, str3, operate, z);
                }
            }
        }
    }
}
