package com.ss.android.ugc.aweme.tools.infini.subtitle;

import X.C1374200lkt;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@ABKey("select_audio_track_subtitles")
/* loaded from: classes24.dex */
public final class SelectAudioTrackSubtitles {

    @Group(isDefault = true)
    public static final C1374200lkt LIZ = new C1374200lkt(false, 1, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(717));

    public static C1374200lkt LIZ() {
        return (C1374200lkt) LIZIZ.getValue();
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (LIZ().LIZIZ() && EnableEditKitAudio.LIZ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ() {
        if (LIZ().LIZIZ() && LIZ().LIZJ() == 2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        if (LIZ().LIZIZ() && LIZ().LIZJ() == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJ() {
        if (LIZLLL() && LIZ().LIZLLL()) {
            return true;
        }
        return false;
    }
}
