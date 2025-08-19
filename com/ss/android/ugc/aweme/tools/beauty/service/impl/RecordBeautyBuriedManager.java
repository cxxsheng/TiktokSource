package com.ss.android.ugc.aweme.tools.beauty.service.impl;

import X.C0T61;
import X.C0TM4;
import X.C0TM6;
import X.C1393160mFT;
import X.C1393170mFU;
import X.C430810Go8;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS111S1200000_29;
import kotlin.jvm.internal.ALambdaS154S1100000_29;
import kotlin.jvm.internal.ALambdaS19S1110000_29;
import kotlin.jvm.internal.ALambdaS22S1201000_29;
import kotlin.jvm.internal.ALambdaS44S2100000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS53S0210000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS98S0110000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class RecordBeautyBuriedManager extends C1393160mFT {
    public final ShortVideoContext LIZ;

    @Override // X.C1393160mFT, X.InterfaceC1393130mFQ
    public final void LIZJ() {
        CreativeMonitorExperiment.LJII("select_beautify_mode", new ALambdaS913S0100000_29(this, 599));
    }

    public RecordBeautyBuriedManager(ShortVideoContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    @Override // X.C1393160mFT, X.InterfaceC1393130mFQ
    public final void LIZ(BeautyCategory beautyCategory) {
        CreativeMonitorExperiment.LJII("click_beautify_category", new ALambdaS502S0200000_29(this, beautyCategory, 93));
    }

    @Override // X.C1393160mFT, X.InterfaceC1393130mFQ
    public final void LIZLLL(ComposerBeauty composerBeauty) {
        if (composerBeauty != null) {
            CreativeMonitorExperiment.LJII("click_beautify_mode_edit", new ALambdaS502S0200000_29(this, composerBeauty, 92));
        }
    }

    @Override // X.C1393160mFT, X.InterfaceC1393130mFQ
    public final void LJ(ComposerBeauty composerBeauty) {
        CreativeMonitorExperiment.LJII("reset_beautify_mode", new ALambdaS502S0200000_29(this, composerBeauty, 95));
    }

    @Override // X.C1393160mFT, X.InterfaceC1393130mFQ
    public final void LJI(ComposerBeauty composerBeauty) {
        CreativeMonitorExperiment.LJII("reset_beautify", new ALambdaS502S0200000_29(this, composerBeauty, 94));
    }

    @Override // X.C1393160mFT, X.InterfaceC1393130mFQ
    public final void LJIIIZ(ComposerBeauty composerBeauty) {
        if (composerBeauty != null) {
            CreativeMonitorExperiment.LJII("select_beautify", new ALambdaS502S0200000_29(composerBeauty, this, 96));
        }
    }

    @Override // X.C1393160mFT, X.InterfaceC1393130mFQ
    public final void LJIIJ(ComposerBeauty composerBeauty) {
        if (composerBeauty != null) {
            CreativeMonitorExperiment.LJII("select_beautify_mode", new ALambdaS502S0200000_29(this, composerBeauty, 97));
        }
    }

    @Override // X.C1393160mFT, X.InterfaceC1393130mFQ
    public final void LJIILIIL(C0TM6 info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ.T2 = C0TM4.LIZ(info);
    }

    @Override // X.C1393160mFT, X.InterfaceC1393130mFQ
    public final void buryEnableBeautyCategory(boolean z) {
        CreativeMonitorExperiment.LJII("click_beauty_switch", new ALambdaS98S0110000_29(this, z, 3));
    }

    @Override // X.C1393160mFT, X.InterfaceC1393130mFQ
    public final void LIZIZ(String selectedCategoryName) {
        Intrinsics.checkNotNullParameter(selectedCategoryName, "selectedCategoryName");
        CreativeMonitorExperiment.LJII("reset_beautify_all", new ALambdaS154S1100000_29(this, selectedCategoryName, 16));
    }

    @Override // X.C1393160mFT, X.InterfaceC1393130mFQ
    public final void LJIILJJIL(final int i, final long j) {
        CreativeMonitorExperiment.LJII("beautify_loading_finish", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.beauty.service.impl.RecordBeautyBuriedManager$mobBeautifyLoadingFinish$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                EventMapBuilder eventMapBuilderLIZ = C430810Go8.LIZ(this.this$0.LIZ);
                eventMapBuilderLIZ.appendParam("duration", j);
                eventMapBuilderLIZ.appendParam("status", i);
                creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.C1393160mFT, X.InterfaceC1393130mFQ
    public final void LJFF(String eventType, String selectedCategoryName) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(selectedCategoryName, "selectedCategoryName");
        CreativeMonitorExperiment.LJII("reset_beautify_popup", new ALambdaS44S2100000_29(this, eventType, selectedCategoryName, 2));
    }

    @Override // X.C1393160mFT, X.InterfaceC1393130mFQ
    public final void LJII(String enableBy, boolean z) {
        Intrinsics.checkNotNullParameter(enableBy, "enableBy");
        CreativeMonitorExperiment.LJII("enable_beautify", new ALambdaS19S1110000_29(this, z, enableBy, 3));
    }

    @Override // X.C1393160mFT, X.InterfaceC1393130mFQ
    public final void LJIIIIZZ(ComposerBeauty beautyCategory, String selectedCategoryName) {
        Intrinsics.checkNotNullParameter(beautyCategory, "beautyCategory");
        Intrinsics.checkNotNullParameter(selectedCategoryName, "selectedCategoryName");
        CreativeMonitorExperiment.LJII("click_beautify_sub_tab", new ALambdaS111S1200000_29(this, beautyCategory, selectedCategoryName, 5));
    }

    @Override // X.C1393160mFT, X.InterfaceC1393130mFQ
    public final void LJIIL(ComposerBeauty composerBeauty, String selectedCategoryName) {
        Intrinsics.checkNotNullParameter(selectedCategoryName, "selectedCategoryName");
        if (composerBeauty != null) {
            CreativeMonitorExperiment.LJFF("click_beautify_tab", C0T61.LIZIZ(this.LIZ), new ALambdaS111S1200000_29(this, composerBeauty, selectedCategoryName, 4));
        }
    }

    @Override // X.C1393160mFT, X.InterfaceC1393130mFQ
    public final void LJIILL(boolean z, BeautifySegmentInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        CreativeMonitorExperiment.LJII("exit_beautify_panel", new ALambdaS53S0210000_29(this, z, info, 3));
    }

    public static EventMapBuilder LJIILLIIL(ComposerBeauty composerBeauty, ShortVideoContext shortVideoContext) {
        EventMapBuilder eventMapBuilderLIZ = C430810Go8.LIZ(shortVideoContext);
        if (C1393170mFU.LJFF(composerBeauty)) {
            eventMapBuilderLIZ.appendParam("beautify_name_parent", composerBeauty.getParentName());
            eventMapBuilderLIZ.appendParam("beautify_id_parent", composerBeauty.getParentId());
            eventMapBuilderLIZ.appendParam("beautify_name_child", composerBeauty.getEffect().getName());
            eventMapBuilderLIZ.appendParam("beautify_id_child", composerBeauty.getEffect().getEffectId());
        } else {
            eventMapBuilderLIZ.appendParam("beautify_name_parent", composerBeauty.getEffect().getName());
            eventMapBuilderLIZ.appendParam("beautify_id_parent", composerBeauty.getEffect().getEffectId());
        }
        if (composerBeauty.getCategoryExtra() != null && composerBeauty.getCategoryExtra().getCategoryId().length() > 0 && composerBeauty.getCategoryExtra().getPrimaryPanelName().length() > 0) {
            eventMapBuilderLIZ.appendParam("beautify_category_id", composerBeauty.getCategoryExtra().getCategoryId());
            eventMapBuilderLIZ.appendParam("beautify_category_name", composerBeauty.getCategoryExtra().getPrimaryPanelName());
        }
        return eventMapBuilderLIZ;
    }

    @Override // X.C1393160mFT, X.InterfaceC1393130mFQ
    public final void LJIIJJI(int i, ComposerBeauty beautyCategory, String selectedCategoryName) {
        Intrinsics.checkNotNullParameter(beautyCategory, "beautyCategory");
        Intrinsics.checkNotNullParameter(selectedCategoryName, "selectedCategoryName");
        CreativeMonitorExperiment.LJII("adjust_beautify_param", new ALambdaS22S1201000_29(this, beautyCategory, selectedCategoryName, i, 2));
    }
}
