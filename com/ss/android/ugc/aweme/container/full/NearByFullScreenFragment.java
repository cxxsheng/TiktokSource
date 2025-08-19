package com.ss.android.ugc.aweme.container.full;

import X.AbstractC1023460cdB;
import X.C05KR;
import X.C083V;
import X.C1000010c1M;
import X.C1000400c1z;
import X.C1000430c22;
import X.C1000540c2D;
import X.C1004220c89;
import X.C1004280c8F;
import X.C1004290c8G;
import X.C1006130cBE;
import X.C1006620cC1;
import X.C1007020cCf;
import X.C1008340cEn;
import X.C1008860cFd;
import X.C1012910cMA;
import X.C1015360cQ7;
import X.C1318760kJT;
import X.C1384070m0o;
import X.C140Z;
import X.C1501805nZ;
import X.C1674100tYb;
import X.C1679660thZ;
import X.C1690660tzJ;
import X.C19353610gt;
import X.C20222813xn;
import X.C2236081CXb;
import X.C547560LSt;
import X.C635702Tg;
import X.C822060W6n;
import X.C8403039y;
import X.C972480bIx;
import X.C972830bJW;
import X.C975750bOE;
import X.C980510bVu;
import X.C981540bXZ;
import X.C985403mT;
import X.C988020bi1;
import X.C989080bjj;
import X.C989600bkZ;
import X.C989900bl3;
import X.C990180blV;
import X.C990460blx;
import X.C990590bmA;
import X.C990610bmC;
import X.C990780bmT;
import X.C992410bp6;
import X.C992980bq1;
import X.C993700brB;
import X.C993790brK;
import X.C993830brO;
import X.C994330bsC;
import X.C994620bsf;
import X.C995350btq;
import X.C995390btu;
import X.C995490bu4;
import X.C998620bz7;
import X.C998630bz8;
import X.C998760bzL;
import X.C998980bzh;
import X.C998990bzi;
import X.C999050bzo;
import X.C999260c09;
import X.C999310c0E;
import X.C999320c0F;
import X.C999350c0I;
import X.C999550c0c;
import X.C999560c0d;
import X.C999580c0f;
import X.C999590c0g;
import X.C999790c10;
import X.C999840c15;
import X.C999850c16;
import X.C999870c18;
import X.C999990c1K;
import X.InterfaceC1002600c5X;
import X.InterfaceC1009270cGI;
import X.InterfaceC1067450dm8;
import X.InterfaceC1079350e5K;
import X.InterfaceC1403770mWa;
import X.InterfaceC1657860t8P;
import X.InterfaceC1972907hM;
import X.InterfaceC20123613hn;
import X.InterfaceC989190bju;
import X.InterfaceC994480bsR;
import X.InterfaceC999670c0o;
import X.RunnableC1160504Zc;
import X.RunnableC999500c0X;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS62S0100000_25;
import Y.AConsumerS110S0100000_23;
import Y.AObjectS161S0100000_23;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.IScreenSizeView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.changecity.CityChangeHandler;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.locallife.aweme.groupon.struct.InterruptedReason;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.INitaView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.basic.monitor.NearbyFeedFMPManager;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.basic.monitor.NearbyTabMonitorManager;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.basic.utils.NearbyUtils;
import com.ss.android.ugc.aweme.bizmodule.common.moving.reminder.GrouponTabMovingReminder;
import com.ss.android.ugc.aweme.bizmodule.diamond.monitor.DopDiamondTraceHelper;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.NearbyFullScreenSkyLightManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.ui.NearbySkylightPullExtendLayout;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.ui.NearbySkylightContainLinearLayout;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.container.common.fragment.INearbyFragment;
import com.ss.android.ugc.aweme.container.full.NearByFullScreenFragment;
import com.ss.android.ugc.aweme.container.full.NearbyFullThemeManager;
import com.ss.android.ugc.aweme.experiment.ElseTabPreloadExp;
import com.ss.android.ugc.aweme.experiment.ViewPagerPopulateOptAB;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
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
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.utils.ThemeHelperProxy;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CFragmentFeed;
import com.ss.android.ugc.aweme.live.ILiveTabRecomCacheService;
import com.ss.android.ugc.aweme.live.LiveTabRecomCacheService;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.video.opt.SeekBarBufferBlockTypeExperiment;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public final class NearByFullScreenFragment extends C140Z<C1004220c89> implements InterfaceC994480bsR, InterfaceC1079350e5K, InterfaceC1972907hM, InterfaceC989190bju {
    public static final /* synthetic */ int L0 = 0;
    public C999550c0c A;
    public final Lazy B;
    public final Lazy C;
    public final C981540bXZ D;
    public NearbySkylightPullExtendLayout E;
    public ViewGroup F;
    public InterfaceC1657860t8P G;
    public boolean H;
    public InterfaceC1009270cGI H0;
    public final C989600bkZ I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f9273J;
    public final Lazy K;
    public final NearbyFullScreenFragmentPanel L;
    public C1000540c2D M;
    public C1004220c89 N;

    /* renamed from: O, reason: collision with root package name */
    public C999580c0f f9274O;
    public DmtTextView P;
    public String Q;
    public boolean R;
    public final String S;
    public boolean T;
    public RunnableC999500c0X U;
    public final Lazy V;
    public final Disposable W;

    /* renamed from: X, reason: collision with root package name */
    public IScreenSizeView f9275X;

    /* renamed from: Y, reason: collision with root package name */
    public C980510bVu f9276Y;
    public C980510bVu Z;
    public NearbyPageType v;
    public NearbyContainerViewModel w;
    public InterfaceC1002600c5X x;
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 334));
    public final Lazy z;

    public final boolean aW() {
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-nearby_fullscreen_loadmore_trytolocate_getcache_first", "");
        try {
            TV();
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    @Override // X.InterfaceC994480bsR
    public final String f1() {
        return "NearByFragment";
    }

    @Override // X.InterfaceC994470bsQ
    public final String getChannelName() {
        return "nearby";
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/container/full/NearByFullScreenFragment";
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "NearByFullScreenFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC994470bsQ
    public final boolean l3() {
        return true;
    }

    @Override // X.C140Z
    public final BaseListFragmentPanel HV() {
        return this.L;
    }

    @Override // X.C140Z, X.InterfaceC1681770tky
    public final IBaseListFragmentPanel Ll() {
        return this.L;
    }

    @Override // X.InterfaceC928370a9o
    public final void onLoadMore() {
        aW();
    }

    @Override // X.InterfaceC1681770tky
    public final IFeedViewHolder getViewHolder() {
        return this.L.getCurFeedViewHolder();
    }

    public static final class Companion {

        public static final class LaunchParams implements Parcelable {
            public static final Parcelable.Creator<LaunchParams> CREATOR = new Parcelable.Creator<LaunchParams>() { // from class: X.0c0Z
                @Override // android.os.Parcelable.Creator
                public final NearByFullScreenFragment.Companion.LaunchParams[] newArray(int i) {
                    return new NearByFullScreenFragment.Companion.LaunchParams[i];
                }

                @Override // android.os.Parcelable.Creator
                public final NearByFullScreenFragment.Companion.LaunchParams createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new NearByFullScreenFragment.Companion.LaunchParams((NearbyPageType) parcel.readParcelable(NearByFullScreenFragment.Companion.LaunchParams.class.getClassLoader()));
                }
            };
            public final NearbyPageType a;

            public LaunchParams() {
                this(0);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int i) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeParcelable(this.a, i);
            }

            public final int hashCode() {
                return Objects.hash(this.a);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("NearByFullScreenFragment$Companion$LaunchParams:%s", this.a);
            }

            public /* synthetic */ LaunchParams(int i) {
                this(NearbyPageType.TAB_NEARBY);
            }

            public LaunchParams(NearbyPageType pageStyle) {
                Intrinsics.checkNotNullParameter(pageStyle, "pageStyle");
                this.a = pageStyle;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof LaunchParams)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((LaunchParams) obj).a}, new Object[]{this.a});
            }
        }
    }

    @Override // X.C140Z
    public final boolean CV() {
        DmtStatusView dmtStatusView = this.q;
        if (dmtStatusView != null && dmtStatusView.getParent() == this.l) {
            return false;
        }
        return true;
    }

    @Override // X.C140Z
    public final boolean NV() {
        C1004220c89 c1004220c89 = this.N;
        if (c1004220c89 != null) {
            c1004220c89.d = true;
        }
        aW();
        return true;
    }

    public final C990460blx XV() {
        return (C990460blx) this.y.getValue();
    }

    public final NearbyContainerViewModel YV() {
        NearbyContainerViewModel nearbyContainerViewModel = this.w;
        if (nearbyContainerViewModel != null) {
            return nearbyContainerViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("nearbyContainerVM");
        return null;
    }

    @Override // X.InterfaceC989190bju
    public final NearbyHalfDialogManager fj() {
        return (NearbyHalfDialogManager) this.f9273J.getValue();
    }

    @Override // X.InterfaceC989190bju
    public final CityChangeHandler gp() {
        return (CityChangeHandler) this.K.getValue();
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.L.onDestroyView();
        C1004220c89 c1004220c89 = this.N;
        if (c1004220c89 != null) {
            c1004220c89.unBindView();
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C19353610gt.LIZIZ("homepage_fresh");
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        cW(INearbyFragment.Origin.ON_RESUME_STOP);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (isHidden()) {
            return;
        }
        dW(INearbyFragment.Origin.ON_RESUME_STOP);
    }

    @Override // X.C140Z
    public final void KV() {
        this.L.LLZILL().LIZ();
        EventBusWrapper.post(new C20222813xn("NEARBY"));
    }

    public final C999580c0f ZV() {
        C999580c0f c999580c0f = this.f9274O;
        if (c999580c0f == null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                this.f9274O = C994620bsf.LIZ(activity);
            }
            return this.f9274O;
        }
        return c999580c0f;
    }

    @Override // X.InterfaceC994470bsQ
    public final boolean isDarkMode() {
        NearbyFullThemeManager.ThemeMode themeMode = NearbyFullThemeManager.LIZ;
        MutableLiveData<String> mutableLiveData = NearbyFullThemeManager.LIZIZ;
        String value = mutableLiveData.getValue();
        if (value == null || value.length() == 0) {
            return true;
        }
        return Intrinsics.areEqual(mutableLiveData.getValue(), "white");
    }

    @Override // X.InterfaceC1700890uFo
    public final void onHide() throws IllegalAccessException, InstantiationException {
        if (this.R) {
            eW();
        }
        C999870c18.LIZ(new C999850c16("__pageHide", this.S));
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        MutableLiveData<Integer> mutableLiveData;
        super.onStart();
        C999310c0E c999310c0E = this.L.l4;
        if (c999310c0E != null && (mutableLiveData = c999310c0E.k) != null) {
            mutableLiveData.setValue(1);
        }
        C981540bXZ c981540bXZ = this.D;
        c981540bXZ.getClass();
        EventBusWrapper.register(c981540bXZ);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        sparseArrayRegisterComponents.append(C1012910cMA.LIZJ, this.L);
        return sparseArrayRegisterComponents;
    }

    @Override // X.C140Z
    /* renamed from: WV, reason: merged with bridge method [inline-methods] */
    public final C1004220c89 GV() {
        C1004220c89 c1004220c89;
        C999580c0f c999580c0fZV;
        if (this.N == null) {
            if (getActivity() == null || (c999580c0fZV = ZV()) == null || (c1004220c89 = c999580c0fZV.d) == null) {
                c1004220c89 = new C1004220c89("nearby_full");
            }
            this.N = c1004220c89;
        }
        return this.N;
    }

    public final void jW() {
        Resources resources;
        Unit unit;
        Context context = getContext();
        if (context != null && (resources = context.getResources()) != null) {
            try {
                IScreenSizeView iScreenSizeView = this.f9275X;
                if (iScreenSizeView != null) {
                    iScreenSizeView.setUseScreenHeight(resources.getDimensionPixelSize(R.dimen.__res_0x7f07070c));
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.con.ful2.nea60", "uloav", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // X.C140Z, X.InterfaceC1700890uFo
    public final void onShow() {
        T t2;
        DmtStatusView dmtStatusViewLJI;
        C1004220c89 c1004220c89 = this.N;
        boolean z = true;
        if (c1004220c89 == null || (((t2 = c1004220c89.mModel) != 0 && ((AbstractC1023460cdB) t2).isHasMore()) || (dmtStatusViewLJI = this.l.LJI(false)) == null || !dmtStatusViewLJI.isShowingEmpty())) {
            z = false;
        }
        this.R = z;
        C999870c18.LIZ(new C999850c16("__pageShow", this.S));
    }

    public final void TV() {
        int i = this.e;
        Lazy lazy = NearbyUtils.LIZ;
        C1004280c8F c1004280c8F = new C1004280c8F(4, i, 2, 3, 0, 1, this.Q, null, YV().getFeedSwitchPullType(), 64416);
        SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(TokenCert.Companion.with("bpea-nearby_fullscreen_loadmore_trytolocate_getcache_first"), null);
        C1004220c89 c1004220c89 = this.N;
        if (c1004220c89 != null) {
            c1004220c89.sendRequest(4, c1004280c8F);
        }
        C999870c18.LIZ(new C999850c16("__loadMore", this.S));
    }

    public final void eW() throws IllegalAccessException, InstantiationException {
        String str;
        T t2;
        T t3;
        C1004220c89 c1004220c89 = this.N;
        if (c1004220c89 != null) {
            T t4 = c1004220c89.mModel;
            if (t4 == 0) {
                str = "";
            } else {
                str = ((C1008340cEn) t4).k;
            }
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                String str2 = this.Q;
                if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                    C1004220c89 c1004220c892 = this.N;
                    if (c1004220c892 != null && (t3 = c1004220c892.mModel) != 0) {
                        ((C1008340cEn) t3).k = null;
                    }
                    DmtToast.makeNeutralToast(getContext(), str).show();
                    C995490bu4.LIZLLL("resetSelectedTags", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "all")));
                    C999310c0E c999310c0E = this.L.l4;
                    if (c999310c0E != null) {
                        c999310c0E.y1.setValue(new C998630bz8("", false));
                        c999310c0E.C1.setValue(new C998620bz7(null, true));
                    }
                    Schedulers.io().scheduleDirect(new Runnable() { // from class: X.01hA
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1002310c54.LIZJ("show_fresh_screening_popup", MapsKt__MapsKt.emptyMap());
                        }
                    });
                    return;
                }
                C1004220c89 c1004220c893 = this.N;
                if (c1004220c893 != null && (t2 = c1004220c893.mModel) != 0) {
                    ((C1008340cEn) t2).k = null;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int hW() {
        /*
            r7 = this;
            T extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter r3 = r7.r
            r6 = 0
            if (r3 == 0) goto L5d
            T extends X.0G80 r0 = r3.mModel     // Catch: java.lang.Throwable -> L4f
            X.0cEn r0 = (X.C1008340cEn) r0     // Catch: java.lang.Throwable -> L4f
            java.util.List r0 = r0.getItems()     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L5f
            T extends X.0G80 r0 = r3.mModel     // Catch: java.lang.Throwable -> L4f
            X.0cEn r0 = (X.C1008340cEn) r0     // Catch: java.lang.Throwable -> L4f
            java.util.List r0 = r0.getItems()     // Catch: java.lang.Throwable -> L4f
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L4f
            int r2 = r0 + (-1)
            r5 = 0
        L1e:
            if (r2 < 0) goto L60
            T extends X.0G80 r0 = r3.mModel     // Catch: java.lang.Throwable -> L4d
            X.0cEn r0 = (X.C1008340cEn) r0     // Catch: java.lang.Throwable -> L4d
            java.util.List r0 = r0.getItems()     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L4d
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0     // Catch: java.lang.Throwable -> L4d
            if (r0 == 0) goto L60
            boolean r0 = r0.isNearbyVideoSelect     // Catch: java.lang.Throwable -> L4d
            if (r0 != 0) goto L60
            T extends X.0G80 r0 = r3.mModel     // Catch: java.lang.Throwable -> L4d
            r1 = r0
            X.0cEn r1 = (X.C1008340cEn) r1     // Catch: java.lang.Throwable -> L4d
            X.0cEn r0 = (X.C1008340cEn) r0     // Catch: java.lang.Throwable -> L4d
            java.util.List r0 = r0.getItems()     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L4d
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0     // Catch: java.lang.Throwable -> L4d
            r1.deleteItem(r0)     // Catch: java.lang.Throwable -> L4d
            int r5 = r5 + 1
            int r2 = r2 + (-1)
            goto L1e
        L4d:
            r4 = move-exception
            goto L51
        L4f:
            r4 = move-exception
            r5 = 0
        L51:
            java.lang.String r3 = "c.s.a.u.aw.bi.fu.pre6.nea8"
            java.lang.String r2 = "delunselaw"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            goto L60
        L5d:
            r2 = 0
            goto L64
        L5f:
            r5 = 0
        L60:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
        L64:
            r7.aW()
            X.0c89 r1 = r7.N
            if (r1 == 0) goto L6e
            r0 = 1
            r1.l = r0
        L6e:
            if (r2 == 0) goto L74
            int r6 = r2.intValue()
        L74:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.container.full.NearByFullScreenFragment.hW():int");
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        FragmentManager fragmentManager;
        MutableLiveData<Integer> mutableLiveData;
        super.onDestroy();
        C999310c0E c999310c0E = this.L.l4;
        if (c999310c0E != null && (mutableLiveData = c999310c0E.k) != null) {
            mutableLiveData.setValue(4);
        }
        String scene = this.S;
        Intrinsics.checkNotNullParameter(scene, "scene");
        FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacksRemove = C999560c0d.LIZ.remove(scene);
        if (fragmentLifecycleCallbacksRemove != null && (fragmentManager = getFragmentManager()) != null) {
            fragmentManager.unregisterFragmentLifecycleCallbacks(fragmentLifecycleCallbacksRemove);
        }
        String scene2 = this.S;
        NearbyFullScreenFragmentPanel fragment = this.L;
        Intrinsics.checkNotNullParameter(scene2, "scene");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Map<String, C999840c15> map = C999560c0d.LIZIZ;
        C999840c15 c999840c15 = (C999840c15) ((LinkedHashMap) map).get(scene2);
        if (c999840c15 != null && Intrinsics.areEqual(c999840c15.LIZIZ, fragment)) {
            EventBusWrapper.unregister(c999840c15);
            map.remove(scene2);
        }
        if (!this.W.isDisposed()) {
            this.W.dispose();
        }
    }

    public NearByFullScreenFragment() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 336));
        this.z = lazy;
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 335));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 333));
        this.D = new C981540bXZ();
        C989600bkZ c989600bkZ = new C989600bkZ(NearbyFeedStyle.FULL, NearbyPageType.TAB_NEARBY);
        this.I = c989600bkZ;
        this.f9273J = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 337));
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 332));
        this.L = new NearbyFullScreenFragmentPanel(c989600bkZ, (C1007020cCf) lazy.getValue());
        this.S = "nearby";
        this.V = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 338));
        this.W = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 332), 48));
    }

    @Override // X.InterfaceC989490bkO
    public final void wU() {
        C999050bzo enterBubble;
        Boolean boolValueOf;
        ITopTabAbility topTabAbility;
        NearbyOpenSubPageHandler subPage;
        fj().LJIIIZ();
        C972480bIx c972480bIx = NewNearbyUndertakeManager.Companion;
        NearbyPageType nearbyPageType = this.v;
        NearbyPageType nearbyPageType2 = null;
        if (nearbyPageType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nearbyPageType");
            nearbyPageType = null;
        }
        c972480bIx.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
        if (newNearbyUndertakeManagerLIZ != null && (subPage = newNearbyUndertakeManagerLIZ.getSubPage()) != null) {
            NearbyPageType nearbyPageType3 = this.v;
            if (nearbyPageType3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nearbyPageType");
                nearbyPageType3 = null;
            }
            subPage.LJ(nearbyPageType3, true, false);
        }
        boolean z = GrouponTabMovingReminder.LJII;
        NearbyFullScreenFragmentPanel requestor = this.L;
        Intrinsics.checkNotNullParameter(requestor, "requestor");
        if (C998980bzh.LJFF() && !GrouponTabMovingReminder.LJIIJJI) {
            ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
            if (topTabAbility2 != null) {
                boolValueOf = Boolean.valueOf(topTabAbility2.tabViewCompletedShow("homepage_groupon"));
            } else {
                boolValueOf = null;
            }
            if (!C547560LSt.LIZLLL(boolValueOf, false) && (topTabAbility = EzHomePage.getTopTabAbility()) != null) {
                topTabAbility.scrollToShowTabWhenItHide("homepage_groupon");
            }
        }
        if (GrouponTabMovingReminder.LJIIIIZZ) {
            GrouponTabMovingReminder.LJIIIIZZ = false;
            requestor.LJLLL(false);
        }
        GrouponTabMovingReminder.LJIIJJI = true;
        NearbyPageType nearbyPageType4 = this.v;
        if (nearbyPageType4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nearbyPageType");
        } else {
            nearbyPageType2 = nearbyPageType4;
        }
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ2 = C972480bIx.LIZ(nearbyPageType2);
        if (newNearbyUndertakeManagerLIZ2 != null && (enterBubble = newNearbyUndertakeManagerLIZ2.getEnterBubble()) != null) {
            enterBubble.LIZ();
        }
    }

    @Override // X.C140Z, X.InterfaceC1964307fy
    public final C083V FR(String str) {
        deleteItem(str);
        return null;
    }

    @Override // X.C140Z, X.C1B2O
    public final boolean nf(boolean z) {
        if (z) {
            C998760bzL.LJ = 5;
        }
        return UV(this, z, false, false, 14);
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            RV(c1690660tzJ);
        } else {
            C822060W6n.LIZ(NearByFullScreenFragment.class.getSimpleName());
            RV(c1690660tzJ);
        }
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            SV(c1690660tzJ);
        } else {
            C822060W6n.LIZIZ(NearByFullScreenFragment.class.getSimpleName());
            SV(c1690660tzJ);
        }
    }

    public final void gW(boolean z) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        if (!NetworkUtils.isNetworkAvailable(context)) {
            return;
        }
        NearbyPageType nearbyPageType = this.v;
        if (nearbyPageType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nearbyPageType");
            nearbyPageType = null;
        }
        C993830brO.LIZ(nearbyPageType);
        this.L.LJLLL(z);
    }

    @Override // X.InterfaceC989190bju, com.ss.android.ugc.aweme.container.common.fragment.INearbyFragment
    public void onChangeCityEvent(C995390btu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        NearbyPageType nearbyPageType = event.LJFF;
        NearbyPageType nearbyPageType2 = this.v;
        if (nearbyPageType2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nearbyPageType");
            nearbyPageType2 = null;
        }
        if (nearbyPageType != nearbyPageType2) {
            return;
        }
        if (event.LIZJ && !event.LIZIZ) {
            C995350btq c995350btq = this.L.F4;
            c995350btq.LIZJ.clear();
            c995350btq.LIZ = false;
        }
        boolean z = event.LIZJ;
        C999350c0I c999350c0I = (C999350c0I) this.B.getValue();
        c999350c0I.b = c999350c0I.Zk1();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        NearbyFullScreenSkyLightManager nearbyFullScreenSkyLightManager;
        NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV2;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel = this.L;
        if (nearbyFullScreenFragmentPanel != null && (nearbyFullScreenSkyLightManager = nearbyFullScreenFragmentPanel.k4) != null && (nearbySkylightDiamondPresenterV2 = nearbyFullScreenSkyLightManager.LJIILJJIL) != null) {
            nearbySkylightDiamondPresenterV2.LJJIII.LJ = ApplicationHolder.getResources().getDisplayMetrics().widthPixels;
            C992410bp6 c992410bp6 = nearbySkylightDiamondPresenterV2.LJJIFFI;
            if (c992410bp6 != null) {
                nearbySkylightDiamondPresenterV2.LJIILL(c992410bp6);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            XV().LJ();
            if (getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                dW(INearbyFragment.Origin.ON_SHOW_HIDE);
                return;
            }
            return;
        }
        XV().LJFF();
        cW(INearbyFragment.Origin.ON_SHOW_HIDE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    @Override // X.InterfaceC989190bju, com.ss.android.ugc.aweme.container.common.fragment.INearbyFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onNearbyTabRefreshEvent(X.C994460bsP r5) {
        /*
            r4 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            T extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter r0 = r4.r
            r3 = 0
            if (r0 == 0) goto L24
            boolean r1 = r0.isLoading()
            r0 = 1
            if (r1 != r0) goto L24
        L11:
            r2 = 4
            if (r0 == 0) goto L26
            java.lang.String r1 = "NFullScreenFragment"
            java.lang.String r0 = "receive NearbyTabRefreshEvent,but current is loading"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r2, r1, r0)
            T extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter r0 = r4.r
            X.0c89 r0 = (X.C1004220c89) r0
            if (r0 == 0) goto L23
            r0.f2784m = r5
        L23:
            return
        L24:
            r0 = 0
            goto L11
        L26:
            boolean r1 = r5.LIZLLL
            boolean r0 = r5.LIZ
            UV(r4, r3, r1, r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.container.full.NearByFullScreenFragment.onNearbyTabRefreshEvent(X.0bsP):void");
    }

    public final void RV(C1690660tzJ c1690660tzJ) {
        MutableLiveData<Integer> mutableLiveData;
        SceneContextTracker.pop(SceneContextTracker.push(this, "handlePauseP", "fragment"));
        CrashlyticsWrapper.log("NFullScreenFragment", "handlePauseP");
        XV().LIZ();
        NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel = this.L;
        if (nearbyFullScreenFragmentPanel != null) {
            nearbyFullScreenFragmentPanel.handlePauseP(c1690660tzJ);
        }
        if (c1690660tzJ != null && (c1690660tzJ.LIZ == 3 || c1690660tzJ.LIZ == 4 || c1690660tzJ.LIZ == 5)) {
            NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel2 = this.L;
            if (nearbyFullScreenFragmentPanel2 != null) {
                RunnableC1160504Zc runnableC1160504Zc = nearbyFullScreenFragmentPanel2.S4;
                if (runnableC1160504Zc != null) {
                    runnableC1160504Zc.run();
                }
                nearbyFullScreenFragmentPanel2.S4 = null;
                nearbyFullScreenFragmentPanel2.c5.clear();
            }
            NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel3 = this.L;
            if (nearbyFullScreenFragmentPanel3 != null) {
                nearbyFullScreenFragmentPanel3.handlePauseP(c1690660tzJ);
            }
        }
        C999310c0E c999310c0E = this.L.l4;
        if (c999310c0E != null && (mutableLiveData = c999310c0E.k) != null) {
            mutableLiveData.setValue(9);
        }
        this.D.LIZ(c1690660tzJ);
        ((C990590bmA) this.V.getValue()).LIZIZ(c1690660tzJ);
    }

    public final void SV(C1690660tzJ c1690660tzJ) {
        boolean z;
        View view;
        String str;
        String str2;
        SceneContextTracker.pop(SceneContextTracker.push(this, "handleResumeP", "fragment"));
        CrashlyticsWrapper.log("NFullScreenFragment", "handleResumeP");
        XV().LIZLLL();
        NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel = this.L;
        if (nearbyFullScreenFragmentPanel != null) {
            nearbyFullScreenFragmentPanel.handleResumeP(c1690660tzJ);
        }
        if (c1690660tzJ != null && c1690660tzJ.LIZ == 3) {
            z = true;
        } else {
            z = false;
        }
        NearbyPageType nearbyPageType = null;
        if ((z || (c1690660tzJ != null && (c1690660tzJ.LIZ == 4 || c1690660tzJ.LIZ == 5))) && (view = getView()) != null) {
            NearbyPageType nearbyPageType2 = this.v;
            if (nearbyPageType2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nearbyPageType");
                nearbyPageType2 = null;
            }
            C980510bVu c980510bVu = this.Z;
            if (c980510bVu != null) {
                str = c980510bVu.LIZ;
                str2 = c980510bVu.LIZIZ;
            } else {
                str = null;
                str2 = null;
            }
            C994330bsC.LJFF(nearbyPageType2, str, str2, view);
        }
        this.D.LIZ(c1690660tzJ);
        ((C990590bmA) this.V.getValue()).LIZJ();
        NearbyPageType nearbyPageType3 = this.v;
        if (nearbyPageType3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nearbyPageType");
        } else {
            nearbyPageType = nearbyPageType3;
        }
        C1000010c1M.LIZ(nearbyPageType);
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        MutableLiveData<Integer> mutableLiveData;
        super.handlePageStop(z);
        CrashlyticsWrapper.log("NFullScreenFragment", "handlePageStop");
        EventBusWrapper.post(new C1679660thZ(2, this.L.getCurrentAweme(), this.L));
        EventBusWrapper.post(new C1384070m0o(2, this.L.getCurrentAweme()));
        this.L.handlePageStop(z);
        this.L.LLLJ();
        C999310c0E c999310c0E = this.L.l4;
        if (c999310c0E != null && (mutableLiveData = c999310c0E.k) != null) {
            mutableLiveData.setValue(6);
        }
        BtmSDK.INSTANCE.onPageHide((Object) this, Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        C999310c0E c999310c0E;
        super.onActivityCreated(bundle);
        C980510bVu c980510bVu = this.f9276Y;
        if (c980510bVu != null && (c999310c0E = this.L.l4) != null) {
            c999310c0E.q = c980510bVu;
        }
        this.f9276Y = null;
        ((C999350c0I) this.B.getValue()).d.observe(XV(), new C05KR(new ALambdaS907S0100000_23(this, 333)));
        YV().getSwitchFeedStyleLD().observe(XV(), new C05KR(new ALambdaS907S0100000_23(this, 334)));
        XV().c.addObserver(new C990780bmT(this));
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        String str;
        if (!z) {
            if (isViewValid()) {
                C19353610gt.LIZIZ("homepage_fresh");
            }
        } else {
            NearbyFeedFMPManager nearbyFeedFMPManager = NearbyFeedFMPManager.LIZ;
            if (NearbyFeedFMPManager.LJIILIIL) {
                NearbyFeedFMPManager.LJIILIIL = false;
                long jCurrentTimeMillis = System.currentTimeMillis();
                NearbyFeedFMPManager.LJIILJJIL = true;
                NearbyFeedFMPManager.LJFF = jCurrentTimeMillis;
                C990180blV c990180blVLIZJ = NearbyFeedFMPManager.LIZJ();
                boolean z2 = NearbyFeedFMPManager.LJIILL;
                c990180blVLIZJ.getClass();
                if (z2) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                c990180blVLIZJ.LIZIZ("is_pre_request", str, NearbyMonitorParameterType.METRIC);
                Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0blT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (NearbyFeedFMPManager.LJIJJLI > 0 && NearbyFeedFMPManager.LJFF > 0) {
                            NearbyFeedFMPManager nearbyFeedFMPManager2 = NearbyFeedFMPManager.LIZ;
                            if (NearbyFeedFMPManager.LJIILLIIL > 0) {
                                String str2 = "0";
                                NearbyFeedFMPManager.LIZIZ().LIZIZ("is_social_settings_get", "0", NearbyMonitorParameterType.METRIC);
                                if (NearbyFeedFMPManager.LJJ) {
                                    NearbyFeedFMPManager.LIZIZ().LIZIZ("is_preload_task_run", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                                    long j = NearbyFeedFMPManager.LJIL - NearbyFeedFMPManager.LJIJJLI;
                                    long j2 = NearbyFeedFMPManager.LJIILLIIL - NearbyFeedFMPManager.LJIL;
                                    NearbyFeedFMPManager.LIZIZ().LIZIZ("preload_task_start_time", String.valueOf(j), NearbyMonitorParameterType.METRIC);
                                    NearbyFeedFMPManager.LIZIZ().LIZIZ("preload_task_running_time", String.valueOf(j2), NearbyMonitorParameterType.METRIC);
                                } else {
                                    NearbyFeedFMPManager.LIZIZ().LIZIZ("is_preload_task_run", "0", NearbyMonitorParameterType.METRIC);
                                }
                                long j3 = NearbyFeedFMPManager.LJFF - NearbyFeedFMPManager.LJIJJLI;
                                long j4 = NearbyFeedFMPManager.LJIILLIIL - NearbyFeedFMPManager.LJIJJLI;
                                NearbyFeedFMPManager.LIZIZ().LIZIZ("enter_time", String.valueOf(j3), NearbyMonitorParameterType.METRIC);
                                NearbyFeedFMPManager.LIZIZ().LIZIZ("create_time", String.valueOf(j4), NearbyMonitorParameterType.METRIC);
                                NearbyFeedFMPManager.LIZIZ().LIZIZ("l3_change_times", String.valueOf(NearbyFeedFMPManager.LJIIIZ), NearbyMonitorParameterType.METRIC);
                                if (NearbyFeedFMPManager.LJIIJ > 0) {
                                    NearbyFeedFMPManager.LIZIZ().LIZIZ("first_l3_change_time", String.valueOf(NearbyFeedFMPManager.LJIIJ - NearbyFeedFMPManager.LJIJJLI), NearbyMonitorParameterType.METRIC);
                                }
                                NearbyFeedFMPManager.LIZIZ().LIZIZ("has_report_location", String.valueOf(NearbyFeedFMPManager.LJIIJJI), NearbyMonitorParameterType.METRIC);
                                NearbyFeedFMPManager.LIZIZ().LIZIZ("first_report_location_time", String.valueOf(NearbyFeedFMPManager.LJIIL - NearbyFeedFMPManager.LJIJJLI), NearbyMonitorParameterType.METRIC);
                                C978470bSc c978470bScLIZIZ = NearbyFeedFMPManager.LIZIZ();
                                if (C994500bsT.LIZ()) {
                                    str2 = ProfileManager.VERSION;
                                }
                                c978470bScLIZIZ.LIZIZ("dual", str2, NearbyMonitorParameterType.METRIC);
                                NearbyFeedFMPManager.LIZIZ().LIZIZ("is_switch", C987580bhJ.LIZ(NearbyFeedFMPManager.LJIIIIZZ), NearbyMonitorParameterType.METRIC);
                                NearbyFeedFMPManager.LIZIZ().LJ();
                            }
                        }
                    }
                });
            } else {
                C999350c0I c999350c0I = (C999350c0I) this.B.getValue();
                c999350c0I.a = c999350c0I.Yk1();
            }
            if (NearbyTabMonitorManager.LIZIZ) {
                NearbyTabMonitorManager.LIZIZ = false;
                NearbyTabMonitorManager.LJFF(2, "", "");
                NearbyTabMonitorManager.LJI();
            }
        }
        super.setUserVisibleHint(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUserVisibleHint ; isVisibleToUser : ");
        sb.append(z);
        CrashlyticsWrapper.log("NFullScreenFragment", StringBuilderCache.release(sb));
        this.L.setUserVisibleHint(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C140Z
    public final DmtStatusView EV(Context context) {
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        DmtStatusView dmtStatusView = new DmtStatusView(context2);
        C1000540c2D c1000540c2D = new C1000540c2D(getContext());
        this.M = c1000540c2D;
        Boolean bool = Boolean.TRUE;
        c1000540c2D.setForceDarkTheme(bool);
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 1825);
        FeedNetworkStateManager.LIZ.getClass();
        ACListenerS62S0100000_25 aCListenerS62S0100000_25LJFF = FeedNetworkStateManager.LJFF(aCListenerS40S0100000_2);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        builder.placeHolderDrawable(ThemeHelperProxy.LIZ(context));
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        ButtonStyle buttonStyle = ButtonStyle.BORDER;
        Intrinsics.checkNotNull(aCListenerS62S0100000_25LJFF);
        builder.button(buttonStyle, R.string.__res_0x7f11b495, aCListenerS62S0100000_25LJFF);
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
        builderCreateDefaultBuilder.setEmptyView(this.M);
        builderCreateDefaultBuilder.setColorMode(1);
        if (SeekBarBufferBlockTypeExperiment.LIZ()) {
            Context context3 = getContext();
            Intrinsics.checkNotNull(context3);
            builderCreateDefaultBuilder.setErrorView(C1501805nZ.LIZ(context3, aCListenerS40S0100000_2));
        } else {
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        }
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        Context context4 = getContext();
        Intrinsics.checkNotNull(context4);
        dmtStatusView.setUseScreenHeight(context4.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c));
        dmtStatusView.setForceDarkTheme(bool);
        View statusView = dmtStatusView.getStatusView(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(statusView, new View.OnClickListener() { // from class: X.04gW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1203304gW.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1203304gW viewOnClickListenerC1203304gW, View view) {
                String simpleName;
                viewOnClickListenerC1203304gW.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1203304gW.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con.ful2.NearByFullScreenFragment$createDmtStatusView$1", "com_ss_android_ugc_aweme_container_full_NearByFullScreenFragment$createDmtStatusView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (statusView instanceof IScreenSizeView) {
            this.f9275X = (IScreenSizeView) statusView;
        }
        return dmtStatusView;
    }

    public final void cW(INearbyFragment.Origin origin) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(origin, "origin");
        if (!isHidden() && getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNearbyResume ; origin : ");
            sb.append(origin);
            CrashlyticsWrapper.log("NFullScreenFragment", StringBuilderCache.release(sb));
            RunnableC999500c0X runnableC999500c0X = this.U;
            if (runnableC999500c0X != null) {
                runnableC999500c0X.run();
            }
            C999310c0E c999310c0E = this.L.l4;
            if (c999310c0E != null && (mutableLiveData = c999310c0E.k) != null) {
                mutableLiveData.setValue(3);
            }
            NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel = this.L;
            nearbyFullScreenFragmentPanel.getClass();
            C1006130cBE.LJ(nearbyFullScreenFragmentPanel.getActivity(), nearbyFullScreenFragmentPanel.d5);
            C1000430c22 c1000430c22LLZL = nearbyFullScreenFragmentPanel.LLZL();
            if (c1000430c22LLZL != null) {
                Activity activity = nearbyFullScreenFragmentPanel.getActivity();
                Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
                c1000430c22LLZL.LIZJ(activity, "from_on_resume");
            }
            if (nearbyFullScreenFragmentPanel.getUserVisibleHint()) {
                C999320c0F c999320c0F = nearbyFullScreenFragmentPanel.M4;
                if (c999320c0F.LIZIZ > 0) {
                    c999320c0F.LIZ(SystemClock.elapsedRealtime() - c999320c0F.LIZIZ);
                }
                c999320c0F.LIZIZ = 0L;
            }
            boolean z = C993700brB.LIZJ;
            C993700brB.LIZ = System.currentTimeMillis();
            C981540bXZ c981540bXZ = this.D;
            c981540bXZ.getClass();
            Log.INSTANCE.d("NearbyFullRecognition", "resume");
            if (c981540bXZ.LIZJ) {
                if (c981540bXZ.LIZIZ) {
                    c981540bXZ.LIZIZ = false;
                } else {
                    c981540bXZ.LIZIZ(new C1690660tzJ(1, 2, 0));
                }
            }
        }
    }

    public final void dW(INearbyFragment.Origin origin) {
        Aweme item;
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(origin, "origin");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNearbyStop ; origin : ");
        sb.append(origin);
        CrashlyticsWrapper.log("NFullScreenFragment", StringBuilderCache.release(sb));
        C999310c0E c999310c0E = this.L.l4;
        if (c999310c0E != null && (mutableLiveData = c999310c0E.k) != null) {
            mutableLiveData.setValue(2);
        }
        NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel = this.L;
        nearbyFullScreenFragmentPanel.getClass();
        C999990c1K.LIZ = false;
        nearbyFullScreenFragmentPanel.LLZILL().onStop();
        if (nearbyFullScreenFragmentPanel.getUserVisibleHint()) {
            C999320c0F c999320c0F = nearbyFullScreenFragmentPanel.M4;
            c999320c0F.getClass();
            c999320c0F.LIZIZ = SystemClock.elapsedRealtime();
        }
        if (origin == INearbyFragment.Origin.ON_RESUME_STOP) {
            NearbyFeedFMPManager nearbyFeedFMPManager = NearbyFeedFMPManager.LIZ;
            if (!NearbyFeedFMPManager.LJJII || !NearbyFeedFMPManager.LJJIFFI) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                InterruptedReason reason = InterruptedReason.JUMP_BACKGROUND;
                AbstractFeedAdapter abstractFeedAdapter = nearbyFullScreenFragmentPanel.mAdapter;
                if (abstractFeedAdapter != null) {
                    item = abstractFeedAdapter.getItem(0);
                } else {
                    item = null;
                }
                Intrinsics.checkNotNullParameter(reason, "reason");
                NearbyFeedFMPManager.LJFF(jCurrentTimeMillis, reason, item);
                NearbyFeedFMPManager.LJI(jCurrentTimeMillis, reason.getValue());
            }
        }
        C981540bXZ c981540bXZ = this.D;
        c981540bXZ.getClass();
        EventBusWrapper.unregister(c981540bXZ);
        Log log = Log.INSTANCE;
        log.d("NearbyFullRecognition", "stop");
        if (c981540bXZ.LIZJ) {
            C1690660tzJ c1690660tzJ = new C1690660tzJ(1, 2, 0);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("page pause:");
            sb2.append(Integer.valueOf(c1690660tzJ.LIZ));
            log.d("NearbyFullRecognition", StringBuilderCache.release(sb2));
        }
    }

    @Override // X.C140Z, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String str;
        Companion.LaunchParams launchParams;
        super.onCreate(bundle);
        NearbyPageType nearbyPageType = this.v;
        InterfaceC20123613hn interfaceC20123613hn = null;
        if (nearbyPageType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nearbyPageType");
            nearbyPageType = null;
        }
        C993790brK c993790brKLJIIL = C989900bl3.LJIIL(nearbyPageType);
        if (c993790brKLJIIL != null) {
            str = c993790brKLJIIL.LJJJJJL;
        } else {
            str = null;
        }
        C1008860cFd.LJIILL(this, "a2552.b15297", str);
        Bundle arguments = getArguments();
        int i = 0;
        if (arguments == null || (launchParams = (Companion.LaunchParams) arguments.getParcelable("nearby_full_launch_params")) == null) {
            launchParams = new Companion.LaunchParams(i);
        }
        if (this.x != null) {
            NearbyPageType nearbyPageType2 = launchParams.a;
            C990460blx c990460blxXV = XV();
            InterfaceC1002600c5X interfaceC1002600c5X = this.x;
            if (interfaceC1002600c5X == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerAbility");
                interfaceC1002600c5X = null;
            }
            this.A = new C999550c0c(nearbyPageType2, this, c990460blxXV, interfaceC1002600c5X, YV());
            C990610bmC c990610bmC = (C990610bmC) this.C.getValue();
            InterfaceC1002600c5X interfaceC1002600c5X2 = this.x;
            if (interfaceC1002600c5X2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerAbility");
                interfaceC1002600c5X2 = null;
            }
            boolean zLJ = interfaceC1002600c5X2.LIZJ().LJ();
            C999550c0c fullContext = this.A;
            if (fullContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fullContext");
                fullContext = null;
            }
            c990610bmC.getClass();
            Intrinsics.checkNotNullParameter(fullContext, "fullContext");
            C988020bi1 c988020bi1 = new C988020bi1(fullContext.LIZ);
            c990610bmC.a = c988020bi1;
            c988020bi1.LIZ = zLJ;
            NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel = this.L;
            C999550c0c c999550c0c = this.A;
            if (c999550c0c == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fullContext");
                c999550c0c = null;
            }
            nearbyFullScreenFragmentPanel.getClass();
            Intrinsics.checkNotNullParameter(c999550c0c, "<set-?>");
            nearbyFullScreenFragmentPanel.u2 = c999550c0c;
        }
        NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel2 = this.L;
        NearbyHalfDialogManager nearbyHalfDialogManagerFj = fj();
        nearbyFullScreenFragmentPanel2.getClass();
        Intrinsics.checkNotNullParameter(nearbyHalfDialogManagerFj, "<set-?>");
        nearbyFullScreenFragmentPanel2.v2 = nearbyHalfDialogManagerFj;
        InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ("homepage_fresh");
        if (!interfaceC20123613hnLIZJ.isValid()) {
            InterfaceC20123613hn interfaceC20123613hnLIZLLL = C19353610gt.LIZLLL(C985403mT.LIZIZ("homepage_fresh", true), "homepage_fresh");
            if (interfaceC20123613hnLIZLLL != null) {
                interfaceC20123613hnLIZLLL.LIZJ(1, "is_on_create");
                interfaceC20123613hn = interfaceC20123613hnLIZLLL;
            }
            interfaceC20123613hnLIZJ = interfaceC20123613hn;
        }
        if (this.H0 != null && interfaceC20123613hnLIZJ != null) {
            interfaceC20123613hnLIZJ.LIZJ(1, "is_multi_tab");
        }
        NearbyFeedFMPManager nearbyFeedFMPManager = NearbyFeedFMPManager.LIZ;
        NearbyFeedFMPManager.LJIIIIZZ = YV().getHasTriggerFeedStyleSwitch();
        NearbyFeedFMPManager.LJIILLIIL = System.currentTimeMillis();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c1  */
    @Override // X.C1B2O
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handlePageResume(boolean r8) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.container.full.NearByFullScreenFragment.handlePageResume(boolean):void");
    }

    @Override // X.InterfaceC1079350e5K
    public final InterfaceC1067450dm8 hQ0(String str, String str2) {
        IFeedViewHolder viewHolderByAwemeId;
        if (!TextUtils.equals(this.L.getEventType(), str) || (viewHolderByAwemeId = this.L.getViewHolderByAwemeId(str2)) == null) {
            return null;
        }
        return viewHolderByAwemeId.getTrackNode();
    }

    @Override // X.InterfaceC994470bsQ
    public final void s(String str, String str2) {
        C980510bVu c980510bVu = new C980510bVu();
        c980510bVu.LIZ = str;
        c980510bVu.LIZIZ = str2;
        NearbyPageType nearbyPageType = null;
        if (isAdded()) {
            C999310c0E c999310c0E = this.L.l4;
            if (c999310c0E != null) {
                c999310c0E.q = c980510bVu;
            }
            this.Z = c980510bVu;
            this.f9276Y = null;
        } else {
            this.f9276Y = c980510bVu;
        }
        boolean z = NearbyEnterStatusHelper.LIZLLL;
        NearbyPageType nearbyPageType2 = this.v;
        if (nearbyPageType2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nearbyPageType");
            nearbyPageType2 = null;
        }
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(nearbyPageType2);
        if (nearbyEnterStatusHelperLIZ != null) {
            if (str == null) {
                str = "";
            }
            nearbyEnterStatusHelperLIZ.LIZIZ = str;
            if (str2 == null) {
                str2 = "";
            }
            nearbyEnterStatusHelperLIZ.LIZJ = str2;
        }
        C998990bzi.LIZIZ(true);
        NearbyPageType nearbyPageType3 = this.v;
        if (nearbyPageType3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nearbyPageType");
        } else {
            nearbyPageType = nearbyPageType3;
        }
        C1000010c1M.LIZ(nearbyPageType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C999310c0E c999310c0E;
        MutableLiveData<C999260c09> mutableLiveData;
        NearbySkylightPullExtendLayout nearbySkylightPullExtendLayout;
        FeedSwipeRefreshLayout feedSwipeRefreshLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C972830bJW<DopDiamondTraceHelper> c972830bJW = DopDiamondTraceHelper.LJIIIIZZ;
        C999550c0c c999550c0c = this.A;
        if (c999550c0c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fullContext");
            c999550c0c = null;
        }
        DopDiamondTraceHelper dopDiamondTraceHelperLIZ = C989080bjj.LIZ(c999550c0c.LIZ);
        if (dopDiamondTraceHelperLIZ != null) {
            dopDiamondTraceHelperLIZ.LJFF("before_request");
        }
        if (this.N == null) {
            this.N = GV();
        }
        C1004220c89 c1004220c89 = this.N;
        if (c1004220c89 != null) {
            NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel = this.L;
            nearbyFullScreenFragmentPanel.getClass();
            C1004290c8G c1004290c8G = new C1004290c8G(nearbyFullScreenFragmentPanel, c1004220c89, 7);
            nearbyFullScreenFragmentPanel.T2 = c1004290c8G;
            EventBusWrapper.register(c1004290c8G);
            c1004290c8G.LJ.bindModel(c1004290c8G.LJFF);
            c1004290c8G.LJ.LJJ(new C1015360cQ7());
            NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel2 = this.L;
            c1004220c89.o = nearbyFullScreenFragmentPanel2;
            nearbyFullScreenFragmentPanel2.s4 = c1004220c89;
        }
        this.E = (NearbySkylightPullExtendLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ij2);
        DmtTextView dmtTextView = new DmtTextView(getContext());
        dmtTextView.setText(R.string.__res_0x7f11226e);
        dmtTextView.setGravity(17);
        dmtTextView.setTextSize(2, 13.0f);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.__res_0x7f060097));
        this.P = dmtTextView;
        this.l.setLoadMoreEmptyView(dmtTextView);
        xV();
        if (C8403039y.LIZIZ() && (feedSwipeRefreshLayout = this.o) != null) {
            feedSwipeRefreshLayout.setDistanceToTriggerSync(DoubleBallSwipeRefreshLayout.U);
        }
        this.o.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.0c1v
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                NearbyPageType nearbyPageType = this.a.v;
                if (nearbyPageType == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nearbyPageType");
                    nearbyPageType = null;
                }
                C994330bsC.LJIIJ(nearbyPageType, "slide_down", null);
                C998760bzL.LJ = 5;
                this.a.nf(false);
                C2208721BPv.LJII(this.a.L.getCurrentAweme(), "pull_down", "homepage_nearby", "slide");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("click_method", "slide");
                eventMapBuilderNewBuilder.appendParam("city_info", C16EO.LJI());
                eventMapBuilderNewBuilder.appendParam("display", "full");
                eventMapBuilderNewBuilder.appendParam("is_reshape", Boolean.FALSE);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("homepage_fresh_click", mapBuilder);
            }
        });
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C1318760kJT.Yk1(ViewModelProviders.of(activity), this);
        }
        NearbySkylightContainLinearLayout nearbySkylightContainLinearLayout = (NearbySkylightContainLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r2n);
        if (nearbySkylightContainLinearLayout != null) {
            nearbySkylightContainLinearLayout.setBackFromSecondPageRecognition(this.D);
        }
        this.F = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r0k);
        this.L.onViewCreated(view, bundle);
        this.L.LLLLLLZ(this);
        this.L.setCheckLoadMoreListener(this);
        this.L.setDeleteItemListener(this);
        NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel3 = this.L;
        boolean zLIZ = ViewPagerPopulateOptAB.LIZ("homepage_nearby");
        VerticalViewPager verticalViewPager = nearbyFullScreenFragmentPanel3.mViewPager;
        if (verticalViewPager != null) {
            verticalViewPager.setEnablePrepopulate(zLIZ);
        }
        NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel4 = this.L;
        boolean zLIZ2 = C1674100tYb.LIZ("homepage_nearby");
        VerticalViewPager verticalViewPager2 = nearbyFullScreenFragmentPanel4.mViewPager;
        if (verticalViewPager2 != null) {
            verticalViewPager2.setEnablePrefetchView(zLIZ2);
        }
        C1004220c89 c1004220c892 = this.N;
        if (c1004220c892 != null) {
            c1004220c892.LJJ(this.L);
            NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel5 = this.L;
            c1004220c892.b = nearbyFullScreenFragmentPanel5;
            c1004220c892.LJJJJL(nearbyFullScreenFragmentPanel5);
            if (c1004220c892.getModel() == null) {
                c1004220c892.bindModel(new C1008340cEn(6));
            }
        }
        C998760bzL.LJ = 1;
        fW(5, this, null, true, false);
        ILiveTabRecomCacheService iLiveTabRecomCacheServiceLJ = LiveTabRecomCacheService.LJ();
        if (iLiveTabRecomCacheServiceLJ != null) {
            iLiveTabRecomCacheServiceLJ.LIZIZ();
        }
        Context context = getContext();
        if (context != null && (nearbySkylightPullExtendLayout = this.E) != null) {
            nearbySkylightPullExtendLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0614be));
        }
        C1006620cC1.LIZJ();
        C999790c10.LIZ(C1000400c1z.LIZIZ, AFLambdaS321S0000000_23.get$arr$(439));
        this.G = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(this, this, "homepage_fresh");
        NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel6 = this.L;
        if (nearbyFullScreenFragmentPanel6 != null && (c999310c0E = nearbyFullScreenFragmentPanel6.l4) != null && (mutableLiveData = c999310c0E.P0) != null) {
            mutableLiveData.observe(XV(), new AObjectS161S0100000_23(this, 53));
        }
        C999310c0E c999310c0E2 = this.L.l4;
        if (c999310c0E2 != null) {
            c999310c0E2.C1.observe(XV(), new AObjectS161S0100000_23(this, 54));
        }
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            final String scene = this.S;
            Intrinsics.checkNotNullParameter(scene, "scene");
            Map<String, FragmentManager.FragmentLifecycleCallbacks> map = C999560c0d.LIZ;
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks = (FragmentManager.FragmentLifecycleCallbacks) linkedHashMap.get(scene);
            if (fragmentLifecycleCallbacks == null) {
                fragmentLifecycleCallbacks = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0c19
                    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                    public final void onFragmentPaused(FragmentManager fm, Fragment f) {
                        Intrinsics.checkNotNullParameter(fm, "fm");
                        Intrinsics.checkNotNullParameter(f, "f");
                        if (Intrinsics.areEqual(f, this)) {
                            C999870c18.LIZ(new C999850c16(new C0PL8("__dopFragmentOnPause"), CollectionsKt__CollectionsJVMKt.listOf(scene), 4));
                        }
                    }

                    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                    public final void onFragmentResumed(FragmentManager fm, Fragment f) {
                        Intrinsics.checkNotNullParameter(fm, "fm");
                        Intrinsics.checkNotNullParameter(f, "f");
                        if (Intrinsics.areEqual(f, this)) {
                            C999870c18.LIZ(new C999850c16(new C0PL8("__dopFragmentOnResume"), CollectionsKt__CollectionsJVMKt.listOf(scene), 4));
                        }
                    }
                };
            }
            if (linkedHashMap.get(scene) == null) {
                map.put(scene, fragmentLifecycleCallbacks);
            }
            fragmentManager.registerFragmentLifecycleCallbacks(fragmentLifecycleCallbacks, false);
        }
        String scene2 = this.S;
        NearbyFullScreenFragmentPanel fragment = this.L;
        Intrinsics.checkNotNullParameter(scene2, "scene");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Map<String, C999840c15> map2 = C999560c0d.LIZIZ;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) map2;
        Object c999840c15 = linkedHashMap2.get(scene2);
        if (c999840c15 == null) {
            c999840c15 = new C999840c15(fragment, scene2);
        }
        if (linkedHashMap2.get(scene2) == null) {
            map2.put(scene2, c999840c15);
        }
        EventBusWrapper.register(c999840c15);
        NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel7 = this.L;
        nearbyFullScreenFragmentPanel7.getFeedContext();
        nearbyFullScreenFragmentPanel7.feedPlayerContext().observer(XV(), new FeedPlayContextObserver() { // from class: X.0mNB
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.G0;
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
            public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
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
            public final void pz(FeedPlayCompletedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, param);
                C1000090c1U c1000090c1U = new C1000090c1U(new C1000110c1W(param.getId()));
                C999550c0c c999550c0c2 = this.a.A;
                if (c999550c0c2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fullContext");
                    c999550c0c2 = null;
                }
                C979490bUG.LIZ(c1000090c1U, c999550c0c2.LIZ);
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
        try {
            final InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ("homepage_fresh");
            if (interfaceC20123613hnLIZJ.isValid()) {
                final ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0c0a
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        if (viewTreeObserver.isAlive()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this);
                        }
                        interfaceC20123613hnLIZJ.LIZLLL();
                        if (!this.getUserVisibleHint()) {
                            interfaceC20123613hnLIZJ.LIZJ(1, "is_preload");
                        }
                        OnPreDrawLancet.cancelCount = 0;
                        return true;
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con.ful2.nea60", "obsfirdra", "java/lang/Exception", ProfileManager.VERSION);
            C19353610gt.LIZIZ("homepage_fresh");
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            C992980bq1.LIZ(activity2);
        }
        if (getUserVisibleHintCompat()) {
            fj().LJIIJ();
        }
    }

    public final boolean VV(String str, boolean z, boolean z2) {
        if (!super.nf(z)) {
            return false;
        }
        C1004220c89 c1004220c89 = this.N;
        if (c1004220c89 != null) {
            ((C1008340cEn) c1004220c89.mModel).c = z;
            c1004220c89.a = z;
        }
        fW(2, this, str, false, z2);
        C999870c18.LIZ(new C999850c16("__refresh", this.S));
        return true;
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (MainPageExperimentServiceImpl.LJI().LJFF()) {
            C1006620cC1.LIZ("full");
        }
        if (ElseTabPreloadExp.LIZ()) {
            Nita nita = Nita.INSTANCE;
            if (nita.hasNitaView("nearby_container_nita_tag")) {
                INitaView nitaView = nita.getNitaView("nearby_container_nita_tag");
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                return nitaView.getView(R.layout.__res_0x7f0d26b9, fragmentActivityRequireActivity, true);
            }
        }
        View viewLJIIIZ = C2236081CXb.LIZIZ.LJIIIZ(R.layout.__res_0x7f0d26b9, getContext(), "homepage_nearby");
        if (viewLJIIIZ != null) {
            return viewLJIIIZ;
        }
        return ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CFragmentFeed.class)).getView(getContext(), R.layout.__res_0x7f0d26b9);
    }

    @Override // X.InterfaceC1972907hM
    public final ReplaceResult replaceItems(List<? extends Aweme> newItemList, int i, int i2, InterfaceC999670c0o interfaceC999670c0o) {
        C1008340cEn c1008340cEn;
        Intrinsics.checkNotNullParameter(newItemList, "newItemList");
        T t2 = this.r;
        if (t2 == 0 || (c1008340cEn = (C1008340cEn) t2.getModel()) == null) {
            return null;
        }
        ReplaceResult replaceResult = new ReplaceResult();
        try {
            if (newItemList.isEmpty()) {
                interfaceC999670c0o.LIZ(null, "empty list");
                replaceResult.LIZ = 101;
                replaceResult.LIZIZ = "empty list";
                return replaceResult;
            }
            List<Aweme> items = c1008340cEn.getItems();
            if (items != null && !items.isEmpty()) {
                ArrayList<Aweme> arrayList = new ArrayList<>(items);
                if (i >= 0 && i < arrayList.size() && i2 >= 0 && i2 < arrayList.size() && i <= i2) {
                    int size = arrayList.size();
                    while (arrayList.size() > size - ((i2 - i) + 1)) {
                        arrayList.remove(i);
                    }
                    for (int i3 = 0; i3 < newItemList.size(); i3++) {
                        arrayList.add(i3 + i, newItemList.get(i3));
                    }
                    c1008340cEn.getItems().clear();
                    try {
                        arrayList = c1008340cEn.LJIILIIL(arrayList);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.pre6.nea2", "repite", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    c1008340cEn.getItems().addAll(arrayList);
                    interfaceC999670c0o.onSuccess(arrayList);
                    replaceResult.LIZLLL = arrayList;
                    replaceResult.LIZ = 0;
                    replaceResult.LIZIZ = "success";
                    return replaceResult;
                }
                interfaceC999670c0o.LIZ(null, "invalid indexes");
                replaceResult.LIZ = 103;
                replaceResult.LIZIZ = "invalid indexes";
                return replaceResult;
            }
            interfaceC999670c0o.LIZ(null, "current item list is empty");
            replaceResult.LIZ = 102;
            replaceResult.LIZIZ = "current item list is empty";
            return replaceResult;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.pre6.nea2", "repite", "java/lang/Exception", ProfileManager.VERSION);
            interfaceC999670c0o.LIZ(e, BgAudioManagerClient.API_CALLBACK_EXCEPTION);
            replaceResult.LIZ = 104;
            replaceResult.LIZIZ = BgAudioManagerClient.API_CALLBACK_EXCEPTION;
            replaceResult.LIZJ = e;
            return replaceResult;
        }
    }

    public static boolean UV(NearByFullScreenFragment nearByFullScreenFragment, boolean z, boolean z2, boolean z3, int i) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            z3 = true;
        }
        if (z2) {
            C999350c0I c999350c0I = (C999350c0I) nearByFullScreenFragment.B.getValue();
            C999590c0g c999590c0g = new C999590c0g(z, null);
            c999350c0I.getClass();
            C635702Tg.LIZ(c999350c0I.c, c999590c0g);
        } else {
            nearByFullScreenFragment.VV(null, z, z3);
        }
        return super.nf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0283 A[PHI: r9
      0x0283: PHI (r9v2 com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType) = 
      (r9v1 com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType)
      (r9v5 com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType)
      (r9v5 com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType)
     binds: [B:153:0x0280, B:140:0x025c, B:142:0x0262] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01a0  */
    /* JADX WARN: Type inference failed for: r0v80, types: [T, com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void fW(int r26, com.ss.android.ugc.aweme.container.full.NearByFullScreenFragment r27, java.lang.String r28, boolean r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 791
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.container.full.NearByFullScreenFragment.fW(int, com.ss.android.ugc.aweme.container.full.NearByFullScreenFragment, java.lang.String, boolean, boolean):void");
    }
}
