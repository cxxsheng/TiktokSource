package com.bytedance.android.livesdk.message.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MusicPanelKt {
    public static final boolean isDangerousCopyrightSong(MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(musicPanel, "<this>");
        List<Integer> listLJ = musicPanel.getMusic().LJ();
        if (listLJ != null) {
            return listLJ.contains(5);
        }
        return false;
    }

    public static final boolean isDangerousCopyrightSong(KtvMusic ktvMusic) {
        Intrinsics.checkNotNullParameter(ktvMusic, "<this>");
        List<Integer> listLJ = ktvMusic.LJ();
        if (listLJ != null) {
            return listLJ.contains(5);
        }
        return false;
    }
}
