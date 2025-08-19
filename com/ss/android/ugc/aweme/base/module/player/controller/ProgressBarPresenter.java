package com.ss.android.ugc.aweme.base.module.player.controller;

import X.C0YWY;
import X.C1699130uCy;
import X.C16DV;
import X.C2038707ry;
import X.C21629519e6;
import X.C861140XjZ;
import X.C861570XkG;
import X.C865370XqO;
import X.C871930Y2i;
import X.C872240Y3n;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.module.continueplay.SearchContinueAB;
import com.ss.android.ugc.aweme.base.module.continueplay.SearchContinueBubbleHelper;
import com.ss.android.ugc.aweme.base.module.keysegment.SearchKeySegmentBubbleHelper;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayer;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoPlayerNative;
import com.ss.android.ugc.aweme.discover.absettings.SoDesignVideoPlayerExp;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchRequestLayoutOptimize;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ReadingBarHelper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBottomBarStyleAB;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPlayerProgressbar;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ProgressBarPresenter extends SearchBasePresenter {
    public VideoPlayerProgressbar j;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 93));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 94));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 92));

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS159S0100000_21 f8642m = new AObjectS159S0100000_21(this, 67);
    public final AObjectS159S0100000_21 n = new AObjectS159S0100000_21(this, 66);

    public final SearchContinueBubbleHelper c0() {
        return (SearchContinueBubbleHelper) this.l.getValue();
    }

    public final SearchKeySegmentBubbleHelper d0() {
        return (SearchKeySegmentBubbleHelper) this.k.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void X() {
        String aid;
        QLiveData<C861570XkG> qLiveData;
        QLiveData<C871930Y2i> qLiveData2;
        super.X();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" observerVM: aid: ");
        Aweme aweme = getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        if (C21629519e6.LJJJIL(getAweme())) {
            return;
        }
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData2 = c865370XqOU.z) != null) {
            qLiveData2.observe(getQContext().lifecycleOwner(), this.f8642m);
        }
        C861140XjZ c861140XjZ = (C861140XjZ) this.i.getValue();
        if (c861140XjZ != null && (qLiveData = c861140XjZ.n) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.n);
        }
    }

    public final boolean e0() {
        Aweme aweme;
        String anchorMessage;
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null) {
            String eventType = searchCardParams.getEventType();
            if (eventType == null) {
                eventType = "";
            }
            if (SearchBottomBarStyleAB.LIZ()) {
                return false;
            }
            if (!C1699130uCy.LJJII(aweme, true)) {
                C16DV c16dv = C16DV.LIZ;
                Context context = getQContext().context();
                c16dv.getClass();
                if (!C16DV.LJII(context, aweme, eventType) && !C16DV.LJ(getQContext().context(), aweme, true) && !ReadingBarHelper.LIZIZ(aweme, Boolean.TRUE, eventType)) {
                    AnchorInfo anchorInfo = aweme.getAnchorInfo();
                    if (anchorInfo != null) {
                        anchorMessage = anchorInfo.getAnchorMessage();
                    } else {
                        anchorMessage = null;
                    }
                    if (!TextUtils.isEmpty(anchorMessage)) {
                        return true;
                    }
                } else {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        String aid;
        FrameLayout.LayoutParams layoutParams;
        QLiveData<C861570XkG> qLiveData;
        QLiveData<C871930Y2i> qLiveData2;
        super.onUnBind();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" unBind: aid: ");
        Aweme aweme = getAweme();
        FrameLayout.LayoutParams layoutParams2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData2 = c865370XqOU.z) != null) {
            qLiveData2.removeObserver(this.f8642m);
        }
        C861140XjZ c861140XjZ = (C861140XjZ) this.i.getValue();
        if (c861140XjZ != null && (qLiveData = c861140XjZ.n) != null) {
            qLiveData.removeObserver(this.n);
        }
        d0().LJ();
        d0().LJI();
        c0().LIZLLL();
        LinearLayout linearLayout = c0().h;
        if (linearLayout != null) {
            ViewGroup.LayoutParams layoutParams3 = linearLayout.getLayoutParams();
            if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
                layoutParams.bottomMargin = 0;
                layoutParams2 = layoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams2);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        C0YWY c0ywy;
        Aweme aweme;
        ItemMobParam itemMobParamLIZJ;
        SearchMixFeed searchMixFeed;
        Aweme aweme2;
        String eventType;
        boolean z;
        String aid;
        String desc;
        ItemMobParam itemMobParamLIZJ2;
        C0YWY c0ywy2;
        Aweme aweme3;
        Aweme aweme4;
        VideoPlayerProgressbar videoPlayerProgressbar;
        Intrinsics.checkNotNullParameter(model, "model");
        this.j = (VideoPlayerProgressbar) getQuery().find(R.id._4hu_res_0x7f0ac5e5).viewNullable();
        if (SearchRequestLayoutOptimize.LIZ() && (videoPlayerProgressbar = this.j) != null) {
            videoPlayerProgressbar.setUpdateProgressInterval(1000L);
        }
        SearchVideoPlayer searchVideoPlayerZk1 = C872240Y3n.LIZ(getQContext().activity()).Zk1(getQContext().getUiManager());
        String aid2 = null;
        if (searchVideoPlayerZk1 != null) {
            c0ywy = searchVideoPlayerZk1.LJI;
        } else {
            c0ywy = null;
        }
        VideoPlayerProgressbar videoPlayerProgressbar2 = this.j;
        if (videoPlayerProgressbar2 != null) {
            videoPlayerProgressbar2.setPlayVideoHelper(c0ywy);
        }
        if (GeneralSearchVideoPlayerNative.LIZ() || SoDesignVideoPlayerExp.LIZ()) {
            VideoPlayerProgressbar videoPlayerProgressbar3 = this.j;
            if (videoPlayerProgressbar3 != null) {
                videoPlayerProgressbar3.setProgress(0);
            }
            VideoPlayerProgressbar videoPlayerProgressbar4 = this.j;
            if (videoPlayerProgressbar4 != null) {
                videoPlayerProgressbar4.setProgressbarThreshold(1000L);
            }
        }
        SearchKeySegmentBubbleHelper searchKeySegmentBubbleHelperD0 = d0();
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null) {
            aweme = searchCardParams.f8617m;
        } else {
            aweme = null;
        }
        searchKeySegmentBubbleHelperD0.b = aweme;
        if (searchCardParams != null) {
            itemMobParamLIZJ = searchCardParams.LIZJ();
        } else {
            itemMobParamLIZJ = null;
        }
        searchKeySegmentBubbleHelperD0.c = itemMobParamLIZJ;
        searchKeySegmentBubbleHelperD0.e = this.j;
        searchKeySegmentBubbleHelperD0.d = c0ywy;
        searchKeySegmentBubbleHelperD0.f = (LinearLayout) getQuery().find(R.id.u2k).viewNullable();
        searchKeySegmentBubbleHelperD0.g = (LinearLayout) getQuery().find(R.id._4f4_res_0x7f0ac59d).viewNullable();
        searchKeySegmentBubbleHelperD0.h = (DuxTextView) getQuery().find(R.id._4f3_res_0x7f0ac59c).viewNullable();
        searchKeySegmentBubbleHelperD0.i = (DuxImageView) getQuery().find(R.id._4f5_res_0x7f0ac59e).viewNullable();
        searchKeySegmentBubbleHelperD0.j = new ALambdaS852S0100000_21(this, 89);
        searchKeySegmentBubbleHelperD0.l = new ALambdaS852S0100000_21(this, 90);
        searchKeySegmentBubbleHelperD0.k = new ALambdaS852S0100000_21(this, 91);
        searchKeySegmentBubbleHelperD0.f8624m = new ALambdaS546S0200000_21(c0ywy, this, 12);
        searchKeySegmentBubbleHelperD0.n = false;
        searchKeySegmentBubbleHelperD0.LJIIIIZZ();
        SearchContinueBubbleHelper searchContinueBubbleHelperC0 = c0();
        SearchCardParams searchCardParams2 = this.h;
        if (searchCardParams2 != null) {
            searchMixFeed = searchCardParams2.D;
        } else {
            searchMixFeed = null;
        }
        searchContinueBubbleHelperC0.a = searchMixFeed;
        if (searchCardParams2 != null) {
            aweme2 = searchCardParams2.f8617m;
        } else {
            aweme2 = null;
        }
        searchContinueBubbleHelperC0.b = aweme2;
        if (searchCardParams2 != null) {
            eventType = searchCardParams2.getEventType();
        } else {
            eventType = null;
        }
        searchContinueBubbleHelperC0.c = eventType;
        SearchCardParams searchCardParams3 = this.h;
        if (searchCardParams3 != null && searchCardParams3.k) {
            z = true;
        } else {
            z = false;
        }
        searchContinueBubbleHelperC0.q = !z;
        searchContinueBubbleHelperC0.LJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get continuePlayTime time:");
        sb.append(searchContinueBubbleHelperC0.d);
        sb.append(" ， id： ");
        SearchCardParams searchCardParams4 = this.h;
        if (searchCardParams4 != null && (aweme4 = searchCardParams4.f8617m) != null) {
            aid = aweme4.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append("} , aweme:");
        SearchCardParams searchCardParams5 = this.h;
        if (searchCardParams5 != null && (aweme3 = searchCardParams5.f8617m) != null) {
            desc = aweme3.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        StringBuilderCache.release(sb);
        SearchCardParams searchCardParams6 = this.h;
        if (searchCardParams6 != null) {
            itemMobParamLIZJ2 = searchCardParams6.LIZJ();
        } else {
            itemMobParamLIZJ2 = null;
        }
        searchContinueBubbleHelperC0.e = itemMobParamLIZJ2;
        searchContinueBubbleHelperC0.p = C2038707ry.LIZ(getQContext().getUiManager().getFragment());
        searchContinueBubbleHelperC0.g = this.j;
        SearchVideoPlayer searchVideoPlayerZk12 = C872240Y3n.LIZ(getQContext().activity()).Zk1(getQContext().getUiManager());
        if (searchVideoPlayerZk12 != null) {
            c0ywy2 = searchVideoPlayerZk12.LJI;
        } else {
            c0ywy2 = null;
        }
        searchContinueBubbleHelperC0.f = c0ywy2;
        searchContinueBubbleHelperC0.h = (LinearLayout) getQuery().find(R.id.u2k).viewNullable();
        searchContinueBubbleHelperC0.i = (LinearLayout) getQuery().find(R.id._4f4_res_0x7f0ac59d).viewNullable();
        searchContinueBubbleHelperC0.j = (DuxTextView) getQuery().find(R.id._4f3_res_0x7f0ac59c).viewNullable();
        searchContinueBubbleHelperC0.k = (DuxImageView) getQuery().find(R.id._4f5_res_0x7f0ac59e).viewNullable();
        searchContinueBubbleHelperC0.l = new ALambdaS852S0100000_21(this, 85);
        searchContinueBubbleHelperC0.f8620m = new ALambdaS852S0100000_21(this, 86);
        searchContinueBubbleHelperC0.o = new ALambdaS852S0100000_21(this, 87);
        searchContinueBubbleHelperC0.n = new ALambdaS852S0100000_21(this, 88);
        new ALambdaS546S0200000_21(searchContinueBubbleHelperC0, this, 11);
        if (((Boolean) SearchContinueAB.LIZ.getValue()).booleanValue() && searchContinueBubbleHelperC0.d > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setPlayerStartTime time:");
            sb2.append(searchContinueBubbleHelperC0.d);
            sb2.append(" ， id： ");
            Aweme aweme5 = searchContinueBubbleHelperC0.b;
            if (aweme5 != null) {
                aid2 = aweme5.getAid();
            }
            sb2.append(aid2);
            sb2.append('}');
            StringBuilderCache.release(sb2);
        }
    }
}
