package kotlin.jvm.internal;

import X.C0S1H;
import X.C0SDL;
import X.C0SDQ;
import X.C0SJ8;
import X.C0T36;
import X.C701690RXo;
import X.C734130SkC;
import X.C737430SpW;
import X.C737990SqQ;
import X.C738040SqV;
import X.C738890Srs;
import X.C744300T1l;
import X.InterfaceC679930Qey;
import X.InterfaceC730710Seg;
import X.InterfaceC734140SkD;
import X.InterfaceC737140Sp3;
import X.InterfaceC741680SwN;
import android.app.Activity;
import android.graphics.PointF;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.livenoticesticker.controler.LiveNoticeStickerController;
import com.ss.android.ugc.aweme.national_task_api.monitor.CommerceMaterialType;
import com.ss.android.ugc.aweme.national_task_api.monitor.ICommerceMaterialService;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi;
import com.ss.android.ugc.aweme.sticker.mob.PublishTextCoverMobHelper;
import com.ss.android.ugc.aweme.sticker.text2.edit.image.ImageTextStickerEditScene;
import com.ss.android.ugc.aweme.tools.infini.binding.NativeTextStickerBinding;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.image.ui.MultiImageSelectionDialog;
import com.ss.android.ugc.gamora.editor.toolbar.StoryChooseMusicScene;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import dmt.av.video.VEPreviewParams;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;

