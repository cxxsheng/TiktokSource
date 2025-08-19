package com.ss.android.ugc.aweme.closefriends.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@ABKey("audio_notes_max_record_duration")
/* loaded from: classes24.dex */
public final class MomentNotesAudioPublishMaxDurationExperiment {
    public static final MomentNotesAudioPublishMaxDurationExperiment INSTANCE = new MomentNotesAudioPublishMaxDurationExperiment();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(193));

    public final int maxDuration() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
