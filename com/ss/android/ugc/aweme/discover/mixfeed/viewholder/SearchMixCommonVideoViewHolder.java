package com.ss.android.ugc.aweme.discover.mixfeed.viewholder;

import X.AbstractC1023460cdB;
import X.AbstractC892220Ysb;
import X.C012D;
import X.C0Y06;
import X.C0YC6;
import X.C0YN4;
import X.C0YU2;
import X.C0YWQ;
import X.C0YWY;
import X.C0YYD;
import X.C0Z1W;
import X.C0ZHL;
import X.C1090860eNt;
import X.C1163990gHq;
import X.C1170690gSe;
import X.C1178580gfN;
import X.C1184410gom;
import X.C1299460joL;
import X.C1338790kpm;
import X.C14HI;
import X.C16L3;
import X.C1IQT;
import X.C21629519e6;
import X.C227600nX;
import X.C3265018i;
import X.C411620FyH;
import X.C431801fN;
import X.C447701hw;
import X.C861040XjP;
import X.C864690XpI;
import X.C865950XrK;
import X.C867270XtS;
import X.C868310Xv8;
import X.C868340XvB;
import X.C868720Xvn;
import X.C868780Xvt;
import X.C869110XwQ;
import X.C871740Y1p;
import X.C871930Y2i;
import X.C874120YAt;
import X.C878160YQh;
import X.C879910YXa;
import X.C882040YcB;
import X.C885620Yhx;
import X.C888760Yn1;
import X.C890720YqB;
import X.InterfaceC1992507kW;
import X.InterfaceC861170Xjc;
import X.InterfaceC861180Xjd;
import X.InterfaceC862090Xl6;
import X.InterfaceC868330XvA;
import X.InterfaceC868510XvS;
import X.InterfaceC868740Xvp;
import X.InterfaceC869950Xxm;
import X.InterfaceC869960Xxn;
import X.InterfaceC871420Y0j;
import X.InterfaceC872300Y3t;
import X.InterfaceC872790Y5q;
import X.InterfaceC873680Y9b;
import X.InterfaceC886250Yiy;
import X.InterfaceC888890YnE;
import Y.ACallableS12S1100000_21;
import Y.ACallableS1S1100100_21;
import Y.ACallableS406S0100000_19;
import Y.ASListenerS12S0100000_21;
import Y.ATListenerS627S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.widget.bottomsheet.core.BottomSheetPanelState;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.components.video.playbox.VideoEventReporter;
import com.ss.android.ugc.aweme.discover.absettings.AutoPlayFlingReduceAB;
import com.ss.android.ugc.aweme.discover.absettings.ClearDiggLayoutStatusOnBindMethodExperiment;
import com.ss.android.ugc.aweme.discover.absettings.OptimizeActivityExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumOuterSilence;
import com.ss.android.ugc.aweme.discover.absettings.SearchRVOptimize;
import com.ss.android.ugc.aweme.discover.helper.uiupgrade.SearchUiQualityUpgradeHelper;
import com.ss.android.ugc.aweme.discover.metrics.video.SearchVideoPlayExperienceState;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchRequestLayoutOptimize;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchUserGuide;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.api.PopularRecommendEvent;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogMobBean;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedTagLayout2;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.absettings.SimReporterExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMixSlidePerfOpt;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.components.absettings.MonitorSearchAutoPlayEventExperiment;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCommandManager;
import com.ss.android.ugc.aweme.search.components.media.mob.StartAutoPlayMonitorEvent;
import com.ss.android.ugc.aweme.search.components.tool.ChannelLogDataWrapper;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.VideoPerformanceEvent;
import com.ss.android.ugc.aweme.search.mob.anchor.AnchorEntranceClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.anchor.AnchorEntranceShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.performance.InterruptRequestLayoutImageView;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import com.ss.android.ugc.aweme.search.utils.channellog.handler.AnchorEntranceEventLogHandler;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPlayerProgressbar;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class SearchMixCommonVideoViewHolder extends C868340XvB implements InterfaceC886250Yiy, InterfaceC869950Xxm, InterfaceC868740Xvp, InterfaceC873680Y9b, InterfaceC888890YnE, InterfaceC868330XvA, InterfaceC869960Xxn {
    public final Lazy A5;
    public final Lazy B5;
    public p C5;
    public boolean D5;
    public C864690XpI E5;
    public final Lazy F5;
    public View G5;
    public final Lazy H5;
    public Boolean I5;
    public C865950XrK J5;
    public final Lazy o5;
    public ASListenerS12S0100000_21 p5;
    public final Lazy q5;
    public boolean r5;
    public InterfaceC861170Xjc s5;
    public InterfaceC871420Y0j t5;
    public SearchResultParam u5;
    public ItemMobParam v5;
    public final Lazy w5;
    public final Lazy x5;
    public final Lazy y5;
    public final VideoEventReporter z5;

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC886250Yiy
    public void LLLIIL() {
    }

    public Bitmap g5() {
        return null;
    }

    @Override // X.InterfaceC886250Yiy
    public Aweme getAwemeInfo() {
        return null;
    }

    public boolean q5(float f, float f2) {
        return false;
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        onPause();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        pauseVideo();
    }

    @Override // X.InterfaceC886250Yiy
    public final SearchResultParam LJJ() {
        return this.u5;
    }

    public void LJJLI() {
        onResume();
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        return this.n4;
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void Y3() {
        super.Y3();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void g3() {
        super.g3();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        O4(this.b);
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return C0YYD.LIZ(this.b);
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final boolean O2() {
        return ClearDiggLayoutStatusOnBindMethodExperiment.LIZ();
    }

    public SearchMixCommonVideoViewHolder$generateLongPressListener$1 k5() {
        return new SearchMixCommonVideoViewHolder$generateLongPressListener$1(this);
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void C3() {
        Task.callInBackground(new ACallableS406S0100000_19(this, 28));
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void D2() {
        super.D2();
        ViewGroup viewGroup = this.f2482O;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0XkP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SearchMixCommonVideoViewHolder searchMixCommonVideoViewHolder = this.a;
                    Pair pairJ5 = SearchMixCommonVideoViewHolder.j5(searchMixCommonVideoViewHolder, searchMixCommonVideoViewHolder.f2482O, Integer.valueOf((int) C938603ev.LIZ(48)));
                    SearchMixCommonVideoViewHolder searchMixCommonVideoViewHolder2 = this.a;
                    SearchTouchDelegate searchTouchDelegateO5 = searchMixCommonVideoViewHolder2.o5(searchMixCommonVideoViewHolder2.f2482O);
                    if (searchTouchDelegateO5 != null) {
                        SearchTouchDelegate.LIZJ(searchTouchDelegateO5, this.a.f2482O, ((Number) pairJ5.getFirst()).intValue(), ((Number) pairJ5.getSecond()).intValue(), null, "forward", 8);
                    }
                }
            });
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void I2() {
        super.I2();
        View view = this.T;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0XkQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SearchMixCommonVideoViewHolder searchMixCommonVideoViewHolder = this.a;
                    Pair pairJ5 = SearchMixCommonVideoViewHolder.j5(searchMixCommonVideoViewHolder, searchMixCommonVideoViewHolder.T, Integer.valueOf((int) C938603ev.LIZ(48)));
                    SearchTouchDelegate.LIZJ(new SearchTouchDelegate(), this.a.T, ((Number) pairJ5.getFirst()).intValue(), ((Number) pairJ5.getSecond()).intValue(), null, "share", 8);
                }
            });
        }
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void I3() {
        super.I3();
        C867270XtS.LIZ("click_video");
        C0YWQ.LIZIZ();
    }

    @Override // X.C868340XvB
    public void I4() {
        SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
        SearchMediaCenter.LIZLLL(this);
        super.I4();
    }

    @Override // X.InterfaceC868740Xvp
    public final C868720Xvn LJIJJ() {
        return (C868720Xvn) this.o5.getValue();
    }

    @Override // X.InterfaceC869950Xxm
    public final ItemMobParam LJJJIL() {
        ItemMobParam itemMobParam = this.v5;
        if (itemMobParam == null) {
            ItemMobParam.LJLIL.getClass();
            return new ItemMobParam();
        }
        return itemMobParam;
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD, X.InterfaceC887930Ylg
    public final void N0() {
        super.N0();
        View view = this.R;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0XkN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SearchMixCommonVideoViewHolder searchMixCommonVideoViewHolder = this.a;
                    Pair pairJ5 = SearchMixCommonVideoViewHolder.j5(searchMixCommonVideoViewHolder, searchMixCommonVideoViewHolder.R, Integer.valueOf((int) C938603ev.LIZ(48)));
                    SearchMixCommonVideoViewHolder searchMixCommonVideoViewHolder2 = this.a;
                    SearchTouchDelegate searchTouchDelegateO5 = searchMixCommonVideoViewHolder2.o5(searchMixCommonVideoViewHolder2.R);
                    if (searchTouchDelegateO5 != null) {
                        SearchTouchDelegate.LIZJ(searchTouchDelegateO5, this.a.R, ((Number) pairJ5.getFirst()).intValue(), ((Number) pairJ5.getSecond()).intValue(), null, UGCMonitor.EVENT_COMMENT, 8);
                    }
                }
            });
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final long b3() {
        FollowFeedCommentLayout followFeedCommentLayout = this.f2481J;
        if (followFeedCommentLayout != null) {
            return followFeedCommentLayout.getFirstFrameTime();
        }
        return 0L;
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public int d3() {
        int i = SearchUiQualityUpgradeHelper.LIZ;
        return SearchUiQualityUpgradeHelper.LIZIZ(C14HI.LIZIZ(getContext(), null, null));
    }

    @Override // X.C868340XvB, X.InterfaceC1665460tKf
    public final Function1<InteractStickerStruct, Boolean> getInteractStickerFilter() {
        if (C227600nX.LIZ) {
            return AFLambdaS379S0000000_21.get$arr$(37);
        }
        return null;
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void h2() {
        super.h2();
        CircleImageView circleImageView = this.k;
        if (circleImageView != null) {
            TimonTransmit.android_view_View_post(circleImageView, new Runnable() { // from class: X.0Xpf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SearchMixCommonVideoViewHolder searchMixCommonVideoViewHolder = this.a;
                    SearchTouchDelegate searchTouchDelegateO5 = searchMixCommonVideoViewHolder.o5(searchMixCommonVideoViewHolder.k);
                    if (searchTouchDelegateO5 != null) {
                        SearchTouchDelegate.LIZJ(searchTouchDelegateO5, this.a.k, (int) C938603ev.LIZ(48), (int) C938603ev.LIZ(48), null, "avatar", 8);
                    }
                }
            });
        }
    }

    public Integer i5() {
        return Integer.valueOf(n5());
    }

    @Override // X.C868340XvB
    public void j4() {
        C878160YQh.LIZ.LIZ(LJJJIL());
    }

    @Override // X.C868340XvB
    public void k4() {
        i4();
        InterfaceC871420Y0j interfaceC871420Y0j = this.t5;
        if (interfaceC871420Y0j != null) {
            interfaceC871420Y0j.onEvent(PopularRecommendEvent.EXPAND_VIDEO, null);
        }
    }

    public final SearchIntermediateViewModel m5() {
        return (SearchIntermediateViewModel) this.x5.getValue();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void z2() {
        super.z2();
        View view = this.S;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0XkO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SearchMixCommonVideoViewHolder searchMixCommonVideoViewHolder = this.a;
                    Pair pairJ5 = SearchMixCommonVideoViewHolder.j5(searchMixCommonVideoViewHolder, searchMixCommonVideoViewHolder.S, Integer.valueOf((int) C938603ev.LIZ(48)));
                    SearchMixCommonVideoViewHolder searchMixCommonVideoViewHolder2 = this.a;
                    SearchTouchDelegate searchTouchDelegateO5 = searchMixCommonVideoViewHolder2.o5(searchMixCommonVideoViewHolder2.S);
                    if (searchTouchDelegateO5 != null) {
                        SearchTouchDelegate.LIZJ(searchTouchDelegateO5, this.a.S, ((Number) pairJ5.getFirst()).intValue(), ((Number) pairJ5.getSecond()).intValue(), null, "digg", 8);
                    }
                }
            });
        }
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void L2() {
        super.L2();
        FollowFeedCommentLayout followFeedCommentLayout = this.f2481J;
        if (followFeedCommentLayout != null) {
            followFeedCommentLayout.setFirstFrameTime(0L);
        }
        ViewGroup viewGroup = this.n4;
        Aweme mAweme = this.b;
        Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
        u5(viewGroup, mAweme);
    }

    public int LJIIZILJ() {
        C865950XrK c865950XrK = this.J5;
        if (c865950XrK != null) {
            Intrinsics.checkNotNull(c865950XrK);
            return c865950XrK.LIZ();
        }
        return getLayoutPosition();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public int V2() {
        C865950XrK c865950XrK = this.J5;
        if (c865950XrK != null) {
            Intrinsics.checkNotNull(c865950XrK);
            return c865950XrK.LIZ();
        }
        return getAdapterPosition();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public p f3() {
        p pVar;
        boolean z = SearchMixSlidePerfOpt.isEnable;
        if (z && (pVar = this.C5) != null) {
            return pVar;
        }
        p pVarF3 = super.f3();
        if (z) {
            this.C5 = pVarF3;
        }
        return pVarF3;
    }

    public final int h5() {
        VideoPlayerProgressbar videoPlayerProgressbar = this.t4;
        if (videoPlayerProgressbar == null || videoPlayerProgressbar.getProgress() <= 0) {
            return 0;
        }
        return (this.t4.getProgress() * 100) / this.t4.getMax();
    }

    public final int l5() {
        C865950XrK c865950XrK = this.J5;
        if (c865950XrK != null) {
            Intrinsics.checkNotNull(c865950XrK);
            return c865950XrK.LIZ();
        }
        return getAdapterPosition();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void o3() {
        if (C882040YcB.LIZ.getEnableAsyncCreate()) {
            synchronized (SearchMixCommonVideoViewHolder.class) {
                super.o3();
            }
        } else {
            super.o3();
        }
    }

    @Override // X.C868340XvB
    public IPlayerManager q4() {
        super.q4();
        if (SimReporterExp.LIZ()) {
            this.z5.Pv(this.W4, Boolean.valueOf(SimReporterExp.LIZ()));
        }
        IPlayerManager mPlayer = this.W4;
        Intrinsics.checkNotNullExpressionValue(mPlayer, "mPlayer");
        return mPlayer;
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void v3() {
        C0YU2 c0yu2;
        boolean z;
        if (SearchRVOptimize.LIZ() && (c0yu2 = this.e) != null) {
            if (this.w5.getValue() != null) {
                z = true;
            } else {
                z = false;
            }
            c0yu2.LJIIJ = !z;
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void U2() {
        C878160YQh.LIZ.LIZ(LJJJIL());
        C0Y06 c0y06 = C0Y06.LIZ;
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        C0Y06.LIZLLL((Activity) context, new AnchorEntranceEventLogHandler(new ChannelLogDataWrapper(LJJJIL().LJJJJI, (Set) SettingsManager.getInstance().getValueSafely("search_card_cover_white_list", Set.class, C871740Y1p.LIZ))));
        super.U2();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void W3() {
        if (SearchMixSlidePerfOpt.mobEnable) {
            p pVarF3 = f3();
            if (pVarF3 != null) {
                String str = this.p1;
                if (pVarF3.LJFF == -1) {
                    pVarF3.LJFF = System.currentTimeMillis();
                    Task.callInBackground(new ACallableS12S1100000_21(pVarF3, str, 3));
                    return;
                }
                return;
            }
            return;
        }
        p pVarF32 = f3();
        if (pVarF32 == null) {
            return;
        }
        pVarF32.LJIIIIZZ(this.p1);
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void X3() {
        if (SearchMixSlidePerfOpt.mobEnable) {
            p pVarF3 = f3();
            if (pVarF3 != null) {
                String str = this.p1;
                if (pVarF3.LJFF != -1) {
                    Task.callInBackground(new ACallableS1S1100100_21(System.currentTimeMillis() - pVarF3.LJFF, pVarF3, str, 1));
                    pVarF3.LJFF = -1L;
                    return;
                }
                return;
            }
            return;
        }
        p pVarF32 = f3();
        if (pVarF32 == null) {
            return;
        }
        pVarF32.LJIIJ(this.p1);
    }

    public final int n5() {
        Integer num = (Integer) q4().execCommand(PlayerCommand.Getter.PlayTimeSync.INSTANCE);
        if (num != null && num.intValue() > 0) {
            return num.intValue();
        }
        long currentPosition = q4().getCurrentPosition();
        if (currentPosition > 0) {
            return (int) currentPosition;
        }
        return 0;
    }

    public final SearchUserGuide p5() {
        FragmentActivity fragmentActivity;
        int iLJJIJIIJIL;
        Context context = this.itemView.getContext();
        if (context != null && (context instanceof FragmentActivity)) {
            Context context2 = getContext();
            if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
                TabFeedManager tabFeedManagerLIZ = C1163990gHq.LIZ(fragmentActivity);
                ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
                if (iSearchCommonMobParamProviderLIZ != null) {
                    iLJJIJIIJIL = iSearchCommonMobParamProviderLIZ.LJJIJIIJIL();
                } else {
                    iLJJIJIIJIL = -1;
                }
                tabFeedManagerLIZ.al1(iLJJIJIIJIL);
            }
        }
        return null;
    }

    @Override // X.C868340XvB
    public final void startAnimation() {
        if (SearchRVOptimize.LIZ()) {
            if (!this.r5) {
                return;
            }
            Boolean bool = this.I5;
            if (bool != null && bool.booleanValue()) {
                return;
            }
            C0YU2 c0yu2 = this.e;
            if (c0yu2 != null) {
                c0yu2.LJIIJ = false;
            }
            super.startAnimation();
            this.I5 = Boolean.TRUE;
            return;
        }
        super.startAnimation();
    }

    @Override // X.C868340XvB
    public final void stopAnimation() {
        if (SearchRVOptimize.LIZ()) {
            Boolean bool = this.I5;
            if (bool != null && !bool.booleanValue()) {
                return;
            }
            C0YU2 c0yu2 = this.e;
            if (c0yu2 != null) {
                c0yu2.LJIIJ = true;
            }
            super.stopAnimation();
            this.I5 = Boolean.FALSE;
            return;
        }
        super.stopAnimation();
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void B3() {
        C868310Xv8 c868310Xv8LIZ;
        StartAutoPlayMonitorEvent startAutoPlayMonitorEvent;
        int index;
        String aid;
        if (MonitorSearchAutoPlayEventExperiment.LIZIZ && (c868310Xv8LIZ = C885620Yhx.LIZ(this.itemView)) != null && (startAutoPlayMonitorEvent = c868310Xv8LIZ.a) != null) {
            startAutoPlayMonitorEvent.LJJJJJ("video_play_fail");
            SearchResultParam value = m5().pl1().getValue();
            if (value != null) {
                index = value.getIndex();
            } else {
                index = 0;
            }
            startAutoPlayMonitorEvent.LJJJJJL(index);
            startAutoPlayMonitorEvent.LJJJJI(V2());
            startAutoPlayMonitorEvent.LJJI("play_fail_reason", "onRollOutPlayRegion");
            Aweme aweme = this.b;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            startAutoPlayMonitorEvent.LJJJJIZL(aid);
            startAutoPlayMonitorEvent.LJJJJL(LJJJIL().LJIIL);
            startAutoPlayMonitorEvent.post();
        }
        super.B3();
    }

    @Override // X.C868340XvB
    public final void P4() {
        C868310Xv8 c868310Xv8LIZ;
        StartAutoPlayMonitorEvent startAutoPlayMonitorEvent;
        int index;
        String aid;
        if (MonitorSearchAutoPlayEventExperiment.LIZIZ && (c868310Xv8LIZ = C885620Yhx.LIZ(this.itemView)) != null && (startAutoPlayMonitorEvent = c868310Xv8LIZ.a) != null) {
            startAutoPlayMonitorEvent.LJJJJJ("start_video_play");
            SearchResultParam value = m5().pl1().getValue();
            if (value != null) {
                index = value.getIndex();
            } else {
                index = 0;
            }
            startAutoPlayMonitorEvent.LJJJJJL(index);
            startAutoPlayMonitorEvent.LJJJJI(V2());
            startAutoPlayMonitorEvent.LJJI("is_play_delayed", ProfileManager.VERSION);
            Aweme aweme = this.b;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            startAutoPlayMonitorEvent.LJJJJIZL(aid);
            startAutoPlayMonitorEvent.LJJJJL(LJJJIL().LJIIL);
            startAutoPlayMonitorEvent.post();
        }
        super.P4();
    }

    @Override // X.C868340XvB
    public void Q4() {
        C868310Xv8 c868310Xv8LIZ;
        StartAutoPlayMonitorEvent startAutoPlayMonitorEvent;
        int index;
        String aid;
        if (MonitorSearchAutoPlayEventExperiment.LIZIZ && (c868310Xv8LIZ = C885620Yhx.LIZ(this.itemView)) != null && (startAutoPlayMonitorEvent = c868310Xv8LIZ.a) != null) {
            startAutoPlayMonitorEvent.LJJJJJ("start_video_play");
            SearchResultParam value = m5().pl1().getValue();
            if (value != null) {
                index = value.getIndex();
            } else {
                index = 0;
            }
            startAutoPlayMonitorEvent.LJJJJJL(index);
            startAutoPlayMonitorEvent.LJJJJI(V2());
            startAutoPlayMonitorEvent.LJJI("is_play_delayed", "0");
            Aweme aweme = this.b;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            startAutoPlayMonitorEvent.LJJJJIZL(aid);
            startAutoPlayMonitorEvent.LJJJJL(LJJJIL().LJIIL);
            startAutoPlayMonitorEvent.post();
        }
        super.Q4();
    }

    @Override // X.C868340XvB
    public AbstractC1023460cdB<?, ?> o4() {
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        AbstractC1023460cdB<?, ?> abstractC1023460cdBLJIIZILJ;
        C865950XrK c865950XrK = this.J5;
        if (c865950XrK != null) {
            Intrinsics.checkNotNull(c865950XrK);
            C0ZHL c0zhl = c865950XrK.LIZ;
            if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
                Iterator<T> it = c874120YAt.LIZIZ().iterator();
                while (true) {
                    obj = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof InterfaceC862090Xl6) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next instanceof InterfaceC862090Xl6) {
                    obj = next;
                }
                InterfaceC862090Xl6 interfaceC862090Xl6 = (InterfaceC862090Xl6) obj;
                if (interfaceC862090Xl6 != null && (abstractC1023460cdBLJIIZILJ = interfaceC862090Xl6.LJIIZILJ()) != null) {
                    return abstractC1023460cdBLJIIZILJ;
                }
            }
            return new C411620FyH();
        }
        return super.o4();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void H2() {
        FollowFeedTagLayout2 followFeedTagLayout2;
        FollowFeedTagLayout2 followFeedTagLayout22;
        FollowFeedTagLayout2 followFeedTagLayout23 = this.f2486t;
        if (followFeedTagLayout23 != null) {
            followFeedTagLayout23.setPoiAnchorListener(new C16L3() { // from class: X.0Y1b
                @Override // X.C16L3
                public final void LIZ(Aweme aweme) {
                    String id;
                    String aid;
                    String aid2;
                    AnchorInfo anchorInfo;
                    AnchorEntranceClickMobEvent anchorEntranceClickMobEvent = new AnchorEntranceClickMobEvent();
                    anchorEntranceClickMobEvent.LJLJL("poi");
                    anchorEntranceClickMobEvent.LJJIJIIJI("general_search");
                    String authorUid = null;
                    if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
                        id = anchorInfo.getId();
                    } else {
                        id = null;
                    }
                    anchorEntranceClickMobEvent.LJLJLJ(id);
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    anchorEntranceClickMobEvent.LJJIJIL(aid);
                    if (aweme != null) {
                        authorUid = aweme.getAuthorUid();
                    }
                    anchorEntranceClickMobEvent.LJJIFFI(authorUid);
                    anchorEntranceClickMobEvent.LJJLIIIJ(this.LIZ.LJJJIL().LJIILL.getImprId());
                    anchorEntranceClickMobEvent.LJJI("token_type", UGCMonitor.TYPE_VIDEO);
                    Intrinsics.checkNotNull(anchorEntranceClickMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.anchor.BaseAnchorMobEvent");
                    anchorEntranceClickMobEvent.LJJJLZIJ("click_search_anchor");
                    C888760Yn1 c888760Yn1 = ChannelLogData.Companion;
                    Pair[] pairArr = new Pair[1];
                    if (aweme == null || (aid2 = aweme.getAid()) == null) {
                        aid2 = "";
                    }
                    pairArr[0] = TuplesKt.to("search_result_id", aid2);
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    ChannelLogData channelLogData = this.LIZ.LJJJIL().LJJJJI;
                    Set set = (Set) SettingsManager.getInstance().getValueSafely("search_card_cover_white_list", Set.class, C871740Y1p.LIZ);
                    c888760Yn1.getClass();
                    anchorEntranceClickMobEvent.LJL(C888760Yn1.LIZIZ(mapMutableMapOf, channelLogData, set, true));
                    anchorEntranceClickMobEvent.post();
                }

                @Override // X.C16L3
                public final void LIZIZ(Aweme aweme) {
                    String id;
                    String aid;
                    String aid2;
                    AnchorInfo anchorInfo;
                    AnchorEntranceShowMobEvent anchorEntranceShowMobEvent = new AnchorEntranceShowMobEvent();
                    anchorEntranceShowMobEvent.LJLJL("poi");
                    anchorEntranceShowMobEvent.LJJIJIIJI("general_search");
                    String authorUid = null;
                    if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
                        id = anchorInfo.getId();
                    } else {
                        id = null;
                    }
                    anchorEntranceShowMobEvent.LJLJLJ(id);
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    anchorEntranceShowMobEvent.LJJIJIL(aid);
                    if (aweme != null) {
                        authorUid = aweme.getAuthorUid();
                    }
                    anchorEntranceShowMobEvent.LJJIFFI(authorUid);
                    anchorEntranceShowMobEvent.LJJLIIIJ(this.LIZ.LJJJIL().LJIILL.getImprId());
                    anchorEntranceShowMobEvent.LJJI("token_type", UGCMonitor.TYPE_VIDEO);
                    Intrinsics.checkNotNull(anchorEntranceShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.anchor.BaseAnchorMobEvent");
                    anchorEntranceShowMobEvent.LJJJLZIJ("click_search_anchor");
                    C888760Yn1 c888760Yn1 = ChannelLogData.Companion;
                    Pair[] pairArr = new Pair[1];
                    if (aweme == null || (aid2 = aweme.getAid()) == null) {
                        aid2 = "";
                    }
                    pairArr[0] = TuplesKt.to("search_result_id", aid2);
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    ChannelLogData channelLogData = this.LIZ.LJJJIL().LJJJJI;
                    Set set = (Set) SettingsManager.getInstance().getValueSafely("search_card_cover_white_list", Set.class, C871740Y1p.LIZ);
                    c888760Yn1.getClass();
                    anchorEntranceShowMobEvent.LJL(C888760Yn1.LIZIZ(mapMutableMapOf, channelLogData, set, true));
                    anchorEntranceShowMobEvent.post();
                }
            });
        }
        if (C1338790kpm.LIZ(this.b) && (followFeedTagLayout22 = this.f2486t) != null) {
            C888760Yn1 c888760Yn1 = ChannelLogData.Companion;
            Pair[] pairArr = new Pair[6];
            String aid = this.b.getAid();
            String str = "";
            if (aid == null) {
                aid = "";
            }
            pairArr[0] = TuplesKt.to("search_result_id", aid);
            pairArr[1] = TuplesKt.to("is_fullscreen", "0");
            String str2 = LJJJIL().LJIIL;
            if (str2 != null) {
                str = str2;
            }
            pairArr[2] = TuplesKt.to("search_id", str);
            pairArr[3] = TuplesKt.to("search_keyword", LJJJIL().LJFF);
            pairArr[4] = TuplesKt.to("search_enter_from", "general_search");
            pairArr[5] = TuplesKt.to("search_enter_from_second", UGCMonitor.TYPE_VIDEO);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            ChannelLogData channelLogData = LJJJIL().LJJJJI;
            Set set = (Set) SettingsManager.getInstance().getValueSafely("search_card_cover_white_list", Set.class, C871740Y1p.LIZ);
            c888760Yn1.getClass();
            followFeedTagLayout22.setMobEventParams(C888760Yn1.LIZIZ(mapMutableMapOf, channelLogData, set, true));
        }
        if (this.b.getMicroAppInfo() != null && (followFeedTagLayout2 = this.f2486t) != null) {
            followFeedTagLayout2.setMobEventParams(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("rank", String.valueOf(LJJJIL().LJIIZILJ))));
        }
        super.H2();
    }

    @Override // X.InterfaceC869960Xxn
    public final void LLZZZZ(InterfaceC871420Y0j interfaceC871420Y0j) {
        this.t5 = interfaceC871420Y0j;
    }

    @Override // X.InterfaceC868330XvA
    public final void e0(C865950XrK cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        this.J5 = cardContext;
    }

    @Override // X.C868340XvB
    public final void E4(Aweme aweme) {
        if (!SearchAlbumOuterSilence.LIZ(aweme)) {
            this.U4.LJII();
        } else {
            super.E4(aweme);
        }
    }

    @Override // X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayPrepare(String str) {
        super.onPlayPrepare(str);
        this.z5.onPlayPrepare(str);
    }

    public void s5(PlayerFirstFrameEvent playerFirstFrameEvent) {
        InterfaceC871420Y0j interfaceC871420Y0j = this.t5;
        if (interfaceC871420Y0j != null) {
            interfaceC871420Y0j.onEvent(PopularRecommendEvent.RENDER_FIRST_FRAME, null);
        }
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void D3(int i) {
        if (AutoPlayFlingReduceAB.LIZ() && !this.Y4) {
            if (this.h5) {
                P4();
                return;
            } else {
                Q4();
                return;
            }
        }
        super.D3(i);
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void J3(String str) {
        LJJJIL().LJJZZI = System.currentTimeMillis();
        LJJJIL().LJJZ = str;
    }

    @Override // X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.v5 = param;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1184410gom.LIZIZ(itemView, LJJJIL());
    }

    @Override // X.InterfaceC888890YnE
    public final void LLJILLL(InterfaceC861170Xjc interfaceC861170Xjc) {
        InterfaceC861170Xjc interfaceC861170Xjc2;
        if (!Intrinsics.areEqual(this.s5, (Object) null) && (interfaceC861170Xjc2 = this.s5) != null) {
            interfaceC861170Xjc2.LIZLLL((Observer) this.B5.getValue());
        }
        this.s5 = null;
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void P3(int i) {
        this.Y4 = false;
        if (f3() != null && i == 48) {
            p pVarF3 = f3();
            Intrinsics.checkNotNull(pVarF3);
            pVarF3.LIZIZ = 0;
        }
    }

    @Override // X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPausePlay(String str) {
        IPlayerManager iPlayerManager;
        super.onPausePlay(str);
        InterfaceC871420Y0j interfaceC871420Y0j = this.t5;
        if (interfaceC871420Y0j != null) {
            interfaceC871420Y0j.onEvent(PopularRecommendEvent.PAUSE_PLAY, null);
        }
        C0YWY c0ywy = this.U4;
        if (c0ywy != null && (iPlayerManager = c0ywy.LJI) != null) {
            iPlayerManager.stopSamplePlayProgress();
        }
    }

    @Override // X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlaying(String str) {
        C0YWY c0ywy;
        IPlayerManager iPlayerManager;
        OnUIPlayListener.CC.$default$onPlaying(this, str);
        if (v4(str) && (c0ywy = this.U4) != null && (iPlayerManager = c0ywy.LJI) != null) {
            iPlayerManager.startSamplePlayProgress();
        }
    }

    @Override // X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPreparePlay(String str) {
        VideoPerformanceEvent videoPerformanceEvent;
        super.onPreparePlay(str);
        C868780Xvt c868780Xvt = (C868780Xvt) this.y5.getValue();
        if (c868780Xvt != null && (videoPerformanceEvent = c868780Xvt.a) != null) {
            videoPerformanceEvent.LJJJJI();
        }
    }

    public final SearchTouchDelegate o5(View view) {
        if (view == null) {
            return null;
        }
        SearchTouchDelegate searchTouchDelegate = (SearchTouchDelegate) ((Map) this.q5.getValue()).get(view);
        if (searchTouchDelegate == null) {
            searchTouchDelegate = new SearchTouchDelegate();
        }
        ((Map) this.q5.getValue()).put(view, searchTouchDelegate);
        return searchTouchDelegate;
    }

    @Override // X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayCompleted(String str) {
        super.onPlayCompleted(str);
        C890720YqB c890720YqBLJIIJJI = CommercialFlowFeedService.LIZ().LJIIJJI();
        if (c890720YqBLJIIJJI != null) {
            c890720YqBLJIIJJI.LJI(this.b.getAid());
        }
        InterfaceC871420Y0j interfaceC871420Y0j = this.t5;
        if (interfaceC871420Y0j != null) {
            interfaceC871420Y0j.onEvent(PopularRecommendEvent.PLAY_COMPLETED, null);
        }
    }

    @Subscribe
    public void onVideoStatusEventChange(C871930Y2i c871930Y2i) {
        p pVarF3;
        Aweme aweme = this.b;
        if (aweme != null && c871930Y2i != null && c871930Y2i.LIZJ == 4 && !c871930Y2i.LJI && TextUtils.equals(aweme.getAid(), c871930Y2i.LJFF) && (pVarF3 = f3()) != null) {
            pVarF3.LIZLLL = -1L;
        }
    }

    public final Bitmap t5(View cover) {
        Intrinsics.checkNotNullParameter(cover, "cover");
        if (cover.getWidth() > 0 && cover.getHeight() > 0) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(cover.getWidth(), cover.getHeight(), Bitmap.Config.RGB_565);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            cover.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        return null;
    }

    @Override // X.C868340XvB
    public final void K4(Aweme aweme) {
        String aid;
        C868310Xv8 c868310Xv8LIZ;
        StartAutoPlayMonitorEvent startAutoPlayMonitorEvent;
        String aid2;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        int index = 0;
        C431801fN.LIZJ(aid, SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY_SUCCESS, MapsKt__MapsKt.hashMapOf(TuplesKt.to("play_success", ProfileManager.VERSION)));
        if (MonitorSearchAutoPlayEventExperiment.LIZIZ && (c868310Xv8LIZ = C885620Yhx.LIZ(this.itemView)) != null && (startAutoPlayMonitorEvent = c868310Xv8LIZ.a) != null) {
            startAutoPlayMonitorEvent.LJJJJJ("play_video_success");
            SearchResultParam value = m5().pl1().getValue();
            if (value != null) {
                index = value.getIndex();
            }
            startAutoPlayMonitorEvent.LJJJJJL(index);
            startAutoPlayMonitorEvent.LJJJJI(V2());
            startAutoPlayMonitorEvent.LJJI("is_played", ProfileManager.VERSION);
            Aweme aweme2 = this.b;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            startAutoPlayMonitorEvent.LJJJJIZL(aid2);
            startAutoPlayMonitorEvent.LJJJJL(LJJJIL().LJIIL);
            startAutoPlayMonitorEvent.post();
        }
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void n3(FollowFeedLayout followFeedLayout) {
        InterruptRequestLayoutImageView interruptRequestLayoutImageView;
        InterruptRequestLayoutImageView interruptRequestLayoutImageView2;
        InterruptRequestLayoutImageView interruptRequestLayoutImageView3;
        super.n3(followFeedLayout);
        this.K.setListener(k5());
        this.K.setOnUpListener(new ATListenerS627S0100000_21(this, 2));
        if (C447701hw.LIZ()) {
            this.K.setBackgroundResource(R.drawable.__res_0x7f08545b);
        }
        if (SearchRequestLayoutOptimize.LIZ()) {
            this.w4.setVisibility(4);
            this.x4.setVisibility(4);
            this.u4.setVisibility(4);
            ImageView imageView = this.w4;
            if (imageView instanceof InterruptRequestLayoutImageView) {
                interruptRequestLayoutImageView = (InterruptRequestLayoutImageView) imageView;
            } else {
                interruptRequestLayoutImageView = null;
            }
            if (interruptRequestLayoutImageView != null) {
                interruptRequestLayoutImageView.setShouldShieldUnnecessaryRequestLayout(true);
            }
            ImageView imageView2 = this.x4;
            if ((imageView2 instanceof InterruptRequestLayoutImageView) && (interruptRequestLayoutImageView3 = (InterruptRequestLayoutImageView) imageView2) != null) {
                interruptRequestLayoutImageView3.setShouldShieldUnnecessaryRequestLayout(true);
            }
            ImageView imageView3 = this.u4;
            if ((imageView3 instanceof InterruptRequestLayoutImageView) && (interruptRequestLayoutImageView2 = (InterruptRequestLayoutImageView) imageView3) != null) {
                interruptRequestLayoutImageView2.setShouldShieldUnnecessaryRequestLayout(true);
            }
        }
    }

    @Override // X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(MediaError mediaError) {
        C868310Xv8 c868310Xv8LIZ;
        StartAutoPlayMonitorEvent startAutoPlayMonitorEvent;
        int index;
        String aid;
        String string;
        if (MonitorSearchAutoPlayEventExperiment.LIZIZ && (c868310Xv8LIZ = C885620Yhx.LIZ(this.itemView)) != null && (startAutoPlayMonitorEvent = c868310Xv8LIZ.a) != null) {
            startAutoPlayMonitorEvent.LJJJJJ("video_play_fail");
            SearchResultParam value = m5().pl1().getValue();
            if (value != null) {
                index = value.getIndex();
            } else {
                index = 0;
            }
            startAutoPlayMonitorEvent.LJJJJJL(index);
            startAutoPlayMonitorEvent.LJJJJI(V2());
            startAutoPlayMonitorEvent.LJJI("play_fail_reason", "onPlayFailed");
            Aweme aweme = this.b;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            startAutoPlayMonitorEvent.LJJJJIZL(aid);
            startAutoPlayMonitorEvent.LJJJJL(LJJJIL().LJIIL);
            if (mediaError == null || (string = Integer.valueOf(mediaError.errorCode).toString()) == null) {
                string = "";
            }
            startAutoPlayMonitorEvent.LJ("play_error", string, InterfaceC1992507kW.LIZ);
            startAutoPlayMonitorEvent.post();
        }
        super.onPlayFailed(mediaError);
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD, android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v) {
        String aid;
        boolean z;
        Intrinsics.checkNotNullParameter(v, "v");
        this.r5 = true;
        if (SearchRVOptimize.LIZ()) {
            if (this.w5.getValue() != null) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = true ^ z;
            C0YU2 c0yu2 = this.e;
            if (c0yu2 != null) {
                c0yu2.LJIIJ = z2;
            }
            if (this.p5 == null) {
                this.p5 = new ASListenerS12S0100000_21(this, 4);
            }
            ASListenerS12S0100000_21 aSListenerS12S0100000_21 = this.p5;
            if (aSListenerS12S0100000_21 != null) {
                this.H1.LJIIJJI().addOnScrollListener(aSListenerS12S0100000_21);
            }
        }
        super.onViewAttachedToWindow(v);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1184410gom.LIZIZ(itemView, LJJJIL());
        C878160YQh.LIZ.getClass();
        ConcurrentHashMap<String, WeakReference<ItemMobParam>> concurrentHashMap = C878160YQh.LJJJJ;
        Aweme aweme = this.b;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        concurrentHashMap.put(aid, new WeakReference<>(this.v5));
        SearchMediaCenter.LIZ.LJIILJJIL(this);
        InterfaceC861170Xjc interfaceC861170Xjc = this.s5;
        if (interfaceC861170Xjc != null) {
            interfaceC861170Xjc.LIZJ((Observer) this.B5.getValue());
        }
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD, android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        c5();
        this.r5 = false;
        super.onViewDetachedFromWindow(v);
        if (SearchRVOptimize.LIZ()) {
            ASListenerS12S0100000_21 aSListenerS12S0100000_21 = this.p5;
            if (aSListenerS12S0100000_21 != null) {
                this.H1.LJIIJJI().removeOnScrollListener(aSListenerS12S0100000_21);
            }
            this.I5 = null;
        }
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1184410gom.LIZJ(itemView);
        C878160YQh.LIZ.LIZ(null);
        this.z5.release();
        SearchMediaCenter.LIZ.LJIJ(this);
        InterfaceC861170Xjc interfaceC861170Xjc = this.s5;
        if (interfaceC861170Xjc != null) {
            interfaceC861170Xjc.LIZLLL((Observer) this.B5.getValue());
        }
    }

    @Override // X.C868340XvB
    public void O4(Aweme aweme) {
        String aid;
        String aid2;
        String str;
        String str2;
        if (SearchMediaCommandManager.LIZLLL()) {
            J4(aweme, "pause command exists.");
            return;
        }
        if (C861040XjP.LIZ(aweme)) {
            return;
        }
        C864690XpI c864690XpI = this.E5;
        if (c864690XpI != null && !c864690XpI.LIZ) {
            return;
        }
        if (!SearchAlbumOuterSilence.LIZ(aweme)) {
            this.U4.LJII();
        }
        p pVarF3 = f3();
        if (pVarF3 != null && pVarF3.LIZIZ == 3) {
            pVarF3.LIZIZ = 4;
        }
        this.z5.setAweme(aweme);
        this.z5.TT();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        C431801fN.LIZ(0, aid);
        String str3 = "";
        if (aweme == null || (aid2 = aweme.getAid()) == null) {
            aid2 = "";
        }
        SearchVideoPlayExperienceState searchVideoPlayExperienceState = SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY;
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("tab_type", "general");
        if (this.D5) {
            str = "scroll_play";
        } else {
            str = "first_frame_cost";
        }
        pairArr[1] = TuplesKt.to(Scene.SCENE_SERVICE, str);
        String str4 = this.i5;
        if (str4 != null) {
            str3 = str4;
        }
        pairArr[2] = TuplesKt.to("card_name", str3);
        if (C21629519e6.LJJJIL(aweme)) {
            str2 = "album";
        } else {
            str2 = UGCMonitor.TYPE_VIDEO;
        }
        pairArr[3] = TuplesKt.to("card_business_type", str2);
        pairArr[4] = TuplesKt.to("is_lynx_card", "0");
        pairArr[5] = TuplesKt.to("rank", String.valueOf(l5()));
        C431801fN.LIZJ(aid2, searchVideoPlayExperienceState, MapsKt__MapsKt.hashMapOf(pairArr));
        if (C3265018i.LIZ) {
            this.U4.LJIIIZ = C869110XwQ.LIZIZ(aweme);
            this.U4.LJIIJ = C869110XwQ.LIZ(aweme);
        }
        super.O4(aweme);
        C879910YXa.a.LIZ();
    }

    @Override // X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onResumePlay(String str) {
        if (!v4(str)) {
            return;
        }
        if (this.e5 != BottomSheetPanelState.STATE_EXPAND && this.d5) {
            if (((Number) OptimizeActivityExperiment.LIZ.getValue()).intValue() == 1) {
                IPlayerManager iPlayerManager = this.W4;
                if (iPlayerManager != null && iPlayerManager.LLIIJLIL() != null && this.W4.LLIIJLIL().getPlayState() != null) {
                    this.W4.LLIIJLIL().getPlayState().getState();
                    if (this.W4.LLIIJLIL().getPlayState().isPlaying()) {
                        g3();
                    }
                }
            } else {
                g3();
            }
            LJJLJLI(0);
            startAnimation();
            this.V4.LIZ = 2;
            LLJJIJIIJIL(new C871930Y2i(11, this.U4.LJI(), this.U4.LIZLLL()));
            b5();
            InterfaceC871420Y0j interfaceC871420Y0j = this.t5;
            if (interfaceC871420Y0j != null) {
                interfaceC871420Y0j.onEvent(PopularRecommendEvent.RESUME_PLAY, null);
            }
            N4(str, true, false);
            return;
        }
        IPlayerManager iPlayerManager2 = this.W4;
        if (iPlayerManager2 != null) {
            iPlayerManager2.LJIIIZ();
        }
    }

    @Override // X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        Object id;
        Object objValueOf;
        String str;
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRenderFirstFrame { ");
        if (playerFirstFrameEvent == null || (id = playerFirstFrameEvent.getId()) == null) {
            id = 0;
        }
        sb.append(id);
        sb.append(" }; { ");
        if (playerFirstFrameEvent != null) {
            objValueOf = Boolean.valueOf(playerFirstFrameEvent.isBytevc1());
        } else {
            objValueOf = "NULL";
        }
        sb.append(objValueOf);
        sb.append(" }");
        StringBuilderCache.release(sb);
        Intrinsics.checkNotNull(playerFirstFrameEvent);
        String id2 = playerFirstFrameEvent.getId();
        if (!v4(id2)) {
            return;
        }
        p pVarF3 = f3();
        if (pVarF3 != null) {
            pVarF3.LJ = false;
        }
        this.D5 = true;
        String strValueOf = String.valueOf(System.currentTimeMillis() - C431801fN.LIZIZ(0, this.b.getAid()));
        IPlayerManager iPlayerManager = this.W4;
        if (iPlayerManager == null) {
            str = GeckoXAdapter.INVALID_BUCKET_ID;
        } else if (iPlayerManager.isPrepared()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("duration", strValueOf), TuplesKt.to("is_preload", str));
        Integer numValueOf = null;
        if (C21629519e6.LJJJIL(this.b)) {
            mapHashMapOf.put("audio_play_duration", strValueOf);
            List<ImageUrlStruct> list = this.b.images;
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            }
            mapHashMapOf.put("total_image_count", String.valueOf(numValueOf));
        } else {
            Video video = this.b.getVideo();
            if (video != null) {
                numValueOf = Integer.valueOf(video.getDuration());
            }
            mapHashMapOf.put("video_duration", String.valueOf(numValueOf));
        }
        Aweme aweme = this.b;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        C431801fN.LIZJ(aid, SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY_FIRST_FRAME, mapHashMapOf);
        C0Z1W.LIZ().setVideoId(id2);
        g3();
        LLJJIJIIJIL(new C871930Y2i(5));
        T4();
        p pVarF32 = f3();
        if (pVarF32 != null) {
            pVarF32.LIZLLL = -1L;
        }
        p pVarF33 = f3();
        if (pVarF33 != null) {
            pVarF33.LJII();
        }
        if (TextUtils.equals(this.p1, "homepage_follow") && (getContext() instanceof FragmentActivity)) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            C1299460joL.Zk1((FragmentActivity) context).al1();
        }
        C0YC6.LIZ();
        N4(playerFirstFrameEvent.getId(), true, false);
    }

    @Override // X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
        super.onBuffering(str, z);
        this.z5.onBuffering(str, z);
    }

    @Override // X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
        this.z5.onDecoderBuffering(str, z);
    }

    @Override // X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
        this.z5.onPlayFailed(str, mediaError);
    }

    public void r5(C1090860eNt panelScene, LongPressDialogMobBean mobBean) {
        Intrinsics.checkNotNullParameter(panelScene, "panelScene");
        Intrinsics.checkNotNullParameter(mobBean, "mobBean");
        panelScene.LJIIIIZZ = mobBean;
        Bundle bundle = panelScene.LJII;
        if (bundle != null) {
            bundle.putString("action_page", "search_result_all_cover");
        }
        ShareProxyService.shareService().showSocialActionsPanel(panelScene);
    }

    @Override // X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayStop(String str, JSONObject playinfo) {
        String aid;
        Intrinsics.checkNotNullParameter(playinfo, "playinfo");
        OnUIPlayListener.CC.$default$onPlayStop(this, str, playinfo);
        this.z5.onPlayStop(str, playinfo);
        InterfaceC871420Y0j interfaceC871420Y0j = this.t5;
        if (interfaceC871420Y0j != null) {
            interfaceC871420Y0j.onEvent(PopularRecommendEvent.PAUSE_PLAY, null);
        }
        Aweme aweme = this.b;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        C431801fN.LIZJ(aid, SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY_STOP, null);
    }

    @Override // X.C868340XvB
    public final void J4(Aweme aweme, String reason) {
        String aid;
        C868310Xv8 c868310Xv8LIZ;
        StartAutoPlayMonitorEvent startAutoPlayMonitorEvent;
        String aid2;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        int index = 0;
        C431801fN.LIZJ(aid, SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY_FAILED, MapsKt__MapsKt.hashMapOf(TuplesKt.to("play_failed_msg", reason)));
        if (MonitorSearchAutoPlayEventExperiment.LIZIZ && (c868310Xv8LIZ = C885620Yhx.LIZ(this.itemView)) != null && (startAutoPlayMonitorEvent = c868310Xv8LIZ.a) != null) {
            startAutoPlayMonitorEvent.LJJJJJ("play_video_failed");
            SearchResultParam value = m5().pl1().getValue();
            if (value != null) {
                index = value.getIndex();
            }
            startAutoPlayMonitorEvent.LJJJJJL(index);
            startAutoPlayMonitorEvent.LJJJJI(V2());
            Intrinsics.checkNotNullParameter(reason, "reason");
            startAutoPlayMonitorEvent.LJJI("play_return_reascon", reason);
            Aweme aweme2 = this.b;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            startAutoPlayMonitorEvent.LJJJJIZL(aid2);
            startAutoPlayMonitorEvent.LJJJJL(LJJJIL().LJIIL);
            startAutoPlayMonitorEvent.post();
        }
    }

    public final void u5(View view, Aweme aweme) {
        InterfaceC861170Xjc interfaceC861170Xjc;
        List<ImageUrlStruct> list;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (view != null && (interfaceC861170Xjc = this.s5) != null) {
            Intrinsics.checkNotNull(interfaceC861170Xjc);
            AbstractC892220Ysb abstractC892220YsbLIZ = interfaceC861170Xjc.LIZ();
            Context context = view.getContext();
            if (aweme.isMultiImage() && (list = aweme.images) != null) {
                Intrinsics.checkNotNull(list);
                float f = 1.0f;
                for (ImageUrlStruct imageUrlStruct : list) {
                    Intrinsics.checkNotNullExpressionValue(imageUrlStruct, "next(...)");
                    ImageUrlStruct imageUrlStruct2 = imageUrlStruct;
                    float f2 = (imageUrlStruct2.height * 1.0f) / imageUrlStruct2.width;
                    if (f2 > f) {
                        f = f2;
                    }
                }
            } else {
                Video video = aweme.getVideo();
                if (video != null) {
                    video.getHeight();
                    video.getWidth();
                }
            }
            InterfaceC861170Xjc interfaceC861170Xjc2 = this.s5;
            Intrinsics.checkNotNull(interfaceC861170Xjc2);
            InterfaceC861180Xjd interfaceC861180XjdLIZIZ = interfaceC861170Xjc2.LIZIZ();
            Intrinsics.checkNotNull(context);
            abstractC892220YsbLIZ.LIZIZ(C14HI.LIZIZ(context, null, null), context, null);
            abstractC892220YsbLIZ.LIZ(context);
            interfaceC861180XjdLIZIZ.LIZ(view);
        }
    }

    @Override // X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        Object id;
        Object objValueOf;
        long onRenderTime;
        C868310Xv8 c868310Xv8LIZ;
        StartAutoPlayMonitorEvent startAutoPlayMonitorEvent;
        String aid;
        VideoPerformanceEvent videoPerformanceEvent;
        int index;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRenderFirstFrame { ");
        sb.append(str);
        sb.append(" }; { ");
        int index2 = 0;
        if (playerFirstFrameEvent == null || (id = playerFirstFrameEvent.getId()) == null) {
            id = 0;
        }
        sb.append(id);
        sb.append(" }; { ");
        if (playerFirstFrameEvent != null) {
            objValueOf = Boolean.valueOf(playerFirstFrameEvent.isBytevc1());
        } else {
            objValueOf = "NULL";
        }
        sb.append(objValueOf);
        sb.append(" }");
        StringBuilderCache.release(sb);
        C868780Xvt c868780Xvt = (C868780Xvt) this.y5.getValue();
        if (c868780Xvt != null && (videoPerformanceEvent = c868780Xvt.a) != null) {
            String type = String.valueOf(getItemViewType());
            Intrinsics.checkNotNullParameter(type, "type");
            videoPerformanceEvent.LJJI("video_type", type);
            SearchResultParam value = m5().pl1().getValue();
            if (value != null) {
                index = value.getIndex();
            } else {
                index = 0;
            }
            videoPerformanceEvent.LJJI("page_index", String.valueOf(index));
            VideoPerformanceEvent videoPerformanceEventLJJJJIZL = videoPerformanceEvent.LJJJJIZL();
            if (videoPerformanceEventLJJJJIZL != null) {
                videoPerformanceEventLJJJJIZL.post();
            }
        }
        if (MonitorSearchAutoPlayEventExperiment.LIZIZ && (c868310Xv8LIZ = C885620Yhx.LIZ(this.itemView)) != null && (startAutoPlayMonitorEvent = c868310Xv8LIZ.a) != null) {
            startAutoPlayMonitorEvent.LJJJJJ("video_play_success");
            SearchResultParam value2 = m5().pl1().getValue();
            if (value2 != null) {
                index2 = value2.getIndex();
            }
            startAutoPlayMonitorEvent.LJJJJJL(index2);
            startAutoPlayMonitorEvent.LJJJJI(V2());
            Aweme aweme = this.b;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            startAutoPlayMonitorEvent.LJJJJIZL(aid);
            startAutoPlayMonitorEvent.LJJJJL(LJJJIL().LJIIL);
            startAutoPlayMonitorEvent.post();
        }
        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
        FollowFeedCommentLayout followFeedCommentLayout = this.f2481J;
        if (followFeedCommentLayout != null) {
            if (playerFirstFrameEvent != null) {
                onRenderTime = playerFirstFrameEvent.getOnRenderTime();
            } else {
                onRenderTime = 0;
            }
            followFeedCommentLayout.setFirstFrameTime(onRenderTime);
        }
        s5(playerFirstFrameEvent);
        this.z5.onRenderFirstFrame(str, playerFirstFrameEvent);
        FamiliarTabService.INSTANCE.repetitionService().setAwemeRead(this.b, this.p1);
    }

    public static Pair j5(SearchMixCommonVideoViewHolder searchMixCommonVideoViewHolder, View view, Integer num) {
        int iIntValue;
        Integer numValueOf;
        searchMixCommonVideoViewHolder.getClass();
        Integer numValueOf2 = null;
        if (view != null) {
            numValueOf2 = Integer.valueOf(view.getWidth());
        }
        int iIntValue2 = 0;
        if (numValueOf2 != null) {
            iIntValue = numValueOf2.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf3 = Integer.valueOf(iIntValue);
        if (num != null) {
            iIntValue2 = num.intValue();
        } else if (view != null && (numValueOf = Integer.valueOf(view.getHeight())) != null) {
            iIntValue2 = numValueOf.intValue();
        }
        return new Pair(numValueOf3, Integer.valueOf(iIntValue2));
    }

    @Override // X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayProgressChange(String str, long j, long j2) {
        Video video;
        String aid;
        super.onPlayProgressChange(str, j, j2);
        Aweme aweme = this.b;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            int videoLength = video.getVideoLength();
            C890720YqB c890720YqBLJIIJJI = CommercialFlowFeedService.LIZ().LJIIJJI();
            if (c890720YqBLJIIJJI != null) {
                Aweme aweme2 = this.b;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                c890720YqBLJIIJJI.LJII(videoLength, j, aid);
            }
        }
        p5();
    }

    public SearchMixCommonVideoViewHolder(FollowFeedLayout view, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, InterfaceC872790Y5q interfaceC872790Y5q) {
        FollowFeedLayout followFeedLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        if (C0YN4.LIZ(view)) {
            followFeedLayout = new FollowFeedLayout(view.getContext());
            C0YN4.LIZJ(followFeedLayout, view);
        } else {
            followFeedLayout = view;
        }
        super(followFeedLayout, interfaceC872300Y3t, a0Var, interfaceC872790Y5q, false);
        this.f5 = C1170690gSe.LIZ;
        this.h5 = C012D.LIZ;
        this.y2 = SearchRequestLayoutOptimize.LIZ();
        this.o5 = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(270));
        this.q5 = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS319S0000000_21.get$arr$(269));
        this.r5 = true;
        this.w5 = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 414));
        this.x5 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(view, 403));
        this.y5 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(view, 408));
        VideoEventReporter videoEventReporter = new VideoEventReporter();
        videoEventReporter.LJIIL(MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "general_search"), TuplesKt.to("bundle", "common_video")));
        this.z5 = videoEventReporter;
        this.A5 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 405));
        this.B5 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 404));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.F5 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS852S0100000_21(this, 406));
        this.H5 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS852S0100000_21(this, 407));
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void t2(Aweme aweme, List<Comment> list, List<User> list2, InterfaceC868510XvS interfaceC868510XvS) {
        String aid;
        String recommendTitle;
        SearchMixFeed searchMixFeed;
        RecyclerView recyclerView;
        C878160YQh.LIZ.getClass();
        ConcurrentHashMap<String, WeakReference<ItemMobParam>> concurrentHashMap = C878160YQh.LJJJJ;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        concurrentHashMap.put(aid, new WeakReference<>(this.v5));
        if (C1IQT.LIZIZ.getBoolean("search_mix_correct_tools", false) && (recyclerView = (RecyclerView) this.F5.getValue()) != null) {
            recyclerView.setNestedScrollingEnabled(false);
        }
        super.t2(aweme, list, list2, interfaceC868510XvS);
        BaseFlowFeed baseFlowFeed = this.a;
        if ((baseFlowFeed instanceof SearchMixFeed) && (searchMixFeed = (SearchMixFeed) baseFlowFeed) != null) {
            recommendTitle = searchMixFeed.getRecommendTitle();
        } else {
            recommendTitle = null;
        }
        if (TextUtils.isEmpty(recommendTitle)) {
            View view = this.G5;
            if (view != null) {
                view.setVisibility(8);
            }
        } else {
            if (this.G5 == null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zbj);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                ViewStub viewStub = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                viewStub.setLayoutResource(R.layout.__res_0x7f0d31d9);
                this.G5 = viewStub.inflate();
            }
            View view2 = this.G5;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            TextView textView = (TextView) this.H5.getValue();
            if (textView != null) {
                textView.setText(recommendTitle);
            }
        }
        this.D5 = false;
        if (SearchMixSlidePerfOpt.isEnable) {
            this.C5 = null;
            if (!this.o3) {
                q4();
                f3();
            }
        }
    }
}
