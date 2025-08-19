package com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common;

import X.C1690660tzJ;
import X.C934320aJP;
import X.InterfaceC1653530t1Q;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder;
import kotlin.Pair;
import kotlin.TuplesKt;

/* loaded from: classes16.dex */
public class DynamicSimplePlayerViewHolder extends SimplePlayerViewHolder implements InterfaceC1653530t1Q {
    public DynamicSimplePlayerViewHolder() {
        throw null;
    }

    public String getLoadType() {
        return "unknown";
    }

    public final C934320aJP LIZIZ() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPageSelected() {
        super.onPageSelected();
    }

    @Override // com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onViewHolderUnSelected() {
        String aid;
        super.onViewHolderUnSelected();
        MutableLiveData<String> mutableLiveData = LIZIZ().d;
        Aweme aweme = this.a;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        mutableLiveData.setValue(aid);
    }

    @Override // com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void unBind() {
        String aid;
        super.unBind();
        MutableLiveData<String> mutableLiveData = LIZIZ().b;
        Aweme aweme = this.a;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        mutableLiveData.setValue(aid);
        LIZIZ().a.setValue(null);
        LIZIZ().c.setValue("");
        LIZIZ().d.setValue("");
        LIZIZ().b.setValue("");
        LIZIZ().e.setValue("");
        LIZIZ().f.setValue(TuplesKt.to("", -1));
    }

    @Override // com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void bind(Aweme aweme) {
        super.bind(aweme);
        LIZIZ().a.setValue(this.a);
    }

    @Override // com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void handlePauseP(C1690660tzJ c1690660tzJ) {
        String aid;
        super.handlePauseP(c1690660tzJ);
        MutableLiveData<String> mutableLiveData = LIZIZ().e;
        Aweme aweme = this.a;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        mutableLiveData.setValue(aid);
    }

    @Override // com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onViewHolderSelected(int i) {
        String aid;
        super.onViewHolderSelected(i);
        MutableLiveData<String> mutableLiveData = LIZIZ().c;
        Aweme aweme = this.a;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        mutableLiveData.setValue(aid);
    }

    @Override // com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void handleResumeP(C1690660tzJ c1690660tzJ) {
        String aid;
        int i;
        super.handleResumeP(c1690660tzJ);
        MutableLiveData<Pair<String, Integer>> mutableLiveData = LIZIZ().f;
        Aweme aweme = this.a;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        if (c1690660tzJ != null) {
            i = c1690660tzJ.LIZ;
        } else {
            i = -1;
        }
        mutableLiveData.setValue(TuplesKt.to(aid, Integer.valueOf(i)));
    }
}
