package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode;

import X.C1659620tBF;
import X.C1679660thZ;
import X.C1690660tzJ;
import X.C2036407rb;
import X.C2036507rc;
import X.C978530bSi;
import X.InterfaceC1659530tB6;
import X.InterfaceC1680870tjW;
import Y.ARunnableS165S0200000_33;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.experiment.ViewPagerListenerCrashAB;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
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
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.CleanTiming;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.FeedScrollWidgetOpt;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.ShowTiming;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class CleanModeComponent extends AbsFeedComponent {
    public boolean j;
    public final Lazy k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9940m;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "CleanModeComponent";
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class CleanWidgetType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CleanWidgetType[] $VALUES;
        public static final CleanWidgetType DELAY_RUN;
        public static final CleanWidgetType DRAG;
        public static final CleanWidgetType NONE;
        public static final CleanWidgetType SETTLING;
        public final String desc;

        public static EnumEntries<CleanWidgetType> getEntries() {
            return $ENTRIES;
        }

        public final String getDesc() {
            return this.desc;
        }

        public static CleanWidgetType[] values() {
            return (CleanWidgetType[]) $VALUES.clone();
        }

        static {
            CleanWidgetType cleanWidgetType = new CleanWidgetType("NONE", 0, "none");
            NONE = cleanWidgetType;
            CleanWidgetType cleanWidgetType2 = new CleanWidgetType("DELAY_RUN", 1, "delay_run");
            DELAY_RUN = cleanWidgetType2;
            CleanWidgetType cleanWidgetType3 = new CleanWidgetType("DRAG", 2, "drag");
            DRAG = cleanWidgetType3;
            CleanWidgetType cleanWidgetType4 = new CleanWidgetType("SETTLING", 3, "settling");
            SETTLING = cleanWidgetType4;
            CleanWidgetType[] cleanWidgetTypeArr = {cleanWidgetType, cleanWidgetType2, cleanWidgetType3, cleanWidgetType4};
            $VALUES = cleanWidgetTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(cleanWidgetTypeArr);
        }

        public static CleanWidgetType valueOf(String str) {
            return (CleanWidgetType) Enum.valueOf(CleanWidgetType.class, str);
        }

        public CleanWidgetType(String str, int i, String str2) {
            this.desc = str2;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    public final Runnable LJLIL() {
        return (Runnable) this.k.getValue();
    }

    public final void LJJZ() {
        boolean z;
        boolean z2;
        String str;
        Fragment fragment = getFragment();
        if (fragment != null) {
            ICleanModeService iCleanModeServiceLJJIIJZLJL = CleanModeServiceImpl.LJJIIJZLJL();
            ICleanModeExecutor iCleanModeExecutorLJJIIJ = CleanModeServiceImpl.LJJIIJ();
            CleanModeCommand lastCommand = iCleanModeExecutorLJJIIJ.getLastCommand(fragment, getEventType());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkCleanMode, lastCommand: ");
            sb.append(lastCommand);
            ALog.i("CleanModeImpl", StringBuilderCache.release(sb));
            FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkCleanMode, lastCommand: ");
            sb2.append(lastCommand);
            feedCommonLogger.i("CleanModeImpl", StringBuilderCache.release(sb2));
            if (lastCommand != null && lastCommand.LIZ) {
                z = true;
            } else {
                z = false;
            }
            if (z && lastCommand.LJFF) {
                if (FeedScrollWidgetOpt.LIZIZ() == CleanTiming.GONE_WHEN_ANIM_END && !FeedScrollWidgetOpt.LJ()) {
                    this.j = false;
                    C978530bSi c978530bSi = C978530bSi.LIZ;
                    Runnable runnableLJLIL = LJLIL();
                    c978530bSi.getClass();
                    C978530bSi.LIZ(runnableLJLIL);
                }
                iCleanModeServiceLJJIIJZLJL.toggleCleanMode(fragment, getEventType(), lastCommand.LJ());
            } else if (FeedScrollWidgetOpt.LIZIZ() == CleanTiming.GONE_WHEN_ANIM_END && !FeedScrollWidgetOpt.LJ() && !this.j) {
                C978530bSi.LIZ.getClass();
                if (QmiHandler.hasMessages2(C978530bSi.LIZIZ, 391874205)) {
                    ALog.d("CleanModeImpl", "cancel delay clean mode");
                    C978530bSi.LIZ(LJLIL());
                    this.j = false;
                }
            }
            Intrinsics.checkNotNull(iCleanModeExecutorLJJIIJ);
            Intrinsics.checkNotNull(iCleanModeServiceLJJIIJZLJL);
            if (lastCommand != null && lastCommand.LIZ) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && !lastCommand.LJFF && Intrinsics.areEqual(lastCommand.LIZIZ, "text_expand")) {
                CleanModeCommand latestCommandByRequest = iCleanModeExecutorLJJIIJ.getLatestCommandByRequest(fragment, getEventType(), "feed_scroll_widget");
                if (latestCommandByRequest != null && latestCommandByRequest.LIZ && ((Boolean) FeedScrollWidgetOpt.LJIIJJI.getValue()).booleanValue()) {
                    iCleanModeServiceLJJIIJZLJL.toggleCleanMode(fragment, getEventType(), latestCommandByRequest.LJ());
                }
            } else if (((Boolean) FeedScrollWidgetOpt.LJIIL.getValue()).booleanValue()) {
                if (lastCommand != null) {
                    str = lastCommand.LIZIZ;
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(str, "feed_scroll_widget")) {
                    iCleanModeServiceLJJIIJZLJL.toggleCleanMode(fragment, getEventType(), ((CleanModeCommand) this.f9940m.getValue()).LJ());
                }
            }
            if (FeedScrollWidgetOpt.LJ()) {
                if (FeedScrollWidgetOpt.LIZIZ() == CleanTiming.GONE_WHEN_ANIM_END) {
                    ALog.d("CleanModeImpl", "cancel delay clean mode");
                    C978530bSi c978530bSi2 = C978530bSi.LIZ;
                    Runnable runnableLJLIL2 = LJLIL();
                    c978530bSi2.getClass();
                    C978530bSi.LIZ(runnableLJLIL2);
                    this.j = false;
                }
                LJLJI(false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        LJJZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanModeComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS850S0100000_19(this, 435));
        this.l = -1;
        this.f9940m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS331S0000000_33.get$arr$(320));
    }

    public final void LJL(CleanWidgetType cleanWidgetType) {
        FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cleanWidget, reason: ");
        sb.append(cleanWidgetType);
        feedCommonLogger.i("CleanModeImpl", StringBuilderCache.release(sb));
        if (FeedScrollWidgetOpt.LJ()) {
            LJLJI(true);
        } else {
            CleanModeServiceImpl.LJJIIJZLJL().toggleCleanMode(getFragment(), getEventType(), (CleanModeCommand) this.f9940m.getValue());
        }
    }

    public final void LJLJI(boolean z) {
        String launchEventType;
        Fragment fragment = getFragment();
        FeedParam paramP = this.a.getParamP();
        if (paramP != null) {
            launchEventType = paramP.getLaunchEventType();
        } else {
            launchEventType = null;
        }
        C2036507rc c2036507rcLIZ = C2036407rb.LIZ(fragment, launchEventType);
        if (c2036507rcLIZ != null) {
            c2036507rcLIZ.a.setValue(Boolean.valueOf(z));
        }
    }

    @Subscribe(sticky = true)
    public final void onFeedFragmentLifeCycleEvent(C1679660thZ event) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 1) {
            IBaseListFragmentPanel iBaseListFragmentPanel = event.LIZJ;
            String eventType = null;
            if (iBaseListFragmentPanel != null) {
                fragment = iBaseListFragmentPanel.getFragment();
            } else {
                fragment = null;
            }
            if (Intrinsics.areEqual(fragment, getFragment())) {
                IBaseListFragmentPanel iBaseListFragmentPanel2 = event.LIZJ;
                if (iBaseListFragmentPanel2 != null) {
                    eventType = iBaseListFragmentPanel2.getEventType();
                }
                if (Intrinsics.areEqual(eventType, getEventType())) {
                    LJJZ();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2 && ((Boolean) FeedScrollWidgetOpt.LJIIJ.getValue()).booleanValue() && FeedScrollWidgetOpt.LIZIZ() == CleanTiming.GONE_WHEN_ANIM_END && this.l == this.a.feedViewPagerContext().LJIIIIZZ()) {
                    LJJZ();
                    return;
                }
                return;
            }
            this.l = this.a.feedViewPagerContext().LJIIIIZZ();
            if (FeedScrollWidgetOpt.LIZIZ() == CleanTiming.GONE_WHEN_SCROLL_START) {
                LJL(CleanWidgetType.DRAG);
                return;
            }
            if (FeedScrollWidgetOpt.LIZIZ() != CleanTiming.GONE_WHEN_ANIM_END) {
                return;
            }
            C978530bSi c978530bSi = C978530bSi.LIZ;
            Runnable runnableLJLIL = LJLIL();
            c978530bSi.getClass();
            C978530bSi.LIZ(runnableLJLIL);
            Runnable runnable = LJLIL();
            long jLIZ = FeedScrollWidgetOpt.LIZ();
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            TransmitHandler transmitHandler = C978530bSi.LIZIZ;
            Message messageObtain = Message.obtain(transmitHandler, runnable);
            messageObtain.what = 391874205;
            transmitHandler.sendMessageDelayed(messageObtain, jLIZ);
            return;
        }
        if (!((Boolean) FeedScrollWidgetOpt.LJIIJJI.getValue()).booleanValue()) {
            return;
        }
        LJJZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJJLZIJ(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (((Boolean) FeedScrollWidgetOpt.LJIILJJIL.getValue()).booleanValue()) {
            if (FeedScrollWidgetOpt.LJ()) {
                LJLJI(false);
            } else {
                CleanModeServiceImpl.LJJIIJZLJL().toggleCleanMode(getFragment(), getEventType(), ((CleanModeCommand) this.f9940m.getValue()).LJ());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void Hq(IFeedViewHolder feedViewHolder, int i) {
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (FeedScrollWidgetOpt.LIZLLL() == ShowTiming.DEFAULT_DO_NOTHING) {
            LJJZ();
        } else if (((Boolean) FeedScrollWidgetOpt.LJIIJJI.getValue()).booleanValue() && this.a.feedViewPagerContext().a.getViewPager().getScrollState() == 0) {
            LJJZ();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("no need check clean mode, currentScrollState is ");
            sb.append(this.a.feedViewPagerContext().a.getViewPager().getScrollState());
            ALog.d("CleanModeImpl", StringBuilderCache.release(sb));
        }
        if (this.a.feedViewPagerContext().a.getViewPager().getScrollState() == 2) {
            int i2 = C1659620tBF.LIZ[FeedScrollWidgetOpt.LIZIZ().ordinal()];
            if (i2 != 1) {
                if (i2 == 2 && !this.j) {
                    C978530bSi c978530bSi = C978530bSi.LIZ;
                    Runnable runnableLJLIL = LJLIL();
                    c978530bSi.getClass();
                    C978530bSi.LIZ(runnableLJLIL);
                    LJL(CleanWidgetType.SETTLING);
                    return;
                }
                return;
            }
            LJL(CleanWidgetType.SETTLING);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment;
        EventBusWrapper.register(this);
        String launchEventType = null;
        if (FeedScrollWidgetOpt.LIZIZ() != CleanTiming.DEFAULT_DO_NOTHING && FeedScrollWidgetOpt.LJ()) {
            Fragment fragment2 = getFragment();
            FeedParam paramP = this.a.getParamP();
            if (paramP != null) {
                launchEventType = paramP.getLaunchEventType();
            }
            C2036507rc c2036507rcLIZ = C2036407rb.LIZ(fragment2, launchEventType);
            if (c2036507rcLIZ != null && Intrinsics.areEqual(c2036507rcLIZ.a.getValue(), Boolean.TRUE)) {
                LJLJI(false);
            }
        }
        if (FeedScrollWidgetOpt.LIZLLL() == ShowTiming.FIRST_FRAME_RENDER && (fragment = getFragment()) != null) {
            FeedPlayerContext feedPlayerContext = this.a.feedPlayerContext();
            LifecycleOwner viewLifecycleOwner = fragment.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            feedPlayerContext.observer(viewLifecycleOwner, new FeedPlayContextObserver() { // from class: X.0mNS
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.FLAG_RenderFirstFrame;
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
                public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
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
                public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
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
                public final void j9(FeedFirstFrameParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (this.a.a.feedViewPagerContext().a.getViewPager().getScrollState() != 1) {
                        this.a.LJJZ();
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }
            });
        }
        if (FeedScrollWidgetOpt.LIZLLL() == ShowTiming.COMPLETE_SCROLL) {
            VerticalViewPager verticalViewPagerLJFF = this.a.feedViewPagerContext().LJFF();
            if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
                InterfaceC1680870tjW interfaceC1680870tjW = new InterfaceC1680870tjW() { // from class: X.0tBG
                    @Override // X.InterfaceC1680870tjW
                    public final void LIZ() {
                        this.LIZ.LJJZ();
                    }
                };
                if (verticalViewPagerLJFF.z4 && ViewPagerListenerCrashAB.LIZ()) {
                    TimonTransmit.android_view_View_post(verticalViewPagerLJFF, new ARunnableS165S0200000_33(verticalViewPagerLJFF, interfaceC1680870tjW, 5));
                } else {
                    ((ArrayList) verticalViewPagerLJFF.A4).add(interfaceC1680870tjW);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrolled(int i, float f, int i2) {
        if (this.a.feedViewPagerContext().a.getViewPager().getScrollState() == 1 && i < this.a.feedViewPagerContext().LJIIIIZZ() && FeedScrollWidgetOpt.LIZIZ() == CleanTiming.GONE_WHEN_ANIM_END && !this.j) {
            ALog.d("CleanModeImpl", "try drag to previous, clean now");
            C978530bSi c978530bSi = C978530bSi.LIZ;
            Runnable runnableLJLIL = LJLIL();
            c978530bSi.getClass();
            C978530bSi.LIZ(runnableLJLIL);
            LJLIL().run();
        }
    }
}
