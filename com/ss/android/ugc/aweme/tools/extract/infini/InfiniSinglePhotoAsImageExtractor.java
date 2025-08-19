package com.ss.android.ugc.aweme.tools.extract.infini;

import X.C0TRS;
import X.C0TU1;
import X.C705370Reu;
import X.C751570TTk;
import X.InterfaceC732090Sgu;
import android.app.Application;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniSinglePhotoAsImageExtractor extends InfiniBaseExtractor {
    public final Lazy LJIIIIZZ;

    @Override // X.C0TU9
    public final String LIZ() {
        return "extract_image_group";
    }

    public final ArrayList<FrameItem> LJJIFFI() {
        return (ArrayList) this.LJIIIIZZ.getValue();
    }

    @Override // X.C0TU4
    public final List<C0TRS> LIZIZ() {
        LJJ();
        LJIL();
        LJJI();
        ArrayList<FrameItem> arrayListLJJIFFI = LJJIFFI();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJJIFFI, 10));
        Iterator<FrameItem> it = arrayListLJJIFFI.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getPath());
        }
        ArrayList<C0TRS> arrayListLIZ = C751570TTk.LIZ(arrayList);
        if (arrayListLIZ == null) {
            return new ArrayList();
        }
        return arrayListLIZ;
    }

    public final void LJIL() {
        String shootExtractOriginFramePath = this.LJFF.getSafeData().getShootExtractOriginFramePath();
        if (shootExtractOriginFramePath != null && shootExtractOriginFramePath.length() > 0) {
            if (CreationReviewerExtKt.LLZZZIL(this.LJFF) || CreationReviewerExtKt.LLZZZZ(this.LJFF)) {
                LJJIFFI().clear();
                LJIIJJI(LJJIFFI());
            }
        }
    }

    public final void LJJI() {
        List<String> listLJIILLIIL = LJIILLIIL();
        if (!listLJIILLIIL.isEmpty()) {
            Iterator<T> it = listLJIILLIIL.iterator();
            while (it.hasNext()) {
                LJJIFFI().add(new FrameItem((String) it.next(), 1, -1, false, null, null));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.extract.infini.InfiniBaseExtractor
    public final void LJIIIZ() {
        BackgroundVideo backgroundVideo = this.LJFF.getSafeData().getBackgroundVideo();
        if (backgroundVideo != null) {
            C705370Reu photoPathGenerator = this.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(photoPathGenerator, "photoPathGenerator");
            ExtractFramesModel extractFramesModel = this.LIZ;
            Intrinsics.checkNotNullExpressionValue(extractFramesModel, "extractFramesModel");
            new C0TU1(backgroundVideo, photoPathGenerator, extractFramesModel).LIZ(Boolean.TRUE, new ALambdaS955S0100000_18(this, 27));
        }
        LJJ();
        LJIL();
        LJJI();
        if (!LJJIFFI().isEmpty()) {
            Iterator<FrameItem> it = LJJIFFI().iterator();
            while (it.hasNext()) {
                FrameItem next = it.next();
                String strLJIIL = LJIIL(next.getPath());
                if (strLJIIL != null) {
                    this.LIZ.addFrameAtLastSegment(next.copy(strLJIIL, next.type, next.index, next.isCropped, next.cropInfo, next.rotate));
                }
            }
        }
    }

    public final void LJJ() {
        int i = 0;
        for (Object obj : this.LJFF.getEditorData().getPackData()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InfiniPackData infiniPackData = (InfiniPackData) obj;
            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList());
            if (infiniClipOriginalData.getOriginResourcePath().length() != 0 && ((InfiniPackDataReviewerExtKt.LJJLJ(infiniPackData) || CreationReviewerExtKt.LJLLLLLL(this.LJFF)) && ((infiniClipOriginalData.getType() != InfiniResourceMode.VIDEO || InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData)) && !InfiniPackDataReviewerExtKt.LJJLIIIJ(infiniPackData)))) {
                int size = LJIILL().get(i).LJIIJ().LLJ().size();
                int i3 = 0;
                for (Object obj2 : LJIILL().get(i).LJIIJ().LLJ()) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    FrameItem frameItemLJIILJJIL = LJIILJJIL((InterfaceC732090Sgu) obj2, infiniPackData, i, i3, Integer.valueOf(size));
                    if (frameItemLJIILJJIL != null) {
                        LJJIFFI().add(frameItemLJIILJJIL);
                    }
                    i3 = i4;
                }
            }
            i = i2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniSinglePhotoAsImageExtractor(Application application, CreationData creationData) {
        super(application, creationData);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(509));
    }
}
