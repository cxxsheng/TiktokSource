package com.ss.android.ugc.aweme.tools.infini.maintrack.modechange;

import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC716520Rwt;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeChain;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import dmt.av.video.editorfactory.VEVideoEditor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class PreviewLoopResetComponentNode extends ModeChangeNode {
    public static final /* synthetic */ KProperty<Object>[] LJI;
    public final String LIZLLL;
    public final C680150QfK LJ;
    public final C680160QfL LJFF;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.NodeType LIZLLL() {
        return ModeChangeNode.NodeType.COMPONENT;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewLoopResetComponentNode.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PreviewLoopResetComponentNode.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/aweme/shortvideo/preview/EditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        LJI = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.ExecuteType LIZJ() {
        VEVideoEditor vEVideoEditorSA;
        C680150QfK c680150QfK = this.LJ;
        KProperty<?>[] kPropertyArr = LJI;
        ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[0])).Mc0(((InfiniWindowsPreviewApi) this.LJ.getValue(this, kPropertyArr[0])).YT(), this.LIZLLL);
        InterfaceC716520Rwt interfaceC716520Rwt = (InterfaceC716520Rwt) this.LJFF.getValue(this, kPropertyArr[1]);
        if (interfaceC716520Rwt != null && (vEVideoEditorSA = interfaceC716520Rwt.sA()) != null) {
            vEVideoEditorSA.LJJ().LJIIL(true);
        }
        return ModeChangeNode.ExecuteType.CONTINUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewLoopResetComponentNode(ModeChangeChain chain) {
        super(chain);
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.LIZLLL = "aigc_sync";
        this.LJ = C680170QfM.LIZ(chain.LIZIZ, InfiniWindowsPreviewApi.class);
        this.LJFF = C680170QfM.LIZIZ(chain.LIZIZ, InterfaceC716520Rwt.class);
    }
}
