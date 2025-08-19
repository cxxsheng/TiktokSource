package kotlin.jvm.internal;

import X.C02FZ;
import X.C0SJN;
import X.C1G59;
import X.C2276561Dwx;
import X.C717020Rxh;
import X.C733610SjM;
import X.C733960Sjv;
import X.C736420Snt;
import X.C754690TcG;
import X.InterfaceC679930Qey;
import X.InterfaceC704170Rcy;
import X.InterfaceC714950RuM;
import X.InterfaceC717130Rxs;
import X.InterfaceC720540S8b;
import X.InterfaceC730710Seg;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ability.OnPreLogic;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityChangelogReport;
import com.ss.android.ugc.gamora.editor.v2.sticker.service.EditStickerServiceComponent;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import dmt.av.video.editorfactory.VEVideoEditorDefaultImpl;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class ALambdaS136S0400000_17 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS136S0400000_17 aLambdaS136S0400000_17) {
        C754690TcG.LIZIZ(new ALambdaS136S0400000_17((NLEModel) aLambdaS136S0400000_17.l2, (NLEModel) aLambdaS136S0400000_17.l3, (CreationData) aLambdaS136S0400000_17.l0, (InfiniPackData) aLambdaS136S0400000_17.l1, 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, X.0Rxh] */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS136S0400000_17 aLambdaS136S0400000_17) {
        ((Ref.ObjectRef) aLambdaS136S0400000_17.l2).element = ((InterfaceC717130Rxs) ((VEVideoEditorDefaultImpl) aLambdaS136S0400000_17.l3).LJJIIZI.getValue()).LIZ((InterfaceC714950RuM) aLambdaS136S0400000_17.l1, (NLEEditor) aLambdaS136S0400000_17.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS136S0400000_17 aLambdaS136S0400000_17) {
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        InterfaceC730710Seg interfaceC730710SegD0 = ((EditStickerServiceComponent) aLambdaS136S0400000_17.l3).D0();
        Float f = ((C736420Snt) aLambdaS136S0400000_17.l0).LJ;
        float fFloatValue5 = 1.0f;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        Float f2 = ((C736420Snt) aLambdaS136S0400000_17.l0).LJIIJ;
        float fFloatValue6 = 0.0f;
        if (f2 != null) {
            fFloatValue2 = f2.floatValue();
        } else {
            fFloatValue2 = 0.0f;
        }
        Float f3 = ((C736420Snt) aLambdaS136S0400000_17.l0).LJIIIZ;
        if (f3 != null) {
            fFloatValue3 = f3.floatValue();
        } else {
            fFloatValue3 = 0.0f;
        }
        interfaceC730710SegD0.Aq0((StickerContainer) aLambdaS136S0400000_17.l1, fFloatValue, fFloatValue2, fFloatValue3);
        InterfaceC730710Seg interfaceC730710SegD02 = ((EditStickerServiceComponent) aLambdaS136S0400000_17.l3).D0();
        Float f4 = ((C736420Snt) aLambdaS136S0400000_17.l0).LJ;
        if (f4 != null) {
            fFloatValue5 = f4.floatValue();
        }
        Float f5 = ((C736420Snt) aLambdaS136S0400000_17.l0).LJIIJ;
        if (f5 != null) {
            fFloatValue4 = f5.floatValue();
        } else {
            fFloatValue4 = 0.0f;
        }
        Float f6 = ((C736420Snt) aLambdaS136S0400000_17.l0).LJIIIZ;
        if (f6 != null) {
            fFloatValue6 = f6.floatValue();
        }
        interfaceC730710SegD02.Aq0((View) aLambdaS136S0400000_17.l2, fFloatValue5, fFloatValue4, fFloatValue6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS136S0400000_17 aLambdaS136S0400000_17) {
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        InterfaceC730710Seg interfaceC730710SegD0 = ((EditStickerServiceComponent) aLambdaS136S0400000_17.l3).D0();
        Float f = ((C736420Snt) aLambdaS136S0400000_17.l0).LJ;
        float fFloatValue5 = 1.0f;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        Float f2 = ((C736420Snt) aLambdaS136S0400000_17.l0).LJIIJ;
        float fFloatValue6 = 0.0f;
        if (f2 != null) {
            fFloatValue2 = f2.floatValue();
        } else {
            fFloatValue2 = 0.0f;
        }
        Float f3 = ((C736420Snt) aLambdaS136S0400000_17.l0).LJIIIZ;
        if (f3 != null) {
            fFloatValue3 = f3.floatValue();
        } else {
            fFloatValue3 = 0.0f;
        }
        interfaceC730710SegD0.Aq0((StickerContainer) aLambdaS136S0400000_17.l1, fFloatValue, fFloatValue2, fFloatValue3);
        InterfaceC730710Seg interfaceC730710SegD02 = ((EditStickerServiceComponent) aLambdaS136S0400000_17.l3).D0();
        Float f4 = ((C736420Snt) aLambdaS136S0400000_17.l0).LJ;
        if (f4 != null) {
            fFloatValue5 = f4.floatValue();
        }
        Float f5 = ((C736420Snt) aLambdaS136S0400000_17.l0).LJIIJ;
        if (f5 != null) {
            fFloatValue4 = f5.floatValue();
        } else {
            fFloatValue4 = 0.0f;
        }
        Float f6 = ((C736420Snt) aLambdaS136S0400000_17.l0).LJIIIZ;
        if (f6 != null) {
            fFloatValue6 = f6.floatValue();
        }
        interfaceC730710SegD02.Aq0((View) aLambdaS136S0400000_17.l2, fFloatValue5, fFloatValue4, fFloatValue6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS136S0400000_17 aLambdaS136S0400000_17) {
        BaseSticker value = ((ADVEditorStickerComponent) aLambdaS136S0400000_17.l3).l.getValue();
        if (value != null) {
            value.LJLIIL();
        }
        int canvasHeightOnSurface = ((ADVEditorStickerComponent) aLambdaS136S0400000_17.l3).B0().r5().getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasHeightOnSurface();
        Pair pairLIZIZ = C2276561Dwx.LIZIZ(((ADVEditorStickerComponent) aLambdaS136S0400000_17.l3).getCreationData());
        TextTemplateStickerModel textTemplateStickerModel = (TextTemplateStickerModel) aLambdaS136S0400000_17.l1;
        textTemplateStickerModel.setCenterX(C733960Sjv.LIZJ(textTemplateStickerModel.getOffsetX(), ((Number) pairLIZIZ.getFirst()).intValue(), true));
        TextTemplateStickerModel textTemplateStickerModel2 = (TextTemplateStickerModel) aLambdaS136S0400000_17.l1;
        textTemplateStickerModel2.setCenterY(C733960Sjv.LIZLLL(textTemplateStickerModel2.getOffsetY(), canvasHeightOnSurface, true));
        TextTemplateStickerModel textTemplateStickerModel3 = (TextTemplateStickerModel) aLambdaS136S0400000_17.l1;
        float[] fArr = (float[]) aLambdaS136S0400000_17.l0;
        textTemplateStickerModel3.setWidth(Math.abs(fArr[2] - fArr[0]) / ((TextTemplateStickerModel) aLambdaS136S0400000_17.l1).getScale());
        TextTemplateStickerModel textTemplateStickerModel4 = (TextTemplateStickerModel) aLambdaS136S0400000_17.l1;
        float[] fArr2 = (float[]) aLambdaS136S0400000_17.l0;
        textTemplateStickerModel4.setHeight(Math.abs(fArr2[1] - fArr2[3]) / ((TextTemplateStickerModel) aLambdaS136S0400000_17.l1).getScale());
        C733610SjM c733610SjM = (C733610SjM) aLambdaS136S0400000_17.l2;
        TextTemplateStickerModel textTemplateStickerModel5 = (TextTemplateStickerModel) aLambdaS136S0400000_17.l1;
        int i = C733610SjM.u1;
        c733610SjM.LLILLIZIL(textTemplateStickerModel5, false);
        ((C733610SjM) aLambdaS136S0400000_17.l2).LLIIJI(false);
        ((ADVEditorStickerComponent) aLambdaS136S0400000_17.l3).UP((C733610SjM) aLambdaS136S0400000_17.l2, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS136S0400000_17 aLambdaS136S0400000_17) {
        String string;
        JsonObject jsonObject;
        String string2;
        try {
            JsonParser jsonParser = new JsonParser();
            NLEModel nLEModel = (NLEModel) aLambdaS136S0400000_17.l2;
            JsonObject jsonObject2 = null;
            if (nLEModel != null) {
                string = nLEModel.toString();
            } else {
                string = null;
            }
            JsonElement jsonElement = jsonParser.parse(string);
            if (jsonElement instanceof JsonObject) {
                jsonObject = (JsonObject) jsonElement;
            } else {
                jsonObject = null;
            }
            JsonParser jsonParser2 = new JsonParser();
            NLEModel nLEModel2 = (NLEModel) aLambdaS136S0400000_17.l3;
            if (nLEModel2 != null) {
                string2 = nLEModel2.toString();
            } else {
                string2 = null;
            }
            JsonElement jsonElement2 = jsonParser2.parse(string2);
            if (jsonElement2 instanceof JsonObject) {
                jsonObject2 = (JsonObject) jsonElement2;
            }
            if (jsonObject != null && jsonObject2 != null) {
                String jSONString = FormatExtensionKtKt.toJSONString(C02FZ.LIZ(jsonObject2, jsonObject, ""));
                C0SJN c0sjn = C0SJN.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("diffContent=");
                sb.append(jSONString);
                C1G59.LJIILIIL(c0sjn, StringBuilderCache.release(sb));
                VideoQualityChangelogReport.LIZJ((CreationData) aLambdaS136S0400000_17.l0, (InfiniPackData) aLambdaS136S0400000_17.l1, new RenderChangeFrom(RenderBuz.ADVANCED_EDIT, RenderOp.UPDATE), jSONString);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.dat47.str.NLEEditDataDiffStrategy$reportDiff$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIIZZ(C0SJN.LIZIZ, "diffContent error", e);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS136S0400000_17 r9) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS136S0400000_17.invoke$3(kotlin.jvm.internal.ALambdaS136S0400000_17):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0215  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS136S0400000_17 r10) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS136S0400000_17.invoke$4(kotlin.jvm.internal.ALambdaS136S0400000_17):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S0400000_17(ADVEditorStickerComponent aDVEditorStickerComponent, TextTemplateStickerModel textTemplateStickerModel, float[] fArr, C733610SjM c733610SjM, int i) {
        super(0);
        this.$t = i;
        this.l3 = aDVEditorStickerComponent;
        this.l1 = textTemplateStickerModel;
        this.l0 = fArr;
        this.l2 = c733610SjM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S0400000_17(CreationData creationData, FragmentActivity fragmentActivity, InterfaceC720540S8b interfaceC720540S8b, InterfaceC704170Rcy interfaceC704170Rcy, int i) {
        super(0);
        this.$t = i;
        this.l1 = creationData;
        this.l0 = fragmentActivity;
        this.l2 = interfaceC720540S8b;
        this.l3 = interfaceC704170Rcy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S0400000_17(EditStickerServiceComponent editStickerServiceComponent, C736420Snt c736420Snt, StickerContainer stickerContainer, View view, int i) {
        super(0);
        this.$t = i;
        this.l3 = editStickerServiceComponent;
        this.l0 = c736420Snt;
        this.l1 = stickerContainer;
        this.l2 = view;
    }

    public static final void invoke$realSaveDraft$0(OnPreLogic onPreLogic, InterfaceC679930Qey interfaceC679930Qey, Function0<Unit> function0, Function0<Unit> function02, DraftSaveFrom draftSaveFrom) {
        InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) onPreLogic.g.getValue(onPreLogic, OnPreLogic.i[4]);
        if (infiniSaveDraftApi != null) {
            infiniSaveDraftApi.OH(draftSaveFrom, new ALambdaS490S0200000_17(interfaceC679930Qey, (InterfaceC679930Qey) function0, (Function0<Unit>) 300), new ALambdaS585S0200000_9(interfaceC679930Qey, (InterfaceC679930Qey) function02, (Function0<Unit>) 21), null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS136S0400000_17(OnPreLogic onPreLogic, OnPreLogic onPreLogic2, DraftSaveFrom draftSaveFrom, Function0<Unit> function0, Function0<Unit> function02) {
        super(0);
        this.$t = function02;
        this.l3 = onPreLogic;
        this.l0 = onPreLogic2;
        this.l2 = draftSaveFrom;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS136S0400000_17(Ref.ObjectRef objectRef, Ref.ObjectRef<C717020Rxh> objectRef2, VEVideoEditorDefaultImpl vEVideoEditorDefaultImpl, NLEEditor nLEEditor, InterfaceC714950RuM interfaceC714950RuM) {
        super(0);
        this.$t = interfaceC714950RuM;
        this.l2 = objectRef;
        this.l3 = objectRef2;
        this.l0 = vEVideoEditorDefaultImpl;
        this.l1 = nLEEditor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S0400000_17(NLEModel nLEModel, NLEModel nLEModel2, CreationData creationData, InfiniPackData infiniPackData, int i) {
        super(0);
        this.$t = i;
        this.l2 = nLEModel;
        this.l3 = nLEModel2;
        this.l0 = creationData;
        this.l1 = infiniPackData;
    }
}
