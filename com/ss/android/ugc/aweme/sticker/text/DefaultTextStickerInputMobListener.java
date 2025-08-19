package com.ss.android.ugc.aweme.sticker.text;

import X.C0RJL;
import X.C0T21;
import X.C1371380lgL;
import X.C709590Rli;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editSticker.text.bean.InteractTextStructWrap;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS148S0101000_52;
import kotlin.jvm.internal.ALambdaS176S1100000_52;
import kotlin.jvm.internal.ALambdaS524S0200000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class DefaultTextStickerInputMobListener implements C0T21 {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final String LJFF;

    @Override // X.C0T21
    public final void LIZ(int i) {
        CreativeMonitorExperiment.LJII("select_text_style", new ALambdaS148S0101000_52(this, i, 2));
    }

    @Override // X.C0T21
    public final void LJIILLIIL(int i) {
        CreativeMonitorExperiment.LJII("select_text_color", new ALambdaS148S0101000_52(this, i, 1));
    }

    @Override // X.C0T21
    public final void LIZIZ(C1371380lgL type) {
        Intrinsics.checkNotNullParameter(type, "type");
        CreativeMonitorExperiment.LJII("select_text_font", new ALambdaS524S0200000_52(this, type, 134));
    }

    @Override // X.C0T21
    public final void LJII(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("click_tag_entrance", new ALambdaS176S1100000_52(this, enterMethod, 15));
    }

    @Override // X.C0T21
    public final void LJIIJJI(String alignStr) {
        Intrinsics.checkNotNullParameter(alignStr, "alignStr");
        CreativeMonitorExperiment.LJII("select_text_paragraph", new ALambdaS176S1100000_52(this, alignStr, 16));
    }

    @Override // X.C0T21
    public final void LJIILIIL(String toStatus) {
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        CreativeMonitorExperiment.LJII("change_text_mode", new ALambdaS176S1100000_52(this, toStatus, 13));
    }

    @Override // X.C0T21
    public final void LJIILJJIL(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("click_at_entrance", new ALambdaS176S1100000_52(this, enterMethod, 14));
    }

    @Override // X.C0T21
    public final void LJIIL(List<TextStickerTextWrap> wraps) {
        int length;
        Pair<String, List<InteractTextStructWrap>> strPair;
        String first;
        Intrinsics.checkNotNullParameter(wraps, "wraps");
        EventMapBuilder eventMapBuilderLIZ = C0RJL.LIZ(this.LIZJ, this.LIZ, this.LIZIZ, this.LJFF, this.LIZLLL, this.LJ);
        TextStickerTextWrap textStickerTextWrap = (TextStickerTextWrap) CollectionsKt___CollectionsKt.firstOrNull((List) wraps);
        if (textStickerTextWrap != null && (strPair = textStickerTextWrap.getStrPair()) != null && (first = strPair.getFirst()) != null) {
            length = first.length();
        } else {
            length = 0;
        }
        eventMapBuilderLIZ.appendParam("string_num", String.valueOf(length));
        final Map<String, String> mapBuilder = eventMapBuilderLIZ.builder();
        CreativeMonitorExperiment.LJII("text_complete", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.text.DefaultTextStickerInputMobListener$onCompleteClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(mapBuilder);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.C0T21
    public final void LIZLLL(final int i, final int i2) {
        final String str = "text_entrance";
        CreativeMonitorExperiment.LJII("change_text_mode", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.text.DefaultTextStickerInputMobListener$onAddMentionHashTagSticker$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                DefaultTextStickerInputMobListener defaultTextStickerInputMobListener = this.this$0;
                String str2 = defaultTextStickerInputMobListener.LIZ;
                String str3 = defaultTextStickerInputMobListener.LIZIZ;
                EventMapBuilder eventMapBuilderLIZ = C0RJL.LIZ(defaultTextStickerInputMobListener.LIZJ, str2, str3, defaultTextStickerInputMobListener.LJFF, defaultTextStickerInputMobListener.LIZLLL, defaultTextStickerInputMobListener.LJ);
                eventMapBuilderLIZ.appendParam("selected_from", str);
                eventMapBuilderLIZ.appendParam("at_cnt", i);
                eventMapBuilderLIZ.appendParam("tag_cnt", i2);
                creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.C0T21
    public void onTextTemplateEvent(String str, Effect effect, EffectCategoryModel effectCategoryModel, Map<String, String> map, Object obj) {
        C709590Rli.onTextTemplateEvent(this, str, effect, effectCategoryModel, map, obj);
    }

    public DefaultTextStickerInputMobListener(boolean z, String shootWay, String creationId, String cameraType, boolean z2) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(cameraType, "cameraType");
        this.LIZ = shootWay;
        this.LIZIZ = creationId;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = true;
        this.LJFF = cameraType;
    }
}
