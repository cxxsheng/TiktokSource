package com.ss.android.ugc.aweme.tools.infini.maintrack.modechange;

import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeChain;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class ThumbDeleteEditorNode extends ModeChangeNode {
    public static final /* synthetic */ KProperty<Object>[] LJI;
    public final InterfaceC741680SwN LIZLLL;
    public final C680150QfK LJ;
    public final C680150QfK LJFF;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.NodeType LIZLLL() {
        return ModeChangeNode.NodeType.EDITOR;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ThumbDeleteEditorNode.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ThumbDeleteEditorNode.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        LJI = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.ExecuteType LIZJ() {
        Ref.IntRef intRef = new Ref.IntRef();
        C680150QfK c680150QfK = this.LJFF;
        KProperty<?>[] kPropertyArr = LJI;
        intRef.element = ((InterfaceC756950Tfu) c680150QfK.getValue(this, kPropertyArr[1])).LJJIJLIJ().indexOf(this.LIZLLL);
        ((InfiniWindowsPreviewApi) this.LJ.getValue(this, kPropertyArr[0])).K81(InfiniWindowsPreviewApi.PackFrom.THUMB_SWAP_DELETE, true, true, new ALambdaS482S0200000_9(this, intRef, 253));
        return ModeChangeNode.ExecuteType.CONTINUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThumbDeleteEditorNode(ModeChangeChain chain, InterfaceC741680SwN pack) {
        super(chain);
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(pack, "pack");
        this.LIZLLL = pack;
        this.LJ = C680170QfM.LIZ(chain.LIZIZ, InfiniWindowsPreviewApi.class);
        this.LJFF = C680170QfM.LIZ(chain.LIZIZ, InterfaceC756950Tfu.class);
    }
}
