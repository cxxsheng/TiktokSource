package com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder;

import X.C1690660tzJ;
import X.InterfaceC1653600t1X;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicSimplePlayerViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes16.dex */
public class BulletSimplePlayerViewHolder extends DynamicSimplePlayerViewHolder {
    public InterfaceC1653600t1X c;
    public InterfaceC1653600t1X d;

    public BulletSimplePlayerViewHolder() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return 18;
    }

    @Override // com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onRecycle() {
        IFeedViewHolder.CC.$default$onRecycle(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicSimplePlayerViewHolder, com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        super.onViewHolderUnSelected();
        if (this.c == null) {
        } else {
            throw null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicSimplePlayerViewHolder, com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() {
        super.unBind();
        InterfaceC1653600t1X interfaceC1653600t1X = this.d;
        if (interfaceC1653600t1X != null) {
            interfaceC1653600t1X.unBind();
        }
        InterfaceC1653600t1X interfaceC1653600t1X2 = this.c;
        if (interfaceC1653600t1X2 != null) {
            interfaceC1653600t1X2.unBind();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicSimplePlayerViewHolder, com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        super.handlePauseP(c1690660tzJ);
        if (this.c == null) {
        } else {
            throw null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicSimplePlayerViewHolder, com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        super.handleResumeP(c1690660tzJ);
        if (this.c == null) {
        } else {
            throw null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicSimplePlayerViewHolder, com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        super.onViewHolderSelected(i);
        if (this.c == null) {
        } else {
            throw null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicSimplePlayerViewHolder, com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        InterfaceC1653600t1X callback;
        super.bind(aweme);
        IBulletHolderProviderFactory iBulletHolderProviderFactoryLJI = BulletHolderManager.LJI(aweme);
        this.d = this.c;
        if (iBulletHolderProviderFactoryLJI != null) {
            callback = iBulletHolderProviderFactoryLJI.getCallback();
        } else {
            callback = null;
        }
        this.c = callback;
        if (callback == null) {
        } else {
            throw null;
        }
    }
}
