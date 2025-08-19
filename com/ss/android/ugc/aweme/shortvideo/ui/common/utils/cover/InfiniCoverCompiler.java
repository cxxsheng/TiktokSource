package com.ss.android.ugc.aweme.shortvideo.ui.common.utils.cover;

import X.C1114520f03;
import X.C2268221DjV;
import X.C23659098s;
import X.C545560LLb;
import X.C553640Lgl;
import X.C713790RsU;
import X.C749530TLo;
import X.C756310Tes;
import X.C756360Tex;
import X.C756370Tey;
import android.app.Application;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.INLEListenerGetImage;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.bytedance.ies.nle.editor_jni.NLE_GET_FRAME_FLAGS;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.CoverEditUpgradeForImage;
import com.ss.android.ugc.aweme.property.CoverEditUpgradeForNote;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.fetcher.InfoStickerFetcher;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.helper.InfiniCompilerDataCollectUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public final class InfiniCoverCompiler extends InfiniBaseNLECompiler {
    public final InfiniPackData LJIILIIL;
    public final boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.util.concurrent.CountDownLatch] */
    public final Bitmap LJIILLIIL() throws InterruptedException {
        InfiniCompilerDataCollectUtils.LIZ.LJ(this.LIZ, this.LIZIZ);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new CountDownLatch(1);
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        boolean z = this.LJIILJJIL;
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        Pair pairLJIIZILJ = LJIIZILJ(C553640Lgl.LIZIZ(applicationLIZIZ) / 2, z);
        final int iIntValue = ((Number) pairLJIIZILJ.getFirst()).intValue();
        final int iIntValue2 = ((Number) pairLJIIZILJ.getSecond()).intValue();
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cover producer width: ");
        sb.append(iIntValue);
        sb.append(" height: ");
        sb.append(iIntValue2);
        c545560LLb.LJIIJJI("NewCover", StringBuilderCache.release(sb));
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.utils.cover.InfiniCoverCompiler$getCurrentCover$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                ArrayList<Long> arrayList;
                if (CoverEditUpgradeForNote.LIZ() || CoverEditUpgradeForImage.LIZ()) {
                    InfiniCoverCompiler infiniCoverCompiler = this.this$0;
                    infiniCoverCompiler.LJIILJJIL(infiniCoverCompiler.LJ);
                }
                INLEMediaRuntime iNLEMediaRuntimeLJI = this.this$0.LJFF.LJI();
                InfiniCoverCompiler infiniCoverCompiler2 = this.this$0;
                if (infiniCoverCompiler2.LJIILL) {
                    if (0 <= ((NLEPlayerPublic) infiniCoverCompiler2.LJFF.LJIIIIZZ()).getDuration()) {
                        arrayList = new ArrayList<>();
                        arrayList.add(0L);
                    } else if (infiniCoverCompiler2.LJIILLIIL) {
                        arrayList = new ArrayList<>();
                        arrayList.add(Long.valueOf(((NLEPlayerPublic) infiniCoverCompiler2.LJFF.LJIIIIZZ()).getDuration()));
                    } else {
                        arrayList = new ArrayList<>();
                        arrayList.add(0L);
                    }
                } else if (InfiniPackDataReviewerExtKt.LJJIL(infiniCoverCompiler2.LJIILIIL)) {
                    arrayList = new ArrayList<>();
                    arrayList.add(Long.valueOf(((NLEPlayerPublic) infiniCoverCompiler2.LJFF.LJIIIIZZ()).getDuration()));
                } else {
                    arrayList = new ArrayList<>();
                    arrayList.add(0L);
                }
                int i = iIntValue;
                int i2 = iIntValue2;
                NLE_GET_FRAME_FLAGS nle_get_frame_flags = NLE_GET_FRAME_FLAGS.NLE_GET_FRAMES_MODE_NORMAL;
                final Ref.ObjectRef<Bitmap> objectRef3 = objectRef2;
                final InfiniCoverCompiler infiniCoverCompiler3 = this.this$0;
                final Ref.ObjectRef<CountDownLatch> objectRef4 = objectRef;
                ((C1114520f03) iNLEMediaRuntimeLJI).LJJLIIIJJIZ(arrayList, i, i2, nle_get_frame_flags, new INLEListenerGetImage() { // from class: X.0Tev
                    /* JADX WARN: Type inference failed for: r0v8, types: [T, android.graphics.Bitmap] */
                    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerGetImage
                    public final int LIZ(byte[] bArr, int i3, int i4, int i5, float f) {
                        if (i4 > 0 && i5 > 0 && bArr != null && bArr.length > 0) {
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i4, i5, Bitmap.Config.ARGB_8888);
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
                            objectRef3.element = infiniCoverCompiler3.LJIILL(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        }
                        objectRef4.element.countDown();
                        return 0;
                    }
                });
                return Unit.INSTANCE;
            }
        };
        LJIIJJI(C756370Tey.a);
        LIZLLL(new C756360Tex(function0));
        ((NLEPlayerPublic) this.LJFF.LJIIIIZZ()).preload();
        ((CountDownLatch) objectRef.element).await();
        return (Bitmap) objectRef2.element;
    }

    @Override // com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler
    public final NLEVideoEncodeSettings LJIIIZ(String outPutPath) {
        Intrinsics.checkNotNullParameter(outPutPath, "outPutPath");
        InfiniPackData pack = this.LJIILIIL;
        Intrinsics.checkNotNullParameter(pack, "pack");
        return LJIIIIZZ(pack, true);
    }

    public final void LJIILJJIL(C756310Tes c756310Tes) {
        boolean z;
        boolean z2;
        InfiniPackSyntheticData syntheticData = this.LJIILIIL.getSyntheticData();
        boolean z3 = false;
        if (syntheticData.getExportSizeType() == 0 && !syntheticData.getUseCanvasSize()) {
            z = true;
        } else {
            z = false;
        }
        if (syntheticData.getExportSizeType() != 0 && syntheticData.getExportSizeType() != 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || z2) {
            float canvasHeightOnSurface = syntheticData.getCanvasHeightOnSurface() / syntheticData.getOriginalHeightOnSurface();
            Iterator<BaseStickerParams> it = new InfoStickerFetcher().LIZJ(LJIIJ()).iterator();
            while (it.hasNext()) {
                BaseStickerParams next = it.next();
                NLETrackSlot slot = next.getSlot();
                if (slot != null) {
                    slot.LJJIZ(C713790RsU.LIZ(((next.getY() - 0.5f) * canvasHeightOnSurface) + 0.5f));
                    slot.LJJIJIIJI(slot.LJII() * canvasHeightOnSurface);
                    z3 = true;
                }
            }
            if (z3) {
                c756310Tes.LIZJ();
                c756310Tes.LJFF();
            }
        }
    }

    public final Bitmap LJIILL(Bitmap bitmap) {
        boolean z;
        InfiniPackSyntheticData syntheticData = this.LJIILIIL.getSyntheticData();
        boolean z2 = true;
        if (syntheticData.getExportSizeType() == 0 && syntheticData.getUseCanvasSize()) {
            z = true;
        } else {
            z = false;
        }
        if (syntheticData.getExportSizeType() == 0 || syntheticData.getExportSizeType() != 1) {
            z2 = false;
        }
        if (!z && !z2 && syntheticData.getOriginalWidthOnSurface() != 0 && syntheticData.getOriginalHeightOnSurface() != 0) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width != 0 && height != 0) {
                int originalHeightOnSurface = (syntheticData.getOriginalHeightOnSurface() * width) / syntheticData.getOriginalWidthOnSurface();
                int i = (int) ((height - originalHeightOnSurface) * 0.5f);
                if (i + originalHeightOnSurface > height) {
                    return bitmap;
                }
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, i, width, originalHeightOnSurface);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            }
        }
        return bitmap;
    }

    public final Pair LJIIZILJ(int i, boolean z) {
        boolean z2;
        if (!z && (CoverEditUpgradeForNote.LIZ() || CoverEditUpgradeForImage.LIZ())) {
            Pair<Integer, Integer> pair = C749530TLo.LIZ(this.LJIILIIL).LIZ;
            return TuplesKt.to(pair.getFirst(), pair.getSecond());
        }
        if (InfiniPackDataReviewerExtKt.LJJJLZIJ(this.LJIILIIL) && (CoverEditUpgradeForNote.LIZ() || CoverEditUpgradeForImage.LIZ())) {
            Pair<Integer, Integer> pair2 = C749530TLo.LIZ(this.LJIILIIL).LIZ;
            return TuplesKt.to(pair2.getFirst(), pair2.getSecond());
        }
        InfiniPackSyntheticData syntheticData = this.LJIILIIL.getSyntheticData();
        boolean z3 = true;
        if (syntheticData.getCanvasWidthOnSurface() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(z2), 1080);
        Integer numValueOf = Integer.valueOf(syntheticData.getCanvasWidthOnSurface());
        if (objLIZ == null) {
            objLIZ = numValueOf;
        }
        int iIntValue = ((Number) objLIZ).intValue();
        if (syntheticData.getCanvasHeightOnSurface() != 0) {
            z3 = false;
        }
        Object objLIZ2 = C23659098s.LIZ(Boolean.valueOf(z3), 1920);
        Integer numValueOf2 = Integer.valueOf(syntheticData.getCanvasHeightOnSurface());
        if (objLIZ2 == null) {
            objLIZ2 = numValueOf2;
        }
        int iIntValue2 = ((Number) objLIZ2).intValue();
        if (iIntValue > iIntValue2) {
            return TuplesKt.to(Integer.valueOf((iIntValue * i) / iIntValue2), Integer.valueOf(i));
        }
        return TuplesKt.to(Integer.valueOf(i), Integer.valueOf((i * iIntValue2) / iIntValue));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniCoverCompiler(InfiniPackData data, String creationId, boolean z, String nleString) {
        super(creationId, data.getUuid(), nleString, false, CollectionsKt__CollectionsJVMKt.listOf(data), 88);
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(nleString, "nleString");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LJIILIIL = data;
        this.LJIILJJIL = z;
    }
}
