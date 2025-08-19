package com.ss.android.ugc.aweme.tools.infini.imageadjust;

import X.C2182991AOw;
import X.C2276561Dwx;
import X.C761130Tme;
import X.C761230Tmo;
import X.C761400Tn5;
import X.C762070ToA;
import X.C762170ToK;
import X.C762410Toi;
import X.C762420Toj;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC761140Tmf;
import X.InterfaceC762350Toc;
import android.graphics.Matrix;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdjustData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniImageAdjustComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function4<Matrix, Pair<? extends Float, ? extends Float>, Pair<? extends Float, ? extends Float>, Integer, Unit> {
    public InfiniImageAdjustComponent$sceneActions$1$4(Object obj) {
        super(4, obj, InfiniImageAdjustComponent.class, "save", "save(Landroid/graphics/Matrix;Lkotlin/Pair;Lkotlin/Pair;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Matrix matrix, Pair<? extends Float, ? extends Float> pair, Pair<? extends Float, ? extends Float> pair2, Integer num) {
        invoke(matrix, (Pair<Float, Float>) pair, (Pair<Float, Float>) pair2, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Matrix p0, Pair<Float, Float> p1, Pair<Float, Float> p2, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        InfiniImageAdjustComponent infiniImageAdjustComponent = (InfiniImageAdjustComponent) this.receiver;
        InterfaceC741680SwN interfaceC741680SwN = infiniImageAdjustComponent.q;
        if (interfaceC741680SwN != null) {
            InfiniPackData data = interfaceC741680SwN.getData();
            boolean z = false;
            float f = C2182991AOw.LIZ(p0)[0];
            float[] fArr = new float[9];
            p0.getValues(fArr);
            float f2 = new float[]{fArr[2], fArr[5]}[0];
            float[] fArr2 = new float[9];
            p0.getValues(fArr2);
            data.setAdjustData(new InfiniAdjustData(f, f2, new float[]{fArr2[2], fArr2[5]}[1], i));
            interfaceC741680SwN.getEditor().LJIIJ().LJJLIIIIJ().LJIIIIZZ(p1, p2);
            Pair pairLIZIZ = C2276561Dwx.LIZIZ(infiniImageAdjustComponent.getCreationData());
            boolean zIs9to16 = ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwN.getData().getOriginDataList())).is9to16();
            Pair pair = TuplesKt.to(Integer.valueOf((int) ((p2.getFirst().floatValue() - p1.getFirst().floatValue()) * ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwN.getData().getOriginDataList())).getRotatedWidth())), Integer.valueOf((int) ((p2.getSecond().floatValue() - p1.getSecond().floatValue()) * ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwN.getData().getOriginDataList())).getRotatedHeight())));
            InterfaceC761140Tmf.LIZ.getClass();
            float fLIZ = C761130Tme.LIZ(pair, pairLIZIZ, zIs9to16);
            InterfaceC732090Sgu interfaceC732090SguLJJLIIIIJ = interfaceC741680SwN.getEditor().LJIIJ().LJJLIIIIJ();
            ClipTransformDecoration clipTransformDecorationLJIL = interfaceC732090SguLJJLIIIIJ.LJIL();
            if (clipTransformDecorationLJIL.getFitScale() != fLIZ) {
                interfaceC732090SguLJJLIIIIJ.LIZ(clipTransformDecorationLJIL.getScale() * (fLIZ / clipTransformDecorationLJIL.getFitScale()), fLIZ);
            }
            C762070ToA c762070ToA = C761400Tn5.LIZ;
            PreviewRenderInfo previewRenderInfoLIZ = C761400Tn5.LIZ(new C762410Toi("InfiniImageAdjustComponent.restoreComposerAdjust", C761230Tmo.LIZ(RenderBuz.IMAGE_ADJUST, RenderOp.UPDATE), new C762170ToK(pair, pairLIZIZ, 4), z, 24), new C762420Toj(zIs9to16));
            InterfaceC762350Toc interfaceC762350TocLJJIII = interfaceC741680SwN.getEditor().LJIIJ().LJJIII();
            PreviewRenderInfo previewInfo = interfaceC762350TocLJJIII.getPreviewInfo();
            if (previewInfo.getOriginWidthOnSurface() != previewRenderInfoLIZ.getOriginWidthOnSurface() || previewInfo.getOriginalHeightOnSurface() != previewRenderInfoLIZ.getOriginalHeightOnSurface()) {
                interfaceC762350TocLJJIII.LIZIZ(previewRenderInfoLIZ, false, false);
            }
            infiniImageAdjustComponent.s.LJI(new JediUnitEvent());
        }
        infiniImageAdjustComponent.closePanel();
    }
}
