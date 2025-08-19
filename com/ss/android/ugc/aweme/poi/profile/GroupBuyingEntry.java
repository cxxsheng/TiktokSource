package com.ss.android.ugc.aweme.poi.profile;

import X.AbstractC19403210ot;
import com.ss.android.ugc.aweme.profile.center.EntryIds;

/* loaded from: classes33.dex */
public final class GroupBuyingEntry extends AbstractC19403210ot {
    public static volatile GroupBuyingEntry LIZJ;

    public static GroupBuyingEntry LJFF() {
        if (LIZJ == null) {
            synchronized (GroupBuyingEntry.class) {
                if (LIZJ == null) {
                    LIZJ = new GroupBuyingEntry();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.profile.center.IEntryItem
    public final int getId() {
        return EntryIds.GROUP_BUYING.getValue();
    }
}
