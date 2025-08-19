package com.ss.android.ugc.aweme.mix.videodetail;

import X.AbstractC1353760lDv;
import X.C0M2H;
import X.C1024360ced;
import X.C14HE;
import X.C1694520u5X;
import X.C1694890u68;
import X.C1696110u86;
import X.C1696130u88;
import X.C1697760uAl;
import X.C1972707hK;
import X.C1979607iR;
import X.C1BTL;
import X.C21629519e6;
import X.C2396821IlR;
import X.C3117012q;
import X.C545980LMr;
import X.C546120LNf;
import Y.AObserverS384S0200000_4;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayAutoPlayConfig;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.services.IDescLayerMaskService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.recommend.model.RecommendPageSwipeGuideManage;
import com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam;
import com.ss.android.ugc.aweme.mix.videodetail.MixVideoListFragmentPanel;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class MixVideoListFragmentPanel extends C546120LNf {
    public final AbstractC1353760lDv C2;
    public final Lazy C3;
    public boolean G2;
    public MixVideoParam G3;
    public boolean H2;
    public final Lazy H3;
    public boolean P2;
    public boolean P3;
    public Aweme T2;
    public Toast V2;
    public final C1696110u86 V3;
    public boolean b4;
    public boolean k4;
    public final Lazy o3;

    @Override // X.C546120LNf, X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel
    public final Map<String, String> onReportVideoPlayEvent() {
        return u();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel
    public final Map<String, String> onReportVideoPlayFinishEvent() {
        return u();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel
    public final Map<String, String> onReportVideoPlayTimeEvent() {
        return u();
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroy() {
        super.onDestroy();
        Toast toast = this.V2;
        if (toast != null) {
            toast.cancel();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handleTopAndBottomSpace() {
        if (Intrinsics.areEqual(this.param.getCompilationPageType(), "compilation_immersion_page")) {
            this.mTopSpace.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isNotAllowPageSelectToLoadLatest() {
        if (TextUtils.equals("from_mix_video", this.param.getFrom()) && this.v1 && !this.u1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isTwoRefreshResult() {
        if (TextUtils.equals("from_mix_video", this.param.getFrom()) && this.mFullFeedRefresh) {
            return true;
        }
        return false;
    }

    public final Map<String, String> u() {
        String gameContentCollectionId;
        HashMap map = new HashMap();
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null) {
            return null;
        }
        map.put("playlist_id", currentAweme.getMixId());
        map.put("log_pb", C1972707hK.LIZ.LIZIZ(currentAweme.getRequestId()));
        MixStruct mixInfo = currentAweme.getMixInfo();
        if (mixInfo == null || (gameContentCollectionId = mixInfo.getGameContentCollectionId()) == null) {
            gameContentCollectionId = "";
        }
        map.put("game_content_collection_id", gameContentCollectionId);
        return map;
    }

    public final void y() {
        String mixId;
        boolean z = C1696130u88.LIZ;
        if (C1696130u88.LIZ) {
            long jLJFF = C1694890u68.LJFF(getCurrentAweme());
            long jLJFF2 = C1694890u68.LJFF(this.T2);
            Aweme currentAweme = getCurrentAweme();
            String mixId2 = null;
            if (currentAweme != null) {
                mixId = currentAweme.getMixId();
            } else {
                mixId = null;
            }
            Aweme aweme = this.T2;
            if (aweme != null) {
                mixId2 = aweme.getMixId();
            }
            if (Intrinsics.areEqual(mixId, mixId2) && jLJFF != jLJFF2 && jLJFF != jLJFF2 + 1 && jLJFF != jLJFF2 - 1) {
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                DuxToastV2.makeShowSystemToast$default(duxToastV2, context, getContext().getString(R.string.__res_0x7f115d65), null, null, 0, false, null, false, 252, null);
            }
        }
    }

    @Override // X.C0LMC
    public final void LLZZZIL(List<Aweme> list) {
        if (!this.P2) {
            super.LLZZZIL(list);
        }
        this.P2 = false;
    }

    @Subscribe
    public final void onEvent(C545980LMr event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.H2 = event.LIZ;
    }

    public final boolean v(Fragment fragment) {
        FragmentActivity activity;
        ServiceManager serviceManager;
        IDescLayerMaskService iDescLayerMaskService;
        if (fragment == null || (activity = fragment.getActivity()) == null || (serviceManager = ServiceManager.get()) == null || (iDescLayerMaskService = (IDescLayerMaskService) serviceManager.getService(IDescLayerMaskService.class)) == null) {
            return false;
        }
        return iDescLayerMaskService.LIZIZ(activity);
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onCreate(Bundle bundle) {
        CompilationPageParam compilationPageParam;
        super.onCreate(bundle);
        MixVideoParam mixVideoParamLIZ = this.G3;
        if (mixVideoParamLIZ == null) {
            FeedParam feedParam = this.param;
            if (!(feedParam instanceof CompilationPageParam) || (compilationPageParam = (CompilationPageParam) feedParam) == null || (mixVideoParamLIZ = compilationPageParam.getMixParam()) == null) {
                FragmentActivity activity = this.C2.getActivity();
                if (activity != null) {
                    mixVideoParamLIZ = C0M2H.LIZ(activity);
                } else {
                    mixVideoParamLIZ = null;
                }
            }
        }
        this.G3 = mixVideoParamLIZ;
        setReportPlayTimeWhenFinishingWithSharedPlayer(true);
    }

    public final void x(Aweme aweme) {
        if (aweme == null) {
            return;
        }
        List<Aweme> items = getAdapter().getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        int iIndexOf = items.indexOf(aweme);
        if (iIndexOf < 0) {
            return;
        }
        if (C2396821IlR.LIZIZ.LJIIZILJ() && IPadMultiScreenDelegate.INSTANCE.LJIIJ(null)) {
            getViewPager().LJJIL(iIndexOf, false);
        } else {
            getViewPager().setCurrentItem(iIndexOf);
        }
    }

    @Override // X.C0LMC
    public final int LLLLIILLL(List<Aweme> list) {
        boolean z;
        MixStruct mixInfo;
        if (list == null) {
            return -1;
        }
        boolean zLIZLLL = C1694890u68.LIZLLL((Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list));
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        if (aweme != null && (mixInfo = aweme.getMixInfo()) != null && mixInfo.isIaa == 1) {
            z = true;
        } else {
            z = false;
        }
        if (this.b4 && !zLIZLLL && !z) {
            int i = 0;
            for (Aweme aweme2 : list) {
                if (!Intrinsics.areEqual(aweme2.getAid(), getCurrentAwemeId()) && !Intrinsics.areEqual(aweme2.getRepostGroupId(), getCurrentAwemeId())) {
                    i++;
                } else {
                    return i;
                }
            }
            return -1;
        }
        return super.LLLLIILLL(list);
    }

    @Override // X.C0LMC
    public final boolean LLLLLL(View view, View view2) {
        String str;
        MixVideoParam mixVideoParam = this.G3;
        if (mixVideoParam != null) {
            str = mixVideoParam.compilationPageType;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "compilation_immersion_page") && !C3117012q.LIZ) {
            if (view != null) {
                ViewExtensionsKt.makeGone(view);
            }
            if (view2 != null) {
                ViewExtensionsKt.makeGone(view2);
                return true;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0u86] */
    public MixVideoListFragmentPanel(AbstractC1353760lDv mixFragment, FeedParam feedParam) {
        super(feedParam);
        Intrinsics.checkNotNullParameter(mixFragment, "mixFragment");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.C2 = mixFragment;
        this.o3 = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 598));
        this.C3 = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(this, feedParam, 45));
        this.H3 = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 592));
        this.V3 = new FeedPlayContextObserver() { // from class: X.0u86
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.C0 | FeedPlayContextObserver.F0 | FeedPlayContextObserver.FLAG_RenderFirstFrame;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LI(FeedPausePlayParam feedPausePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam feedResumePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void eN(FeedPlayingParam feedPlayingParam) {
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void wm(FeedResumeParam feedResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yF(boolean z) {
                FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void I1(FeedTryPreRenderParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void In(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ks(FeedSeekStartParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void OG(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void PJ(FeedSeekEndParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void SL(FeedSubtitleInfoParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void a4(FeedPlayStopParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yD(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                MixVideoListFragmentPanel mixVideoListFragmentPanel = this.a;
                mixVideoListFragmentPanel.w(mixVideoListFragmentPanel.getCurrentAweme(), this.a.getEventType(), param.LJII(), param);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam param) {
                Aweme aweme;
                Video video;
                Intrinsics.checkNotNullParameter(param, "param");
                MixVideoListFragmentPanel mixVideoListFragmentPanel = this.a;
                float fLJFF = param.LJFF();
                if (mixVideoListFragmentPanel.C2.isAdded() && !mixVideoListFragmentPanel.G2 && mixVideoListFragmentPanel.getCurIndex() + 1 != mixVideoListFragmentPanel.getAdapter().getCount() && mixVideoListFragmentPanel.getViewPager().getScrollState() == 0) {
                    Fragment fragment = mixVideoListFragmentPanel.getFragment();
                    Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
                    if (!mixVideoListFragmentPanel.v(fragment) && !((DialogShowingManager) mixVideoListFragmentPanel.o3.getValue()).isLongPressLayerShowing(true) && (aweme = mixVideoListFragmentPanel.getAweme()) != null && (video = aweme.getVideo()) != null) {
                        if (Integer.valueOf(video.getDuration()).intValue() >= 5000) {
                            float f = 100;
                            Float fValueOf = Float.valueOf((r2.intValue() * (f - fLJFF)) / f);
                            float fFloatValue = fValueOf.floatValue();
                            if (fFloatValue < 5000.0f && fFloatValue > 0.0f) {
                                fValueOf.floatValue();
                                mixVideoListFragmentPanel.G2 = true;
                                Keva.getRepo("keva_automatic_continuation").storeBoolean("tip_show_time", true);
                                if (mixVideoListFragmentPanel.V2 == null) {
                                    Toast toast = new Toast(mixVideoListFragmentPanel.C2.getContext());
                                    mixVideoListFragmentPanel.V2 = toast;
                                    toast.setView(LayoutInflater.from(mixVideoListFragmentPanel.C2.getContext()).inflate(R.layout.__res_0x7f0d3708, (ViewGroup) null));
                                    Toast toast2 = mixVideoListFragmentPanel.V2;
                                    if (toast2 != null) {
                                        toast2.setGravity(48, 0, UnitUtils.dp2px(104.0d));
                                    }
                                    Toast toast3 = mixVideoListFragmentPanel.V2;
                                    if (toast3 != null) {
                                        toast3.setDuration(0);
                                    }
                                }
                                Toast toast4 = mixVideoListFragmentPanel.V2;
                                if (toast4 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast4);
                                }
                            }
                        }
                    }
                }
            }

            /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
            
                if (kotlin.jvm.internal.Intrinsics.areEqual(r1, "auto") != false) goto L23;
             */
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void j9(com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam r6) {
                /*
                    r5 = this;
                    java.lang.String r0 = "param"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(r5, r6)
                    com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel r0 = r6.getListFragmentPanel()
                    r3 = 0
                    if (r0 == 0) goto L8e
                    com.ss.android.ugc.aweme.feed.param.FeedParam r2 = r0.getParam()
                L13:
                    boolean r0 = r2 instanceof com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam
                    if (r0 == 0) goto L8c
                    com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam r2 = (com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam) r2
                L19:
                    com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel r0 = r6.getListFragmentPanel()
                    if (r0 == 0) goto L8a
                    com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.getParam()
                    if (r0 == 0) goto L8a
                    java.lang.String r0 = r0.getEnterMethodValue()
                L29:
                    java.lang.String r1 = "slide"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                    if (r0 == 0) goto L55
                    if (r2 == 0) goto L53
                    java.lang.String r0 = r2.getMixCompilationPlayMethod()
                L37:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                    if (r0 != 0) goto L4b
                    if (r2 == 0) goto L51
                    java.lang.String r1 = r2.getMixCompilationPlayMethod()
                L43:
                    java.lang.String r0 = "auto"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L55
                L4b:
                    com.ss.android.ugc.aweme.mix.videodetail.MixVideoListFragmentPanel r0 = r5.a
                    r0.y()
                L50:
                    return
                L51:
                    r1 = r3
                    goto L43
                L53:
                    r0 = r3
                    goto L37
                L55:
                    if (r2 == 0) goto L5f
                    com.ss.android.ugc.aweme.mix.model.MixVideoParam r0 = r2.getMixParam()
                    if (r0 == 0) goto L5f
                    java.lang.String r3 = r0.enterMethod
                L5f:
                    java.lang.String r0 = "click_next_video"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
                    if (r0 == 0) goto L50
                    java.lang.String r1 = r2.getMixCompilationPlayMethod()
                    java.lang.String r0 = "default"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L50
                    com.ss.android.ugc.aweme.mix.model.MixVideoParam r0 = r2.getMixParam()
                    if (r0 == 0) goto L90
                    long r3 = r0.enterEpisode
                    com.ss.android.ugc.aweme.mix.videodetail.MixVideoListFragmentPanel r0 = r5.a
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
                    long r1 = X.C1694890u68.LJFF(r0)
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 != 0) goto L90
                    return
                L8a:
                    r0 = r3
                    goto L29
                L8c:
                    r2 = r3
                    goto L19
                L8e:
                    r2 = r3
                    goto L13
                L90:
                    com.ss.android.ugc.aweme.mix.videodetail.MixVideoListFragmentPanel r0 = r5.a
                    r0.y()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1696110u86.j9(com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam):void");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
        this.k4 = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, "auto") != false) goto L15;
     */
    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void doOnRenderFirstFrame(com.ss.android.ugc.aweme.feed.model.Aweme r6, long r7) {
        /*
            r5 = this;
            super.doOnRenderFirstFrame(r6, r7)
            com.ss.android.ugc.aweme.feed.param.FeedParam r1 = r5.param
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam
            r3 = 0
            if (r0 == 0) goto L6a
            r2 = r1
            com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam r2 = (com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam) r2
        Ld:
            java.lang.String r0 = r1.getEnterMethodValue()
            java.lang.String r1 = "slide"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L3b
            if (r2 == 0) goto L39
            java.lang.String r0 = r2.getMixCompilationPlayMethod()
        L1f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L33
            if (r2 == 0) goto L37
            java.lang.String r1 = r2.getMixCompilationPlayMethod()
        L2b:
            java.lang.String r0 = "auto"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L3b
        L33:
            r5.y()
        L36:
            return
        L37:
            r1 = r3
            goto L2b
        L39:
            r0 = r3
            goto L1f
        L3b:
            if (r2 == 0) goto L45
            com.ss.android.ugc.aweme.mix.model.MixVideoParam r0 = r2.getMixParam()
            if (r0 == 0) goto L45
            java.lang.String r3 = r0.enterMethod
        L45:
            java.lang.String r0 = "click_next_video"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L36
            java.lang.String r1 = r2.getMixCompilationPlayMethod()
            java.lang.String r0 = "default"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L36
            com.ss.android.ugc.aweme.mix.model.MixVideoParam r0 = r2.getMixParam()
            if (r0 == 0) goto L6c
            long r3 = r0.enterEpisode
            long r1 = X.C1694890u68.LJFF(r6)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L6c
            return
        L6a:
            r2 = r3
            goto Ld
        L6c:
            r5.y()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.videodetail.MixVideoListFragmentPanel.doOnRenderFirstFrame(com.ss.android.ugc.aweme.feed.model.Aweme, long):void");
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        super.onViewCreated(view, bundle);
        getViewPager().LJFF(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0u87
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                super.onPageSelected(i);
                Toast toast = this.a.V2;
                if (toast != null) {
                    toast.cancel();
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                if (i != 0) {
                    if (i == 1) {
                        this.a.P2 = true;
                    }
                } else {
                    this.a.getViewPager().setDisableScroll(false);
                    this.a.getViewPager().setCanTouch(true);
                }
            }
        });
        getViewPager().LJIIIZ(new C1979607iR() { // from class: X.085i
            @Override // X.C1979607iR, X.InterfaceC2287261EXx
            public final void onCurrentPageDataChanged() {
                VideoItemParams videoItemParams;
                C1025120cfr c1025120cfr;
                QLiveData<String> qLiveData;
                MixVideoListFragmentPanel mixVideoListFragmentPanel = this.a;
                IFeedViewHolder curFeedViewHolder = mixVideoListFragmentPanel.getCurFeedViewHolder();
                if (curFeedViewHolder != null && (videoItemParams = curFeedViewHolder.getVideoItemParams()) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && c1025120cfr.getActivity() != null) {
                    mixVideoListFragmentPanel.P3 = !C21629519e6.LJJJIL(mixVideoListFragmentPanel.getCurrentAweme());
                    FeedItemFragmentVM feedVM = curFeedViewHolder.getFeedVM();
                    if (feedVM != null && (qLiveData = feedVM.P3) != null) {
                        qLiveData.observe(c1025120cfr, new AObserverS384S0200000_4(mixVideoListFragmentPanel, curFeedViewHolder, 4));
                    }
                }
            }

            @Override // X.C1979607iR, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                if (i == 1) {
                    MixVideoListFragmentPanel mixVideoListFragmentPanel = this.a;
                    mixVideoListFragmentPanel.T2 = mixVideoListFragmentPanel.getCurrentAweme();
                }
            }
        });
        this.G2 = Keva.getRepo("keva_automatic_continuation").getBoolean("tip_show_time", false);
        getFeedContext();
        FeedPlayerContext feedPlayerContext = feedPlayerContext();
        Fragment fragment = getFragment();
        Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
        feedPlayerContext.observer(fragment, this.V3);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c9 A[SYNTHETIC] */
    @Override // X.C0LMC, X.C0XH9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRefreshResult(java.util.List<java.lang.Object> r13, boolean r14) throws java.lang.NumberFormatException {
        /*
            r12 = this;
            r8 = 1
            r7 = 0
            if (r13 == 0) goto L48
            boolean r0 = r13.isEmpty()
            if (r0 != 0) goto L48
            r0 = 0
        Lb:
            r11 = 0
            if (r0 == 0) goto L4a
            boolean r0 = r12.k4
            if (r0 == 0) goto L4a
            X.0lDv r1 = r12.C2
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.mix.refactor.inner.CompilationInnerPageFragment
            if (r0 == 0) goto L4a
            com.ss.android.ugc.aweme.mix.refactor.inner.CompilationInnerPageFragment r1 = (com.ss.android.ugc.aweme.mix.refactor.inner.CompilationInnerPageFragment) r1
            if (r1 == 0) goto L4a
            X.0uDp r0 = r1.uW()
            if (r0 == 0) goto L4a
            com.ss.android.ugc.aweme.mix.api.CompilationFlow r0 = r0.LIZ()
            if (r0 == 0) goto L4a
            com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel<T, K>$a r0 = r0.f10126t
            if (r0 == 0) goto L4a
            com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel<T, K extends X.0Lhw<T>> r0 = com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel.this
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.c
            if (r0 == 0) goto L4a
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4a
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r12.getStatusViewSafely(r8)
            r0.showLoading()
            r12.k4 = r7
            return
        L48:
            r0 = 1
            goto Lb
        L4a:
            super.onRefreshResult(r13, r14)
            androidx.fragment.app.Fragment r0 = r12.getFragment()
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 == 0) goto L6b
            com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter r2 = r12.mAdapter
            X.0LQp r0 = X.C554890Lim.LIZ(r0)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.a
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r2.u = r0
        L6b:
            boolean r0 = r12.b4
            if (r0 == 0) goto L70
            return
        L70:
            com.ss.android.ugc.aweme.mix.model.MixVideoParam r0 = r12.G3
            if (r0 == 0) goto Ld3
            long r0 = r0.getEnterEpisodeNum()
            java.lang.Long r10 = java.lang.Long.valueOf(r0)
        L7c:
            com.ss.android.ugc.aweme.mix.model.MixVideoParam r0 = r12.G3
            if (r0 == 0) goto Ld1
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r0.getMixInfo()
            if (r0 == 0) goto Ld1
            java.lang.String r9 = r0.mixId
        L88:
            if (r13 == 0) goto Lc5
            int r6 = r13.size()
        L8e:
            if (r7 >= r6) goto Lc5
            if (r13 == 0) goto Lcf
            java.lang.Object r5 = r13.get(r7)
        L96:
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.feed.model.Aweme
            if (r0 == 0) goto Lcc
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = (com.ss.android.ugc.aweme.feed.model.Aweme) r5
            if (r5 == 0) goto Lcd
            java.lang.String r0 = r5.getMixId()
        La2:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r9)
            if (r0 == 0) goto Lc9
            if (r5 == 0) goto Lc6
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r5.getMixInfo()
            if (r0 == 0) goto Lc6
            com.ss.android.ugc.aweme.feed.model.MixStatisStruct r0 = r0.statis
            if (r0 == 0) goto Lc6
            long r3 = r0.currentEpisode
        Lb6:
            if (r10 == 0) goto Lc9
            long r1 = r10.longValue()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto Lc9
            r12.b4 = r8
            r12.x(r5)
        Lc5:
            return
        Lc6:
            r3 = 0
            goto Lb6
        Lc9:
            int r7 = r7 + 1
            goto L8e
        Lcc:
            r5 = r11
        Lcd:
            r0 = r11
            goto La2
        Lcf:
            r5 = r11
            goto L96
        Ld1:
            r9 = r11
            goto L88
        Ld3:
            r10 = r11
            goto L7c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.videodetail.MixVideoListFragmentPanel.onRefreshResult(java.util.List, boolean):void");
    }

    public final void w(Aweme aweme, String str, int i, FeedPlayCompletedParam feedPlayCompletedParam) {
        int iRoundToInt;
        this.T2 = getCurrentAweme();
        if (AppMonitor.INSTANCE.isAppBackground() || !this.C2.nW(getViewPager().getCurrentItem()) || !this.C2.nW(getViewPager().getCurrentItem() + 1) || getViewPager().getScrollState() != 0 || FeedPinchService.INSTANCE.getSpeedService().LIZ()) {
            return;
        }
        Fragment fragment = getFragment();
        Intrinsics.checkNotNull(fragment);
        if (!v(fragment) && !((DialogShowingManager) this.o3.getValue()).isAnyDialogShowing(true) && !this.H2) {
            IPinchViewModel iPinchViewModel = (IPinchViewModel) this.C3.getValue();
            if (iPinchViewModel != null && iPinchViewModel.XA0()) {
                return;
            }
            IPinchViewModel iPinchViewModel2 = (IPinchViewModel) this.C3.getValue();
            if (iPinchViewModel2 != null && iPinchViewModel2.Eg1()) {
                return;
            }
            if (C21629519e6.LJJJIL(getCurrentAweme()) && !this.P3) {
                return;
            }
            C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
            if (c1697760uAl.LJIIZILJ(aweme) && c1697760uAl.LJI(aweme)) {
                return;
            }
            C1694520u5X c1694520u5X = C1694520u5X.LIZIZ;
            if ((c1694520u5X.LJIIJJI(aweme) && c1694520u5X.LJIIIIZZ(aweme)) || C1BTL.LIZIZ.LIZLLL()) {
                return;
            }
            if (feedPlayCompletedParam != null && feedPlayCompletedParam.LJI()) {
                return;
            }
            if (BgAudioPlayAutoPlayConfig.LIZIZ() && feedPlayCompletedParam != null && feedPlayCompletedParam.LJIIJJI()) {
                return;
            }
            if (getAdapter().getCount() - 1 > getCurIndex()) {
                getViewPager().setCanTouch(false);
                getViewPager().setDisableScroll(true);
                setEnterMethodValue("slide");
                getViewPager().LJJIL(getViewPager().getCurrentItem() + 1, true);
                return;
            }
            if (Intrinsics.areEqual(this.param.getCompilationPageType(), "compilation_immersion_page") || ((Keva) RecommendPageSwipeGuideManage.LIZ.getValue()).getInt("key_play_page_guide_show", 0) >= 3 || this.mLoadMoreLayout.E) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = getViewPager().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (C14HE.LJIJ == 0) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 102, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            marginLayoutParams.setMargins(0, -iRoundToInt, 0, iRoundToInt);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getViewPager(), marginLayoutParams);
            RecommendPageSwipeGuideManage.LIZ("key_play_page_guide_show", false);
            this.mLoadMoreLayout.LJIIJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void mobScroll(boolean z, Aweme aweme, Aweme aweme2, int i, int i2) {
        String str;
        super.mobScroll(z, aweme, aweme2, i, i2);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.param.getFrom());
        if (z) {
            str = "down";
        } else {
            str = "up";
        }
        eventMapBuilderNewBuilder.appendParam("slide_way_up", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("compilation_page_slide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.videodetail.MixVideoListFragmentPanel", "com.ss.android.ugc.aweme.mix.videodetail.MixVideoListFragmentPanel", "mobScroll", "(ZLcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/model/Aweme;II)V", "0");
    }
}
