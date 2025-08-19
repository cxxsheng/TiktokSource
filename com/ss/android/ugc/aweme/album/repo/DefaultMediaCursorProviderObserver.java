package com.ss.android.ugc.aweme.album.repo;

import X.AbstractC567390M7a;
import X.C1G59;
import X.C418110GKw;
import X.C567770M8m;
import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS117S0101000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DefaultMediaCursorProviderObserver extends AbstractC567390M7a {
    public static final DefaultMediaCursorProviderObserver LIZ = new DefaultMediaCursorProviderObserver();
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;

    @Override // X.AbstractC567390M7a, X.C0I31
    public final void LIZ() {
        C1G59.LJIILJJIL(C418110GKw.LIZIZ, "MediaRepoManager", "ParseStaleDataException");
        CreativeMonitorExperiment.LJ("event_material_repository_exception");
    }

    @Override // X.AbstractC567390M7a, X.C0I31
    public final void LJ() {
        C1G59.LJIILJJIL(C418110GKw.LIZIZ, "MediaRepoManager", "ParseIllegalStateException");
        CreativeMonitorExperiment.LJ("event_material_repository_parse_illegal_state_exception");
    }

    @Override // X.AbstractC567390M7a, X.C0M9F
    public final void LIZJ(int i, boolean z) {
        if (z) {
            LJ = System.currentTimeMillis();
        } else {
            CreativeMonitorExperiment.LJII("event_material_repository_combine_fetch", AFLambdaS367S0000000_13.get$arr$(41));
        }
    }

    @Override // X.AbstractC567390M7a, X.InterfaceC567510M7m
    public final void LJI(int i, boolean z) {
        if (z) {
            LIZJ = System.currentTimeMillis();
        } else {
            CreativeMonitorExperiment.LJII("event_material_repository_group_list", AFLambdaS367S0000000_13.get$arr$(42));
        }
    }

    @Override // X.C0M9I
    public final void LIZIZ(boolean z, MediaType mediaType, C567770M8m range, int i) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(range, "range");
        if (z) {
            SettingsManager.getInstance().getBooleanValue("enable_query_media_read_count_opt", true);
            LIZIZ = System.currentTimeMillis();
        } else {
            CreativeMonitorExperiment.LJII("event_material_repository_cursor_query", new ALambdaS117S0101000_13(mediaType, i, 2));
        }
    }

    @Override // X.AbstractC567390M7a, X.C0I31
    public final void LIZLLL(boolean z, final MediaType mediaType, final int i, final int i2, final long j) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        if (z) {
            LIZLLL = System.currentTimeMillis();
        } else {
            CreativeMonitorExperiment.LJII("event_material_repository_parse_media_list", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.repo.DefaultMediaCursorProviderObserver$observeParseMediaList$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    String str;
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    MediaType mediaType2 = mediaType;
                    Intrinsics.checkNotNullParameter(mediaType2, "<this>");
                    if (mediaType2 == MediaType.VIDEO) {
                        str = UGCMonitor.TYPE_VIDEO;
                    } else {
                        str = "image";
                    }
                    creativeMobEvent.appendParam("mediaType", str);
                    creativeMobEvent.appendParam("cost", System.currentTimeMillis() - DefaultMediaCursorProviderObserver.LIZLLL);
                    creativeMobEvent.appendParam("filterTimeCost", j);
                    creativeMobEvent.appendParam("requestCount", i);
                    creativeMobEvent.appendParam("actualCount", i2);
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
