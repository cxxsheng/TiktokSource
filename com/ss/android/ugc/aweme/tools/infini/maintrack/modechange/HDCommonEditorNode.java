package com.ss.android.ugc.aweme.tools.infini.maintrack.modechange;

import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC764380Trt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeChain;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class HDCommonEditorNode extends ModeChangeNode {
    public static final /* synthetic */ KProperty<Object>[] LJIIL;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final InfiniWindowsPreviewApi.PackFrom LJI;
    public final RenderChangeFrom LJII;
    public final boolean LJIIIIZZ;
    public final C680150QfK LJIIIZ;
    public final C680150QfK LJIIJ;
    public final C680160QfL LJIIJJI;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.NodeType LIZLLL() {
        return ModeChangeNode.NodeType.EDITOR;
    }

    public final CreationData LJ() {
        return (CreationData) this.LJIIIZ.getValue(this, LJIIL[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(HDCommonEditorNode.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(HDCommonEditorNode.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(HDCommonEditorNode.class, "operationTransferApi", "getOperationTransferApi()Lcom/ss/android/ugc/aweme/tools/infini/core/transfer/OperationTransferApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        LJIIL = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0055, code lost:
    
        r0 = kotlin.collections.CollectionsKt___CollectionsKt.first((java.util.List<? extends java.lang.Object>) r3.getData().getOriginDataList());
     */
    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode.ExecuteType LIZJ() {
        /*
            Method dump skipped, instructions count: 709
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.maintrack.modechange.HDCommonEditorNode.LIZJ():com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode$ExecuteType");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HDCommonEditorNode(ModeChangeChain chain, String targetPath, int i, int i2, InfiniWindowsPreviewApi.PackFrom packFrom, RenderChangeFrom changeFrom, boolean z) {
        super(chain);
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(targetPath, "targetPath");
        Intrinsics.checkNotNullParameter(packFrom, "packFrom");
        Intrinsics.checkNotNullParameter(changeFrom, "changeFrom");
        this.LIZLLL = targetPath;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = packFrom;
        this.LJII = changeFrom;
        this.LJIIIIZZ = z;
        this.LJIIIZ = C680170QfM.LIZ(chain.LIZIZ, CreationData.class);
        this.LJIIJ = C680170QfM.LIZ(chain.LIZIZ, InfiniWindowsPreviewApi.class);
        this.LJIIJJI = C680170QfM.LIZIZ(chain.LIZIZ, InterfaceC764380Trt.class);
    }
}
