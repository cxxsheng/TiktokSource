package kotlin.jvm.internal;

import X.C2268221DjV;
import X.C620802Nn;
import X.C712410RqG;
import X.C721230SAs;
import X.C737430SpW;
import X.C741130SvU;
import X.C741140SvV;
import X.C741150SvW;
import X.C744300T1l;
import X.InterfaceC679930Qey;
import X.InterfaceC716890RxU;
import X.InterfaceC744940T3x;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editSticker.text.bean.InteractTextStructWrap;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.text2.edit.ui.TextStickerInputLayoutHelper;
import com.ss.android.ugc.aweme.sticker.text2.edit.ui.TextStickerInputLayoutHelper$textStickerInputMobListener$2$1;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.FastImportSaveHandler;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.BottomBarMobHelper;
import com.ss.android.ugc.aweme.tools.infini.sticker.utils.StickerDragPerfHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.music.EditMusicViewModel;
import com.ss.android.ugc.gamora.editor.music.MusicCheckHelper;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.edit.PoiStickerEditScene;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import java.io.File;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public class ALambdaS49S1300000_17 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS49S1300000_17 aLambdaS49S1300000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        BottomBarMobHelper.LIZ((CreationData) aLambdaS49S1300000_17.l1, creativeMobEvent);
        creativeMobEvent.appendParamIfNotNull("from_status", BottomBarMobHelper.LIZIZ((BottomBarMenu) aLambdaS49S1300000_17.l2));
        creativeMobEvent.appendParamIfNotNull("to_status", BottomBarMobHelper.LIZIZ((BottomBarMenu) aLambdaS49S1300000_17.l3));
        creativeMobEvent.appendParamIfNotNull("enter_method", aLambdaS49S1300000_17.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS49S1300000_17 aLambdaS49S1300000_17, Object obj) {
        Effect effect = (Effect) obj;
        PoiStickerEditScene poiStickerEditScene = (PoiStickerEditScene) aLambdaS49S1300000_17.l3;
        if (!poiStickerEditScene.i) {
            InterfaceC679930Qey interfaceC679930Qey = poiStickerEditScene.h;
            if (interfaceC679930Qey != null) {
                interfaceC679930Qey.dismiss();
            }
            if (effect == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[PoiStickerEditScene:addPoiStickerWithStyle] downloadedEffect: ");
                sb.append((PoiStruct) aLambdaS49S1300000_17.l1);
                C737430SpW.LIZIZ(StringBuilderCache.release(sb));
            } else {
                ((PoiStickerEditScene) aLambdaS49S1300000_17.l3).LLJJJIL((PoiStruct) aLambdaS49S1300000_17.l1, effect, (List) aLambdaS49S1300000_17.l2, aLambdaS49S1300000_17.s0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS49S1300000_17 aLambdaS49S1300000_17, Object obj) {
        VideoCutInfo videoCutInfoCopy;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((FastImportSaveHandler) aLambdaS49S1300000_17.l3).LIZIZ.put(((EditVideoSegment) aLambdaS49S1300000_17.l2).getVideoPath(), StringsKt__StringsKt.removeSuffix(it, (CharSequence) aLambdaS49S1300000_17.s0));
        new File(it).renameTo(new File(StringsKt__StringsKt.removeSuffix(it, (CharSequence) aLambdaS49S1300000_17.s0)));
        ((EditVideoSegment) aLambdaS49S1300000_17.l2).setVideoPath(StringsKt__StringsKt.removeSuffix(it, (CharSequence) aLambdaS49S1300000_17.s0));
        EditVideoSegment editVideoSegment = (EditVideoSegment) aLambdaS49S1300000_17.l2;
        VideoCutInfo videoCutInfo = editVideoSegment.getVideoCutInfo();
        if (videoCutInfo != null) {
            int[] iArr = (int[]) aLambdaS49S1300000_17.l1;
            videoCutInfoCopy = videoCutInfo.copy(iArr[0], iArr[1], videoCutInfo.speed, videoCutInfo.rotate);
        } else {
            videoCutInfoCopy = null;
        }
        editVideoSegment.setVideoCutInfo(videoCutInfoCopy);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS49S1300000_17 aLambdaS49S1300000_17, Object obj) {
        float[] fArr = (float[]) obj;
        if (fArr != null) {
            C741150SvW c741150SvW = (C741150SvW) aLambdaS49S1300000_17.l2;
            String str = aLambdaS49S1300000_17.s0;
            StickerDragPerfHelper stickerDragPerfHelper = (StickerDragPerfHelper) aLambdaS49S1300000_17.l3;
            synchronized (c741150SvW) {
                C741130SvU c741130SvU = c741150SvW.LIZJ.get(str);
                if (c741130SvU != null) {
                    c741130SvU.LIZIZ = new C741140SvV(c741150SvW.LIZ.LJJJJJL().LJIJ(), c741150SvW.LIZ.LJJJJJL().LJIJI());
                    stickerDragPerfHelper.getClass();
                    float f = 2;
                    c741130SvU.LIZJ = new C741140SvV((fArr[2] + fArr[0]) / f, (fArr[3] + fArr[1]) / f);
                    new ALambdaS848S0100000_17(c741130SvU, 735);
                }
            }
            Function1 function1 = (Function1) aLambdaS49S1300000_17.l1;
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
        } else {
            Function1 function12 = (Function1) aLambdaS49S1300000_17.l1;
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS49S1300000_17 aLambdaS49S1300000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((IEditDataDelegate) aLambdaS49S1300000_17.l2).getShortVideoContext().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_source", ((IEditDataDelegate) aLambdaS49S1300000_17.l2).getMobData().getContentSource());
        creativeMobEvent.appendParam("content_type", ((IEditDataDelegate) aLambdaS49S1300000_17.l2).getMobData().getContentType());
        creativeMobEvent.appendParam("shoot_way", ((IEditDataDelegate) aLambdaS49S1300000_17.l2).getShortVideoContext().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("music_id", ((IEditDataDelegate) aLambdaS49S1300000_17.l2).LJZL().getMusicId());
        creativeMobEvent.appendParam("enter_from", ((IEditDataDelegate) aLambdaS49S1300000_17.l2).getMobData().getEnterFrom());
        creativeMobEvent.appendParam("click_method", "edit_rec_panel");
        creativeMobEvent.appendParam("is_multi_content", ((IEditDataDelegate) aLambdaS49S1300000_17.l2).getMobData().LIZ());
        Integer num = (Integer) aLambdaS49S1300000_17.l3;
        if (num != null) {
            num.intValue();
            creativeMobEvent.appendParam("music_rec_type", num.intValue());
        }
        Integer num2 = (Integer) aLambdaS49S1300000_17.l1;
        if (num2 != null) {
            num2.intValue();
            creativeMobEvent.appendParam("can_music_loop", num2.intValue());
        }
        String str = aLambdaS49S1300000_17.s0;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("music_edited_from", str);
        creativeMobEvent.appendParam("is_merge", ((IEditDataDelegate) aLambdaS49S1300000_17.l2).LJZL().LJIIIIZZ() ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS49S1300000_17 aLambdaS49S1300000_17, Object obj) {
        int length;
        Pair<String, List<InteractTextStructWrap>> strPair;
        String first;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        boolean zLJIIL = C744300T1l.LJIIL((List) aLambdaS49S1300000_17.l1);
        boolean zLJIIJJI = C744300T1l.LJIIJJI((List) aLambdaS49S1300000_17.l1);
        EventMapBuilder eventMapBuilderLIZ = TextStickerInputLayoutHelper.LIZ((TextStickerInputLayoutHelper) aLambdaS49S1300000_17.l2);
        if (zLJIIL) {
            eventMapBuilderLIZ.appendParam("text_added", ProfileManager.VERSION);
            TextStickerTextWrap textStickerTextWrap = (TextStickerTextWrap) CollectionsKt___CollectionsKt.firstOrNull((List) aLambdaS49S1300000_17.l1);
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
            eventMapBuilderLIZ.appendParam("event_from", aLambdaS49S1300000_17.s0);
        }
        ((TextStickerInputLayoutHelper$textStickerInputMobListener$2$1) aLambdaS49S1300000_17.l3).getClass();
        eventMapBuilderLIZ.appendParam("is_ai_generated_text", 0);
        ((TextStickerInputLayoutHelper$textStickerInputMobListener$2$1) aLambdaS49S1300000_17.l3).getClass();
        eventMapBuilderLIZ.appendParam("ai_generated_text_cnt", 0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS49S1300000_17 aLambdaS49S1300000_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        NLEEditor nLEEditor = editorPro.LIZ;
        NLEModel nLEModelLJIIIZ = nLEEditor.LJIIIZ();
        Intrinsics.checkNotNull(nLEModelLJIIIZ);
        Pair pairLIZ = MusicCheckHelper.LIZ(nLEModelLJIIIZ, aLambdaS49S1300000_17.s0);
        NLETrackSlot nLETrackSlot = (NLETrackSlot) pairLIZ.getFirst();
        NLETrack nLETrack = (NLETrack) pairLIZ.getSecond();
        if (nLETrackSlot != null && nLETrack != null) {
            nLETrack.LJL(nLETrackSlot);
            if (nLETrack.LJJLIIIJLLLLLLLZ().size() == 0) {
                nLEModelLJIIIZ.LJJLIIIJLLLLLLLZ(nLETrack);
            }
            C620802Nn.LIZ(new ALambdaS848S0100000_17(nLEEditor, 996));
        }
        String strLJIIZILJ = nLEEditor.LJIIZILJ();
        if (strLJIIZILJ != null) {
            ((VideoPublishEditModel) aLambdaS49S1300000_17.l2).setNleData(strLJIIZILJ);
        }
        InterfaceC716890RxU interfaceC716890RxU = (InterfaceC716890RxU) aLambdaS49S1300000_17.l3;
        if (interfaceC716890RxU != null) {
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS49S1300000_17.l2;
            EditMusicViewModel editMusicViewModel = (EditMusicViewModel) aLambdaS49S1300000_17.l1;
            InterfaceC744940T3x interfaceC744940T3xLJJJI = C2268221DjV.LIZ().LJJIIJ().LJJJI(videoPublishEditModel, null);
            NLEModel nLEModelLJIIIZ2 = editorPro.LIZ.LJIIIZ();
            Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ2, "getModel(...)");
            C721230SAs.LJII(nLEModelLJIIIZ2, interfaceC744940T3xLJJJI, editMusicViewModel, interfaceC716890RxU);
            AdvanceEditorModel advanceEditorModel = videoPublishEditModel.getAdvanceEditorModel();
            Intrinsics.checkNotNullExpressionValue(advanceEditorModel, "getAdvanceEditorModel(...)");
            editMusicViewModel.rf1(advanceEditorModel);
            AdvanceEditorModel advanceEditorModel2 = videoPublishEditModel.getAdvanceEditorModel();
            NLEModel nLEModelLJIIIZ3 = editorPro.LIZ.LJIIIZ();
            Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ3, "getModel(...)");
            advanceEditorModel2.setMusicList(C721230SAs.LIZIZ(nLEModelLJIIIZ3));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S1300000_17(CreationData creationData, BottomBarMenu bottomBarMenu, BottomBarMenu bottomBarMenu2, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = creationData;
        this.l2 = bottomBarMenu;
        this.l3 = bottomBarMenu2;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S1300000_17(IEditDataDelegate iEditDataDelegate, Integer num, Integer num2, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = iEditDataDelegate;
        this.l3 = num;
        this.l1 = num2;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS49S1300000_17(C741150SvW c741150SvW, C741150SvW c741150SvW2, Function1<? super Boolean, Unit> function1, String str, StickerDragPerfHelper stickerDragPerfHelper) {
        super(1);
        this.$t = stickerDragPerfHelper;
        this.l2 = c741150SvW;
        this.l1 = c741150SvW2;
        this.s0 = function1;
        this.l3 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS49S1300000_17(PoiStickerEditScene poiStickerEditScene, PoiStickerEditScene poiStickerEditScene2, PoiStruct poiStruct, List<? extends Effect> list, String str) {
        super(1);
        this.$t = str;
        this.l3 = poiStickerEditScene;
        this.l1 = poiStickerEditScene2;
        this.l2 = poiStruct;
        this.s0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S1300000_17(FastImportSaveHandler fastImportSaveHandler, EditVideoSegment editVideoSegment, String str, int[] iArr, int i) {
        super(1);
        this.$t = i;
        this.l3 = fastImportSaveHandler;
        this.l2 = editVideoSegment;
        this.s0 = str;
        this.l1 = iArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S1300000_17(String str, InterfaceC716890RxU interfaceC716890RxU, VideoPublishEditModel videoPublishEditModel, EditMusicViewModel editMusicViewModel, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l3 = interfaceC716890RxU;
        this.l2 = videoPublishEditModel;
        this.l1 = editMusicViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS49S1300000_17(List list, List<TextStickerTextWrap> list2, TextStickerInputLayoutHelper textStickerInputLayoutHelper, String str, TextStickerInputLayoutHelper$textStickerInputMobListener$2$1 textStickerInputLayoutHelper$textStickerInputMobListener$2$1) {
        super(1);
        this.$t = textStickerInputLayoutHelper$textStickerInputMobListener$2$1;
        this.l1 = list;
        this.l2 = list2;
        this.s0 = textStickerInputLayoutHelper;
        this.l3 = str;
    }
}
