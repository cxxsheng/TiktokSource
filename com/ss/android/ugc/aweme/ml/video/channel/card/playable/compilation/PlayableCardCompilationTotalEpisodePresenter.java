package com.ss.android.ugc.aweme.ml.video.channel.card.playable.compilation;

import X.C0YXE;
import X.C1699130uCy;
import Y.AObjectS159S0100000_21;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter;
import com.ss.ugc.aweme.LVideoBriefStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS852S0100000_21;

/* loaded from: classes15.dex */
public final class PlayableCardCompilationTotalEpisodePresenter extends MLVideoChannelBaseQPresenter {
    public final Lazy h;
    public final AObjectS159S0100000_21 i;

    public PlayableCardCompilationTotalEpisodePresenter() {
        super(null);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 783));
        this.i = new AObjectS159S0100000_21(this, 316);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QArchLiveData<Pair<String, Boolean>> qArchLiveData;
        super.onUnBind();
        C0YXE c0yxe = (C0YXE) this.h.getValue();
        if (c0yxe != null && (qArchLiveData = c0yxe.g) != null) {
            qArchLiveData.removeObserver(this.i);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        LVideoBriefStruct lVideoBriefStruct;
        Aweme awemeU;
        Aweme awemeU2;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        QArchLiveData<Pair<String, Boolean>> qArchLiveData;
        super.onBind(qModel);
        Aweme awemeU3 = U();
        if (awemeU3 != null) {
            lVideoBriefStruct = awemeU3.lvideoBrief;
        } else {
            lVideoBriefStruct = null;
        }
        if (lVideoBriefStruct != null || (((awemeU = U()) != null && !awemeU.isMixAweme()) || ((awemeU2 = U()) != null && !C1699130uCy.LJ(awemeU2)))) {
            getQuery().find(R.id.euv).gone();
            return;
        }
        Aweme awemeU4 = U();
        if (awemeU4 != null && (mixInfo = awemeU4.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null) {
            long j = mixStatisStruct.updatedToEpisode;
            Query queryFind = getQuery().find(R.id.euv);
            queryFind.visible();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("共 ");
            sb.append(j);
            sb.append(" 集");
            queryFind.text(StringBuilderCache.release(sb));
            C0YXE c0yxe = (C0YXE) this.h.getValue();
            if (c0yxe != null && (qArchLiveData = c0yxe.g) != null) {
                qArchLiveData.observe(getQContext().lifecycleOwner(), this.i);
            }
        }
    }
}
