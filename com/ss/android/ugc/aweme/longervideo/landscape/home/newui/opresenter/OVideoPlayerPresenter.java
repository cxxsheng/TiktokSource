package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter;

import X.C093E;
import X.C094F;
import X.C09C5;
import X.C09CE;
import X.C09DP;
import X.C09DR;
import X.C09DT;
import X.C0G0D;
import X.C0IP2;
import X.C1318960kJn;
import X.C1671290tU4;
import X.C1678910tgM;
import X.C1683190tnG;
import X.C1689340txB;
import X.C1692800u2l;
import X.C1693090u3E;
import X.C1693360u3f;
import X.C1695730u7U;
import X.C1697760uAl;
import X.C20055313Si;
import X.C20848816bT;
import X.C2272281Dq3;
import X.C2315108vS;
import X.C2324908x2;
import X.C2399211IpI;
import X.C459680Htb;
import X.InterfaceC1684230tow;
import X.InterfaceC1685040tqF;
import X.InterfaceC1689720txn;
import X.InterfaceC1689750txq;
import Y.AObjectS144S0100000_4;
import Y.AObserverS238S0100000_4;
import android.app.Activity;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlaybackModeConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlaySwitchOptConfig;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.experiments.PortraitSupportTimingCloseExp;
import com.ss.android.ugc.aweme.compliance.api.model.TimingCloseType;
import com.ss.android.ugc.aweme.exp.LVideoPaySetting;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DashVideoInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.utils.CastUtils;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeBgAudioPlayFixExp;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeContinuePlayExp;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeExitPauseExp;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeSupportPiPExp;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeUnSelectStopExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OVideoPlayerPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.ml.video.ab.LVideoSkipOpt;
import com.ss.android.ugc.aweme.ml.video.ab.RelatedPaymentNewUIExp;
import com.ss.android.ugc.aweme.ml.video.db.AlbumExtDao;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.modules.physical.OPhysicalArea;
import com.ss.android.ugc.aweme.o.pip.OIPiPService;
import com.ss.android.ugc.aweme.o.pip.OPiPService;
import com.ss.android.ugc.aweme.pay.PayViewModel;
import com.ss.android.ugc.aweme.payment.mix.MixPaymentSetting;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.simplayer.tt.DashPlayHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ugc.aweme.PreviewConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS119S0110000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class OVideoPlayerPresenter extends LandscapeFragmentBasePresenter {
    public final C09DP A;
    public String B;
    public final AObjectS144S0100000_4 C;
    public final AObjectS144S0100000_4 D;
    public C094F E;
    public final Lazy F;
    public final Lazy G;
    public final C1683190tnG H;
    public LandscapeFeedItem u;
    public final Lazy v;
    public final Lazy w;
    public LandscapeActivityVM x;
    public boolean y;
    public boolean z;

    public final C09DT LLLILZJ() {
        return (C09DT) this.w.getValue();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        LLLJL("unbind");
        EventBusWrapper.unregister(this);
    }

    public final boolean LLLIL() {
        if (LLJZ().xl1()) {
            return false;
        }
        LandscapeFeedItem landscapeFeedItem = this.u;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        Aweme aweme = landscapeFeedItem.getAweme();
        if (aweme != null && aweme.isCopyRightLongVideo()) {
            return false;
        }
        return true;
    }

    public final boolean LLLJIL() {
        LandscapeActivityVM landscapeActivityVMLLJZ = LLJZ();
        LandscapeFeedItem landscapeFeedItem = this.u;
        LandscapeFeedItem landscapeFeedItem2 = null;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        if (!landscapeActivityVMLLJZ.al1(landscapeFeedItem)) {
            LandscapeActivityVM landscapeActivityVMLLJZ2 = LLJZ();
            LandscapeFeedItem landscapeFeedItem3 = this.u;
            if (landscapeFeedItem3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            } else {
                landscapeFeedItem2 = landscapeFeedItem3;
            }
            if (!landscapeActivityVMLLJZ2.Fl1(landscapeFeedItem2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLII() {
        QArchLiveData<Boolean> qArchLiveData;
        this.k = true;
        if (!LLLIILIL()) {
            LLLJL("onFragmentResumed, can not play");
            return;
        }
        CommentService.LIZ.getClass();
        if (CommentServiceImpl.LLLL().LLIIIZ(getQContext().context())) {
            LLLJL("CommentService isNeedInterceptResumePlayFromCommentInput");
            return;
        }
        if (C2399211IpI.LIZIZ.LJJIIZI()) {
            C09DT c09dtLLLILZJ = LLLILZJ();
            if (c09dtLLLILZJ != null) {
                c09dtLLLILZJ.i = true;
                return;
            }
            return;
        }
        C09DT c09dtLLLILZJ2 = LLLILZJ();
        if (c09dtLLLILZJ2 != null && (qArchLiveData = c09dtLLLILZJ2.a) != null) {
            qArchLiveData.setValue(Boolean.TRUE);
        }
    }

    public final boolean LLLILZ() {
        String groupId;
        if (Intrinsics.areEqual(LLJZ().q4.getValue(), Boolean.TRUE)) {
            return true;
        }
        LandscapeFeedItem landscapeFeedItem = this.u;
        String aid = null;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        Aweme aweme = landscapeFeedItem.getAweme();
        if (aweme != null) {
            groupId = aweme.getGroupId();
        } else {
            groupId = null;
        }
        LruCache<String, String> lruCache = CastUtils.LIZ;
        CastUtils.LJI(LLJZ(), false);
        if (!TextUtils.isEmpty(groupId) && Intrinsics.areEqual(groupId, LLJZ().m4.getValue())) {
            return true;
        }
        ICastService companion = ICastService.LIZ.getInstance();
        LandscapeFeedItem landscapeFeedItem2 = this.u;
        if (landscapeFeedItem2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem2 = null;
        }
        Aweme aweme2 = landscapeFeedItem2.getAweme();
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        if (companion.LJIIL(aid)) {
            return true;
        }
        return false;
    }

    public final void LLLJ() {
        if ((!LVideoPaySetting.LIZ() && !MixPaymentSetting.LIZ()) || getFragment().isDetached()) {
            return;
        }
        LandscapeFeedItem landscapeFeedItem = this.u;
        LandscapeFeedItem landscapeFeedItem2 = null;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        Aweme aweme = landscapeFeedItem.getAweme();
        if (aweme == null) {
            return;
        }
        if (aweme.isCopyRightLongVideo()) {
            C2272281Dq3 c2272281Dq3 = C2272281Dq3.LIZIZ;
            LandscapeFeedItem landscapeFeedItem3 = this.u;
            if (landscapeFeedItem3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            } else {
                landscapeFeedItem2 = landscapeFeedItem3;
            }
            if (c2272281Dq3.LJIIIZ(landscapeFeedItem2.getAweme())) {
                PayViewModel payViewModelLIZLLL = IRelatedVideoService.Companion.get().LIZLLL(getFragment());
                if (payViewModelLIZLLL != null) {
                    payViewModelLIZLLL.Zk1();
                    return;
                }
                return;
            }
            PayViewModel payViewModelLIZLLL2 = IRelatedVideoService.Companion.get().LIZLLL(getFragment());
            if (payViewModelLIZLLL2 == null) {
                return;
            }
            payViewModelLIZLLL2.al1();
            return;
        }
        FragmentActivity activity = getFragment().getActivity();
        if (activity == null) {
            return;
        }
        C2272281Dq3 c2272281Dq32 = C2272281Dq3.LIZIZ;
        LandscapeFeedItem landscapeFeedItem4 = this.u;
        if (landscapeFeedItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem4 = null;
        }
        if (c2272281Dq32.LJIIIZ(landscapeFeedItem4.getAweme()) && (activity.getWindow().getAttributes().flags & 8192) != 8192) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(activity.getWindow(), 8192);
            return;
        }
        LandscapeFeedItem landscapeFeedItem5 = this.u;
        if (landscapeFeedItem5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
        } else {
            landscapeFeedItem2 = landscapeFeedItem5;
        }
        if (c2272281Dq32.LJIIIZ(landscapeFeedItem2.getAweme()) || (activity.getWindow().getAttributes().flags & 8192) != 8192) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(activity.getWindow(), 8192);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0114  */
    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLI() {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OVideoPlayerPresenter.LLLI():void");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIIL() {
        String str;
        boolean zLIZJ;
        Integer numValueOf;
        QArchLiveData<Boolean> qArchLiveData;
        C09DR player;
        DPlayerState playerState;
        C09DR player2;
        DPlayerState playerState2;
        Activity activityActivityNullable;
        this.j = false;
        String[] strArr = LandscapeExitPauseExp.LIZ;
        LandscapeActivityVM landscapeActivityVM = this.x;
        Aweme currentAweme = null;
        if (landscapeActivityVM != null) {
            str = landscapeActivityVM.g1;
        } else {
            str = null;
        }
        if (!ArraysKt___ArraysKt.contains((String[]) LandscapeExitPauseExp.LIZIZ.getValue(), str) && (activityActivityNullable = getQContext().activityNullable()) != null && activityActivityNullable.isFinishing()) {
            return;
        }
        if (BgPIPPlayOptConfig.LIZ() && !BgPlaySwitchOptConfig.LIZIZ()) {
            if (!KeepBgPlayServiceImpl.LJFF().LIZJ() && !OPiPService.LJFF().LIZ()) {
                zLIZJ = false;
            } else {
                zLIZJ = true;
            }
        } else {
            zLIZJ = KeepBgPlayServiceImpl.LJFF().LIZJ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("player state = ");
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (player2 = interfaceC1684230tow.getPlayer()) != null && (playerState2 = player2.getPlayerState()) != null) {
            numValueOf = Integer.valueOf(playerState2.getStatus());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        LLLJL(StringBuilderCache.release(sb));
        InterfaceC1684230tow interfaceC1684230tow2 = this.h;
        if (interfaceC1684230tow2 != null && (player = interfaceC1684230tow2.getPlayer()) != null && (playerState = player.getPlayerState()) != null && playerState.getStatus() == DPlayerState.STATE_PLAYING.getStatus() && zLIZJ && (!LandscapeSupportPiPExp.LIZ() || !((OIPiPService) this.F.getValue()).LIZ() || C1678910tgM.LIZ())) {
            LandscapeActivityVM landscapeActivityVM2 = this.x;
            if (landscapeActivityVM2 != null) {
                currentAweme = landscapeActivityVM2.getCurrentAweme();
            }
            if (C1671290tU4.LJIIZILJ(currentAweme) && !C1671290tU4.LJIIIZ(getFragment())) {
                LLLJL("onFragmentStopped skipByBgPlay");
                if (!((Boolean) LandscapeBgAudioPlayFixExp.LIZ.getValue()).booleanValue() || AppMonitor.INSTANCE.isAppBackground()) {
                    return;
                }
            }
        }
        C09DT c09dtLLLILZJ = LLLILZJ();
        if (c09dtLLLILZJ != null && (qArchLiveData = c09dtLLLILZJ.a) != null) {
            qArchLiveData.setValue(Boolean.FALSE);
        }
    }

    public final boolean LLLIILIL() {
        LandscapeFeedItem landscapeFeedItem;
        String aid;
        if (this.h != null && (landscapeFeedItem = this.u) != null) {
            Aweme aweme = landscapeFeedItem.getAweme();
            LandscapeFeedItem landscapeFeedItem2 = null;
            String aid2 = null;
            String aid3 = null;
            if (aweme != null && (aid = aweme.getAid()) != null && aid.length() != 0) {
                LandscapeActivityVM landscapeActivityVMLLJZ = LLJZ();
                LandscapeFeedItem landscapeFeedItem3 = this.u;
                if (landscapeFeedItem3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                    landscapeFeedItem3 = null;
                }
                if (!landscapeActivityVMLLJZ.sl1(landscapeFeedItem3)) {
                    LLLJL("not current item");
                    return false;
                }
                if (LLJZ().zl1()) {
                    C09DP c09dp = this.A;
                    LandscapeFeedItem landscapeFeedItem4 = this.u;
                    if (landscapeFeedItem4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                        landscapeFeedItem4 = null;
                    }
                    Aweme aweme2 = landscapeFeedItem4.getAweme();
                    c09dp.getClass();
                    if (C09DP.LIZ(aweme2)) {
                        LLLJL("isShowAdVideo");
                        return false;
                    }
                }
                ICastService companion = ICastService.LIZ.getInstance();
                LandscapeFeedItem landscapeFeedItem5 = this.u;
                if (landscapeFeedItem5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                    landscapeFeedItem5 = null;
                }
                if (companion.LJIIIZ(landscapeFeedItem5.getAweme(), LLJZ().y1, true)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("needInterceptVideoPlay: myid(");
                    LandscapeFeedItem landscapeFeedItem6 = this.u;
                    if (landscapeFeedItem6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                        landscapeFeedItem6 = null;
                    }
                    Aweme aweme3 = landscapeFeedItem6.getAweme();
                    if (aweme3 != null) {
                        aid2 = aweme3.getAid();
                    }
                    sb.append(aid2);
                    sb.append(')');
                    LLLJL(StringBuilderCache.release(sb));
                    return false;
                }
                if (LLLILZ()) {
                    LLLJL("current video is casting, can not execute startPlay");
                    return false;
                }
                if (Intrinsics.areEqual(LLJZIJLIL().b1.getValue(), Boolean.FALSE)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("startPlayEvent = false: myid(");
                    LandscapeFeedItem landscapeFeedItem7 = this.u;
                    if (landscapeFeedItem7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                        landscapeFeedItem7 = null;
                    }
                    Aweme aweme4 = landscapeFeedItem7.getAweme();
                    if (aweme4 != null) {
                        aid3 = aweme4.getAid();
                    }
                    sb2.append(aid3);
                    sb2.append(')');
                    LLLJL(StringBuilderCache.release(sb2));
                    return false;
                }
                LandscapeFeedItem landscapeFeedItem8 = this.u;
                if (landscapeFeedItem8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                } else {
                    landscapeFeedItem2 = landscapeFeedItem8;
                }
                if (!C1692800u2l.LIZJ(landscapeFeedItem2.getAweme())) {
                    return true;
                }
                LLLJL("isDeviceLimited = true");
                return false;
            }
            LLLJL("feedModel.aweme?.aid = null");
            return false;
        }
        LLLJL("client = null || feedModel = null");
        return false;
    }

    public final int LLLIZZ() {
        Integer numValueOf;
        String aid;
        int i;
        Video video;
        LandscapeFeedItem landscapeFeedItem = this.u;
        LandscapeFeedItem landscapeFeedItem2 = null;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        Aweme aweme = landscapeFeedItem.getAweme();
        if (aweme != null && (video = aweme.getVideo()) != null) {
            numValueOf = Integer.valueOf(video.getDuration());
        } else {
            numValueOf = null;
        }
        int iLJI = C0G0D.LJI(numValueOf);
        LandscapeActivityVM landscapeActivityVMLLJZ = LLJZ();
        LandscapeFeedItem landscapeFeedItem3 = this.u;
        if (landscapeFeedItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem3 = null;
        }
        Aweme aweme2 = landscapeFeedItem3.getAweme();
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        float f = iLJI;
        float fOl1 = (landscapeActivityVMLLJZ.ol1(aid) / 100) * f;
        if (Math.abs(fOl1 - f) < 500.0f) {
            fOl1 = 0.0f;
        }
        if (fOl1 <= 0.0f) {
            C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
            LandscapeFeedItem landscapeFeedItem4 = this.u;
            if (landscapeFeedItem4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem4 = null;
            }
            if (c1697760uAl.LJIILJJIL(landscapeFeedItem4.getAweme())) {
                LandscapeFeedItem landscapeFeedItem5 = this.u;
                if (landscapeFeedItem5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                    landscapeFeedItem5 = null;
                }
                if (c1697760uAl.LJI(landscapeFeedItem5.getAweme())) {
                    LandscapeFeedItem landscapeFeedItem6 = this.u;
                    if (landscapeFeedItem6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                        landscapeFeedItem6 = null;
                    }
                    if (!c1697760uAl.LJIILLIIL(landscapeFeedItem6.getAweme())) {
                        LandscapeFeedItem landscapeFeedItem7 = this.u;
                        if (landscapeFeedItem7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                            landscapeFeedItem7 = null;
                        }
                        PreviewConfig previewConfigLIZIZ = C1693090u3E.LIZIZ(landscapeFeedItem7.getAweme());
                        if (previewConfigLIZIZ != null && (i = (int) previewConfigLIZIZ.startTime) > 0) {
                            return i;
                        }
                    }
                }
            }
        }
        float f2 = LLJZ().U4;
        if (LVideoSkipOpt.LIZ()) {
            LandscapeFeedItem landscapeFeedItem8 = this.u;
            if (landscapeFeedItem8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem8 = null;
            }
            Aweme aweme3 = landscapeFeedItem8.getAweme();
            if (aweme3 != null && aweme3.isCopyRightLongVideo()) {
                LandscapeFeedItem landscapeFeedItem9 = this.u;
                if (landscapeFeedItem9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                    landscapeFeedItem9 = null;
                }
                if (!C1693090u3E.LJII(landscapeFeedItem9.getAweme()) && LLJZ().T4 != null) {
                    LandscapeFeedItem landscapeFeedItem10 = this.u;
                    if (landscapeFeedItem10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                        landscapeFeedItem10 = null;
                    }
                    if (AlbumExtDao.LIZIZ(C1695730u7U.LJIIZILJ(landscapeFeedItem10.getAweme())) && f2 > fOl1 && f2 < f) {
                        LLJZ().W4 = true;
                        fOl1 = f2;
                    }
                }
            }
        }
        if (((Boolean) LandscapeContinuePlayExp.LIZ.getValue()).booleanValue() && fOl1 == 0.0f) {
            LandscapeFeedItem landscapeFeedItem11 = this.u;
            if (landscapeFeedItem11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            } else {
                landscapeFeedItem2 = landscapeFeedItem11;
            }
            long jLIZJ = C1693360u3f.LIZJ(landscapeFeedItem2.getAweme(), LLJZ().g1, true);
            if (jLIZJ > 1) {
                fOl1 = jLIZJ;
            }
        }
        return (int) fOl1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0tnG] */
    public OVideoPlayerPresenter(final Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 372));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 374));
        this.A = new C09DP();
        this.C = new AObjectS144S0100000_4(this, 99);
        this.D = new AObjectS144S0100000_4(this, 98);
        this.F = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(468));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 373));
        this.H = new InterfaceC1689750txq() { // from class: X.0tnG
            @Override // X.InterfaceC1689750txq
            public final void LJIILL() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJJZZIII(boolean z) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLJ(float f) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLLLLL(float f, int i) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LLILZ(long j, long j2) {
            }

            @Override // X.InterfaceC1689750txq
            public final void O0(BarrageMaskData barrageMaskData) {
            }

            @Override // X.InterfaceC1689750txq
            public final void X0() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // X.InterfaceC1689750txq
            public final void j1() {
            }

            @Override // X.InterfaceC1689750txq
            public final void jr(int i, long j) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPause(String str) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepare(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, boolean z) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str) {
                OnUIPlayListener.CC.$default$onPlaying(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreRenderReady(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPrepared() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreparing() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onReplay() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPause() {
                EventBusWrapper.post(new C1107050eo0(false));
                MutableLiveData<Unit> mutableLiveData = this.a.LLJLLL().o;
                Unit unit = Unit.INSTANCE;
                mutableLiveData.postValue(unit);
                this.a.LLJLLL().p.postValue(unit);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayStop() {
                this.a.LLLJL("onPlayStop");
            }

            @Override // X.InterfaceC1689750txq
            public final void LJIJ() {
                C1694520u5X c1694520u5X = C1694520u5X.LIZIZ;
                LandscapeFeedItem landscapeFeedItem = this.a.u;
                LandscapeFeedItem landscapeFeedItem2 = null;
                if (landscapeFeedItem == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                    landscapeFeedItem = null;
                }
                if (c1694520u5X.LJ(landscapeFeedItem.getAweme())) {
                    C1691500u0f c1691500u0f = C1691500u0f.LIZIZ;
                    LandscapeFeedItem landscapeFeedItem3 = this.a.u;
                    if (landscapeFeedItem3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                        landscapeFeedItem3 = null;
                    }
                    if (c1691500u0f.LJIIIIZZ(landscapeFeedItem3.getAweme())) {
                        C1692490u2G c1692490u2G = C1692490u2G.LIZIZ;
                        LandscapeFeedItem landscapeFeedItem4 = this.a.u;
                        if (landscapeFeedItem4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                        } else {
                            landscapeFeedItem2 = landscapeFeedItem4;
                        }
                        if (c1692490u2G.LJII(landscapeFeedItem2.getAweme())) {
                            return;
                        }
                    }
                }
                DuxToast.showText(this.a.getQContext().activity(), R.string.__res_0x7f11555e);
            }

            @Override // X.InterfaceC1689750txq
            public final void onResume() {
                MutableLiveData<Unit> mutableLiveData = this.a.LLJLLL().o;
                Unit unit = Unit.INSTANCE;
                mutableLiveData.postValue(unit);
                this.a.LLJLLL().p.postValue(unit);
                OVideoPlayerPresenter oVideoPlayerPresenter = this.a;
                if (oVideoPlayerPresenter.y) {
                    View view = oVideoPlayerPresenter.getView();
                    final OVideoPlayerPresenter oVideoPlayerPresenter2 = this.a;
                    TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.09DS
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C09DR player;
                            InterfaceC1684230tow interfaceC1684230tow = oVideoPlayerPresenter2.h;
                            if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
                                player.resume();
                            }
                        }
                    }, 300L);
                    this.a.y = false;
                }
                this.a.LLLJ();
                EventBusWrapper.post(new C1107050eo0(true));
            }

            @Override // X.InterfaceC1689750txq
            public final void onRenderFirstFrame() {
                MutableLiveData<Unit> mutableLiveData = this.a.LLJLLL().o;
                Unit unit = Unit.INSTANCE;
                mutableLiveData.postValue(unit);
                this.a.LLJLLL().p.postValue(unit);
                LandscapeFeedItem landscapeFeedItem = this.a.u;
                LandscapeFeedItem landscapeFeedItem2 = null;
                if (landscapeFeedItem == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                    landscapeFeedItem = null;
                }
                landscapeFeedItem.setPausePlayOnLandscape(false);
                this.a.LLLJ();
                LandscapeActivityVM landscapeActivityVMLLJZ = this.a.LLJZ();
                LandscapeFeedItem landscapeFeedItem3 = this.a.u;
                if (landscapeFeedItem3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                    landscapeFeedItem3 = null;
                }
                landscapeActivityVMLLJZ.Sl1(landscapeFeedItem3.getAweme(), this.a.LLJZ().p1);
                LandscapeFeedItem landscapeFeedItem4 = this.a.u;
                if (landscapeFeedItem4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                } else {
                    landscapeFeedItem2 = landscapeFeedItem4;
                }
                Aweme aweme = landscapeFeedItem2.getAweme();
                if (aweme != null) {
                    OVideoPlayerPresenter oVideoPlayerPresenter = this.a;
                    if (((C09C5) oVideoPlayerPresenter.G.getValue()).LIZ()) {
                        C2266291DgO.LIZJ(aweme.getAid(), aweme, oVideoPlayerPresenter.LLJZ().g1, 18000, aweme.getAwemeType());
                    }
                }
                EventBusWrapper.post(new C1107050eo0(true));
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayCompleted() {
                C09DR player;
                C09DR player2;
                C09DR player3;
                C09DR player4;
                C1689490txQ playInfo;
                Integer value;
                InterfaceC1684230tow interfaceC1684230tow;
                C09DR player5;
                C1689490txQ playInfo2;
                C09DR player6;
                C09DR player7;
                C09DR player8;
                MutableLiveData<Boolean> mutableLiveData;
                OPhysicalArea value2;
                OPhysicalArea value3;
                C09DR player9;
                C09DR player10;
                LandscapeActivityVM landscapeActivityVMLLJZ = this.a.LLJZ();
                LandscapeFeedItem landscapeFeedItem = this.a.u;
                if (landscapeFeedItem == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                    landscapeFeedItem = null;
                }
                landscapeActivityVMLLJZ.Sl1(landscapeFeedItem.getAweme(), this.a.LLJZ().p1);
                LandscapeFeedItem landscapeFeedItem2 = this.a.u;
                if (landscapeFeedItem2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                    landscapeFeedItem2 = null;
                }
                Aweme aweme = landscapeFeedItem2.getAweme();
                if (LVideoPaySetting.LIZ() && C1693080u3D.LIZLLL(aweme) && !C1693090u3E.LJIIJ(aweme) && RelatedPaymentNewUIExp.LIZ(aweme)) {
                    this.a.LLLJL("showTryoutEndPage, return");
                    PayViewModel payViewModelLIZLLL = IRelatedVideoService.Companion.get().LIZLLL(fragment);
                    if (payViewModelLIZLLL != null) {
                        payViewModelLIZLLL.en0(true);
                        return;
                    }
                    return;
                }
                if (this.a.LLLILZ()) {
                    this.a.LLLJL("currentVideoIsCasting, return");
                    return;
                }
                if (BgAudioPlaybackModeConfig.LIZIZ() && Intrinsics.areEqual(this.a.LLJZ().t4.getValue(), Boolean.TRUE)) {
                    this.a.LLLJL("isBgPlaying, return");
                    return;
                }
                LandscapeActivityVM landscapeActivityVMLLJZ2 = this.a.LLJZ();
                LandscapeFeedItem landscapeFeedItem3 = this.a.u;
                if (landscapeFeedItem3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                    landscapeFeedItem3 = null;
                }
                if (landscapeActivityVMLLJZ2.Fl1(landscapeFeedItem3)) {
                    this.a.LLLJL("needPauseWhenComplete, return");
                    InterfaceC1684230tow interfaceC1684230tow2 = this.a.h;
                    if (interfaceC1684230tow2 != null && (player10 = interfaceC1684230tow2.getPlayer()) != null) {
                        player10.setLoop(false);
                    }
                    InterfaceC1684230tow interfaceC1684230tow3 = this.a.h;
                    if (interfaceC1684230tow3 != null && (player9 = interfaceC1684230tow3.getPlayer()) != null) {
                        player9.pause();
                    }
                    if (!this.a.LLJZ().OK()) {
                        C23529093s c23529093s = (C23529093s) this.a.v.getValue();
                        if (c23529093s != null && ((((value2 = c23529093s.s.getValue()) != null && value2.isBrightness()) || ((value3 = c23529093s.s.getValue()) != null && value3.isVolume())) && Intrinsics.areEqual(c23529093s.f1310t.getValue(), Boolean.TRUE))) {
                            return;
                        }
                        this.a.LLJZIJLIL().v1.setValue(new C2302508tQ(true, 0, false, 24));
                        return;
                    }
                    return;
                }
                Boolean value4 = this.a.LLJZ().t4.getValue();
                if (value4 != null && value4.booleanValue()) {
                    return;
                }
                LandscapeActivityVM landscapeActivityVMLLJZ3 = this.a.LLJZ();
                LandscapeFeedItem landscapeFeedItem4 = this.a.u;
                if (landscapeFeedItem4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                    landscapeFeedItem4 = null;
                }
                if (landscapeActivityVMLLJZ3.al1(landscapeFeedItem4) && (value = this.a.LLJLLL().c.getValue()) != null && value.intValue() == 0) {
                    Boolean value5 = this.a.LLJZIJLIL().i.getValue();
                    Boolean bool = Boolean.TRUE;
                    if (!Intrinsics.areEqual(value5, bool) && !this.a.LLJZ().Bl1() && !Intrinsics.areEqual(this.a.LLJZ().C.getValue(), bool) && !this.a.LLJZIJLIL().Yk1() && ((!C1303030ju6.LIZ || ((mutableLiveData = this.a.LLJZIJLIL().I) != null && Intrinsics.areEqual(mutableLiveData.getValue(), bool))) && (interfaceC1684230tow = this.a.h) != null && (player5 = interfaceC1684230tow.getPlayer()) != null && (playInfo2 = player5.getPlayInfo()) != null && playInfo2.LJJLIIIJILLIZJL() > 5000)) {
                        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
                        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
                        if (!iDanmakuServiceLIZ.i0(this.a.getQContext().activity()).OK()) {
                            C1318380kIr c1318380kIrLJIJI = ComplianceServiceProvider.antiAddictionService().LJIJI();
                            if (PortraitSupportTimingCloseExp.LIZ() && c1318380kIrLJIJI.LIZJ && c1318380kIrLJIJI.LIZLLL == TimingCloseType.PLAY_OVER) {
                                InterfaceC1684230tow interfaceC1684230tow4 = this.a.h;
                                if (interfaceC1684230tow4 != null && (player8 = interfaceC1684230tow4.getPlayer()) != null) {
                                    player8.pause();
                                }
                                InterfaceC1684230tow interfaceC1684230tow5 = this.a.h;
                                if (interfaceC1684230tow5 != null && (player7 = interfaceC1684230tow5.getPlayer()) != null) {
                                    player7.seek(0.0f);
                                }
                                InterfaceC1684230tow interfaceC1684230tow6 = this.a.h;
                                if (interfaceC1684230tow6 != null && (player6 = interfaceC1684230tow6.getPlayer()) != null) {
                                    player6.resume();
                                    return;
                                }
                                return;
                            }
                            LandscapeFeedItem landscapeFeedItem5 = this.a.LLL().d;
                            if (landscapeFeedItem5 == null) {
                                LandscapeActivityVM landscapeActivityVMLLJZ4 = this.a.LLJZ();
                                String string = this.a.LLJZ().nl1();
                                landscapeActivityVMLLJZ4.getClass();
                                Intrinsics.checkNotNullParameter(string, "string");
                                landscapeActivityVMLLJZ4.U.setValue(string);
                                if (this.a.LLJZ().hasNext()) {
                                    this.a.LLLJL("moveNext");
                                    LandscapeActivityVM landscapeActivityVMLLJZ5 = this.a.LLJZ();
                                    landscapeActivityVMLLJZ5.E4 = 1;
                                    landscapeActivityVMLLJZ5.Cl1(landscapeActivityVMLLJZ5.z4 + 1, null);
                                    return;
                                }
                            } else {
                                this.a.LLLJL("updateCurrentItem");
                                this.a.LLL().d = null;
                                this.a.LLJZ().E4 = 1;
                                this.a.LLJZ().Ql1(landscapeFeedItem5);
                                return;
                            }
                        }
                    }
                }
                InterfaceC1684230tow interfaceC1684230tow7 = this.a.h;
                if (interfaceC1684230tow7 != null && (player4 = interfaceC1684230tow7.getPlayer()) != null && (playInfo = player4.getPlayInfo()) != null && playInfo.isLoop()) {
                    return;
                }
                this.a.LLLJL("replay");
                InterfaceC1684230tow interfaceC1684230tow8 = this.a.h;
                if (interfaceC1684230tow8 != null && (player3 = interfaceC1684230tow8.getPlayer()) != null) {
                    player3.pause();
                }
                InterfaceC1684230tow interfaceC1684230tow9 = this.a.h;
                if (interfaceC1684230tow9 != null && (player2 = interfaceC1684230tow9.getPlayer()) != null) {
                    player2.seek(0.0f);
                }
                InterfaceC1684230tow interfaceC1684230tow10 = this.a.h;
                if (interfaceC1684230tow10 != null && (player = interfaceC1684230tow10.getPlayer()) != null) {
                    player.resume();
                }
                ((C09C5) this.a.G.getValue()).LIZLLL = false;
            }

            @Override // X.InterfaceC1689750txq
            public final void Ya(DPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIL(LandscapeFeedItem model) {
        C09DR player;
        C09DR player2;
        C09DR player3;
        C09DR player4;
        Intrinsics.checkNotNullParameter(model, "model");
        this.u = model;
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (player4 = interfaceC1684230tow.getPlayer()) != null) {
            player4.LJJLIIIJLLLLLLLZ((C09C5) this.G.getValue());
        }
        InterfaceC1684230tow interfaceC1684230tow2 = this.h;
        if (interfaceC1684230tow2 != null && (player3 = interfaceC1684230tow2.getPlayer()) != null) {
            player3.LJJJZ((C1318960kJn) LLJZ().X4.getValue());
        }
        InterfaceC1684230tow interfaceC1684230tow3 = this.h;
        if (interfaceC1684230tow3 != null && (player2 = interfaceC1684230tow3.getPlayer()) != null) {
            player2.LJJJZ(new InterfaceC1689720txn() { // from class: X.09DO
                @Override // X.InterfaceC1689720txn
                public final boolean LIZJ() {
                    return true;
                }

                @Override // X.InterfaceC1689720txn
                public final boolean LJ() {
                    return true;
                }

                @Override // X.InterfaceC1689720txn
                public final boolean LJFF() {
                    return true;
                }

                @Override // X.InterfaceC1689720txn
                public final boolean LJIJJ() {
                    return true;
                }

                @Override // X.InterfaceC1689720txn
                public final boolean LJJIII() {
                    return true;
                }

                @Override // X.InterfaceC1689720txn
                public final boolean LJJIIJZLJL() {
                    return true;
                }

                @Override // X.InterfaceC1689720txn
                public final void LJJIIZ() {
                }

                @Override // X.InterfaceC1689720txn
                public final void LJJIJIIJIL(HashMap map) {
                    Intrinsics.checkNotNullParameter(map, "map");
                }

                @Override // X.InterfaceC1689720txn
                public final void LJJIJIL(HashMap map) {
                    Intrinsics.checkNotNullParameter(map, "map");
                }

                @Override // X.InterfaceC1689720txn
                public final void LJJIIZI(String str, HashMap map) {
                    Intrinsics.checkNotNullParameter(map, "map");
                }

                @Override // X.InterfaceC1689720txn
                public final void LJJIJ(String str, HashMap map) {
                    Intrinsics.checkNotNullParameter(map, "map");
                }

                @Override // X.InterfaceC1689720txn
                public final void LJJIJL(String str, HashMap map, JSONObject jSONObject) {
                    Intrinsics.checkNotNullParameter(map, "map");
                }

                @Override // X.InterfaceC1689720txn
                public final void LJJIJIIJI(String str, HashMap map, boolean z) {
                    Intrinsics.checkNotNullParameter(map, "map");
                    LandscapeFeedItem landscapeFeedItem = this.a.u;
                    String aid = null;
                    if (landscapeFeedItem == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                        landscapeFeedItem = null;
                    }
                    Aweme aweme = landscapeFeedItem.getAweme();
                    if (aweme != null) {
                        aid = aweme.getAid();
                    }
                    if (Intrinsics.areEqual(str, aid)) {
                        map.put("had_prepare", this.a.LLJZIJLIL().p1.getValue());
                        map.put("play_order", Integer.valueOf(this.a.LLJZ().z4));
                    }
                }
            });
        }
        InterfaceC1684230tow interfaceC1684230tow4 = this.h;
        if (interfaceC1684230tow4 != null && (player = interfaceC1684230tow4.getPlayer()) != null) {
            player.LJLZ(this.H);
        }
        LLJZ().B.observe(getQContext().lifecycleOwner(), new C093E(new ALambdaS888S0100000_4(this, 365)));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNetStateChangeEvent(C459680Htb event) {
        InterfaceC1684230tow interfaceC1684230tow;
        C09DR player;
        DPlayerState playerState;
        Intrinsics.checkNotNullParameter(event, "event");
        LandscapeActivityVM landscapeActivityVMLLJZ = LLJZ();
        LandscapeFeedItem landscapeFeedItem = this.u;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        if (landscapeActivityVMLLJZ.sl1(landscapeFeedItem) && (interfaceC1684230tow = this.h) != null && (player = interfaceC1684230tow.getPlayer()) != null && (playerState = player.getPlayerState()) != null && playerState.getStatus() == DPlayerState.STATE_PLAYING.getStatus()) {
            if (!NetworkStateManager.getInstance().LIZ()) {
                DuxToast.showText(getQContext().context(), R.string.__res_0x7f11559f);
            } else {
                if (NetworkStateManager.getInstance().LIZJ()) {
                    return;
                }
                DuxToast.showText(getQContext().context(), R.string.__res_0x7f115564);
            }
        }
    }

    public final void LLLJL(String msg) {
        String desc;
        C09DR player;
        DPlayerState playerState;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (this.h != null && this.u != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("msg(");
            sb.append(msg);
            sb.append(") id(");
            LandscapeFeedItem landscapeFeedItem = this.u;
            Integer numValueOf = null;
            if (landscapeFeedItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem = null;
            }
            sb.append(landscapeFeedItem.getId());
            sb.append(") aweme(");
            LandscapeFeedItem landscapeFeedItem2 = this.u;
            if (landscapeFeedItem2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem2 = null;
            }
            Aweme aweme = landscapeFeedItem2.getAweme();
            if (aweme != null) {
                desc = aweme.getDesc();
            } else {
                desc = null;
            }
            sb.append(desc);
            sb.append(") status(");
            InterfaceC1684230tow interfaceC1684230tow = this.h;
            if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null && (playerState = player.getPlayerState()) != null) {
                numValueOf = Integer.valueOf(playerState.getStatus());
            }
            sb.append(numValueOf);
            sb.append(')');
            StringBuilderCache.release(sb);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("msg(");
        sb2.append(msg);
        sb2.append(')');
        StringBuilderCache.release(sb2);
    }

    public final void LLLL(final boolean z) {
        InterfaceC1684230tow interfaceC1684230tow;
        C09DR player;
        LLJZ().Ll1(C09CE.LJII(LLJZ().E4));
        LandscapeFeedItem landscapeFeedItem = this.u;
        LandscapeFeedItem landscapeFeedItem2 = null;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        landscapeFeedItem.setStartPlay(true);
        final int iLLLIZZ = LLLIZZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPlay: startTime(");
        sb.append(iLLLIZZ);
        sb.append(") pause(");
        LandscapeFeedItem landscapeFeedItem3 = this.u;
        if (landscapeFeedItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem3 = null;
        }
        sb.append(landscapeFeedItem3.getPausePlayOnFeed());
        sb.append(") fragment (");
        sb.append(this.k);
        sb.append(") (");
        sb.append(this.b);
        sb.append(") (");
        sb.append(LLJLLL().i.getValue());
        sb.append(')');
        LLLJL(StringBuilderCache.release(sb));
        LandscapeFeedItem landscapeFeedItem4 = this.u;
        if (landscapeFeedItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem4 = null;
        }
        final Aweme aweme = landscapeFeedItem4.getAweme();
        if (aweme != null && (interfaceC1684230tow = this.h) != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            C1689340txB c1689340txB = InterfaceC1685040tqF.LIZIZ;
            LandscapeFeedItem landscapeFeedItem5 = this.u;
            if (landscapeFeedItem5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            } else {
                landscapeFeedItem2 = landscapeFeedItem5;
            }
            player.LJJLJ(c1689340txB.LIZ(aweme, landscapeFeedItem2.getSourceId(), new Function1<InterfaceC1685040tqF, Unit>() { // from class: com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OVideoPlayerPresenter$startPlay$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:61:0x0142  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.InterfaceC1685040tqF r9) {
                    /*
                        Method dump skipped, instructions count: 325
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OVideoPlayerPresenter$startPlay$1$1.invoke(java.lang.Object):java.lang.Object");
                }
            }));
        }
        LLJZIJLIL().g1.setValue(new C2324908x2(iLLLIZZ));
    }

    public final void LLLLII(boolean z) {
        String aid;
        String aid2;
        String aid3;
        Aweme aweme;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPlay: currentAid = ");
        LandscapeFeedItem landscapeFeedItem = LLJZ().A;
        String aid4 = null;
        LandscapeFeedItem landscapeFeedItem2 = null;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", myid = (");
        LandscapeFeedItem landscapeFeedItem3 = this.u;
        if (landscapeFeedItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem3 = null;
        }
        Aweme aweme2 = landscapeFeedItem3.getAweme();
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        sb.append(aid2);
        sb.append(')');
        LLLJL(StringBuilderCache.release(sb));
        if (!LLLIILIL()) {
            LLJLLL().o.postValue(Unit.INSTANCE);
            return;
        }
        LandscapeFeedItem landscapeFeedItem4 = this.u;
        if (landscapeFeedItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem4 = null;
        }
        Aweme aweme3 = landscapeFeedItem4.getAweme();
        if (aweme3 != null && aweme3.isCopyRightLongVideo() && LLJZ().T4 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkAlbum，aid = (");
            LandscapeFeedItem landscapeFeedItem5 = this.u;
            if (landscapeFeedItem5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem5 = null;
            }
            Aweme aweme4 = landscapeFeedItem5.getAweme();
            if (aweme4 != null) {
                aid3 = aweme4.getAid();
            } else {
                aid3 = null;
            }
            sb2.append(aid3);
            sb2.append(')');
            LLLJL(StringBuilderCache.release(sb2));
            LandscapeFeedItem landscapeFeedItem6 = this.u;
            if (landscapeFeedItem6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            } else {
                landscapeFeedItem2 = landscapeFeedItem6;
            }
            AlbumExtDao.LIZ(C1695730u7U.LJIIZILJ(landscapeFeedItem2.getAweme()), new ALambdaS119S0110000_4(this, z, 4));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("startPlay，aid = (");
        LandscapeFeedItem landscapeFeedItem7 = this.u;
        if (landscapeFeedItem7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem7 = null;
        }
        Aweme aweme5 = landscapeFeedItem7.getAweme();
        if (aweme5 != null) {
            aid4 = aweme5.getAid();
        }
        sb3.append(aid4);
        sb3.append(')');
        LLLJL(StringBuilderCache.release(sb3));
        LLLL(z);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        DashVideoInfo dashVideoInfo;
        boolean z;
        C094F c094f;
        C20848816bT c20848816bTLIZIZ;
        Video video;
        Intrinsics.checkNotNullParameter(view, "view");
        LLLJL("bind");
        LandscapeActivityVM landscapeActivityVMLLJZ = LLJZ();
        LandscapeFeedItem landscapeFeedItem = this.u;
        LandscapeFeedItem landscapeFeedItem2 = null;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        Aweme aweme = landscapeFeedItem.getAweme();
        landscapeActivityVMLLJZ.T4 = null;
        landscapeActivityVMLLJZ.U4 = -1.0f;
        landscapeActivityVMLLJZ.V4 = -1.0f;
        landscapeActivityVMLLJZ.W4 = false;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            dashVideoInfo = video.getDashVideoInfo();
        } else {
            dashVideoInfo = null;
        }
        VideoModel videoModelLIZIZ = DashPlayHelper.LIZIZ(C20055313Si.LIZ(dashVideoInfo));
        if (videoModelLIZIZ != null) {
            try {
                C0IP2 seekTs = videoModelLIZIZ.getVideoRef().getSeekTs();
                landscapeActivityVMLLJZ.T4 = seekTs;
                if (seekTs != null) {
                    landscapeActivityVMLLJZ.U4 = seekTs.LIZIZ(0) * 1000.0f;
                    landscapeActivityVMLLJZ.V4 = seekTs.LIZIZ(1) * 1000.0f;
                }
                if (Float.isNaN(landscapeActivityVMLLJZ.U4)) {
                    landscapeActivityVMLLJZ.U4 = -1.0f;
                }
                if (Float.isNaN(landscapeActivityVMLLJZ.V4)) {
                    landscapeActivityVMLLJZ.V4 = -1.0f;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.vie1.lan10", "gviseets", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (landscapeActivityVMLLJZ.U4 == -1.0f && landscapeActivityVMLLJZ.V4 == -1.0f) {
            z = false;
        } else {
            z = true;
        }
        if (C1693090u3E.LJII(aweme)) {
            landscapeActivityVMLLJZ.S4.postValue(Boolean.FALSE);
        } else {
            landscapeActivityVMLLJZ.S4.postValue(Boolean.valueOf(z));
        }
        this.x = (LandscapeActivityVM) getQContext().vmOfActivity(LandscapeActivityVM.class);
        LLJLLL().d.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 105), true);
        LLJZIJLIL().b1.observe(getQContext().lifecycleOwner(), new C093E(new ALambdaS888S0100000_4(this, 359)));
        if (((Boolean) LandscapeUnSelectStopExperiment.LIZ.getValue()).booleanValue()) {
            LLJZIJLIL().Q.observe(getQContext().lifecycleOwner(), new C093E(new ALambdaS888S0100000_4(this, 360)));
        }
        LLJZ().f11116X.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 107));
        EventBusWrapper.register(this);
        LLJZ().m4.observe(getQContext().lifecycleOwner(), new C093E(new ALambdaS888S0100000_4(this, 361)));
        ICastService.Companion companion = ICastService.LIZ;
        this.E = companion.getInstance().getViewModel();
        ICastService companion2 = companion.getInstance();
        LandscapeFeedItem landscapeFeedItem3 = this.u;
        if (landscapeFeedItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem3 = null;
        }
        if (companion2.LJIIJ(landscapeFeedItem3.getAweme(), LLJZ().y1, true) && (c094f = this.E) != null && (c20848816bTLIZIZ = c094f.LIZIZ()) != null) {
            c20848816bTLIZIZ.observe(getQContext().lifecycleOwner(), new C093E(new ALambdaS888S0100000_4(this, 362)));
        }
        LLJZ().G.observe(getQContext().lifecycleOwner(), new AObserverS238S0100000_4(this, 54), false);
        LLJZIJLIL().p1.observe(getQContext().lifecycleOwner(), new C093E(new ALambdaS888S0100000_4(this, 363)));
        LandscapeFeedItem landscapeFeedItem4 = this.u;
        if (landscapeFeedItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
        } else {
            landscapeFeedItem2 = landscapeFeedItem4;
        }
        if (C2315108vS.LJII(landscapeFeedItem2)) {
            LLJZ().N.observe(getQContext().lifecycleOwner(), new C093E(new ALambdaS888S0100000_4(this, 364)));
        }
        LLLJL("bind done");
    }
}
