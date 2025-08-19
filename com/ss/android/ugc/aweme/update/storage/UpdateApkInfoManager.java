package com.ss.android.ugc.aweme.update.storage;

import X.C19765312Eu;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

/* loaded from: classes33.dex */
public final class UpdateApkInfoManager {
    public static C19765312Eu LIZJ;
    public static final UpdateApkInfoManager LIZ = new UpdateApkInfoManager();
    public static final Keva LIZIZ = Keva.getRepo("update_version_repo");
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(738));

    public static C19765312Eu LIZIZ() {
        Object objCreateFailure;
        C19765312Eu c19765312Eu = LIZJ;
        if (c19765312Eu == null) {
            Object obj = null;
            if (LIZLLL.get()) {
                return null;
            }
            try {
                String string = LIZIZ.getString("update_info_data", null);
                if (string == null) {
                    objCreateFailure = null;
                } else {
                    objCreateFailure = (C19765312Eu) GsonUtil.fromJson(string, C19765312Eu.class);
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.upd.sto1.UpdateApkInfoManager", "getUpdateInfo", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            LIZJ = (C19765312Eu) obj;
            LIZLLL.set(true);
            return LIZJ;
        }
        return c19765312Eu;
    }

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show_num_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
