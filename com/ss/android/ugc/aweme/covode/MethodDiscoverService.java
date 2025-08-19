package com.ss.android.ugc.aweme.covode;

import X.C1259710imE;
import X.C1259720imF;
import X.C1259730imG;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.method_discover.MethodDiscover;
import com.bytedance.method_discover.report.IReporter;
import com.ss.android.ugc.aweme.covode.CovodeMonitor;
import com.ss.android.ugc.aweme.covode.MethodDiscoverService;
import com.ss.android.ugc.aweme.covode.upload.RecordUploadService;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MethodDiscoverService {
    public static volatile boolean LIZ;
    public static MethodDiscover LIZIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(509));

    @JvmStatic
    public static final String LIZ() {
        return (String) LIZJ.getValue();
    }

    @JvmStatic
    public static final boolean LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZ) {
            return true;
        }
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "covode");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, LIZ());
        File[] fileArrListFiles = file.listFiles();
        Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "listFiles(...)");
        for (File file3 : fileArrListFiles) {
            if (!Intrinsics.areEqual(file3.getName(), file2.getName())) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
            }
        }
        String cachePath = file2.getAbsolutePath();
        LIZIZ = new MethodDiscover();
        C1259730imG c1259730imG = new C1259730imG();
        c1259730imG.LIZ.LIZJ = context;
        c1259730imG.LIZ.LIZ = new IReporter() { // from class: X.0LYq
            @Override // com.bytedance.method_discover.report.IReporter
            public final void onInfo(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // com.bytedance.method_discover.report.IReporter
            public final void onError(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (!MethodDiscoverService.LIZ) {
                    CovodeMonitor.LIZ(CovodeMonitor.ReportType.ERROR, CovodeMonitor.ReportEvent.NATIVE_INIT_FAILED, msg);
                } else {
                    CovodeMonitor.LIZ(CovodeMonitor.ReportType.ERROR, CovodeMonitor.ReportEvent.NATIVE_COLLECT_FAILED, msg);
                }
            }
        };
        c1259730imG.LIZ.LIZIZ = "dex_index_offset.txt";
        Intrinsics.checkNotNull(cachePath);
        Intrinsics.checkNotNullParameter(cachePath, "cachePath");
        c1259730imG.LIZ.LIZLLL = cachePath;
        switch (ABManager.getInstance().getIntValue(true, "covode_method_record_opt_ab", 31744, 0)) {
            case 2:
                c1259730imG.LIZ.LJ = true;
                break;
            case 3:
                c1259730imG.LIZ.LJFF = true;
                break;
            case 4:
                c1259730imG.LIZ.LJI = true;
                break;
            case 5:
                C1259720imF c1259720imF = c1259730imG.LIZ;
                c1259720imF.LJ = true;
                c1259720imF.LJFF = true;
                break;
            case 6:
                C1259720imF c1259720imF2 = c1259730imG.LIZ;
                c1259720imF2.LJ = true;
                c1259720imF2.LJI = true;
                break;
            case 7:
                C1259720imF c1259720imF3 = c1259730imG.LIZ;
                c1259720imF3.LJFF = true;
                c1259720imF3.LJI = true;
                break;
            case 8:
                C1259720imF c1259720imF4 = c1259730imG.LIZ;
                c1259720imF4.LJ = true;
                c1259720imF4.LJFF = true;
                c1259720imF4.LJI = true;
                break;
        }
        c1259730imG.LIZ.LJII = true;
        MethodDiscover methodDiscover = LIZIZ;
        Intrinsics.checkNotNull(methodDiscover);
        boolean zInit = methodDiscover.init(c1259730imG.LIZ);
        C1259710imE.LIZ = (RecordUploadService) RetrofitFactoryExtKt.createRetrofitBuilder("https://code-coloring-report.zijieapi.com").skipCommonBusiness().build().create(RecordUploadService.class);
        if (!zInit) {
            return false;
        }
        LIZ = true;
        CovodeMonitor.LIZ(CovodeMonitor.ReportType.INFO, CovodeMonitor.ReportEvent.NATIVE_INIT_SUCCESS, "native init success");
        return true;
    }
}
