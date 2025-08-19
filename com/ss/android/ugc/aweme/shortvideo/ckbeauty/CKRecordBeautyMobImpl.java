package com.ss.android.ugc.aweme.shortvideo.ckbeauty;

import X.C0T61;
import X.C1391640mD1;
import X.C1391680mD5;
import X.C430810Go8;
import X.InterfaceC691050Qwu;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$1;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S3110000_16;
import kotlin.jvm.internal.ALambdaS28S0500000_16;
import kotlin.jvm.internal.ALambdaS44S0210000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS4S3000000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS94S0400000_16;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CKRecordBeautyMobImpl implements InterfaceC691050Qwu {
    public final ShortVideoContext LIZ;

    @Override // X.InterfaceC691050Qwu
    public final void LIZ() {
        CreativeMonitorExperiment.LJII("show_beautify_panel", new ALambdaS900S0100000_16(this, 424));
    }

    public CKRecordBeautyMobImpl(ShortVideoContext shortVideoContext) {
        this.LIZ = shortVideoContext;
    }

    @Override // X.InterfaceC691050Qwu
    public final void LJIILLIIL(final List<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        CreativeMonitorExperiment.LJII("beauty_download_state_check", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ckbeauty.CKRecordBeautyMobImpl$mobIsEffectReadyLite$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("msg", CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC691050Qwu
    public final void LIZIZ(C1391640mD1 item) {
        Intrinsics.checkNotNullParameter(item, "item");
        CreativeMonitorExperiment.LJII("beautify_style_show", new ALambdaS900S0100000_16(item, 425));
    }

    @Override // X.InterfaceC691050Qwu
    public final void LIZJ(C1391640mD1 item) {
        Intrinsics.checkNotNullParameter(item, "item");
        CreativeMonitorExperiment.LJII("beautify_style_cancel_click", new ALambdaS900S0100000_16(item, 422));
    }

    @Override // X.InterfaceC691050Qwu
    public final void LJ(C1391680mD5 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        CreativeMonitorExperiment.LJII("select_beautify_mode", new ALambdaS489S0200000_16(this, data, 181));
    }

    @Override // X.InterfaceC691050Qwu
    public final void LJII(C1391680mD5 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        CreativeMonitorExperiment.LJII("click_beautify_category", new ALambdaS489S0200000_16(this, data, 179));
    }

    @Override // X.InterfaceC691050Qwu
    public final void LJIILJJIL(C1391680mD5 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        CreativeMonitorExperiment.LJII("reset_beautify_all", new ALambdaS489S0200000_16(this, data, 180));
    }

    public static EventMapBuilder LJIJ(ShortVideoContext shortVideoContext) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", shortVideoContext.F);
        eventMapBuilderNewBuilder.appendParam("shoot_way", shortVideoContext.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("entrance", shortVideoContext.getEditReportModel().getShootEntrance());
        eventMapBuilderNewBuilder.appendParam("content_source", shortVideoContext.getEditReportModel().getContentSource());
        eventMapBuilderNewBuilder.appendParam("content_type", shortVideoContext.getEditReportModel().getContentType());
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_shoot_page");
        return eventMapBuilderNewBuilder;
    }

    @Override // X.InterfaceC691050Qwu
    public final void LJFF(C1391680mD5 data, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(data, "data");
        CreativeMonitorExperiment.LJII("reset_beautify_popup", new ALambdaS98S1200000_16(this, eventType, data, 5));
    }

    @Override // X.InterfaceC691050Qwu
    public final void LJIIL(boolean z, BeautifySegmentInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        CreativeMonitorExperiment.LJII("exit_beautify_panel", new ALambdaS44S0210000_16(this, z, info, 3));
    }

    @Override // X.InterfaceC691050Qwu
    public final void LJIIJJI(C1391680mD5 category, C1391640mD1 item) {
        Object obj;
        Object next;
        List<C1391640mD1> list;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(item, "item");
        if (!item.LJIIIZ() && !item.LJIILIIL()) {
            Iterator<T> it = category.LIZJ.iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (((C1391640mD1) next).LJIILIIL()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1391640mD1 c1391640mD1 = (C1391640mD1) next;
            if (c1391640mD1 != null && (list = c1391640mD1.LIZJ) != null) {
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (Intrinsics.areEqual(((C1391640mD1) next2).LJIIIIZZ(), item.LJIIIIZZ())) {
                        obj = next2;
                        break;
                    }
                }
                item = (C1391640mD1) obj;
            } else {
                item = null;
            }
        }
        CreativeMonitorExperiment.LJII("beautify_style_click", new ALambdaS900S0100000_16(item, 423));
    }

    @Override // X.InterfaceC691050Qwu
    public final void LJIIIIZZ(final int i, final long j, final Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        CreativeMonitorExperiment.LJII("beautify_loading_finish", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ckbeauty.CKRecordBeautyMobImpl$mobLoadingDataFinish$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                Map<String, String> mapBuilder;
                EventMapBuilder eventMapBuilderLJIJ;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                ShortVideoContext shortVideoContext = this.this$0.LIZ;
                if (shortVideoContext != null && (eventMapBuilderLJIJ = CKRecordBeautyMobImpl.LJIJ(shortVideoContext)) != null) {
                    mapBuilder = eventMapBuilderLJIJ.builder();
                } else {
                    mapBuilder = null;
                }
                creativeMobEvent.appendParam(mapBuilder);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("status", i);
                creativeMobEvent.appendParam(map);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC691050Qwu
    public final void LJIIIZ(String netStatus, String type, String toastStatus) {
        Intrinsics.checkNotNullParameter(netStatus, "netStatus");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(toastStatus, "toastStatus");
        CreativeMonitorExperiment.LJII("tools_record_beauty_optimize_toast_show", new ALambdaS4S3000000_16(netStatus, type, toastStatus, 0));
    }

    @Override // X.InterfaceC691050Qwu
    public final void LJIIJ(C1391680mD5 tab, C1391680mD5 c1391680mD5, C1391640mD1 data) {
        TrackExtKt$asTrackingContext$1 trackExtKt$asTrackingContext$1LIZIZ;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(data, "data");
        ShortVideoContext shortVideoContext = this.LIZ;
        if (shortVideoContext != null) {
            trackExtKt$asTrackingContext$1LIZIZ = C0T61.LIZIZ(shortVideoContext);
        } else {
            trackExtKt$asTrackingContext$1LIZIZ = null;
        }
        CreativeMonitorExperiment.LJFF("click_beautify_tab", trackExtKt$asTrackingContext$1LIZIZ, new ALambdaS94S0400000_16(this, data, c1391680mD5, tab, 22));
    }

    @Override // X.InterfaceC691050Qwu
    public final void LJIILIIL(C1391680mD5 tab, C1391680mD5 c1391680mD5, C1391640mD1 c1391640mD1, C1391640mD1 data) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(data, "data");
        CreativeMonitorExperiment.LJII("click_beautify_sub_tab", new ALambdaS28S0500000_16(this, data, c1391640mD1, c1391680mD5, tab, 5));
    }

    @Override // X.InterfaceC691050Qwu
    public final void LJIILL(C1391680mD5 tab, C1391680mD5 c1391680mD5, C1391640mD1 c1391640mD1, C1391640mD1 data) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(data, "data");
        CreativeMonitorExperiment.LJII("adjust_beautify_param", new ALambdaS28S0500000_16(this, data, c1391640mD1, c1391680mD5, tab, 4));
    }

    public static EventMapBuilder LJIIZILJ(ShortVideoContext shortVideoContext, C1391640mD1 c1391640mD1, C1391640mD1 c1391640mD12, C1391680mD5 c1391680mD5) {
        EventMapBuilder eventMapBuilderLIZ = C430810Go8.LIZ(shortVideoContext);
        if (c1391640mD12 != null) {
            eventMapBuilderLIZ.appendParam("beautify_name_child", c1391640mD1.LIZ.getName());
            eventMapBuilderLIZ.appendParam("beautify_id_child", c1391640mD1.LIZ.getEffectId());
            eventMapBuilderLIZ.appendParam("beautify_name_parent", c1391640mD12.LIZ.getName());
            eventMapBuilderLIZ.appendParam("beautify_id_parent", c1391640mD12.LIZ.getEffectId());
        } else {
            eventMapBuilderLIZ.appendParam("beautify_name_parent", c1391640mD1.LIZ.getName());
            eventMapBuilderLIZ.appendParam("beautify_id_parent", c1391640mD1.LIZ.getEffectId());
        }
        if (c1391680mD5 != null) {
            eventMapBuilderLIZ.appendParam("beautify_category_id", c1391680mD5.LIZ.LIZIZ);
            eventMapBuilderLIZ.appendParam("beautify_category_name", c1391680mD5.LIZ.LIZ);
        }
        return eventMapBuilderLIZ;
    }

    @Override // X.InterfaceC691050Qwu
    public final void LJI(final int i, final String panel, final String msg, final String str, final Map map) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(map, "map");
        CreativeMonitorExperiment.LJII("beauty_fetch_effect_list", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ckbeauty.CKRecordBeautyMobImpl$mobBeautyListFetch$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("panel", panel);
                creativeMobEvent.appendParam("code", String.valueOf(i));
                creativeMobEvent.appendParam("msg", msg);
                String str2 = str;
                if (str2 == null) {
                    str2 = "";
                }
                creativeMobEvent.appendParam("extra_msg", str2);
                creativeMobEvent.appendParam(map);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC691050Qwu
    public final void LIZLLL(boolean z, String errorCode, String msg, C1391640mD1 data, String duration) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(duration, "duration");
        CreativeMonitorExperiment.LJII("beauty_resource_download", new ALambdaS1S3110000_16(z, msg, errorCode, data, duration, 0));
    }
}
