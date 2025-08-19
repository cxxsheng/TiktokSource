package com.ss.android.ugc.aweme.sticker.mob.impl;

import X.C418540GMn;
import X.C673890QOq;
import X.InterfaceC2307201FCp;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.detector.PropTrayScanCount;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.abtest.UploadMattingPicCountExperiment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS37S2100000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS5S2101000_16;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AVUploadPicStickerMobHelper implements InterfaceC2307201FCp {
    public final ShortVideoContext LIZ;
    public final Function0<Effect> LIZIZ;

    @Override // X.InterfaceC2307201FCp
    public final void LIZ(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
    }

    @Override // X.InterfaceC2307201FCp
    public final void LIZLLL(String loadType) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
    }

    @Override // X.InterfaceC2307201FCp
    public final void LJI(Effect effect, String enterMethod, String text) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // X.InterfaceC2307201FCp
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC2307201FCp
    public final void LJIIJJI(Effect effect, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
    }

    @Override // X.InterfaceC2307201FCp
    public final void LJIIL(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    @Override // X.InterfaceC2307201FCp
    public final void LJIILIIL() {
    }

    @Override // X.InterfaceC2307201FCp
    public final String getCreationId() {
        return this.LIZ.F;
    }

    @Override // X.InterfaceC2307201FCp
    public final String getShootWay() {
        return this.LIZ.getEditReportModel().getShootWay();
    }

    @Override // X.InterfaceC2307201FCp
    public final int LJFF() {
        Lazy lazy = PropTrayScanCount.LIZ;
        if (((Number) lazy.getValue()).intValue() > 0) {
            if (C418540GMn.LJJJJZ(this.LIZIZ.invoke()) > 0) {
                return C418540GMn.LJJJJZ(this.LIZIZ.invoke());
            }
            return ((Number) lazy.getValue()).intValue();
        }
        return UploadMattingPicCountExperiment.LIZ();
    }

    @Override // X.InterfaceC2307201FCp
    public final void LIZIZ(final Map argsMap) {
        Intrinsics.checkNotNullParameter(argsMap, "argsMap");
        CreativeMonitorExperiment.LJII("tools_upload_sticker_performance", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.mob.impl.AVUploadPicStickerMobHelper$onMob$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(argsMap);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC2307201FCp
    public final void LIZJ(String str) {
        CreativeMonitorExperiment.LJII("prop_tray_show", new ALambdaS141S1100000_16(this, str, 47));
    }

    @Override // X.InterfaceC2307201FCp
    public final void LJII(Effect effect) {
        CreativeMonitorExperiment.LJII("prop_customized_click", new ALambdaS489S0200000_16(this, effect, 291));
    }

    @Override // X.InterfaceC2307201FCp
    public final void LJIIJ(String str, String str2) {
        CreativeMonitorExperiment.LJII("prop_tray_click", new ALambdaS37S2100000_16(this, str2, str, 9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AVUploadPicStickerMobHelper(ShortVideoContext shortVideoContext, Function0<? extends Effect> currentEffect) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(currentEffect, "currentEffect");
        this.LIZ = shortVideoContext;
        this.LIZIZ = currentEffect;
    }

    @Override // X.InterfaceC2307201FCp
    public final void LJ(C673890QOq c673890QOq, Effect effect) {
        String str;
        if (c673890QOq == null) {
            return;
        }
        if (c673890QOq.LIZLLL) {
            str = UGCMonitor.TYPE_PHOTO;
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        CreativeMonitorExperiment.LJII("prop_customized_click", new ALambdaS98S1200000_16(this, c673890QOq, str, 22));
    }

    @Override // X.InterfaceC2307201FCp
    public final void LJIIIZ(int i, Effect effect, String str, String clickContent, String str2) {
        Intrinsics.checkNotNullParameter(clickContent, "clickContent");
        CreativeMonitorExperiment.LJII("prop_customized_complete", new ALambdaS5S2101000_16(this, str, clickContent, i, 2));
    }
}
