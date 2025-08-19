package com.ss.android.ugc.aweme.commercialize.profile.impl;

import X.AbstractC19403210ot;
import com.ss.android.ugc.aweme.profile.center.EntryIds;

/* loaded from: classes33.dex */
public final class DouPluCardEntry extends AbstractC19403210ot {
    public static volatile DouPluCardEntry LIZJ;

    public static DouPluCardEntry LJFF() {
        if (LIZJ == null) {
            synchronized (DouPluCardEntry.class) {
                if (LIZJ == null) {
                    LIZJ = new DouPluCardEntry();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.profile.center.IEntryItem
    public final int getId() {
        return EntryIds.DOU_PLUS_V2.getValue();
    }
}
