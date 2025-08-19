package com.ss.android.ugc.aweme.tools.infini.maintrack.modechange;

import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeChain;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class ThumbAddEditorNode extends ModeChangeNode {
    public static final /* synthetic */ KProperty<Object>[] LJIIIZ;
    public final InfiniComposer LIZLLL;
    public final InterfaceC741680SwN LJ;
    public final Function0<Unit> LJFF;
    public final C680150QfK LJI;
    public final C680150QfK LJII;
    public final C680150QfK LJIIIIZZ;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.NodeType LIZLLL() {
        return ModeChangeNode.NodeType.EDITOR;
    }

    public final CreationData LJ() {
        return (CreationData) this.LJII.getValue(this, LJIIIZ[1]);
    }

    public final InterfaceC756950Tfu LJFF() {
        return (InterfaceC756950Tfu) this.LJIIIIZZ.getValue(this, LJIIIZ[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ThumbAddEditorNode.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ThumbAddEditorNode.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ThumbAddEditorNode.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl3);
        LJIIIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.ExecuteType LIZJ() {
        InfiniComposer infiniComposer = this.LIZLLL;
        if (infiniComposer != null) {
            C680150QfK c680150QfK = this.LJI;
            KProperty<?>[] kPropertyArr = LJIIIZ;
            ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[0])).K81(InfiniWindowsPreviewApi.PackFrom.THUMB_ALBUM_START, true, ((InfiniWindowsPreviewApi) this.LJI.getValue(this, kPropertyArr[0])).isPlaying(), new ALambdaS491S0200000_18(infiniComposer, this, ReportExperiment.MASK_REPORT));
        }
        return ModeChangeNode.ExecuteType.CONTINUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThumbAddEditorNode(ModeChangeChain chain, InfiniComposer composer, InterfaceC741680SwN interfaceC741680SwN, Function0<Unit> function0) {
        super(chain);
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(composer, "composer");
        this.LIZLLL = composer;
        this.LJ = interfaceC741680SwN;
        this.LJFF = function0;
        this.LJI = C680170QfM.LIZ(chain.LIZIZ, InfiniWindowsPreviewApi.class);
        this.LJII = C680170QfM.LIZ(chain.LIZIZ, CreationData.class);
        this.LJIIIIZZ = C680170QfM.LIZ(chain.LIZIZ, InterfaceC756950Tfu.class);
    }
}
