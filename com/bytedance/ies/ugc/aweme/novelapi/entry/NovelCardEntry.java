package com.bytedance.ies.ugc.aweme.novelapi.entry;

import X.AbstractC19403210ot;
import com.ss.android.ugc.aweme.profile.center.EntryIds;

/* loaded from: classes33.dex */
public final class NovelCardEntry extends AbstractC19403210ot {
    public static volatile NovelCardEntry LIZJ;

    public static NovelCardEntry LJFF() {
        if (LIZJ == null) {
            synchronized (NovelCardEntry.class) {
                if (LIZJ == null) {
                    LIZJ = new NovelCardEntry();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.profile.center.IEntryItem
    public final int getId() {
        return EntryIds.NOVEL.getValue();
    }
}
