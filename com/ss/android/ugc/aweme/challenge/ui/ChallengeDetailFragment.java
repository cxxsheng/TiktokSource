package com.ss.android.ugc.aweme.challenge.ui;

import X.AbstractC1330350kcA;
import X.AbstractC1330370kcC;
import X.AbstractC1330750kco;
import X.AbstractC1330810kcu;
import X.AbstractC785280UkV;
import X.C015M;
import X.C04DA;
import X.C05FI;
import X.C08SH;
import X.C0BDB;
import X.C0G0D;
import X.C1035790cx4;
import X.C10838045p;
import X.C1329530kaq;
import X.C1329960kbX;
import X.C1330020kbd;
import X.C1330030kbe;
import X.C1330160kbr;
import X.C1330330kc8;
import X.C1330450kcK;
import X.C1330500kcP;
import X.C1330610kca;
import X.C1330640kcd;
import X.C1330870kd0;
import X.C1330900kd3;
import X.C1330990kdC;
import X.C1331010kdE;
import X.C1332100kez;
import X.C1335550kkY;
import X.C1748690vUu;
import X.C21426618mT;
import X.C21595619Wt;
import X.C21629419e5;
import X.C2258008mF;
import X.C2263631Dc6;
import X.C282360AvH;
import X.C544300LGf;
import X.C752490TWy;
import X.InterfaceC1323930kRo;
import X.InterfaceC1329650kb2;
import X.InterfaceC1330280kc3;
import X.InterfaceC1330760kcp;
import X.InterfaceC1330780kcr;
import X.InterfaceC1330820kcv;
import X.InterfaceC1330880kd1;
import X.InterfaceC1331020kdF;
import X.InterfaceC1331770keS;
import X.InterfaceC926470a6k;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS165S0100000_28;
import Y.AObjectS54S0400000_28;
import Y.AObjectS83S0200000_28;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LiveData;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.analysis.Analysis;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.challenge.ChallengeDetailProvicer;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment;
import com.ss.android.ugc.aweme.challenge.ui.ChallengeSwipeRefreshLayout;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.challenge.ui.ab.ChallengeButtonLinkAb;
import com.ss.android.ugc.aweme.challenge.ui.header.ChallengeHeaderWidget;
import com.ss.android.ugc.aweme.challenge.ui.header.FormatHeaderWidget;
import com.ss.android.ugc.aweme.challenge.ui.header.LiveHeaderWidget;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.BackgroundImageWidget;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce.CommerceBackgroundImageWidget;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce.CommerceCoverManager;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce.CommerceLiveCoverWidget;
import com.ss.android.ugc.aweme.challenge.ui.title.AbsTitleBarWidget;
import com.ss.android.ugc.aweme.challenge.ui.title.TitleBarWithBoxWidget;
import com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils;
import com.ss.android.ugc.aweme.challenge.utils.ChallengeCoverPreloadHelper;
import com.ss.android.ugc.aweme.challenge.viewmodel.ChallengeDetailViewModel;
import com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.AdPreviewServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdPreviewService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.scrollablelayout.ScrollableLayout;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.ChallengeCoverRoomData;
import com.ss.android.ugc.aweme.discover.model.ChallengeExtraAttrStruct;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask;
import com.ss.android.ugc.aweme.discover.model.CommerceCoverLinkConfig;
import com.ss.android.ugc.aweme.discover.model.MediaSourceButtonStruct;
import com.ss.android.ugc.aweme.discover.model.RelatedMediaSourceStruct;
import com.ss.android.ugc.aweme.discover.model.ShowItemsStruct;
import com.ss.android.ugc.aweme.discover.model.SubChallenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.metrics.EnterTagDetailEvent;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.LocalHashtagConfig;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.ReshootConfig;
import com.ss.android.ugc.aweme.services.external.ui.StickerVideoConfig;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.MagicReportData;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.topic.util.ServiceDelegateUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.ChallengeViewPager;
import com.ss.android.ugc.aweme.views.PullDownProgressBar;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS960S0100000_23;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import kotlin.jvm.internal.ALambdaS97S0110000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class ChallengeDetailFragment extends BaseDetailFragment implements InterfaceC926470a6k {
    public static final /* synthetic */ int U = 0;
    public final Lazy A;
    public ChallengeDetailDouyinAwemeListProvider B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public WidgetManager F;
    public final Lazy G;
    public MagicReportData H;
    public final List<String> I;

    /* renamed from: J, reason: collision with root package name */
    public final List<String> f8857J;
    public ViewGroup K;
    public ViewGroup L;
    public CommerceCoverManager M;
    public View N;

    /* renamed from: O, reason: collision with root package name */
    public PullDownProgressBar f8858O;
    public DmtTextView P;
    public View Q;
    public View R;
    public boolean S;
    public boolean T;
    public LifecycleObserver d;
    public ChallengeHeaderWidget l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1331020kdF f8859m;
    public AbstractC1330810kcu n;
    public ChallengeDetailParam o;
    public C1330160kbr p;
    public String q;
    public ChallengeDetail r;
    public Challenge s;
    public String u;
    public boolean v;
    public boolean w;
    public String x;
    public C1330450kcK y;
    public C1332100kez z;
    public final List<InterfaceC1323930kRo> c = new ArrayList();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 41));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 42));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 43));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 40));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 37));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 39));

    /* renamed from: t, reason: collision with root package name */
    public int f8860t = -1;

    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment
    public final String getLabel() {
        return "challenge";
    }

    @Override // X.AbstractC1330750kco
    public final String getLabelName(int i) {
        return i != 0 ? i != 1 ? "" : "challenge_fresh" : "challenge";
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/challenge/ui/ChallengeDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ChallengeDetailFragment";
    }

    @Override // X.AbstractC1330750kco
    public final String getShootWayLabel() {
        return "challenge";
    }

    @Override // X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.AbstractC1330750kco
    public final boolean needMobStayTimeWhenPageSelected() {
        return false;
    }

    @Override // X.InterfaceC926470a6k
    public final Challenge PD() {
        return this.s;
    }

    public final List<InterfaceC1330760kcp> getContainerList() {
        List<InterfaceC1330760kcp> mFragments = this.mFragments;
        Intrinsics.checkNotNullExpressionValue(mFragments, "mFragments");
        return mFragments;
    }

    public final ChallengeSwipeRefreshLayout AV() {
        return (ChallengeSwipeRefreshLayout) this.f.getValue();
    }

    public final ChallengeDetailViewModel BV() {
        return (ChallengeDetailViewModel) this.A.getValue();
    }

    public final C1329530kaq FV() {
        return (C1329530kaq) this.E.getValue();
    }

    @Override // X.InterfaceC926470a6k
    public final List<Aweme> Gu() {
        return (List) BV().n.getValue();
    }

    @Override // X.InterfaceC926470a6k
    public final ChallengeDetailParam Tc() {
        ChallengeDetailParam challengeDetailParam = this.o;
        if (challengeDetailParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            return null;
        }
        return challengeDetailParam;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.analysis.AnalysisProvider
    public final Analysis getAnalysis() {
        Analysis analysis = new Analysis();
        analysis.setLabelName("challenge_detail");
        return analysis;
    }

    @Override // X.AbstractC1330750kco
    public final String getCurId() {
        String str = this.q;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChallengeId");
            return null;
        }
        return str;
    }

    public final DmtStatusView getMStatusView() {
        return (DmtStatusView) this.g.getValue();
    }

    @Override // X.AbstractC1330750kco
    public final int getResId() {
        if (SV()) {
            return R.layout.__res_0x7f0d062d;
        }
        return R.layout.__res_0x7f0d062c;
    }

    @Override // X.AbstractC1330750kco
    public final void initData() throws Resources.NotFoundException {
        super.initData();
        DmtTabLayout dmtTabLayout = this.mTabLayout;
        if (dmtTabLayout != null) {
            dmtTabLayout.setBackgroundResource(R.color.BGPrimary);
        }
    }

    @Override // X.AbstractC1330750kco, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ChallengeCoverPreloadHelper.LIZLLL = 0L;
        ChallengeCoverPreloadHelper.LIZJ.clear();
    }

    @Override // X.AbstractC1330750kco, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.v) {
            NV(true);
        }
    }

    public final boolean JV() {
        ChallengeExtraAttrStruct challengeExtraAttrStruct;
        Challenge challenge = this.s;
        if (challenge == null || (challengeExtraAttrStruct = challenge.extraAttrStruct) == null || !challengeExtraAttrStruct.isNearby()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC926470a6k
    public final String getRequestId() {
        AbstractC1330810kcu abstractC1330810kcu = this.n;
        if (abstractC1330810kcu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHotFragment");
            abstractC1330810kcu = null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(abstractC1330810kcu.getRequestId());
    }

    public final boolean HV() {
        ChallengeDetailParam challengeDetailParam = this.o;
        ChallengeDetailParam challengeDetailParam2 = null;
        if (challengeDetailParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam = null;
        }
        if (!C1330020kbd.LIZIZ(challengeDetailParam)) {
            ChallengeDetailParam challengeDetailParam3 = this.o;
            if (challengeDetailParam3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            } else {
                challengeDetailParam2 = challengeDetailParam3;
            }
            if (!Intrinsics.areEqual(challengeDetailParam2.getEnterFrom(), "vs_player_challenge")) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean IV() {
        if (C015M.LIZ()) {
            return false;
        }
        ChallengeDetailParam challengeDetailParam = this.o;
        ChallengeDetailParam challengeDetailParam2 = null;
        if (challengeDetailParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam = null;
        }
        if (!C1330020kbd.LJ(challengeDetailParam)) {
            ChallengeDetailParam challengeDetailParam3 = this.o;
            if (challengeDetailParam3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            } else {
                challengeDetailParam2 = challengeDetailParam3;
            }
            if (!Intrinsics.areEqual(challengeDetailParam2.getEnterFrom(), "live")) {
                return false;
            }
        }
        return true;
    }

    public final boolean SV() {
        ChallengeDetailParam challengeDetailParam = this.o;
        if (challengeDetailParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam = null;
        }
        if (C1330020kbd.LIZJ(challengeDetailParam)) {
            return true;
        }
        if (challengeDetailParam != null && !CommerceChallengeServiceImpl.LJJ().LJIIJ(challengeDetailParam.getCid())) {
            return SettingsManager.getInstance().getBooleanValue("challenge_use_coordinateLayout", false);
        }
        return false;
    }

    public final String getShootWay() {
        ChallengeExtraAttrStruct challengeExtraAttrStruct;
        if (JV()) {
            return "nearby_challenge";
        }
        if (IV()) {
            return "live_challenge";
        }
        if (HV()) {
            return "vs_player_challenge";
        }
        Challenge challenge = this.s;
        if (challenge != null && (challengeExtraAttrStruct = challenge.extraAttrStruct) != null && challengeExtraAttrStruct.isImages()) {
            return "mutli_photo_challenge";
        }
        return "challenge";
    }

    @Override // X.AbstractC1330750kco, X.InterfaceC1323930kRo
    public final boolean onScrollEnd() {
        Iterator<InterfaceC1323930kRo> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onScrollEnd();
        }
        ChallengeHeaderWidget challengeHeaderWidget = this.l;
        if (challengeHeaderWidget != null) {
            Iterator it2 = ((ArrayList) challengeHeaderWidget.LJIJI().l).iterator();
            while (it2.hasNext()) {
                ((InterfaceC1329650kb2) it2.next()).onScrollEnd();
            }
        }
        return super.onScrollEnd();
    }

    public final String getEnterFrom() {
        String enterFrom;
        if (!IV() && !JV()) {
            if (HV()) {
                return "vs_player_challenge";
            }
            Challenge challenge = this.s;
            if (challenge != null && challenge.isCommerce()) {
                ChallengeDetailParam challengeDetailParam = this.o;
                if (challengeDetailParam == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
                    challengeDetailParam = null;
                }
                if (challengeDetailParam.isHashTag()) {
                    return "tag_detail_hashtag_click";
                }
                if (C1748690vUu.LIZ(Tc().getEnterFrom()) && (enterFrom = Tc().getEnterFrom()) != null) {
                    return enterFrom;
                }
                return "tag_detail_others";
            }
            return "challenge";
        }
        return "live_challenge";
    }

    @Override // X.AbstractC1330750kco
    public final FragmentPagerAdapter getFragmentPagerAdapter() {
        this.mFragments = new ArrayList();
        this.mFragmentList = new ArrayList();
        this.mFragmentTypes = new ArrayList();
        FragmentManager childFragmentManager = getChildFragmentManager();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AbstractC1330750kco.FRAGMENT_TAG);
        sb.append('0');
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(StringBuilderCache.release(sb));
        boolean z = fragmentFindFragmentByTag instanceof AbstractC1330810kcu;
        Fragment fragment = fragmentFindFragmentByTag;
        if (!z) {
            C1330450kcK c1330450kcKZV = zV();
            this.y = c1330450kcKZV;
            fragment = c1330450kcKZV;
        }
        AbstractC1330810kcu abstractC1330810kcu = (AbstractC1330810kcu) fragment;
        this.n = abstractC1330810kcu;
        List<InterfaceC1330760kcp> list = this.mFragments;
        AbstractC1330810kcu abstractC1330810kcu2 = null;
        if (abstractC1330810kcu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHotFragment");
            abstractC1330810kcu = null;
        }
        list.add(abstractC1330810kcu);
        List<AmeBaseFragment> list2 = this.mFragmentList;
        AbstractC1330810kcu abstractC1330810kcu3 = this.n;
        if (abstractC1330810kcu3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHotFragment");
            abstractC1330810kcu3 = null;
        }
        list2.add(abstractC1330810kcu3);
        List<Integer> list3 = this.mFragmentTypes;
        AbstractC1330810kcu abstractC1330810kcu4 = this.n;
        if (abstractC1330810kcu4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHotFragment");
        } else {
            abstractC1330810kcu2 = abstractC1330810kcu4;
        }
        abstractC1330810kcu2.getClass();
        list3.add(2);
        return new C1330640kcd(getChildFragmentManager(), this.mFragmentList, this.mFragmentTypes);
    }

    @Override // X.AbstractC1330750kco
    public final void mobStayTime() {
        if (this.mStartTime != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.mStartTime;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "challenge");
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment", "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment", "mobStayTime", "()V", "0");
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", "challenge");
            eventMapBuilderNewBuilder2.appendParam("previous_page", Tc().getEnterFrom());
            eventMapBuilderNewBuilder2.appendParam("function_modules", MiPushMessage.KEY_TOPIC);
            eventMapBuilderNewBuilder2.appendParam("enter_method", Tc().getStructureEnterMethod());
            eventMapBuilderNewBuilder2.appendParam("duration", jCurrentTimeMillis);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("structure_stay_time", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment", "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment", "mobStayTime", "()V", "0");
            this.mStartTime = -1L;
        }
    }

    public ChallengeDetailFragment() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.u = string;
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 44));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 38));
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(145));
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(75));
        this.G = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(74));
        this.I = CollectionsKt__CollectionsKt.mutableListOf("general", "new", "hot", "similar");
        this.f8857J = CollectionsKt__CollectionsKt.mutableListOf("general", "new");
        this.T = true;
    }

    @Override // X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        View view;
        ViewGroup viewGroup;
        View view2 = getView();
        Intrinsics.checkNotNull(view2);
        Intrinsics.checkNotNullParameter(view2, "view");
        Context context = view2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1035790cx4.LIZ(context).a = null;
        C0BDB.LIZIZ.LIZ.remove(view2);
        ((ArrayList) ((AbstractC1330350kcA) this.G.getValue()).LIZ).clear();
        FV().onDestroy();
        C1330160kbr c1330160kbr = this.p;
        if (c1330160kbr != null) {
            EventBusWrapper.unregister(c1330160kbr);
        }
        Object value = ServiceDelegateUtils.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ICommerceNationalTaskService iCommerceNationalTaskService = (ICommerceNationalTaskService) value;
        iCommerceNationalTaskService.LJIILIIL(this.d);
        iCommerceNationalTaskService.LJIIJJI(null);
        iCommerceNationalTaskService.setPageType(null, null);
        LifecycleObserver lifecycleObserver = this.d;
        if (lifecycleObserver != null) {
            getLifecycle().removeObserver(lifecycleObserver);
            this.d = null;
        }
        ChallengeDetail challengeDetail = this.r;
        if (challengeDetail != null && Intrinsics.areEqual(challengeDetail.isPreview(), Boolean.TRUE) && (view = getView()) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wa0)) != null) {
            AdPreviewServiceImpl.LIZJ().LIZ(viewGroup);
        }
        super.onDestroyView();
    }

    public final C1330450kcK zV() {
        String str;
        String hashTagName;
        boolean z;
        ChallengeDetailParam challengeDetailParam = this.o;
        ChallengeDetailDouyinAwemeListProvider challengeDetailDouyinAwemeListProvider = null;
        if (challengeDetailParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam = null;
        }
        this.B = new ChallengeDetailDouyinAwemeListProvider(challengeDetailParam);
        DetailAwemeListConfig detailAwemeListConfig = new DetailAwemeListConfig();
        ChallengeDetailParam challengeDetailParam2 = this.o;
        if (challengeDetailParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam2 = null;
        }
        detailAwemeListConfig.isInDialog = C1330020kbd.LIZJ(challengeDetailParam2);
        if (IV()) {
            str = "live_challenge";
        } else {
            str = "challenge";
        }
        String id = this.q;
        if (id == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChallengeId");
            id = null;
        }
        ChallengeDetailParam challengeDetailParam3 = this.o;
        if (challengeDetailParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam3 = null;
        }
        boolean zIsHashTag = challengeDetailParam3.isHashTag();
        ChallengeDetailParam challengeDetailParam4 = this.o;
        if (challengeDetailParam4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam4 = null;
        }
        String str2 = "";
        if (!challengeDetailParam4.isHashTag()) {
            hashTagName = "";
        } else {
            hashTagName = this.q;
            if (hashTagName == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChallengeId");
                hashTagName = null;
            }
        }
        ChallengeDetailParam challengeDetailParam5 = this.o;
        if (challengeDetailParam5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam5 = null;
        }
        String enterFrom = challengeDetailParam5.getEnterFrom();
        String str3 = this.x;
        ChallengeDetailParam challengeDetailParam6 = this.o;
        if (challengeDetailParam6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam6 = null;
        }
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(hashTagName, "hashTagName");
        Intrinsics.checkNotNullParameter(challengeDetailParam6, "challengeDetailParam");
        final C1330450kcK c1330450kcK = new C1330450kcK();
        Bundle bundle = new Bundle();
        bundle.putSerializable("detail_config", detailAwemeListConfig);
        bundle.putInt("detail_aweme_list_type", 2);
        bundle.putString("event_label", str);
        bundle.putString("detail_id", id);
        bundle.putSerializable("challenge_detail_param", challengeDetailParam6);
        bundle.putBoolean("extra_challenge_is_hashtag", zIsHashTag);
        bundle.putString("extra_challenge_hashtag_name", hashTagName);
        if (enterFrom == null) {
            enterFrom = "";
        }
        bundle.putString("detail_aweme_from", enterFrom);
        if (str3 != null) {
            str2 = str3;
        }
        bundle.putString("process_id", str2);
        c1330450kcK.setArguments(bundle);
        c1330450kcK.v = new InterfaceC1331770keS() { // from class: X.0kcb
            @Override // X.InterfaceC1331770keS
            public final /* synthetic */ void onFirstLoadCount(int i) {
            }

            @Override // X.InterfaceC1331770keS
            public final void onLoadResult(boolean z2, int i) {
                final C883730Yeu c883730Yeu;
                ChallengeSwipeRefreshLayout challengeSwipeRefreshLayoutAV;
                ChallengeSwipeRefreshLayout challengeSwipeRefreshLayoutAV2;
                String requestId;
                T model;
                if (z2) {
                    ChallengeDetailParam challengeDetailParam7 = this.a.o;
                    ChallengeDetailParam challengeDetailParam8 = null;
                    if (challengeDetailParam7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
                        challengeDetailParam7 = null;
                    }
                    if (!TextUtils.isEmpty(challengeDetailParam7.getFromToken())) {
                        EnterTagDetailEvent enterTagDetailEvent = new EnterTagDetailEvent();
                        String str4 = this.a.q;
                        if (str4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mChallengeId");
                            str4 = null;
                        }
                        enterTagDetailEvent.LJJL = str4;
                        DetailAwemeListFragment detailAwemeListFragment = c1330450kcK;
                        detailAwemeListFragment.getClass();
                        try {
                            model = detailAwemeListFragment.g.getModel();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.det10", "greidstr2", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        if (model instanceof InterfaceC1331780keT) {
                            requestId = ((InterfaceC1331780keT) model).getRequestId();
                        } else {
                            requestId = "";
                        }
                        enterTagDetailEvent.LJJJJZ(requestId);
                        ChallengeDetailParam challengeDetailParam9 = this.a.o;
                        if (challengeDetailParam9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
                        } else {
                            challengeDetailParam8 = challengeDetailParam9;
                        }
                        String fromToken = challengeDetailParam8.getFromToken();
                        Intrinsics.checkNotNull(fromToken);
                        enterTagDetailEvent.LIZJ = fromToken;
                        enterTagDetailEvent.appendExtraParams(C752490TWy.LIZIZ(this.a.H));
                        enterTagDetailEvent.post();
                    }
                }
                if (!z2 && (challengeSwipeRefreshLayoutAV = this.a.AV()) != null && challengeSwipeRefreshLayoutAV.c && (challengeSwipeRefreshLayoutAV2 = this.a.AV()) != null) {
                    challengeSwipeRefreshLayoutAV2.setRefreshing(false);
                }
                DetailAwemeListFragment detailAwemeListFragment2 = c1330450kcK;
                if (detailAwemeListFragment2 instanceof C1330450kcK) {
                    C1330450kcK c1330450kcK2 = (C1330450kcK) detailAwemeListFragment2;
                    if (c1330450kcK2.isViewValid() && (c883730Yeu = c1330450kcK2.P) != null) {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "ChallengeGridScrollStateManager_dispatchPlayTargetChangedEventInDelay");
                        transmitHandler.postDelayed(new Runnable() { // from class: X.0a6j
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c883730Yeu.LIZIZ();
                            }
                        }, 1000L);
                    }
                }
                if (i != 0) {
                    if (i == 1) {
                        int screenHeight = UIUtils.getScreenHeight(this.a.getContext()) - this.a.mViewPager.getTop();
                        if (screenHeight >= C08SH.LIZ(224)) {
                            ScrollableLayout scrollableLayout = this.a.mScrollableLayout;
                            if (scrollableLayout != null) {
                                scrollableLayout.setMaxScrollHeight(0);
                            }
                            c1330450kcK.JV(screenHeight);
                            return;
                        }
                        ChallengeDetailFragment challengeDetailFragment = this.a;
                        challengeDetailFragment.T = false;
                        ScrollableLayout scrollableLayout2 = challengeDetailFragment.mScrollableLayout;
                        if (scrollableLayout2 != null) {
                            scrollableLayout2.setMaxScrollHeight(C08SH.LIZ(224) - screenHeight);
                        }
                        c1330450kcK.JV(C08SH.LIZ(224));
                        return;
                    }
                    return;
                }
                this.a.T = true;
            }
        };
        if (this.mCurPos == 0) {
            z = true;
        } else {
            z = false;
        }
        c1330450kcK.D = z;
        c1330450kcK.E = true;
        ChallengeDetailDouyinAwemeListProvider challengeDetailDouyinAwemeListProvider2 = this.B;
        if (challengeDetailDouyinAwemeListProvider2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("challengeDetailAwemeListProvider");
        } else {
            challengeDetailDouyinAwemeListProvider = challengeDetailDouyinAwemeListProvider2;
        }
        c1330450kcK.M = challengeDetailDouyinAwemeListProvider;
        return c1330450kcK;
    }

    public final void wV() throws Resources.NotFoundException {
        ViewGroup.LayoutParams layoutParams;
        C1330640kcd c1330640kcd;
        InterfaceC1330880kd1 interfaceC1330880kd1;
        String str;
        int iHashCode;
        ChallengeViewPager challengeViewPager;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (C1330020kbd.LIZ(this.s, Tc())) {
            ChallengeSwipeRefreshLayout challengeSwipeRefreshLayoutAV = AV();
            if (challengeSwipeRefreshLayoutAV != null) {
                challengeSwipeRefreshLayoutAV.setEnabled(false);
            }
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rz3)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            C282360AvH.LIZ(BV().p).observe(this, new AObjectS165S0100000_28(this, 12));
            if (C1330030kbe.LIZ(this.s, Tc()) != 0) {
                this.mTabLayout.setTabPaddingStart(0);
                this.mTabLayout.setTabPaddingEnd(0);
                this.mTabLayout.LJIJJ(0, 0);
                DmtTabLayout dmtTabLayout = this.mTabLayout;
                if (dmtTabLayout != null) {
                    dmtTabLayout.setVisibility(0);
                }
                DmtTabLayout dmtTabLayout2 = this.mTabLayout;
                if (dmtTabLayout2 != null) {
                    layoutParams = dmtTabLayout2.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = -1;
                    }
                } else {
                    layoutParams = null;
                }
                DmtTabLayout dmtTabLayout3 = this.mTabLayout;
                if (dmtTabLayout3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTabLayout3, layoutParams);
                }
                ViewPager viewPager = this.mViewPager;
                if ((viewPager instanceof ChallengeViewPager) && (challengeViewPager = (ChallengeViewPager) viewPager) != null) {
                    challengeViewPager.setPagingEnable(true);
                }
                int i = 3;
                this.mViewPager.setOffscreenPageLimit(3);
                InterfaceC1330760kcp interfaceC1330760kcp = getContainerList().get(0);
                PagerAdapter adapter = this.mViewPager.getAdapter();
                if (adapter instanceof C1330640kcd) {
                    c1330640kcd = (C1330640kcd) adapter;
                } else {
                    c1330640kcd = null;
                }
                int i2 = 2;
                if (c1330640kcd != null) {
                    Integer num = c1330640kcd.b.get(0);
                    Object obj = c1330640kcd.a.get(0);
                    List<InterfaceC1330760kcp> containerList = getContainerList();
                    containerList.clear();
                    containerList.add(interfaceC1330760kcp);
                    List<T> list = c1330640kcd.a;
                    list.clear();
                    list.add(obj);
                    List<Integer> list2 = c1330640kcd.b;
                    list2.clear();
                    list2.add(num);
                    List<AmeBaseFragment> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(C1330900kd3.LIZ(this.I.get(1), this.s, Tc(), this.mViewPager, new ALambdaS965S0100000_28(this, 4)));
                    if (C1330030kbe.LIZ(this.s, Tc()) == C1330030kbe.LIZIZ) {
                        listMutableListOf.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new AmeBaseFragment[]{C1330900kd3.LIZ(this.I.get(2), this.s, Tc(), this.mViewPager, new ALambdaS965S0100000_28(this, 2)), C1330900kd3.LIZ(this.I.get(3), this.s, Tc(), this.mViewPager, new ALambdaS965S0100000_28(this, 3))}));
                    }
                    for (AmeBaseFragment ameBaseFragment : listMutableListOf) {
                        if ((ameBaseFragment instanceof InterfaceC1330760kcp) && ameBaseFragment != null) {
                            getContainerList().add(ameBaseFragment);
                        }
                        c1330640kcd.a.add(ameBaseFragment);
                        List<Integer> list3 = c1330640kcd.b;
                        if (ameBaseFragment != null) {
                            iHashCode = ameBaseFragment.hashCode();
                        } else {
                            iHashCode = 0;
                        }
                        list3.add(Integer.valueOf(iHashCode));
                        c1330640kcd.notifyDataSetChanged();
                    }
                }
                ActivityResultCaller activityResultCaller = this.n;
                if (activityResultCaller == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHotFragment");
                    activityResultCaller = null;
                }
                if ((activityResultCaller instanceof InterfaceC1330880kd1) && (interfaceC1330880kd1 = (InterfaceC1330880kd1) activityResultCaller) != null) {
                    if (C1330030kbe.LIZ(this.s, Tc()) == C1330030kbe.LIZIZ) {
                        str = "综合";
                    } else {
                        str = "热门";
                    }
                    interfaceC1330880kd1.setTitle(str);
                }
                if (C1330020kbd.LIZ(this.s, Tc()) && ABManager.getInstance().getIntValue(true, "challenge_aweme_list_layout", 31744, 0) == 1) {
                    i = 4;
                } else {
                    i2 = 3;
                }
                BV().B.setValue(new Pair<>(Integer.valueOf(i), Integer.valueOf(i2)));
                PagerAdapter adapter2 = this.mViewPager.getAdapter();
                if (adapter2 != null) {
                    adapter2.notifyDataSetChanged();
                }
            }
            BV().u = true;
            if (C1330020kbd.LIZ(this.s, Tc()) && ABManager.getInstance().getBooleanValue(true, "challenge_expose_title", 31744, false)) {
                BV().v = true;
            }
            BV().A.setValue(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC926470a6k
    public final void P4(C1329960kbX listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.c).add(listener);
    }

    @Subscribe
    public final void onCloseChallengeEvent(C1331010kdE event) {
        Intrinsics.checkNotNullParameter(event, "event");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment
    public final void onPreVideoRecord(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtra("creation_id", this.u);
    }

    public final String RV(String str) {
        CommerceChallengeUtils.Companion companion = CommerceChallengeUtils.LIZ;
        int activityVideoType = BV().b.getActivityVideoType();
        String activityExtraJsonStr = BV().b.getActivityExtraJsonStr();
        companion.getClass();
        return CommerceChallengeUtils.Companion.LJIIIZ(activityVideoType, activityExtraJsonStr, str);
    }

    @Override // X.InterfaceC926470a6k
    public final void YT(Room room) {
        ChallengeHostDialogFragment challengeHostDialogFragment;
        Intrinsics.checkNotNullParameter(room, "room");
        Fragment parentFragment = getParentFragment();
        if ((parentFragment instanceof ChallengeHostDialogFragment) && (challengeHostDialogFragment = (ChallengeHostDialogFragment) parentFragment) != null) {
            challengeHostDialogFragment.toLive(room);
            challengeHostDialogFragment.dismissAllowingStateLoss();
        }
    }

    @Subscribe
    public final void onAntiCrawlerEvent(C2263631Dc6 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/aweme/v1/challenge/detail/?", false, 2, (Object) null)) {
            EventBusWrapper.cancelEventDelivery(event);
            NV(true);
        }
    }

    public final void PV(Function2<? super Integer, ? super String, Unit> function2) {
        int activityVideoType;
        String activityExtraJsonStr;
        Challenge challenge = this.s;
        if (challenge != null && challenge.isCommerce() && (activityVideoType = BV().b.getActivityVideoType()) > 0 && (activityExtraJsonStr = BV().b.getActivityExtraJsonStr()) != null && activityExtraJsonStr.length() != 0) {
            function2.invoke(Integer.valueOf(activityVideoType), activityExtraJsonStr);
        }
    }

    @Override // X.AbstractC1330750kco
    public final InterfaceC1330820kcv createAnimator(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        ChallengeDetailParam challengeDetailParam = this.o;
        if (challengeDetailParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam = null;
        }
        if (C1330020kbd.LIZJ(challengeDetailParam)) {
            return null;
        }
        return ((InterfaceC1330780kcr) this.C.getValue()).LIZJ(viewGroup);
    }

    public final void NV(boolean z) {
        if (C1330500kcP.LIZIZ == 0) {
            C1330500kcP.LIZIZ = SystemClock.elapsedRealtime();
        }
        ChallengeDetailViewModel challengeDetailViewModelBV = BV();
        ChallengeDetailParam challengeDetailParam = this.o;
        if (challengeDetailParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam = null;
        }
        String cid = challengeDetailParam.getCid();
        ChallengeDetailParam challengeDetailParam2 = this.o;
        if (challengeDetailParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam2 = null;
        }
        int clickReason = challengeDetailParam2.getClickReason();
        ChallengeDetailParam challengeDetailParam3 = this.o;
        if (challengeDetailParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam3 = null;
        }
        boolean zIsHashTag = challengeDetailParam3.isHashTag();
        ChallengeDetailParam challengeDetailParam4 = this.o;
        if (challengeDetailParam4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam4 = null;
        }
        challengeDetailViewModelBV.Zk1(clickReason, cid, challengeDetailParam4.getPreviewId(), zIsHashTag);
        List<InterfaceC1330760kcp> list = this.mFragments;
        if (z) {
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1330760kcp) it.next()).refresh();
                }
            }
            if (z) {
                BV().al1();
            }
        }
    }

    @Subscribe
    public final void onGetPopUpSchemaEvent(C1330870kd0 openChallengeShareEvent) {
        String cid;
        CommerceChallengeTask commerceChallengeTask;
        Intrinsics.checkNotNullParameter(openChallengeShareEvent, "openChallengeShareEvent");
        JSONObject jSONObject = openChallengeShareEvent.LIZ;
        String strOptString = jSONObject.optString("task_id");
        String strOptString2 = jSONObject.optString("challenge_id");
        Challenge challenge = this.s;
        String id = null;
        if (challenge != null) {
            cid = challenge.getCid();
        } else {
            cid = null;
        }
        if (!Intrinsics.areEqual(strOptString2, cid)) {
            Challenge challenge2 = this.s;
            if (challenge2 != null && (commerceChallengeTask = challenge2.getCommerceChallengeTask()) != null) {
                id = commerceChallengeTask.getId();
            }
            if (!Intrinsics.areEqual(strOptString, id)) {
                return;
            }
        }
        BV().D.setValue(Boolean.TRUE);
    }

    @Subscribe
    public final void onMusicCollectEvent(C1335550kkY event) {
        MusicModel musicModel;
        Music music;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isViewValid() || (musicModel = event.LIZIZ) == null || (music = musicModel.getMusic()) == null) {
            return;
        }
        int i = event.LIZ;
        music.setCollectStatus(i);
        Challenge challenge = this.s;
        if (challenge != null) {
            Intrinsics.checkNotNull(challenge);
            if (challenge.getConnectMusics() != null) {
                Challenge challenge2 = this.s;
                Intrinsics.checkNotNull(challenge2);
                List<Music> connectMusics = challenge2.getConnectMusics();
                Object obj = null;
                if (connectMusics != null) {
                    Iterator<T> it = connectMusics.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((Music) next).getMid(), music.getMid())) {
                            obj = next;
                            break;
                        }
                    }
                    Music music2 = (Music) obj;
                    if (music2 != null) {
                        music2.setCollectStatus(i);
                    }
                }
            }
        }
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) throws Resources.NotFoundException {
        String str;
        Aweme awemeById;
        List<Challenge> challengeList;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 2 && isViewValid() && this.s != null) {
            Object obj = event.LIZIZ;
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str) && (awemeById = AwemeService.LJIJI().getAwemeById(str)) != null && (challengeList = awemeById.getChallengeList()) != null) {
                Iterator<T> it = challengeList.iterator();
                while (it.hasNext()) {
                    String cid = ((Challenge) it.next()).getCid();
                    Challenge challenge = this.s;
                    Intrinsics.checkNotNull(challenge);
                    if (StringUtils.equal(cid, challenge.getCid())) {
                        Challenge challenge2 = this.s;
                        Intrinsics.checkNotNull(challenge2);
                        if (challenge2.getUserCount() > 0) {
                            Challenge challenge3 = this.s;
                            Intrinsics.checkNotNull(challenge3);
                            Intrinsics.checkNotNull(this.s);
                            challenge3.setUserCount(r0.getUserCount() - 1);
                            ChallengeDetail challengeDetail = this.r;
                            if (challengeDetail != null) {
                                KV(challengeDetail);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // X.AbstractC1330750kco
    public final void initArguments(Bundle bundle) {
        Serializable serializable;
        ChallengeDetailParam challengeDetailParam;
        String str = null;
        if (bundle != null) {
            serializable = bundle.getSerializable("challenge_detail_param");
        } else {
            serializable = null;
        }
        if (serializable instanceof ChallengeDetailParam) {
            challengeDetailParam = (ChallengeDetailParam) serializable;
        } else {
            challengeDetailParam = new ChallengeDetailParam("", "", "", "", false, 0, 0, "", 0, false, false, false, null, "", null, -1L, null, -1, "", "", "", "", null, null, false, null, null, false, null, null);
        }
        this.o = challengeDetailParam;
        if (challengeDetailParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam = null;
        }
        String cid = challengeDetailParam.getCid();
        String str2 = "";
        if (cid == null) {
            cid = "";
        }
        this.q = cid;
        ChallengeDetailParam challengeDetailParam2 = this.o;
        if (challengeDetailParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam2 = null;
        }
        this.f8860t = challengeDetailParam2.getShowTabIndex();
        ChallengeDetailParam challengeDetailParam3 = this.o;
        if (challengeDetailParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam3 = null;
        }
        String processId = challengeDetailParam3.getProcessId();
        if (processId == null) {
            processId = "";
        }
        this.x = processId;
        ChallengeDetailParam challengeDetailParam4 = this.o;
        if (challengeDetailParam4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam4 = null;
        }
        this.w = challengeDetailParam4.isFromHashtagSticker();
        ChallengeDetailParam challengeDetailParam5 = this.o;
        if (challengeDetailParam5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam5 = null;
        }
        if (C1330020kbd.LIZJ(challengeDetailParam5)) {
            ChallengeDetailViewModel challengeDetailViewModelBV = BV();
            ChallengeDetailParam value = this.o;
            if (value == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
                value = null;
            }
            challengeDetailViewModelBV.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            challengeDetailViewModelBV.b = value;
            String cid2 = value.getCid();
            if (cid2 == null) {
                cid2 = "";
            }
            challengeDetailViewModelBV.r = cid2;
            String awemeId = value.getAwemeId();
            if (awemeId != null) {
                str2 = awemeId;
            }
            challengeDetailViewModelBV.s = str2;
            challengeDetailViewModelBV.f8886t = value.isHashTag();
            NV(false);
            BV().al1();
        }
        ChallengeDetailParam challengeDetailParam6 = this.o;
        if (challengeDetailParam6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam6 = null;
        }
        this.H = challengeDetailParam6.getMagicReportData();
        Object value2 = ServiceDelegateUtils.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ICommerceNationalTaskService iCommerceNationalTaskService = (ICommerceNationalTaskService) value2;
        String str3 = this.q;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChallengeId");
            str3 = null;
        }
        iCommerceNationalTaskService.LJIIJJI(new Pair<>(MiPushMessage.KEY_TOPIC, str3));
        String str4 = this.q;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChallengeId");
            str4 = null;
        }
        iCommerceNationalTaskService.setPageType(1, str4);
        ChallengeDetailParam challengeDetailParam7 = this.o;
        if (challengeDetailParam7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam7 = null;
        }
        if (iCommerceNationalTaskService.LJIILLIIL(challengeDetailParam7.getEnterFrom())) {
            String str5 = this.q;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChallengeId");
            } else {
                str = str5;
            }
            C21595619Wt c21595619WtLJIIIIZZ = iCommerceNationalTaskService.LJIIIIZZ(MiPushMessage.KEY_TOPIC, str);
            this.d = c21595619WtLJIIIIZZ;
            if (c21595619WtLJIIIIZZ != null) {
                getLifecycle().addObserver(c21595619WtLJIIIIZZ);
            }
            iCommerceNationalTaskService.LJJ();
        }
    }

    @Override // X.InterfaceC926470a6k
    public final void uM(boolean z) {
        boolean z2;
        String str;
        Intent intent;
        Music music;
        String cid;
        String challengeName;
        String mid;
        String stickerId;
        String mvId;
        List<Music> connectMusics;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.u = string;
        ChallengeDetailParam challengeDetailParam = this.o;
        if (challengeDetailParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam = null;
        }
        TextUtils.equals(challengeDetailParam.getEnterFrom(), "from_message");
        Challenge challenge = this.s;
        if (challenge != null && challenge.isCommerce()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (challenge != null && (connectMusics = challenge.getConnectMusics()) != null) {
                music = (Music) CollectionsKt___CollectionsKt.firstOrNull((List) connectMusics);
            } else {
                music = null;
            }
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("shoot_way", "challenge");
            String str2 = "";
            if (challenge == null || (cid = challenge.getCid()) == null) {
                cid = "";
            }
            eventJsonBuilderNewBuilder.addValuePair("challenge_id", cid);
            if (challenge == null || (challengeName = challenge.getChallengeName()) == null) {
                challengeName = "";
            }
            eventJsonBuilderNewBuilder.addValuePair("challenge_name", challengeName);
            if (music == null || (mid = music.getMid()) == null) {
                mid = "";
            }
            eventJsonBuilderNewBuilder.addValuePair("music_id_to_bind", mid);
            if (challenge == null || (stickerId = challenge.getStickerId()) == null) {
                stickerId = "";
            }
            eventJsonBuilderNewBuilder.addValuePair("sticker_id_to_bind", stickerId);
            if (challenge != null && (mvId = challenge.getMvId()) != null) {
                str2 = mvId;
            }
            eventJsonBuilderNewBuilder.addValuePair("mv_id_to_bind", str2);
            TerminalMonitor.monitorStatusRate("shoot_monitor", 0, eventJsonBuilderNewBuilder.build());
        }
        ChallengeDetailParam challengeDetailParam2 = this.o;
        if (challengeDetailParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam2 = null;
        }
        boolean zEquals = TextUtils.equals("general_search", challengeDetailParam2.getEnterFrom());
        ChallengeDetailParam challengeDetailParam3 = this.o;
        if (challengeDetailParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam3 = null;
        }
        String enterFrom = "search_result";
        boolean zEquals2 = TextUtils.equals("search_result", challengeDetailParam3.getEnterFrom());
        ChallengeDetailParam challengeDetailParam4 = this.o;
        if (challengeDetailParam4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam4 = null;
        }
        boolean zEquals3 = TextUtils.equals("search_for_you_list", challengeDetailParam4.getEnterFrom());
        if (zEquals || zEquals2 || zEquals3) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("creation_id", this.u);
            eventMapBuilderNewBuilder.appendParam("shoot_way", "challenge");
            String str3 = this.q;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChallengeId");
                str3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("tag_id", str3);
            if (zEquals) {
                str = "general";
            } else {
                str = "tag";
            }
            eventMapBuilderNewBuilder.appendParam("search_type", str);
            if (!zEquals) {
                ChallengeDetailParam challengeDetailParam5 = this.o;
                if (challengeDetailParam5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
                    challengeDetailParam5 = null;
                }
                enterFrom = challengeDetailParam5.getEnterFrom();
            }
            eventMapBuilderNewBuilder.appendParam("previous_page", enterFrom);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_shoot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment", "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment", "sendStartRecordEvent", "()V", "0");
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && intent.getBooleanExtra("from_notification", false)) {
            String stringExtra = intent.getStringExtra("rule_id");
            if (!TextUtils.isEmpty(stringExtra)) {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                String str4 = this.q;
                if (str4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mChallengeId");
                    str4 = null;
                }
                eventMapBuilderNewBuilder2.appendParam("tag_id", str4);
                eventMapBuilderNewBuilder2.appendParam("route", ProfileManager.VERSION);
                ChallengeDetailParam challengeDetailParam6 = this.o;
                if (challengeDetailParam6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
                    challengeDetailParam6 = null;
                }
                eventMapBuilderNewBuilder2.appendParam("group_id", challengeDetailParam6.getAwemeId());
                eventMapBuilderNewBuilder2.appendParam("rule_id", stringExtra);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("shoot_from_push", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment", "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment", "sendStartRecordEvent", "()V", "0");
            }
        }
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && !activity2.isFinishing()) {
            asyncServiceAsyncSpi.withDialog(activity2);
        }
        asyncServiceAsyncSpi.execute(new ALambdaS97S0110000_28(this, z, 0));
    }

    public final void KV(ChallengeDetail challengeDetail) throws Resources.NotFoundException {
        boolean zIsNearby;
        boolean zBooleanValue;
        Challenge challenge;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        String modColor;
        String cid;
        String cid2;
        String challengeName;
        String uid;
        int i;
        String challengeName2;
        int i2;
        ChallengeExtraAttrStruct challengeExtraAttrStruct;
        String aid;
        String compassId;
        MediaSourceButtonStruct button;
        User author;
        String cid3;
        String challengeName3;
        Challenge challenge2;
        Challenge challenge3;
        List<SubChallenge> subChallenges;
        List<ShowItemsStruct> list;
        ChallengeDetailActivity challengeDetailActivity;
        View view;
        ViewGroup viewGroup;
        String string;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        Resources resources;
        Boolean boolIsPreview;
        ChallengeSwipeRefreshLayout challengeSwipeRefreshLayoutAV = AV();
        if (challengeSwipeRefreshLayoutAV != null) {
            challengeSwipeRefreshLayoutAV.setRefreshing(false);
        }
        Challenge challengeSafe = challengeDetail.getChallengeSafe();
        this.r = challengeDetail;
        this.s = challengeSafe;
        ChallengeDetailDouyinAwemeListProvider challengeDetailDouyinAwemeListProvider = this.B;
        if (challengeDetailDouyinAwemeListProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("challengeDetailAwemeListProvider");
            challengeDetailDouyinAwemeListProvider = null;
        }
        String challengeName4 = challengeSafe.getChallengeName();
        String str = "";
        if (challengeName4 == null) {
            challengeName4 = "";
        }
        challengeDetailDouyinAwemeListProvider.setChallengeName(challengeName4);
        ChallengeDetailDouyinAwemeListProvider challengeDetailDouyinAwemeListProvider2 = this.B;
        if (challengeDetailDouyinAwemeListProvider2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("challengeDetailAwemeListProvider");
            challengeDetailDouyinAwemeListProvider2 = null;
        }
        ChallengeExtraAttrStruct challengeExtraAttrStruct2 = challengeSafe.extraAttrStruct;
        if (challengeExtraAttrStruct2 != null) {
            zIsNearby = challengeExtraAttrStruct2.isNearby();
        } else {
            zIsNearby = false;
        }
        challengeDetailDouyinAwemeListProvider2.setChallengeIsNearby(zIsNearby);
        String str2 = this.q;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChallengeId");
            str2 = null;
        }
        boolean z = !TextUtils.equals(str2, challengeSafe.getCid());
        if (z) {
            String cid4 = challengeSafe.getCid();
            if (cid4 == null) {
                cid4 = "";
            }
            this.q = cid4;
            ChallengeDetailParam challengeDetailParam = this.o;
            if (challengeDetailParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
                challengeDetailParam = null;
            }
            challengeDetailParam.setHashTag(false);
            ChallengeDetailParam challengeDetailParam2 = this.o;
            if (challengeDetailParam2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
                challengeDetailParam2 = null;
            }
            String str3 = this.q;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChallengeId");
                str3 = null;
            }
            challengeDetailParam2.setCid(str3);
            BV().f8886t = false;
            ChallengeDetailViewModel challengeDetailViewModelBV = BV();
            String str4 = this.q;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChallengeId");
                str4 = null;
            }
            challengeDetailViewModelBV.getClass();
            Intrinsics.checkNotNullParameter(str4, "<set-?>");
            challengeDetailViewModelBV.r = str4;
        }
        ChallengeDetailViewModel challengeDetailViewModelBV2 = BV();
        ChallengeDetail challengeDetail2 = this.r;
        if (challengeDetail2 != null && (boolIsPreview = challengeDetail2.isPreview()) != null) {
            zBooleanValue = boolIsPreview.booleanValue();
        } else {
            zBooleanValue = false;
        }
        challengeDetailViewModelBV2.C = zBooleanValue;
        C1330450kcK c1330450kcK = this.y;
        if (c1330450kcK != null) {
            c1330450kcK.C = this.s;
        }
        View view2 = (View) this.e.getValue();
        if (view2 != null) {
            view2.setEnabled(true);
        }
        ChallengeSwipeRefreshLayout challengeSwipeRefreshLayoutAV2 = AV();
        if (challengeSwipeRefreshLayoutAV2 != null) {
            challengeSwipeRefreshLayoutAV2.setEnabled(!C1330020kbd.LJ(Tc()));
        }
        if (!SV()) {
            ((ArrayList) ((AbstractC1330350kcA) this.G.getValue()).LIZ).clear();
            if (this.mAnimator instanceof C1330990kdC) {
                BV().o.observe(this, new AObjectS165S0100000_28(this, 10));
            }
        }
        wV();
        ChallengeDetail challengeDetail3 = this.r;
        if (challengeDetail3 != null && Intrinsics.areEqual(challengeDetail3.isPreview(), Boolean.TRUE) && (view = getView()) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wa0)) != null) {
            AdPreviewServiceImpl.LIZJ().LIZ(viewGroup);
            Context context = getContext();
            if (context == null || (string = context.getString(R.string.__res_0x7f111092)) == null) {
                string = "";
            }
            Context context2 = getContext();
            if (context2 != null && (resources = context2.getResources()) != null) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060669);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = 0;
            }
            C04DA c04da = new C04DA(UIUtils.sp2px(getContext(), 15.0f), iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, string);
            IAdPreviewService iAdPreviewServiceLIZJ = AdPreviewServiceImpl.LIZJ();
            Context context3 = getContext();
            Intrinsics.checkNotNull(context3);
            iAdPreviewServiceLIZJ.LIZIZ(context3, viewGroup, c04da);
        }
        if (z) {
            FragmentActivity activity = getActivity();
            if ((activity instanceof ChallengeDetailActivity) && (challengeDetailActivity = (ChallengeDetailActivity) activity) != null) {
                String challengeId = this.q;
                if (challengeId == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mChallengeId");
                    challengeId = null;
                }
                Intrinsics.checkNotNullParameter(challengeId, "challengeId");
                challengeDetailActivity.b = challengeId;
            }
            List<InterfaceC1330760kcp> mFragments = this.mFragments;
            Intrinsics.checkNotNullExpressionValue(mFragments, "mFragments");
            for (InterfaceC1330760kcp interfaceC1330760kcp : mFragments) {
                String str5 = this.q;
                if (str5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mChallengeId");
                    str5 = null;
                }
                interfaceC1330760kcp.r6(str5);
            }
        }
        ChallengeDetailParam challengeDetailParam3 = this.o;
        if (challengeDetailParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam3 = null;
        }
        boolean zLIZJ = C1330020kbd.LIZJ(challengeDetailParam3);
        String str6 = ProfileManager.VERSION;
        if (zLIZJ || (((challenge2 = this.s) == null || (list = challenge2.showItems) == null || list.isEmpty()) && ((challenge3 = this.s) == null || (subChallenges = challenge3.getSubChallenges()) == null || subChallenges.isEmpty()))) {
            Challenge challenge4 = this.s;
            if (challenge4 != null && challenge4.hasRelatedPoi()) {
                ViewPager viewPager = this.mViewPager;
                Intrinsics.checkNotNull(viewPager, "null cannot be cast to non-null type com.ss.android.ugc.aweme.views.ChallengeViewPager");
                ((ChallengeViewPager) viewPager).setPagingEnable(true);
                this.mViewPager.setOffscreenPageLimit(2);
                this.mTabLayout.setVisibility(0);
                InterfaceC1330760kcp interfaceC1330760kcp2 = getContainerList().get(0);
                PagerAdapter adapter = this.mViewPager.getAdapter();
                Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.ui.ProfileFragmentAdapter<com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment>");
                C1330640kcd c1330640kcd = (C1330640kcd) adapter;
                Integer num = c1330640kcd.b.get(0);
                Object obj = c1330640kcd.a.get(0);
                List<InterfaceC1330760kcp> containerList = getContainerList();
                containerList.clear();
                containerList.add(interfaceC1330760kcp2);
                List<T> list2 = c1330640kcd.a;
                list2.clear();
                list2.add(obj);
                List<Integer> list3 = c1330640kcd.b;
                list3.clear();
                list3.add(num);
                if (this.z == null) {
                    C1332100kez c1332100kez = new C1332100kez();
                    this.z = c1332100kez;
                    Challenge challenge5 = this.s;
                    if (challenge5 != null) {
                        cid2 = challenge5.getCid();
                    } else {
                        cid2 = null;
                    }
                    c1332100kez.e = cid2;
                    C1332100kez c1332100kez2 = this.z;
                    if (c1332100kez2 != null) {
                        c1332100kez2.d = new InterfaceC1331770keS() { // from class: X.0kcg
                            @Override // X.InterfaceC1331770keS
                            public final /* synthetic */ void onFirstLoadCount(int i3) {
                            }

                            @Override // X.InterfaceC1331770keS
                            public final void onLoadResult(boolean z2, int i3) {
                                ChallengeSwipeRefreshLayout challengeSwipeRefreshLayoutAV3;
                                ChallengeSwipeRefreshLayout challengeSwipeRefreshLayoutAV4;
                                if (!z2 && (challengeSwipeRefreshLayoutAV3 = this.a.AV()) != null && challengeSwipeRefreshLayoutAV3.c && (challengeSwipeRefreshLayoutAV4 = this.a.AV()) != null) {
                                    challengeSwipeRefreshLayoutAV4.setRefreshing(false);
                                }
                                if (i3 != 0) {
                                    if (i3 != 1 && i3 != 2) {
                                        return;
                                    }
                                    int screenHeight = UIUtils.getScreenHeight(this.a.getContext()) - this.a.mViewPager.getTop();
                                    if (screenHeight >= C08SH.LIZ(224)) {
                                        ScrollableLayout scrollableLayout = this.a.mScrollableLayout;
                                        if (scrollableLayout != null) {
                                            scrollableLayout.setMaxScrollHeight(0);
                                        }
                                        C1332100kez c1332100kez3 = this.a.z;
                                        if (c1332100kez3 == null) {
                                            return;
                                        }
                                        c1332100kez3.wV(screenHeight);
                                        return;
                                    }
                                    ChallengeDetailFragment challengeDetailFragment = this.a;
                                    challengeDetailFragment.T = false;
                                    ScrollableLayout scrollableLayout2 = challengeDetailFragment.mScrollableLayout;
                                    if (scrollableLayout2 != null) {
                                        scrollableLayout2.setMaxScrollHeight(C08SH.LIZ(224) - screenHeight);
                                    }
                                    C1332100kez c1332100kez4 = this.a.z;
                                    if (c1332100kez4 == null) {
                                        return;
                                    }
                                    c1332100kez4.wV(C08SH.LIZ(224));
                                    return;
                                }
                                this.a.T = true;
                            }
                        };
                    }
                }
                List<InterfaceC1330760kcp> containerList2 = getContainerList();
                C1332100kez c1332100kez3 = this.z;
                Intrinsics.checkNotNull(c1332100kez3);
                containerList2.add(c1332100kez3);
                List<T> list4 = c1330640kcd.a;
                C1332100kez c1332100kez4 = this.z;
                Intrinsics.checkNotNull(c1332100kez4);
                list4.add(c1332100kez4);
                List<Integer> list5 = c1330640kcd.b;
                C1332100kez c1332100kez5 = this.z;
                Intrinsics.checkNotNull(c1332100kez5);
                list5.add(Integer.valueOf(c1332100kez5.hashCode()));
                c1330640kcd.notifyDataSetChanged();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("tag_name", "poi");
                Challenge challenge6 = this.s;
                if (challenge6 != null) {
                    cid = challenge6.getCid();
                } else {
                    cid = null;
                }
                eventMapBuilderNewBuilder.appendParam("tag_id", cid);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("inter_tag_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment", "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment", "bindRelatedPoiFragment", "()V", "0");
            } else {
                ChallengeDetailParam challengeDetailParam4 = this.o;
                if (challengeDetailParam4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
                    challengeDetailParam4 = null;
                }
                if (!C1330020kbd.LIZJ(challengeDetailParam4) && (challenge = this.s) != null && Intrinsics.areEqual(challenge.useUpdateVersion(), Boolean.TRUE)) {
                    try {
                        Challenge challenge7 = this.s;
                        if (challenge7 == null || (modColor = challenge7.getModColor()) == null) {
                            modColor = "#FFFFFF";
                        }
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(modColor);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cha2.ui.cha14", "ocha4detsu", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
                    }
                    this.mViewPager.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                }
            }
        } else {
            InterfaceC1331020kdF interfaceC1331020kdF = this.f8859m;
            if (interfaceC1331020kdF == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCommerceDelegate");
                interfaceC1331020kdF = null;
            }
            ((C1330610kca) interfaceC1331020kdF).LIZLLL.LJIIIIZZ();
            InterfaceC1331020kdF interfaceC1331020kdF2 = this.f8859m;
            if (interfaceC1331020kdF2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCommerceDelegate");
                interfaceC1331020kdF2 = null;
            }
            final int i3 = this.f8860t;
            final C1330610kca c1330610kca = (C1330610kca) interfaceC1331020kdF2;
            c1330610kca.getClass();
            c1330610kca.LJI = challengeDetail.getChallengeSafe();
            Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0kcZ
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:104:0x0307  */
                /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
                @Override // android.os.MessageQueue.IdleHandler
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean queueIdle() throws android.content.res.Resources.NotFoundException {
                    /*
                        Method dump skipped, instructions count: 1222
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1330600kcZ.queueIdle():boolean");
                }
            });
        }
        Challenge challenge8 = this.s;
        if (challenge8 != null && challenge8.isCommerce()) {
            C21426618mT.LIZ("商业化挑战页", "标记是否为商业化挑战赛");
            ICommerceChallengeService iCommerceChallengeServiceLIZ = ServiceDelegateUtils.LIZ();
            Challenge challenge9 = this.s;
            if (challenge9 != null) {
                cid3 = challenge9.getCid();
            } else {
                cid3 = null;
            }
            iCommerceChallengeServiceLIZ.LJIL(cid3);
            ICommerceChallengeService iCommerceChallengeServiceLIZ2 = ServiceDelegateUtils.LIZ();
            Challenge challenge10 = this.s;
            if (challenge10 != null) {
                challengeName3 = challenge10.getChallengeName();
            } else {
                challengeName3 = null;
            }
            iCommerceChallengeServiceLIZ2.LJIL(challengeName3);
        }
        this.f8860t = -1;
        if (!this.S) {
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", Tc().getEnterFrom());
            eventMapBuilderNewBuilder2.appendParam("group_id", Tc().getAwemeId());
            Challenge challenge11 = this.s;
            if (challenge11 != null && (author = challenge11.getAuthor()) != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            eventMapBuilderNewBuilder2.appendParam("author_id", uid);
            Challenge challenge12 = this.s;
            if (challenge12 != null && challenge12.getMediaSource() != null) {
                RelatedMediaSourceStruct mediaSource = challenge12.getMediaSource();
                if (mediaSource != null && (button = mediaSource.getButton()) != null) {
                    aid = button.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder2.appendParam("aid", aid);
                if (mediaSource != null) {
                    compassId = mediaSource.getCompassId();
                } else {
                    compassId = null;
                }
                eventMapBuilderNewBuilder2.appendParam("cid", compassId);
                eventMapBuilderNewBuilder2.appendParam("is_media", ProfileManager.VERSION);
            }
            Challenge challenge13 = this.s;
            if (challenge13 != null && (challengeExtraAttrStruct = challenge13.extraAttrStruct) != null && challengeExtraAttrStruct.isImages()) {
                i = 1;
            } else {
                i = 0;
            }
            eventMapBuilderNewBuilder2.appendParam("is_multi_photo_tag", i);
            Challenge challenge14 = this.s;
            if (challenge14 != null) {
                challengeName2 = challenge14.getChallengeName();
            } else {
                challengeName2 = null;
            }
            eventMapBuilderNewBuilder2.appendParam("hash_tag", challengeName2);
            eventMapBuilderNewBuilder2.appendParam("tag_id", Tc().getCid());
            if (!JV()) {
                str6 = "0";
            }
            eventMapBuilderNewBuilder2.appendParam("is_nearby_tag", str6);
            eventMapBuilderNewBuilder2.appendParam((HashMap<? extends String, ? extends String>) C752490TWy.LIZIZ(this.H));
            Challenge challenge15 = this.s;
            if (challenge15 != null && challenge15.isCommerce()) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            eventMapBuilderNewBuilder2.appendParam("is_commercial", i2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("media_enter_tag_detail", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment", "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment", "sendChallengMob", "()V", "0");
            this.S = true;
        }
        ChallengeExtraAttrStruct challengeExtraAttrStruct3 = challengeSafe.extraAttrStruct;
        if (challengeExtraAttrStruct3 != null && challengeExtraAttrStruct3.isLive()) {
            ((InterfaceC1330280kc3) this.C.getValue()).LIZLLL();
        }
        String imageUponCamera = challengeSafe.getImageUponCamera();
        if (imageUponCamera != null && imageUponCamera.length() != 0) {
            InterfaceC1330280kc3 interfaceC1330280kc3 = (InterfaceC1330280kc3) this.C.getValue();
            String imageUponCamera2 = challengeSafe.getImageUponCamera();
            if (imageUponCamera2 != null) {
                str = imageUponCamera2;
            }
            interfaceC1330280kc3.LIZ(str, new ALambdaS912S0100000_28(this, 14));
        }
        CommerceChallengeUtils.LIZ.getClass();
        if (CommerceChallengeUtils.Companion.LJII(challengeSafe)) {
            AsyncService.Companion.from(IExternalService.class).execute(new ALambdaS896S0100000_12(challengeSafe, 154));
        }
        EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder3.appendParam("enter_from", Tc().getEnterFrom());
        eventMapBuilderNewBuilder3.appendParam("enter_method", "click_similar_tag");
        eventMapBuilderNewBuilder3.appendParam("tag_id", Tc().getCid());
        Challenge challenge16 = this.s;
        if (challenge16 != null) {
            challengeName = challenge16.getChallengeName();
        } else {
            challengeName = null;
        }
        eventMapBuilderNewBuilder3.appendParam("tag_name", challengeName);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_tag_detail_backup", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment", "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment", "mobEnterTagDetailBackup", "()V", "0");
    }

    public final void EV(Function2 function2, boolean z) {
        Pair pair;
        if (z) {
            pair = TuplesKt.to("nearby_challenge", "challenge");
        } else if (IV()) {
            pair = TuplesKt.to("live_challenge", "live_challenge");
        } else {
            pair = TuplesKt.to("challenge", getEnterFrom());
        }
        function2.invoke(pair.getFirst(), pair.getSecond());
    }

    @Override // X.AbstractC1330750kco, X.InterfaceC1323930kRo
    public final void onScrolled(float f, float f2) {
        if (this.T) {
            Iterator<InterfaceC1323930kRo> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().onScrolled(f, f2);
            }
            super.onScrolled(f, f2);
        }
        ChallengeHeaderWidget challengeHeaderWidget = this.l;
        if (challengeHeaderWidget != null) {
            Iterator it2 = ((ArrayList) challengeHeaderWidget.LJIJI().l).iterator();
            while (it2.hasNext()) {
                ((InterfaceC1329650kb2) it2.next()).LIZ();
            }
        }
        InterfaceC1331020kdF interfaceC1331020kdF = this.f8859m;
        if (interfaceC1331020kdF == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCommerceDelegate");
            interfaceC1331020kdF = null;
        }
        C1330610kca c1330610kca = (C1330610kca) interfaceC1331020kdF;
        Fragment item = c1330610kca.LIZ().getItem(c1330610kca.LIZJ.getCurrentItem());
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        if ((item instanceof CommerceChallengeFragment) && f2 != 0.0f) {
            ((CommerceChallengeFragment) item).vV();
        }
    }

    public final void xV(int i, boolean z) {
        ChallengeSwipeRefreshLayout challengeSwipeRefreshLayoutAV;
        ChallengeSwipeRefreshLayout challengeSwipeRefreshLayoutAV2;
        if (!z && (challengeSwipeRefreshLayoutAV = AV()) != null && challengeSwipeRefreshLayoutAV.c && (challengeSwipeRefreshLayoutAV2 = AV()) != null) {
            challengeSwipeRefreshLayoutAV2.setRefreshing(false);
        }
        if (i != 0) {
            if (i != 1 && i != 2) {
                return;
            }
            int screenHeight = UIUtils.getScreenHeight(getContext()) - this.mViewPager.getTop();
            if (screenHeight >= C08SH.LIZ(224)) {
                ScrollableLayout scrollableLayout = this.mScrollableLayout;
                if (scrollableLayout == null) {
                    return;
                }
                scrollableLayout.setMaxScrollHeight(0);
                return;
            }
            this.T = false;
            ScrollableLayout scrollableLayout2 = this.mScrollableLayout;
            if (scrollableLayout2 == null) {
                return;
            }
            scrollableLayout2.setMaxScrollHeight(C08SH.LIZ(224) - screenHeight);
            return;
        }
        this.T = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0098  */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.app.Activity] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object GV(com.ss.android.ugc.aweme.services.IExternalService r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment$gotoRecordWithComposer$1
            r8 = r13
            if (r0 == 0) goto L98
            r2 = r15
            com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment$gotoRecordWithComposer$1 r2 = (com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment$gotoRecordWithComposer$1) r2
            int r3 = r2.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r3 & r1
            if (r0 == 0) goto L98
            int r3 = r3 - r1
            r2.label = r3
        L13:
            java.lang.Object r5 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r2.label
            r4 = 1
            if (r0 == 0) goto L41
            if (r0 != r4) goto L9f
            java.lang.Object r1 = r2.L$1
            com.ss.android.ugc.aweme.services.composer.common.Creation r1 = (com.ss.android.ugc.aweme.services.composer.common.Creation) r1
            java.lang.Object r10 = r2.L$0
            android.app.Activity r10 = (android.app.Activity) r10
            kotlin.ResultKt.throwOnFailure(r5)
        L2b:
            com.ss.android.ugc.aweme.services.AsyncAVService r5 = (com.ss.android.ugc.aweme.services.AsyncAVService) r5
            if (r5 == 0) goto L3e
            com.ss.android.ugc.aweme.services.external.IUIService r0 = r5.uiService()
            if (r0 == 0) goto L3e
            com.ss.android.ugc.aweme.services.composer.IComposerService r0 = r0.composerService()
            if (r0 == 0) goto L3e
            r0.start(r10, r1)
        L3e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L41:
            kotlin.ResultKt.throwOnFailure(r5)
            com.ss.android.ugc.aweme.discover.model.Challenge r7 = r8.s
            if (r7 != 0) goto L4b
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4b:
            androidx.fragment.app.FragmentActivity r10 = r8.getActivity()
            if (r10 != 0) goto L54
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L54:
            com.ss.android.ugc.aweme.discover.model.ChallengeExtraAttrStruct r5 = r7.extraAttrStruct
            r1 = 0
            if (r5 == 0) goto L96
            boolean r0 = r5.isLive()
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
        L61:
            boolean r11 = X.C0G0D.LIZLLL(r0)
            if (r5 == 0) goto L6f
            boolean r0 = r5.isNearby()
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
        L6f:
            boolean r9 = X.C0G0D.LIZLLL(r1)
            int r1 = r7.publishType
            r0 = 2
            if (r1 == r0) goto L93
            java.lang.String r6 = "camera"
        L7a:
            kotlin.jvm.internal.ALambdaS2S1320000_12 r5 = new kotlin.jvm.internal.ALambdaS2S1320000_12
            r12 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            com.ss.android.ugc.aweme.services.composer.common.Creation r1 = com.ss.android.ugc.aweme.services.composer.common.CreationDslKt.creation(r5)
            r2.L$0 = r10
            r2.L$1 = r1
            r2.label = r4
            java.lang.String r0 = "ChallengeDetail"
            java.lang.Object r5 = com.bytedance.ies.ugc.aweme.category.utils.ServiceUtilsKt.LIZ(r14, r0, r2)
            if (r5 != r3) goto L2b
            return r3
        L93:
            java.lang.String r6 = "album"
            goto L7a
        L96:
            r0 = r1
            goto L61
        L98:
            com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment$gotoRecordWithComposer$1 r2 = new com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment$gotoRecordWithComposer$1
            r2.<init>(r8, r15)
            goto L13
        L9f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment.GV(com.ss.android.ugc.aweme.services.IExternalService, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void OV(CommerceCoverLinkConfig commerceCoverLinkConfig, boolean z) {
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2;
        if (commerceCoverLinkConfig == null) {
            return;
        }
        if (z) {
            Integer coverLinkType = commerceCoverLinkConfig.getCoverLinkType();
            if (coverLinkType != null) {
                if (coverLinkType.intValue() != 1 && coverLinkType.intValue() != 2) {
                    if (coverLinkType.intValue() == 3) {
                        ChallengeCoverRoomData roomData = commerceCoverLinkConfig.getRoomData();
                        if (roomData != null && roomData.isValid()) {
                            DmtTextView dmtTextView3 = this.P;
                            if (dmtTextView3 != null) {
                                dmtTextView3.setText("下拉跳转直播间");
                                return;
                            }
                            return;
                        }
                        DmtTextView dmtTextView4 = this.P;
                        if (dmtTextView4 == null) {
                            return;
                        }
                        dmtTextView4.setText("下拉跳转店铺首页");
                        return;
                    }
                    if (coverLinkType.intValue() != 4 || (dmtTextView2 = this.P) == null) {
                        return;
                    }
                    dmtTextView2.setText("下拉跳转小程序");
                    return;
                }
                DmtTextView dmtTextView5 = this.P;
                if (dmtTextView5 == null) {
                    return;
                }
                dmtTextView5.setText("下拉跳转活动页");
                return;
            }
            return;
        }
        Integer coverLinkType2 = commerceCoverLinkConfig.getCoverLinkType();
        if (coverLinkType2 == null) {
            return;
        }
        if (coverLinkType2.intValue() != 1 && coverLinkType2.intValue() != 2) {
            if (coverLinkType2.intValue() == 3) {
                ChallengeCoverRoomData roomData2 = commerceCoverLinkConfig.getRoomData();
                if (roomData2 != null && roomData2.isValid()) {
                    DmtTextView dmtTextView6 = this.P;
                    if (dmtTextView6 == null) {
                        return;
                    }
                    dmtTextView6.setText("松手跳转直播间");
                    return;
                }
                DmtTextView dmtTextView7 = this.P;
                if (dmtTextView7 == null) {
                    return;
                }
                dmtTextView7.setText("松手跳转店铺首页");
                return;
            }
            if (coverLinkType2.intValue() != 4 || (dmtTextView = this.P) == null) {
                return;
            }
            dmtTextView.setText("松手跳转小程序");
            return;
        }
        DmtTextView dmtTextView8 = this.P;
        if (dmtTextView8 == null) {
            return;
        }
        dmtTextView8.setText("松手跳转活动页");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00dc  */
    @Override // X.AbstractC1330750kco
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageChange(int r12, int r13) {
        /*
            r11 = this;
            super.onPageChange(r12, r13)
            kotlin.Lazy r0 = r11.D
            java.lang.Object r0 = r0.getValue()
            java.util.HashMap r0 = (java.util.HashMap) r0
            r0.entrySet()
            java.util.List<X.0kcp> r0 = r11.mFragments
            if (r0 != 0) goto L13
            return
        L13:
            java.lang.Object r1 = r0.get(r12)
            r0 = r1
            X.0kcp r0 = (X.InterfaceC1330760kcp) r0
            boolean r0 = r0.T1()
            r3 = 0
            if (r0 != 0) goto L22
            r1 = r3
        L22:
            X.0kcp r1 = (X.InterfaceC1330760kcp) r1
            if (r1 == 0) goto L32
            r1.refresh()
            if (r12 != 0) goto L32
            com.ss.android.ugc.aweme.challenge.viewmodel.ChallengeDetailViewModel r0 = r11.BV()
            r0.al1()
        L32:
            com.ss.android.ugc.aweme.discover.model.Challenge r0 = r11.s
            r2 = 0
            r1 = 1
            if (r0 == 0) goto L72
            boolean r0 = r0.hasRelatedPoi()
            if (r0 != r1) goto L72
            if (r12 != r1) goto Le2
            r11.mHasRecordHideAnim = r2
            X.0kcv r0 = r11.mAnimator
            r0.LIZ()
            java.lang.String r4 = "change_inter_tag"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "tag_name"
            java.lang.String r0 = "poi"
            r2.appendParam(r1, r0)
            com.ss.android.ugc.aweme.discover.model.Challenge r0 = r11.s
            if (r0 == 0) goto L5c
            java.lang.String r3 = r0.getCid()
        L5c:
            java.lang.String r0 = "tag_id"
            r2.appendParam(r0, r3)
            java.util.Map r5 = r2.builder()
            java.lang.String r6 = "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment"
            java.lang.String r7 = "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment"
            java.lang.String r8 = "onPageChange"
            java.lang.String r9 = "(II)V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
        L72:
            com.ss.android.ugc.aweme.discover.model.Challenge r1 = r11.s
            com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam r0 = r11.Tc()
            boolean r0 = X.C1330020kbd.LIZ(r1, r0)
            if (r0 == 0) goto Lba
            java.lang.String r3 = "challenge_switch_tab"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            com.ss.android.ugc.aweme.discover.model.Challenge r1 = r11.s
            com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam r0 = r11.Tc()
            int r1 = X.C1330030kbe.LIZ(r1, r0)
            int r0 = X.C1330030kbe.LIZIZ
            if (r1 != r0) goto Lbb
            if (r12 < 0) goto Ldc
            java.util.List<java.lang.String> r0 = r11.I
            int r0 = r0.size()
            if (r12 >= r0) goto Ldc
            java.util.List<java.lang.String> r0 = r11.I
            java.lang.Object r0 = r0.get(r12)
            java.lang.String r0 = (java.lang.String) r0
        La4:
            java.lang.String r1 = "to_tab"
            r2.appendParam(r1, r0)
            java.util.Map r4 = r2.builder()
            java.lang.String r5 = "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment"
            java.lang.String r6 = "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment"
            java.lang.String r7 = "mobSwitchTab"
            java.lang.String r8 = "(I)V"
            java.lang.String r9 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r3, r4, r5, r6, r7, r8, r9)
        Lba:
            return
        Lbb:
            com.ss.android.ugc.aweme.discover.model.Challenge r1 = r11.s
            com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam r0 = r11.Tc()
            int r1 = X.C1330030kbe.LIZ(r1, r0)
            int r0 = X.C1330030kbe.LIZ
            if (r1 != r0) goto Ldf
            if (r12 < 0) goto Ldc
            java.util.List<java.lang.String> r0 = r11.f8857J
            int r0 = r0.size()
            if (r12 >= r0) goto Ldc
            java.util.List<java.lang.String> r0 = r11.f8857J
            java.lang.Object r0 = r0.get(r12)
            java.lang.String r0 = (java.lang.String) r0
            goto La4
        Ldc:
            java.lang.String r0 = "unknown"
            goto La4
        Ldf:
            java.lang.String r0 = "unknow"
            goto La4
        Le2:
            r11.mHasRecordHideAnim = r1
            X.0kcv r0 = r11.mAnimator
            r0.LIZIZ()
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment.onPageChange(int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1330750kco, X.InterfaceC1323930kRo
    public final void onScroll(int i, int i2) {
        float f;
        float fLJIJJLI;
        Challenge challenge;
        super.onScroll(i, i2);
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            ((InterfaceC1323930kRo) it.next()).onScroll(i, i2);
        }
        InterfaceC1331020kdF interfaceC1331020kdF = this.f8859m;
        if (interfaceC1331020kdF == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCommerceDelegate");
            interfaceC1331020kdF = null;
        }
        C1330610kca c1330610kca = (C1330610kca) interfaceC1331020kdF;
        Fragment item = c1330610kca.LIZ().getItem(c1330610kca.LIZJ.getCurrentItem());
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        if ((item instanceof CommerceChallengeFragment) && i != 0) {
            ((CommerceChallengeFragment) item).vV();
        }
        ChallengeSwipeRefreshLayout challengeSwipeRefreshLayoutAV = AV();
        if (challengeSwipeRefreshLayoutAV != null) {
            challengeSwipeRefreshLayoutAV.setChildScrollY(i);
        }
        AbsTitleBarWidget absTitleBarWidget = FV().l;
        if (absTitleBarWidget != null) {
            absTitleBarWidget.LJJI(i);
        }
        Iterator it2 = ((ArrayList) ((AbstractC1330350kcA) this.G.getValue()).LIZ).iterator();
        while (it2.hasNext()) {
            ((AbstractC785280UkV) it2.next()).LIZIZ(Integer.valueOf(i));
        }
        ChallengeHeaderWidget challengeHeaderWidget = this.l;
        if (challengeHeaderWidget != null) {
            AbstractC1330370kcC abstractC1330370kcC = (AbstractC1330370kcC) challengeHeaderWidget.k.getValue();
            Intrinsics.checkNotNull(abstractC1330370kcC, "null cannot be cast to non-null type com.ss.android.ugc.aweme.challenge.ui.header.widget.BackgroundImageWidget");
            BackgroundImageWidget backgroundImageWidget = (BackgroundImageWidget) abstractC1330370kcC;
            backgroundImageWidget.getClass();
            int iLIZ = C08SH.LIZ(BuildConfig.VERSION_CODE);
            int statusBarHeight = StatusBarUtils.getStatusBarHeight(challengeHeaderWidget.a) + C08SH.LIZ(44);
            int iLIZ2 = C08SH.LIZ(24);
            int i3 = (iLIZ - statusBarHeight) - iLIZ2;
            float f2 = 0.0f;
            if (i < i3) {
                f = 1.0f;
            } else {
                if (i > i3 + iLIZ2) {
                    f = 0.0f;
                } else {
                    f = ((r1 - i) * 1.0f) / iLIZ2;
                }
            }
            if (i < 72) {
                fLJIJJLI = 1.0f;
            } else if (i > challengeHeaderWidget.LJIJJLI() - statusBarHeight) {
                fLJIJJLI = 0.0f;
            } else {
                fLJIJJLI = (((challengeHeaderWidget.LJIJJLI() - statusBarHeight) - i) * 1.0f) / ((challengeHeaderWidget.LJIJJLI() - statusBarHeight) - 72);
            }
            if (i < challengeHeaderWidget.LJIJJLI() - statusBarHeight) {
                f2 = 1.0f;
            }
            ChallengeDetail challengeDetail = (ChallengeDetail) ((ChallengeDetailViewModel) challengeHeaderWidget.f8867t.getValue()).j.getValue();
            if (challengeDetail != null && (challenge = challengeDetail.getChallenge()) != null && Intrinsics.areEqual(challenge.useUpdateVersion(), Boolean.TRUE)) {
                LinearLayout linearLayout = challengeHeaderWidget.h;
                if (linearLayout != null) {
                    linearLayout.setAlpha(f2);
                    return;
                }
                return;
            }
            backgroundImageWidget.f8868m.postValue(Float.valueOf(f));
            challengeHeaderWidget.b.setAlpha(fLJIJJLI);
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        ChallengeHeaderWidget challengeHeaderWidget;
        IBulletService iBulletServiceCreateIBulletServicebyMonsterPlugin;
        LiveData<Unit> liveDataLJIJJ;
        AppBarLayout appBarLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        ChallengeDetailParam challengeDetailParam = this.o;
        ChallengeDetailParam challengeDetailParam2 = null;
        if (challengeDetailParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam = null;
        }
        if (!C1330020kbd.LJ(challengeDetailParam)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yy8);
            if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof RelativeLayout)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            RelativeLayout relativeLayout = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (relativeLayout != null) {
                ((InterfaceC1330780kcr) this.C.getValue()).LIZIZ(relativeLayout, null);
            }
            if (TiktokSkinHelper.isNightMode()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yy7).setVisibility(0);
            }
        }
        super.onViewCreated(view, bundle);
        ChallengeDetailParam challengeDetailParam3 = this.o;
        if (challengeDetailParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam3 = null;
        }
        if (TextUtils.isEmpty(challengeDetailParam3.getCid())) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        C0BDB.LIZIZ.LIZ.put(view, this);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1035790cx4.LIZ(context).a = this;
        this.mTabLayout.setVisibility(8);
        WidgetManager widgetManagerOf = WidgetManager.of(this, view);
        Intrinsics.checkNotNullExpressionValue(widgetManagerOf, "of(...)");
        this.F = widgetManagerOf;
        widgetManagerOf.load(R.id.vx1, FV());
        FV().f3198m.observe(this, new AObjectS83S0200000_28(this, view, 0));
        DmtDefaultStatus dmtDefaultStatusLIZIZ = C2258008mF.LIZIZ(getContext(), new ACListenerS40S0100000_2(this, 1540));
        DmtStatusView mStatusView = getMStatusView();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusLIZIZ);
        mStatusView.setBuilder(builderCreateDefaultBuilder);
        View view2 = (View) this.e.getValue();
        if (view2 != null) {
            view2.setEnabled(false);
        }
        View view3 = (View) this.e.getValue();
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS16S0200000_2(view3, this, 340));
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.__res_0x7f070253);
        ChallengeSwipeRefreshLayout challengeSwipeRefreshLayoutAV = AV();
        if (challengeSwipeRefreshLayoutAV != null) {
            challengeSwipeRefreshLayoutAV.setEnabled(false);
            challengeSwipeRefreshLayoutAV.s = true;
            challengeSwipeRefreshLayoutAV.y = dimensionPixelSize * 2;
            challengeSwipeRefreshLayoutAV.z = dimensionPixelSize * 4;
            challengeSwipeRefreshLayoutAV.I = true;
            challengeSwipeRefreshLayoutAV.LJFF();
            challengeSwipeRefreshLayoutAV.c = false;
            challengeSwipeRefreshLayoutAV.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.0kcx
                @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
                public final void onRefresh() {
                    this.a.NV(true);
                }
            });
        }
        ChallengeDetailParam challengeDetailParam4 = this.o;
        if (challengeDetailParam4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam4 = null;
        }
        if (!C1330020kbd.LIZJ(challengeDetailParam4)) {
            int statusBarHeight = (int) (StatusBarUtils.getStatusBarHeight(getActivity()) + getResources().getDimension(R.dimen.__res_0x7f070258));
            View view4 = (View) this.k.getValue();
            if (view4 != null) {
                view4.setMinimumHeight(statusBarHeight);
            }
            ScrollableLayout scrollableLayout = this.mScrollableLayout;
            if (scrollableLayout != null) {
                scrollableLayout.setTabsMarginTop(statusBarHeight);
            }
        }
        ChallengeDetailParam challengeDetailParam5 = this.o;
        if (challengeDetailParam5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam5 = null;
        }
        if (C1330020kbd.LIZJ(challengeDetailParam5)) {
            ChallengeDetailParam challengeDetailParam6 = this.o;
            if (challengeDetailParam6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
                challengeDetailParam6 = null;
            }
            if (C1330020kbd.LJ(challengeDetailParam6)) {
                this.mViewPager.setBackgroundResource(R.color.ConstBGInverse);
                view.setOutlineProvider(new C10838045p((int) UIUtils.dip2Px(view.getContext(), 8.0f)));
                view.setClipToOutline(true);
            } else {
                ChallengeDetailParam challengeDetailParam7 = this.o;
                if (challengeDetailParam7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
                    challengeDetailParam7 = null;
                }
                if (C1330020kbd.LIZIZ(challengeDetailParam7)) {
                    this.mViewPager.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ff161823"));
                }
            }
        }
        if (this.j.getValue() != null && (appBarLayout = (AppBarLayout) this.j.getValue()) != null) {
            appBarLayout.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) new C1330330kc8(this));
        }
        ChallengeDetailParam detailParam = Tc();
        Intrinsics.checkNotNullParameter(detailParam, "detailParam");
        if (C1330020kbd.LJ(detailParam)) {
            challengeHeaderWidget = new LiveHeaderWidget();
        } else if (C1330020kbd.LIZIZ(detailParam)) {
            challengeHeaderWidget = new FormatHeaderWidget();
        } else {
            challengeHeaderWidget = new ChallengeHeaderWidget();
        }
        this.l = challengeHeaderWidget;
        WidgetManager widgetManager = this.F;
        if (widgetManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWidgetManager");
            widgetManager = null;
        }
        widgetManager.load(R.id.hte, this.l);
        ChallengeHeaderWidget challengeHeaderWidget2 = this.l;
        if (challengeHeaderWidget2 != null && (liveDataLJIJJ = challengeHeaderWidget2.LJIJJ()) != null) {
            liveDataLJIJJ.observe(this, new AObjectS165S0100000_28(this, 13));
        }
        ChallengeHeaderWidget challengeHeaderWidget3 = this.l;
        if (challengeHeaderWidget3 != null) {
            challengeHeaderWidget3.LJJ(new C05FI() { // from class: X.0kcT
                @Override // X.C05FI
                public final void LIZ(boolean z) {
                    this.LIZ.BV().q.f1563m = z;
                    this.LIZ.BV().al1();
                }
            });
        }
        ChallengeHeaderWidget challengeHeaderWidget4 = this.l;
        if (challengeHeaderWidget4 != null) {
            C1329530kaq c1329530kaqFV = FV();
            c1329530kaqFV.getClass();
            AbsTitleBarWidget absTitleBarWidget = c1329530kaqFV.l;
            if (absTitleBarWidget instanceof TitleBarWithBoxWidget) {
                Intrinsics.checkNotNull(absTitleBarWidget, "null cannot be cast to non-null type com.ss.android.ugc.aweme.challenge.ui.title.TitleBarWithBoxWidget");
                TitleBarWithBoxWidget titleBarWithBoxWidget = (TitleBarWithBoxWidget) absTitleBarWidget;
                titleBarWithBoxWidget.getClass();
                titleBarWithBoxWidget.E = challengeHeaderWidget4;
                challengeHeaderWidget4.LJIJJ().observe(titleBarWithBoxWidget.LJIIZILJ(), new AObjectS165S0100000_28(titleBarWithBoxWidget, 31));
            }
        }
        InterfaceC1331020kdF interfaceC1331020kdFCreateCommerceDelegate = ChallengeDetailProvicer.instance.createCommerceDelegate(view, this);
        Intrinsics.checkNotNullExpressionValue(interfaceC1331020kdFCreateCommerceDelegate, "createCommerceDelegate(...)");
        this.f8859m = interfaceC1331020kdFCreateCommerceDelegate;
        this.K = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bll);
        CommerceBackgroundImageWidget commerceBackgroundImageWidget = new CommerceBackgroundImageWidget();
        WidgetManager widgetManager2 = this.F;
        if (widgetManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWidgetManager");
            widgetManager2 = null;
        }
        widgetManager2.load(R.id.bll, commerceBackgroundImageWidget);
        this.L = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.efp);
        CommerceLiveCoverWidget commerceLiveCoverWidget = new CommerceLiveCoverWidget();
        WidgetManager widgetManager3 = this.F;
        if (widgetManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWidgetManager");
            widgetManager3 = null;
        }
        widgetManager3.load(R.id.efp, commerceLiveCoverWidget);
        BV().j.observe(this, new AObjectS54S0400000_28(this, commerceLiveCoverWidget, commerceBackgroundImageWidget, view, 0));
        BV().f.observe(this, new AObjectS165S0100000_28(this, 7));
        BV().h.observe(this, new AObjectS165S0100000_28(this, 8));
        BV().k.observe(this, new AObjectS165S0100000_28(this, 9));
        if (BV().y == 1) {
            getMStatusView().setTransitionGroup(false);
        }
        ChallengeDetailParam challengeDetailParam8 = this.o;
        if (challengeDetailParam8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
        } else {
            challengeDetailParam2 = challengeDetailParam8;
        }
        String popUpSchema = challengeDetailParam2.getPopUpSchema();
        if (popUpSchema != null && (iBulletServiceCreateIBulletServicebyMonsterPlugin = BulletService.createIBulletServicebyMonsterPlugin(false)) != null) {
            FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2);
            Bundle bundle2 = new Bundle();
            bundle2.putFloat("font_scale", 1.0f);
            iBulletServiceCreateIBulletServicebyMonsterPlugin.open(activity2, popUpSchema, bundle2);
        }
        Challenge challenge = this.s;
        if (challenge != null && challenge.isCommerce()) {
            EventBusWrapper.register(this);
        }
    }

    public final RecordConfig.Builder CV(IExternalService iExternalService, Challenge challenge, FragmentActivity fragmentActivity) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        ChallengeExtraAttrStruct challengeExtraAttrStruct = challenge.extraAttrStruct;
        String str = null;
        if (challengeExtraAttrStruct != null) {
            boolValueOf = Boolean.valueOf(challengeExtraAttrStruct.isLive());
        } else {
            boolValueOf = null;
        }
        boolean zLIZLLL = C0G0D.LIZLLL(boolValueOf);
        if (challengeExtraAttrStruct != null) {
            boolValueOf2 = Boolean.valueOf(challengeExtraAttrStruct.isNearby());
        } else {
            boolValueOf2 = null;
        }
        boolean zLIZLLL2 = C0G0D.LIZLLL(boolValueOf2);
        IAVPublishService iAVPublishServicePublishService = iExternalService.publishService();
        iAVPublishServicePublishService.addChallenge(challenge);
        CommerceChallengeUtils.LIZ.getClass();
        iAVPublishServicePublishService.addAVNationalTaskTips(CommerceChallengeUtils.Companion.LJI(challenge));
        RecordConfig.Builder builder = new RecordConfig.Builder();
        builder.shootEnterFrom(getEnterFrom());
        builder.creationId(this.u);
        builder.challenge(challenge);
        builder.translationType(3);
        builder.musicType(1);
        builder.magicReportData(this.H);
        ChallengeDetailParam challengeDetailParam = this.o;
        if (challengeDetailParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam = null;
        }
        builder.lastGroupId(challengeDetailParam.getAwemeId());
        Boolean bool = Boolean.FALSE;
        builder.reshootConfig(new ReshootConfig(true, bool));
        builder.trackingParams(C544300LGf.LIZJ(fragmentActivity.getIntent()));
        ChallengeDetailParam challengeDetailParam2 = this.o;
        if (challengeDetailParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam2 = null;
        }
        builder.shootPreviousPage(challengeDetailParam2.getPreviousPage());
        String flashId = challenge.getFlashId();
        if (flashId != null && flashId.length() != 0) {
            str = flashId;
        }
        if (str != null) {
            StickerVideoConfig stickerVideoConfig = new StickerVideoConfig();
            stickerVideoConfig.setFlashMobExtraData(new FlashMobExtraData(2, str, null, bool, null, null, null, null, null));
            builder.stickerVideoConfig(stickerVideoConfig);
        }
        if (zLIZLLL && ChallengeButtonLinkAb.LIZ()) {
            builder.defaultTab(2);
        }
        if (zLIZLLL2 && challengeExtraAttrStruct != null) {
            builder.localHashtagConfig(new LocalHashtagConfig(challenge.getCid(), challenge.getChallengeName(), challengeExtraAttrStruct.getCityCode(), challengeExtraAttrStruct.getCityName(), challengeExtraAttrStruct.getNearbyHashtagStickerId()));
        }
        EV(new ALambdaS960S0100000_23(builder, 16), zLIZLLL2);
        PV(new ALambdaS965S0100000_28(builder, 5));
        return builder;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x015a  */
    /* JADX WARN: Type inference failed for: r0v65, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object MV(com.ss.android.ugc.aweme.services.IExternalService r24, boolean r25, kotlin.coroutines.Continuation<? super kotlin.Unit> r26) {
        /*
            Method dump skipped, instructions count: 917
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment.MV(com.ss.android.ugc.aweme.services.IExternalService, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
