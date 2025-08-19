package com.ss.android.ugc.aweme.services.composer.editor;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ExternalTrackComposer implements Slab, Serializable {
    public List<ClipComposer> trackClips;
    public final String trackName;

    public final List<ClipComposer> getTrackClips() {
        return this.trackClips;
    }

    public final String getTrackName() {
        return this.trackName;
    }

    public final ClipComposer trackClip(Function1<? super ClipComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ClipComposer clipComposer = new ClipComposer();
        initTrackClips(clipComposer, init);
        return clipComposer;
    }

    public ExternalTrackComposer(String trackName) {
        Intrinsics.checkNotNullParameter(trackName, "trackName");
        this.trackName = trackName;
        this.trackClips = new ArrayList();
    }

    private final <T extends ClipComposer> T initTrackClips(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        this.trackClips.add(t2);
        return t2;
    }
}
