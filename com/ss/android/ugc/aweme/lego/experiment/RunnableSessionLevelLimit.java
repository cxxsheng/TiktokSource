package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("runnable_session_level_limit")
/* loaded from: classes.dex */
public final class RunnableSessionLevelLimit {

    @Group(isDefault = true, value = "关闭")
    public static final int DEFAULT = 8;
    public static final String REPO_RUNNABLE_SESSION_LEVEL_LIMIT = "repo_runnable_session_level_limit";
    public static final RunnableSessionLevelLimit INSTANCE = new RunnableSessionLevelLimit();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((RunnableSessionLevelLimit$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.lego.experiment.RunnableSessionLevelLimit$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i = 8;
            if (ProcessRuntime.INSTANCE.checkProcess(1)) {
                i = Keva.getRepo("ab_repo_cold_boot").getInt(RunnableSessionLevelLimit.REPO_RUNNABLE_SESSION_LEVEL_LIMIT, 8);
            }
            return Integer.valueOf(i);
        }
    });

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }

    public final void updateConfig() {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return;
        }
        Keva.getRepo("ab_repo_cold_boot").storeInt(REPO_RUNNABLE_SESSION_LEVEL_LIMIT, ABManager.getInstance().getIntValue(true, "runnable_session_level_limit", 31744, 8));
    }
}
