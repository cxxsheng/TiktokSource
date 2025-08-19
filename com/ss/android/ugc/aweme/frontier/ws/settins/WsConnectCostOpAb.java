package com.ss.android.ugc.aweme.frontier.ws.settins;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ws_connect_op")
/* loaded from: classes.dex */
public final class WsConnectCostOpAb {
    public static final int CHANGE_SDK = 1;
    public static final int CHANGE_SDK_AND_TASK_ADD_ADVANCE = 2;
    public static final int CHANGE_SDK_AND_TASK_ADD_ADVANCE_AND_BACKGROUND = 3;
    public static final int CHANGE_SDK_AND_TASK_ADD_ADVANCE_AND_BACKGROUND_AND_NO_PUSH = 4;

    @Group(isDefault = true, value = "默认对照组")
    public static final int DEFAULT = 0;
    public static final int NO_CHANGE = 0;
    public static final WsConnectCostOpAb INSTANCE = new WsConnectCostOpAb();
    public static final Lazy finalValue$delegate = LazyKt__LazyJVMKt.lazy((WsConnectCostOpAb$finalValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.frontier.ws.settins.WsConnectCostOpAb$finalValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZJ(WsConnectCostOpAb.DEFAULT, "ws_connect_op", "com/ss/android/ugc/aweme/frontier/ws/settins/WsConnectCostOpAb", "ExpGroup1"));
        }
    });

    public final int getDEFAULT() {
        return DEFAULT;
    }

    private final int getFinalValue() {
        return ((Number) finalValue$delegate.getValue()).intValue();
    }

    public final boolean disableStartListenMainProcessService() {
        if (getFinalValue() == 4) {
            return true;
        }
        return false;
    }

    public final boolean enableAddTaskAdvance() {
        if (getFinalValue() >= 2) {
            return true;
        }
        return false;
    }

    public final boolean enableTaskWorkTypeBackground() {
        if (getFinalValue() >= 3) {
            return true;
        }
        return false;
    }

    public final boolean enableWsConnectOp() {
        if (getFinalValue() >= 1) {
            return true;
        }
        return false;
    }
}
