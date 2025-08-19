package kotlin.jvm.internal;

import X.AbstractC1867680yap;
import X.AbstractC1867800yb1;
import X.C1867690yaq;
import X.C1867700yar;
import X.C1911490zjU;
import X.C1911500zjV;
import X.InterfaceC1867830yb4;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.creationkit.domainservice.extractor.SingleFrameFeatureExtractor;
import com.bytedance.creationkit.domainservice.model.ILAImageBuffer;
import com.bytedance.creationkit.domainservice.model.ILAScanResult;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.AssetVector;
import com.bytedance.ilasdk.jni.ModelType;
import com.bytedance.ilasdk.jni.ScanPriority;
import com.bytedance.ilasdk.jni.ScanResult;
import com.bytedance.ilasdk.jni.ScanScene;
import com.bytedance.ilasdk.jni.StringIntMap;
import com.bytedance.ilasdk.jni.StringVector;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class ALambdaS39S0300100_37 extends Lambda implements Function0 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS39S0300100_37 aLambdaS39S0300100_37) {
        ((DitoFragment) aLambdaS39S0300100_37.l2).wW((C1911490zjU) aLambdaS39S0300100_37.l0, aLambdaS39S0300100_37.j3 - 1, (Function4) aLambdaS39S0300100_37.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS39S0300100_37 aLambdaS39S0300100_37) {
        ((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS39S0300100_37.l2).BW((C1911500zjV) aLambdaS39S0300100_37.l0, aLambdaS39S0300100_37.j3 - 1, (Function4) aLambdaS39S0300100_37.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS39S0300100_37 aLambdaS39S0300100_37) {
        AssetVector assetVectorLJIIIZ = C1867700yar.LJIIIZ(CollectionsKt__CollectionsJVMKt.listOf(((SingleFrameFeatureExtractor) aLambdaS39S0300100_37.l2).LIZIZ));
        C1867690yaq c1867690yaq = new C1867690yaq(ScanScene.ScanScenePreset);
        List list = (List) aLambdaS39S0300100_37.l1;
        SingleFrameFeatureExtractor singleFrameFeatureExtractor = (SingleFrameFeatureExtractor) aLambdaS39S0300100_37.l2;
        Object[] array = list.toArray(new ModelType[0]);
        if (array != null) {
            ModelType[] modelTypeArr = (ModelType[]) array;
            c1867690yaq.LIZ((ModelType[]) Arrays.copyOf(modelTypeArr, modelTypeArr.length));
            ScanPriority scanPriority = ScanPriority.kScanPriHeight;
            Intrinsics.checkNotNullParameter(scanPriority, "scanPriority");
            c1867690yaq.setPriority_(scanPriority);
            c1867690yaq.setStrategy_(false);
            c1867690yaq.LIZIZ(singleFrameFeatureExtractor.LIZIZ.getIsUploadType());
            c1867690yaq.setSync_asset_(false);
            InterfaceC1867830yb4 interfaceC1867830yb4 = (InterfaceC1867830yb4) ((SingleFrameFeatureExtractor) aLambdaS39S0300100_37.l2).LJJI.getValue();
            final ILAImageBuffer iLAImageBuffer = (ILAImageBuffer) aLambdaS39S0300100_37.l0;
            final SingleFrameFeatureExtractor singleFrameFeatureExtractor2 = (SingleFrameFeatureExtractor) aLambdaS39S0300100_37.l2;
            AbstractC1867680yap abstractC1867680yap = new AbstractC1867680yap() { // from class: X.0ybA
                @Override // X.AbstractC1867680yap
                public final void LIZ(int i, int i2, int i3, Asset asset, ScanResult scanResult, boolean z, boolean z2) {
                    String asset_id_;
                    boolean z3;
                    ILAScanResult iLAScanResultLJIIJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("extractILAFeature[] onProgress,pst:");
                    sb.append(iLAImageBuffer.getFrame());
                    sb.append(", ");
                    if (asset == null) {
                        asset_id_ = null;
                    } else {
                        asset_id_ = asset.getAsset_id_();
                    }
                    sb.append((Object) asset_id_);
                    sb.append(", code:");
                    sb.append(i3);
                    sb.append(",has_scan:");
                    sb.append(z);
                    C1874860ymP.LIZ("SingleFrameFeature", StringBuilderCache.release(sb));
                    if (scanResult != null && (iLAScanResultLJIIJ = C1867700yar.LJIIJ(scanResult)) != null) {
                        ((List) singleFrameFeatureExtractor2.LJIIIIZZ.getValue()).add(iLAScanResultLJIIJ);
                    }
                    SingleFrameFeatureExtractor singleFrameFeatureExtractor3 = singleFrameFeatureExtractor2;
                    boolean z4 = true;
                    if (singleFrameFeatureExtractor3.LJJ && z) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    singleFrameFeatureExtractor3.LJJ = z3;
                    if (!singleFrameFeatureExtractor3.LJIL || !z3) {
                        z4 = false;
                    }
                    singleFrameFeatureExtractor3.LJIL = z4;
                }
            };
            final SingleFrameFeatureExtractor singleFrameFeatureExtractor3 = (SingleFrameFeatureExtractor) aLambdaS39S0300100_37.l2;
            final long j = aLambdaS39S0300100_37.j3;
            final ILAImageBuffer iLAImageBuffer2 = (ILAImageBuffer) aLambdaS39S0300100_37.l0;
            ((CopyOnWriteArrayList) ((SingleFrameFeatureExtractor) aLambdaS39S0300100_37.l2).LJJIFFI.getValue()).add(interfaceC1867830yb4.LIZJ(assetVectorLJIIIZ, c1867690yaq, abstractC1867680yap, new AbstractC1867800yb1() { // from class: X.0yb9
                @Override // X.AbstractC1867800yb1
                public final void LIZ(int i, StringVector result, StringIntMap failed) {
                    int iIntValue;
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(failed, "failed");
                    SingleFrameFeatureExtractor singleFrameFeatureExtractor4 = singleFrameFeatureExtractor3;
                    Integer num = (Integer) failed.get((Object) singleFrameFeatureExtractor4.LIZIZ.getILAId());
                    if (num == null) {
                        iIntValue = 0;
                    } else {
                        iIntValue = num.intValue();
                    }
                    singleFrameFeatureExtractor4.LJIIJ = iIntValue;
                    singleFrameFeatureExtractor3.LJIIIZ = i;
                    long jCurrentTimeMillis = System.currentTimeMillis() - j;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("extractILAFeature[] onFinish，pst:");
                    sb.append(iLAImageBuffer2.getFrame());
                    sb.append(", code：");
                    sb.append(i);
                    sb.append(", id:");
                    sb.append((Object) singleFrameFeatureExtractor3.LIZIZ.getILAId());
                    sb.append(" extractCode:");
                    sb.append(singleFrameFeatureExtractor3.LJIIJ);
                    sb.append("，cost:");
                    sb.append(jCurrentTimeMillis);
                    C1874860ymP.LIZJ("SingleFrameFeature", StringBuilderCache.release(sb));
                    singleFrameFeatureExtractor3.LJJIIJ += jCurrentTimeMillis;
                    if (iLAImageBuffer2.isLastFrame()) {
                        singleFrameFeatureExtractor3.LIZLLL().countDown();
                    }
                }
            }));
            return Unit.INSTANCE;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS39S0300100_37) (LINE:84017161) kotlin.jvm.internal.ALambdaS39S0300100_37.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS39S0300100_37(com.bytedance.locallife.dito.core.DitoFragment ditoFragment, com.bytedance.locallife.dito.core.DitoFragment ditoFragment2, C1911500zjV c1911500zjV, long j, Function4<? super RecyclerView, ? super C1911500zjV, ? super Integer, ? super Function1<? super Long, Unit>, Unit> function4) {
        Object obj;
        super(0);
        this.$t = function4;
        this.l2 = ditoFragment;
        this.l0 = ditoFragment2;
        this.j3 = c1911500zjV;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS39S0300100_37) (LINE:84082697) kotlin.jvm.internal.ALambdaS39S0300100_37.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS39S0300100_37(DitoFragment ditoFragment, DitoFragment ditoFragment2, C1911490zjU c1911490zjU, long j, Function4<? super RecyclerView, ? super C1911490zjU, ? super Integer, ? super Function1<? super Long, Unit>, Unit> function4) {
        Object obj;
        super(0);
        this.$t = function4;
        this.l2 = ditoFragment;
        this.l0 = ditoFragment2;
        this.j3 = c1911490zjU;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0000: IPUT (r8 I:int), (r2 I:kotlin.jvm.internal.ALambdaS39S0300100_37) (LINE:84148224) kotlin.jvm.internal.ALambdaS39S0300100_37.$t int, block:B:2:0x0000 */
    public ALambdaS39S0300100_37(SingleFrameFeatureExtractor singleFrameFeatureExtractor, SingleFrameFeatureExtractor singleFrameFeatureExtractor2, List<ModelType> list, ILAImageBuffer iLAImageBuffer, long j) {
        int i;
        super(0);
        this.$t = i;
        this.l2 = singleFrameFeatureExtractor;
        this.l1 = singleFrameFeatureExtractor2;
        this.l0 = list;
        this.j3 = iLAImageBuffer;
    }
}
