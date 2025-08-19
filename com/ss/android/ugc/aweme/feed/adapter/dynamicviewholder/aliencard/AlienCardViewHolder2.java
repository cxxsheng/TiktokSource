package com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.aliencard;

import X.C1675600tb1;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletSimplePlayerViewHolder;
import java.util.Set;

/* loaded from: classes16.dex */
public final class AlienCardViewHolder2 extends BulletSimplePlayerViewHolder {
    public AlienCardViewHolder2() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicSimplePlayerViewHolder, X.InterfaceC1653530t1Q
    public final String getLoadType() {
        return "unknown";
    }

    @Override // com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final boolean enableVideoPlay() {
        Set<String> set = C1675600tb1.LIZ;
        if (this.a == null) {
            return false;
        }
        return true;
    }
}
