package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C1146840fqB;
import X.C418520GMl;
import X.C712020Rpd;
import X.C713750RsQ;
import X.C718060RzN;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentImageSticker;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class NativeCompileAddOrUpdateOperation extends BaseOperation {
    public final C713750RsQ LIZLLL;

    public NativeCompileAddOrUpdateOperation(C713750RsQ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        NLETrackSlot second;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        String str = this.LIZLLL.LIZJ;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            Pair<NLETrack, NLETrackSlot> pairLIZIZ = C1146840fqB.LIZIZ(nleModel, str);
            if (pairLIZIZ != null && (second = pairLIZIZ.getSecond()) != null) {
                LJIIIIZZ(second, this.LIZLLL);
                this.LIZLLL.getClass();
                return;
            }
        }
        C713750RsQ c713750RsQ = this.LIZLLL;
        ALambdaS954S0100000_17 aLambdaS954S0100000_17 = new ALambdaS954S0100000_17(this, 81);
        ToolsLogger toolsLogger = ToolsLogger.LIZ;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[NativeCompileOperation.kt add], sticker compile, 放native开始, type=");
        sb.append(c713750RsQ.LIZ);
        sb.append(", path=");
        sb.append(c713750RsQ.LIZIZ);
        sb.append(", nleModel=");
        sb.append(System.identityHashCode(nleModel));
        sb.append(", nleModel=");
        sb.append(nleModel);
        toolsLogger.LIZ(c418520GMl, StringBuilderCache.release(sb));
        NLETrack nLETrack = new NLETrack();
        nLETrack.LJLIIL(NLETrackType.STICKER);
        nLETrack.setEnable(false);
        C712020Rpd.LJIL(nLETrack, c713750RsQ.LIZ.name());
        nLETrack.setExtra("enable_only", "compile");
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        LJIIIIZZ(nLETrackSlot, c713750RsQ);
        nLETrack.LJJJJ(nLETrackSlot);
        nleModel.LJJJI(nLETrack);
        aLambdaS954S0100000_17.invoke(nLETrack, nLETrackSlot);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[NativeCompileOperation.kt add], sticker compile,  放native结束, type=");
        sb2.append(c713750RsQ.LIZ);
        sb2.append(", path=");
        sb2.append(c713750RsQ.LIZIZ);
        sb2.append(", nleModel=");
        sb2.append(System.identityHashCode(nleModel));
        sb2.append(", nleModel=");
        sb2.append(nleModel);
        toolsLogger.LIZ(c418520GMl, StringBuilderCache.release(sb2));
        this.LIZLLL.getClass();
    }

    public final NLETrackSlot LJIIIIZZ(NLETrackSlot nLETrackSlot, C713750RsQ c713750RsQ) {
        NLESegmentImageSticker nLESegmentImageSticker = new NLESegmentImageSticker();
        NLEResourceNode nLEResourceNode = new NLEResourceNode();
        nLEResourceNode.LJIJ(NLEResType.IMAGE_STICKER);
        nLEResourceNode.LJIILJJIL(c713750RsQ.LIZIZ);
        nLESegmentImageSticker.LJIIJJI(nLEResourceNode);
        nLETrackSlot.LJLIIL(nLESegmentImageSticker);
        nLETrackSlot.LJJIJIIJIL(c713750RsQ.LJ);
        nLETrackSlot.LJJIJIIJI(c713750RsQ.LJFF);
        nLETrackSlot.LJJIJLIJ(c713750RsQ.LJI * 1000);
        nLETrackSlot.LJJIL(0.0f);
        nLETrackSlot.LJJIZ(0.0f);
        long j = c713750RsQ.LJII;
        if (j >= 0) {
            j *= 1000;
        }
        nLETrackSlot.LJJIII(j);
        nLETrackSlot.LJJIIJ(c713750RsQ.LJIIIIZZ);
        for (Map.Entry<String, String> entry : c713750RsQ.LJIIIZ.entrySet()) {
            if (entry.getValue() != null) {
                nLETrackSlot.setExtra(entry.getKey(), entry.getValue());
            }
        }
        ToolsLogger.LIZ.LJII(C718060RzN.LIZIZ, "NativeCompileAddOrUpdateOperation", "resetData: " + nLETrackSlot.LJIIJJI() + "us->" + nLETrackSlot.LIZIZ() + "us");
        return nLETrackSlot;
    }
}
