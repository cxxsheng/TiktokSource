package com.ss.android.ugc.aweme.xray.frame.cache;

import O.O;
import X.C1294590jgU;
import X.C1294610jgW;
import X.C1898770zOy;
import X.C1FNK;
import X.C2268221DjV;
import android.graphics.Bitmap;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FrameCacheManager {
    public static final File LIZ = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ()).getAbsolutePath(), "extract_frames");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1419));

    public static C1294590jgU LIZ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C1294590jgU) value;
    }

    public static String LIZJ(Bitmap stitchBmp, String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(stitchBmp, "stitchBmp");
        try {
            File fileLJIIJ = C1898770zOy.LJIIJ(C1FNK.LJFF.LIZ);
            new StringBuilder();
            String strC = O.C(fileLJIIJ.getAbsolutePath(), File.separator, fileName, ".jpg");
            FileOutputStream fileOutputStreamLJFF = C1898770zOy.LJFF(strC);
            stitchBmp.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStreamLJFF);
            fileOutputStreamLJFF.close();
            return strC;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xra.fra2.ca.fra11", "storeBitmapDirect", "java/lang/Exception", ProfileManager.VERSION);
            ToolsLogUtil.e(ToolsLogBusiness.FeatureAnalysis.INSTANCE, O.C("storeBitmapDirect failed msg: ", e.getMessage(), " stack: ", Log.getStackTraceString(e)));
            return null;
        }
    }

    public static String LIZIZ(Bitmap bitmap, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        try {
            C1294610jgW c1294610jgWLJ = LIZ().LJ(key);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, c1294610jgWLJ.LIZ());
            if (c1294610jgWLJ.LIZIZ) {
                c1294610jgWLJ.LIZJ.LIZIZ(c1294610jgWLJ, false);
                c1294610jgWLJ.LIZJ.LJIILLIIL(c1294610jgWLJ.LIZ.LIZ);
            } else {
                c1294610jgWLJ.LIZJ.LIZIZ(c1294610jgWLJ, true);
            }
            C1294590jgU c1294590jgULIZ = LIZ();
            synchronized (c1294590jgULIZ) {
                c1294590jgULIZ.LIZ();
                c1294590jgULIZ.LJIJ();
                c1294590jgULIZ.h.flush();
            }
            String strLJFF = LIZ().LJFF(key);
            ToolsLogBusiness.FeatureAnalysis featureAnalysis = ToolsLogBusiness.FeatureAnalysis.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("抽帧File Path: ");
            sb.append(strLJFF);
            sb.append(" 文件是否存在： ");
            sb.append(new File(strLJFF).exists());
            ToolsLogUtil.i(featureAnalysis, StringBuilderCache.release(sb));
            return strLJFF;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xra.fra2.ca.fra11", "sto1bit", "java/lang/Exception", ProfileManager.VERSION);
            ToolsLogBusiness.FeatureAnalysis featureAnalysis2 = ToolsLogBusiness.FeatureAnalysis.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("storeBitmap failed msg: ");
            sb2.append(e.getMessage());
            sb2.append(" stack: ");
            sb2.append(Log.getStackTraceString(e));
            ToolsLogUtil.e(featureAnalysis2, StringBuilderCache.release(sb2));
            return null;
        }
    }
}
