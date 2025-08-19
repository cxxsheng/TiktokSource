package com.ss.android.ugc.aweme.utils;

import O.O;
import X.C0KL1;
import X.C1257840ijD;
import X.C1783570wPA;
import X.C1882770yzA;
import X.C21741119w6;
import X.C757410Tge;
import X.InterfaceC1882810yzE;
import X.InterfaceC1893020zFh;
import X.InterfaceC1893030zFi;
import X.InterfaceC757610Tgy;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.com.ss.android.ugc.aweme.utils.CompatibleExifInterface;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class FileMetaInfoQueryManager {
    public static final FileMetaInfoQueryManager LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C1257840ijD LIZJ;
    public static final C1257840ijD LIZLLL;
    public static final C1257840ijD LJ;

    @JvmStatic
    public static final int LJFF(int i) {
        if (i == 3) {
            return 180;
        }
        if (i != 6) {
            return i != 8 ? 0 : 270;
        }
        return 90;
    }

    public final InterfaceC1882810yzE LJI() {
        return (InterfaceC1882810yzE) LJ.getValue(this, LIZIZ[2]);
    }

    public final InterfaceC1893030zFi LJII() {
        return (InterfaceC1893030zFi) LIZLLL.getValue(this, LIZIZ[1]);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(FileMetaInfoQueryManager.class, "vesdkQueryMetaInfoService", "getVesdkQueryMetaInfoService()Lcom/ss/android/ugc/aweme/utils/FileMetaInfoQueryManager$IVESDKVideoMetaQueryService;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(FileMetaInfoQueryManager.class, "metaInfoQueryCallback", "getMetaInfoQueryCallback()Lcom/ss/android/ugc/aweme/utils/FileMetaInfoQueryManager$FileMetaInfoQueryCallback;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(FileMetaInfoQueryManager.class, "metaInfoConfig", "getMetaInfoConfig()Lcom/ss/android/ugc/aweme/utils/FileMetaInfoQueryManager$IMetaInfoConfig;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3};
        LIZ = new FileMetaInfoQueryManager();
        LIZJ = new C1257840ijD(AFLambdaS335S0000000_37.get$arr$(730));
        LIZLLL = new C1257840ijD(AFLambdaS335S0000000_37.get$arr$(729));
        LJ = new C1257840ijD(AFLambdaS335S0000000_37.get$arr$(728));
    }

    @JvmStatic
    public static final Bitmap LJIIJJI(String filePath) throws SecurityException, IOException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (!TextUtils.isEmpty(filePath)) {
            FileMetaInfoQueryManager fileMetaInfoQueryManager = LIZ;
            InterfaceC1893030zFi interfaceC1893030zFiLJII = fileMetaInfoQueryManager.LJII();
            if (interfaceC1893030zFiLJII != null) {
                interfaceC1893030zFiLJII.queryImageMetaInfo(filePath, 24);
            }
            MediaMetadataRetriever mediaMetadataRetrieverLJIILL = fileMetaInfoQueryManager.LJIILL(24, filePath);
            Bitmap frameAtTime = mediaMetadataRetrieverLJIILL.getFrameAtTime(0L, 2);
            try {
                mediaMetadataRetrieverLJIILL.release();
                return frameAtTime;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.fil6", "gvifirfra", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return frameAtTime;
            }
        }
        return null;
    }

    public final ExifInterface LIZIZ(int i, String str) {
        InterfaceC1893030zFi interfaceC1893030zFiLJII = LJII();
        if (interfaceC1893030zFiLJII != null) {
            interfaceC1893030zFiLJII.queryImageMetaInfo(str, i);
        }
        return FileAdapterUtils.LJIIIIZZ(str);
    }

    public final CompatibleExifInterface LIZJ(int i, String str) {
        InterfaceC1893030zFi interfaceC1893030zFiLJII = LJII();
        if (interfaceC1893030zFiLJII != null) {
            interfaceC1893030zFiLJII.queryImageMetaInfo(str, i);
        }
        return FileAdapterUtils.LJIIIZ(str);
    }

    @JvmStatic
    public static final String LJIIIIZZ(int i, String str) throws SecurityException, IOException, IllegalArgumentException {
        MediaMetadataRetriever mediaMetadataRetrieverLJIILL = LIZ.LJIILL(i, str);
        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetrieverLJIILL, 5);
        try {
            mediaMetadataRetrieverLJIILL.release();
            return strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.fil6", "gvicti", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata;
        }
    }

    @JvmStatic
    public static final String LJIIIZ(String str, String str2) {
        boolean z;
        HashMap<String, String> mapQueryCustomMetaInfo;
        if (str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        FileMetaInfoQueryManager fileMetaInfoQueryManager = LIZ;
        InterfaceC1893030zFi interfaceC1893030zFiLJII = fileMetaInfoQueryManager.LJII();
        if (interfaceC1893030zFiLJII != null) {
            interfaceC1893030zFiLJII.queryVideoMetaInfo(str, 37);
        }
        InterfaceC757610Tgy interfaceC757610Tgy = (InterfaceC757610Tgy) LIZJ.getValue(fileMetaInfoQueryManager, LIZIZ[0]);
        if (interfaceC757610Tgy == null || (mapQueryCustomMetaInfo = interfaceC757610Tgy.queryCustomMetaInfo(str)) == null) {
            return null;
        }
        return mapQueryCustomMetaInfo.get(str2);
    }

    @JvmStatic
    public static final int LJIIJ(int i, String str) throws SecurityException, IOException, IllegalArgumentException {
        int i2;
        MediaMetadataRetriever mediaMetadataRetrieverLJIILL = LIZ.LJIILL(i, str);
        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetrieverLJIILL, 9);
        if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata != null) {
            i2 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata);
        } else {
            i2 = 0;
        }
        try {
            mediaMetadataRetrieverLJIILL.release();
            return i2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.fil6", "gvidu", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return i2;
        }
    }

    @JvmStatic
    public static final Bitmap LJIIL(long j, String filePath) throws SecurityException, IOException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (!TextUtils.isEmpty(filePath)) {
            FileMetaInfoQueryManager fileMetaInfoQueryManager = LIZ;
            InterfaceC1893030zFi interfaceC1893030zFiLJII = fileMetaInfoQueryManager.LJII();
            if (interfaceC1893030zFiLJII != null) {
                interfaceC1893030zFiLJII.queryImageMetaInfo(filePath, 24);
            }
            MediaMetadataRetriever mediaMetadataRetrieverLJIILL = fileMetaInfoQueryManager.LJIILL(24, filePath);
            Bitmap frameAtTime = mediaMetadataRetrieverLJIILL.getFrameAtTime(j, 2);
            try {
                mediaMetadataRetrieverLJIILL.release();
                return frameAtTime;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.fil6", "gvifraatti", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return frameAtTime;
            }
        }
        return null;
    }

    @JvmStatic
    public static final String LJIILLIIL(int i, String str) {
        MediaMetadataRetriever mediaMetadataRetrieverLJIILL = LIZ.LJIILL(i, str);
        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetrieverLJIILL, 12);
        try {
            mediaMetadataRetrieverLJIILL.release();
            return strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.fil6", "gvimimty", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata;
        }
    }

    @JvmStatic
    public static final String LIZ(String str, String tag) {
        boolean z;
        C1882770yzA c1882770yzAConfig;
        C1882770yzA c1882770yzAConfig2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        FileMetaInfoQueryManager fileMetaInfoQueryManager = LIZ;
        InterfaceC1882810yzE interfaceC1882810yzELJI = fileMetaInfoQueryManager.LJI();
        boolean z2 = true;
        if (interfaceC1882810yzELJI != null && (c1882770yzAConfig2 = interfaceC1882810yzELJI.config()) != null && c1882770yzAConfig2.LIZJ) {
            z = true;
        } else {
            z = false;
        }
        if (z && C0KL1.LIZ(str)) {
            InterfaceC1893030zFi interfaceC1893030zFiLJII = fileMetaInfoQueryManager.LJII();
            if (interfaceC1893030zFiLJII != null) {
                interfaceC1893030zFiLJII.queryImageMetaInfo(str, 21);
            }
            Intrinsics.checkNotNull(str);
            byte[] bArr = C1783570wPA.LIZ;
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
                try {
                    String strLIZ = C1783570wPA.LIZ(randomAccessFile, tag);
                    randomAccessFile.close();
                    return strLIZ;
                } catch (Throwable th) {
                    try {
                        randomAccessFile.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (FileNotFoundException | IOException unused) {
                return null;
            }
        }
        InterfaceC1882810yzE interfaceC1882810yzELJI2 = fileMetaInfoQueryManager.LJI();
        if (interfaceC1882810yzELJI2 == null || (c1882770yzAConfig = interfaceC1882810yzELJI2.config()) == null || !c1882770yzAConfig.LIZIZ) {
            z2 = false;
        }
        if (z2) {
            CompatibleExifInterface compatibleExifInterfaceLIZJ = fileMetaInfoQueryManager.LIZJ(21, str);
            if (compatibleExifInterfaceLIZJ != null) {
                return compatibleExifInterfaceLIZJ.LIZJ(tag);
            }
        } else {
            ExifInterface exifInterfaceLIZIZ = fileMetaInfoQueryManager.LIZIZ(21, str);
            if (exifInterfaceLIZIZ != null) {
                return exifInterfaceLIZIZ.getAttribute(tag);
            }
        }
        return null;
    }

    @JvmStatic
    public static final int LJ(int i, String str) {
        boolean z;
        C1882770yzA c1882770yzAConfig;
        FileMetaInfoQueryManager fileMetaInfoQueryManager = LIZ;
        InterfaceC1882810yzE interfaceC1882810yzELJI = fileMetaInfoQueryManager.LJI();
        int iLJII = 1;
        if (interfaceC1882810yzELJI != null && (c1882770yzAConfig = interfaceC1882810yzELJI.config()) != null && c1882770yzAConfig.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            CompatibleExifInterface compatibleExifInterfaceLIZJ = fileMetaInfoQueryManager.LIZJ(i, str);
            if (compatibleExifInterfaceLIZJ != null) {
                C21741119w6 c21741119w6LJFF = compatibleExifInterfaceLIZJ.LJFF("Orientation");
                if (c21741119w6LJFF != null) {
                    try {
                        iLJII = c21741119w6LJFF.LJII(compatibleExifInterfaceLIZJ.LJFF);
                    } catch (NumberFormatException unused) {
                    }
                }
                return LJFF(iLJII);
            }
        } else {
            ExifInterface exifInterfaceLIZIZ = fileMetaInfoQueryManager.LIZIZ(i, str);
            if (exifInterfaceLIZIZ != null) {
                return LJFF(exifInterfaceLIZIZ.getAttributeInt("Orientation", 1));
            }
        }
        return 0;
    }

    @JvmStatic
    public static final int[] LJIIZILJ(int i, String str) throws SecurityException, IOException, IllegalArgumentException {
        int[] iArr = {0, 0};
        MediaMetadataRetriever mediaMetadataRetrieverLJIILL = LIZ.LJIILL(i, str);
        try {
            try {
                try {
                    String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetrieverLJIILL, 18);
                    if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata != null) {
                        iArr[0] = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata);
                    }
                    String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetrieverLJIILL, 19);
                    if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 != null) {
                        iArr[1] = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2);
                    }
                    mediaMetadataRetrieverLJIILL.release();
                    return iArr;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.fil6", "gvivsi", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    mediaMetadataRetrieverLJIILL.release();
                    return iArr;
                }
            } catch (Throwable th) {
                try {
                    mediaMetadataRetrieverLJIILL.release();
                    throw th;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.fil6", "gvivsi", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    throw th;
                }
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ut.fil6", "gvivsi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            return iArr;
        }
    }

    public final MediaMetadataRetriever LJIILL(int i, String str) throws SecurityException, IllegalArgumentException {
        InterfaceC1893030zFi interfaceC1893030zFiLJII = LJII();
        if (interfaceC1893030zFiLJII != null) {
            interfaceC1893030zFiLJII.queryVideoMetaInfo(str, i);
        }
        FileAdapterUtils.LJJI();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            if (FileAdapterUtils.LJIJJLI(str)) {
                mediaMetadataRetriever.setDataSource(FileAdapterUtils.LIZ.LJ(), Uri.parse(str));
                return mediaMetadataRetriever;
            }
            mediaMetadataRetriever.setDataSource(str);
            return mediaMetadataRetriever;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.fil3", "gmedmet4ret8", "java/lang/Exception", ProfileManager.VERSION);
            FileAdapterUtils fileAdapterUtils = FileAdapterUtils.LIZ;
            InterfaceC1893020zFh interfaceC1893020zFhLJIILLIIL = fileAdapterUtils.LJIILLIIL();
            if (interfaceC1893020zFhLJIILLIIL != null) {
                interfaceC1893020zFhLJIILLIIL.monitorMsg(3, O.C("path:", str, ", ", Log.getStackTraceString(e)));
            }
            InterfaceC1893020zFh interfaceC1893020zFhLJIILLIIL2 = fileAdapterUtils.LJIILLIIL();
            if (interfaceC1893020zFhLJIILLIIL2 != null) {
                interfaceC1893020zFhLJIILLIIL2.toolsLog(3, O.C("path:", str, ", ", Log.getStackTraceString(e)));
            }
            return mediaMetadataRetriever;
        }
    }

    @JvmStatic
    public static final double[] LJIILIIL(int i, String str) {
        boolean z;
        MediaMetadataRetriever mediaMetadataRetrieverLJIILL;
        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata;
        C1882770yzA c1882770yzAConfig;
        double[] dArr = {0.0d, 0.0d};
        FileMetaInfoQueryManager fileMetaInfoQueryManager = LIZ;
        InterfaceC1882810yzE interfaceC1882810yzELJI = fileMetaInfoQueryManager.LJI();
        if (interfaceC1882810yzELJI != null && (c1882770yzAConfig = interfaceC1882810yzELJI.config()) != null && c1882770yzAConfig.LIZ) {
            z = true;
        } else {
            z = false;
        }
        if (z && (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata((mediaMetadataRetrieverLJIILL = fileMetaInfoQueryManager.LJIILL(i, str)), 23)) != null) {
            try {
                try {
                    try {
                        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata, '-', 0, false, 6, (Object) null);
                        if (iLastIndexOf$default == -1) {
                            iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata, '+', 0, false, 6, (Object) null);
                        }
                        String strSubstring = strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata.substring(0, iLastIndexOf$default - 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        String strSubstring2 = strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata.substring(iLastIndexOf$default, strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata.length() - 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        dArr[0] = Double.parseDouble(strSubstring);
                        dArr[1] = Double.parseDouble(strSubstring2);
                        mediaMetadataRetrieverLJIILL.release();
                        return dArr;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.fil6", "gviloc1d", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.fil6", "gviloc1d", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    mediaMetadataRetrieverLJIILL.release();
                    return dArr;
                }
            } catch (Throwable th) {
                try {
                    mediaMetadataRetrieverLJIILL.release();
                    throw th;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ut.fil6", "gviloc1d", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    throw th;
                }
            }
        }
        return dArr;
    }

    @JvmStatic
    public static final void LJIJ(String str, String content) throws IOException {
        boolean z;
        Object objCreateFailure;
        InterfaceC1893030zFi interfaceC1893030zFiLJII;
        Object objCreateFailure2;
        InterfaceC1893030zFi interfaceC1893030zFiLJII2;
        C1882770yzA c1882770yzAConfig;
        C1882770yzA c1882770yzAConfig2;
        Intrinsics.checkNotNullParameter(content, "content");
        if (Build.VERSION.SDK_INT >= 24) {
            FileMetaInfoQueryManager fileMetaInfoQueryManager = LIZ;
            InterfaceC1882810yzE interfaceC1882810yzELJI = fileMetaInfoQueryManager.LJI();
            boolean z2 = true;
            if (interfaceC1882810yzELJI != null && (c1882770yzAConfig2 = interfaceC1882810yzELJI.config()) != null && c1882770yzAConfig2.LIZJ) {
                z = true;
            } else {
                z = false;
            }
            if (z && C0KL1.LIZ(str)) {
                Intrinsics.checkNotNull(str);
                byte[] bArr = C1783570wPA.LIZ;
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty("UserComment")) {
                    File file = new File(str);
                    try {
                        File fileCreateTempFile = File.createTempFile("image", "tmp");
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                            try {
                                byte[] bArr2 = new byte[4096];
                                while (true) {
                                    int i = fileInputStream.read(bArr2);
                                    if (i <= 0) {
                                        break;
                                    } else {
                                        fileOutputStream.write(bArr2, 0, i);
                                    }
                                }
                                C1783570wPA.LIZIZ(fileOutputStream, content);
                                fileOutputStream.close();
                                fileInputStream.close();
                                if (file.exists()) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                }
                                Files.move(fileCreateTempFile.toPath(), file.toPath(), new CopyOption[0]);
                                return;
                            } finally {
                            }
                        } finally {
                        }
                    } catch (IOException unused) {
                        return;
                    }
                }
                return;
            }
            InterfaceC1882810yzE interfaceC1882810yzELJI2 = fileMetaInfoQueryManager.LJI();
            if (interfaceC1882810yzELJI2 == null || (c1882770yzAConfig = interfaceC1882810yzELJI2.config()) == null || !c1882770yzAConfig.LIZIZ) {
                z2 = false;
            }
            if (z2) {
                CompatibleExifInterface compatibleExifInterfaceLIZJ = fileMetaInfoQueryManager.LIZJ(21, str);
                if (compatibleExifInterfaceLIZJ != null) {
                    compatibleExifInterfaceLIZJ.LJJIJIIJIL("UserComment", content);
                    try {
                        compatibleExifInterfaceLIZJ.LJJIIZ();
                        objCreateFailure2 = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.fil6", "seimcusatt5", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                    if (thM1869exceptionOrNullimpl != null && (interfaceC1893030zFiLJII2 = LIZ.LJII()) != null) {
                        interfaceC1893030zFiLJII2.queryMetaInfoError(str, thM1869exceptionOrNullimpl.getMessage());
                        return;
                    }
                    return;
                }
                return;
            }
            ExifInterface exifInterfaceLIZIZ = fileMetaInfoQueryManager.LIZIZ(21, str);
            if (exifInterfaceLIZIZ != null) {
                exifInterfaceLIZIZ.setAttribute("UserComment", content);
                try {
                    exifInterfaceLIZIZ.saveAttributes();
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ut.fil6", "seimcusatt5", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl2 != null && (interfaceC1893030zFiLJII = LIZ.LJII()) != null) {
                    interfaceC1893030zFiLJII.queryMetaInfoError(str, thM1869exceptionOrNullimpl2.getMessage());
                }
            }
        }
    }

    @JvmStatic
    public static final C757410Tge LJIILJJIL(int i, String str, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        InterfaceC1882810yzE interfaceC1882810yzELJI;
        C1882770yzA c1882770yzAConfig;
        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata;
        C757410Tge c757410TgeQueryMetaInfo;
        FileMetaInfoQueryManager fileMetaInfoQueryManager = LIZ;
        fileMetaInfoQueryManager.getClass();
        InterfaceC757610Tgy interfaceC757610Tgy = (InterfaceC757610Tgy) LIZJ.getValue(fileMetaInfoQueryManager, LIZIZ[0]);
        if (interfaceC757610Tgy != null && (c757410TgeQueryMetaInfo = interfaceC757610Tgy.queryMetaInfo(str)) != null) {
            return c757410TgeQueryMetaInfo;
        }
        MediaMetadataRetriever mediaMetadataRetrieverLJIILL = fileMetaInfoQueryManager.LJIILL(i, str);
        C757410Tge c757410Tge = new C757410Tge(0);
        c757410Tge.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetrieverLJIILL, 5);
        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetrieverLJIILL, 9);
        if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 != null) {
            i2 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2);
        } else {
            i2 = 0;
        }
        c757410Tge.LJI = i2;
        c757410Tge.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetrieverLJIILL, 12);
        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetrieverLJIILL, 18);
        if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 != null) {
            i3 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3);
        } else {
            i3 = 0;
        }
        c757410Tge.LJ = i3;
        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetrieverLJIILL, 19);
        if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4 != null) {
            i4 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4);
        } else {
            i4 = 0;
        }
        c757410Tge.LJFF = i4;
        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetrieverLJIILL, 20);
        if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5 != null) {
            i5 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5);
        } else {
            i5 = 0;
        }
        c757410Tge.LJIIIIZZ = i5;
        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetrieverLJIILL, 24);
        if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata6 != null) {
            i6 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata6);
        } else {
            i6 = 0;
        }
        c757410Tge.LJIIIZ = i6;
        if (z && (interfaceC1882810yzELJI = fileMetaInfoQueryManager.LJI()) != null && (c1882770yzAConfig = interfaceC1882810yzELJI.config()) != null && c1882770yzAConfig.LIZ && (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetrieverLJIILL, 23)) != null) {
            try {
                int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata, '-', 0, false, 6, (Object) null);
                if (iLastIndexOf$default == -1) {
                    iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata, '+', 0, false, 6, (Object) null);
                }
                String strSubstring = strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata.substring(0, iLastIndexOf$default - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata.substring(iLastIndexOf$default, strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                c757410Tge.LIZLLL = Float.parseFloat(strSubstring);
                c757410Tge.LIZJ = Float.parseFloat(strSubstring2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.fil6", "gvimet1di", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        try {
            mediaMetadataRetrieverLJIILL.release();
            return c757410Tge;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.fil6", "gvimet1di", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return c757410Tge;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0166  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C0QW5 LIZLLL(int r20, java.lang.String r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager.LIZLLL(int, java.lang.String, boolean):X.0QW5");
    }
}
