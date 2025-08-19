package com.ss.android.ugc.aweme.feed.model.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("url_compressed_crash_ab")
/* loaded from: classes.dex */
public final class UrlCompressedCrashAB {

    @Group(isDefault = true)
    public static final boolean DEFAULT = false;
    public static final UrlCompressedCrashAB INSTANCE = new UrlCompressedCrashAB();
    public static final Lazy isEnable$delegate = LazyKt__LazyJVMKt.lazy((UrlCompressedCrashAB$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.model.utils.UrlCompressedCrashAB$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "url_compressed_crash_ab", 31744, false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.ut.UrlCompressedCrashAB$isEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = Boolean.FALSE;
            }
            return (Boolean) objCreateFailure;
        }
    });

    public static boolean LIZ() {
        return ((Boolean) isEnable$delegate.getValue()).booleanValue();
    }
}
