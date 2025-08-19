package com.ss.android.ugc.aweme.movie.half;

import X.AbstractC1023460cdB;
import X.C04EG;
import X.C087P;
import X.C098S;
import X.C0G2A;
import X.C0G2C;
import X.C0GOI;
import X.C0GOK;
import X.C0JX5;
import X.C0R1K;
import X.C0RK7;
import X.C1006140cBF;
import X.C10OL;
import X.C10XR;
import X.C1312604y9;
import X.C1326250kVY;
import X.C1328340kYv;
import X.C1330640kcd;
import X.C1331800keV;
import X.C1332020ker;
import X.C1332030kes;
import X.C1333890khs;
import X.C1335300kk9;
import X.C1336160klX;
import X.C1336170klY;
import X.C1338760kpj;
import X.C1339690krE;
import X.C1342060kv3;
import X.C1342070kv4;
import X.C1342130kvA;
import X.C1342200kvH;
import X.C1342300kvR;
import X.C1342550kvq;
import X.C1342720kw7;
import X.C1342780kwD;
import X.C1344010kyC;
import X.C1344100kyL;
import X.C1501905na;
import X.C1972707hK;
import X.C21629419e5;
import X.C2252381Cz3;
import X.C368460EPx;
import X.C417570GIu;
import X.C423220Gbt;
import X.C432540Gqv;
import X.C433060Grl;
import X.C526200Kdb;
import X.C562600LvD;
import X.C693630R2o;
import X.InterfaceC1327150kX0;
import X.InterfaceC1330820kcv;
import X.InterfaceC433040Grj;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS115S0100000_28;
import Y.AObjectS165S0100000_28;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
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
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.LoraPortraitChangeEvent;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.service.CommerceMediaServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.param.FollowShotDetailParam;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment;
import com.ss.android.ugc.aweme.follow_shoot.BaseDetailHalfFragment;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.material.IFamiliarVideoCutService;
import com.ss.android.ugc.aweme.material.service.FamiliarVideoCutServiceImpl;
import com.ss.android.ugc.aweme.movie.api.MovieDetailAPi;
import com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment;
import com.ss.android.ugc.aweme.movie.presenter.MovieDetailPresenter;
import com.ss.android.ugc.aweme.movie.presenter.MovieDetailState;
import com.ss.android.ugc.aweme.movie.presenter.MovieDetailViewModel;
import com.ss.android.ugc.aweme.movie.view.MovieDetailAwemeListProvider;
import com.ss.android.ugc.aweme.movie.widget.DefaultMovieHeaderWidget;
import com.ss.android.ugc.aweme.movie.widget.half.HalfMovieHeaderInfoWidget;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.model.MvModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBizProxy;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService;
import com.ss.android.ugc.aweme.sticker.model.WelfareActivity;
import com.ss.android.ugc.aweme.tools.cutsamemv.event.TemplateCollectEvent;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.LogPb;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.MobMvTypeUnifiedSwitch;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS1S4400000_9;
import kotlin.jvm.internal.ALambdaS22S1100100_28;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class HalfMovieDetailFragment extends BaseDetailHalfFragment implements InterfaceC433040Grj, BaseJediView {
    public static final C1342780kwD Companion = new C1342780kwD();
    public String activityMobJson;
    public String awemeId;
    public String cityCode;
    public DefaultMovieHeaderWidget defaultMovieHeaderWidget;
    public String directToDetailFeed;
    public String featuresJson;
    public String goldAmount;
    public String groupId;
    public String imprId;
    public int isDynamicTemplateFromAweme;
    public String isFromShare;
    public boolean isImageTemplate;
    public int isNewTextMode;
    public boolean isNote;
    public long lastClickTime;
    public C1328340kYv mCollectSuccessSnackBar;
    public C1332020ker mHotFragment;
    public String mNewSelectedMethod;
    public MovieDetailPresenter mPresenter;
    public long musicId;
    public String mvAbility;
    public C1342130kvA mvDetailModel;
    public String mvId;
    public MvModel mvInfo;
    public String mvLokiId;
    public String mvProvider;
    public String mvSource;
    public Integer mvType;
    public boolean needMusicBackup;
    public String previousPage;
    public int retryTime;
    public String shootPreviousPage;
    public String shootWay;
    public boolean showOnRefresh;
    public long startTime;
    public String taskId;
    public String taskKey;
    public String taskName;
    public String templateTransitionPath;
    public String trackingParams;
    public long ugId;
    public InterfaceC1327150kX0 widgetInstaller;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String curDetailPage = "jianying_mv_page";
    public boolean halfDetailPageOpt = true;
    public final Lazy mStatusView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 424));
    public boolean canRetryRequest = true;
    public final LogPbBean logPbBean = new LogPbBean();
    public final Lazy viewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS571S0200000_46(this, Reflection.getOrCreateKotlinClass(MovieDetailViewModel.class), 84));
    public final Lazy welfareRecordBubbleHelper$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(401));
    public final MutableLiveData<C1342200kvH> movieRenderData = new MutableLiveData<>();
    public String anchorTitle = "";

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment
    public String getLabelName(int i) {
        return "movie";
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment
    public int getResId() {
        return R.layout.__res_0x7f0d3727;
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.BaseDetailHalfFragment, com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment, com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment, com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/movie/half/HalfMovieDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.BaseDetailHalfFragment, com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment, com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment, com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "HalfMovieDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment
    public String getShootWayLabel() {
        return "movie_hot";
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final boolean getCanRetryRequest() {
        return this.canRetryRequest;
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment
    public String getCurDetailPage() {
        return this.curDetailPage;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment
    public boolean getHalfDetailPageOpt() {
        return this.halfDetailPageOpt;
    }

    public final String getImprId() {
        return this.imprId;
    }

    public final MutableLiveData<C1342200kvH> getMovieRenderData() {
        return this.movieRenderData;
    }

    public final long getMusicId() {
        return this.musicId;
    }

    public final String getMvId() {
        return this.mvId;
    }

    public final String getMvLokiId() {
        return this.mvLokiId;
    }

    public final Integer getMvType() {
        return this.mvType;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final boolean getShowOnRefresh() {
        return this.showOnRefresh;
    }

    public final String getTrackingParams() {
        return this.trackingParams;
    }

    public final String isFromShare() {
        return this.isFromShare;
    }

    private final void shouldHideRecordView() {
        CommerceMediaServiceImpl.LIZJ().isCommerceUser();
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment
    public String getCurId() {
        String str = this.mvId;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment, com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final C1344010kyC getWelfareRecordBubbleHelper() {
        return (C1344010kyC) this.welfareRecordBubbleHelper$delegate.getValue();
    }

    private final void initDynamicTemplate() {
        boolean z = true;
        if (this.isDynamicTemplateFromAweme != 1) {
            z = false;
        }
        this.needMusicBackup = z;
    }

    public final IFamiliarVideoCutService getFamiliarVideoCutService() {
        IFamiliarVideoCutService iFamiliarVideoCutServiceLJIJJ = FamiliarVideoCutServiceImpl.LJIJJ();
        Intrinsics.checkNotNullExpressionValue(iFamiliarVideoCutServiceLJIJJ, "getService(...)");
        return iFamiliarVideoCutServiceLJIJJ;
    }

    public final C1332020ker getMHotFragment() {
        C1332020ker c1332020ker = this.mHotFragment;
        if (c1332020ker != null) {
            return c1332020ker;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mHotFragment");
        return null;
    }

    public final DmtStatusView getMStatusView() {
        return (DmtStatusView) this.mStatusView$delegate.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public /* bridge */ /* synthetic */ IReceiver getReceiver() {
        getReceiver();
        return this;
    }

    public final MovieDetailViewModel getViewModel() {
        return (MovieDetailViewModel) this.viewModel$delegate.getValue();
    }

    public final InterfaceC1327150kX0 getWidgetInstaller() {
        InterfaceC1327150kX0 interfaceC1327150kX0 = this.widgetInstaller;
        if (interfaceC1327150kX0 != null) {
            return interfaceC1327150kX0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("widgetInstaller");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.BaseDetailHalfFragment, com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        EventBus.getDefault().unregister(this);
    }

    @Override // X.InterfaceC433040Grj
    public void onLoadMultiPortraitListFailed() {
        if (getActivity() == null) {
            return;
        }
        getViewModel().dl1(null);
    }

    private final void initObserver() {
        isHalfScreen().observe(getViewLifecycleOwner(), new C1312604y9(new ALambdaS912S0100000_28(this, 237)));
    }

    private final boolean isDoubleClickLaunchAlbum() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastClickTime > 1200) {
            this.lastClickTime = jCurrentTimeMillis;
            return false;
        }
        return true;
    }

    private final boolean isFromTask() {
        if (!TextUtils.isEmpty(this.taskId) && !TextUtils.isEmpty(this.taskKey) && !TextUtils.isEmpty(this.taskName)) {
            return true;
        }
        return false;
    }

    private final String getCurrentShootWay() {
        String str = this.shootWay;
        if (str == null || str.length() <= 0) {
            if (Intrinsics.areEqual(getEnterFrom(), "publish_card")) {
                return "template_card_detail";
            }
            Integer num = this.mvType;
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

    private final String getEnterDetailMethod() {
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
        if (!Intrinsics.areEqual("mv_anchor_page", getEnterFrom())) {
            return "";
        }
        return "anchor";
    }

    private final boolean isCutSame() {
        C1342130kvA c1342130kvA;
        Integer num = this.mvType;
        if (num != null && num.intValue() == 12) {
            C1342200kvH value = this.movieRenderData.getValue();
            if (value == null || (c1342130kvA = value.LIZIZ) == null || c1342130kvA.LIZLLL() == null) {
                return false;
            }
        } else {
            IntRange intRange = new IntRange(1, 3);
            Integer num2 = this.mvType;
            if (num2 == null || !intRange.contains(num2.intValue())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    private final boolean isFromDouyinLite() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public final void jumpIcon() {
        SmartRouter.buildRoute(getContext(), getFamiliarVideoCutService().LJIILLIIL()).open();
        TrackerAttributionWrapper.LIZLLL("lv_creater_entrance_click", "com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment", "com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment", "jumpIcon", "()V", "0");
    }

    public final void onShowCollectTips() {
        C1335300kk9.LIZIZ("mv_anchor_page", "mv");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("from_group_id", this.groupId);
        eventMapBuilderNewBuilder.appendParam("mv_type", getMobType());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_mv_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment", "com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment", "onShowCollectTips", "()V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void postCollectEvent() {
        /*
            r6 = this;
            X.0kvA r0 = r6.mvDetailModel
            r5 = 0
            if (r0 == 0) goto L2e
            boolean r0 = X.C432540Gqv.LIZIZ(r0)
            r4 = 1
            if (r0 != r4) goto L2e
        Lc:
            org.greenrobot.eventbus.EventBus r3 = org.greenrobot.eventbus.EventBus.getDefault()
            com.ss.android.ugc.aweme.tools.cutsamemv.event.TemplateCollectEvent r2 = new com.ss.android.ugc.aweme.tools.cutsamemv.event.TemplateCollectEvent
            X.0kvA r1 = r6.mvDetailModel
            if (r1 == 0) goto L2d
            java.lang.Integer r0 = r6.mvType
            if (r0 == 0) goto L1e
            int r5 = r0.intValue()
        L1e:
            com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem r0 = X.C432540Gqv.LJ(r5, r1)
            if (r0 == 0) goto L2d
            r2.<init>(r4, r0)
            r3.post(r2)
            r6.mobCollect()
        L2d:
            return
        L2e:
            r4 = 0
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment.postCollectEvent():void");
    }

    private final C1332020ker createHotFragment() {
        boolean z;
        FragmentManager childFragmentManager = getChildFragmentManager();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AbstractDetailHalfFragment.FRAGMENT_TAG);
        sb.append('0');
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(StringBuilderCache.release(sb));
        boolean z2 = fragmentFindFragmentByTag instanceof C1332020ker;
        Fragment fragment = fragmentFindFragmentByTag;
        if (!z2) {
            C1332020ker c1332020kerLIZ = C1331800keV.LIZ(this.mvId, new MovieDetailAwemeListProvider(this.mvType), this.trackingParams, this.needMusicBackup, this.ugId);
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
        return (C1332020ker) fragment;
    }

    private final String getMobType() {
        if (MobMvTypeUnifiedSwitch.LIZ()) {
            Integer num = this.mvType;
            if (num != null) {
                int iIntValue = num.intValue();
                C1339690krE c1339690krE = C1339690krE.LIZ;
                boolean z = this.isImageTemplate;
                Integer numValueOf = Integer.valueOf(this.isDynamicTemplateFromAweme);
                c1339690krE.getClass();
                return C1339690krE.LIZLLL(iIntValue, z, numValueOf);
            }
            return "";
        }
        Integer num2 = this.mvType;
        if (num2 != null && num2.intValue() == 12) {
            C1342130kvA c1342130kvA = this.mvDetailModel;
            if (c1342130kvA != null && c1342130kvA.LIZLLL() != null) {
                return "jianying_mv";
            }
            return "mv";
        }
        C1339690krE c1339690krE2 = C1339690krE.LIZ;
        Integer num3 = this.mvType;
        int i = this.isDynamicTemplateFromAweme;
        c1339690krE2.getClass();
        return C1339690krE.LIZIZ(i, num3);
    }

    private final void mobCollect() {
        String str;
        C1342130kvA c1342130kvA = this.mvDetailModel;
        if (c1342130kvA != null) {
            if (C432540Gqv.LIZIZ(c1342130kvA)) {
                str = "favourite_mv";
            } else {
                str = "cancel_favourite_mv";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", getEnterFrom());
            eventMapBuilderNewBuilder.appendParam("mv_id", this.mvId);
            eventMapBuilderNewBuilder.appendParam("from_group_id", this.groupId);
            eventMapBuilderNewBuilder.appendParam("group_id", this.groupId);
            eventMapBuilderNewBuilder.appendParam("previous_page", getEnterFrom());
            eventMapBuilderNewBuilder.appendParam("mv_type", getMobType());
            eventMapBuilderNewBuilder.appendParam("is_half_screen", 1);
            eventMapBuilderNewBuilder.appendParam("mv_detail_type", "");
            eventMapBuilderNewBuilder.appendParam("is_pic_template", ObjectExtKt.toInt(this.isNote));
            TrackerAttributionWrapper.LJFF(str, eventMapBuilderNewBuilder.builder(), C1336170klY.LIZIZ(getViewModel().b, str), "com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment", "com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment", "mobCollect", "()V");
        }
    }

    private final void observerState() {
        EventBus.getDefault().register(this);
        selectNonNullSubscribe(getViewModel(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment.observerState.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((MovieDetailState) obj).getFavoriteSuccessEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS965S0100000_28(this, 19));
        selectNonNullSubscribe(getViewModel(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment.observerState.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((MovieDetailState) obj).getCreatorEntranceClickedEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS965S0100000_28(this, 20));
        selectNonNullSubscribe(getViewModel(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment.observerState.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((MovieDetailState) obj).getShareClickedEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS965S0100000_28(this, 21));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean shouldShowSocialCameraStyle() {
        /*
            r6 = this;
            java.lang.String r0 = r6.mvLokiId
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            r3 = 0
            if (r0 == 0) goto L40
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.shortvideo.CutSameFollowRecordConfig.LIZ
            java.lang.String r0 = r6.mvLokiId
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.CutSameFollowRecordConfig.LIZ(r0)
            if (r0 == 0) goto L40
            r2 = 1
        L14:
            java.lang.Integer r0 = r6.mvType
            if (r0 == 0) goto L3d
            int r1 = r0.intValue()
            r0 = 14
            if (r1 != r0) goto L3d
            boolean r0 = r6.isNote
            if (r0 != 0) goto L3d
        L24:
            X.1Cz3 r0 = X.C2252381Cz3.LIZIZ
            com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService r0 = r0.LJ()
            java.lang.String r1 = r6.awemeId
            if (r1 != 0) goto L30
            java.lang.String r1 = r6.groupId
        L30:
            r2 = 0
            java.lang.String r3 = r6.getCurrentShootWay()
            com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService$Page r5 = com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService.Page.MOVIE_DETAIL
            r4 = r2
            boolean r0 = r0.LJI(r1, r2, r3, r4, r5)
            return r0
        L3d:
            if (r2 != 0) goto L24
            return r3
        L40:
            r2 = 0
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment.shouldShowSocialCameraStyle():boolean");
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment
    public FragmentPagerAdapter getFragmentPagerAdapter() {
        this.mFragments = new ArrayList();
        this.mFragmentList = new ArrayList();
        this.mFragmentTypes = new ArrayList();
        setMHotFragment(createHotFragment());
        this.mFragments.add(getMHotFragment());
        this.mFragmentList.add(getMHotFragment());
        this.mFragmentTypes.add(20);
        return new C1330640kcd(getChildFragmentManager(), this.mFragmentList, this.mFragmentTypes);
    }

    public final void mobClickMoreButton() {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", getCurrentShootWay());
        eventMapBuilderNewBuilder.appendParam("enter_from", "mv_page");
        if (!this.isImageTemplate && !this.isNote) {
            str = "mv";
        } else {
            str = "photo_template";
        }
        eventMapBuilderNewBuilder.appendParam("share_type", str);
        eventMapBuilderNewBuilder.appendParam("mv_id", this.mvId);
        eventMapBuilderNewBuilder.appendParam("mv_type", getMobType());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_more_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment", "com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment", "mobClickMoreButton", "()V", "0");
    }

    public final void onClickCollectTips() {
        int i;
        C1335300kk9.LIZ("mv_anchor_page", "mv");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("from_group_id", this.groupId);
        eventMapBuilderNewBuilder.appendParam("mv_type", getMobType());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_favourite_collection_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment", "com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment", "onClickCollectTips", "()V", "0");
        IExternalService.Companion companion = IExternalService.Companion;
        if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().landingProfileAfterCollecting()) {
            Context context = getContext();
            if (context != null) {
                if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().profileEffectTemplateTab()) {
                    i = 22;
                } else {
                    i = 15;
                }
                C10OL.LIZ(context, i, "mv_anchor_page", "toast");
                return;
            }
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "aweme://favorite");
        smartRouteBuildRoute.withParam("enter_from", "mv_anchor_page");
        smartRouteBuildRoute.withParam("enter_method", "toast");
        smartRouteBuildRoute.withParam("tab_name", "template");
        smartRouteBuildRoute.open();
    }

    public void refresh() {
        if (this.retryTime >= 0) {
            this.startTime = System.currentTimeMillis();
        }
        boolean zShowOnRefresh = getMStatusView().showOnRefresh(true);
        this.showOnRefresh = zShowOnRefresh;
        this.retryTime++;
        if (zShowOnRefresh) {
            Integer num = this.mvType;
            if (num != null && 14 == num.intValue()) {
                requestPixelPlasticTemplateInfo();
                return;
            }
            if (this.mPresenter == null) {
                MovieDetailPresenter movieDetailPresenter = new MovieDetailPresenter();
                this.mPresenter = movieDetailPresenter;
                movieDetailPresenter.LJJ(this);
            }
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
            asyncServiceAsyncSpi.withDialog(activity);
            AsyncResult<R> asyncResultExecute = asyncServiceAsyncSpi.execute(AFLambdaS365S0000000_12.get$arr$(529));
            asyncResultExecute.onSuccess(new ALambdaS912S0100000_28(this, 239));
            asyncResultExecute.onFailure(new ALambdaS912S0100000_28(this, ReportExperiment.MASK_REPORT));
        }
    }

    public final void showCollectSnackBar() {
        C1342130kvA c1342130kvA = this.mvDetailModel;
        if (c1342130kvA != null && C432540Gqv.LIZIZ(c1342130kvA)) {
            if (this.mCollectSuccessSnackBar == null) {
                AFLambdaS386S0000000_28 aFLambdaS386S0000000_28 = AFLambdaS386S0000000_28.get$arr$(87);
                ALambdaS912S0100000_28 aLambdaS912S0100000_28 = new ALambdaS912S0100000_28(this, 243);
                String str = null;
                String strBubbleTipAfterCollecting = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().bubbleTipAfterCollecting();
                if (strBubbleTipAfterCollecting.length() != 0) {
                    str = strBubbleTipAfterCollecting;
                }
                this.mCollectSuccessSnackBar = new C1328340kYv(aFLambdaS386S0000000_28, aLambdaS912S0100000_28, str);
            }
            C1328340kYv c1328340kYv = this.mCollectSuccessSnackBar;
            if (c1328340kYv != null) {
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                c1328340kYv.LIZ(fragmentActivityRequireActivity, NoticeBizProxy.INSTANCE.LJIIIZ());
                return;
            }
            return;
        }
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f110fa3).show();
    }

    private final void requestPixelPlasticTemplateInfo() {
        Integer num;
        String str = this.mvId;
        if (str != null && str.length() != 0 && (num = this.mvType) != null) {
            int iIntValue = num.intValue();
            String str2 = this.mvId;
            Intrinsics.checkNotNull(str2);
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new C368460EPx(Long.parseLong(str2), iIntValue));
            IExternalService orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            String str3 = MovieDetailAPi.LIZ;
            String json = GsonUtil.toJson(arrayListArrayListOf);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            String strCutsameSdkVersion = orDefault$default.configService().shortVideoConfig().cutsameSdkVersion();
            Intrinsics.checkNotNullExpressionValue(strCutsameSdkVersion, "cutsameSdkVersion(...)");
            String str4 = this.cityCode;
            String effectSDKVersion = orDefault$default.getEffectSDKVersion();
            String strCutsameFeatureBits = orDefault$default.configService().shortVideoConfig().cutsameFeatureBits();
            Intrinsics.checkNotNullExpressionValue(strCutsameFeatureBits, "cutsameFeatureBits(...)");
            C0G2C.LIZ(iIntValue, json, strCutsameSdkVersion, str4, effectSDKVersion, strCutsameFeatureBits).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C087P>() { // from class: X.0kv9
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onNext(C087P c087p) {
                    C087P response = c087p;
                    Intrinsics.checkNotNullParameter(response, "response");
                    this.a.setDetailUIModel(response, System.currentTimeMillis() - jCurrentTimeMillis);
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    ToolsLogUtil.e(C0RK7.LIZIZ, "HalfMovieDetailFragment showError, getMergeMvDetail onError");
                    if (Intrinsics.areEqual(ProfileManager.VERSION, this.a.isFromShare())) {
                        this.a.getMStatusView().showError4();
                    } else {
                        this.a.getMStatusView().reset(false);
                        this.a.getMStatusView().showError(true);
                    }
                    HalfMovieDetailFragment halfMovieDetailFragment = this.a;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    String message = e.getMessage();
                    if (message == null) {
                        message = "default error";
                    }
                    halfMovieDetailFragment.mobFetchDetailInfo(false, jCurrentTimeMillis2, message);
                }
            });
            return;
        }
        C0RK7 c0rk7 = C0RK7.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pixel_plastic_template mvId = ");
        sb.append(this.mvId);
        sb.append(", mvType = ");
        sb.append(this.mvType);
        ToolsLogUtil.i(c0rk7, "MovieDetailFragment_", StringBuilderCache.release(sb));
    }

    private final void requestVideoFeatures() {
        Integer num;
        Integer num2;
        IExternalService.Companion companion = IExternalService.Companion;
        if (!IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().enableMaterialFollowupSupportAlbumRecommend()) {
            return;
        }
        String str = this.featuresJson;
        if (str != null && str.length() != 0) {
            getMHotFragment().W = this.featuresJson;
            return;
        }
        Integer num3 = this.mvType;
        if ((num3 == null || num3.intValue() != 1) && (((num = this.mvType) == null || num.intValue() != 2) && ((num2 = this.mvType) == null || num2.intValue() != 14 || this.isNote))) {
            return;
        }
        final String str2 = this.awemeId;
        if ((str2 != null || (str2 = this.groupId) != null) && str2.length() != 0) {
            final C0JX5 c0jx5VideoFeaturesService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).videoFeaturesService();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            c0jx5VideoFeaturesService.getVideoFeatures(StringsKt__StringNumberConversionsKt.toLongOrNull(str2), null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new Function1<C526200Kdb, Unit>() { // from class: com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment.requestVideoFeatures.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C526200Kdb c526200Kdb) {
                    boolean z;
                    C526200Kdb c526200Kdb2 = c526200Kdb;
                    if (c526200Kdb2.LIZIZ() == 0) {
                        HalfMovieDetailFragment.this.featuresJson = c526200Kdb2.LIZ();
                        HalfMovieDetailFragment.this.getMHotFragment().W = HalfMovieDetailFragment.this.featuresJson;
                        C0JX5 c0jx5 = c0jx5VideoFeaturesService;
                        String str3 = str2;
                        String strLIZ = c526200Kdb2.LIZ();
                        if (strLIZ != null && strLIZ.length() != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        c0jx5.monitorFetchVideoFeatures(str3, "template_detail_page", !z, System.currentTimeMillis() - jCurrentTimeMillis, 0, null);
                    } else {
                        c0jx5VideoFeaturesService.monitorFetchVideoFeatures(str2, "template_detail_page", false, System.currentTimeMillis() - jCurrentTimeMillis, c526200Kdb2.LIZIZ(), c526200Kdb2.LIZJ());
                    }
                    return Unit.INSTANCE;
                }
            }, 65), new AConsumerS115S0100000_28((Function1) new ALambdaS22S1100100_28(c0jx5VideoFeaturesService, str2, jCurrentTimeMillis, 0), 65));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void tryDirectJump() {
        String str;
        String str2;
        if (Intrinsics.areEqual(ProfileManager.VERSION, this.directToDetailFeed) && (str = this.mvId) != null && !StringsKt__StringsKt.isBlank(str) && (str2 = this.awemeId) != null && !StringsKt__StringsKt.isBlank(str2)) {
            BaseListPresenter baseListPresenter = new BaseListPresenter();
            baseListPresenter.bindModel(new C0G2A(this.mvType));
            baseListPresenter.sendRequest(1, this.mvId, 20);
            T model = baseListPresenter.getModel();
            Intrinsics.checkNotNull(model, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.presenter.BaseListModel<*, *>");
            C562600LvD.LIZ = (AbstractC1023460cdB) model;
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getActivity(), "aweme://aweme/detail/");
            smartRouteBuildRoute.withParam("id", this.awemeId);
            smartRouteBuildRoute.withParam("movie_id", this.mvId);
            smartRouteBuildRoute.withParam("from_group_id", this.awemeId);
            smartRouteBuildRoute.withParam("video_from", "from_detail_activity");
            smartRouteBuildRoute.withParam("track_params", this.trackingParams);
            String str3 = this.groupId;
            if (str3 != null) {
                smartRouteBuildRoute.withParam("feed_data_movie_group_id", str3);
                smartRouteBuildRoute.withParam("from_group_id", this.groupId);
            }
            smartRouteBuildRoute.open(10086);
            this.directToDetailFeed = null;
            FragmentActivity activity = getActivity();
            if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                activity.finish();
            }
        }
    }

    public DmtStatusView.Builder createStatusViewBuilder() {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        ButtonStyle buttonStyle = ButtonStyle.BORDER;
        builder.button(buttonStyle, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3207));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(context2);
        builder2.title(R.string.__res_0x7f112c92);
        DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
        Context context3 = getContext();
        Intrinsics.checkNotNull(context3);
        DmtDefaultStatus.Builder builder3 = new DmtDefaultStatus.Builder(context3);
        builder3.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder3.title(R.string.__res_0x7f114dae);
        builder3.LIZJ("");
        builder3.button(buttonStyle, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3208));
        DmtDefaultStatus dmtDefaultStatusBuild3 = builder3.build();
        Context context4 = getContext();
        Intrinsics.checkNotNull(context4);
        DmtDefaultStatus.Builder builder4 = new DmtDefaultStatus.Builder(context4);
        builder4.LIZLLL(R.drawable.__res_0x7f085eba);
        builder4.title(R.string.__res_0x7f118ac7);
        builder4.desc(R.string.__res_0x7f118ac6);
        DmtDefaultStatus dmtDefaultStatusBuild4 = builder4.build();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.LJI(dmtDefaultStatusBuild2);
        builderCreateDefaultBuilder.LJIIIIZZ(dmtDefaultStatusBuild3);
        DmtDefaultView dmtDefaultView = new DmtDefaultView(builderCreateDefaultBuilder.LIZ, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtDefaultView, new FrameLayout.LayoutParams(-1, -1));
        dmtDefaultView.setStatus(dmtDefaultStatusBuild4);
        builderCreateDefaultBuilder.LJI = dmtDefaultView;
        return builderCreateDefaultBuilder;
    }

    public void installWidgets() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        C1342060kv3 c1342060kv3 = new C1342060kv3(fragmentActivityRequireActivity, lifecycle);
        ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id._0l9_res_0x7f0aad51);
        MutableLiveData<C1342200kvH> movieRenderData = getMovieRenderData();
        C04EG c04eg = new C04EG(c1342060kv3.a, Boolean.TRUE, 6);
        ImageView imageView = (ImageView) c04eg.LIZ(R.id.back_btn);
        imageView.setEnabled(true);
        imageView.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 3209));
        if (getFamiliarVideoCutService().LJI()) {
            RemoteImageView remoteImageView = (RemoteImageView) c04eg.LIZ(R.id.muf);
            remoteImageView.setEnabled(false);
            remoteImageView.setVisibility(8);
            loadIconUrl(remoteImageView, getFamiliarVideoCutService().LJ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS40S0100000_2(this, 3210));
            remoteImageView.setImportantForAccessibility(1);
        }
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        C1342550kvq c1342550kvq = new C1342550kvq(fragmentActivityRequireActivity2, c1342060kv3.b, getViewModel(), c04eg, this, getMvLokiId(), getShootWay());
        C1342300kvR.LIZ(c1342060kv3, viewGroup, c1342550kvq);
        movieRenderData.observe(c1342060kv3, new AObjectS165S0100000_28(c1342550kvq, 243));
        ViewGroup viewGroup2 = (ViewGroup) _$_findCachedViewById(R.id._0us_res_0x7f0aaebb);
        MutableLiveData<C1342200kvH> movieRenderData2 = getMovieRenderData();
        FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
        HalfMovieHeaderInfoWidget halfMovieHeaderInfoWidget = new HalfMovieHeaderInfoWidget(fragmentActivityRequireActivity3, c1342060kv3.b, getViewModel(), getMvLokiId(), getShootWay());
        C1342300kvR.LIZ(c1342060kv3, viewGroup2, halfMovieHeaderInfoWidget);
        movieRenderData2.observe(c1342060kv3, new AObjectS165S0100000_28(halfMovieHeaderInfoWidget, 243));
        ViewGroup viewGroup3 = (ViewGroup) _$_findCachedViewById(R.id.bottom_layout);
        MutableLiveData<C1342200kvH> movieRenderData3 = getMovieRenderData();
        C1342070kv4 c1342070kv4 = new C1342070kv4(c1342060kv3.a, new ALambdaS912S0100000_28(this, 238), getViewModel(), c1342060kv3.b, this.anchorTitle);
        C1342300kvR.LIZ(c1342060kv3, viewGroup3, c1342070kv4);
        movieRenderData3.observe(c1342060kv3, new AObjectS165S0100000_28(c1342070kv4, 243));
        ViewGroup viewGroup4 = (ViewGroup) _$_findCachedViewById(R.id.l4k);
        MutableLiveData<C1342200kvH> movieRenderData4 = getMovieRenderData();
        FragmentActivity fragmentActivityRequireActivity4 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity4, "requireActivity(...)");
        C1342720kw7 c1342720kw7 = new C1342720kw7(fragmentActivityRequireActivity4, c1342060kv3.b, getViewModel());
        C1342300kvR.LIZ(c1342060kv3, viewGroup4, c1342720kw7);
        movieRenderData4.observe(c1342060kv3, new AObjectS165S0100000_28(c1342720kw7, 243));
        setWidgetInstaller(c1342060kv3);
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startRecord() {
        /*
            Method dump skipped, instructions count: 999
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment.startRecord():void");
    }

    public final void setCanRetryRequest(boolean z) {
        this.canRetryRequest = z;
    }

    public final void setFromShare(String str) {
        this.isFromShare = str;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment
    public void setHalfDetailPageOpt(boolean z) {
        this.halfDetailPageOpt = z;
    }

    public final void setImprId(String str) {
        this.imprId = str;
    }

    public final void setMusicId(long j) {
        this.musicId = j;
    }

    public final void setMvId(String str) {
        this.mvId = str;
    }

    public final void setMvLokiId(String str) {
        this.mvLokiId = str;
    }

    public final void setMvType(Integer num) {
        this.mvType = num;
    }

    public final void setShootWay(String str) {
        this.shootWay = str;
    }

    public final void setShowOnRefresh(boolean z) {
        this.showOnRefresh = z;
    }

    public final void setTrackingParams(String str) {
        this.trackingParams = str;
    }

    public <VM1 extends JediViewModel<S1>, S1 extends State> S1 getState(VM1 vm1) {
        return (S1) BaseJediView.DefaultImpls.LIZIZ(this, vm1);
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment
    public void setCurDetailPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.curDetailPage = str;
    }

    public final void setMHotFragment(C1332020ker c1332020ker) {
        Intrinsics.checkNotNullParameter(c1332020ker, "<set-?>");
        this.mHotFragment = c1332020ker;
    }

    public final void setWidgetInstaller(InterfaceC1327150kX0 interfaceC1327150kX0) {
        Intrinsics.checkNotNullParameter(interfaceC1327150kX0, "<set-?>");
        this.widgetInstaller = interfaceC1327150kX0;
    }

    @Override // X.InterfaceC433040Grj
    public void onLoadMultiPortraitListSuccess(AiPortraitModelListResponse aiPortraitModelListResponse) {
        if (getActivity() == null) {
            return;
        }
        getViewModel().dl1(aiPortraitModelListResponse);
    }

    @Override // X.InterfaceC433040Grj
    public void onLoadProfilePortraitFailed(C433060Grl c433060Grl) {
        if (getActivity() == null) {
            return;
        }
        getViewModel().el1(c433060Grl);
    }

    @Override // X.InterfaceC433040Grj
    public void onLoadProfilePortraitSuccess(C433060Grl c433060Grl) {
        if (getActivity() == null) {
            return;
        }
        getViewModel().el1(c433060Grl);
    }

    private final void checkIsNeedAppendTaskParams(RecordConfig.Builder builder) {
        if (isFromDouyinLite() && isFromTask()) {
            builder.taskId(this.taskId);
            builder.taskName(this.taskName);
            builder.challengeTaskKey(this.taskKey);
        }
    }

    private final void gotoNativeTextScene(final Context context) {
        final Creation creation = CreationDslKt.creation(new ALambdaS893S0100000_9(this, 237));
        IExternalService.Companion.ensureReady().asyncService("recordFromType:native_text_follow", new IExternalService.ServiceLoadCallback() { // from class: X.0GbD
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                if (context instanceof Activity) {
                    IComposerService iComposerServiceComposerService = service.uiService().composerService();
                    Context context2 = context;
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                    CameraComposer camera = creation.getCamera();
                    Intrinsics.checkNotNull(camera);
                    iComposerServiceComposerService.startCamera((Activity) context2, camera, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getAlbum(), creation.getCallback());
                    return;
                }
                service.uiService().recordService().startRecord(context, creation);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment
    public InterfaceC1330820kcv createAnimator(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return new C1333890khs((ViewGroup) _$_findCachedViewById(R.id.bottom_layout), Boolean.TRUE);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(LoraPortraitChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event instanceof LoraPortraitChangeEvent.PortraitResetEvent) || (event instanceof LoraPortraitChangeEvent.PortraitDeleteEvent)) {
            getViewModel().el1(null);
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final Map<String, String> toMutableMap(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            Map<String, String> map = (Map) GsonUtil.fromJson(str, new TypeToken<Map<String, String>>() { // from class: X.08Ar
            }.getType());
            if (map == null) {
                return new LinkedHashMap();
            }
            return map;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mov1.hal1.hal4", "tmut1ma", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return new LinkedHashMap();
        }
    }

    private final void initViews(View view) throws Resources.NotFoundException {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int dimensionPixelSize3;
        Resources resources;
        Resources resources2;
        Resources resources3;
        View viewLIZ = C1338760kpj.LIZ(view);
        if (viewLIZ != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.okd)) != null) {
            int fullScreenHeight = ScreenUtils.getFullScreenHeight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext());
            Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext();
            if (context != null && (resources3 = context.getResources()) != null) {
                dimensionPixelSize = resources3.getDimensionPixelSize(R.dimen.__res_0x7f070e86);
            } else {
                dimensionPixelSize = 0;
            }
            Context context2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext();
            if (context2 != null && (resources2 = context2.getResources()) != null) {
                dimensionPixelSize2 = resources2.getDimensionPixelSize(R.dimen.__res_0x7f070e88);
            } else {
                dimensionPixelSize2 = 0;
            }
            Context context3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext();
            if (context3 != null && (resources = context3.getResources()) != null) {
                dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.__res_0x7f070e83);
            } else {
                dimensionPixelSize3 = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height = ((fullScreenHeight - dimensionPixelSize) - dimensionPixelSize2) + dimensionPixelSize3;
        }
    }

    private final void isNeedShowGoldMsgInStartRecord(View view) {
        if (!TextUtils.isEmpty(this.goldAmount) && isFromDouyinLite() && isFromTask()) {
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
            textView.setText(this.goldAmount);
            textView.setContentDescription(this.goldAmount);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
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
            C1342130kvA c1342130kvA3 = this.mvDetailModel;
            if (c1342130kvA3 != null) {
                strLIZ = C432540Gqv.LIZ(c1342130kvA3);
            } else {
                strLIZ = null;
            }
            if (str.equals(strLIZ) && (c1342130kvA = this.mvDetailModel) != null && C432540Gqv.LIZLLL(c1342130kvA, event.LIZIZ) && (c1342130kvA2 = this.mvDetailModel) != null) {
                getViewModel().cl1(c1342130kvA2);
                Integer num = this.mvType;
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

    @Subscribe
    public final void onEvent(C1336160klX event) {
        String strLIZ;
        C1342130kvA c1342130kvA;
        Intrinsics.checkNotNullParameter(event, "event");
        C0RK7 c0rk7 = C0RK7.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestCollectEvent onEvent: ");
        sb.append(event.LIZ);
        ToolsLogUtil.d(c0rk7, "MovieDetailFragment_", StringBuilderCache.release(sb));
        String str = event.LIZ;
        int iIntValue = 0;
        if (str != null) {
            C1342130kvA c1342130kvA2 = this.mvDetailModel;
            if (c1342130kvA2 != null) {
                strLIZ = C432540Gqv.LIZ(c1342130kvA2);
            } else {
                strLIZ = null;
            }
            if (str.equals(strLIZ) && (c1342130kvA = this.mvDetailModel) != null) {
                getViewModel().Zk1(c1342130kvA);
                C432540Gqv.LIZLLL(c1342130kvA, event.LIZIZ);
                getViewModel().cl1(c1342130kvA);
                Integer num = this.mvType;
                if (num != null) {
                    iIntValue = num.intValue();
                }
                NewMvItem newMvItemLJ = C432540Gqv.LJ(iIntValue, c1342130kvA);
                if (newMvItemLJ != null) {
                    EventBus.getDefault().post(new TemplateCollectEvent(event.LIZIZ, newMvItemLJ));
                }
            }
        }
    }

    @Override // X.InterfaceC433040Grj
    public void onLoadMovieFailed(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        getViewModel().fl1(false);
        if (this.canRetryRequest) {
            this.canRetryRequest = false;
            this.mvType = 14;
            refresh();
            return;
        }
        if (isViewValid()) {
            if (Intrinsics.areEqual(ProfileManager.VERSION, this.isFromShare)) {
                ToolsLogUtil.e(C0RK7.LIZIZ, "MovieDetailFragment_", "HalfMovieDetailFragment showError4, is from share");
                getMStatusView().showError4();
            } else {
                ToolsLogUtil.e(C0RK7.LIZIZ, "HalfMovieDetailFragment showError, onLoadMovieFailed");
                getMStatusView().showError(true);
            }
        }
        mobEnterMVDetailPerformance(false, false, System.currentTimeMillis() - this.startTime, "onLoadMovieFailed show error");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0GOK event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C0RK7 c0rk7 = C0RK7.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEvent: ");
        sb.append(event.LIZ);
        ToolsLogUtil.i(c0rk7, "MovieDetailFragment_", StringBuilderCache.release(sb));
        if (event instanceof C417570GIu) {
            MovieDetailPresenter movieDetailPresenter = this.mPresenter;
            if (movieDetailPresenter != null) {
                movieDetailPresenter.LJJJJLI();
                return;
            }
            return;
        }
        if (!(event instanceof C0GOI)) {
            return;
        }
        getViewModel().el1(new C433060Grl(new AiProfileModelResponse(0, null, ((C0GOI) event).LIZIZ, -1), true));
    }

    /* JADX WARN: Type inference failed for: r0v55, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment
    public void initArguments(Bundle bundle) {
        String string;
        String string2;
        String string3;
        String string4;
        long j;
        String string5;
        String string6;
        String string7;
        Integer numValueOf;
        String string8;
        int i;
        String string9;
        String string10;
        String string11;
        String string12;
        int i2;
        String string13;
        String string14;
        boolean z;
        String string15;
        String string16;
        int iIntValue;
        Serializable serializable;
        FollowShotDetailParam followShotDetailParam;
        String string17;
        String string18;
        String string19;
        String str = "";
        if (bundle == null || (string = bundle.getString("mv_id")) == null) {
            string = "";
        }
        this.mvId = string;
        if (bundle == null || (string2 = bundle.getString("mv_loki_id")) == null) {
            string2 = "";
        }
        this.mvLokiId = string2;
        if (bundle == null || (string3 = bundle.getString("is_from_share")) == null) {
            string3 = "0";
        }
        this.isFromShare = string3;
        boolean z2 = false;
        this.mHasRecordHideAnim = false;
        if (bundle == null || (string4 = bundle.getString("enter_method")) == null) {
            string4 = "";
        }
        setEnterMethod(string4);
        long j2 = 0;
        if (bundle != null) {
            j = bundle.getLong("music_id");
        } else {
            j = 0;
        }
        this.musicId = j;
        if (bundle == null || (string5 = bundle.getString("enter_from")) == null) {
            string5 = "";
        }
        setEnterFrom(string5);
        if (bundle == null || (string6 = bundle.getString("shoot_way")) == null) {
            string6 = "";
        }
        this.shootWay = string6;
        if (bundle == null || (string7 = bundle.getString("group_id")) == null) {
            string7 = "";
        }
        this.groupId = string7;
        String string20 = null;
        if (bundle != null) {
            numValueOf = Integer.valueOf(bundle.getInt("mv_type", 0));
        } else {
            numValueOf = null;
        }
        this.mvType = numValueOf;
        if (bundle != null) {
            string8 = bundle.getString("new_selected_type");
        } else {
            string8 = null;
        }
        this.mNewSelectedMethod = string8;
        if (bundle != null) {
            i = bundle.getInt("is_dynamic_template", 0);
        } else {
            i = 0;
        }
        this.isDynamicTemplateFromAweme = i;
        if (bundle != null) {
            string9 = bundle.getString("template_transition_path");
        } else {
            string9 = null;
        }
        this.templateTransitionPath = string9;
        if (bundle != null) {
            j2 = bundle.getLong("ug_id", 0L);
        }
        this.ugId = j2;
        if (bundle != null) {
            string10 = bundle.getString("previous_page");
        } else {
            string10 = null;
        }
        this.previousPage = string10;
        if (bundle != null) {
            string11 = bundle.getString("shoot_previous_page");
        } else {
            string11 = null;
        }
        this.shootPreviousPage = string11;
        if (bundle != null) {
            string12 = bundle.getString("track_params");
        } else {
            string12 = null;
        }
        this.trackingParams = string12;
        this.cityCode = C1006140cBF.LIZJ();
        if (bundle != null) {
            i2 = bundle.getInt("is_new_text_mode", 0);
        } else {
            i2 = 0;
        }
        this.isNewTextMode = i2;
        if (bundle != null) {
            string13 = bundle.getString("direct_to_detail_feed");
        } else {
            string13 = null;
        }
        this.directToDetailFeed = string13;
        if (bundle != null) {
            string14 = bundle.getString("aweme_id");
        } else {
            string14 = null;
        }
        this.awemeId = string14;
        if (bundle != null) {
            z = bundle.getBoolean("extra_is_note", false);
        } else {
            z = false;
        }
        this.isNote = z;
        if (bundle != null) {
            string15 = bundle.getString("mv_source");
        } else {
            string15 = null;
        }
        this.mvSource = string15;
        if (bundle != null && (string19 = bundle.getString("anchor_title")) != null) {
            str = string19;
        }
        this.anchorTitle = str;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (bundle != null) {
            string16 = bundle.getString("activity_mob_json");
        } else {
            string16 = null;
        }
        this.activityMobJson = string16;
        MovieDetailViewModel viewModel = getViewModel();
        Integer num = this.mvType;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        viewModel.d = iIntValue;
        MovieDetailViewModel viewModel2 = getViewModel();
        if (bundle != null) {
            serializable = bundle.getSerializable("follow_shot_detail_param");
        } else {
            serializable = null;
        }
        if (serializable instanceof FollowShotDetailParam) {
            followShotDetailParam = (FollowShotDetailParam) serializable;
        } else {
            followShotDetailParam = null;
        }
        viewModel2.b = followShotDetailParam;
        getViewModel().e = shouldShowSocialCameraStyle();
        C0RK7 c0rk7 = C0RK7.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create mvid = ");
        sb.append(this.mvId);
        sb.append(", mvtype = ");
        sb.append(this.mvType);
        ToolsLogUtil.d(c0rk7, "MovieDetailFragment_", StringBuilderCache.release(sb));
        this.startTime = System.currentTimeMillis();
        mobEnterMVDetailPerformance(true, true, 0L, "start");
        if (bundle != null) {
            string17 = bundle.getString("mv_provider");
        } else {
            string17 = null;
        }
        this.mvProvider = string17;
        if (bundle != null) {
            z2 = bundle.getBoolean("is_image_template", false);
        }
        this.isImageTemplate = z2;
        if (bundle != null) {
            string18 = bundle.getString("mv_ability");
        } else {
            string18 = null;
        }
        this.mvAbility = string18;
        if (bundle != null) {
            string20 = bundle.getString("extra_features_json");
        }
        this.featuresJson = string20;
    }

    @Override // X.InterfaceC433040Grj
    public void onLoadMovieSuccess(C1342130kvA mvDetailModel) {
        int iIntValue;
        String title;
        UrlModel cover;
        Video video;
        String imprId;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        MovieDetailPresenter movieDetailPresenter;
        String extra;
        List<String> listLIZ;
        Integer num;
        Integer num2;
        Intrinsics.checkNotNullParameter(mvDetailModel, "mvDetailModel");
        mvDetailModel.LJII(this.isNote);
        this.mvDetailModel = mvDetailModel;
        if (!isViewValid()) {
            mobEnterMVDetailPerformance(false, false, System.currentTimeMillis() - this.startTime, "view is not valid ");
            return;
        }
        WelfareActivity welfareActivity = null;
        if (mvDetailModel.LIZIZ() == null && mvDetailModel.LIZLLL() == null) {
            if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().optCollectService() && ((((num = this.mvType) != null && num.intValue() == 1) || ((num2 = this.mvType) != null && num2.intValue() == 2)) && StringExtKt.isNotNullOrEmpty(this.mvLokiId))) {
                this.mvType = 14;
                refresh();
                return;
            }
            getMStatusView().reset(false);
            if (Intrinsics.areEqual(ProfileManager.VERSION, this.isFromShare)) {
                ToolsLogUtil.e(C0RK7.LIZIZ, "MovieDetailFragment_", "HalfMovieDetailFragment showError4, is from share");
                getMStatusView().showError4();
            } else {
                Integer numLIZJ = mvDetailModel.LIZJ();
                if (numLIZJ != null && numLIZJ.intValue() == 5371) {
                    ToolsLogUtil.e(C0RK7.LIZIZ, "HalfMovieDetailFragment showError, mvDetailModel.statusCode == LOW_VERSION_CODE");
                    getMStatusView().showError2();
                } else {
                    Integer numLIZJ2 = mvDetailModel.LIZJ();
                    if (numLIZJ2 != null && numLIZJ2.intValue() == 5370) {
                        ToolsLogUtil.e(C0RK7.LIZIZ, "HalfMovieDetailFragment showError, mvDetailModel.statusCode == NOT_SUPPORT");
                        getMStatusView().showError3();
                    } else {
                        ToolsLogUtil.e(C0RK7.LIZIZ, "HalfMovieDetailFragment showError, mvDetailModel.statusCode != LOW_VERSION_CODE");
                        getMStatusView().showError(true);
                    }
                }
            }
            mobEnterMVDetailPerformance(false, false, System.currentTimeMillis() - this.startTime, "template info is null, mvInfo:" + mvDetailModel.LIZIZ() + " template:" + mvDetailModel.LIZLLL());
            return;
        }
        this.mvInfo = mvDetailModel.LIZIZ();
        getViewModel().e = shouldShowSocialCameraStyle();
        MutableLiveData<C1342200kvH> mutableLiveData = this.movieRenderData;
        Integer num3 = this.mvType;
        if (num3 != null) {
            iIntValue = num3.intValue();
        } else {
            iIntValue = 0;
        }
        mutableLiveData.setValue(new C1342200kvH(iIntValue, mvDetailModel));
        getViewModel().cl1(mvDetailModel);
        shouldHideRecordView();
        C1332020ker mHotFragment = getMHotFragment();
        MvModel mvModelLIZIZ = mvDetailModel.LIZIZ();
        if (mvModelLIZIZ == null || (title = mvModelLIZIZ.getName()) == null) {
            TemplateResponseItem templateResponseItemLIZLLL = mvDetailModel.LIZLLL();
            if (templateResponseItemLIZLLL != null) {
                title = templateResponseItemLIZLLL.getTitle();
            } else {
                title = null;
            }
        }
        mHotFragment.P = title;
        C1332020ker mHotFragment2 = getMHotFragment();
        MvModel mvModelLIZIZ2 = mvDetailModel.LIZIZ();
        if (mvModelLIZIZ2 == null || (cover = mvModelLIZIZ2.getIconUrl()) == null) {
            TemplateResponseItem templateResponseItemLIZLLL2 = mvDetailModel.LIZLLL();
            if (templateResponseItemLIZLLL2 != null && (video = templateResponseItemLIZLLL2.getVideo()) != null) {
                cover = video.getCover();
            } else {
                cover = null;
            }
        }
        mHotFragment2.S = cover;
        getMHotFragment().Q = this.mvId;
        getMHotFragment().R = this.mvLokiId;
        getMHotFragment().T = this.mvType;
        getMHotFragment().f3219O = this.groupId;
        getMHotFragment().U = C432540Gqv.LIZIZ(mvDetailModel);
        getMStatusView().reset(true);
        getViewModel().fl1(true);
        LogPbBean logPbBeanLIZ = mvDetailModel.LIZ();
        String strValueOf = "";
        if (logPbBeanLIZ == null || (imprId = logPbBeanLIZ.getImprId()) == null) {
            imprId = "";
        }
        this.imprId = imprId;
        this.logPbBean.setImprId(imprId);
        String mobType = getMobType();
        setMvTypeString(mobType);
        TemplateResponseItem templateResponseItemLIZLLL3 = mvDetailModel.LIZLLL();
        if (templateResponseItemLIZLLL3 != null && (extra = templateResponseItemLIZLLL3.getExtra()) != null && (listLIZ = C1344100kyL.LIZ(extra)) != null && (!((ArrayList) listLIZ).isEmpty())) {
            this.mvAbility = CollectionsKt___CollectionsKt.joinToString$default(listLIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        mobEnterMVDetailPerformance(false, true, System.currentTimeMillis() - this.startTime, "success load");
        TemplateResponseItem templateResponseItemLIZLLL4 = mvDetailModel.LIZLLL();
        if (templateResponseItemLIZLLL4 != null && C1344100kyL.LIZJ(templateResponseItemLIZLLL4) && (movieDetailPresenter = this.mPresenter) != null) {
            movieDetailPresenter.LJJJJLI();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZ(this.logPbBean));
        eventMapBuilderNewBuilder.appendParam("group_id", this.groupId);
        eventMapBuilderNewBuilder.appendParam("mv_id", this.mvId);
        eventMapBuilderNewBuilder.appendParam("enter_method", getEnterMethod());
        long j = this.musicId;
        if (j > 0) {
            strValueOf = String.valueOf(j);
        }
        eventMapBuilderNewBuilder.appendParam("music_id", strValueOf);
        eventMapBuilderNewBuilder.appendParam("is_half_screen", Boolean.valueOf(C098S.LIZIZ(isHalfScreen().getValue())));
        String str = this.mNewSelectedMethod;
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("is_hint", Intrinsics.areEqual(str, "click_hint_mv_anchor") ? 1 : 0);
        }
        if (this.isNote) {
            eventMapBuilderNewBuilder.appendParam("pic_template_list", this.mvId);
        }
        if (StringExtKt.isNotNullOrEmpty(this.mvProvider)) {
            eventMapBuilderNewBuilder.appendParam("mv_provider", this.mvProvider);
        }
        ISocialCameraFollowShootService iSocialCameraFollowShootServiceLJ = C2252381Cz3.LIZIZ.LJ();
        String str2 = this.awemeId;
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        iSocialCameraFollowShootServiceLJ.LJII(eventMapBuilderNewBuilder, str2, false);
        eventMapBuilderNewBuilder.appendParam("mv_type", mobType);
        C1326250kVY.LIZIZ(this.trackingParams, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("mv_loki_id", this.mvLokiId);
        eventMapBuilderNewBuilder.appendParam("from_page", "detail_page");
        eventMapBuilderNewBuilder.appendParam("retry_times", this.retryTime);
        C1326250kVY.LIZIZ(this.activityMobJson, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("mv_ability", this.mvAbility);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_mv_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment", "com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment", "onLoadMovieSuccess", "(Lcom/ss/android/ugc/aweme/movie/model/MvDetailModel;)V", "0");
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yy3)) != null) {
            C1344010kyC welfareRecordBubbleHelper = getWelfareRecordBubbleHelper();
            FragmentActivity activity = getActivity();
            MvModel mvModel = this.mvInfo;
            if (mvModel != null) {
                welfareActivity = mvModel.getWelfareActivity();
            }
            welfareRecordBubbleHelper.LIZ(activity, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, welfareActivity);
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment, X.InterfaceC1323930kRo
    public void onScroll(int i, int i2) {
        super.onScroll(i, i2);
        C10XR c10xr = getWelfareRecordBubbleHelper().LIZ;
        if (c10xr != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c10xr);
        }
    }

    private final void jumpImuseTemplate(final String str, final RecordConfig recordConfig) {
        ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).asyncService("MovieDetailFragment", new IExternalService.ServiceLoadCallback() { // from class: X.0KiJ
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null) {
                    service.uiService().recordService().startTemplateChooseMedia(activity, str, recordConfig);
                }
            }
        });
    }

    public final void loadIconUrl(RemoteImageView remoteImageView, String str) {
        ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
        layoutParams.width = C1501905na.LIZ(108.0f);
        layoutParams.height = C1501905na.LIZ(24.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams);
        ViewExtensionFunctionsKt.setMargin(remoteImageView, -1, -1, C1501905na.LIZ(16.0f), -1);
        FrescoHelper.bindImage(remoteImageView, str);
        TrackerAttributionWrapper.LIZLLL("lv_creater_entrance_show", "com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment", "com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment", "loadIconUrl", "(Lcom/ss/android/ugc/aweme/base/ui/RemoteImageView;Ljava/lang/String;)V", "0");
        remoteImageView.setContentDescription(ExtKt.LIZIZ(R.string.__res_0x7f1174cc));
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.BaseDetailHalfFragment, com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment, com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment, com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        installWidgets();
        initObserver();
        observerState();
        initDynamicTemplate();
        super.onViewCreated(view, bundle);
        initViews(view);
        if (TextUtils.isEmpty(this.mvId)) {
            ToolsLogUtil.i(C0RK7.LIZIZ, "[HalfMovieDetailFragment.kt onViewCreated] tools detail, mvId is null");
            return;
        }
        MovieDetailPresenter movieDetailPresenter = new MovieDetailPresenter();
        this.mPresenter = movieDetailPresenter;
        movieDetailPresenter.LJJ(this);
        getMStatusView().setBuilder(createStatusViewBuilder());
        ViewGroup.LayoutParams layoutParams = getMStatusView().getLayoutParams();
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.height = -1;
        }
        getMStatusView().setPadding(0, 0, 0, UnitUtils.dp2px(160.0d));
        refresh();
        requestVideoFeatures();
        tryDirectJump();
        isNeedShowGoldMsgInStartRecord(view);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_half_screen", 0);
        eventMapBuilderNewBuilder.appendParam("enter_from", getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("enter_method", getEnterMethod());
        eventMapBuilderNewBuilder.appendParam("mv_type", getMobType());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mv_detail_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment", "com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
    }

    public final void setDetailUIModel(C087P c087p, long j) {
        boolean z;
        C1342130kvA c1342130kvA;
        TemplateResponseItem templateResponseItemLIZ;
        String imprId;
        C423220Gbt c423220Gbt;
        String imprId2;
        ArrayList<C423220Gbt> arrayListLIZLLL = c087p.LIZLLL();
        if (arrayListLIZLLL != null && !arrayListLIZLLL.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        String str = "";
        if (z) {
            mobFetchDetailInfo(false, j, "template is null data");
            c1342130kvA = new C1342130kvA();
            c1342130kvA.LJIIIIZZ(c087p.LIZIZ());
            c1342130kvA.LJIIIZ(c087p.LIZJ());
            LogPbBean logPbBean = new LogPbBean();
            LogPb logPbLIZ = c087p.LIZ();
            if (logPbLIZ != null && (imprId2 = logPbLIZ.getImprId()) != null) {
                str = imprId2;
            }
            logPbBean.setImprId(str);
            c1342130kvA.LJFF(logPbBean);
        } else {
            mobFetchDetailInfo(true, j, "success");
            c1342130kvA = new C1342130kvA();
            c1342130kvA.LJIIIIZZ(c087p.LIZIZ());
            c1342130kvA.LJIIIZ(c087p.LIZJ());
            ArrayList<C423220Gbt> arrayListLIZLLL2 = c087p.LIZLLL();
            if (arrayListLIZLLL2 != null && (c423220Gbt = arrayListLIZLLL2.get(0)) != null) {
                templateResponseItemLIZ = c423220Gbt.LIZ();
            } else {
                templateResponseItemLIZ = null;
            }
            c1342130kvA.LJIIJ(templateResponseItemLIZ);
            LogPbBean logPbBean2 = new LogPbBean();
            LogPb logPbLIZ2 = c087p.LIZ();
            if (logPbLIZ2 != null && (imprId = logPbLIZ2.getImprId()) != null) {
                str = imprId;
            }
            logPbBean2.setImprId(str);
            c1342130kvA.LJFF(logPbBean2);
        }
        onLoadMovieSuccess(c1342130kvA);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    public final void mobFetchDetailInfo(boolean z, long j, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", this.shootWay);
        String enterFrom = getEnterFrom();
        String str2 = "";
        if (enterFrom == null) {
            enterFrom = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        String str3 = this.mvId;
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("mv_id", str3);
        eventMapBuilderNewBuilder.appendParam("mv_loki_id", this.mvLokiId);
        Object obj = this.mvType;
        if (obj == null) {
            obj = "";
        }
        eventMapBuilderNewBuilder.appendParam("mv_type", obj);
        String str4 = this.mvSource;
        if (str4 != null) {
            str2 = str4;
        }
        eventMapBuilderNewBuilder.appendParam("mv_source", str2);
        eventMapBuilderNewBuilder.appendParam("status", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("error_msg", str);
        eventMapBuilderNewBuilder.appendParam("retry_times", this.retryTime);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tools_template_detail_fetch_head_info", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment", "com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment", "mobFetchDetailInfo", "(ZJLjava/lang/String;)V", "0");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    private final void mobEnterMVDetailPerformance(boolean z, boolean z2, long j, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", this.shootWay);
        String enterFrom = getEnterFrom();
        String str2 = "";
        if (enterFrom == null) {
            enterFrom = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        String str3 = this.mvId;
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("mv_id", str3);
        eventMapBuilderNewBuilder.appendParam("mv_loki_id", this.mvLokiId);
        Object obj = this.mvType;
        if (obj == null) {
            obj = "";
        }
        eventMapBuilderNewBuilder.appendParam("mv_type", obj);
        String str4 = this.mvSource;
        if (str4 != null) {
            str2 = str4;
        }
        eventMapBuilderNewBuilder.appendParam("mv_source", str2);
        eventMapBuilderNewBuilder.appendParam("event_status", !z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("success", z2 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("error_msg", str);
        eventMapBuilderNewBuilder.appendParam("retry_times", this.retryTime);
        eventMapBuilderNewBuilder.appendParam("mv_detail_type", "feed_detail");
        if (this.isNote) {
            eventMapBuilderNewBuilder.appendParam("pic_template_list", this.mvId);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tools_enter_mv_detail_performance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment", "com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment", "mobEnterMVDetailPerformance", "(ZZJLjava/lang/String;)V", "0");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    private final void launchAlbumUsePreset(String str, String str2, String str3, String str4, HashMap<String, String> map) {
        PixelPlasticEnterFrom pixelPlasticEnterFrom;
        String str5;
        boolean z;
        AiPortraitModelListResponse aiPortraitModelListResponsePeekContent;
        String strOptString;
        System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("pass_through_mob_params", map);
        try {
            if (StringExtKt.isNotNullOrEmpty(this.trackingParams) && (strOptString = new JSONObject(this.trackingParams).optString("sucai_type")) != null) {
                linkedHashMap.put("trends_page_sucai_type", strOptString);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mov1.hal1.hal4", "laualbusepre13", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (Intrinsics.areEqual(getEnterFrom(), "publish_card")) {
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
        String str6 = this.activityMobJson;
        if (str6 == null) {
            str6 = "";
        }
        linkedHashMap.put("activity_mob_json", str6);
        C693630R2o<AiPortraitModelListResponse> multiPortraitDataList = ((MovieDetailState) getState(getViewModel())).getMultiPortraitDataList();
        if (multiPortraitDataList != null && (aiPortraitModelListResponsePeekContent = multiPortraitDataList.peekContent()) != null) {
            linkedHashMap.put("ai_creation_multi_lora_portrait_data", aiPortraitModelListResponsePeekContent);
        }
        HashMap map2 = new HashMap();
        String str7 = this.featuresJson;
        if (str7 != null && !StringsKt__StringsKt.isBlank(str7)) {
            z = false;
        } else {
            z = true;
        }
        if ((!z) && str7 != null) {
            map2.put("extra_features_json", str7);
        }
        Creation creation = CreationDslKt.creation(new ALambdaS1S4400000_9(this, (HalfMovieDetailFragment) str, str2, str4, str3, (String) linkedHashMap, (Map<String, Object>) pixelPlasticEnterFrom, (PixelPlasticEnterFrom) map2, (HashMap<String, Object>) 0));
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS482S0200000_9(this, creation, 44));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
