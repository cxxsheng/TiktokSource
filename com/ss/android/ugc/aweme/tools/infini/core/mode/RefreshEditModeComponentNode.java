package com.ss.android.ugc.aweme.tools.infini.core.mode;

import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC730580SeT;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class RefreshEditModeComponentNode extends ModeChangeNode {
    public static final /* synthetic */ KProperty<Object>[] LJ;
    public final C680150QfK LIZLLL;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.NodeType LIZLLL() {
        return ModeChangeNode.NodeType.COMPONENT;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RefreshEditModeComponentNode.class, "modeChangeApi", "getModeChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/core/mode/ModeChangeApi;", 0);
        Reflection.property1(propertyReference1Impl);
        LJ = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.ExecuteType LIZJ() {
        InterfaceC730580SeT interfaceC730580SeT = (InterfaceC730580SeT) this.LIZLLL.getValue(this, LJ[0]);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefreshEditModeComponentNode_");
        sb.append(this.LIZ.LIZ);
        interfaceC730580SeT.El0(null, StringBuilderCache.release(sb));
        return ModeChangeNode.ExecuteType.CONTINUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefreshEditModeComponentNode(ModeChangeChain chain) {
        super(chain);
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.LIZLLL = C680170QfM.LIZ(chain.LIZIZ, InterfaceC730580SeT.class);
    }
}
