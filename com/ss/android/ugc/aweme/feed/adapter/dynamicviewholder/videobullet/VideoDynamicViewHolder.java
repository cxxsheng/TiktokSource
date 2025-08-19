package com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.videobullet;

import X.C1690660tzJ;
import X.C934320aJP;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public class VideoDynamicViewHolder extends VideoViewHolder {
    public final VideoViewHolderProducerParams k4;
    public FrameLayout l4;
    public final Lazy m4;

    public final C934320aJP LJLJI() {
        return (C934320aJP) this.m4.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public void LJJIZ() {
        super.LJJIZ();
        this.l4 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id.gqt);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onViewHolderUnSelected() {
        String aid;
        super.onViewHolderUnSelected();
        MutableLiveData<String> mutableLiveData = LJLJI().d;
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        mutableLiveData.setValue(aid);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void unBind() throws JSONException {
        String aid;
        super.unBind();
        MutableLiveData<String> mutableLiveData = LJLJI().b;
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        mutableLiveData.setValue(aid);
        LJLJI().a.setValue(null);
        LJLJI().c.setValue("");
        LJLJI().d.setValue("");
        LJLJI().b.setValue("");
        LJLJI().e.setValue("");
        LJLJI().f.setValue(TuplesKt.to("", -1));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void bind(Aweme aweme) {
        super.bind(aweme);
        LJLJI().a.setValue(this.mAweme);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoDynamicViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.k4 = params;
        this.m4 = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 666));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void handlePauseP(C1690660tzJ c1690660tzJ) {
        String aid;
        super.handlePauseP(c1690660tzJ);
        MutableLiveData<String> mutableLiveData = LJLJI().e;
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        mutableLiveData.setValue(aid);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onViewHolderSelected(int i) {
        String aid;
        super.onViewHolderSelected(i);
        MutableLiveData<String> mutableLiveData = LJLJI().c;
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        mutableLiveData.setValue(aid);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void handleResumeP(C1690660tzJ c1690660tzJ) {
        String aid;
        int i;
        super.handleResumeP(c1690660tzJ);
        MutableLiveData<Pair<String, Integer>> mutableLiveData = LJLJI().f;
        Aweme aweme = this.mAweme;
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
