package com.ss.android.ugc.aweme.tools.infini.maintrack.operationtransfer;

import X.C1020003s3;
import X.InterfaceC732090Sgu;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipGenericTemplateDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.transfer.OperationTransferChain;
import com.ss.android.ugc.aweme.tools.infini.core.transfer.OperationTransferNode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class RecommendMaterialIdTransferNode extends OperationTransferNode {
    public String LJFF;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.transfer.OperationTransferNode
    public final OperationTransferNode.NodeType LJ() {
        return OperationTransferNode.NodeType.CLIP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendMaterialIdTransferNode(OperationTransferChain chain) {
        super(chain);
        Intrinsics.checkNotNullParameter(chain, "chain");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.transfer.OperationTransferNode
    public final OperationTransferNode.ExecuteType LIZJ(String oldClipId) {
        ClipGenericTemplateDecoration clipGenericTemplateDecorationLJIILIIL;
        Intrinsics.checkNotNullParameter(oldClipId, "oldClipId");
        InterfaceC732090Sgu interfaceC732090SguLIZLLL = LIZLLL(oldClipId);
        String recommendMaterialId = null;
        if (interfaceC732090SguLIZLLL != null && (clipGenericTemplateDecorationLJIILIIL = interfaceC732090SguLIZLLL.LJIILIIL()) != null) {
            recommendMaterialId = clipGenericTemplateDecorationLJIILIIL.getRecommendMaterialId();
        }
        this.LJFF = recommendMaterialId;
        return OperationTransferNode.ExecuteType.CONTINUE;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.transfer.OperationTransferNode
    public final OperationTransferNode.ExecuteType LJFF(String newClipId) {
        Intrinsics.checkNotNullParameter(newClipId, "newClipId");
        InterfaceC732090Sgu interfaceC732090SguLIZLLL = LIZLLL(newClipId);
        if (!C1020003s3.LIZIZ(this.LJFF) && interfaceC732090SguLIZLLL != null) {
            String str = this.LJFF;
            Intrinsics.checkNotNull(str);
            interfaceC732090SguLIZLLL.LJIJI(str, "RecommendMaterialIdTransferNode");
        }
        return OperationTransferNode.ExecuteType.CONTINUE;
    }
}
