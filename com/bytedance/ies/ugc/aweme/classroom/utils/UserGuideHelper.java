package com.bytedance.ies.ugc.aweme.classroom.utils;

import X.C0X0O;
import com.bytedance.classroom.hostapi.foundation.IHostStorage;
import com.bytedance.classroom.hostapi.foundation.base.IBaseHostStorage;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.AccountUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes14.dex */
public final class UserGuideHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(78));

    public static boolean LIZ() {
        IBaseHostStorage iBaseHostStorage = (IBaseHostStorage) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostStorage.class));
        boolean z = false;
        if (iBaseHostStorage != null) {
            z = iBaseHostStorage.getBoolean("ep_classroom_video_lesson_user_guide_repo", "ep_classroom_kk_note_guide", false);
        }
        return !z;
    }

    public static boolean LIZIZ() {
        IBaseHostStorage iBaseHostStorage;
        String strLIZ = AccountUtils.LIZ();
        if (AccountUtils.LIZIZ(strLIZ) || (iBaseHostStorage = (IBaseHostStorage) LIZ.getValue()) == null || !iBaseHostStorage.getBoolean("ep_classroom_video_lesson_user_guide_repo", strLIZ, false)) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ() {
        IBaseHostStorage iBaseHostStorage;
        String strLIZ = AccountUtils.LIZ();
        if (AccountUtils.LIZIZ(strLIZ) || (iBaseHostStorage = (IBaseHostStorage) LIZ.getValue()) == null || !iBaseHostStorage.getBoolean("ep_classroom_video_lesson_user_guide", strLIZ, false)) {
            return false;
        }
        return true;
    }
}
