package com.ss.android.ugc.aweme.miniapp_impl.landingpage.profile_card;

import X.AbstractC19403210ot;
import com.ss.android.ugc.aweme.profile.center.EntryIds;

/* loaded from: classes33.dex */
public final class MiniAppEntry extends AbstractC19403210ot {
    public static volatile MiniAppEntry LIZJ;

    public static MiniAppEntry LJFF() {
        if (LIZJ == null) {
            synchronized (MiniAppEntry.class) {
                if (LIZJ == null) {
                    LIZJ = new MiniAppEntry();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.profile.center.IEntryItem
    public final int getId() {
        return EntryIds.MINI_APP.getValue();
    }
}
