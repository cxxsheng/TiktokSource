package com.ss.android.ugc.aweme.music.model;

import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicModelChartMergeHelper {
    public static List LIZIZ(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MDMediaStruct mainMedia = ((FoldMediaStruct) it.next()).getMainMedia();
            if (mainMedia != null) {
                arrayList.add(mainMedia);
            }
        }
        return arrayList;
    }

    public static boolean LIZ(FoldMediaStruct foldMediaStruct, FoldMediaStruct foldMediaStruct2) {
        MDMediaStruct mainMedia;
        MDMediaStruct mainMedia2 = foldMediaStruct.getMainMedia();
        if (mainMedia2 != null && mainMedia2.getMusic() != null && (mainMedia = foldMediaStruct2.getMainMedia()) != null && mainMedia.getMusic() != null) {
            MDMediaStruct mainMedia3 = foldMediaStruct.getMainMedia();
            Intrinsics.checkNotNull(mainMedia3);
            MDMusic music = mainMedia3.getMusic();
            Intrinsics.checkNotNull(music);
            String str = music.mid;
            MDMediaStruct mainMedia4 = foldMediaStruct2.getMainMedia();
            Intrinsics.checkNotNull(mainMedia4);
            MDMusic music2 = mainMedia4.getMusic();
            Intrinsics.checkNotNull(music2);
            return Intrinsics.areEqual(str, music2.mid);
        }
        return false;
    }
}
