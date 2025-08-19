package com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.autoplay.component;

import X.C08C6;
import X.C1328480kZ9;
import X.C1398060mNN;
import X.C1668630tPm;
import X.C1668800tQ3;
import X.C1670130tSC;
import X.C1670810tTI;
import X.C1670820tTJ;
import X.C1670830tTK;
import X.C1670870tTO;
import X.C1670880tTP;
import X.C1683230tnK;
import X.C1690660tzJ;
import X.C1695730u7U;
import X.C1972707hK;
import X.C1BTL;
import X.C21629419e5;
import X.C21629519e6;
import X.C2396821IlR;
import X.InterfaceC1657860t8P;
import X.InterfaceC1659530tB6;
import X.InterfaceC1670850tTM;
import X.InterfaceC21587719Ts;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextBaseComponent;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextViewModel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.service.PadPIPServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.autoplay.PadAutoPlayShieldSceneSetting;
import com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.autoplay.data.PadAutoPlayKeva;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longvideoplus.abtest.LongVideoAutoPlayNextExp;
import com.ss.android.ugc.aweme.pad_api.business.tab.IPadBottomTabService;
import com.ss.android.ugc.aweme.pad_api.experiment.PadFixAutoPlayModeExperiment;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes28.dex */
public final class PadAutoNextComponent extends AutoNextBaseComponent implements CountDownTimer.CountDownTimerListener {
    public boolean A;
    public final Lazy B;
    public final Lazy C;
    public QLiveData<Boolean> D;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9988m;
    public boolean n;
    public boolean o;
    public CountDownTimer p;
    public int q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public IPinchViewModel f9989t;
    public String u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PadAutoNextComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    public final DialogShowingManager LJJZ() {
        return (DialogShowingManager) this.l.getValue();
    }

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onFinish() {
        LJLIL("onFinish is called.");
        if (this.f9988m) {
            LJLJJLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        CountDownTimer countDownTimer = this.p;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.p = null;
        LJLIL("onDestroyView is called.");
    }

    public final void LJLJI() {
        FeedItemFragmentVM feedVM;
        QLiveData<String> qLiveData;
        LJLIL("stopAutoNext is called.");
        this.a.feedPlayerContext().removeObserverForever((C1398060mNN) this.w.getValue());
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null && (feedVM = currentViewHolder.getFeedVM()) != null && (qLiveData = feedVM.P3) != null) {
            qLiveData.removeObserver((Observer) this.x.getValue());
        }
        LJL();
    }

    public final void LJL() {
        QLiveData qLiveData;
        QLiveData qLiveData2;
        if (this.f9988m) {
            CountDownTimer countDownTimer = this.p;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.p = null;
            if (this.f9988m) {
                this.q = 20;
                CountDownTimer countDownTimer2 = new CountDownTimer(20000L, 1000L, this);
                this.p = countDownTimer2;
                countDownTimer2.start();
            }
        } else {
            CountDownTimer countDownTimer3 = this.p;
            if (countDownTimer3 != null) {
                countDownTimer3.cancel();
            }
            this.p = null;
        }
        if (this.n) {
            C1670810tTI c1670810tTI = AutoNextViewModel.e;
            FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
            c1670810tTI.getClass();
            AutoNextViewModel autoNextViewModelLIZ = C1670810tTI.LIZ(fragmentActivityLJJLIIJ);
            if (autoNextViewModelLIZ != null && (qLiveData2 = (QLiveData) autoNextViewModelLIZ.d.getValue()) != null) {
                qLiveData2.observe(LJJLIIJ(), (Observer) this.B.getValue());
                return;
            }
            return;
        }
        C1670810tTI c1670810tTI2 = AutoNextViewModel.e;
        FragmentActivity fragmentActivityLJJLIIJ2 = LJJLIIJ();
        c1670810tTI2.getClass();
        AutoNextViewModel autoNextViewModelLIZ2 = C1670810tTI.LIZ(fragmentActivityLJJLIIJ2);
        if (autoNextViewModelLIZ2 == null || (qLiveData = (QLiveData) autoNextViewModelLIZ2.d.getValue()) == null) {
            return;
        }
        qLiveData.removeObserver((Observer) this.B.getValue());
    }

