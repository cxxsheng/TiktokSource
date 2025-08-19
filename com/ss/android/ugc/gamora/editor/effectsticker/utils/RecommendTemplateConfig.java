package com.ss.android.ugc.gamora.editor.effectsticker.utils;

import X.C1098190eZi;
import X.C1776090wD6;
import X.C1875490ynQ;
import X.C1G59;
import X.C2268221DjV;
import X.C541840L6t;
import X.InterfaceC1094830eUI;
import X.InterfaceC1874870ymQ;
import X.InterfaceC1874950ymY;
import X.InterfaceC1875300yn7;
import X.InterfaceC281440Atn;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class RecommendTemplateConfig implements InterfaceC1874870ymQ, InterfaceC281440Atn, InterfaceC1875300yn7, InterfaceC1094830eUI, InterfaceC1874950ymY {
    @Override // X.InterfaceC1094830eUI
    public final ArrayList<String> LIZIZ() {
        Intrinsics.checkNotNullParameter(this, "this");
        return C1776090wD6.LIZ;
    }

    @Override // X.InterfaceC1875300yn7
    public final String getCutSameSdkVersion() {
        return C2268221DjV.LIZ().LJLJJL().LJIILL();
    }

    @Override // X.InterfaceC1874950ymY
    public final Asset LIZ(String str) {
        return C541840L6t.LIZ(str, null, null, null, 30);
    }

    @Override // X.InterfaceC1874950ymY
    public final String LIZLLL(String str) {
        return FileMetaInfoQueryManager.LIZLLL(13, str, false).LIZJ;
    }

    @Override // X.InterfaceC1874870ymQ
    public final void d(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1875490ynQ c1875490ynQ = C1875490ynQ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recommend_service ");
        sb.append(", ");
        sb.append(msg);
        C1G59.LIZJ(c1875490ynQ, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1874870ymQ
    public final void e(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1875490ynQ c1875490ynQ = C1875490ynQ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recommend_service ");
        sb.append(", ");
        sb.append(msg);
        C1G59.LJI(c1875490ynQ, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1874870ymQ
    public final void i(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1875490ynQ c1875490ynQ = C1875490ynQ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recommend_service ");
        sb.append(", ");
        sb.append(msg);
        C1G59.LJIILIIL(c1875490ynQ, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1874870ymQ
    public final void w(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1875490ynQ c1875490ynQ = C1875490ynQ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recommend_service ");
        sb.append(", ");
        sb.append(msg);
        C1G59.LJIJ(c1875490ynQ, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC281440Atn
    public final void onEventV3(String eventName, final Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendTemplateConfig_onEventV3, eventName:");
        sb.append(eventName);
        sb.append(", params:");
        sb.append(map);
        C1G59.LIZJ(c1098190eZi, StringBuilderCache.release(sb));
        CreativeMonitorExperiment.LJII(eventName, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.editor.effectsticker.utils.RecommendTemplateConfig.onEventV3.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(map);
                return Unit.INSTANCE;
            }
        });
    }
}