/* loaded from: classes10.dex */
public class ALambdaS593S0200000_17 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS593S0200000_17(Function1 function1, Function1<? super Effect, Unit> function12, Function2<? super Effect, ? super C0SJ8, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l0 = function1;
        this.l1 = function12;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS593S0200000_17(InterfaceC679930Qey interfaceC679930Qey, Effect effect, int i) {
        super(2);
        this.$t = i;
        this.l1 = interfaceC679930Qey;
        this.l0 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS593S0200000_17(LiveNoticeStickerController liveNoticeStickerController, Activity activity, int i) {
        super(2);
        this.$t = i;
        this.l1 = liveNoticeStickerController;
        this.l0 = activity;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS593S0200000_17 aLambdaS593S0200000_17, Object obj, Object obj2) {
        PointF normalizedStickerSize = (PointF) obj;
        Intrinsics.checkNotNullParameter(normalizedStickerSize, "normalizedStickerSize");
        return C738890Srs.LIZ((int[]) aLambdaS593S0200000_17.l0, normalizedStickerSize, (Ratio) aLambdaS593S0200000_17.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS593S0200000_17 aLambdaS593S0200000_17, Object obj, Object obj2) {
        PointF normalizedStickerSize = (PointF) obj;
        Intrinsics.checkNotNullParameter(normalizedStickerSize, "normalizedStickerSize");
        return C738890Srs.LIZ((int[]) aLambdaS593S0200000_17.l0, normalizedStickerSize, (Ratio) aLambdaS593S0200000_17.l1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS593S0200000_17(NativeTextStickerBinding nativeTextStickerBinding, InterfaceC741680SwN interfaceC741680SwN, int i) {
        super(2);
        this.$t = i;
        this.l1 = nativeTextStickerBinding;
        this.l0 = interfaceC741680SwN;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS593S0200000_17 aLambdaS593S0200000_17, Object obj, Object obj2) {
        Effect effect = (Effect) obj;
        C0SJ8 component = (C0SJ8) obj2;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(component, "component");
        Function1 function1 = (Function1) aLambdaS593S0200000_17.l0;
        if (function1 != null) {
            function1.invoke(effect);
        }
        ((Function2) aLambdaS593S0200000_17.l1).invoke(effect, component);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS593S0200000_17 aLambdaS593S0200000_17, Object obj, Object obj2) {
        ((C0S1H) aLambdaS593S0200000_17.l1).LJJLIIIJL(((VEPreviewParams) aLambdaS593S0200000_17.l0).getCanvasWidth(), ((VEPreviewParams) aLambdaS593S0200000_17.l0).getCanvasHeight(), ((Number) obj).intValue(), ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS593S0200000_17 aLambdaS593S0200000_17, Object obj, Object obj2) {
        String msg = (String) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC679930Qey interfaceC679930Qey = (InterfaceC679930Qey) aLambdaS593S0200000_17.l1;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        PublishTextCoverMobHelper.LIZLLL(((Effect) aLambdaS593S0200000_17.l0).getName(), false, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS593S0200000_17 aLambdaS593S0200000_17, Object obj, Object obj2) {
        Effect effect = (Effect) obj;
        C0SJ8 component = (C0SJ8) obj2;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(component, "component");
        Function1 function1 = (Function1) aLambdaS593S0200000_17.l0;
        if (function1 != null) {
            function1.invoke(effect);
        }
        ((Function2) aLambdaS593S0200000_17.l1).invoke(effect, component);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS593S0200000_17 aLambdaS593S0200000_17, Object obj, Object obj2) {
        InterfaceC730710Seg interfaceC730710SegLJ;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        ADVEditorTextStickerAbilityApi advEditorTextStickerAbilityApi;
        String slotId = (String) obj;
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        TextStickerV2 textStickerV2LJFF = ((NativeTextStickerBinding) aLambdaS593S0200000_17.l1).LJFF((InterfaceC741680SwN) aLambdaS593S0200000_17.l0, slotId);
        if (textStickerV2LJFF != null && (interfaceC730710SegLJ = ((NativeTextStickerBinding) aLambdaS593S0200000_17.l1).LJ()) != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegLJ.hf0()) != null && (advEditorTextStickerAbilityApi = interfaceC737140Sp3Hf0.getAdvEditorTextStickerAbilityApi()) != null) {
            advEditorTextStickerAbilityApi.aq(ADVEditorTextStickerAbilityApi.RemoveStickerFrom.UNDO_REDO, textStickerV2LJFF, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS593S0200000_17 aLambdaS593S0200000_17, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        C0SDQ thumbSyntheticResult = (C0SDQ) obj2;
        Intrinsics.checkNotNullParameter(thumbSyntheticResult, "thumbSyntheticResult");
        String str = thumbSyntheticResult.LIZ;
        if (FileUtils.LIZ(str)) {
            ((MultiImageSelectionDialog) aLambdaS593S0200000_17.l1).updateImg(iIntValue + ((IntRange) aLambdaS593S0200000_17.l0).getFirst(), str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS593S0200000_17(MultiImageSelectionDialog multiImageSelectionDialog, IntRange intRange, int i) {
        super(2);
        this.$t = i;
        this.l1 = multiImageSelectionDialog;
        this.l0 = intRange;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS593S0200000_17 aLambdaS593S0200000_17, Object obj, Object obj2) {
        long jLIZIZ;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        ADVEditorTextStickerAbilityApi advEditorTextStickerAbilityApi;
        NLETrackSlot nLETrackSlot = (NLETrackSlot) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        if (nLETrackSlot != null) {
            NativeTextStickerBinding nativeTextStickerBinding = (NativeTextStickerBinding) aLambdaS593S0200000_17.l1;
            InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) aLambdaS593S0200000_17.l0;
            String uuid = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
            TextStickerV2 textStickerV2LJFF = nativeTextStickerBinding.LJFF(interfaceC741680SwN, uuid);
            if (textStickerV2LJFF != null) {
                long j = 1000;
                int iLJIIJJI = (int) (nLETrackSlot.LJIIJJI() / j);
                textStickerV2LJFF.LLIIIILZ(iLJIIJJI);
                textStickerV2LJFF.LLIIIL(iLJIIJJI);
                if (nLETrackSlot.LIZIZ() >= 0) {
                    jLIZIZ = nLETrackSlot.LIZIZ() / j;
                } else {
                    jLIZIZ = nLETrackSlot.LIZIZ();
                }
                int i = (int) jLIZIZ;
                textStickerV2LJFF.LLI(i);
                textStickerV2LJFF.LLIIIJ(i);
                InterfaceC730710Seg interfaceC730710SegLJ = ((NativeTextStickerBinding) aLambdaS593S0200000_17.l1).LJ();
                if (interfaceC730710SegLJ != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegLJ.hf0()) != null && (advEditorTextStickerAbilityApi = interfaceC737140Sp3Hf0.getAdvEditorTextStickerAbilityApi()) != null) {
                    advEditorTextStickerAbilityApi.gd1(textStickerV2LJFF, new ALambdaS901S0100000_17(nLETrackSlot, 413));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS593S0200000_17 aLambdaS593S0200000_17, Object obj, Object obj2) {
        String musicId;
        BaseJediView subscribeMultiEvent = (BaseJediView) obj;
        AVMusic aVMusic = (AVMusic) obj2;
        Intrinsics.checkNotNullParameter(subscribeMultiEvent, "$this$subscribeMultiEvent");
        if (!((StoryChooseMusicScene) aLambdaS593S0200000_17.l1).LLJJJIL().getAdvanceEditorModel().isAdvancedEditDraft() || !((StoryChooseMusicScene) aLambdaS593S0200000_17.l1).LLJJJIL().getAdvanceEditorModel().getShowAudioEditTip()) {
            if (aVMusic == null) {
                C701690RXo.LJ().LJIIIIZZ = null;
                ((StoryChooseMusicScene) aLambdaS593S0200000_17.l1).LLJJIJIL();
            } else {
                if (!Intrinsics.areEqual(aVMusic.mid, C701690RXo.LJ().LJIIIIZZ)) {
                    C701690RXo.LJ().LJIIIIZZ = null;
                }
                ((StoryChooseMusicScene) aLambdaS593S0200000_17.l1).LLJLLL(aVMusic);
            }
            ICommerceMaterialService iCommerceMaterialService = (ICommerceMaterialService) aLambdaS593S0200000_17.l0;
            if (iCommerceMaterialService != null) {
                CommerceMaterialType commerceMaterialType = CommerceMaterialType.MUSIC;
                if (aVMusic == null || (musicId = aVMusic.getMusicId()) == null) {
                    musicId = "";
                }
                iCommerceMaterialService.onMaterialChangedByUser(commerceMaterialType, musicId);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS593S0200000_17(StoryChooseMusicScene storyChooseMusicScene, ICommerceMaterialService iCommerceMaterialService, int i) {
        super(2);
        this.$t = i;
        this.l1 = storyChooseMusicScene;
        this.l0 = iCommerceMaterialService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS593S0200000_17(ImageTextStickerEditScene imageTextStickerEditScene, TextStickerV2 textStickerV2, int i) {
        super(2);
        this.$t = i;
        this.l1 = imageTextStickerEditScene;
        this.l0 = textStickerV2;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS593S0200000_17 r9, java.lang.Object r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS593S0200000_17.invoke$0(kotlin.jvm.internal.ALambdaS593S0200000_17, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS593S0200000_17 aLambdaS593S0200000_17, Object obj, Object obj2) {
        InterfaceC734140SkD interfaceC734140SkDLLJJJIL;
        int flag;
        int iIntValue;
        int iIntValue2;
        int fontSize;
        TextStickerV2 textStickerV2;
        InterfaceC734140SkD interfaceC734140SkDLLJJJIL2;
        List textWrapResult = (List) obj;
        C737990SqQ nativeResult = (C737990SqQ) obj2;
        Intrinsics.checkNotNullParameter(textWrapResult, "textWrapResult");
        Intrinsics.checkNotNullParameter(nativeResult, "nativeResult");
        ImageTextStickerEditScene imageTextStickerEditScene = (ImageTextStickerEditScene) aLambdaS593S0200000_17.l1;
        TextStickerV2 textStickerV22 = (TextStickerV2) aLambdaS593S0200000_17.l0;
        imageTextStickerEditScene.getClass();
        C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
        String str = nativeResult.LIZLLL;
        if (str == null) {
            str = C0T36.LJIIIIZZ().LIZIZ;
        }
        c0t36LJIIIIZZ.LJIILL(str);
        if (C744300T1l.LJIILJJIL(textWrapResult)) {
            String strLJIIZILJ = C744300T1l.LJIIZILJ(textStickerV22.LLIILII().LIZIZ.getTextList());
            String strLJIIZILJ2 = C744300T1l.LJIIZILJ(C744300T1l.LJIILLIIL(textWrapResult));
            TextStickerModel textStickerModel = textStickerV22.LLIILII().LIZIZ;
            Integer num = nativeResult.LIZ;
            if (num != null) {
                flag = num.intValue();
            } else {
                flag = imageTextStickerEditScene.LLJJIJIL().getMShade().LIZ.getFlag();
            }
            textStickerModel.setTextMode(flag);
            Integer num2 = nativeResult.LIZIZ;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = imageTextStickerEditScene.LLJJIJIL().getMColor().LIZ;
            }
            textStickerModel.setTextColor(iIntValue);
            String str2 = nativeResult.LIZLLL;
            if (str2 == null) {
                str2 = C0T36.LJIIIIZZ().LIZIZ;
            }
            textStickerModel.setFontType(str2);
            Integer num3 = nativeResult.LIZJ;
            if (num3 != null) {
                iIntValue2 = num3.intValue();
            } else {
                iIntValue2 = imageTextStickerEditScene.LLJJIJIL().getMAlign().LIZIZ;
            }
            textStickerModel.setAlignMode(iIntValue2);
            textStickerModel.setTextList(C744300T1l.LJIILLIIL(textWrapResult));
            textStickerModel.setTextExtraList(imageTextStickerEditScene.LLJJIJIL().getTextExtraList());
            Integer num4 = nativeResult.LJ;
            if (num4 != null) {
                fontSize = num4.intValue();
            } else {
                fontSize = imageTextStickerEditScene.LLJJIJIL().getFontSize();
            }
            textStickerModel.setFontSize(fontSize);
            C734130SkC.LIZIZ(textStickerModel);
            InterfaceC734140SkD interfaceC734140SkDLLJJJIL3 = imageTextStickerEditScene.LLJJJIL();
            if (interfaceC734140SkDLLJJJIL3 != null) {
                interfaceC734140SkDLLJJJIL3.Bg(textStickerV22);
                textStickerV2 = textStickerV22;
            } else {
                textStickerV2 = null;
            }
            if (C0SDL.LIZ() && textStickerV2 != null && textStickerV2.F && (interfaceC734140SkDLLJJJIL2 = imageTextStickerEditScene.LLJJJIL()) != null) {
                interfaceC734140SkDLLJJJIL2.iS0();
            }
            InterfaceC734140SkD interfaceC734140SkDLLJJJIL4 = imageTextStickerEditScene.LLJJJIL();
            if (interfaceC734140SkDLLJJJIL4 != null) {
                interfaceC734140SkDLLJJJIL4.mI(textStickerV22, true);
            }
            InterfaceC734140SkD interfaceC734140SkDLLJJJIL5 = imageTextStickerEditScene.LLJJJIL();
            if (interfaceC734140SkDLLJJJIL5 != null) {
                interfaceC734140SkDLLJJJIL5.t11(textStickerV22, true);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImageTextStickerEditScene showPanelTextStickerCallback lastText: ");
            sb.append(strLJIIZILJ);
            sb.append(", curText: ");
            sb.append(strLJIIZILJ2);
            C737430SpW.LIZ(StringBuilderCache.release(sb));
        } else if ((textStickerV22 instanceof TextStickerV2) && (interfaceC734140SkDLLJJJIL = imageTextStickerEditScene.LLJJJIL()) != null) {
            interfaceC734140SkDLLJJJIL.d8(textStickerV22);
        }
        imageTextStickerEditScene.LLJJJ().Vz0(C738040SqV.LIZIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS593S0200000_17(C0S1H c0s1h, VEPreviewParams vEPreviewParams, int i) {
        super(2);
        this.$t = i;
        this.l1 = c0s1h;
        this.l0 = vEPreviewParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS593S0200000_17(int[] iArr, Ratio ratio, int i) {
        super(2);
        this.$t = i;
        this.l0 = iArr;
        this.l1 = ratio;
    }
}
