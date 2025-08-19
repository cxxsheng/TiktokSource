package com.ss.android.ugc.aweme.tools.infini.base.scenario.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes11.dex */
public abstract class CanvasTrack implements Serializable {
    public final ArrayList<CanvasClip> clipList;
    public final String uuid;

    public abstract int getDuration();

    public abstract void sortByTime();

    public final ArrayList<CanvasClip> getClipList() {
        return this.clipList;
    }

    public final String getUUid() {
        return this.uuid;
    }

    /* renamed from: getClipList, reason: collision with other method in class */
    public List<CanvasClip> mo982getClipList() {
        return this.clipList;
    }

    public final Iterator<CanvasClip> getClipIterator() {
        Iterator<CanvasClip> it = this.clipList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        return it;
    }

    public final boolean removeClip(String clipId) {
        CanvasClip next;
        Intrinsics.checkNotNullParameter(clipId, "clipId");
        Iterator<CanvasClip> it = this.clipList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getUuid(), clipId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return TypeIntrinsics.asMutableCollection(this.clipList).remove(next);
    }

    public final void addClip(int i, CanvasClip canvasClip) {
        Intrinsics.checkNotNullParameter(canvasClip, "canvasClip");
        this.clipList.add(i, canvasClip);
    }

    public CanvasTrack(ArrayList<CanvasClip> clipList, String uuid) {
        Intrinsics.checkNotNullParameter(clipList, "clipList");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.clipList = clipList;
        this.uuid = uuid;
    }
}
