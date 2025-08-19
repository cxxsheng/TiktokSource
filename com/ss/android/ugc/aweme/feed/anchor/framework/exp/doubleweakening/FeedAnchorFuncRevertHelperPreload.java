package com.ss.android.ugc.aweme.feed.anchor.framework.exp.doubleweakening;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("anchor_func_revert_helper_preload")
/* loaded from: classes.dex */
public final class FeedAnchorFuncRevertHelperPreload {

    @Group(isDefault = true, value = "默认配置")
    public static final int[] LIZ = new int[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedAnchorFuncRevertHelperPreload$list$2) new Function0<int[]>() { // from class: com.ss.android.ugc.aweme.feed.anchor.framework.exp.doubleweakening.FeedAnchorFuncRevertHelperPreload$list$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ int[] invoke() {
            Object objCreateFailure;
            int[] iArr = FeedAnchorFuncRevertHelperPreload.LIZ;
            try {
                objCreateFailure = (int[]) SettingsManager.getInstance().getValueSafely("anchor_func_revert_helper_preload", int[].class, FeedAnchorFuncRevertHelperPreload.LIZ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.an.fra1.exp1.doubleweakening.FeedAnchorFuncRevertHelperPreload$list$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            int[] iArr2 = (int[]) objCreateFailure;
            if (iArr2 == null) {
                return new int[0];
            }
            return iArr2;
        }
    });
}
