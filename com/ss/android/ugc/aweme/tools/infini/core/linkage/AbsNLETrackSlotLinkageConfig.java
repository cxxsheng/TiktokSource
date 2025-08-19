package com.ss.android.ugc.aweme.tools.infini.core.linkage;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import java.util.Set;

/* loaded from: classes10.dex */
public abstract class AbsNLETrackSlotLinkageConfig {
    public void LIZ() {
    }

    public abstract void LIZIZ(NLETrack nLETrack, NLETrack nLETrack2, Set<? extends NLETrackSlot> set, NLEModel nLEModel);

    public abstract void LIZJ(NLETrackSlot nLETrackSlot, NLETrackSlot nLETrackSlot2, Set<? extends NLETrackSlot> set, NLEModel nLEModel, NLELinkageChangeType nLELinkageChangeType, String str);

    public abstract Set LIZLLL(NLEModel nLEModel, NLETrackSlot nLETrackSlot);

    public abstract Set<NLETrackSlot> LJ(NLETrack nLETrack, NLEModel nLEModel);
}
