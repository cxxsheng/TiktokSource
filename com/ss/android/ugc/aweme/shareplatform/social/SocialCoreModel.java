package com.ss.android.ugc.aweme.shareplatform.social;

import X.C1HEQ;
import X.InterfaceC1081140e8D;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import kotlin.NotImplementedError;

/* loaded from: classes18.dex */
public final class SocialCoreModel extends ShareChannelModel {
    public final ChannelKey u = ChannelKey.IMCore;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return ShareChannelItem.class;
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }
}
