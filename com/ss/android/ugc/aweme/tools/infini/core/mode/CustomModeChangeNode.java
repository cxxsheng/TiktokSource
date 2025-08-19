package com.ss.android.ugc.aweme.tools.infini.core.mode;

import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class CustomModeChangeNode extends ModeChangeNode {
    public final String LIZLLL;
    public final ModeChangeNode.NodeType LJ;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final String LIZ() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.NodeType LIZLLL() {
        return this.LJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomModeChangeNode(ModeChangeChain chain, String name, ModeChangeNode.NodeType type) {
        super(chain);
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZLLL = name;
        this.LJ = type;
    }
}
