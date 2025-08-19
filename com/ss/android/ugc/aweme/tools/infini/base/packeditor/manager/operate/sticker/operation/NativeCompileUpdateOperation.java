package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C1146840fqB;
import X.C713750RsQ;
import X.C718060RzN;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentImageSticker;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class NativeCompileUpdateOperation extends BaseOperation {
    public final C713750RsQ LIZLLL;

    public NativeCompileUpdateOperation(C713750RsQ params) {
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
                C713750RsQ c713750RsQ = this.LIZLLL;
                NLESegmentImageSticker nLESegmentImageSticker = new NLESegmentImageSticker();
                NLEResourceNode nLEResourceNode = new NLEResourceNode();
                nLEResourceNode.LJIJ(NLEResType.IMAGE_STICKER);
                nLEResourceNode.LJIILJJIL(c713750RsQ.LIZIZ);
                nLESegmentImageSticker.LJIIJJI(nLEResourceNode);
                second.LJLIIL(nLESegmentImageSticker);
                second.LJJIJIIJIL(c713750RsQ.LJ);
                second.LJJIJIIJI(c713750RsQ.LJFF);
                second.LJJIJLIJ(c713750RsQ.LJI * 1000);
                second.LJJIL(0.0f);
                second.LJJIZ(0.0f);
                long j = c713750RsQ.LJII;
                if (j >= 0) {
                    j *= 1000;
                }
                second.LJJIII(j);
                second.LJJIIJ(c713750RsQ.LJIIIIZZ);
                for (Map.Entry<String, String> entry : c713750RsQ.LJIIIZ.entrySet()) {
                    if (entry.getValue() != null) {
                        second.setExtra(entry.getKey(), entry.getValue());
                    }
                }
                ToolsLogger.LIZ.LJII(C718060RzN.LIZIZ, "NativeCompileAddOrUpdateOperation", "resetData: " + second.LJIIJJI() + "us->" + second.LIZIZ() + "us");
                this.LIZLLL.getClass();
            }
        }
    }
}
