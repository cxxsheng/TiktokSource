package com.ss.android.ugc.aweme.feed.mensa.behavior.observer.biz;

import X.C1229530hzY;
import X.C1241470iIo;
import X.C19RT;
import X.C19TB;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.desc.VideoDescConstants$Status;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.mensa.config.FeedBottomAboveTimingAdvance;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.service.FeedComponentServiceImpl;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class PlatformDescObserver extends C19TB {
    public static final PlatformDescObserver LIZ = new PlatformDescObserver();

    @Override // X.C19TB
    public final void LIZLLL(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        mContext.runOnUi(new ALambdaS875S0100000_44(mContext, 312));
    }

    @Override // X.C19TB
    public final void LJFF(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        mContext.runOnUi(new ALambdaS875S0100000_44(mContext, 313));
    }

    @Override // X.C19TB
    public final void LJIIJ(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        LJIILJJIL(mContext, true);
    }

    @Override // X.C19TB
    public final void LJIIJJI(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        LJIILJJIL(mContext, true);
    }

    @Override // X.C19TB
    public final void LJIIL(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        LJIILJJIL(mContext, false);
    }

    @Override // X.C19TB
    public final void LIZIZ(MensaContext mContext) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData qLiveData;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        if (((Boolean) FeedBottomAboveTimingAdvance.LIZ.getValue()).booleanValue() && (feedItemFragmentVM = mContext.getFeedItemFragmentVM()) != null && (qLiveData = (QLiveData) feedItemFragmentVM.l6.getValue()) != null) {
            qLiveData.postValue(Boolean.TRUE);
        }
    }

    public static void LJIILJJIL(final MensaContext mensaContext, boolean z) {
        String nickname;
        User author;
        String aid;
        C1229530hzY maskLayerVM;
        String aid2;
        ScrollMentionTextView scrollMentionTextView = C19RT.LJFF(mensaContext).LIZ;
        if (scrollMentionTextView != null) {
            TimonTransmit.android_view_View_post(scrollMentionTextView, new Runnable() { // from class: X.19Rf
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:18:0x0095  */
                /* JADX WARN: Removed duplicated region for block: B:22:0x00ad  */
                /* JADX WARN: Removed duplicated region for block: B:30:0x00c1  */
                /* JADX WARN: Removed duplicated region for block: B:36:0x00e9  */
                /* JADX WARN: Removed duplicated region for block: B:37:0x00eb  */
                /* JADX WARN: Removed duplicated region for block: B:38:0x00ed  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 288
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC21581219Rf.run():void");
                }
            });
        }
        Aweme awemeLIZIZ = C19RT.LIZIZ(mensaContext);
        FeedItemFragmentVM feedItemFragmentVM = mensaContext.getFeedItemFragmentVM();
        String str = "";
        Integer numValueOf = null;
        if (feedItemFragmentVM != null) {
            QLiveData<Pair<String, Boolean>> qLiveData = feedItemFragmentVM.K5;
            if (qLiveData != null) {
                if (awemeLIZIZ == null || (aid2 = awemeLIZIZ.getAid()) == null) {
                    aid2 = "";
                }
                qLiveData.postValue(TuplesKt.to(aid2, Boolean.valueOf(z)));
            }
            QLiveData<Boolean> qLiveData2 = feedItemFragmentVM.m6;
            if (qLiveData2 != null) {
                qLiveData2.postValue(Boolean.valueOf(z));
            }
            MutableLiveData<Pair<VideoDescConstants$Status, Integer>> mutableLiveData = feedItemFragmentVM.L5;
            if (mutableLiveData != null) {
                mutableLiveData.setValue(TuplesKt.to(VideoDescConstants$Status.RENDER_FINISH, Integer.valueOf(mensaContext.getMParams().LJIIJJI)));
            }
        }
        if (((Boolean) mensaContext.getMParams().LJJJZ.getValue()).booleanValue() && (maskLayerVM = mensaContext.getMaskLayerVM()) != null) {
            maskLayerVM.c.setValue(FeedDescExternalKt.LJII(mensaContext.getMParams().LJII, false));
            maskLayerVM.d.setValue(Boolean.valueOf(mensaContext.getMParams().LJIJJLI));
            maskLayerVM.f.setValue(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("searchEntityWordsMap", mensaContext.getMParams().LIZLLL())));
            maskLayerVM.e.setValue(Boolean.valueOf(mensaContext.getMParams().LJJIII));
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZIZ);
        int i = 1;
        if (awemeRawAdLIZIZ != null) {
            String microAppUrl = awemeRawAdLIZIZ.getMicroAppUrl();
            if (microAppUrl != null && microAppUrl.length() > 0) {
                FeedComponentServiceImpl.LIZ().LIZLLL(microAppUrl);
            } else {
                FeedComponentServiceImpl.LIZ().LJ(awemeRawAdLIZIZ.getOpenUrl());
            }
        }
        Aweme aweme = mensaContext.getMParams().LIZ;
        if (aweme != null) {
            if (mensaContext.getMParams().LJIIIZ == null) {
                i = 0;
            }
            aweme.setIsTitleFold(i);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRenderFinish, display: ");
        sb.append(z);
        sb.append(", aid: ");
        if (awemeLIZIZ != null && (aid = awemeLIZIZ.getAid()) != null) {
            str = aid;
        }
        sb.append(str);
        sb.append(", author: ");
        if (awemeLIZIZ != null && (author = awemeLIZIZ.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(", isTitleFold: ");
        if (awemeLIZIZ != null) {
            numValueOf = Integer.valueOf(awemeLIZIZ.getIsTitleFold());
        }
        sb.append(numValueOf);
        C1241470iIo.LIZIZ(mensaContext, StringBuilderCache.release(sb), false);
    }
}
