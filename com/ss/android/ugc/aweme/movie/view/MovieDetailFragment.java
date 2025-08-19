package com.ss.android.ugc.aweme.movie.view;

import X.AbstractC1023460cdB;
import X.AbstractC1330750kco;
import X.C04EG;
import X.C087P;
import X.C0G2A;
import X.C0G2C;
import X.C0R1K;
import X.C0RK7;
import X.C1006140cBF;
import X.C10XR;
import X.C1330640kcd;
import X.C1331800keV;
import X.C1332020ker;
import X.C1332030kes;
import X.C1333890khs;
import X.C1339690krE;
import X.C1342060kv3;
import X.C1342070kv4;
import X.C1342130kvA;
import X.C1342200kvH;
import X.C1342240kvL;
import X.C1342300kvR;
import X.C1344010kyC;
import X.C1501905na;
import X.C21629419e5;
import X.C368460EPx;
import X.C432540Gqv;
import X.C433060Grl;
import X.C562600LvD;
import X.C693630R2o;
import X.InterfaceC1327150kX0;
import X.InterfaceC1330820kcv;
import X.InterfaceC433040Grj;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.material.IFamiliarVideoCutService;
import com.ss.android.ugc.aweme.material.service.FamiliarVideoCutServiceImpl;
import com.ss.android.ugc.aweme.movie.api.MovieDetailAPi;
import com.ss.android.ugc.aweme.movie.presenter.MovieDetailPresenter;
import com.ss.android.ugc.aweme.movie.presenter.MovieDetailViewModel;
import com.ss.android.ugc.aweme.movie.view.MovieDetailFragment;
import com.ss.android.ugc.aweme.movie.widget.DefaultMovieHeaderWidget;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService;
import com.ss.android.ugc.aweme.shortvideo.model.MvModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.cutsamemv.event.TemplateCollectEvent;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.LogPb;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.MobMvTypeUnifiedSwitch;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticExtra;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticPerformanceMob;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class MovieDetailFragment extends BaseDetailFragment implements InterfaceC433040Grj, BaseJediView {
    public MvModel A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    public String G;
    public String H;
    public InterfaceC1327150kX0 L;
    public int M;
    public long N;

    /* renamed from: O, reason: collision with root package name */
    public long f11357O;
    public String P;
    public boolean Q;
    public String R;
    public boolean T;
    public long U;
    public C1342130kvA d;
    public String e;
    public String f;
    public Integer g;
    public C1332020ker h;
    public MovieDetailPresenter l;

    /* renamed from: m, reason: collision with root package name */
    public float f11358m;
    public float n;
    public boolean o;
    public boolean p;
    public String r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public String f11359t;
    public String u;
    public String v;
    public String w;
    public String y;
    public int z;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 427));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 426));
    public boolean q = true;
    public final LogPbBean x = new LogPbBean();
    public final Lazy I = LazyKt__LazyJVMKt.lazy(new ALambdaS571S0200000_46(this, Reflection.getOrCreateKotlinClass(MovieDetailViewModel.class), 85));

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f11356J = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(402));
    public final MutableLiveData<C1342200kvH> K = new MutableLiveData<>();
    public String S = "";

    @Override // X.AbstractC1330750kco
    public final String getLabelName(int i) {
        return "movie";
    }

    @Override // X.AbstractC1330750kco
    public int getResId() {
        return R.layout.__res_0x7f0d3727;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/movie/view/MovieDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MovieDetailFragment";
    }

    @Override // X.AbstractC1330750kco
    public final String getShootWayLabel() {
        return "movie_hot";
    }

    @Override // X.InterfaceC433040Grj
    public final void onLoadMultiPortraitListFailed() {
    }

    @Override // X.InterfaceC433040Grj
    public final void onLoadMultiPortraitListSuccess(AiPortraitModelListResponse aiPortraitModelListResponse) {
    }

    @Override // X.InterfaceC433040Grj
    public final void onLoadProfilePortraitFailed(C433060Grl c433060Grl) {
    }

    @Override // X.InterfaceC433040Grj
    public final void onLoadProfilePortraitSuccess(C433060Grl c433060Grl) {
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public void _$_clearFindViewByIdCache() {
        this.c.clear();
    }

    @Override // X.AbstractC1330750kco
    public final String getCurId() {
        String str = this.e;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final C1332020ker getMHotFragment() {
        C1332020ker c1332020ker = this.h;
        if (c1332020ker != null) {
            return c1332020ker;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mHotFragment");
        return null;
    }

    public final DmtStatusView getMStatusView() {
        return (DmtStatusView) this.j.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final /* bridge */ /* synthetic */ IReceiver getReceiver() {
        getReceiver();
        return this;
    }

    public final MovieDetailViewModel getViewModel() {
        return (MovieDetailViewModel) this.I.getValue();
    }

    public final InterfaceC1327150kX0 getWidgetInstaller() {
        InterfaceC1327150kX0 interfaceC1327150kX0 = this.L;
        if (interfaceC1327150kX0 != null) {
            return interfaceC1327150kX0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("widgetInstaller");
        return null;
    }

    private final boolean isCutSame() {
        C1342130kvA c1342130kvA;
        Integer num = this.g;
        if (num != null && num.intValue() == 12) {
            C1342200kvH value = this.K.getValue();
            if (value == null || (c1342130kvA = value.LIZIZ) == null || c1342130kvA.LIZLLL() == null) {
                return false;
            }
        } else {
            IntRange intRange = new IntRange(1, 3);
            Integer num2 = this.g;
            if (num2 == null || !intRange.contains(num2.intValue())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean wV() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public final String getCurrentShootWay() {
        String str = this.u;
        if (str == null || str.length() <= 0) {
            if (Intrinsics.areEqual(this.f11359t, "publish_card")) {
                return "template_card_detail";
            }
            Integer num = this.g;
            str = "mv_page";
            if (num != null && num.intValue() != 0) {
                if (num.intValue() == 1) {
                    return "jianying_mv_page";
                }
                if (num.intValue() == 2) {
                    return "ai_anchor";
                }
            }
        }
        return str;
    }

    public final String getEnterDetailMethod() {
        String stringExtra;
        Intent intent;
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            stringExtra = intent.getStringExtra("shoot_enter_mv_detail_method");
        } else {
            stringExtra = null;
        }
        if (!TextUtils.isEmpty(stringExtra)) {
            if (stringExtra == null) {
                return "";
            }
            return stringExtra;
        }
        if (!Intrinsics.areEqual("mv_anchor_page", this.f11359t)) {
            return "";
        }
        return "anchor";
    }

    private final String getMobType() {
        if (MobMvTypeUnifiedSwitch.LIZ()) {
            Integer num = this.g;
            if (num != null) {
                int iIntValue = num.intValue();
                C1339690krE c1339690krE = C1339690krE.LIZ;
                boolean z = this.Q;
                Integer numValueOf = Integer.valueOf(this.z);
                c1339690krE.getClass();
                return C1339690krE.LIZLLL(iIntValue, z, numValueOf);
            }
            return "";
        }
        Integer num2 = this.g;
        if (num2 != null && num2.intValue() == 12) {
            C1342130kvA c1342130kvA = this.d;
            if (c1342130kvA != null && c1342130kvA.LIZLLL() != null) {
                return "jianying_mv";
            }
            return "mv";
        }
        Integer num3 = this.g;
        if (num3 != null && num3.intValue() != 0 && num3 != null) {
            if (num3.intValue() == 1) {
                return "jianying_mv";
            }
            if (num3.intValue() == 2) {
                return "ai_upload";
            }
            if (num3.intValue() == 3) {
                return "smart_mv";
            }
            if (num3.intValue() == 14) {
                if (this.z == 1) {
                    return "music_mv";
                }
                return "xiangsu_mv";
            }
            return "mv";
        }
        return "mv";
    }

    public DmtStatusView.Builder createStatusViewBuilder() {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3211));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(context2);
        builder2.title(R.string.__res_0x7f112c92);
        DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.LJI(dmtDefaultStatusBuild2);
        return builderCreateDefaultBuilder;
    }

    @Override // X.AbstractC1330750kco
    public final FragmentPagerAdapter getFragmentPagerAdapter() {
        boolean z;
        this.mFragments = new ArrayList();
        this.mFragmentList = new ArrayList();
        this.mFragmentTypes = new ArrayList();
        FragmentManager childFragmentManager = getChildFragmentManager();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AbstractC1330750kco.FRAGMENT_TAG);
        sb.append('0');
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(StringBuilderCache.release(sb));
        boolean z2 = fragmentFindFragmentByTag instanceof C1332020ker;
        Fragment fragment = fragmentFindFragmentByTag;
        if (!z2) {
            C1332020ker c1332020kerLIZ = C1331800keV.LIZ(this.e, new MovieDetailAwemeListProvider(this.g), this.w, this.T, this.U);
            if (this.mCurPos == 0) {
                z = true;
            } else {
                z = false;
            }
            c1332020kerLIZ.D = z;
            c1332020kerLIZ.E = true;
            fragment = c1332020kerLIZ;
        }
        Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.movie.view.MovieDetailAwemeListFragment");
        C1332020ker c1332020ker = (C1332020ker) fragment;
        Intrinsics.checkNotNullParameter(c1332020ker, "<set-?>");
        this.h = c1332020ker;
        this.mFragments.add(getMHotFragment());
        this.mFragmentList.add(getMHotFragment());
        this.mFragmentTypes.add(20);
        return new C1330640kcd(getChildFragmentManager(), this.mFragmentList, this.mFragmentTypes);
    }

    public void installWidgets() {
        Integer num;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        C1342060kv3 c1342060kv3 = new C1342060kv3(activity, lifecycle);
        ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id._0l9_res_0x7f0aad51);
        MutableLiveData<C1342200kvH> mutableLiveData = this.K;
        C04EG c04eg = new C04EG(c1342060kv3.a, null, 14);
        ImageView imageView = (ImageView) c04eg.LIZ(R.id.back_btn);
        imageView.setEnabled(true);
        imageView.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(imageView, 3212));
        IFamiliarVideoCutService iFamiliarVideoCutServiceLJIJJ = FamiliarVideoCutServiceImpl.LJIJJ();
        Intrinsics.checkNotNullExpressionValue(iFamiliarVideoCutServiceLJIJJ, "getService(...)");
        if (iFamiliarVideoCutServiceLJIJJ.LJI() && ((num = this.g) == null || num.intValue() != 14)) {
            RemoteImageView remoteImageView = (RemoteImageView) c04eg.LIZ(R.id.muf);
            remoteImageView.setEnabled(true);
            remoteImageView.setVisibility(0);
            IFamiliarVideoCutService iFamiliarVideoCutServiceLJIJJ2 = FamiliarVideoCutServiceImpl.LJIJJ();
            Intrinsics.checkNotNullExpressionValue(iFamiliarVideoCutServiceLJIJJ2, "getService(...)");
            String strLJ = iFamiliarVideoCutServiceLJIJJ2.LJ();
            ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
            layoutParams.width = C1501905na.LIZ(108.0f);
            layoutParams.height = C1501905na.LIZ(24.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams);
            ViewExtensionFunctionsKt.setMargin(remoteImageView, -1, -1, C1501905na.LIZ(16.0f), -1);
            FrescoHelper.bindImage(remoteImageView, strLJ);
            TrackerAttributionWrapper.LIZLLL("lv_creater_entrance_show", "com.ss.android.ugc.aweme.movie.view.MovieDetailFragment", "com.ss.android.ugc.aweme.movie.view.MovieDetailFragment", "loadIconUrl", "(Lcom/ss/android/ugc/aweme/base/ui/RemoteImageView;Ljava/lang/String;)V", "0");
            remoteImageView.setContentDescription(ExtKt.LIZIZ(R.string.__res_0x7f1174cc));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS40S0100000_2(this, 3213));
            remoteImageView.setImportantForAccessibility(1);
        }
        C1342240kvL c1342240kvL = new C1342240kvL(c04eg);
        C1342300kvR.LIZ(c1342060kv3, viewGroup, c1342240kvL);
        mutableLiveData.observe(c1342060kv3, new AObjectS165S0100000_28(c1342240kvL, 243));
        ViewGroup viewGroup2 = (ViewGroup) _$_findCachedViewById(R.id.hte);
        MutableLiveData<C1342200kvH> mutableLiveData2 = this.K;
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2);
        Lifecycle lifecycle2 = c1342060kv3.b;
        MovieDetailViewModel viewModel = getViewModel();
        String str = this.e;
        if (str == null) {
            str = "";
        }
        DefaultMovieHeaderWidget defaultMovieHeaderWidget = new DefaultMovieHeaderWidget(activity2, lifecycle2, viewModel, str, this.g, this.v, this.f11359t, Boolean.FALSE);
        C1342300kvR.LIZ(c1342060kv3, viewGroup2, defaultMovieHeaderWidget);
        mutableLiveData2.observe(c1342060kv3, new AObjectS165S0100000_28(defaultMovieHeaderWidget, 243));
        ViewGroup viewGroup3 = (ViewGroup) _$_findCachedViewById(R.id.yy8);
        MutableLiveData<C1342200kvH> mutableLiveData3 = this.K;
        C1342070kv4 c1342070kv4 = new C1342070kv4(c1342060kv3.a, new ALambdaS912S0100000_28(this, 249), getViewModel(), c1342060kv3.b, this.S);
        C1342300kvR.LIZ(c1342060kv3, viewGroup3, c1342070kv4);
        mutableLiveData3.observe(c1342060kv3, new AObjectS165S0100000_28(c1342070kv4, 243));
        this.L = c1342060kv3;
    }

    public void refresh() {
        Integer num;
        if (this.M >= 0) {
            this.N = System.currentTimeMillis();
        }
        boolean zShowOnRefresh = getMStatusView().showOnRefresh(true);
        this.p = zShowOnRefresh;
        this.M++;
        if (zShowOnRefresh) {
            Integer num2 = this.g;
            if (num2 != null && 14 == num2.intValue()) {
                String str = this.e;
                if (str != null && str.length() != 0 && (num = this.g) != null) {
                    int iIntValue = num.intValue();
                    String str2 = this.e;
                    Intrinsics.checkNotNull(str2);
                    ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new C368460EPx(Long.parseLong(str2), iIntValue));
                    IExternalService orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    String str3 = MovieDetailAPi.LIZ;
                    String json = GsonUtil.toJson(arrayListArrayListOf);
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    String strCutsameSdkVersion = orDefault$default.configService().shortVideoConfig().cutsameSdkVersion();
                    Intrinsics.checkNotNullExpressionValue(strCutsameSdkVersion, "cutsameSdkVersion(...)");
                    String str4 = this.B;
                    String effectSDKVersion = orDefault$default.getEffectSDKVersion();
                    String strCutsameFeatureBits = orDefault$default.configService().shortVideoConfig().cutsameFeatureBits();
                    Intrinsics.checkNotNullExpressionValue(strCutsameFeatureBits, "cutsameFeatureBits(...)");
                    C0G2C.LIZ(iIntValue, json, strCutsameSdkVersion, str4, effectSDKVersion, strCutsameFeatureBits).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C087P>() { // from class: X.0kv5
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            this.a.getMStatusView().reset(false);
                            this.a.getMStatusView().showError(true);
                            MovieDetailFragment movieDetailFragment = this.a;
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            String message = e.getMessage();
                            if (message == null) {
                                message = "default error";
                            }
                            movieDetailFragment.mobFetchDetailInfo(false, jCurrentTimeMillis2, message);
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(C087P c087p) {
                            C1342130kvA c1342130kvA;
                            TemplateResponseItem templateResponseItemLIZ;
                            String imprId;
                            C423220Gbt c423220Gbt;
                            C087P response = c087p;
                            Intrinsics.checkNotNullParameter(response, "response");
                            MovieDetailFragment movieDetailFragment = this.a;
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            movieDetailFragment.getClass();
                            ArrayList<C423220Gbt> arrayListLIZLLL = response.LIZLLL();
                            if (arrayListLIZLLL != null && !arrayListLIZLLL.isEmpty()) {
                                movieDetailFragment.mobFetchDetailInfo(true, jCurrentTimeMillis2, "success");
                                c1342130kvA = new C1342130kvA();
                                c1342130kvA.LJIIIIZZ(response.LIZIZ());
                                c1342130kvA.LJIIIZ(response.LIZJ());
                                ArrayList<C423220Gbt> arrayListLIZLLL2 = response.LIZLLL();
                                if (arrayListLIZLLL2 != null && (c423220Gbt = arrayListLIZLLL2.get(0)) != null) {
                                    templateResponseItemLIZ = c423220Gbt.LIZ();
                                } else {
                                    templateResponseItemLIZ = null;
                                }
                                c1342130kvA.LJIIJ(templateResponseItemLIZ);
                                LogPbBean logPbBean = new LogPbBean();
                                LogPb logPbLIZ = response.LIZ();
                                if (logPbLIZ == null || (imprId = logPbLIZ.getImprId()) == null) {
                                    imprId = "";
                                }
                                logPbBean.setImprId(imprId);
                                c1342130kvA.LJFF(logPbBean);
                            } else {
                                movieDetailFragment.mobFetchDetailInfo(false, jCurrentTimeMillis2, "template is null data");
                                c1342130kvA = new C1342130kvA();
                            }
                            movieDetailFragment.onLoadMovieSuccess(c1342130kvA);
                        }
                    });
                    return;
                }
                C0RK7 c0rk7 = C0RK7.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pixel_plastic_template mvId = ");
                sb.append(this.e);
                sb.append(", mvType = ");
                sb.append(this.g);
                ToolsLogUtil.i(c0rk7, "MovieDetailFragment_", StringBuilderCache.release(sb));
                return;
            }
            if (this.l == null) {
                MovieDetailPresenter movieDetailPresenter = new MovieDetailPresenter();
                this.l = movieDetailPresenter;
                movieDetailPresenter.LJJ(this);
            }
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
            asyncServiceAsyncSpi.withDialog(activity);
            AsyncResult<R> asyncResultExecute = asyncServiceAsyncSpi.execute(AFLambdaS365S0000000_12.get$arr$(530));
            asyncResultExecute.onSuccess(new ALambdaS912S0100000_28(this, 250));
            asyncResultExecute.onFailure(new ALambdaS912S0100000_28(this, 251));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x047d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startRecord() {
        /*
            Method dump skipped, instructions count: 1157
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.movie.view.MovieDetailFragment.startRecord():void");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    @Override // X.AbstractC1330750kco
    public InterfaceC1330820kcv createAnimator(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return new C1333890khs((ViewGroup) _$_findCachedViewById(R.id.yy8));
    }

    public View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public void onLoadMovieFailed(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (this.q) {
            this.q = false;
            this.g = 14;
            refresh();
        } else {
            if (isViewValid()) {
                getMStatusView().showError(true);
            }
            mobEnterMVDetailPerformance(false, false, System.currentTimeMillis() - this.N, "onLoadMovieFailed show error");
        }
    }

    @Subscribe
    public final void onCollectEvent(C1332030kes event) {
        String strLIZ;
        C1342130kvA c1342130kvA;
        C1342130kvA c1342130kvA2;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        int iIntValue = 0;
        if (str != null) {
            C1342130kvA c1342130kvA3 = this.d;
            if (c1342130kvA3 != null) {
                strLIZ = C432540Gqv.LIZ(c1342130kvA3);
            } else {
                strLIZ = null;
            }
            if (str.equals(strLIZ) && (c1342130kvA = this.d) != null && C432540Gqv.LIZLLL(c1342130kvA, event.LIZIZ) && (c1342130kvA2 = this.d) != null) {
                getViewModel().cl1(c1342130kvA2);
                Integer num = this.g;
                if (num != null) {
                    iIntValue = num.intValue();
                }
                NewMvItem newMvItemLJ = C432540Gqv.LJ(iIntValue, c1342130kvA2);
                if (newMvItemLJ != null) {
                    EventBus.getDefault().post(new TemplateCollectEvent(event.LIZIZ, newMvItemLJ));
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v44, types: [T, kotlin.Unit] */
    @Override // X.AbstractC1330750kco
    public final void initArguments(Bundle bundle) {
        String string;
        String string2;
        String string3;
        long j;
        String string4;
        String string5;
        String string6;
        Integer numValueOf;
        String string7;
        int i;
        String string8;
        String string9;
        String string10;
        String string11;
        String string12;
        boolean z;
        String string13;
        String string14;
        int iIntValue;
        String string15;
        String string16;
        String str = "";
        if (bundle == null || (string = bundle.getString("mv_id")) == null) {
            string = "";
        }
        this.e = string;
        if (bundle == null || (string2 = bundle.getString("mv_loki_id")) == null) {
            string2 = "";
        }
        this.f = string2;
        boolean z2 = false;
        this.mHasRecordHideAnim = false;
        if (bundle == null || (string3 = bundle.getString("enter_method")) == null) {
            string3 = "";
        }
        this.r = string3;
        long j2 = 0;
        if (bundle != null) {
            j = bundle.getLong("music_id");
        } else {
            j = 0;
        }
        this.s = j;
        if (bundle == null || (string4 = bundle.getString("enter_from")) == null) {
            string4 = "";
        }
        this.f11359t = string4;
        if (bundle == null || (string5 = bundle.getString("shoot_way")) == null) {
            string5 = "";
        }
        this.u = string5;
        if (bundle == null || (string6 = bundle.getString("group_id")) == null) {
            string6 = "";
        }
        this.v = string6;
        String string17 = null;
        if (bundle != null) {
            numValueOf = Integer.valueOf(bundle.getInt("mv_type", 0));
        } else {
            numValueOf = null;
        }
        this.g = numValueOf;
        if (bundle != null) {
            string7 = bundle.getString("new_selected_type");
        } else {
            string7 = null;
        }
        this.y = string7;
        if (bundle != null) {
            i = bundle.getInt("is_dynamic_template", 0);
        } else {
            i = 0;
        }
        this.z = i;
        if (bundle != null) {
            bundle.getString("template_transition_path");
            j2 = bundle.getLong("ug_id", 0L);
        }
        this.U = j2;
        if (bundle != null) {
            string8 = bundle.getString("previous_page");
        } else {
            string8 = null;
        }
        this.C = string8;
        if (bundle != null) {
            string9 = bundle.getString("shoot_previous_page");
        } else {
            string9 = null;
        }
        this.D = string9;
        if (bundle != null) {
            string10 = bundle.getString("track_params");
        } else {
            string10 = null;
        }
        this.w = string10;
        if (bundle != null) {
            bundle.getString("pass_through_mob_params");
        }
        this.B = C1006140cBF.LIZJ();
        if (bundle != null) {
            string11 = bundle.getString("direct_to_detail_feed");
        } else {
            string11 = null;
        }
        this.E = string11;
        if (bundle != null) {
            string12 = bundle.getString("aweme_id");
        } else {
            string12 = null;
        }
        this.F = string12;
        if (bundle != null) {
            z = bundle.getBoolean("extra_is_note", false);
        } else {
            z = false;
        }
        this.o = z;
        if (bundle != null) {
            string13 = bundle.getString("mv_source");
        } else {
            string13 = null;
        }
        this.G = string13;
        if (bundle != null && (string16 = bundle.getString("anchor_title")) != null) {
            str = string16;
        }
        this.S = str;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (bundle != null) {
            string14 = bundle.getString("activity_mob_json");
        } else {
            string14 = null;
        }
        this.H = string14;
        MovieDetailViewModel viewModel = getViewModel();
        Integer num = this.g;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        viewModel.d = iIntValue;
        C0RK7 c0rk7 = C0RK7.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create mvid = ");
        sb.append(this.e);
        sb.append(", mvtype = ");
        sb.append(this.g);
        ToolsLogUtil.d(c0rk7, "MovieDetailFragment_", StringBuilderCache.release(sb));
        this.N = System.currentTimeMillis();
        mobEnterMVDetailPerformance(true, true, 0L, "start");
        if (bundle != null) {
            string15 = bundle.getString("mv_provider");
        } else {
            string15 = null;
        }
        this.P = string15;
        if (bundle != null) {
            z2 = bundle.getBoolean("is_image_template", false);
        }
        this.Q = z2;
        if (bundle != null) {
            string17 = bundle.getString("mv_ability");
        }
        this.R = string17;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02dd  */
    /* JADX WARN: Type inference failed for: r10v2, types: [com.ss.android.ugc.aweme.sticker.model.WelfareActivity] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r14v3, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r2v17, types: [X.0kyC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLoadMovieSuccess(X.C1342130kvA r19) {
        /*
            Method dump skipped, instructions count: 736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.movie.view.MovieDetailFragment.onLoadMovieSuccess(X.0kvA):void");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // X.AbstractC1330750kco, X.InterfaceC1323930kRo
    public final void onScroll(int i, int i2) {
        Object next;
        Object next2;
        int bottom;
        DmtTextView dmtTextView;
        super.onScroll(i, i2);
        C10XR c10xr = ((C1344010kyC) this.f11356J.getValue()).LIZ;
        if (c10xr != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c10xr);
        }
        Iterator<T> it = getWidgetInstaller().A5().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C1342240kvL) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C1342240kvL)) {
            next = null;
        }
        C1342240kvL c1342240kvL = (C1342240kvL) next;
        if (c1342240kvL != null) {
            int bottom2 = c1342240kvL.a.getBottom();
            float f = 0.0f;
            if (this.n == 0.0f) {
                Iterator<T> it2 = getWidgetInstaller().A5().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (next2 instanceof DefaultMovieHeaderWidget) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                if (!(next2 instanceof DefaultMovieHeaderWidget)) {
                    next2 = null;
                }
                DefaultMovieHeaderWidget defaultMovieHeaderWidget = (DefaultMovieHeaderWidget) next2;
                if (defaultMovieHeaderWidget != null && (dmtTextView = defaultMovieHeaderWidget.k) != null) {
                    bottom = dmtTextView.getBottom();
                } else {
                    bottom = 0;
                }
                this.n = bottom - bottom2;
            }
            if (this.f11358m == 0.0f) {
                this.f11358m = ((View) this.k.getValue()).getBottom() - bottom2;
            }
            float f2 = this.n;
            float f3 = (i - f2) / (this.f11358m - f2);
            if (f3 > 0.2d) {
                f = f3;
                if (f > 1.0f) {
                    f = 1.0f;
                }
            }
            c1342240kvL.a.setAlpha(f);
            ((View) this.k.getValue()).setAlpha((float) Math.pow(1 - (r6 / this.f11358m), 3.0d));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(view, "view");
        installWidgets();
        super.onViewCreated(view, bundle);
        if (TextUtils.isEmpty(this.e)) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        getMStatusView().setBuilder(createStatusViewBuilder());
        if (this.z == 1) {
            z = true;
        } else {
            z = false;
        }
        this.T = z;
        refresh();
        if (Intrinsics.areEqual(ProfileManager.VERSION, this.E) && (str = this.e) != null && !StringsKt__StringsKt.isBlank(str) && (str2 = this.F) != null && !StringsKt__StringsKt.isBlank(str2)) {
            BaseListPresenter baseListPresenter = new BaseListPresenter();
            baseListPresenter.bindModel(new C0G2A(this.g));
            baseListPresenter.sendRequest(1, this.e, 20);
            T model = baseListPresenter.getModel();
            Intrinsics.checkNotNull(model, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.presenter.BaseListModel<*, *>");
            C562600LvD.LIZ = (AbstractC1023460cdB) model;
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getActivity(), "aweme://aweme/detail/");
            smartRouteBuildRoute.withParam("id", this.F);
            smartRouteBuildRoute.withParam("movie_id", this.e);
            smartRouteBuildRoute.withParam("from_group_id", this.F);
            smartRouteBuildRoute.withParam("video_from", "from_detail_activity");
            smartRouteBuildRoute.withParam("track_params", this.w);
            String str3 = this.v;
            if (str3 != null) {
                smartRouteBuildRoute.withParam("feed_data_movie_group_id", str3);
                smartRouteBuildRoute.withParam("from_group_id", this.v);
            }
            smartRouteBuildRoute.open(10086);
            this.E = null;
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && !activity2.isFinishing() && !activity2.isDestroyed()) {
                activity2.finish();
            }
        }
        if (!TextUtils.isEmpty(null) && wV() && !TextUtils.isEmpty(null) && !TextUtils.isEmpty(null) && !TextUtils.isEmpty(null)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x_m_res_0x7f0a9eb6);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j5l);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j6f);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f085f08);
            lightenImageRequestBuilderLoad.intoImageView((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            lightenImageRequestBuilderLoad.display();
            textView.setText((CharSequence) null);
            textView.setContentDescription(null);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_half_screen", 0);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.f11359t);
        eventMapBuilderNewBuilder.appendParam("enter_method", this.r);
        eventMapBuilderNewBuilder.appendParam("mv_type", getMobType());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mv_detail_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.movie.view.MovieDetailFragment", "com.ss.android.ugc.aweme.movie.view.MovieDetailFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    public final void mobFetchDetailInfo(boolean z, long j, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", this.u);
        String str2 = this.f11359t;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        String str4 = this.e;
        if (str4 == null) {
            str4 = "";
        }
        eventMapBuilderNewBuilder.appendParam("mv_id", str4);
        eventMapBuilderNewBuilder.appendParam("mv_loki_id", this.f);
        Object obj = this.g;
        if (obj == null) {
            obj = "";
        }
        eventMapBuilderNewBuilder.appendParam("mv_type", obj);
        String str5 = this.G;
        if (str5 != null) {
            str3 = str5;
        }
        eventMapBuilderNewBuilder.appendParam("mv_source", str3);
        eventMapBuilderNewBuilder.appendParam("status", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("error_msg", str);
        eventMapBuilderNewBuilder.appendParam("retry_times", this.M);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tools_template_detail_fetch_head_info", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.movie.view.MovieDetailFragment", "com.ss.android.ugc.aweme.movie.view.MovieDetailFragment", "mobFetchDetailInfo", "(ZJLjava/lang/String;)V", "0");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    public final void mobEnterMVDetailPerformance(boolean z, boolean z2, long j, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", this.u);
        String str2 = this.f11359t;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        String str4 = this.e;
        if (str4 == null) {
            str4 = "";
        }
        eventMapBuilderNewBuilder.appendParam("mv_id", str4);
        eventMapBuilderNewBuilder.appendParam("mv_loki_id", this.f);
        Object obj = this.g;
        if (obj == null) {
            obj = "";
        }
        eventMapBuilderNewBuilder.appendParam("mv_type", obj);
        String str5 = this.G;
        if (str5 != null) {
            str3 = str5;
        }
        eventMapBuilderNewBuilder.appendParam("mv_source", str3);
        eventMapBuilderNewBuilder.appendParam("event_status", !z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("success", z2 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("error_msg", str);
        eventMapBuilderNewBuilder.appendParam("retry_times", this.M);
        eventMapBuilderNewBuilder.appendParam("mv_detail_type", "feed_detail");
        if (this.o) {
            eventMapBuilderNewBuilder.appendParam("pic_template_list", this.e);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tools_enter_mv_detail_performance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.movie.view.MovieDetailFragment", "com.ss.android.ugc.aweme.movie.view.MovieDetailFragment", "mobEnterMVDetailPerformance", "(ZZJLjava/lang/String;)V", "0");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    public final void launchAlbumUsePreset(final String str, final String str2, final String str3, final String str4, HashMap<String, String> map) {
        final PixelPlasticEnterFrom pixelPlasticEnterFrom;
        String str5;
        String strOptString;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("pass_through_mob_params", map);
        try {
            if (StringExtKt.isNotNullOrEmpty(this.w) && (strOptString = new JSONObject(this.w).optString("sucai_type")) != null) {
                linkedHashMap.put("trends_page_sucai_type", strOptString);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mov1.v.mov5", "laualbusepre13", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (Intrinsics.areEqual(this.f11359t, "publish_card")) {
            pixelPlasticEnterFrom = PixelPlasticEnterFrom.PublishCard.INSTANCE;
        } else {
            pixelPlasticEnterFrom = PixelPlasticEnterFrom.PageAnchor.INSTANCE;
        }
        if (isCutSame()) {
            str5 = "click_jianying_mv_publish";
        } else {
            str5 = "click_mv_publish";
        }
        linkedHashMap.put("shoot_enter_method", str5);
        String str6 = this.H;
        if (str6 == null) {
            str6 = "";
        }
        linkedHashMap.put("activity_mob_json", str6);
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.movie.view.MovieDetailFragment.launchAlbumUsePreset.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                IExternalService execute = iExternalService;
                Intrinsics.checkNotNullParameter(execute, "$this$execute");
                IPixelPlasticService iPixelPlasticServicePixelPlasticService = execute.pixelPlasticService();
                FragmentActivity activity2 = MovieDetailFragment.this.getActivity();
                Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type android.app.Activity");
                IPixelPlasticService.DefaultImpls.launchToAlbum$default(iPixelPlasticServicePixelPlasticService, activity2, str3, MovieDetailFragment.this.o, new PixelPlasticContextModel(str, str2, pixelPlasticEnterFrom.getName(), pixelPlasticEnterFrom, "mv_page", "feed_detail", new PixelPlasticPerformanceMob(jCurrentTimeMillis, 0L, 0L, 0L, false, 0L, false, 0, 0L, false, false, "", 0L, false, 0L, 0L, "", 0L, false, "", 0L, 0L, 0L, -1L), new PixelPlasticExtra(str4, MovieDetailFragment.this.getEnterDetailMethod(), null), pixelPlasticEnterFrom, null, null, null, null, 0, null), null, false, 0, linkedHashMap, null, 368, null);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
