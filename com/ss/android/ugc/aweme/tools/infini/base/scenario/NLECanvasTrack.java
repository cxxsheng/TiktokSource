package com.ss.android.ugc.aweme.tools.infini.base.scenario;

import Y.AComparatorS71S0000000_18;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipEnableDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasTrack;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class NLECanvasTrack extends CanvasTrack {
    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasTrack
    /* renamed from: getClipList */
    public List<NLECanvasClip> mo982getClipList() {
        ArrayList<CanvasClip> clipList = getClipList();
        Intrinsics.checkNotNull(clipList, "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip>");
        return clipList;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasTrack
    public void sortByTime() {
        ArrayList<CanvasClip> clipList = getClipList();
        if (clipList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(clipList, new AComparatorS71S0000000_18(9));
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasTrack
    public int getDuration() {
        int duration;
        int i = 0;
        for (CanvasClip canvasClip : mo982getClipList()) {
            ClipEnableDecoration clipEnableDecoration = (ClipEnableDecoration) canvasClip.getDecoration(ClipEnableDecoration.class);
            if (clipEnableDecoration != null && !clipEnableDecoration.getEnableValue()) {
                duration = 0;
            } else {
                ClipTrimDecoration clipTrimDecoration = (ClipTrimDecoration) canvasClip.getDecoration(ClipTrimDecoration.class);
                if (clipTrimDecoration != null) {
                    duration = (int) clipTrimDecoration.getTrimDuration();
                } else {
                    duration = canvasClip.getDuration();
                }
            }
            i += duration;
        }
        return i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLECanvasTrack(ArrayList<CanvasClip> clipList, String uuid) {
        super(clipList, uuid);
        Intrinsics.checkNotNullParameter(clipList, "clipList");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }
}
