package com.ss.android.ugc.aweme.sticker.text2.edit.ui;

import X.AbstractC737950SqM;
import X.C0T61;
import X.C1371380lgL;
import X.C677710QbO;
import X.C744300T1l;
import X.InterfaceC709600Rlj;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.editSticker.text.bean.InteractTextStructWrap;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.services.composer.track.TrackingContext;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$4;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS11S3100000_17;
import kotlin.jvm.internal.ALambdaS121S0101000_17;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.ALambdaS1S0203000_17;
import kotlin.jvm.internal.ALambdaS24S0500000_9;
import kotlin.jvm.internal.ALambdaS38S2100000_17;
import kotlin.jvm.internal.ALambdaS3S0302000_17;
import kotlin.jvm.internal.ALambdaS5S1102000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS95S0400000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VideoTextStickerInputLayoutHelper$textStickerInputMobListener$2$1 implements InterfaceC709600Rlj {
    public final /* synthetic */ VideoTextStickerInputLayoutHelper LIZ;

    @Override // X.InterfaceC709600Rlj
    public final void LJIIIZ() {
        CreativeMonitorExperiment.LJII("text_error_show", new ALambdaS901S0100000_17(this.LIZ, 237));
    }

    public final int LJIIZILJ() {
        AbstractC737950SqM abstractC737950SqM = this.LIZ.LIZIZ;
        if (abstractC737950SqM != null && abstractC737950SqM.LIZLLL != null) {
            if (Intrinsics.areEqual(abstractC737950SqM.LJFF(), Boolean.TRUE)) {
                return 2;
            }
            return 1;
        }
        return 0;
    }

    public VideoTextStickerInputLayoutHelper$textStickerInputMobListener$2$1(VideoTextStickerInputLayoutHelper videoTextStickerInputLayoutHelper) {
        this.LIZ = videoTextStickerInputLayoutHelper;
    }

    @Override // X.InterfaceC709600Rlj
    public final void LJFF(int i) {
        if (i != 1 && i != 3) {
            CreativeMonitorExperiment.LJII("sticker_hide_keyboard_error", new ALambdaS121S0101000_17(this.LIZ, i, 18));
        }
    }

    @Override // X.C0T21
    public final void LJI(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("change_edit_page_text_mode", new ALambdaS142S1100000_17(this.LIZ, tabName, 36));
    }

    @Override // X.C0T21
    public final void LJII(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("click_tag_entrance", new ALambdaS142S1100000_17(this.LIZ, enterMethod, 38));
    }

    @Override // X.InterfaceC709600Rlj
    public final void LJIIIIZZ(int i) {
        if (i != 0 && i != 2) {
            CreativeMonitorExperiment.LJII("sticker_show_keyboard_error", new ALambdaS121S0101000_17(this.LIZ, i, 19));
        }
    }

    @Override // X.InterfaceC709600Rlj
    public final void LJIIJ(String interact) {
        Intrinsics.checkNotNullParameter(interact, "interact");
        CreativeMonitorExperiment.LJII("click_text_mention_hashtag", new ALambdaS142S1100000_17(this.LIZ, interact, 39));
    }

    @Override // X.C0T21
    public final void LJIIL(List<TextStickerTextWrap> warps) {
        Intrinsics.checkNotNullParameter(warps, "warps");
        LJ(warps, "", null, null, null, null);
    }

    @Override // X.C0T21
    public final void LJIILIIL(String toStatus) {
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        CreativeMonitorExperiment.LJII("change_text_mode", new ALambdaS142S1100000_17(this.LIZ, toStatus, 35));
    }

    @Override // X.C0T21
    public final void LJIILJJIL(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJFF("click_at_entrance", C0T61.LJ(this.LIZ.LIZ), new ALambdaS142S1100000_17(this.LIZ, enterMethod, 37));
    }

    @Override // X.C0T21
    public final void LIZ(int i) {
        Pair<Integer, Integer> pairLIZJ = this.LIZ.LIZ.getMobData().LIZJ();
        if (pairLIZJ == null) {
            pairLIZJ = new Pair<>(0, 0);
        }
        CreativeMonitorExperiment.LJFF("select_text_style", C0T61.LJ(this.LIZ.LIZ), new ALambdaS1S0203000_17(this.LIZ, i, this, pairLIZJ.getFirst().intValue(), pairLIZJ.getSecond().intValue(), 1));
    }

    @Override // X.C0T21
    public final void LIZIZ(C1371380lgL type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Pair<Integer, Integer> pairLIZJ = this.LIZ.LIZ.getMobData().LIZJ();
        if (pairLIZJ == null) {
            pairLIZJ = new Pair<>(0, 0);
        }
        CreativeMonitorExperiment.LJII("select_text_font", new ALambdaS3S0302000_17(this.LIZ, type, this, pairLIZJ.getFirst().intValue(), pairLIZJ.getSecond().intValue(), 0));
    }

    @Override // X.C0T21
    public final void LJIIJJI(final String alignStr) {
        Intrinsics.checkNotNullParameter(alignStr, "alignStr");
        Pair<Integer, Integer> pairLIZJ = this.LIZ.LIZ.getMobData().LIZJ();
        if (pairLIZJ == null) {
            pairLIZJ = new Pair<>(0, 0);
        }
        final int iIntValue = pairLIZJ.getFirst().intValue();
        final int iIntValue2 = pairLIZJ.getSecond().intValue();
        TrackExtKt$asTrackingContext$4 trackExtKt$asTrackingContext$4LJ = C0T61.LJ(this.LIZ.LIZ);
        final VideoTextStickerInputLayoutHelper videoTextStickerInputLayoutHelper = this.LIZ;
        CreativeMonitorExperiment.LJFF("select_text_paragraph", trackExtKt$asTrackingContext$4LJ, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.text2.edit.ui.VideoTextStickerInputLayoutHelper$textStickerInputMobListener$2$1$onTextAlignClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                EventMapBuilder eventMapBuilderLIZ = VideoTextStickerInputLayoutHelper.LIZ(videoTextStickerInputLayoutHelper);
                eventMapBuilderLIZ.appendParam("paragraph_style", alignStr);
                eventMapBuilderLIZ.appendParam("is_subtitle", 0);
                eventMapBuilderLIZ.appendParam("is_text_template_used", this.LJIIZILJ());
                eventMapBuilderLIZ.appendParam("mix_type", C677710QbO.LIZ(iIntValue, iIntValue2, 0));
                if (videoTextStickerInputLayoutHelper.LIZ.getShortVideoContext().getEditReportModel().getRealFromDraft()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                eventMapBuilderLIZ.appendParam("is_draft", str);
                eventMapBuilderLIZ.appendParam("is_sync_page", AdvancedEditMobHelperKt.LIZ);
                creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.C0T21
    public final void LJIILLIIL(int i) {
        Pair<Integer, Integer> pairLIZJ = this.LIZ.LIZ.getMobData().LIZJ();
        if (pairLIZJ == null) {
            pairLIZJ = new Pair<>(0, 0);
        }
        CreativeMonitorExperiment.LJFF("select_text_color", C0T61.LJ(this.LIZ.LIZ), new ALambdaS1S0203000_17(this.LIZ, i, this, pairLIZJ.getFirst().intValue(), pairLIZJ.getSecond().intValue(), 0));
    }

    @Override // X.C0T21
    public final void LIZJ(String tabName, String changeMethod) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(changeMethod, "changeMethod");
        CreativeMonitorExperiment.LJII("change_text_template_tab", new ALambdaS38S2100000_17(this.LIZ, tabName, changeMethod, 7));
    }

    @Override // X.C0T21
    public final void LIZLLL(int i, int i2) {
        CreativeMonitorExperiment.LJII("add_hashtag_at_sticker", new ALambdaS5S1102000_17(this.LIZ, "text_entrance", i, i2, 1));
    }

    @Override // X.InterfaceC709600Rlj
    public final void LJIILL(String actionType, String str, String str2) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        CreativeMonitorExperiment.LJII("text_error_floating_layer_action", new ALambdaS11S3100000_17(this.LIZ, actionType, str, str2, 3));
    }

    @Override // X.InterfaceC709600Rlj, X.C0T21
    public void onTextTemplateEvent(String event, Effect effect, EffectCategoryModel effectCategoryModel, Map<String, String> map, Object obj) {
        TrackingContext trackingContext;
        Intrinsics.checkNotNullParameter(event, "event");
        if (obj instanceof TrackingContext) {
            trackingContext = (TrackingContext) obj;
        } else {
            trackingContext = null;
        }
        CreativeMonitorExperiment.LJFF(event, trackingContext, new ALambdaS95S0400000_17(this.LIZ, (VideoTextStickerInputLayoutHelper) effect, (Effect) effectCategoryModel, (EffectCategoryModel) map, (Map<String, String>) 5));
    }

    @Override // X.InterfaceC709600Rlj
    public final void LJ(List<TextStickerTextWrap> warps, String eventFrom, Integer num, Boolean bool, Boolean bool2, Boolean bool3) {
        String text;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        int length;
        Pair<String, List<InteractTextStructWrap>> strPair;
        String first;
        Intrinsics.checkNotNullParameter(warps, "warps");
        Intrinsics.checkNotNullParameter(eventFrom, "eventFrom");
        boolean zLJIIL = C744300T1l.LJIIL(warps);
        boolean zLJIIJJI = C744300T1l.LJIIJJI(warps);
        EventMapBuilder eventMapBuilderLIZ = VideoTextStickerInputLayoutHelper.LIZ(this.LIZ);
        boolean zBooleanValue3 = false;
        if (zLJIIL) {
            eventMapBuilderLIZ.appendParam("text_added", ProfileManager.VERSION);
            TextStickerTextWrap textStickerTextWrap = (TextStickerTextWrap) CollectionsKt___CollectionsKt.firstOrNull((List) warps);
            if (textStickerTextWrap != null && (strPair = textStickerTextWrap.getStrPair()) != null && (first = strPair.getFirst()) != null) {
                length = first.length();
            } else {
                length = 0;
            }
            eventMapBuilderLIZ.appendParam("string_num", String.valueOf(length));
            if (zLJIIJJI) {
                eventMapBuilderLIZ.appendParam("anchor_added", ProfileManager.VERSION);
                eventMapBuilderLIZ.appendParam("anchor_type", "wiki");
            }
            eventMapBuilderLIZ.appendParam("event_from", eventFrom);
        }
        eventMapBuilderLIZ.appendParam("is_ai_generated_text", 0);
        eventMapBuilderLIZ.appendParam("ai_generated_text_cnt", 0);
        VideoTextStickerInputLayoutHelper videoTextStickerInputLayoutHelper = this.LIZ;
        TextStickerTextWrap textStickerTextWrap2 = (TextStickerTextWrap) CollectionsKt___CollectionsKt.firstOrNull((List) warps);
        if (textStickerTextWrap2 != null) {
            text = textStickerTextWrap2.getText();
        } else {
            text = null;
        }
        Intrinsics.areEqual("", text);
        videoTextStickerInputLayoutHelper.getClass();
        eventMapBuilderLIZ.appendParam("is_use_ai_text", 0);
        CreativeMonitorExperiment.LJFF("text_complete", C0T61.LJ(this.LIZ.LIZ), new ALambdaS24S0500000_9(eventMapBuilderLIZ, num, bool, bool2, bool3, 5));
        EditReportModel editReportModel = this.LIZ.LIZ.getShortVideoContext().getEditReportModel();
        if (bool3 != null) {
            zBooleanValue = bool3.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
        if (bool2 != null) {
            zBooleanValue2 = bool2.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue2);
        if (bool != null) {
            zBooleanValue3 = bool.booleanValue();
        }
        editReportModel.setTextStickerInput(new Triple<>(boolValueOf, boolValueOf2, Boolean.valueOf(zBooleanValue3)));
    }
}
