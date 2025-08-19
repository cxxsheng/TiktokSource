package com.bytedance.dataplatform;

import X.C0IJC;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class LocalABCache implements Serializable {
    public static final C0IJC Companion = new C0IJC();
    public static final String[] UN_DELETE_PATHS = {"lib", "LocalABCache"};
    public static final long serialVersionUID = 1;
    public final Map<String, String> data;
    public final String path;

    public final void clear() throws Throwable {
        this.data.clear();
        LIZIZ();
    }

    public final void LIZIZ() throws Throwable {
        ObjectOutputStream objectOutputStream;
        ObjectOutputStream objectOutputStream2 = null;
        try {
            try {
                try {
                    File file = new File(this.path);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_deleteOnExit(file);
                    File parentFile = file.getParentFile();
                    if (!parentFile.exists()) {
                        parentFile.mkdirs();
                    }
                    objectOutputStream = new ObjectOutputStream(new FileOutputStream(this.path));
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
                if (objectOutputStream2 != null) {
                }
                throw th;
            }
            try {
                objectOutputStream.writeObject(this);
                objectOutputStream.flush();
                objectOutputStream.close();
            } catch (Exception e2) {
                e = e2;
                objectOutputStream2 = objectOutputStream;
                CatcherTrace.reportThrowable(e, "c.b.dataplatform.LocalABCache", "sa", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (objectOutputStream2 != null) {
                    objectOutputStream2.close();
                }
            } catch (Throwable th2) {
                th = th2;
                objectOutputStream2 = objectOutputStream;
                try {
                    objectOutputStream2.close();
                    throw th;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.dataplatform.LocalABCache", "sa", "java/lang/Exception", ProfileManager.VERSION);
                    throw th;
                }
            }
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.b.dataplatform.LocalABCache", "sa", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void remove(String str) throws Throwable {
        this.data.remove(str);
        LIZIZ();
    }

    public final void clearAppData(Context context) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        Intrinsics.checkExpressionValueIsNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "context.filesDir");
        File parentFile = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath()).getParentFile();
        if (parentFile != null) {
            LIZ(parentFile, AFLambdaS363S0000000_10.get$arr$(14));
        }
    }

    public final String getString(String str, String str2) {
        String str3 = this.data.get(str);
        if (str3 != null) {
            return str3;
        }
        return str2;
    }

    public final void putString(String str, String str2) throws Throwable {
        this.data.put(str, str2);
        LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(File file, final Function1 function1) {
        FileFilter fileFilter;
        if (file.isFile()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            return;
        }
        if (function1 != 0) {
            fileFilter = new FileFilter() { // from class: X.0IJD
                @Override // java.io.FileFilter
                public final /* synthetic */ boolean accept(File file2) {
                    Object objInvoke = function1.invoke(file2);
                    Intrinsics.checkExpressionValueIsNotNull(objInvoke, "invoke(...)");
                    return ((Boolean) objInvoke).booleanValue();
                }
            };
        } else {
            fileFilter = function1;
        }
        File[] fileArrListFiles = file.listFiles(fileFilter);
        if (fileArrListFiles == null) {
            return;
        }
        for (File it : fileArrListFiles) {
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            LIZ(it, function1);
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0040: IF  (r2 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:43:? (LINE:33882176), block:B:20:0x0040 */
    @JvmStatic
    public static final LocalABCache get(Context context, String str) throws IOException {
        ObjectInputStream objectInputStream;
        ObjectInputStream objectInputStream2;
        Object object;
        Companion.getClass();
        try {
            try {
                objectInputStream = new ObjectInputStream(new FileInputStream(C0IJC.LIZ(context, str)));
                try {
                    object = objectInputStream.readObject();
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.b.dataplatform.LocalABCache$Companion", "g", "java/lang/Exception", ProfileManager.VERSION);
                    if (objectInputStream != null) {
                        try {
                            objectInputStream.close();
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.dataplatform.LocalABCache$Companion", "g", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    return new LocalABCache(context, str, null);
                }
            } catch (Throwable th) {
                if (objectInputStream2 != null) {
                    try {
                        objectInputStream2.close();
                        throw th;
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.dataplatform.LocalABCache$Companion", "g", "java/lang/Exception", ProfileManager.VERSION);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            objectInputStream = null;
        } catch (Throwable th2) {
            throw th2;
        }
        if (object != null) {
            LocalABCache localABCache = (LocalABCache) object;
            try {
                objectInputStream.close();
            } catch (Exception e5) {
                CatcherTrace.reportThrowable(e5, "c.b.dataplatform.LocalABCache$Companion", "g", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (localABCache != null) {
                return localABCache;
            }
            return new LocalABCache(context, str, null);
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.dataplatform.LocalABCache");
    }

    public LocalABCache(Context context, String str, DefaultConstructorMarker defaultConstructorMarker) {
        Companion.getClass();
        this.path = C0IJC.LIZ(context, str);
        this.data = new HashMap();
    }
}
