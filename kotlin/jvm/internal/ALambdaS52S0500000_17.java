package kotlin.jvm.internal;

import X.C0SJZ;
import X.C1395270mIs;
import X.C733600SjL;
import X.C733610SjM;
import X.C733960Sjv;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.editSticker.text.template.v2.render.TextTemplateStickerRenderV2;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.EditAudioEffectScene;
import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitlesStickerComponent;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes10.dex */
public class ALambdaS52S0500000_17 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS52S0500000_17 aLambdaS52S0500000_17) {
        Integer numValueOf;
        EditAudioEffectScene editAudioEffectScene = (EditAudioEffectScene) aLambdaS52S0500000_17.l4;
        editAudioEffectScene.n = (List) aLambdaS52S0500000_17.l2;
        editAudioEffectScene.LLJJJIL((List) aLambdaS52S0500000_17.l0);
        C0SJZ c0sjz = (C0SJZ) aLambdaS52S0500000_17.l1;
        if (c0sjz != null) {
            c0sjz.LIZIZ(((EditAudioEffectScene) aLambdaS52S0500000_17.l4).n);
        }
        EditAudioEffectScene editAudioEffectScene2 = (EditAudioEffectScene) aLambdaS52S0500000_17.l4;
        TabLayout.Tab tab = (TabLayout.Tab) aLambdaS52S0500000_17.l3;
        String uploadId = null;
        if (tab != null) {
            numValueOf = Integer.valueOf(tab.getPosition());
        } else {
            numValueOf = null;
        }
        editAudioEffectScene2.getClass();
        if (numValueOf != null) {
            C1395270mIs.LIZJ(0L, new ALambdaS542S0200000_17(editAudioEffectScene2, numValueOf, 19));
        }
        AudioEffectParam audioEffectParam = ((EditAudioEffectScene) aLambdaS52S0500000_17.l4).LLJJL().veAudioEffectParam;
        if (audioEffectParam != null) {
            uploadId = audioEffectParam.getUploadId();
        }
        if (StringExtKt.isNotNullOrEmpty(uploadId)) {
            ((EditAudioEffectScene) aLambdaS52S0500000_17.l4).LLJLLL(uploadId);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS52S0500000_17 aLambdaS52S0500000_17) {
        TextTemplateStickerRenderV2 textTemplateStickerRenderV2;
        C733600SjL c733600SjL;
        int canvasHeightOnSurface = ((InfiniSubtitlesStickerComponent) aLambdaS52S0500000_17.l4).D0().r5().getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasHeightOnSurface();
        float[] fArr = (float[]) aLambdaS52S0500000_17.l0;
        float fAbs = Math.abs(fArr[2] - fArr[0]) / ((TextTemplateStickerModel) aLambdaS52S0500000_17.l1).getScale();
        float[] fArr2 = (float[]) aLambdaS52S0500000_17.l0;
        float fAbs2 = Math.abs(fArr2[1] - fArr2[3]) / ((TextTemplateStickerModel) aLambdaS52S0500000_17.l1).getScale();
        TextTemplateStickerModel textTemplateStickerModel = (TextTemplateStickerModel) aLambdaS52S0500000_17.l1;
        textTemplateStickerModel.setCenterX(C733960Sjv.LIZJ(textTemplateStickerModel.getOffsetX(), ((Number) ((Pair) aLambdaS52S0500000_17.l2).getFirst()).intValue(), true));
        TextTemplateStickerModel textTemplateStickerModel2 = (TextTemplateStickerModel) aLambdaS52S0500000_17.l1;
        textTemplateStickerModel2.setCenterY(C733960Sjv.LIZLLL(textTemplateStickerModel2.getOffsetY(), canvasHeightOnSurface, true));
        ((TextTemplateStickerModel) aLambdaS52S0500000_17.l1).setWidth(fAbs);
        ((TextTemplateStickerModel) aLambdaS52S0500000_17.l1).setHeight(fAbs2);
        C733600SjL c733600SjL2 = (C733600SjL) aLambdaS52S0500000_17.l3;
        if (c733600SjL2 instanceof C733610SjM) {
            TextTemplateStickerModel textTemplateStickerModel3 = (TextTemplateStickerModel) aLambdaS52S0500000_17.l1;
            int i = C733610SjM.u1;
            ((C733610SjM) c733600SjL2).LLILLIZIL(textTemplateStickerModel3, false);
        } else if (c733600SjL2 != null && (textTemplateStickerRenderV2 = c733600SjL2.L0) != null && (c733600SjL = textTemplateStickerRenderV2.LIZJ) != null) {
            c733600SjL.LLILII();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS52S0500000_17 aLambdaS52S0500000_17) {
        C733600SjL c733600SjL;
        int canvasHeightOnSurface = ((InfiniSubtitlesStickerComponent) aLambdaS52S0500000_17.l4).D0().r5().getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasHeightOnSurface();
        float[] fArr = (float[]) aLambdaS52S0500000_17.l0;
        float fAbs = Math.abs(fArr[2] - fArr[0]) / ((TextTemplateStickerModel) aLambdaS52S0500000_17.l1).getScale();
        float[] fArr2 = (float[]) aLambdaS52S0500000_17.l0;
        float fAbs2 = Math.abs(fArr2[1] - fArr2[3]) / ((TextTemplateStickerModel) aLambdaS52S0500000_17.l1).getScale();
        TextTemplateStickerModel textTemplateStickerModel = (TextTemplateStickerModel) aLambdaS52S0500000_17.l1;
        textTemplateStickerModel.setCenterX(C733960Sjv.LIZJ(textTemplateStickerModel.getOffsetX(), ((Number) ((Pair) aLambdaS52S0500000_17.l3).getFirst()).intValue(), true));
        TextTemplateStickerModel textTemplateStickerModel2 = (TextTemplateStickerModel) aLambdaS52S0500000_17.l1;
        textTemplateStickerModel2.setCenterY(C733960Sjv.LIZLLL(textTemplateStickerModel2.getOffsetY(), canvasHeightOnSurface, true));
        ((TextTemplateStickerModel) aLambdaS52S0500000_17.l1).setWidth(fAbs);
        ((TextTemplateStickerModel) aLambdaS52S0500000_17.l1).setHeight(fAbs2);
        TextTemplateStickerRenderV2 textTemplateStickerRenderV2 = ((C733600SjL) aLambdaS52S0500000_17.l2).L0;
        if (textTemplateStickerRenderV2 != null && (c733600SjL = textTemplateStickerRenderV2.LIZJ) != null) {
            c733600SjL.LLILII();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS52S0500000_17(EditAudioEffectScene editAudioEffectScene, EditAudioEffectScene editAudioEffectScene2, List<? extends Effect> list, List<? extends Effect> list2, C0SJZ c0sjz, TabLayout.Tab tab) {
        super(0);
        this.$t = tab;
        this.l4 = editAudioEffectScene;
        this.l2 = editAudioEffectScene2;
        this.l0 = list;
        this.l1 = list2;
        this.l3 = c0sjz;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS52S0500000_17(com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitlesStickerComponent r3, com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitlesStickerComponent r4, float[] r5, com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r6, kotlin.Pair<java.lang.Integer, java.lang.Integer> r7, X.C733600SjL r8) {
        /*
            r2 = this;
            r2.$t = r8
            int r8 = 1 - r8
            if (r8 == 0) goto L16
            r1 = r2
            r1.l4 = r3
            r1.l0 = r4
            r1.l1 = r5
            r1.l3 = r6
            r1.l2 = r7
            r0 = 0
        L12:
            r1.<init>(r0)
            return
        L16:
            r1 = r2
            r1.l4 = r3
            r1.l0 = r4
            r1.l1 = r5
            r1.l2 = r6
            r1.l3 = r7
            r0 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS52S0500000_17.<init>(com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitlesStickerComponent, float[], com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel, kotlin.Pair, X.0SjL, int):void");
    }
}
