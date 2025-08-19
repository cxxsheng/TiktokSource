package com.ss.android.ugc.tools.utils;

import O.O;
import X.C1257840ijD;
import X.C1894850zIe;
import X.InterfaceC1882830yzG;
import X.InterfaceC1893020zFh;
import X.InterfaceC503160JhX;
import Y.ACallableS22S1100000_37;
import Y.AContinuationS300S0200000_12;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import android.webkit.MimeTypeMap;
import androidx.exifinterface.media.ExifInterface;
import bolts.Task;
import bytedance.io.BdFileSystem;
import bytedance.io.BdMediaFileSystem;
import bytedance.util.BdFileUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.com.ss.android.ugc.aweme.utils.CompatibleExifInterface;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class FileAdapterUtils {
    public static final FileAdapterUtils LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C1257840ijD LIZJ;
    public static final C1257840ijD LIZLLL;
    public static final C1257840ijD LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;
    public static final C1257840ijD LJII;
    public static final C1257840ijD LJIIIIZZ;
    public static final C1257840ijD LJIIIZ;
    public static final LruCache<String, String> LJIIJ;
    public static final LruCache<String, String> LJIIJJI;
    public static final LruCache<String, Boolean> LJIIL;
    public static final String LJIILIIL;
    public static boolean LJIILJJIL;

    public interface IExtraImageMimeTypeProvider {
        String[] provideExtraImageSuffixArray();
    }

    public interface IMediaMimeTypeParser {
        String getMimeType(String str, String str2);
    }

    public final Application LJ() {
        return (Application) LIZJ.getValue(this, LIZIZ[0]);
    }

    public final InterfaceC1893020zFh LJIILLIIL() {
        return (InterfaceC1893020zFh) LIZLLL.getValue(this, LIZIZ[1]);
    }

    @JvmStatic
    public static final boolean LJIL() {
        FileAdapterUtils fileAdapterUtils = LIZ;
        fileAdapterUtils.getClass();
        InterfaceC1882830yzG interfaceC1882830yzG = (InterfaceC1882830yzG) LJ.getValue(fileAdapterUtils, LIZIZ[2]);
        if (interfaceC1882830yzG != null) {
            return interfaceC1882830yzG.enableAndroidUriPath();
        }
        return true;
    }

    @JvmStatic
    public static final void LJJI() {
        if (LIZ.LJ() != null) {
        } else {
            throw new IllegalArgumentException("invalid application info to set AdapterAndroidRUtils.application");
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(FileAdapterUtils.class, "application", "getApplication()Landroid/app/Application;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(FileAdapterUtils.class, "reportCallback", "getReportCallback()Lcom/ss/android/ugc/tools/utils/FileAdapterUtils$FileAdapterAndroidRErrorInfoReportCallback;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(FileAdapterUtils.class, "fileAdapterConfig", "getFileAdapterConfig()Lcom/ss/android/ugc/tools/utils/FileAdapterUtils$IFileAdapterConfig;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(FileAdapterUtils.class, "applicationProviderLazy", "getApplicationProviderLazy()Lcom/ss/android/ugc/tools/utils/FileAdapterUtils$ApplicationProvider;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(FileAdapterUtils.class, "extraImageMimeTypeProvider", "getExtraImageMimeTypeProvider()Lcom/ss/android/ugc/tools/utils/FileAdapterUtils$IExtraImageMimeTypeProvider;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(FileAdapterUtils.class, "mediaMimeTypeParser", "getMediaMimeTypeParser()Lcom/ss/android/ugc/tools/utils/FileAdapterUtils$IMediaMimeTypeParser;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6};
        LIZ = new FileAdapterUtils();
        LIZJ = new C1257840ijD(AFLambdaS335S0000000_37.get$arr$(770));
        LIZLLL = new C1257840ijD(AFLambdaS335S0000000_37.get$arr$(775));
        LJ = new C1257840ijD(AFLambdaS335S0000000_37.get$arr$(773));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(769));
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(879));
        LJII = new C1257840ijD(AFLambdaS335S0000000_37.get$arr$(771));
        LJIIIIZZ = new C1257840ijD(AFLambdaS335S0000000_37.get$arr$(772));
        LJIIIZ = new C1257840ijD(AFLambdaS335S0000000_37.get$arr$(774));
        LJIIJ = new LruCache<>(CameraPositionSearchWaitTime.DEFAULT);
        LJIIJJI = new LruCache<>(CameraPositionSearchWaitTime.DEFAULT);
        LJIIL = new LruCache<>(CameraPositionSearchWaitTime.DEFAULT);
        LJIILIIL = "MIME_TYPE_NULL_VALUE";
    }

    @JvmStatic
    public static final boolean LIZ(String str) {
        if (str != null) {
            LIZ.getClass();
            for (String str2 : (String[]) LJFF.getValue()) {
                if (StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) str2, true)) {
                    return true;
                }
            }
            LIZ.getClass();
            for (String str3 : (String[]) LJI.getValue()) {
                if (StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) str3, true)) {
                    return true;
                }
            }
        }
        return false;
    }

    @JvmStatic
    public static final long LJFF(String str) {
        LJJI();
        try {
            if (LJIJJLI(str)) {
                return BdMediaFileSystem.getLength(LIZ.LJ(), Uri.parse(str));
            }
            return new File(str).length();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.fil3", "gfilen", "java/lang/Exception", ProfileManager.VERSION);
            return 0L;
        }
    }

    @JvmStatic
    public static final Uri LJII(String str) {
        if (LJIJJLI(str)) {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            return uri;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(str);
        Uri uri2 = Uri.parse(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
        return uri2;
    }

    @JvmStatic
    public static final String LJIIJ(MediaModel mediaModel) {
        if (mediaModel != null) {
            if (LJIJJLI(mediaModel.getFileLocalUriPath())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
                sb.append(File.separator);
                sb.append(mediaModel.getRelativePath());
                sb.append(mediaModel.getFileName());
                return StringBuilderCache.release(sb);
            }
            String fileLocalUriPath = mediaModel.getFileLocalUriPath();
            Intrinsics.checkNotNull(fileLocalUriPath);
            return fileLocalUriPath;
        }
        return "";
    }

    @JvmStatic
    public static final String LJIIJJI(String str) {
        LJJI();
        try {
            if (LJIJJLI(str)) {
                FileAdapterUtils fileAdapterUtils = LIZ;
                Intrinsics.checkNotNull(str);
                return fileAdapterUtils.LJIILL(str);
            }
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(LJIILIIL(str, false));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.fil3", "gmedfimimty", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @JvmStatic
    public static final boolean LJIJI(MediaModel mediaModel) {
        if (mediaModel == null) {
            return false;
        }
        if (LIZ(LJIILIIL(mediaModel.getFileLocalUriPath(), false)) && LIZ(mediaModel.getMimeType())) {
            return true;
        }
        return LJIJ(mediaModel.getFileLocalUriPath(), true);
    }

    @JvmStatic
    public static final String LJI(String str) {
        if (StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) "image", true)) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"image/"}, false, 0, 6, (Object) null);
            if (listSplit$default.size() > 1) {
                return (String) listSplit$default.get(1);
            }
            return "";
        }
        if (StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) UGCMonitor.TYPE_VIDEO, true)) {
            List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"video/"}, false, 0, 6, (Object) null);
            if (listSplit$default2.size() > 1) {
                return (String) listSplit$default2.get(1);
            }
            return "";
        }
        return "";
    }

    @JvmStatic
    public static final boolean LJIJJLI(String str) {
        String scheme;
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                scheme = uri.getScheme();
            } else {
                scheme = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.fil3", "ismeduripat", "java/lang/Exception", ProfileManager.VERSION);
            FileAdapterUtils fileAdapterUtils = LIZ;
            InterfaceC1893020zFh interfaceC1893020zFhLJIILLIIL = fileAdapterUtils.LJIILLIIL();
            if (interfaceC1893020zFhLJIILLIIL != null) {
                interfaceC1893020zFhLJIILLIIL.monitorMsg(0, O.C("path:", str, ", ", Log.getStackTraceString(e)));
            }
            InterfaceC1893020zFh interfaceC1893020zFhLJIILLIIL2 = fileAdapterUtils.LJIILLIIL();
            if (interfaceC1893020zFhLJIILLIIL2 != null) {
                interfaceC1893020zFhLJIILLIIL2.toolsLog(0, O.C("path:", str, ", ", Log.getStackTraceString(e)));
            }
        }
        if (Intrinsics.areEqual(MiPushMessage.KEY_CONTENT, scheme)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIILL(java.lang.String r8) {
        /*
            r7 = this;
            boolean r0 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LJIILJJIL
            java.lang.String r6 = ""
            if (r0 == 0) goto L29
            android.util.LruCache<java.lang.String, java.lang.String> r0 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LJIIJJI
            java.lang.Object r5 = r0.get(r8)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L11
            r5 = r6
        L11:
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)
            if (r0 != 0) goto L1f
            java.lang.String r0 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LJIILIIL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L2a
        L1f:
            android.util.LruCache<java.lang.String, java.lang.String> r0 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LJIIJ
            java.lang.Object r5 = r0.get(r8)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L2a
        L29:
            r5 = r6
        L2a:
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)
            if (r0 == 0) goto L69
            android.app.Application r1 = r7.LJ()     // Catch: java.lang.Exception -> L4c
            android.net.Uri r0 = android.net.Uri.parse(r8)     // Catch: java.lang.Exception -> L4c
            java.lang.String r0 = bytedance.io.BdMediaFileSystem.getMimeType(r1, r0)     // Catch: java.lang.Exception -> L4c
            if (r0 != 0) goto L4a
            java.lang.String r5 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LJIILIIL     // Catch: java.lang.Exception -> L4c
        L40:
            boolean r0 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LJIILJJIL     // Catch: java.lang.Exception -> L4c
            if (r0 == 0) goto L69
            android.util.LruCache<java.lang.String, java.lang.String> r0 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LJIIJ     // Catch: java.lang.Exception -> L4c
            r0.put(r8, r5)     // Catch: java.lang.Exception -> L4c
            goto L69
        L4a:
            r5 = r0
            goto L40
        L4c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.t.ut.fil3"
            java.lang.String r2 = "gmimtythrca"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            X.0zFh r2 = r7.LJIILLIIL()
            if (r2 == 0) goto L69
            java.lang.String r0 = "file path:"
            java.lang.String r1 = O.O.C(r0, r8)
            r0 = -10
            r2.toolsLog(r0, r1)
        L69:
            java.lang.String r0 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LJIILIIL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L72
            return r6
        L72:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.utils.FileAdapterUtils.LJIILL(java.lang.String):java.lang.String");
    }

    @JvmStatic
    public static final ExifInterface LJIIIIZZ(String str) {
        FileAdapterUtils fileAdapterUtils = LIZ;
        Application applicationLJ = fileAdapterUtils.LJ();
        InterfaceC1893020zFh interfaceC1893020zFhLJIILLIIL = fileAdapterUtils.LJIILLIIL();
        LJJI();
        try {
            if (LJIJJLI(str) && Build.VERSION.SDK_INT >= 24) {
                return new ExifInterface(BdFileSystem.LJIIIIZZ(applicationLJ, Uri.parse(str)).getFileDescriptor());
            }
            if (str != null) {
                return new ExifInterface(str);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.fil10", "gmedexi3int10foanxarb", "java/lang/Exception", ProfileManager.VERSION);
            if (interfaceC1893020zFhLJIILLIIL != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("path:");
                sb.append(str);
                sb.append(", ");
                sb.append(Log.getStackTraceString(e));
                interfaceC1893020zFhLJIILLIIL.monitorMsg(1, StringBuilderCache.release(sb));
            }
            if (interfaceC1893020zFhLJIILLIIL != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("path:");
                sb2.append(str);
                sb2.append(", ");
                sb2.append(Log.getStackTraceString(e));
                interfaceC1893020zFhLJIILLIIL.toolsLog(1, StringBuilderCache.release(sb2));
                return null;
            }
            return null;
        } catch (OutOfMemoryError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.fil10", "gmedexi3int10foanxarb", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            if (interfaceC1893020zFhLJIILLIIL != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("path: ");
                sb3.append(str);
                sb3.append(", out of memory error");
                interfaceC1893020zFhLJIILLIIL.monitorMsg(2, StringBuilderCache.release(sb3));
            }
            if (interfaceC1893020zFhLJIILLIIL != null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("path: ");
                sb4.append(str);
                sb4.append(", out of memory error");
                interfaceC1893020zFhLJIILLIIL.toolsLog(2, StringBuilderCache.release(sb4));
                return null;
            }
            return null;
        }
    }

    @JvmStatic
    public static final CompatibleExifInterface LJIIIZ(String str) {
        FileAdapterUtils fileAdapterUtils = LIZ;
        Application applicationLJ = fileAdapterUtils.LJ();
        InterfaceC1893020zFh interfaceC1893020zFhLJIILLIIL = fileAdapterUtils.LJIILLIIL();
        LJJI();
        try {
            if (LJIJJLI(str) && Build.VERSION.SDK_INT >= 24) {
                return new CompatibleExifInterface(BdFileSystem.LJIIIIZZ(applicationLJ, Uri.parse(str)).getFileDescriptor());
            }
            if (str != null) {
                return new CompatibleExifInterface(str);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.fil10", "gmedexi3int10foanxarbcom30", "java/lang/Exception", ProfileManager.VERSION);
            if (interfaceC1893020zFhLJIILLIIL != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("path:");
                sb.append(str);
                sb.append(", ");
                sb.append(Log.getStackTraceString(e));
                interfaceC1893020zFhLJIILLIIL.monitorMsg(1, StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("path:");
                sb2.append(str);
                sb2.append(", ");
                sb2.append(Log.getStackTraceString(e));
                interfaceC1893020zFhLJIILLIIL.toolsLog(1, StringBuilderCache.release(sb2));
                return null;
            }
            return null;
        } catch (OutOfMemoryError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.fil10", "gmedexi3int10foanxarbcom30", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            if (interfaceC1893020zFhLJIILLIIL != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("path: ");
                sb3.append(str);
                sb3.append(", out of memory error");
                interfaceC1893020zFhLJIILLIIL.monitorMsg(2, StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("path: ");
                sb4.append(str);
                sb4.append(", out of memory error");
                interfaceC1893020zFhLJIILLIIL.toolsLog(2, StringBuilderCache.release(sb4));
                return null;
            }
            return null;
        }
    }

    @JvmStatic
    public static final String LJIIL(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4 = false;
        String str3 = "";
        if (LJIILJJIL) {
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (!z3 && (str2 = LJIIJJI.get(str)) != null) {
                str3 = str2;
            }
        }
        String str4 = LJIILIIL;
        if (Intrinsics.areEqual(str3, str4)) {
            return null;
        }
        if (!StringsKt__StringsKt.isBlank(str3)) {
            return str3;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            LIZLLL(str, options);
            if (LJIILJJIL) {
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    LruCache<String, String> lruCache = LJIIJJI;
                    String str5 = options.outMimeType;
                    if (str5 != null) {
                        str4 = str5;
                    }
                    lruCache.put(str, str4);
                }
            }
            String str6 = options.outMimeType;
            if (str6 != null && str6.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z || Intrinsics.areEqual(str6, "application/octet-stream") || Intrinsics.areEqual(str6, "unknown")) {
                FileAdapterUtils fileAdapterUtils = LIZ;
                fileAdapterUtils.getClass();
                IMediaMimeTypeParser iMediaMimeTypeParser = (IMediaMimeTypeParser) LJIIIZ.getValue(fileAdapterUtils, LIZIZ[5]);
                if (iMediaMimeTypeParser != null && str != null) {
                    String mimeType = iMediaMimeTypeParser.getMimeType(str6, str);
                    if (mimeType == null || mimeType.length() == 0) {
                        z4 = true;
                    }
                    if (!z4 && !Intrinsics.areEqual(mimeType, "application/octet-stream")) {
                        if (!Intrinsics.areEqual(mimeType, "unknown")) {
                            return mimeType;
                        }
                    }
                }
            }
            return str6;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.t.ut.fil3", "gmedfimimtyfodecbit", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @JvmStatic
    public static final boolean LJIJ(String str, boolean z) {
        if (z) {
            return LIZ(LJIIL(str));
        }
        return LIZ(LJIILIIL(str, false));
    }

    @JvmStatic
    public static final boolean LJIIZILJ(String str, boolean z) {
        String strLJIILIIL = LJIILIIL(str, z);
        LIZ.getClass();
        for (String str2 : (String[]) LJI.getValue()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) strLJIILIIL, (CharSequence) str2, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0060 A[Catch: Exception -> 0x006c, TryCatch #2 {Exception -> 0x006c, blocks: (B:38:0x005b, B:40:0x0060, B:41:0x0063, B:43:0x0068), top: B:50:0x005b }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0068 A[Catch: Exception -> 0x006c, TRY_LEAVE, TryCatch #2 {Exception -> 0x006c, blocks: (B:38:0x005b, B:40:0x0060, B:41:0x0063, B:43:0x0068), top: B:50:0x005b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(java.io.FileInputStream r13, java.io.FileOutputStream r14) throws java.lang.Throwable {
        /*
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "copfistr1"
            java.lang.String r2 = "c.s.a.u.t.ut.fil3"
            r6 = 0
            r12 = 0
            java.nio.channels.FileChannel r7 = r13.getChannel()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3f
            java.nio.channels.FileChannel r12 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(r14)     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L38
            if (r7 == 0) goto L1d
            r8 = 0
            long r10 = r7.size()     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L38
            r7.transferTo(r8, r10, r12)     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L38
        L1d:
            r13.close()     // Catch: java.lang.Exception -> L2f
            if (r7 == 0) goto L25
            r7.close()     // Catch: java.lang.Exception -> L2f
        L25:
            r14.close()     // Catch: java.lang.Exception -> L2f
            if (r12 == 0) goto L2d
            r12.close()     // Catch: java.lang.Exception -> L2f
        L2d:
            r0 = 1
            return r0
        L2f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            return r6
        L34:
            r0 = move-exception
            r1 = r12
            r12 = r7
            goto L5b
        L38:
            r0 = move-exception
            r1 = r12
            r12 = r7
            goto L41
        L3c:
            r0 = move-exception
            r1 = r12
            goto L5b
        L3f:
            r0 = move-exception
            r1 = r12
        L41:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L5a
            r13.close()     // Catch: java.lang.Exception -> L55
            if (r12 == 0) goto L4c
            r12.close()     // Catch: java.lang.Exception -> L55
        L4c:
            r14.close()     // Catch: java.lang.Exception -> L55
            if (r1 == 0) goto L59
            r1.close()     // Catch: java.lang.Exception -> L55
            return r6
        L55:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
        L59:
            return r6
        L5a:
            r0 = move-exception
        L5b:
            r13.close()     // Catch: java.lang.Exception -> L6c
            if (r12 == 0) goto L63
            r12.close()     // Catch: java.lang.Exception -> L6c
        L63:
            r14.close()     // Catch: java.lang.Exception -> L6c
            if (r1 == 0) goto L6b
            r1.close()     // Catch: java.lang.Exception -> L6c
        L6b:
            throw r0
        L6c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.utils.FileAdapterUtils.LIZIZ(java.io.FileInputStream, java.io.FileOutputStream):boolean");
    }

    @JvmStatic
    public static final FileInputStream LJIILJJIL(int i, String str) {
        LJJI();
        try {
            if (LJIJJLI(str)) {
                return new FileInputStream(BdFileSystem.LJIIIIZZ(LIZ.LJ(), Uri.parse(str)).getFileDescriptor());
            }
            return new FileInputStream(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.fil3", "gmedurifiinpstr1", "java/lang/Exception", ProfileManager.VERSION);
            if ((e instanceof NullPointerException) && i <= 3) {
                return LJIILJJIL(i + 1, str);
            }
            FileAdapterUtils fileAdapterUtils = LIZ;
            InterfaceC1893020zFh interfaceC1893020zFhLJIILLIIL = fileAdapterUtils.LJIILLIIL();
            if (interfaceC1893020zFhLJIILLIIL != null) {
                interfaceC1893020zFhLJIILLIIL.monitorMsg(4, O.C("path:", str, ", ", Log.getStackTraceString(e)));
            }
            InterfaceC1893020zFh interfaceC1893020zFhLJIILLIIL2 = fileAdapterUtils.LJIILLIIL();
            if (interfaceC1893020zFhLJIILLIIL2 != null) {
                interfaceC1893020zFhLJIILLIIL2.toolsLog(4, O.C("path:", str, ", ", Log.getStackTraceString(e)));
                return null;
            }
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5 A[Catch: Exception -> 0x00a9, TRY_LEAVE, TryCatch #4 {Exception -> 0x00a9, blocks: (B:57:0x00a0, B:59:0x00a5), top: B:71:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.FileOutputStream] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZJ(java.lang.String r14, java.lang.String r15) throws java.lang.Throwable {
        /*
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Exception"
            java.lang.String r5 = "copmedfi"
            java.lang.String r4 = "c.s.a.u.t.ut.fil3"
            r9 = 0
            if (r14 == 0) goto Lb3
            int r0 = r14.length()
            if (r0 == 0) goto Lb3
            if (r15 == 0) goto Lb3
            int r0 = r15.length()
            if (r0 == 0) goto Lb3
            boolean r0 = com.ss.android.ugc.tools.utils.FileUtils.LIZJ(r14)
            if (r0 != 0) goto L20
            return r9
        L20:
            r13 = 0
            java.io.FileInputStream r3 = LJIILJJIL(r9, r14)     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> Lb1
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            r2.<init>(r15)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            if (r3 != 0) goto L39
            r2.close()     // Catch: java.lang.Exception -> L30
            goto L38
        L30:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            return r9
        L38:
            return r9
        L39:
            com.ss.android.ugc.tools.utils.FileAdapterUtils r0 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LIZ     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L9a
            boolean r1 = LIZIZ(r3, r2)     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L9a
            r3.close()     // Catch: java.lang.Exception -> L46
            r2.close()     // Catch: java.lang.Exception -> L46
            return r1
        L46:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            return r1
        L4e:
            r0 = move-exception
            goto L9c
        L50:
            r12 = move-exception
            goto L54
        L52:
            r12 = move-exception
            r13 = r2
        L54:
            r11 = r13
            r13 = r3
            goto L59
        L57:
            r12 = move-exception
            r11 = r13
        L59:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r12, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L98
            com.ss.android.ugc.tools.utils.FileAdapterUtils r10 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LIZ     // Catch: java.lang.Throwable -> L98
            X.0zFh r1 = r10.LJIILLIIL()     // Catch: java.lang.Throwable -> L98
            java.lang.String r8 = ", "
            r3 = 6
            java.lang.String r2 = "path:"
            if (r1 == 0) goto L74
            java.lang.String r0 = android.util.Log.getStackTraceString(r12)     // Catch: java.lang.Throwable -> L98
            java.lang.String r0 = O.O.C(r2, r14, r8, r0)     // Catch: java.lang.Throwable -> L98
            r1.monitorMsg(r3, r0)     // Catch: java.lang.Throwable -> L98
        L74:
            X.0zFh r1 = r10.LJIILLIIL()     // Catch: java.lang.Throwable -> L98
            if (r1 == 0) goto L85
            java.lang.String r0 = android.util.Log.getStackTraceString(r12)     // Catch: java.lang.Throwable -> L98
            java.lang.String r0 = O.O.C(r2, r14, r8, r0)     // Catch: java.lang.Throwable -> L98
            r1.toolsLog(r3, r0)     // Catch: java.lang.Throwable -> L98
        L85:
            if (r13 == 0) goto L8a
            r13.close()     // Catch: java.lang.Exception -> L90
        L8a:
            if (r11 == 0) goto L97
            r11.close()     // Catch: java.lang.Exception -> L90
            return r9
        L90:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L97:
            return r9
        L98:
            r0 = move-exception
            goto L9e
        L9a:
            r0 = move-exception
            r13 = r2
        L9c:
            r11 = r13
            r13 = r3
        L9e:
            if (r13 == 0) goto La3
            r13.close()     // Catch: java.lang.Exception -> La9
        La3:
            if (r11 == 0) goto Lb2
            r11.close()     // Catch: java.lang.Exception -> La9
            throw r0
        La9:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            throw r0
        Lb1:
            r0 = move-exception
        Lb2:
            throw r0
        Lb3:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.utils.FileAdapterUtils.LIZJ(java.lang.String, java.lang.String):boolean");
    }

    @JvmStatic
    public static final Bitmap LIZLLL(String str, BitmapFactory.Options options) {
        ParcelFileDescriptor parcelFileDescriptorLJIIIIZZ;
        Bitmap bitmap;
        LJJI();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = null;
        ParcelFileDescriptor parcelFileDescriptor = null;
        try {
            if (LJIJJLI(str)) {
                try {
                    parcelFileDescriptorLJIIIIZZ = BdFileSystem.LJIIIIZZ(LIZ.LJ(), Uri.parse(str));
                } catch (Exception e) {
                    e = e;
                    bitmap = null;
                }
                try {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFileDescriptor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFileDescriptor(parcelFileDescriptorLJIIIIZZ.getFileDescriptor(), null, options);
                    parcelFileDescriptorLJIIIIZZ.close();
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFileDescriptor;
                } catch (Exception e2) {
                    e = e2;
                    bitmap = null;
                    parcelFileDescriptor = parcelFileDescriptorLJIIIIZZ;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.fil3", "decbit", "java/lang/Exception", ProfileManager.VERSION);
                    FileAdapterUtils fileAdapterUtils = LIZ;
                    InterfaceC1893020zFh interfaceC1893020zFhLJIILLIIL = fileAdapterUtils.LJIILLIIL();
                    if (interfaceC1893020zFhLJIILLIIL != null) {
                        interfaceC1893020zFhLJIILLIIL.monitorMsg(2, O.C("path:", str, ", ", Log.getStackTraceString(e)));
                    }
                    InterfaceC1893020zFh interfaceC1893020zFhLJIILLIIL2 = fileAdapterUtils.LJIILLIIL();
                    if (interfaceC1893020zFhLJIILLIIL2 != null) {
                        interfaceC1893020zFhLJIILLIIL2.toolsLog(2, O.C("path:", str, ", ", Log.getStackTraceString(e)));
                    }
                    if (parcelFileDescriptor != null) {
                        parcelFileDescriptor.close();
                    }
                    return bitmap;
                } catch (Throwable th) {
                    th = th;
                    if (parcelFileDescriptorLJIIIIZZ != null) {
                        parcelFileDescriptorLJIIIIZZ.close();
                    }
                    throw th;
                }
            }
            try {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.t.ut.fil3", "decbit", "java/lang/Exception", ProfileManager.VERSION);
                FileAdapterUtils fileAdapterUtils2 = LIZ;
                InterfaceC1893020zFh interfaceC1893020zFhLJIILLIIL3 = fileAdapterUtils2.LJIILLIIL();
                if (interfaceC1893020zFhLJIILLIIL3 != null) {
                    interfaceC1893020zFhLJIILLIIL3.monitorMsg(2, O.C("path:", str, ", ", Log.getStackTraceString(e3)));
                }
                InterfaceC1893020zFh interfaceC1893020zFhLJIILLIIL4 = fileAdapterUtils2.LJIILLIIL();
                if (interfaceC1893020zFhLJIILLIIL4 != null) {
                    interfaceC1893020zFhLJIILLIIL4.toolsLog(2, O.C("path:", str, ", ", Log.getStackTraceString(e3)));
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                }
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
            }
        } catch (Throwable th2) {
            th = th2;
            parcelFileDescriptorLJIIIIZZ = null;
        }
    }

    @JvmStatic
    public static final boolean LJIJJ(final String str, final InterfaceC503160JhX interfaceC503160JhX) {
        if (LJIJJLI(str)) {
            LJJI();
            if (interfaceC503160JhX == null) {
                try {
                    boolean zLJIIIZ = BdMediaFileSystem.LJIIIZ(LIZ.LJ(), Uri.parse(str));
                    LJIIL.put(str, Boolean.valueOf(zLJIIIZ));
                    return zLJIIIZ;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.fil3", "ismeduriexi1", "java/lang/Exception", ProfileManager.VERSION);
                    FileAdapterUtils fileAdapterUtils = LIZ;
                    InterfaceC1893020zFh interfaceC1893020zFhLJIILLIIL = fileAdapterUtils.LJIILLIIL();
                    if (interfaceC1893020zFhLJIILLIIL != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("path:");
                        sb.append(str);
                        sb.append(", ");
                        sb.append(Log.getStackTraceString(e));
                        interfaceC1893020zFhLJIILLIIL.monitorMsg(9, StringBuilderCache.release(sb));
                    }
                    InterfaceC1893020zFh interfaceC1893020zFhLJIILLIIL2 = fileAdapterUtils.LJIILLIIL();
                    if (interfaceC1893020zFhLJIILLIIL2 == null) {
                        return false;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("path:");
                    sb2.append(str);
                    sb2.append(", ");
                    sb2.append(Log.getStackTraceString(e));
                    interfaceC1893020zFhLJIILLIIL2.toolsLog(9, StringBuilderCache.release(sb2));
                    return false;
                }
            }
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final Uri uri = Uri.parse(str);
            final C1894850zIe c1894850zIe = new C1894850zIe();
            Task.callInBackground(new ACallableS22S1100000_37(uri, str, 9)).continueWith(new AContinuationS300S0200000_12(booleanRef, interfaceC503160JhX, 10), Task.UI_THREAD_EXECUTOR, c1894850zIe.LIZ());
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "FileAdapterUtils_isMediaUriExist");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0zFg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!booleanRef.element) {
                        c1894850zIe.cancel();
                        String strConvertUriToPath = BdFileUtils.convertUriToPath(FileAdapterUtils.LIZ.LJ(), uri);
                        if (strConvertUriToPath != null && strConvertUriToPath.length() != 0) {
                            InterfaceC503160JhX interfaceC503160JhX2 = interfaceC503160JhX;
                            Boolean boolValueOf = Boolean.valueOf(new File(strConvertUriToPath).exists());
                            FileAdapterUtils.LJIIL.put(str, Boolean.valueOf(boolValueOf.booleanValue()));
                            interfaceC503160JhX2.result(boolValueOf);
                            return;
                        }
                        LruCache<String, Boolean> lruCache = FileAdapterUtils.LJIIL;
                        String str2 = str;
                        Boolean bool = Boolean.FALSE;
                        lruCache.put(str2, bool);
                        interfaceC503160JhX.result(bool);
                    }
                }
            }, 100L);
        }
        return false;
    }

    @JvmStatic
    public static final String LJIILIIL(String str, boolean z) {
        String strSubstring;
        String strLJIILLIIL;
        LJJI();
        boolean zLJIJJLI = LJIJJLI(str);
        String strLJI = null;
        if (zLJIJJLI) {
            FileAdapterUtils fileAdapterUtils = LIZ;
            Intrinsics.checkNotNull(str);
            String strLJIILL = fileAdapterUtils.LJIILL(str);
            if (z) {
                if (StringsKt__StringsKt.contains$default((CharSequence) strLJIILL, (CharSequence) "image", false, 2, (Object) null)) {
                    strLJIILL = LJIIL(str);
                    if (strLJIILL == null) {
                        strLJIILL = "";
                    }
                } else if (StringsKt__StringsKt.contains$default((CharSequence) strLJIILL, (CharSequence) UGCMonitor.TYPE_VIDEO, false, 2, (Object) null)) {
                    strLJIILL = FileMetaInfoQueryManager.LJIILLIIL(20, str);
                    if (strLJIILL == null) {
                        strLJIILL = "";
                    }
                    if (LJIILJJIL && (!StringsKt__StringsKt.isBlank(strLJIILL))) {
                        LJIIJJI.put(str, strLJIILL);
                    }
                }
            }
            if (!TextUtils.isEmpty(strLJIILL)) {
                return LJI(strLJIILL);
            }
            InterfaceC1893020zFh interfaceC1893020zFhLJIILLIIL = fileAdapterUtils.LJIILLIIL();
            if (interfaceC1893020zFhLJIILLIIL == null) {
                return "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file path:");
            sb.append(str);
            interfaceC1893020zFhLJIILLIIL.toolsLog(-10, StringBuilderCache.release(sb));
            return "";
        }
        if (str == null) {
            strSubstring = "";
        } else {
            try {
                strSubstring = str.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null) + 1, str.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.fil3", "gmedfisuf", "java/lang/Exception", ProfileManager.VERSION);
                FileAdapterUtils fileAdapterUtils2 = LIZ;
                InterfaceC1893020zFh interfaceC1893020zFhLJIILLIIL2 = fileAdapterUtils2.LJIILLIIL();
                if (interfaceC1893020zFhLJIILLIIL2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("path:");
                    sb2.append(str);
                    sb2.append(", ");
                    sb2.append(Log.getStackTraceString(e));
                    interfaceC1893020zFhLJIILLIIL2.monitorMsg(5, StringBuilderCache.release(sb2));
                }
                InterfaceC1893020zFh interfaceC1893020zFhLJIILLIIL3 = fileAdapterUtils2.LJIILLIIL();
                if (interfaceC1893020zFhLJIILLIIL3 != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("path:");
                    sb3.append(str);
                    sb3.append(", ");
                    sb3.append(Log.getStackTraceString(e));
                    interfaceC1893020zFhLJIILLIIL3.toolsLog(5, StringBuilderCache.release(sb3));
                }
                return "";
            }
        }
        if (z) {
            if (LIZ(strSubstring)) {
                strLJIILLIIL = LJIIL(str);
            } else {
                try {
                    strLJIILLIIL = FileMetaInfoQueryManager.LJIILLIIL(20, str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.t.ut.fil3", "gmedfisuf", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    strLJIILLIIL = null;
                }
            }
            if (strLJIILLIIL != null) {
                strLJI = LJI(strLJIILLIIL);
            }
            if (!TextUtils.isEmpty(strLJI)) {
                Intrinsics.checkNotNull(strLJI);
                return strLJI;
            }
        }
        return strSubstring;
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x0194, code lost:
    
        if (r12 != null) goto L89;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e5  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v13, types: [X.0ijD] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r13v5, types: [com.ss.android.ugc.tools.utils.FileAdapterUtils, java.lang.Object] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.net.Uri LJJ(android.content.Context r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.utils.FileAdapterUtils.LJJ(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):android.net.Uri");
    }
}
