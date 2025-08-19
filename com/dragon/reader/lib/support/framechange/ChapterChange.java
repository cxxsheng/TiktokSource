package com.dragon.reader.lib.support.framechange;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes43.dex */
public class ChapterChange extends IFrameChange {
    public final IChapterChange LIZJ;

    public ChapterChange() {
        this(null, false, 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterChange(IChapterChange iChapterChange, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        super((i & 2) != 0 ? true : z, true);
        iChapterChange = (i & 1) != 0 ? new EmptyReason() : iChapterChange;
        this.LIZJ = iChapterChange;
    }
}
