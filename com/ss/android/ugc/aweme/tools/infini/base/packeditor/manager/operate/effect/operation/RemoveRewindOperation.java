package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class RemoveRewindOperation extends BaseOperation {
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrack nLETrackLJJJJI = nleModel.LJJJJI("RewindTrackType", "VIDEO");
        if (nLETrackLJJJJI != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" 1.remove  reverseVideoTrack ");
            sb.append(nLETrackLJJJJI.getUUID());
            LJFF(StringBuilderCache.release(sb));
            nleModel.LJJLIIIJLLLLLLLZ(nLETrackLJJJJI);
        }
        NLETrack nLETrackLJJJJI2 = nleModel.LJJJJI("RewindTrackType", "AUDIO");
        if (nLETrackLJJJJI2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" 1.remove  reverseAudioTrack ");
            sb2.append(nLETrackLJJJJI2.getUUID());
            LJFF(StringBuilderCache.release(sb2));
            nleModel.LJJLIIIJLLLLLLLZ(nLETrackLJJJJI2);
        }
    }
}
