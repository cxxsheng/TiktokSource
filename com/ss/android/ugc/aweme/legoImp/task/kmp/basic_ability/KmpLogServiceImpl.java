package com.ss.android.ugc.aweme.legoImp.task.kmp.basic_ability;

import com.bytedance.kmp.log.IKmpLogService;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class KmpLogServiceImpl implements IKmpLogService {
    public static volatile KmpLogServiceImpl LIZ;

    public static KmpLogServiceImpl LJJLIIJ() {
        if (LIZ == null) {
            synchronized (KmpLogServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new KmpLogServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.kmp.log.IKmpLogService
    public final void LJ(String tag, String msg, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z) {
            ALog.i(tag, msg);
        }
    }

    @Override // com.bytedance.kmp.log.IKmpLogService
    public final void LJFF(String tag, String msg, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z) {
            ALog.d(tag, msg);
        }
    }

    @Override // com.bytedance.kmp.log.IKmpLogService
    public final void LJI(String tag, String msg, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z) {
            ALog.e(tag, msg);
        }
    }
}
