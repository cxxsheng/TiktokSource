package com.ss.android.ugc.aweme.sticker.types;

import X.C0R1H;
import X.C673890QOq;
import X.InterfaceC2307201FCp;
import X.InterfaceC697230RGk;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.abtest.UploadMattingPicCountExperiment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS19S1201000_16;
import kotlin.jvm.internal.ALambdaS19S2200000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class DiyPropMobHelper implements InterfaceC2307201FCp {
    public static final /* synthetic */ int LIZLLL = 0;
    public final ShortVideoContext LIZ;
    public final InterfaceC697230RGk LIZIZ;
    public final C0R1H LIZJ;

    @Override // X.InterfaceC2307201FCp
    public final void LIZ(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
    }

    @Override // X.InterfaceC2307201FCp
    public final void LIZLLL(String loadType) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
    }

    @Override // X.InterfaceC2307201FCp
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC2307201FCp
    public final void LJIIL(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    @Override // X.InterfaceC2307201FCp
    public final void LJIILIIL() {
    }

    @Override // X.InterfaceC2307201FCp
    public final int LJFF() {
        return UploadMattingPicCountExperiment.LIZ();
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
    public final void LIZIZ(final Map argsMap) {
        Intrinsics.checkNotNullParameter(argsMap, "argsMap");
        CreativeMonitorExperiment.LJII("tools_upload_sticker_performance", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.types.DiyPropMobHelper$onMob$1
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
        CreativeMonitorExperiment.LJII("prop_tray_show", new ALambdaS141S1100000_16(this, str, 54));
    }

    @Override // X.InterfaceC2307201FCp
    public final void LJII(Effect effect) {
        CreativeMonitorExperiment.LJII("prop_customized_click", new ALambdaS489S0200000_16(this, effect, 301));
    }

    @Override // X.InterfaceC2307201FCp
    public final void LJIIJ(String str, String str2) {
        CreativeMonitorExperiment.LJII("prop_tray_click", new ALambdaS141S1100000_16(this, str, 53));
    }

    @Override // X.InterfaceC2307201FCp
    public final void LJ(C673890QOq c673890QOq, Effect effect) {
        String effectId;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        LJIIIZ(1, effect, effectId, "pic", "prop_tab");
    }

    @Override // X.InterfaceC2307201FCp
    public final void LJIIJJI(Effect effect, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("prop_edit_text", new ALambdaS98S1200000_16(this, enterMethod, effect, 24));
    }

    public DiyPropMobHelper(ShortVideoContext shortVideoContext, InterfaceC697230RGk stickerApiComponent, C0R1H c0r1h) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(stickerApiComponent, "stickerApiComponent");
        this.LIZ = shortVideoContext;
        this.LIZIZ = stickerApiComponent;
        this.LIZJ = c0r1h;
    }

    @Override // X.InterfaceC2307201FCp
    public final void LJI(Effect effect, String enterMethod, String text) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(text, "text");
        CreativeMonitorExperiment.LJII("prop_edit_text_finish", new ALambdaS19S2200000_16(this, enterMethod, text, effect, 2));
    }

    @Override // X.InterfaceC2307201FCp
    public final void LJIIIZ(int i, Effect effect, String str, String clickContent, String str2) {
        Intrinsics.checkNotNullParameter(clickContent, "clickContent");
        CreativeMonitorExperiment.LJII("select_prop_content", new ALambdaS19S1201000_16(this, i, str2, effect, 2));
        CreativeMonitorExperiment.LJII("prop_upload_content_finish", new ALambdaS19S1201000_16(this, i, str2, effect, 3));
    }
}
