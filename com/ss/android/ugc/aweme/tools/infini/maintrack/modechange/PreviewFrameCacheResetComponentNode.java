package com.ss.android.ugc.aweme.tools.infini.maintrack.modechange;

import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC741680SwN;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeChain;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class PreviewFrameCacheResetComponentNode extends ModeChangeNode {
    public static final /* synthetic */ KProperty<Object>[] LJI;
    public final List<InterfaceC741680SwN> LIZLLL;
    public final String LJ;
    public final C680150QfK LJFF;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.NodeType LIZLLL() {
        return ModeChangeNode.NodeType.COMPONENT;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewFrameCacheResetComponentNode.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        LJI = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.ExecuteType LIZJ() {
        Iterator<InterfaceC741680SwN> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            ((InfiniWindowsPreviewApi) this.LJFF.getValue(this, LJI[0])).uN0(it.next(), this.LJ);
        }
        return ModeChangeNode.ExecuteType.CONTINUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PreviewFrameCacheResetComponentNode(ModeChangeChain chain, List<? extends InterfaceC741680SwN> packs, String from) {
        super(chain);
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(packs, "packs");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZLLL = packs;
        this.LJ = from;
        this.LJFF = C680170QfM.LIZ(chain.LIZIZ, InfiniWindowsPreviewApi.class);
    }
}
