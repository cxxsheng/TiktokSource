package com.ss.android.ugc.aweme.tools.infini.binding;

import X.C1G59;
import X.C433200Grz;
import X.C712030Rpe;
import X.InterfaceC741680SwN;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding;
import com.ss.android.ugc.aweme.utils.VeDiffInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ReadTextBinding extends BaseDataBinding {
    public final ObjectContainer a;
    public final DataBindingBizType b;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void GK(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        Intrinsics.checkNotNullParameter(pack, "pack");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding
    public final void LIZIZ(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void wS(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        Intrinsics.checkNotNullParameter(pack, "pack");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final DataBindingBizType getBizType() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public ReadTextBinding(ObjectContainer diContainer) {
        DataBindingBizType bizType = DataBindingBizType.TYPE_READ_TEXT;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        this.a = diContainer;
        this.b = bizType;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding
    public final void LIZ(InterfaceC741680SwN pack, String scene) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(scene, "scene");
        INLEMusicEditorRuntime iNLEMusicEditorRuntimeLJIIJJI = pack.getEditor().LJIIJJI();
        NLEModel nLEModelLJIIIZ = pack.getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        iNLEMusicEditorRuntimeLJIIJJI.LJFF(nLEModelLJIIIZ);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void ZI0(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        String uuid;
        Intrinsics.checkNotNullParameter(pack, "pack");
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                NLETrack nLETrackLJJLIIIJJIZ = pack.getEditor().LIZ.LJIIIZ().LJJLIIIJJIZ(((VeDiffInfo) it.next()).getTrackId());
                if (nLETrackLJJLIIIJJIZ != null) {
                    C712030Rpe.LJIL(nLETrackLJJLIIIJJIZ, "TEXT_SPEAK");
                }
                C433200Grz c433200Grz = C433200Grz.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ReadTextBinding onAdd readTextTrack：");
                if (nLETrackLJJLIIIJJIZ != null) {
                    uuid = nLETrackLJJLIIIJJIZ.getUUID();
                } else {
                    uuid = null;
                }
                sb.append(uuid);
                C1G59.LIZJ(c433200Grz, StringBuilderCache.release(sb));
            }
        }
    }
}
