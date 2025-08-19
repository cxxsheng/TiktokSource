package com.ss.android.ugc.aweme.tools.infini.maintrack.modechange;

import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeChain;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class ThumbMoveEditorNode extends ModeChangeNode {
    public static final /* synthetic */ KProperty<Object>[] LJIIIZ;
    public final InterfaceC741680SwN LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final boolean LJI;
    public final C680150QfK LJII;
    public final C680150QfK LJIIIIZZ;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.NodeType LIZLLL() {
        return ModeChangeNode.NodeType.EDITOR;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.ExecuteType LIZJ() {
        ((InfiniWindowsPreviewApi) this.LJII.getValue(this, LJIIIZ[0])).K81(InfiniWindowsPreviewApi.PackFrom.THUMB_SWAP_END, true, this.LJI, new ALambdaS902S0100000_18(this, 711));
        return ModeChangeNode.ExecuteType.CONTINUE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ThumbMoveEditorNode.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ThumbMoveEditorNode.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        LJIIIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThumbMoveEditorNode(ModeChangeChain chain, InterfaceC741680SwN targetPack, int i, int i2, boolean z) {
        super(chain);
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(targetPack, "targetPack");
        this.LIZLLL = targetPack;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = z;
        this.LJII = C680170QfM.LIZ(chain.LIZIZ, InfiniWindowsPreviewApi.class);
        this.LJIIIIZZ = C680170QfM.LIZ(chain.LIZIZ, InterfaceC756950Tfu.class);
    }
}