    public final void LJLJJLL() {
        boolean zBooleanValue;
        IPinchViewModel iPinchViewModel;
        FeedItemFragmentVM feedVM;
        QLiveData<Boolean> qLiveData;
        Boolean value;
        ILiveRoomService iLiveRoomServiceRoomService;
        C1668630tPm c1668630tPmLIZ;
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP != null && (c1668630tPmLIZ = C08C6.LIZ(fragmentP)) != null && c1668630tPmLIZ.a) {
            return;
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (iLiveRoomServiceRoomService = liveService.roomService()) != null && iLiveRoomServiceRoomService.inLivingRoom()) {
            return;
        }
        Fragment fragment = getFragment();
        if (fragment != null) {
            List listLIZJ = C1328480kZ9.LIZ(fragment).LIZJ(InterfaceC1670850tTM.class);
            if (!(listLIZJ instanceof Collection) || !listLIZJ.isEmpty()) {
                Iterator it = listLIZJ.iterator();
                while (it.hasNext()) {
                    if (!((InterfaceC1670850tTM) it.next()).canMoveToNext()) {
                        return;
                    }
                }
            }
        }
        if (!AggregatedPlayerRefactorExperiment.LJFF()) {
            Aweme awemeLIZIZ = this.a.feedDataContext().LIZIZ(LJJLIL());
            if (C21629519e6.LJJLIIIJLJLI(awemeLIZIZ) && ((InterfaceC1657860t8P) this.v.getValue()).Vq(awemeLIZIZ) != ((InterfaceC1657860t8P) this.v.getValue()).o90(awemeLIZIZ) - 1) {
                return;
            }
        }
        LJLIL("checkCanMoveToNext is called.");
        C1670810tTI c1670810tTI = AutoNextViewModel.e;
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        c1670810tTI.getClass();
        AutoNextViewModel autoNextViewModelLIZ = C1670810tTI.LIZ(fragmentActivityLJJLIIJ);
        Boolean boolValueOf = null;
        if (autoNextViewModelLIZ != null) {
            boolValueOf = Boolean.valueOf(autoNextViewModelLIZ.Zk1());
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE) || !this.a.feedViewPagerContext().LJIILIIL()) {
            return;
        }
        DialogShowingManager dialogShowingManagerLJJZ = LJJZ();
        if (dialogShowingManagerLJJZ != null && dialogShowingManagerLJJZ.isSharePanelShowing(true)) {
            return;
        }
        DialogShowingManager dialogShowingManagerLJJZ2 = LJJZ();
        if (dialogShowingManagerLJJZ2 != null && dialogShowingManagerLJJZ2.isLongPressLayerShowing(true)) {
            return;
        }
        DialogShowingManager dialogShowingManagerLJJZ3 = LJJZ();
        if (dialogShowingManagerLJJZ3 != null && dialogShowingManagerLJJZ3.isPadControlPlaySpeedShowing(true)) {
            return;
        }
        DialogShowingManager dialogShowingManagerLJJZ4 = LJJZ();
        if (dialogShowingManagerLJJZ4 != null && dialogShowingManagerLJJZ4.isDownloadDialogShowing(true)) {
            return;
        }
        DialogShowingManager dialogShowingManagerLJJZ5 = LJJZ();
        if (dialogShowingManagerLJJZ5 != null && dialogShowingManagerLJJZ5.isDownloadedVideoShareDialogShowing(true)) {
            return;
        }
        DialogShowingManager dialogShowingManagerLJJZ6 = LJJZ();
        if (dialogShowingManagerLJJZ6 != null && dialogShowingManagerLJJZ6.isPrivacyDialogShowing(true)) {
            return;
        }
        DialogShowingManager dialogShowingManagerLJJZ7 = LJJZ();
        if (dialogShowingManagerLJJZ7 != null && dialogShowingManagerLJJZ7.isSwipeUpGuideShowing(true)) {
            return;
        }
        DialogShowingManager dialogShowingManagerLJJZ8 = LJJZ();
        if (dialogShowingManagerLJJZ8 != null && dialogShowingManagerLJJZ8.isCoCreatorPanelShowing(true)) {
            return;
        }
        DialogShowingManager dialogShowingManagerLJJZ9 = LJJZ();
        if (dialogShowingManagerLJJZ9 != null && dialogShowingManagerLJJZ9.isAnyDanmakuPanelShowing(true)) {
            return;
        }
        DialogShowingManager dialogShowingManagerLJJZ10 = LJJZ();
        if (dialogShowingManagerLJJZ10 != null && dialogShowingManagerLJJZ10.isPadSplitScreenDialogShowing(true)) {
            return;
        }
        DialogShowingManager dialogShowingManagerLJJZ11 = LJJZ();
        if (dialogShowingManagerLJJZ11 != null && dialogShowingManagerLJJZ11.isVideoAnalPanelShowing(true)) {
            return;
        }
        C2396821IlR c2396821IlR = C2396821IlR.LIZIZ;
        if (c2396821IlR.LIZIZ(LJJLIIJ()) && (c2396821IlR.LJIILJJIL() || IPadMultiScreenDelegate.INSTANCE.LJIIJ(getNullableActivity()))) {
            IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
            if (iPadMultiScreenDelegate.LJIILL(LJJLIIJ(), "compilation_comment_split_container") && !iPadMultiScreenDelegate.LJIIJ(LJJLIIJ())) {
                return;
            }
        } else {
            DialogShowingManager dialogShowingManagerLJJZ12 = LJJZ();
            if (dialogShowingManagerLJJZ12 != null && dialogShowingManagerLJJZ12.isCommentPanelShowing(true)) {
                return;
            }
        }
        if (c2396821IlR.LJIIIIZZ()) {
            IPadMultiScreenDelegate iPadMultiScreenDelegate2 = IPadMultiScreenDelegate.INSTANCE;
            if (iPadMultiScreenDelegate2.LJIILL(LJJLIIJ(), "compilation_inner_split_container") && !iPadMultiScreenDelegate2.LJIIJ(LJJLIIJ())) {
                return;
            }
        } else {
            DialogShowingManager dialogShowingManagerLJJZ13 = LJJZ();
            if (dialogShowingManagerLJJZ13 != null && dialogShowingManagerLJJZ13.isMixDialogShowing(true)) {
                return;
            }
        }
        if (IPadBottomTabService.LIZ.getInstance().LIZIZ()) {
            return;
        }
        DialogShowingManager dialogShowingManagerLJJZ14 = LJJZ();
        if (dialogShowingManagerLJJZ14 != null && dialogShowingManagerLJJZ14.isWeeklyRecommendPanelShowing(true)) {
            return;
        }
        DialogShowingManager dialogShowingManagerLJJZ15 = LJJZ();
        if ((dialogShowingManagerLJJZ15 != null && dialogShowingManagerLJJZ15.isAnchorDetailPageShowing(false)) || this.a.feedDataContext().getItemCount() - 1 <= LJJLIL()) {
            return;
        }
        Aweme awemeLIZIZ2 = this.a.feedDataContext().LIZIZ(LJJLIL());
        if (awemeLIZIZ2 != null && awemeLIZIZ2.getAwemeType() == 7000) {
            return;
        }
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        if (currentViewHolderP != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.R4) != null && (value = qLiveData.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("auto next,isEnterSeekBarMode = ");
        sb.append(zBooleanValue);
        LJLIL(StringBuilderCache.release(sb));
        if (zBooleanValue || PadPIPServiceImpl.LIZIZ().LJIIL() || ArraysKt___ArraysJvmKt.asList((Object[]) PadAutoPlayShieldSceneSetting.LIZIZ.getValue()).contains(getEventType()) || (iPinchViewModel = this.f9989t) == null || iPinchViewModel.Eg1()) {
            return;
        }
        IPadMultiScreenDelegate iPadMultiScreenDelegate3 = IPadMultiScreenDelegate.INSTANCE;
        if (iPadMultiScreenDelegate3.isMultiSplitScreenOpen(LJJLIIJ()) && !iPadMultiScreenDelegate3.LJJIIJ(LJJLIIJ())) {
            return;
        }
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && currentAweme.isCopyRightLongVideo() && LongVideoAutoPlayNextExp.LIZ() && (!C1695730u7U.LJJIJIL(currentAweme) || !Intrinsics.areEqual(currentAweme.getAid(), this.u))) {
            return;
        }
        this.a.feedViewPagerContext().moveViewPagerToNext(true);
    }

    public static void LJLIL(String str) {
        CrashlyticsWrapper.log("PadAutoNextComponent", str);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent, X.InterfaceC2238708j8
    public /* bridge */ /* synthetic */ void onInternalEvent(Object obj) {
        onInternalEvent((C21629419e5) obj);
    }

    @Subscribe
    public final void onQuitSearchPageEvent(C1668800tQ3 event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        if (str != null) {
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid)) {
                this.s = false;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onTick(long j) {
        LJLIL("onTick is called.");
        int i = this.q - 1;
        this.q = i;
        if (i <= 3) {
            LJLIL("mLiveCountDownCount <= 3.");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        CountDownTimer countDownTimer;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        this.s = false;
        FeedViewPagerContext feedViewPagerContext = this.a.feedViewPagerContext();
        VerticalViewPager verticalViewPagerLJFF = null;
        if (feedViewPagerContext != null) {
            verticalViewPagerLJFF = feedViewPagerContext.LJFF();
        }
        if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
            Object value = this.C.getValue();
            List<InterfaceC21587719Ts> list = verticalViewPagerLJFF.V2;
            if (list != null) {
                ((ArrayList) list).remove(value);
            }
        }
        if (this.f9988m && (countDownTimer = this.p) != null) {
            countDownTimer.pause();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        CountDownTimer countDownTimer;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        FeedViewPagerContext feedViewPagerContext = this.a.feedViewPagerContext();
        VerticalViewPager verticalViewPagerLJFF = null;
        if (feedViewPagerContext != null) {
            verticalViewPagerLJFF = feedViewPagerContext.LJFF();
        }
        if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
            verticalViewPagerLJFF.LJIIJJI((InterfaceC21587719Ts) this.C.getValue());
        }
        if (this.f9988m && (countDownTimer = this.p) != null) {
            countDownTimer.resume();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadAutoNextComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 388));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 237));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 328));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 329));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 389));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 390));
        this.A = true;
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 236));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 391));
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onAutoPlayEvent(C1670130tSC event) {
        boolean zLIZIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        C1670810tTI c1670810tTI = AutoNextViewModel.e;
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        c1670810tTI.getClass();
        AutoNextViewModel autoNextViewModelLIZ = C1670810tTI.LIZ(fragmentActivityLJJLIIJ);
        if (autoNextViewModelLIZ != null && event.LIZ == autoNextViewModelLIZ.Zk1()) {
            return;
        }
        this.o = true;
        if (autoNextViewModelLIZ == null) {
            return;
        }
        boolean z = event.LIZ;
        Boolean value = autoNextViewModelLIZ.Yk1().getValue();
        if (value != null) {
            zLIZIZ = value.booleanValue();
        } else {
            zLIZIZ = C1670810tTI.LIZIZ();
        }
        if (z == zLIZIZ) {
            return;
        }
        if (z) {
            autoNextViewModelLIZ.Yk1().postValue(Boolean.TRUE);
        } else {
            autoNextViewModelLIZ.Yk1().postValue(Boolean.FALSE);
        }
        PadAutoPlayKeva.LIZIZ("pad_auto_play_enable_key", !zLIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent
    public void onInternalEvent(C21629419e5 c21629419e5) {
        String aid;
        String aid2;
        LJLIL("onInternalEvent is called.");
        if (c21629419e5 instanceof C1670870tTO) {
            c21629419e5.getClass();
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                aid2 = currentAweme.getAid();
            } else {
                aid2 = null;
            }
            if (Intrinsics.areEqual((Object) null, aid2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PhotoPlayCompleteEvent = ");
                sb.append(c21629419e5);
                LJLIL(StringBuilderCache.release(sb));
                LJLJJLL();
                return;
            }
            return;
        }
        if (!(c21629419e5 instanceof C1670880tTP)) {
            return;
        }
        c21629419e5.getClass();
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 != null) {
            aid = currentAweme2.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual((Object) null, aid)) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PhotoPlayLastPicEvent = ");
        sb2.append(c21629419e5);
        LJLIL(StringBuilderCache.release(sb2));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextBaseComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        QLiveData<Boolean> qLiveData;
        boolean z;
        boolean z2;
        String str;
        boolean zLIZIZ;
        Boolean value;
        super.onPageSelected(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected, eventType(");
        sb.append(getEventType());
        sb.append(") currentIndex(");
        sb.append(i);
        sb.append(") currentAwemeDesc(");
        Aweme currentAweme = getCurrentAweme();
        String desc = null;
        if (currentAweme != null) {
            desc = currentAweme.getDesc();
        }
        sb.append(desc);
        sb.append(')');
        LJLIL(StringBuilderCache.release(sb));
        int i2 = 0;
        if (((Boolean) PadFixAutoPlayModeExperiment.LIZ.getValue()).booleanValue()) {
            QLiveData<Boolean> qLiveData2 = this.D;
            if (qLiveData2 != null && (value = qLiveData2.getValue()) != null) {
                zLIZIZ = value.booleanValue();
            } else {
                AutoNextViewModel.e.getClass();
                zLIZIZ = C1670810tTI.LIZIZ();
            }
            if (zLIZIZ || (this.A && C1BTL.LIZIZ.LIZLLL() && Intrinsics.areEqual(getEventType(), "compilation_play"))) {
                this.A = false;
                QLiveData<Boolean> qLiveData3 = this.D;
                if (qLiveData3 != null) {
                    qLiveData3.setValue(Boolean.TRUE);
                }
            } else {
                this.A = false;
                QLiveData<Boolean> qLiveData4 = this.D;
                if (qLiveData4 != null) {
                    qLiveData4.setValue(Boolean.FALSE);
                }
            }
        } else {
            C1670820tTJ.LIZ.getClass();
            if (C1670820tTJ.LIZIZ || (C1BTL.LIZIZ.LIZLLL() && Intrinsics.areEqual(getEventType(), "compilation_play") && ((qLiveData = this.D) == null || qLiveData.getValue() == null))) {
                QLiveData<Boolean> qLiveData5 = this.D;
                if (qLiveData5 != null) {
                    qLiveData5.setValue(Boolean.TRUE);
                }
            } else {
                QLiveData<Boolean> qLiveData6 = this.D;
                if (qLiveData6 != null) {
                    qLiveData6.setValue(Boolean.FALSE);
                }
            }
        }
        Aweme item = this.a.feedDataContext().getItem(i);
        if (item != null && item.isLive()) {
            z = true;
        } else {
            z = false;
        }
        this.f9988m = z;
        C1670820tTJ.LIZ.getClass();
        if (item != null && item.isAd() && !item.isLive()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.n = z2;
        C1BTL.LIZIZ.LJIILJJIL(item);
        LJL();
        C1683230tnK c1683230tnK = C1683230tnK.LIZIZ;
        if (!c1683230tnK.LJIIL()) {
            if (this.s) {
                this.r++;
            } else {
                this.r = 0;
            }
            this.s = true;
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("group_id", currentAweme2.getAid());
                eventMapBuilderNewBuilder.appendParam("enter_from", getEventType());
                eventMapBuilderNewBuilder.appendParam("author_id", currentAweme2.getAuthorUid());
                C1670810tTI c1670810tTI = AutoNextViewModel.e;
                Context context = getContext();
                c1670810tTI.getClass();
                AutoNextViewModel autoNextViewModelLIZ = C1670810tTI.LIZ(context);
                if (autoNextViewModelLIZ != null && autoNextViewModelLIZ.Zk1()) {
                    i2 = 1;
                }
                eventMapBuilderNewBuilder.appendParam("is_auto_slide_on", i2);
                eventMapBuilderNewBuilder.appendParam("no_action_cnt", this.r);
                if (c1683230tnK.LJIIL()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                eventMapBuilderNewBuilder.appendParam("is_small_window", str);
                eventMapBuilderNewBuilder.appendParam("small_window_enter_method", c1683230tnK.LJJ());
                eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(currentAweme2.getRequestId()));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("autoslide_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.autoplay.component.PadAutoNextComponent", "com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.autoplay.component.PadAutoNextComponent", "reportEvent", "()V", "0");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        QLiveData<Boolean> qLiveDataYk1;
        C1670810tTI c1670810tTI = AutoNextViewModel.e;
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        c1670810tTI.getClass();
        AutoNextViewModel autoNextViewModelLIZ = C1670810tTI.LIZ(fragmentActivityLJJLIIJ);
        if (autoNextViewModelLIZ != null) {
            qLiveDataYk1 = autoNextViewModelLIZ.Yk1();
        } else {
            qLiveDataYk1 = null;
        }
        this.D = qLiveDataYk1;
        if (qLiveDataYk1 != null) {
            qLiveDataYk1.observe(LJJLIIJ(), (Observer) this.z.getValue(), true);
        }
        DialogShowingManager dialogShowingManagerLJJZ = LJJZ();
        if (dialogShowingManagerLJJZ != null) {
            dialogShowingManagerLJJZ.addOnLongPressLayerShowingListener((C1670830tTK) this.y.getValue());
        }
        this.f9989t = FeedPinchService.INSTANCE.getPinchViewModel(LJJLIIJ(), getEventType());
    }
}
