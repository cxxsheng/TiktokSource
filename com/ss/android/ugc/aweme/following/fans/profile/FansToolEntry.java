package com.ss.android.ugc.aweme.following.fans.profile;

import X.AbstractC19403210ot;
import com.ss.android.ugc.aweme.profile.center.EntryIds;

/* loaded from: classes33.dex */
public final class FansToolEntry extends AbstractC19403210ot {
    public static volatile FansToolEntry LIZJ;

    public static FansToolEntry LJFF() {
        if (LIZJ == null) {
            synchronized (FansToolEntry.class) {
                if (LIZJ == null) {
                    LIZJ = new FansToolEntry();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.profile.center.IEntryItem
    public final int getId() {
        return EntryIds.FANS_TOOL.getValue();
    }
}
