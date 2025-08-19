package com.ss.android.ugc.aweme.feed.controller;

import X.C09DR;
import X.C1256520ih5;
import X.C1328480kZ9;
import X.C13L9;
import X.C13Z2;
import X.C1682210tlg;
import X.C1683800toF;
import X.C1690280tyh;
import X.C1690690tzM;
import X.C1693360u3f;
import X.C1695620u7J;
import X.C16EO;
import X.C1970907h2;
import X.C1971507h8;
import X.C19890712lK;
import X.C19891112lO;
import X.C19892812lf;
import X.C1ISL;
import X.C20058813Tr;
import X.C20071213Yl;
import X.C20073713Zk;
import X.C20083413bJ;
import X.C20106413f1;
import X.C20124213ht;
import X.C21629519e6;
import X.C223000mn;
import X.C23646098f;
import X.C2399981IqX;
import X.C841570Wt6;
import X.InterfaceC1652660t01;
import X.InterfaceC1659530tB6;
import X.InterfaceC1684230tow;
import X.InterfaceC1685040tqF;
import X.InterfaceC1689710txm;
import X.InterfaceC1690480tz1;
import X.InterfaceC1969607gp;
import X.InterfaceC20065613Wh;
import X.InterfaceC20072113Yu;
import X.InterfaceC20106713f4;
import X.InterfaceC20107113f8;
import X.InterfaceC20107513fC;
import X.InterfaceC20107713fE;
import X.InterfaceC2316108vc;
import X.InterfaceC2399991IqY;
import X.InterfaceC860503Hs;
import Y.AComparatorS791S0100000_4;
import Y.AObjectS92S0200000_40;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.FeedVideoLoopPlayOpt;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.controller.refactor.base.MaxSizeAndSafeGetNullMap;
import com.ss.android.ugc.aweme.feed.controller.refactor.exp.PrePrepareComponentLeakAb;
import com.ss.android.ugc.aweme.feed.helper.FeedScreenAdaptVn;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCacheBean;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationExp;
import com.ss.android.ugc.aweme.feed.tc21.Tc21VideoTimerUtils$pausePlay$1;
import com.ss.android.ugc.aweme.feed.tc21.Tc21VideoTimerUtils$renderFirstFrame$1;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.player.sdk.api.SubTitle;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.config.EventPlayType;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.legacy.ColdBootDisablePlayerRecreateV2Exp;
import com.ss.android.ugc.aweme.video.simplayer.legacy.ColdBootPlayResumeNeverPrepareExp;
import com.ss.android.ugc.aweme.video.simplayer.legacy.ColdBootPlayerCallbackPriorExperiment;
import com.ss.android.ugc.playerkit.config.BusinessType;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.radar.trace.TraceDumpManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS454S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class PlayerControllerV2 extends C1971507h8 implements InterfaceC1969607gp, IPlayerManager.PlayHost {
    public final C19891112lO i;
    public final C19890712lK j;
    public final WeakReference<IBaseListFragmentPanel> k;
    public final C2399981IqX l;

    /* renamed from: m, reason: collision with root package name */
    public final C20058813Tr f9829m;
    public final C1690280tyh n;
    public final FeedPlayCacheBean o;
    public String p;
    public int q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9830t;
    public IPlayerManager u;
    public C13L9 v;
    public InterfaceC20107113f8 w;
    public List<InterfaceC20107713fE> x;
    public final MaxSizeAndSafeGetNullMap y;

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager.PlayHost
    public final List<Surface> LLLLIILL() {
        return null;
    }

    @Override // X.C1971507h8
    public final String LIZ() {
        String str = this.c;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final Context LJIIJ() {
        Context context;
        IBaseListFragmentPanel iBaseListFragmentPanelLJIILLIIL = LJIILLIIL();
        if (iBaseListFragmentPanelLJIILLIIL == null || (context = iBaseListFragmentPanelLJIILLIIL.getContext()) == null) {
            return this.a;
        }
        return context;
    }

    public final Aweme LJIIJJI() {
        IFeedViewHolder iFeedViewHolderLJIIL = LJIIL();
        if (iFeedViewHolderLJIIL != null) {
            return iFeedViewHolderLJIIL.getAweme();
        }
        return null;
    }

    public final IFeedViewHolder LJIIL() {
        IBaseListFragmentPanel iBaseListFragmentPanelLJIILLIIL = LJIILLIIL();
        if (iBaseListFragmentPanelLJIILLIIL != null) {
            return iBaseListFragmentPanelLJIILLIIL.getLeafFeedViewHolder();
        }
        return null;
    }

    public final InterfaceC1659530tB6 LJIILL() {
        IBaseListFragmentPanel iBaseListFragmentPanelLJIILLIIL = LJIILLIIL();
        if (iBaseListFragmentPanelLJIILLIIL != null) {
            return iBaseListFragmentPanelLJIILLIIL.getFeedContext();
        }
        return null;
    }

    public final IBaseListFragmentPanel LJIILLIIL() {
        return this.k.get();
    }

    public final ISimPlayer LJIJJ() {
        ISimPlayer iSimPlayerLLIIJLIL = LJIJ().LLIIJLIL();
        Intrinsics.checkNotNullExpressionValue(iSimPlayerLLIIJLIL, "getSimPlayer(...)");
        return iSimPlayerLLIIJLIL;
    }

    public final void LJJII() {
        C09DR c09drLJ;
        IFeedViewHolder iFeedViewHolderLJIIL = LJIIL();
        if (iFeedViewHolderLJIIL != null && (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) != null) {
            c09drLJ.mute();
        }
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager.PlayHost
    public final boolean LLLLIIIILLL() {
        InterfaceC20107113f8 interfaceC20107113f8LJIIIZ = LJIIIZ();
        if (interfaceC20107113f8LJIIIZ != null) {
            return interfaceC20107113f8LJIIIZ.LJJIJIIJIL(this.b);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager.PlayHost
    public final C1ISL LIZJ() {
        InterfaceC20107113f8 interfaceC20107113f8LJIIIZ;
        Aweme awemeLJIIJJI = LJIIJJI();
        if (awemeLJIIJJI == null || !LLLLIIIILLL() || (interfaceC20107113f8LJIIIZ = LJIIIZ()) == null) {
            return null;
        }
        return interfaceC20107113f8LJIIIZ.LJJIIZ(this.b, awemeLJIIJJI, false);
    }

    public final long LJIILIIL() {
        C09DR c09drLJ;
        IFeedViewHolder iFeedViewHolderLJIIL = LJIIL();
        if (iFeedViewHolderLJIIL != null && (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) != null) {
            return c09drLJ.getCurrentPosition();
        }
        return 0L;
    }

    public final IPlayerManager LJIJ() {
        IPlayerManager iPlayerManagerLJFF;
        if (this.u == null) {
            Context contextLJIIJ = LJIIJ();
            if (contextLJIIJ instanceof FragmentActivity) {
                iPlayerManagerLJFF = DPlayerFeedUtilsKt.LJFF((FragmentActivity) contextLJIIJ);
            } else {
                iPlayerManagerLJFF = DPlayerFeedUtilsKt.LJFF(null);
            }
            this.u = iPlayerManagerLJFF;
        }
        IPlayerManager iPlayerManager = this.u;
        Intrinsics.checkNotNull(iPlayerManager);
        return iPlayerManager;
    }

    public final long LJIL() {
        long jLongValue = LLLLIIL().longValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" getUpdateAudioAddr ");
        sb.append(jLongValue);
        CrashlyticsWrapper.logExcludePoorDevice("FeedLiveShare", StringBuilderCache.release(sb));
        return jLongValue;
    }

    public final boolean LJJI() {
        C09DR c09drLJ;
        IFeedViewHolder iFeedViewHolderLJIIL = LJIIL();
        if (iFeedViewHolderLJIIL != null && (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) != null) {
            return c09drLJ.LLD();
        }
        return false;
    }

    public final boolean LJJIFFI() {
        C09DR c09drLJ;
        IFeedViewHolder iFeedViewHolderLJIIL = LJIIL();
        if (iFeedViewHolderLJIIL != null && (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) != null) {
            return c09drLJ.LJJLIIIJL();
        }
        return false;
    }

    public final void LJJIIZI() {
        C09DR c09drLJ;
        IFeedViewHolder iFeedViewHolderLJIIL = LJIIL();
        if (iFeedViewHolderLJIIL != null && (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) != null) {
            c09drLJ.pause();
        } else {
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
        }
    }

    public final void LJJIJIIJI() {
        C09DR c09drLJ;
        IFeedViewHolder iFeedViewHolderLJIIL = LJIIL();
        if (iFeedViewHolderLJIIL != null && (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) != null) {
            c09drLJ.LLIIZ(this.l);
        }
    }

    public final void LJJIZ() {
        C09DR c09drLJ;
        IFeedViewHolder iFeedViewHolderLJIIL = LJIIL();
        if (iFeedViewHolderLJIIL != null && (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) != null) {
            c09drLJ.stop();
        } else {
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).stopPlay();
        }
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager.PlayHost
    public final Long LLLLIIL() {
        InterfaceC20107113f8 interfaceC20107113f8LJIIIZ;
        Aweme awemeLJIIJJI = LJIIJJI();
        long jLJJJIL = 0;
        if (awemeLJIIJJI != null && LLLLIIIILLL() && (interfaceC20107113f8LJIIIZ = LJIIIZ()) != null) {
            jLJJJIL = interfaceC20107113f8LJIIIZ.LJJJIL(this.b, awemeLJIIJJI, false);
        }
        return Long.valueOf(jLJJJIL);
    }

    public final InterfaceC20107113f8 LJIIIZ() {
        Fragment fragment = this.b;
        if (fragment == null) {
            return null;
        }
        InterfaceC20107113f8 interfaceC20107113f8 = this.w;
        if (interfaceC20107113f8 != null) {
            return interfaceC20107113f8;
        }
        for (InterfaceC20107113f8 interfaceC20107113f82 : C1328480kZ9.LIZ(fragment).LIZJ(InterfaceC20107113f8.class)) {
            if (interfaceC20107113f82.LJIIJJI(this.b)) {
                this.w = interfaceC20107113f82;
                return interfaceC20107113f82;
            }
        }
        return null;
    }

    public final List<InterfaceC20107713fE> LJIJJLI() {
        List<InterfaceC20107713fE> list = this.x;
        if (list == null || list.isEmpty()) {
            ArrayList arrayList = new ArrayList(LJIILJJIL(InterfaceC20107713fE.class));
            this.x = arrayList;
            Collections.sort(arrayList, new AComparatorS791S0100000_4(AFLambdaS454S0000000_40.get$arr$(3), 3));
        }
        List<InterfaceC20107713fE> list2 = this.x;
        Intrinsics.checkNotNull(list2);
        return list2;
    }

    public final void LJJIJL() {
        C841570Wt6 c841570Wt6 = SubtitleAndTranslationExp.LIZ;
        if (SubtitleAndTranslationExp.LIZ(this.c) && C23646098f.LIZ()) {
            LJIIIIZZ(new C20071213Yl(new C1682210tlg(17, new SubTitle(null, this.n, 0L))));
        }
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager.PlayHost
    public final InterfaceC20065613Wh LLLLIL() {
        WeakReference<IBaseListFragmentPanel> weakReference;
        C13L9 c13l9 = this.v;
        if (c13l9 == null || (weakReference = c13l9.LIZ) == null || weakReference.get() == null) {
            this.v = new C13L9(this.k.get(), this.f);
        }
        return this.v;
    }

    @Override // X.C1971507h8
    public final void onDetach() {
        super.onDetach();
        Fragment fragment = this.b;
        if (fragment == null) {
            C20106413f1 c20106413f1 = C20106413f1.LIZ;
            return;
        }
        C20106413f1.LIZ.getClass();
        InterfaceC20107513fC interfaceC20107513fCLIZ = C20106413f1.LIZ();
        if (interfaceC20107513fCLIZ != null) {
            interfaceC20107513fCLIZ.onDestroy();
        }
        QPlayVM qPlayVM = (QPlayVM) ViewModelProviders.of(fragment).get(QPlayVM.class);
        qPlayVM.c.removeObserver(C20106413f1.LJ);
        qPlayVM.mPausePlay.removeObserver(C20106413f1.LJFF);
        qPlayVM.g.removeObserver(C20106413f1.LJI);
        qPlayVM.f10002m.removeObserver(C20106413f1.LJII);
    }

    public final IFeedViewHolder LJJ(String str) {
        IBaseListFragmentPanel iBaseListFragmentPanelLJIILLIIL = LJIILLIIL();
        if (iBaseListFragmentPanelLJIILLIIL != null) {
            return iBaseListFragmentPanelLJIILLIIL.getViewHolderByAwemeId(str);
        }
        return null;
    }

    public final <T> T LJIIIIZZ(PlayerCommand<T> playerCommand) {
        C09DR c09drLJ;
        T t2;
        IFeedViewHolder iFeedViewHolderLJIIL = LJIIL();
        if (iFeedViewHolderLJIIL == null || (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) == null || (t2 = (T) c09drLJ.execCommand(playerCommand)) == null) {
            if (playerCommand != null) {
                return (T) playerCommand.LIZ();
            }
            return null;
        }
        return t2;
    }

    public final <T extends InterfaceC860503Hs> List<T> LJIILJJIL(Class<T> cls) {
        Fragment fragment = this.b;
        if (fragment != null) {
            return C1328480kZ9.LIZ(fragment).LIZJ(cls);
        }
        return new ArrayList();
    }

    public final void LJJIJIL(float f) {
        InterfaceC1684230tow interfaceC1684230towLIZLLL;
        IFeedViewHolder iFeedViewHolderLJIIL = LJIIL();
        if (iFeedViewHolderLJIIL != null && (interfaceC1684230towLIZLLL = DPlayerFeedUtilsKt.LIZLLL(iFeedViewHolderLJIIL)) != null) {
            InterfaceC2316108vc interfaceC2316108vcLIZ = interfaceC1684230towLIZLLL.LIZ();
            if (interfaceC2316108vcLIZ != null) {
                interfaceC2316108vcLIZ.LJFF();
            }
            C09DR player = interfaceC1684230towLIZLLL.getPlayer();
            if (player != null) {
                player.seek(f);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager.PlayHost
    public final boolean LLLLIILLL(String str) {
        View videoView;
        IFeedPlayerView feedPlayerView;
        if (str == null || str.length() == 0) {
            return false;
        }
        if (Intrinsics.areEqual(this.o.LJFF(), str)) {
            return this.o.LJ();
        }
        IFeedViewHolder iFeedViewHolderLJJ = LJJ(str);
        if (iFeedViewHolderLJJ != null && (feedPlayerView = iFeedViewHolderLJJ.getFeedPlayerView()) != null) {
            videoView = feedPlayerView.getVideoView();
        } else {
            videoView = null;
        }
        boolean z = videoView instanceof SurfaceView;
        this.o.LJIIL(str);
        this.o.LJIIJJI(z);
        return z;
    }

    public static void LJJIL(InterfaceC1685040tqF interfaceC1685040tqF) {
        if (!((Boolean) FeedVideoLoopPlayOpt.LIZ.getValue()).booleanValue()) {
            return;
        }
        int iLJJL = interfaceC1685040tqF.LJJL();
        if (interfaceC1685040tqF.LJFF() > 0) {
            iLJJL = interfaceC1685040tqF.LJFF();
        }
        int iLJJJLZIJ = interfaceC1685040tqF.LJJJLZIJ();
        if (interfaceC1685040tqF.LJJJJLL() > 0) {
            iLJJJLZIJ = interfaceC1685040tqF.LJJJJLL();
        }
        if (interfaceC1685040tqF.LJIIIZ() > 0 && iLJJL >= 0 && iLJJJLZIJ >= 0 && iLJJJLZIJ > iLJJL) {
            if (interfaceC1685040tqF.LJIIIZ() < iLJJL || interfaceC1685040tqF.LJIIIZ() > iLJJJLZIJ) {
                interfaceC1685040tqF.LJJJJL(iLJJL);
            }
        }
    }

    public final void LJJIII(Aweme aweme) {
        FragmentActivity activity;
        C09DR c09drLJ;
        Fragment fragment = this.b;
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        if (C1683800toF.LIZ(aweme)) {
            LJJII();
            return;
        }
        if (activity != null && C1970907h2.LIZ(activity).Yk1(aweme.getAid())) {
            LJJII();
            return;
        }
        for (InterfaceC20106713f4 interfaceC20106713f4 : LJIILJJIL(InterfaceC20106713f4.class)) {
            if (interfaceC20106713f4.LJJJ(aweme)) {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("muteVideo from ");
                sb.append(interfaceC20106713f4.m7());
                DPlayerLogger.LJIIIZ("PlayerControllerV2", "muteVideoIfNeeded", StringBuilderCache.release(sb), aweme.getAid(), null, null);
                LJJII();
                return;
            }
        }
        IFeedViewHolder iFeedViewHolderLJIIL = LJIIL();
        if (iFeedViewHolderLJIIL != null && (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) != null) {
            c09drLJ.unMute();
        }
    }

    public final void LJJIIJZLJL(IFeedViewHolder iFeedViewHolder) {
        Aweme aweme;
        String strLIZ;
        String desc;
        final String strLIZIZ = C16EO.LIZIZ(LJIIJJI());
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAid(...)");
        EventBusWrapper.post(new Object(strLIZIZ) { // from class: X.13fG
            {
                Intrinsics.checkNotNullParameter(strLIZIZ, "awemeId");
            }
        });
        if (iFeedViewHolder == null) {
            iFeedViewHolder = LJIIL();
        }
        Iterator it = LJIILJJIL(InterfaceC1690480tz1.class).iterator();
        while (it.hasNext()) {
            ((InterfaceC1690480tz1) it.next()).LJJ(iFeedViewHolder, this.i.LIZLLL());
        }
        String aid = null;
        if (iFeedViewHolder != null) {
            aweme = iFeedViewHolder.getAweme();
        } else {
            aweme = null;
        }
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        if (aweme != null && (desc = aweme.getDesc()) != null) {
            strLIZ = StringExtKt.LIZ(6, desc);
        } else {
            strLIZ = null;
            if (aweme != null) {
            }
            DPlayerLogger.LJIIIZ("PlayerControllerV2", "onPageSelect", strLIZ, aid, null, null);
        }
        aid = aweme.getAid();
        DPlayerLogger.LJIIIZ("PlayerControllerV2", "onPageSelect", strLIZ, aid, null, null);
    }

    public static Aweme LJIJI(IFeedViewHolder iFeedViewHolder, Aweme aweme) {
        if (!(iFeedViewHolder instanceof BaseFeedVideoViewHolder)) {
            return null;
        }
        Iterator<InterfaceC1652660t01> it = ((BaseFeedVideoViewHolder) iFeedViewHolder).LJIJJLI().iterator();
        while (it.hasNext()) {
            Aweme awemeLJIIJ = it.next().LJIIJ(aweme);
            if (awemeLJIIJ != null) {
                return awemeLJIIJ;
            }
        }
        return null;
    }

    public final void LJJIIJ(int i, boolean z) {
        this.s = z;
        if (this.q != i || this.r != z) {
            this.q = i;
            this.r = z;
            LJJIJLIJ(C19892812lf.LJI, !z);
        }
        Iterator it = LJIILJJIL(InterfaceC1690480tz1.class).iterator();
        while (it.hasNext()) {
            ((InterfaceC1690480tz1) it.next()).LIZJ(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0tyh] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.13Tr] */
    public PlayerControllerV2(final C19891112lO baseVariables, IBaseListFragmentPanel baseListFragmentPanel) {
        super(baseVariables.LIZ, baseVariables.LIZIZ);
        Intrinsics.checkNotNullParameter(baseVariables, "baseVariables");
        Intrinsics.checkNotNullParameter(baseListFragmentPanel, "baseListFragmentPanel");
        this.o = new FeedPlayCacheBean();
        this.q = -1;
        this.f9830t = true;
        this.y = new MaxSizeAndSafeGetNullMap(50);
        this.k = new WeakReference<>(baseListFragmentPanel);
        this.i = baseVariables;
        C19890712lK prepareComponent = ((BaseListFragmentPanel) baseListFragmentPanel).getPrepareComponent();
        Intrinsics.checkNotNullExpressionValue(prepareComponent, "getPrepareComponent(...)");
        this.j = prepareComponent;
        this.l = new C2399981IqX();
        final C19890712lK c19890712lK = this.j;
        final IBaseListFragmentPanel iBaseListFragmentPanelLJIILLIIL = LJIILLIIL();
        this.f9829m = new InterfaceC1689710txm(baseVariables, c19890712lK, iBaseListFragmentPanelLJIILLIIL) { // from class: X.13Tr
            public static final MaxSizeAndSafeGetNullMap i = new MaxSizeAndSafeGetNullMap(10);
            public final String a;
            public final C19891112lO b;
            public final IBaseListFragmentPanel c;
            public final WeakReference<IBaseListFragmentPanel> d;
            public final C19890712lK e;
            public List<C1328490kZA> f;
            public boolean g = true;
            public String h = "";

            @Override // X.InterfaceC1689710txm
            public final boolean LIZJ() {
                return true;
            }

            @Override // X.InterfaceC1689710txm
            public final boolean LJ() {
                return true;
            }

            @Override // X.InterfaceC1689710txm
            public final boolean LJFF() {
                return true;
            }

            @Override // X.InterfaceC1689710txm
            public final boolean LJIJJ() {
                return true;
            }

            @Override // X.InterfaceC1689710txm
            public final boolean LJJIII() {
                return true;
            }

            @Override // X.InterfaceC1689710txm
            public final boolean LJJIIJZLJL() {
                return true;
            }

            @Override // X.InterfaceC1689710txm
            public final boolean LJJIIZ() {
                return true;
            }

            @Override // X.InterfaceC1689710txm
            public final boolean LJJIJLIJ() {
                return true;
            }

            @Override // X.InterfaceC1689710txm
            public final boolean LJJIZ() {
                return true;
            }

            @Override // X.InterfaceC1689710txm
            public final boolean canUseSimReport() {
                return true;
            }

            @Override // X.InterfaceC1689710txm
            public final EventPlayType LJJIJIIJI() {
                return EventPlayType.VIDEO;
            }

            @Override // X.InterfaceC1689710txm
            public final BusinessType businessType() {
                return BusinessType.D_FEED;
            }

            public final String LIZLLL() {
                IBaseListFragmentPanel iBaseListFragmentPanelLJI = LJI();
                if (iBaseListFragmentPanelLJI != null) {
                    return iBaseListFragmentPanelLJI.getEnterFrom(false);
                }
                return "";
            }

            public final IBaseListFragmentPanel LJI() {
                if (PrePrepareComponentLeakAb.LIZ()) {
                    return this.d.get();
                }
                return this.c;
            }

            public final String LIZIZ() {
                if (TextUtils.isEmpty(this.h)) {
                    if (LJI() != null && TextUtils.equals(LIZLLL(), "homepage_mediumvideo")) {
                        this.h = "2";
                    } else {
                        this.h = "0";
                    }
                }
                return this.h;
            }

            public final List<C1328490kZA> LJII() {
                IBaseListFragmentPanel iBaseListFragmentPanelLJI = LJI();
                if (this.f == null && iBaseListFragmentPanelLJI != null && iBaseListFragmentPanelLJI.getFragment() != null) {
                    this.f = C1328480kZ9.LIZ(iBaseListFragmentPanelLJI.getFragment()).LIZJ(C1328490kZA.class);
                }
                return this.f;
            }

            public final IFeedViewHolder LJIIIZ(String str) {
                IBaseListFragmentPanel iBaseListFragmentPanelLJI = LJI();
                if (iBaseListFragmentPanelLJI == null) {
                    return null;
                }
                return iBaseListFragmentPanelLJI.getViewHolderByAwemeId(str);
            }

            public static int LJIIIIZZ(Aweme aweme) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (aweme.isAd() && awemeRawAdLIZIZ != null) {
                    if (awemeRawAdLIZIZ.isHardAd()) {
                        return 1;
                    }
                    return 2;
                }
                return 0;
            }

            public final boolean LJIIJ(String str) {
                if (this.g) {
                    AbstractC19517011Hh abstractC19517011Hh = this.b.LJIILL;
                    if ((abstractC19517011Hh instanceof C19516811Hf) && str != null && TextUtils.equals(str, abstractC19517011Hh.LIZ())) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            public final boolean LJIIJJI(String str) {
                if (this.g && str != null && TextUtils.equals(str, this.b.LJIILL.LIZ())) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1689710txm
            public final HashMap<String, Object> onReportPlayResponse(String key) {
                Aweme aweme;
                int i2;
                IFeedViewHolder iFeedViewHolderLJIIIZ = LJIIIZ(key);
                ActivityResultCaller fragment = null;
                if (iFeedViewHolderLJIIIZ == null || (aweme = iFeedViewHolderLJIIIZ.getAweme()) == null) {
                    return null;
                }
                IBaseListFragmentPanel iBaseListFragmentPanelLJI = LJI();
                String strLIZLLL = LIZLLL();
                FeedCacheLoader feedCacheLoader = FeedCacheLoader.LIZ;
                String aid = aweme.getAid();
                feedCacheLoader.getClass();
                boolean zLJIIJJI = FeedCacheLoader.LJIIJJI(aid);
                IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(aweme.getAid());
                sb.append(this.b.LIZIZ);
                C412050Fyy c412050FyyLIZLLL = iRequestIdServiceLJ.LIZLLL(StringBuilderCache.release(sb));
                boolean zLIZ = C512801sR.LIZ(key, "video_request_response");
                C512801sR.LIZIZ(key, "video_request_response");
                HashMap<String, Object> map = new HashMap<>();
                map.put("enter_from", strLIZLLL);
                map.put("aweme_type", Integer.valueOf(aweme.getAwemeType()));
                map.put("is_first", Integer.valueOf(zLIZ ? 1 : 0));
                map.put("request_id", c412050FyyLIZLLL.LIZ);
                map.put("feed_tab", Feed0VVManagerUtils.LIZJ());
                map.put("top_activity", Feed0VVManagerUtils.LIZIZ());
                map.put("is_from_familiar_cache", Integer.valueOf(aweme.isFromFamiliarCache()));
                map.put("is_from_feed_cache", String.valueOf(zLJIIJJI ? 1 : 0));
                Object otherParam = aweme.getOtherParam("follow_feed_cache_type");
                if (otherParam != null) {
                    map.put("follow_feed_cache_type", otherParam);
                }
                Object otherParam2 = aweme.getOtherParam("follow_feed_aid_cache_preload_trigger");
                if (otherParam != null) {
                    map.put("follow_feed_aid_cache_preload_trigger", otherParam2);
                }
                if (!AppMonitor.INSTANCE.isAppBackground()) {
                    i2 = 2;
                } else {
                    i2 = 3;
                }
                map.put("status", Integer.valueOf(i2));
                if (iBaseListFragmentPanelLJI != null) {
                    fragment = iBaseListFragmentPanelLJI.getFragment();
                }
                if (fragment instanceof InterfaceC202564147r) {
                    FeedLiveShareParams feedLiveShareParamsNT = ((InterfaceC202564147r) fragment).NT();
                    if (!TextUtils.isEmpty(feedLiveShareParamsNT.getCoPlayWatchType())) {
                        map.put("co_play_type", feedLiveShareParamsNT.getCoPlayWatchType());
                    }
                }
                map.put("is_medium_video_page", LIZIZ());
                LIZ(map, iFeedViewHolderLJIIIZ);
                List<C1328490kZA> listLJII = LJII();
                if (listLJII != null) {
                    Iterator<C1328490kZA> it = listLJII.iterator();
                    while (it.hasNext()) {
                        it.next().getClass();
                        Intrinsics.checkNotNullParameter(key, "key");
                    }
                }
                return map;
            }

            @Override // X.InterfaceC1689710txm
            public final HashMap<String, Object> onReportPreparePlay(String key) {
                Aweme aweme;
                JSONObject mobBaseJsonObject;
                Object obj;
                HashMap map;
                C19894212lt commonEnvData;
                i.put(key, Long.valueOf(System.currentTimeMillis()));
                IFeedViewHolder iFeedViewHolderLJIIIZ = LJIIIZ(key);
                if (iFeedViewHolderLJIIIZ == null || (aweme = iFeedViewHolderLJIIIZ.getAweme()) == null) {
                    return null;
                }
                if (key != null && C512801sR.LIZ == null) {
                    HashMap map2 = new HashMap();
                    Boolean bool = Boolean.TRUE;
                    map2.put("video_block", bool);
                    map2.put("video_request", bool);
                    map2.put("video_play_end", bool);
                    map2.put("video_play_failed", bool);
                    map2.put("video_play_quality", bool);
                    map2.put("video_request_response", bool);
                    C512801sR.LIZ = new Pair<>(key, map2);
                }
                IBaseListFragmentPanel iBaseListFragmentPanelLJI = LJI();
                FeedCacheLoader feedCacheLoader = FeedCacheLoader.LIZ;
                String aid = aweme.getAid();
                feedCacheLoader.getClass();
                boolean zLJIIJJI = FeedCacheLoader.LJIIJJI(aid);
                Object objLIZLLL = LIZLLL();
                HashMap<String, Object> map3 = new HashMap<>();
                map3.put("play_order", Integer.valueOf(this.b.LJIIIIZZ));
                map3.put("enter_from", objLIZLLL);
                map3.put("aweme_type", Integer.valueOf(aweme.getAwemeType()));
                map3.put("is_ad", Integer.valueOf(aweme.isAd() ? 1 : 0));
                map3.put("sub_is_ad", Integer.valueOf(LJIIIIZZ(aweme)));
                C13WZ.a.getClass();
                map3.put("is_weak_net_status", Integer.valueOf(C13WZ.b.get()));
                map3.put("vpr_network_quality", Integer.valueOf(TTNetInit.getEffectiveConnectionType()));
                map3.put("feed_tab", Feed0VVManagerUtils.LIZJ());
                map3.put("top_activity", Feed0VVManagerUtils.LIZIZ());
                map3.put("is_from_familiar_cache", Integer.valueOf(aweme.isFromFamiliarCache()));
                map3.put("is_from_feed_cache", String.valueOf(zLJIIJJI ? 1 : 0));
                Object otherParam = aweme.getOtherParam("follow_feed_cache_type");
                if (otherParam != null) {
                    map3.put("follow_feed_cache_type", otherParam);
                }
                Object otherParam2 = aweme.getOtherParam("follow_feed_aid_cache_preload_trigger");
                if (otherParam != null) {
                    map3.put("follow_feed_aid_cache_preload_trigger", otherParam2);
                }
                if (aweme.getVideo() != null) {
                    map3.put("is_private_video", Integer.valueOf(aweme.getVideo().isNeedSetCookie() ? 1 : 0));
                }
                map3.put("is_voice_video", "0");
                IBaseListFragmentPanel iBaseListFragmentPanelLJI2 = LJI();
                if (iBaseListFragmentPanelLJI2 != null) {
                    mobBaseJsonObject = iBaseListFragmentPanelLJI2.getMobBaseJsonObject();
                } else {
                    mobBaseJsonObject = null;
                }
                map3.put("request_id", mobBaseJsonObject.optString("request_id"));
                map3.put("cache_completed", Integer.valueOf(C13S7.LJIIIZ(null, aweme) ? 1 : 0));
                if (C21629519e6.LJJLI(aweme)) {
                    obj = "story";
                } else {
                    obj = "";
                }
                map3.put("business_scene", obj);
                map3.put("is_story", Integer.valueOf(C21629519e6.LJJJLZIJ(aweme) ? 1 : 0));
                map3.put("is_24_story", Integer.valueOf(C21629519e6.LJJL(aweme) ? 1 : 0));
                if (!aweme.isCopyRightLongVideo()) {
                    map = new HashMap();
                } else {
                    map = new HashMap();
                    map.put("album_id", C1695730u7U.LJIIZILJ(aweme));
                    map.put("episode_id", C1695730u7U.LJIJJLI(aweme));
                    map.put("lvideo_payment_type", String.valueOf(C1695730u7U.LJFF(aweme)));
                }
                map3.putAll(map);
                map3.put("is_medium_video_page", LIZIZ());
                LIZ(map3, iFeedViewHolderLJIIIZ);
                if (iBaseListFragmentPanelLJI != null && (commonEnvData = iBaseListFragmentPanelLJI.getCommonEnvData(aweme)) != null) {
                    commonEnvData.LIZIZ(map3);
                }
                C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
                if (!c1697760uAl.LJIILIIL(aweme) && c1697760uAl.LJIIL(aweme)) {
                    map3.put("is_charge_content", 1);
                }
                Map<? extends String, ? extends Object> mapLJJIJIIJI = PlayletServiceProvider.INSTANCE.getPlayletHelper().LJJIJIIJI(aweme, this.a);
                if (mapLJJIJIIJI != null) {
                    map3.putAll(mapLJJIJIIJI);
                }
                List<C1328490kZA> listLJII = LJII();
                if (listLJII != null) {
                    Iterator<C1328490kZA> it = listLJII.iterator();
                    while (it.hasNext()) {
                        it.next().getClass();
                        Intrinsics.checkNotNullParameter(key, "key");
                    }
                }
                return map3;
            }

            public final void LIZ(HashMap<String, Object> map, IFeedViewHolder iFeedViewHolder) {
                String str;
                IBaseListFragmentPanel iBaseListFragmentPanelLJI = LJI();
                if (iBaseListFragmentPanelLJI != null) {
                    if (iBaseListFragmentPanelLJI.isDetail()) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    map.put("in_detail_feed", str);
                    if (iFeedViewHolder instanceof VideoViewHolder) {
                        map.put("cur_page_draw_order", Integer.valueOf(((VideoViewHolder) iFeedViewHolder).N));
                    }
                    map.put("cur_page_play_order", Integer.valueOf(this.b.LJIJJ));
                }
            }

            @Override // X.InterfaceC1689710txm
            public final HashMap onReportPlayFailed(int i2, String key) {
                Aweme aweme;
                int iIntValue;
                String str;
                C19894212lt commonEnvData;
                IFeedViewHolder iFeedViewHolderLJIIIZ = LJIIIZ(key);
                JSONObject mobBaseJsonObject = null;
                if (iFeedViewHolderLJIIIZ == null || (aweme = iFeedViewHolderLJIIIZ.getAweme()) == null) {
                    return null;
                }
                Integer num = this.b.LJIILJJIL.get(aweme.getAid());
                IBaseListFragmentPanel iBaseListFragmentPanelLJI = LJI();
                String strLIZLLL = LIZLLL();
                FeedCacheLoader feedCacheLoader = FeedCacheLoader.LIZ;
                String aid = aweme.getAid();
                feedCacheLoader.getClass();
                boolean zLJIIJJI = FeedCacheLoader.LJIIJJI(aid);
                boolean zLIZ = C512801sR.LIZ(key, "video_play_failed");
                C512801sR.LIZIZ(key, "video_play_failed");
                HashMap<String, Object> map = new HashMap<>();
                map.put("enter_from", strLIZLLL);
                map.put("is_ad", Integer.valueOf(aweme.isAd() ? 1 : 0));
                map.put("sub_is_ad", Integer.valueOf(LJIIIIZZ(aweme)));
                map.put("vpf_network_quality", Integer.valueOf(TTNetInit.getEffectiveConnectionType()));
                map.put("aweme_type", Integer.valueOf(aweme.getAwemeType()));
                map.put("is_mentor", Integer.valueOf(iFeedViewHolderLJIIIZ.getAweme().isMeteor));
                map.put("is_first", Integer.valueOf(zLIZ ? 1 : 0));
                map.put("feed_tab", Feed0VVManagerUtils.LIZJ());
                if (num == null) {
                    iIntValue = 0;
                } else {
                    iIntValue = num.intValue();
                }
                map.put("retry_cnt", Integer.valueOf(iIntValue));
                map.put("top_activity", Feed0VVManagerUtils.LIZIZ());
                map.put("is_from_familiar_cache", Integer.valueOf(aweme.isFromFamiliarCache()));
                map.put("payment_status", Integer.valueOf(iFeedViewHolderLJIIIZ.getAweme().getSeriesPaidStatus()));
                map.put("is_from_feed_cache", String.valueOf(zLJIIJJI ? 1 : 0));
                Object otherParam = aweme.getOtherParam("follow_feed_cache_type");
                if (otherParam != null) {
                    map.put("follow_feed_cache_type", otherParam);
                }
                Object otherParam2 = aweme.getOtherParam("follow_feed_aid_cache_preload_trigger");
                if (otherParam != null) {
                    map.put("follow_feed_aid_cache_preload_trigger", otherParam2);
                }
                if (aweme.getVideo() != null) {
                    map.put("is_private_video", Integer.valueOf(aweme.getVideo().isNeedSetCookie() ? 1 : 0));
                }
                String str2 = "0";
                map.put("is_voice_video", "0");
                IBaseListFragmentPanel iBaseListFragmentPanelLJI2 = LJI();
                if (iBaseListFragmentPanelLJI2 != null) {
                    mobBaseJsonObject = iBaseListFragmentPanelLJI2.getMobBaseJsonObject();
                }
                map.put("request_id", mobBaseJsonObject.optString("request_id"));
                if (C21629519e6.LJJLI(aweme)) {
                    str = "story";
                } else {
                    str = "";
                }
                map.put("business_scene", str);
                if (C21629519e6.LJJLIIIJLJLI(iFeedViewHolderLJIIIZ.getAweme()) || !TextUtils.isEmpty(iFeedViewHolderLJIIIZ.getAweme().getStoryWrappedAwemeId())) {
                    str2 = ProfileManager.VERSION;
                }
                map.put("is_fast", str2);
                map.put("is_story", Integer.valueOf(C21629519e6.LJJJLZIJ(aweme) ? 1 : 0));
                map.put("is_24_story", Integer.valueOf(C21629519e6.LJJL(aweme) ? 1 : 0));
                if (iBaseListFragmentPanelLJI != null && (commonEnvData = iBaseListFragmentPanelLJI.getCommonEnvData(aweme)) != null) {
                    commonEnvData.LIZIZ(map);
                }
                if (LJIIJ(key)) {
                    map.put("resume_from_outer_subtag", this.a);
                }
                map.put("is_business_alive_first_play", Boolean.valueOf(LJIIJJI(key)));
                if (this.g) {
                    if (!(this.b.LJIILL instanceof C19517111Hi)) {
                        this.g = !TextUtils.equals(key, r1.LIZ());
                    }
                }
                C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
                if (!c1697760uAl.LJIILIIL(aweme) && c1697760uAl.LJIIL(aweme)) {
                    map.put("is_charge_content", 1);
                }
                Map mapLJJIJIIJI = PlayletServiceProvider.INSTANCE.getPlayletHelper().LJJIJIIJI(aweme, this.a);
                if (mapLJJIJIIJI != null) {
                    map.putAll(mapLJJIJIIJI);
                }
                map.put("is_medium_video_page", LIZIZ());
                map.putAll(C13T3.LIZ(aweme, strLIZLLL));
                LIZ(map, iFeedViewHolderLJIIIZ);
                List<C1328490kZA> listLJII = LJII();
                if (listLJII != null) {
                    Iterator<C1328490kZA> it = listLJII.iterator();
                    while (it.hasNext()) {
                        it.next().getClass();
                        Intrinsics.checkNotNullParameter(key, "key");
                    }
                }
                return map;
            }

            /* JADX WARN: Removed duplicated region for block: B:44:0x01f9  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0232  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x024e  */
            @Override // X.InterfaceC1689710txm
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.HashMap<java.lang.String, java.lang.Object> onReportVideoBuffering(java.lang.String r14, boolean r15) {
                /*
                    Method dump skipped, instructions count: 674
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20058813Tr.onReportVideoBuffering(java.lang.String, boolean):java.util.HashMap");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:119:0x02f4  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x012f  */
            /* JADX WARN: Removed duplicated region for block: B:98:0x027c  */
            @Override // X.InterfaceC1689710txm
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.HashMap<java.lang.String, java.lang.Object> LJJIJIIJIL(java.lang.String r28, org.json.JSONObject r29) {
                /*
                    Method dump skipped, instructions count: 1513
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20058813Tr.LJJIJIIJIL(java.lang.String, org.json.JSONObject):java.util.HashMap");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:170:0x0472  */
            /* JADX WARN: Removed duplicated region for block: B:92:0x02ba A[PHI: r16
              0x02ba: PHI (r16v3 int) = (r16v2 int), (r16v5 int) binds: [B:90:0x02b2, B:51:0x0149] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:93:0x02be  */
            /* JADX WARN: Removed duplicated region for block: B:95:0x02c8  */
            @Override // X.InterfaceC1689710txm
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.HashMap<java.lang.String, java.lang.Object> LJJJI(java.lang.String r25, boolean r26) {
                /*
                    Method dump skipped, instructions count: 1310
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20058813Tr.LJJJI(java.lang.String, boolean):java.util.HashMap");
            }

            {
                this.a = baseVariables.LIZ;
                this.b = baseVariables;
                this.e = c19890712lK;
                if (PrePrepareComponentLeakAb.LIZ()) {
                    this.d = new WeakReference<>(iBaseListFragmentPanelLJIILLIIL);
                } else {
                    this.c = iBaseListFragmentPanelLJIILLIIL;
                }
            }
        };
        this.n = new InterfaceC20072113Yu() { // from class: X.0tyh
            @Override // X.InterfaceC20072113Yu
            public final void onSubInfo(String info) {
                FeedPlayerContext feedPlayerContext;
                String aid;
                Intrinsics.checkNotNullParameter(info, "info");
                InterfaceC1659530tB6 interfaceC1659530tB6LJIILL = this.LIZ.LJIILL();
                if (interfaceC1659530tB6LJIILL != null && (feedPlayerContext = interfaceC1659530tB6LJIILL.feedPlayerContext()) != null) {
                    Aweme awemeLJIIJJI = this.LIZ.LJIIJJI();
                    if (awemeLJIIJJI != null) {
                        aid = awemeLJIIJJI.getAid();
                    } else {
                        aid = null;
                    }
                    FeedSubtitleInfoParam feedSubtitleInfoParam = new FeedSubtitleInfoParam(aid, info);
                    Iterator it = ((ArrayList) feedPlayerContext.LJJ()).iterator();
                    while (it.hasNext()) {
                        ((FeedPlayListener) it.next()).SL(feedSubtitleInfoParam);
                    }
                    Iterator<FeedPlayListener> it2 = feedPlayerContext.LJJII(FeedPlayContextObserver.X0).iterator();
                    while (it2.hasNext()) {
                        it2.next().SL(feedSubtitleInfoParam);
                    }
                }
            }
        };
        FeedScreenAdaptVn feedScreenAdaptVn = FeedScreenAdaptVn.LJII;
        if (C20083413bJ.LIZ == null) {
            C20083413bJ.LIZ = FeedScreenAdaptVn.LJII;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(com.ss.android.ugc.aweme.feed.model.Aweme r8, X.InterfaceC1685040tqF r9) {
        /*
            r7 = this;
            X.13f8 r1 = r7.LJIIIZ()
            r6 = 0
            if (r1 == 0) goto L5d
            androidx.fragment.app.Fragment r0 = r7.b
            boolean r0 = r1.LJIJJLI(r0)
        Ld:
            r5 = 1
            if (r0 == 0) goto L32
            boolean r0 = r7.LLLLIIIILLL()
            if (r0 == 0) goto L2e
            X.13f8 r1 = r7.LJIIIZ()
            if (r1 == 0) goto L2e
            androidx.fragment.app.Fragment r0 = r7.b
            X.1ISL r0 = r1.LJJIIZ(r0, r8, r5)
            if (r0 == 0) goto L2e
            r9.LIZJ(r5)
            r9.LJIIJ(r0)
        L2a:
            r9.LJIJ()
            return
        L2e:
            r9.LIZJ(r6)
            goto L2a
        L32:
            boolean r0 = r7.LLLLIIIILLL()
            r3 = 0
            if (r0 == 0) goto L59
            X.13f8 r1 = r7.LJIIIZ()
            if (r1 == 0) goto L59
            androidx.fragment.app.Fragment r0 = r7.b
            long r1 = r1.LJJJIL(r0, r8, r5)
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L59
            r9.LIZJ(r5)
            r9.setProcessAudioAddr(r1)
            X.13f9 r0 = new X.13f9
            r0.<init>()
            r9.LJI(r0)
            goto L2a
        L59:
            r9.LIZJ(r6)
            goto L2a
        L5d:
            r0 = 0
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.controller.PlayerControllerV2.LJII(com.ss.android.ugc.aweme.feed.model.Aweme, X.0tqF):void");
    }

    public final int LJIIZILJ(Aweme aweme, String str) {
        for (InterfaceC20106713f4 interfaceC20106713f4 : LJIILJJIL(InterfaceC20106713f4.class)) {
            int iLJJIJIIJI = interfaceC20106713f4.LJJIJIIJI(aweme, this.c, str);
            if (iLJJIJIIJI >= 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startPlay-");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(interfaceC20106713f4.m7());
                sb2.append(" set play time: ");
                sb2.append(iLJJIJIIJI);
                LJJIJ(aweme, strRelease, StringBuilderCache.release(sb2));
                return iLJJIJIIJI;
            }
        }
        int iLIZLLL = (int) C1693360u3f.LIZLLL(aweme, LIZ(), str);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("startPlay-");
        sb3.append(str);
        String strRelease2 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("continuePlayTime: ");
        sb4.append(iLIZLLL);
        LJJIJ(aweme, strRelease2, StringBuilderCache.release(sb4));
        if (iLIZLLL <= 0) {
            return 0;
        }
        return iLIZLLL;
    }

    public final String LJJJI(int i, Aweme aweme) {
        IFeedViewHolder iFeedViewHolderLJIIL;
        C09DR c09drLJ;
        DPlayerState playerState;
        if (TraceDumpManager.LIZ && !C21629519e6.LJJJJI(aweme) && ((iFeedViewHolderLJIIL = LJIIL()) == null || (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) == null || (playerState = c09drLJ.getPlayerState()) == null || playerState.getStatus() < 3)) {
            TraceDumpManager.LJI(1, aweme.getAid());
            TraceDumpManager.LJ(aweme.getAid(), "try_play_ui", false);
        }
        String strLJJIJIIJIL = LJJIJIIJIL(i, aweme);
        IBaseListFragmentPanel iBaseListFragmentPanelLJIILLIIL = LJIILLIIL();
        if (iBaseListFragmentPanelLJIILLIIL != null) {
            iBaseListFragmentPanelLJIILLIIL.handleMobShowEvent();
        }
        C1695620u7J.LIZIZ.LJIILJJIL(aweme, iBaseListFragmentPanelLJIILLIIL);
        if (TraceDumpManager.LIZ) {
            TraceDumpManager.LIZLLL(aweme.getAid(), "try_play_ui", false);
        }
        return strLJJIJIIJIL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, androidx.lifecycle.ViewModel] */
    @Override // X.C1971507h8
    public final void LIZIZ(Activity context, Fragment fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = context;
        this.b = fragment;
        C2399981IqX c2399981IqX = this.l;
        c2399981IqX.getClass();
        ViewModelProviders.of(fragment).get(QPlayVM.class);
        Iterator<InterfaceC2399991IqY> it = c2399981IqX.a.iterator();
        while (it.hasNext()) {
            it.next().LJFF(fragment);
        }
        C20124213ht.LIZ.getClass();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r0 = ViewModelProviders.of(fragment).get((Class<??>) QPlayVM.class);
        objectRef.element = r0;
        ((QPlayVM) r0).c.observe(fragment, new Observer() { // from class: X.13hr
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C20124213ht.LIZIZ = 0L;
                C20124213ht.LIZJ = System.currentTimeMillis();
                C086L c086l = C086L.LIZ;
                Tc21VideoTimerUtils$renderFirstFrame$1 tc21VideoTimerUtils$renderFirstFrame$1 = new Tc21VideoTimerUtils$renderFirstFrame$1();
                c086l.getClass();
                C086L.LIZ(tc21VideoTimerUtils$renderFirstFrame$1);
            }
        });
        ((QPlayVM) objectRef.element).mPausePlay.observe(fragment, new Observer() { // from class: X.13hs
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                if (C20124213ht.LIZJ > 0) {
                    C20124213ht.LIZIZ += System.currentTimeMillis() - C20124213ht.LIZJ;
                }
                C20124213ht.LIZJ = -1L;
                C086L c086l = C086L.LIZ;
                Tc21VideoTimerUtils$pausePlay$1 tc21VideoTimerUtils$pausePlay$1 = (Tc21VideoTimerUtils$pausePlay$1) new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.tc21.Tc21VideoTimerUtils$pausePlay$1
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        String str = C20124213ht.LIZLLL;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("pausePlay, totalTime is ");
                        sb.append(C20124213ht.LIZIZ);
                        CrashlyticsWrapper.log(3, str, StringBuilderCache.release(sb));
                        return Unit.INSTANCE;
                    }
                };
                c086l.getClass();
                C086L.LIZ(tc21VideoTimerUtils$pausePlay$1);
            }
        });
        ((QPlayVM) objectRef.element).e.observe(fragment, new AObjectS92S0200000_40(objectRef, fragment, 14));
        C20106413f1 c20106413f1 = C20106413f1.LIZ;
        QPlayVM qPlayVM = (QPlayVM) ViewModelProviders.of(fragment).get(QPlayVM.class);
        qPlayVM.c.observe(fragment, C20106413f1.LJ);
        qPlayVM.mPausePlay.observe(fragment, C20106413f1.LJFF);
        qPlayVM.g.observe(fragment, C20106413f1.LJI);
        qPlayVM.f10002m.observe(fragment, C20106413f1.LJII);
    }

    public final void LJI(InterfaceC1685040tqF interfaceC1685040tqF, Video video) {
        String sourceId;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        SimVideo video2;
        VideoUrlModel playAddr = video.getPlayAddr();
        if (playAddr != null) {
            sourceId = playAddr.getSourceId();
        } else {
            sourceId = null;
        }
        if (!C1256520ih5.LIZLLL && PlayerSettingCenter.INSTANCE.getCOLD_BOOT_VIDEO_FLAG_ENABLE() && (video2 = interfaceC1685040tqF.getVideo()) != null) {
            video2.setColdBoot(true);
        }
        boolean zLIZ = C1256520ih5.LIZ(sourceId);
        Bundle bundleLIZ = C13Z2.LIZ(video.getMeta());
        interfaceC1685040tqF.LJJJJZI(video.isNeedSetCookie());
        interfaceC1685040tqF.LJJJIL(video.isForceUseSoftwareDecode());
        if (zLIZ && ColdBootPlayerCallbackPriorExperiment.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        interfaceC1685040tqF.LJIILL(z);
        if (zLIZ && C223000mn.LIZ) {
            z2 = true;
        } else {
            z2 = false;
        }
        interfaceC1685040tqF.LJJIL(z2);
        if (zLIZ && ColdBootPlayResumeNeverPrepareExp.LIZ()) {
            z3 = true;
        } else {
            z3 = false;
        }
        interfaceC1685040tqF.LJIJJ(z3);
        if (zLIZ && ColdBootDisablePlayerRecreateV2Exp.LIZ()) {
            z4 = true;
        } else {
            z4 = false;
        }
        interfaceC1685040tqF.LJJJLL(z4);
        interfaceC1685040tqF.LJIIJJI(LLLLIILLL(sourceId));
        interfaceC1685040tqF.LJJIJIIJI((C13L9) LLLLIL());
        interfaceC1685040tqF.LJJIIZI(bundleLIZ);
        C20073713Zk.LJFF = false;
        if (bundleLIZ.getInt("use_effect", 0) == 1) {
            interfaceC1685040tqF.setSubTag("nake_3d");
            DPlayerLogger.LJIIIZ("PlayerControllerV2", "commonDPlayConfig", " setAutoStereoscopyParams true", sourceId, null, null);
        }
        LJJIL(interfaceC1685040tqF);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x026b A[Catch: all -> 0x040c, TryCatch #0 {all -> 0x040c, blocks: (B:40:0x00e6, B:42:0x00ec, B:44:0x00f2, B:46:0x0100, B:48:0x0106, B:50:0x0110, B:52:0x0116, B:54:0x011c, B:56:0x0122, B:58:0x0126, B:59:0x012a, B:61:0x0138, B:63:0x013e, B:65:0x0144, B:67:0x014e, B:69:0x0152, B:70:0x015b, B:76:0x0175, B:78:0x017b, B:79:0x017f, B:81:0x0185, B:83:0x0191, B:84:0x01b8, B:86:0x01be, B:88:0x01c4, B:90:0x01d9, B:92:0x01df, B:94:0x01f2, B:95:0x01fc, B:97:0x0202, B:101:0x0213, B:103:0x0231, B:105:0x0235, B:107:0x024f, B:108:0x0252, B:110:0x0265, B:118:0x0287, B:112:0x026b, B:114:0x0279, B:116:0x0281, B:119:0x02a1, B:98:0x020c), top: B:179:0x00e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0287 A[Catch: all -> 0x040c, TryCatch #0 {all -> 0x040c, blocks: (B:40:0x00e6, B:42:0x00ec, B:44:0x00f2, B:46:0x0100, B:48:0x0106, B:50:0x0110, B:52:0x0116, B:54:0x011c, B:56:0x0122, B:58:0x0126, B:59:0x012a, B:61:0x0138, B:63:0x013e, B:65:0x0144, B:67:0x014e, B:69:0x0152, B:70:0x015b, B:76:0x0175, B:78:0x017b, B:79:0x017f, B:81:0x0185, B:83:0x0191, B:84:0x01b8, B:86:0x01be, B:88:0x01c4, B:90:0x01d9, B:92:0x01df, B:94:0x01f2, B:95:0x01fc, B:97:0x0202, B:101:0x0213, B:103:0x0231, B:105:0x0235, B:107:0x024f, B:108:0x0252, B:110:0x0265, B:118:0x0287, B:112:0x026b, B:114:0x0279, B:116:0x0281, B:119:0x02a1, B:98:0x020c), top: B:179:0x00e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0407  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZ(int r19, final com.ss.android.ugc.aweme.feed.model.Aweme r20) {
        /*
            Method dump skipped, instructions count: 1048
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.controller.PlayerControllerV2.LJJIIZ(int, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x062a  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x05dc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0211  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJIJIIJIL(int r32, com.ss.android.ugc.aweme.feed.model.Aweme r33) {
        /*
            Method dump skipped, instructions count: 1663
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.controller.PlayerControllerV2.LJJIJIIJIL(int, com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x023e, code lost:
    
        if (r1 > 0) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x026c, code lost:
    
        if (X.C13U1.LIZ().LJJIIZI(r14) == false) goto L269;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x0581, code lost:
    
        if (r0 != false) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0593, code lost:
    
        r19.i.LJIILIIL = r7;
        r0 = X.C469520IMp.LIZ;
        X.C469520IMp.LIZJ(7, r7.getAid(), true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x05a1, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ(X.AbstractC19892712le r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 1463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.controller.PlayerControllerV2.LJJIJLIJ(X.12le, boolean):void");
    }

    public final void LJJIJ(Aweme aweme, String str, String str2) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        DPlayerLogger.LJIIIZ("ContinuePlayHelper", str, str2, aid, this.c, null);
    }

    public final boolean LJFF(Aweme aweme, Video video, Bundle bundle) {
        IFeedViewHolder iFeedViewHolderLJIIL;
        C09DR c09drLJ;
        int iLJIILIIL;
        boolean z;
        if (video == null || (iFeedViewHolderLJIIL = LJIIL()) == null || (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) == null || (iLJIILIIL = c09drLJ.LJIILIIL()) < 2 || iLJIILIIL > 5) {
            return false;
        }
        String str = C1693360u3f.LIZ;
        String aid = aweme.getAid();
        if (C1693360u3f.LIZLLL && Intrinsics.areEqual(aid, C1693360u3f.LIZJ)) {
            z = true;
        } else {
            z = false;
        }
        C1693360u3f.LIZLLL = false;
        if (z) {
            return false;
        }
        boolean zLJIILIIL = C20073713Zk.LJIILIIL(video, bundle);
        if ((!DPlayerFeedUtilsKt.LIZIZ(c09drLJ, c09drLJ.LJLJJLL()) && !DPlayerFeedUtilsKt.LIZ(c09drLJ, video.getPlayAddrH265()) && !DPlayerFeedUtilsKt.LIZ(c09drLJ, video.getPlayAddrH264())) || zLJIILIIL) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJJ(com.ss.android.ugc.aweme.feed.model.Aweme r25, boolean r26, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r27) {
        /*
            Method dump skipped, instructions count: 1387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.controller.PlayerControllerV2.LJJJ(com.ss.android.ugc.aweme.feed.model.Aweme, boolean, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder):java.lang.String");
    }
}
