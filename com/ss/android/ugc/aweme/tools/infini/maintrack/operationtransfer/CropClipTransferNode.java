package com.ss.android.ugc.aweme.tools.infini.maintrack.operationtransfer;

import X.InterfaceC732090Sgu;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.transfer.OperationTransferChain;
import com.ss.android.ugc.aweme.tools.infini.core.transfer.OperationTransferNode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class CropClipTransferNode extends OperationTransferNode {
    public ClipCropDecoration LJFF;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.transfer.OperationTransferNode
    public final OperationTransferNode.NodeType LJ() {
        return OperationTransferNode.NodeType.CLIP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CropClipTransferNode(OperationTransferChain chain) {
        super(chain);
        Intrinsics.checkNotNullParameter(chain, "chain");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.transfer.OperationTransferNode
    public final OperationTransferNode.ExecuteType LIZJ(String oldClipId) {
        ClipCropDecoration clipCropDecorationLJJJ;
        Intrinsics.checkNotNullParameter(oldClipId, "oldClipId");
        InterfaceC732090Sgu interfaceC732090SguLIZLLL = LIZLLL(oldClipId);
        if (interfaceC732090SguLIZLLL != null) {
            clipCropDecorationLJJJ = interfaceC732090SguLIZLLL.LJJJ();
        } else {
            clipCropDecorationLJJJ = null;
        }
        this.LJFF = clipCropDecorationLJJJ;
        return OperationTransferNode.ExecuteType.CONTINUE;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.transfer.OperationTransferNode
    public final OperationTransferNode.ExecuteType LJFF(String newClipId) {
        Intrinsics.checkNotNullParameter(newClipId, "newClipId");
        InterfaceC732090Sgu interfaceC732090SguLIZLLL = LIZLLL(newClipId);
        ClipCropDecoration clipCropDecoration = this.LJFF;
        if (clipCropDecoration != null && interfaceC732090SguLIZLLL != null) {
            interfaceC732090SguLIZLLL.LJJIIZ(clipCropDecoration);
        }
        return OperationTransferNode.ExecuteType.CONTINUE;
    }
}
