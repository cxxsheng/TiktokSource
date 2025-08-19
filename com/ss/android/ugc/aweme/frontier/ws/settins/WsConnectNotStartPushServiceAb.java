package com.ss.android.ugc.aweme.frontier.ws.settins;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ws_connect_op_not_start_push_service")
/* loaded from: classes.dex */
public final class WsConnectNotStartPushServiceAb {

    @Group(isDefault = true, value = "默认对照组")
    public static final boolean DEFAULT = false;
    public static final WsConnectNotStartPushServiceAb INSTANCE = new WsConnectNotStartPushServiceAb();
    public static final Lazy finalValue$delegate = LazyKt__LazyJVMKt.lazy((WsConnectNotStartPushServiceAb$finalValue$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.frontier.ws.settins.WsConnectNotStartPushServiceAb$finalValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ws_connect_op_not_start_push_service", 31744, false));
        }
    });

    public final boolean isEnable() {
        return getFinalValue();
    }

    private final boolean getFinalValue() {
        return ((Boolean) finalValue$delegate.getValue()).booleanValue();
    }
}
