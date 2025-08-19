package com.ss.android.ugc.aweme.enterprise.profile.card;

import X.AbstractC19403210ot;
import com.ss.android.ugc.aweme.profile.center.EntryIds;

/* loaded from: classes33.dex */
public final class EnterpriseCardEntry extends AbstractC19403210ot {
    public static volatile EnterpriseCardEntry LIZJ;

    public static EnterpriseCardEntry LJFF() {
        if (LIZJ == null) {
            synchronized (EnterpriseCardEntry.class) {
                if (LIZJ == null) {
                    LIZJ = new EnterpriseCardEntry();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.profile.center.IEntryItem
    public final int getId() {
        return EntryIds.ENTERPRISE.getValue();
    }
}
