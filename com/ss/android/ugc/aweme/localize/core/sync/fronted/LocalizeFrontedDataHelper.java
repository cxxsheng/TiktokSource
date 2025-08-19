package com.ss.android.ugc.aweme.localize.core.sync.fronted;

import X.C376830EjG;
import X.C376840EjH;
import X.C376850EjI;
import X.C376880EjL;
import X.C377160Ejn;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeCoroutineTools;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeUtils;
import com.ss.android.ugc.aweme.localize.core.datacheck.report.LocalizeDataReportManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public final class LocalizeFrontedDataHelper {
    public static void LIZ(String str) {
        LocalizeLog.LIZ().LIZ(C376880EjL.LIZIZ, str);
    }

    public static void LIZIZ(String data) {
        Object objCreateFailure;
        List<String> listLIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!LocalizeUtils.LIZJ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceive wsData, ");
        sb.append(data);
        LIZ(StringBuilderCache.release(sb));
        if (data.length() == 0) {
            return;
        }
        try {
            objCreateFailure = (C376840EjH) C377160Ejn.LIZ(data, C376840EjH.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.localize.co.sy.fronted.LocalizeFrontedDataHelper", "orec1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onReceive wsData, parse failed, ");
            sb2.append(thM1869exceptionOrNullimpl.getMessage());
            LIZ(StringBuilderCache.release(sb2));
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C376840EjH c376840EjH = (C376840EjH) objCreateFailure;
        if (c376840EjH == null) {
            return;
        }
        C376830EjG c376830EjGLIZIZ = c376840EjH.LIZIZ();
        if (c376830EjGLIZIZ != null) {
            listLIZ = c376830EjGLIZIZ.LIZ();
        } else {
            listLIZ = null;
        }
        if (c376840EjH.LIZ() == 1) {
            if (listLIZ != null && !listLIZ.isEmpty()) {
                LIZ("onReceive wsData, sync command, " + listLIZ);
                BuildersKt__Builders_commonKt.launch$default(LocalizeCoroutineTools.LIZ(), null, null, new LocalizeFrontedDataHelper$onReceive$1(listLIZ, null), 3, null);
                return;
            }
            return;
        }
        if (c376840EjH.LIZ() == 2) {
            LIZ("onReceive wsData, report command, " + listLIZ);
            if (listLIZ == null || listLIZ.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZ) {
                String tableName = (String) obj;
                Intrinsics.checkNotNullParameter(tableName, "tableName");
                if (C376850EjI.LIZJ(tableName)) {
                    arrayList.add(obj);
                }
            }
            LocalizeDataReportManager.LIZ.getClass();
            LocalizeDataReportManager.LIZLLL(arrayList);
            return;
        }
        if (c376840EjH.LIZ() == 3) {
            LIZ("onReceive wsData, sync mix");
            return;
        }
        LIZ("onReceive wsData, not supported command: " + c376840EjH.LIZ());
    }
}
