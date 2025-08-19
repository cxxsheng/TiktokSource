package com.ss.android.ugc.aweme.tools.infini.maintrack.operationtransfer;

import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAiCommonData;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.transfer.OperationTransferChain;
import com.ss.android.ugc.aweme.tools.infini.core.transfer.OperationTransferNode;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TransformTransferNode extends OperationTransferNode {
    public ClipTransformDecoration LJFF;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.transfer.OperationTransferNode
    public final OperationTransferNode.NodeType LJ() {
        return OperationTransferNode.NodeType.CLIP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransformTransferNode(OperationTransferChain chain) {
        super(chain);
        Intrinsics.checkNotNullParameter(chain, "chain");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.transfer.OperationTransferNode
    public final OperationTransferNode.ExecuteType LIZJ(String oldClipId) {
        ClipTransformDecoration clipTransformDecorationLJIL;
        Intrinsics.checkNotNullParameter(oldClipId, "oldClipId");
        InterfaceC732090Sgu interfaceC732090SguLIZLLL = LIZLLL(oldClipId);
        if (interfaceC732090SguLIZLLL != null) {
            clipTransformDecorationLJIL = interfaceC732090SguLIZLLL.LJIL();
        } else {
            clipTransformDecorationLJIL = null;
        }
        this.LJFF = clipTransformDecorationLJIL;
        return OperationTransferNode.ExecuteType.CONTINUE;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.transfer.OperationTransferNode
    public final OperationTransferNode.ExecuteType LJFF(String newClipId) {
        float scale;
        float scale2;
        InfiniAiCommonData aiCommonData;
        Intrinsics.checkNotNullParameter(newClipId, "newClipId");
        InterfaceC732090Sgu interfaceC732090SguLIZLLL = LIZLLL(newClipId);
        Float fValueOf = null;
        Iterator<InterfaceC741680SwN> it = ((InterfaceC756950Tfu) this.LIZJ.getValue(this, OperationTransferNode.LJ[0])).LJJIJLIJ().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InterfaceC741680SwN next = it.next();
            Iterator<InterfaceC732090Sgu> it2 = next.getEditor().LJIIJ().LLJ().iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(it2.next().LJJIJIIJI(), newClipId)) {
                    InfiniPackData data = next.getData();
                    if (data != null && (aiCommonData = data.getAiCommonData()) != null) {
                        fValueOf = Float.valueOf(aiCommonData.getCropScale());
                    }
                }
            }
        }
        ClipTransformDecoration clipTransformDecoration = this.LJFF;
        if (clipTransformDecoration != null && interfaceC732090SguLIZLLL != null) {
            float transX = clipTransformDecoration.getTransX();
            float transY = clipTransformDecoration.getTransY();
            if (!Intrinsics.areEqual(fValueOf, 0.0f) && fValueOf != null) {
                scale = clipTransformDecoration.getScale() / fValueOf.floatValue();
            } else {
                scale = clipTransformDecoration.getScale();
            }
            if (!Intrinsics.areEqual(fValueOf, 0.0f) && fValueOf != null) {
                scale2 = clipTransformDecoration.getFitScale() / fValueOf.floatValue();
            } else {
                scale2 = clipTransformDecoration.getScale();
            }
            interfaceC732090SguLIZLLL.LJIILJJIL(transX, transY, scale, scale2, clipTransformDecoration.getRotation());
        }
        return OperationTransferNode.ExecuteType.CONTINUE;
    }
}
