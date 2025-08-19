package kotlin.jvm.internal;

import X.C759160TjT;
import X.InterfaceC1879520ytv;
import X.InterfaceC679930Qey;
import X.InterfaceC739900StV;
import X.InterfaceC744940T3x;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.StickerMobHelper;
import com.ss.android.ugc.aweme.view.DuxMultiStylePrompt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.text.TextTopScene;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.edit.PoiStickerEditScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class ALambdaS99S1200000_17 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS99S1200000_17 aLambdaS99S1200000_17, Object obj) {
        AVMusic aVMusic = (AVMusic) aLambdaS99S1200000_17.l1;
        aVMusic.path = aLambdaS99S1200000_17.s0;
        InterfaceC1879520ytv interfaceC1879520ytv = (InterfaceC1879520ytv) aLambdaS99S1200000_17.l2;
        if (interfaceC1879520ytv != null) {
            interfaceC1879520ytv.LIZIZ(aVMusic, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS99S1200000_17 aLambdaS99S1200000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJJIJIIJIL = AdvancedEditMobHelperKt.LJJIJIIJIL((InterfaceC744940T3x) aLambdaS99S1200000_17.l2);
        Map<? extends String, ? extends String> map = (Map) aLambdaS99S1200000_17.l1;
        String str = aLambdaS99S1200000_17.s0;
        eventMapBuilderLJJIJIIJIL.appendParam(map);
        eventMapBuilderLJJIJIIJIL.appendParam("music_id", str);
        creativeMobEvent.appendParam(eventMapBuilderLJJIJIIJIL.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS99S1200000_17 aLambdaS99S1200000_17, Object obj) {
        if (aLambdaS99S1200000_17.s0 == null) {
            ((TextTopScene) aLambdaS99S1200000_17.l2).LLLILZ().m40(new ALambdaS490S0200000_17((Ref.ObjectRef) aLambdaS99S1200000_17.l1, (Ref.ObjectRef<DuxMultiStylePrompt>) aLambdaS99S1200000_17.l2, (TextTopScene) 427));
        } else {
            DuxMultiStylePrompt duxMultiStylePrompt = (DuxMultiStylePrompt) ((Ref.ObjectRef) aLambdaS99S1200000_17.l1).element;
            if (duxMultiStylePrompt != null) {
                duxMultiStylePrompt.LIZJ();
            }
            ((TextTopScene) aLambdaS99S1200000_17.l2).LLLIIL(aLambdaS99S1200000_17.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS99S1200000_17 aLambdaS99S1200000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("pen_type", aLambdaS99S1200000_17.s0);
        creativeMobEvent.appendParam("creation_id", ((InterfaceC744940T3x) aLambdaS99S1200000_17.l2).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC744940T3x) aLambdaS99S1200000_17.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", ((InterfaceC744940T3x) aLambdaS99S1200000_17.l2).getContentType());
        creativeMobEvent.appendParam("content_source", ((InterfaceC744940T3x) aLambdaS99S1200000_17.l2).getContentSource());
        Boolean bool = (Boolean) aLambdaS99S1200000_17.l1;
        if (bool != null) {
            if (C759160TjT.LIZLLL(bool)) {
                str = "auto";
            } else {
                str = "click";
            }
            creativeMobEvent.appendParam("enter_method", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS99S1200000_17 aLambdaS99S1200000_17, Object obj) {
        String propId;
        StickerMobParams stickerMobParams;
        StickerMobParams stickerMobParams2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        StickerMobHelper.LIZ((CreationData) aLambdaS99S1200000_17.l1, creativeMobEvent);
        creativeMobEvent.appendParam("enter_method", aLambdaS99S1200000_17.s0);
        BaseSticker baseSticker = (BaseSticker) aLambdaS99S1200000_17.l2;
        String tabId = null;
        if (baseSticker != null && (stickerMobParams2 = baseSticker.i) != null) {
            propId = stickerMobParams2.getPropId();
        } else {
            propId = null;
        }
        creativeMobEvent.appendParam("prop_id", propId);
        BaseSticker baseSticker2 = (BaseSticker) aLambdaS99S1200000_17.l2;
        if (baseSticker2 != null && (stickerMobParams = baseSticker2.i) != null) {
            tabId = stickerMobParams.getTabId();
        }
        creativeMobEvent.appendParam("tab_id", tabId);
        creativeMobEvent.appendParam("track_type", "prop");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS99S1200000_17 aLambdaS99S1200000_17, Object obj) {
        String propId;
        StickerMobParams stickerMobParams;
        StickerMobParams stickerMobParams2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        StickerMobHelper.LIZ((CreationData) aLambdaS99S1200000_17.l1, creativeMobEvent);
        creativeMobEvent.appendParam("enter_method", aLambdaS99S1200000_17.s0);
        BaseSticker baseSticker = (BaseSticker) aLambdaS99S1200000_17.l2;
        String tabId = null;
        if (baseSticker != null && (stickerMobParams2 = baseSticker.i) != null) {
            propId = stickerMobParams2.getPropId();
        } else {
            propId = null;
        }
        creativeMobEvent.appendParam("prop_id", propId);
        BaseSticker baseSticker2 = (BaseSticker) aLambdaS99S1200000_17.l2;
        if (baseSticker2 != null && (stickerMobParams = baseSticker2.i) != null) {
            tabId = stickerMobParams.getTabId();
        }
        creativeMobEvent.appendParam("tab_id", tabId);
        creativeMobEvent.appendParam("track_type", "prop");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS99S1200000_17 aLambdaS99S1200000_17, Object obj) {
        String propId;
        StickerMobParams stickerMobParams;
        StickerMobParams stickerMobParams2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        StickerMobHelper.LIZ((CreationData) aLambdaS99S1200000_17.l1, creativeMobEvent);
        creativeMobEvent.appendParam("enter_method", aLambdaS99S1200000_17.s0);
        BaseSticker baseSticker = (BaseSticker) aLambdaS99S1200000_17.l2;
        String tabId = null;
        if (baseSticker != null && (stickerMobParams2 = baseSticker.i) != null) {
            propId = stickerMobParams2.getPropId();
        } else {
            propId = null;
        }
        creativeMobEvent.appendParam("prop_id", propId);
        BaseSticker baseSticker2 = (BaseSticker) aLambdaS99S1200000_17.l2;
        if (baseSticker2 != null && (stickerMobParams = baseSticker2.i) != null) {
            tabId = stickerMobParams.getTabId();
        }
        creativeMobEvent.appendParam("tab_id", tabId);
        creativeMobEvent.appendParam("track_type", "prop");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS99S1200000_17 aLambdaS99S1200000_17, Object obj) {
        List poiStyles = (List) obj;
        Intrinsics.checkNotNullParameter(poiStyles, "poiStyles");
        if (!((PoiStickerEditScene) aLambdaS99S1200000_17.l2).i) {
            if (poiStyles.isEmpty()) {
                InterfaceC679930Qey interfaceC679930Qey = ((PoiStickerEditScene) aLambdaS99S1200000_17.l2).h;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                ((PoiStickerEditScene) aLambdaS99S1200000_17.l2).LLJJJIL((PoiStruct) aLambdaS99S1200000_17.l1, null, null, aLambdaS99S1200000_17.s0);
            } else {
                PoiStickerEditScene poiStickerEditScene = (PoiStickerEditScene) aLambdaS99S1200000_17.l2;
                PoiStruct poiStruct = (PoiStruct) aLambdaS99S1200000_17.l1;
                ((InterfaceC739900StV) poiStickerEditScene.f.getValue()).N10(new ALambdaS49S1300000_17(poiStickerEditScene, (PoiStickerEditScene) poiStruct, (PoiStruct) poiStyles, (List<? extends Effect>) aLambdaS99S1200000_17.s0, (String) 6), (Effect) poiStyles.get(0));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S1200000_17(PoiStickerEditScene poiStickerEditScene, PoiStruct poiStruct, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = poiStickerEditScene;
        this.l1 = poiStruct;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS99S1200000_17(String str, String str2, TextTopScene textTopScene, Ref.ObjectRef<DuxMultiStylePrompt> objectRef) {
        super(1);
        this.$t = objectRef;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = textTopScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S1200000_17(AVMusic aVMusic, String str, InterfaceC1879520ytv interfaceC1879520ytv, int i) {
        super(1);
        this.$t = i;
        this.l1 = aVMusic;
        this.s0 = str;
        this.l2 = interfaceC1879520ytv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S1200000_17(String str, InterfaceC744940T3x interfaceC744940T3x, Boolean bool, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = interfaceC744940T3x;
        this.l1 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS99S1200000_17(InterfaceC744940T3x interfaceC744940T3x, InterfaceC744940T3x interfaceC744940T3x2, Map<String, String> map, String str) {
        super(1);
        this.$t = str;
        this.l2 = interfaceC744940T3x;
        this.l1 = interfaceC744940T3x2;
        this.s0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S1200000_17(CreationData creationData, String str, BaseSticker baseSticker, int i) {
        super(1);
        this.$t = i;
        this.l1 = creationData;
        this.s0 = str;
        this.l2 = baseSticker;
    }
}
