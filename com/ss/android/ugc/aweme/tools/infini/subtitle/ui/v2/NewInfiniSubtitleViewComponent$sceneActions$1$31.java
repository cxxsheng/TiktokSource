package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.C733960Sjv;
import X.C734050Sk4;
import X.C734060Sk5;
import X.InterfaceC741680SwN;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.SubtitlesTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitlesStickerComponent;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$31 extends FunctionReferenceImpl implements Function2<UtteranceWithWords, UtteranceWithWords, Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$31(Object obj) {
        super(2, obj, NewInfiniSubtitleViewComponent.class, "addSubtitle", "addSubtitle(Lcom/ss/android/ugc/aweme/shortvideo/subtitle/UtteranceWithWords;Lcom/ss/android/ugc/aweme/shortvideo/subtitle/UtteranceWithWords;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(UtteranceWithWords utteranceWithWords, UtteranceWithWords utteranceWithWords2) {
        invoke2(utteranceWithWords, utteranceWithWords2);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(UtteranceWithWords p0, UtteranceWithWords p1) {
        float fFloatValue;
        String uuid;
        InfiniPackData data;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        newInfiniSubtitleViewComponent.g = true;
        newInfiniSubtitleViewComponent.Q0().yj0(p0, p1);
        newInfiniSubtitleViewComponent.setState(new ALambdaS913S0100000_29(newInfiniSubtitleViewComponent, 1060));
        SubtitlesTemplateInfo subtitlesTemplateInfo = newInfiniSubtitleViewComponent.H;
        if (subtitlesTemplateInfo != null) {
            InfiniSubtitlesStickerComponent infiniSubtitlesStickerComponentI0 = newInfiniSubtitleViewComponent.I0();
            Pair<Integer, Integer> surfaceViewSize = newInfiniSubtitleViewComponent.T0();
            infiniSubtitlesStickerComponentI0.getClass();
            Intrinsics.checkNotNullParameter(surfaceViewSize, "surfaceViewSize");
            C734060Sk5 c734060Sk5A0 = infiniSubtitlesStickerComponentI0.A0();
            TextTemplateStickerModel textTemplateStickerModelLIZJ = C734050Sk4.LIZJ(p1);
            textTemplateStickerModelLIZJ.setSubtitlesId(c734060Sk5A0.LIZLLL);
            textTemplateStickerModelLIZJ.setTextMode(c734060Sk5A0.LIZIZ);
            textTemplateStickerModelLIZJ.setFontType(c734060Sk5A0.LIZJ);
            textTemplateStickerModelLIZJ.setTextColor(c734060Sk5A0.LIZ);
            Float f = c734060Sk5A0.LJFF;
            float fFloatValue2 = 0.0f;
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            textTemplateStickerModelLIZJ.setOffsetX(fFloatValue);
            Float f2 = c734060Sk5A0.LJI;
            if (f2 != null) {
                fFloatValue2 = f2.floatValue();
            }
            textTemplateStickerModelLIZJ.setOffsetY(fFloatValue2);
            int canvasHeightOnSurface = infiniSubtitlesStickerComponentI0.D0().r5().getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasHeightOnSurface();
            textTemplateStickerModelLIZJ.setCenterX(C733960Sjv.LIZJ(textTemplateStickerModelLIZJ.getOffsetX(), surfaceViewSize.getFirst().intValue(), true));
            textTemplateStickerModelLIZJ.setCenterY(C733960Sjv.LIZLLL(textTemplateStickerModelLIZJ.getOffsetY(), canvasHeightOnSurface, true));
            infiniSubtitlesStickerComponentI0.s0(subtitlesTemplateInfo.getEffect().getResourceId(), subtitlesTemplateInfo, textTemplateStickerModelLIZJ, surfaceViewSize, false);
            p1.setStickerUUID(textTemplateStickerModelLIZJ.getUuid());
            if (c734060Sk5A0.LIZIZ != null || c734060Sk5A0.LIZ != null || c734060Sk5A0.LIZJ != null) {
                InterfaceC741680SwN interfaceC741680SwNR5 = infiniSubtitlesStickerComponentI0.D0().r5();
                if (interfaceC741680SwNR5 == null || (data = interfaceC741680SwNR5.getData()) == null || (uuid = data.getUuid()) == null) {
                    uuid = "";
                }
                String uuid2 = textTemplateStickerModelLIZJ.getUuid();
                if (uuid2 != null) {
                    Integer num = c734060Sk5A0.LIZ;
                    Integer num2 = c734060Sk5A0.LIZIZ;
                    String str = c734060Sk5A0.LIZJ;
                    infiniSubtitlesStickerComponentI0.B0().jy().getEditor().LJIIZILJ(uuid2, 0, num2, num, null, str, str, uuid, 0);
                }
            }
        }
    }
}
