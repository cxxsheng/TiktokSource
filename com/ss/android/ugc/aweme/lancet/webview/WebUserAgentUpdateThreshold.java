package com.ss.android.ugc.aweme.lancet.webview;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("web_user_agent_update_threshold")
/* loaded from: classes.dex */
public final class WebUserAgentUpdateThreshold {

    @Group(isDefault = true, value = "立刻更新")
    public static final long IMMEDIATE = 0;
    public static final WebUserAgentUpdateThreshold INSTANCE = new WebUserAgentUpdateThreshold();
    public static final Lazy threshold$delegate = LazyKt__LazyJVMKt.lazy((WebUserAgentUpdateThreshold$threshold$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.lancet.webview.WebUserAgentUpdateThreshold$threshold$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            return Long.valueOf(ABManager.getInstance().getLongValue(true, "web_user_agent_update_threshold", 31744, 0L));
        }
    });

    private final long getThreshold() {
        return ((Number) threshold$delegate.getValue()).longValue();
    }

    @JvmStatic
    public static final boolean shouldUpdate(long j) {
        if (System.currentTimeMillis() - j >= INSTANCE.getThreshold()) {
            return true;
        }
        return false;
    }
}
