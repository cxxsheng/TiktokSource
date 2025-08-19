package com.ss.android.ugc.aweme.listen.guide.action;

import X.C1351190l9m;
import X.C20193013sz;
import X.C20193413t3;
import X.InterfaceC20193313t2;
import com.bytedance.dux.tools.ToolsExtKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PlayModeActionGuide extends C20193013sz<C1351190l9m> {
    public static final PlayModeActionGuide b = new PlayModeActionGuide();

    @Override // X.C20193013sz, X.InterfaceC20193113t0
    public final List<InterfaceC20193313t2> LIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(C20193413t3.LIZ);
    }

    public static void LIZJ(C1351190l9m params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ToolsExtKt.runInUIThread(new ALambdaS871S0100000_40(params, 169));
    }

    public static void LIZIZ(String str) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_aweme_play_mode_guide_frequency", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.listen.guide.action.PlayModeActionGuide", "com.ss.android.ugc.aweme.listen.guide.action.PlayModeActionGuide", "logPlayModeGuideFrequencyHit", "(Ljava/lang/String;)V", "0");
    }
}
