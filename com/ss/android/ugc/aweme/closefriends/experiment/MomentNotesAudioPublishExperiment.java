package com.ss.android.ugc.aweme.closefriends.experiment;

import X.C8284035j;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@ABKey("enable_publish_audio_notes_moment")
/* loaded from: classes24.dex */
public final class MomentNotesAudioPublishExperiment {
    public static final MomentNotesAudioPublishExperiment INSTANCE = new MomentNotesAudioPublishExperiment();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(192));

    public final boolean isEnabled() {
        if (C8284035j.LIZ() && ((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
