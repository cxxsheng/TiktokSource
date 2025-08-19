package kotlin.jvm.internal;

import X.C0S4R;
import X.C0SRG;
import X.C733600SjL;
import X.C734710Sl8;
import X.C736350Snm;
import X.C736360Snn;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideoAnimation;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLEVideoAnimation;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.editSticker.text.template.v2.render.TextTemplateStickerRenderV2;
import com.ss.android.ugc.aweme.property.TextTemplateStickerTransformOpt;
import com.ss.android.ugc.aweme.shortvideo.edit.AiMusicUriFrameViewModel;
import com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootComponent;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.v2.sticker.service.EditStickerServiceComponent;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes10.dex */
public class ALambdaS193S1100000_17 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS193S1100000_17 aLambdaS193S1100000_17) {
        ((AiMusicUriFrameViewModel) aLambdaS193S1100000_17.l1).a.setValue(aLambdaS193S1100000_17.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS193S1100000_17 aLambdaS193S1100000_17) {
        return ((EditStickerServiceComponent) aLambdaS193S1100000_17.l1).B0().jy().LJIIJJI().Rd(aLambdaS193S1100000_17.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS193S1100000_17 aLambdaS193S1100000_17) {
        return ((EditStickerServiceComponent) aLambdaS193S1100000_17.l1).B0().jy().LJIIJJI().Rd(aLambdaS193S1100000_17.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS193S1100000_17 aLambdaS193S1100000_17) {
        ((EditRootScene) aLambdaS193S1100000_17.l1).LLLLIILL().getSaveLocalModel().setEndCheckPermissionTime(Long.valueOf(System.currentTimeMillis()));
        ((EditRootScene) aLambdaS193S1100000_17.l1).LLLIILIL().HQ(aLambdaS193S1100000_17.s0);
        ((EditRootScene) aLambdaS193S1100000_17.l1).LLLLZLLIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS193S1100000_17 aLambdaS193S1100000_17) {
        ((EditRootScene) aLambdaS193S1100000_17.l1).LLLLIILL().getSaveLocalModel().setEndCheckPermissionTime(Long.valueOf(System.currentTimeMillis()));
        ((EditRootScene) aLambdaS193S1100000_17.l1).LLLLIILL().getPublishModel().setEditPageSaveLocal(true);
        EditRootScene editRootScene = (EditRootScene) aLambdaS193S1100000_17.l1;
        editRootScene.LLLIILIL().Ap0(aLambdaS193S1100000_17.s0);
        ((EditRootScene) aLambdaS193S1100000_17.l1).LLLLZLLIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS193S1100000_17 aLambdaS193S1100000_17) {
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        NLETrackSlot nLETrackSlot;
        ArrayList<NLEVideoAnimation> arrayListLJJLIL;
        NLEVideoAnimation nLEVideoAnimation;
        NLESegmentVideoAnimation nLESegmentVideoAnimationLJJJIL;
        String strLIZ;
        NLEVideoAnimation nLEVideoAnimation2;
        NLESegmentVideoAnimation nLESegmentVideoAnimationLJJJIL2;
        NLEEditor nLEEditorLIZ = C0SRG.LIZ();
        nLEEditorLIZ.LJIILIIL(((AwemeDraft) aLambdaS193S1100000_17.l1).LJLILLLLZI());
        NLEModel nLEModelLJIIIZ = nLEEditorLIZ.LJIIIZ();
        if (nLEModelLJIIIZ != null && (arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL()) != null && (!arrayListLJJLIIIJL.isEmpty())) {
            String str = aLambdaS193S1100000_17.s0;
            NLETrack nLETrack = (NLETrack) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIIJL);
            if (nLETrack != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ()) != null && (!arrayListLJJLIIIJLLLLLLLZ.isEmpty()) && (nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIIJLLLLLLLZ)) != null && (arrayListLJJLIL = nLETrackSlot.LJJLIL()) != null && (!arrayListLJJLIL.isEmpty()) && (nLEVideoAnimation = (NLEVideoAnimation) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIL)) != null && (nLESegmentVideoAnimationLJJJIL = nLEVideoAnimation.LJJJIL()) != null && (strLIZ = nLESegmentVideoAnimationLJJJIL.LIZ()) != null && strLIZ.length() != 0 && (nLEVideoAnimation2 = (NLEVideoAnimation) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIL)) != null && (nLESegmentVideoAnimationLJJJIL2 = nLEVideoAnimation2.LJJJIL()) != null) {
                nLESegmentVideoAnimationLJJJIL2.LJ(str);
            }
        }
        nLEEditorLIZ.LIZJ();
        nLEEditorLIZ.LJFF();
        nLEEditorLIZ.LJIJ(0L, 0L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS193S1100000_17 aLambdaS193S1100000_17) {
        InterfaceC732660Shp editStickerServiceApi;
        InterfaceC733950Sju interfaceC733950SjuXw0;
        InterfaceC733950Sju interfaceC733950SjuXw02;
        C736360Snn c736360SnnLJIIIZ;
        C733600SjL c733600SjL;
        TextTemplateStickerRenderV2 textTemplateStickerRenderV2;
        StickerContainer container;
        StickerContainer container2;
        InterfaceC733950Sju interfaceC733950SjuXw03;
        InterfaceC733950Sju interfaceC733950SjuXw04;
        C733600SjL c733600SjL2;
        TextTemplateStickerRenderV2 textTemplateStickerRenderV22;
        InterfaceC733950Sju interfaceC733950SjuXw05;
        C734710Sl8 c734710Sl8LJJIIZI;
        InterfaceC733950Sju interfaceC733950SjuXw06;
        C734710Sl8 c734710Sl8LJJIIZI2;
        NewCoverTextRootComponent newCoverTextRootComponent = (NewCoverTextRootComponent) aLambdaS193S1100000_17.l1;
        if (C0S4R.LIZ() && (c733600SjL2 = newCoverTextRootComponent.x) != null && (textTemplateStickerRenderV22 = c733600SjL2.L0) != null) {
            InterfaceC732660Shp editStickerServiceApi2 = newCoverTextRootComponent.x0().hf0().getEditStickerServiceApi();
            if (editStickerServiceApi2 != null && (interfaceC733950SjuXw05 = editStickerServiceApi2.Xw0()) != null && (c734710Sl8LJJIIZI = interfaceC733950SjuXw05.LJJIIZI()) != null) {
                int iLIZJ = c734710Sl8LJJIIZI.LIZJ();
                InterfaceC732660Shp editStickerServiceApi3 = newCoverTextRootComponent.x0().hf0().getEditStickerServiceApi();
                if (editStickerServiceApi3 != null && (interfaceC733950SjuXw06 = editStickerServiceApi3.Xw0()) != null && (c734710Sl8LJJIIZI2 = interfaceC733950SjuXw06.LJJIIZI()) != null) {
                    textTemplateStickerRenderV22.LJJIIJ(iLIZJ, c734710Sl8LJJIIZI2.LIZ(), newCoverTextRootComponent.D0(), TextTemplateStickerTransformOpt.LIZ(), false);
                } else {
                    throw new IllegalStateException("coordinateTransformer is null");
                }
            } else {
                throw new IllegalStateException("coordinateTransformer is null");
            }
        }
        NewCoverTextRootComponent newCoverTextRootComponent2 = (NewCoverTextRootComponent) aLambdaS193S1100000_17.l1;
        if (!C0S4R.LIZ() && (c733600SjL = newCoverTextRootComponent2.x) != null && (textTemplateStickerRenderV2 = c733600SjL.L0) != null) {
            C736350Snm c736350Snm = C736350Snm.LIZ;
            InterfaceC732660Shp editStickerServiceApi4 = newCoverTextRootComponent2.x0().hf0().getEditStickerServiceApi();
            if (editStickerServiceApi4 != null && (interfaceC733950SjuXw04 = editStickerServiceApi4.Xw0()) != null) {
                container = interfaceC733950SjuXw04.getContainer();
            } else {
                container = null;
            }
            c736350Snm.getClass();
            int iLJ = C736350Snm.LJ(container);
            InterfaceC732660Shp editStickerServiceApi5 = newCoverTextRootComponent2.x0().hf0().getEditStickerServiceApi();
            if (editStickerServiceApi5 != null && (interfaceC733950SjuXw03 = editStickerServiceApi5.Xw0()) != null) {
                container2 = interfaceC733950SjuXw03.getContainer();
            } else {
                container2 = null;
            }
            textTemplateStickerRenderV2.LJJIIJ(iLJ, C736350Snm.LIZJ(container2), newCoverTextRootComponent2.D0(), TextTemplateStickerTransformOpt.LIZ(), false);
        }
        InterfaceC732660Shp editStickerServiceApi6 = ((NewCoverTextRootComponent) aLambdaS193S1100000_17.l1).x0().hf0().getEditStickerServiceApi();
        if (editStickerServiceApi6 != null && (interfaceC733950SjuXw02 = editStickerServiceApi6.Xw0()) != null && (c736360SnnLJIIIZ = interfaceC733950SjuXw02.LJIIIZ()) != null) {
            c736360SnnLJIIIZ.LJIILJJIL(null);
        }
        if (C0S4R.LIZ() && (editStickerServiceApi = ((NewCoverTextRootComponent) aLambdaS193S1100000_17.l1).x0().hf0().getEditStickerServiceApi()) != null && (interfaceC733950SjuXw0 = editStickerServiceApi.Xw0()) != null) {
            interfaceC733950SjuXw0.LJJJ(((NewCoverTextRootComponent) aLambdaS193S1100000_17.l1).x);
        }
        C733600SjL c733600SjL3 = ((NewCoverTextRootComponent) aLambdaS193S1100000_17.l1).x;
        if (c733600SjL3 != null) {
            c733600SjL3.LLFF(true);
        }
        C733600SjL c733600SjL4 = ((NewCoverTextRootComponent) aLambdaS193S1100000_17.l1).x;
        if (c733600SjL4 != null) {
            c733600SjL4.LLIIJI(false);
        }
        NewCoverTextRootComponent newCoverTextRootComponent3 = (NewCoverTextRootComponent) aLambdaS193S1100000_17.l1;
        newCoverTextRootComponent3.y = null;
        newCoverTextRootComponent3.I0(aLambdaS193S1100000_17.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS193S1100000_17(EditRootScene editRootScene, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = editRootScene;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS193S1100000_17(NewCoverTextRootComponent newCoverTextRootComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = newCoverTextRootComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS193S1100000_17(AwemeDraft awemeDraft, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = awemeDraft;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS193S1100000_17(AiMusicUriFrameViewModel aiMusicUriFrameViewModel, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = aiMusicUriFrameViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS193S1100000_17(EditStickerServiceComponent editStickerServiceComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = editStickerServiceComponent;
        this.s0 = str;
    }
}
