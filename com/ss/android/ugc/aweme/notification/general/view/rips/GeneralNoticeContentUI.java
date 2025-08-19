package com.ss.android.ugc.aweme.notification.general.view.rips;

import X.AnonymousClass1582;
import X.C00D8;
import X.C0URK;
import X.C1034140cuP;
import X.C1313204yF;
import X.C1363380lTR;
import X.C1471205id;
import X.C157A;
import X.C157D;
import X.C15AD;
import X.C15AF;
import X.C15AH;
import X.C15AJ;
import X.C15AK;
import X.C15AM;
import X.C15AN;
import X.C15AU;
import X.C1867490yaW;
import X.C1867580yaf;
import X.C20460614v3;
import X.C2047507tO;
import X.C205075156g;
import X.C205154159h;
import X.C817760Vvn;
import X.C851220XKr;
import X.InterfaceC1512505pI;
import X.InterfaceC1728110uxi;
import X.InterfaceC205156159j;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS78S0100000_41;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.experiment.AbTestNoticeClassification;
import com.ss.android.ugc.aweme.experiment.GeneralNoticeCompactStyleExperiment;
import com.ss.android.ugc.aweme.experiment.NoticePreferenceSwitch;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.message.redPoint.RedPointManager;
import com.ss.android.ugc.aweme.notice.api.utils.YellowPointMonitorUtils;
import com.ss.android.ugc.aweme.notification.fragment.GeneralNoticeRipsFragment;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeContentApi;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTitleLogicApi;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTopBusinessLogicApi;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTypeListApi;
import com.ss.android.ugc.aweme.notification.general.view.rips.logic.GeneralNoticeContentUILogic;
import com.ss.android.ugc.aweme.notification.general.view.rips.state.LoadingState;
import com.ss.android.ugc.aweme.notification.general.viewmodel.GeneralNotificationViewModel;
import com.ss.android.ugc.aweme.notification.session.NoticeSessionProcessor;
import com.ss.android.ugc.aweme.notification.view.FixedLinearlayoutManager;
import com.ss.android.ugc.aweme.notification.view.NotificationRecyclerView;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.MessageExtraStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeFoldStruct;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.ALambdaS978S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes37.dex */
public final class GeneralNoticeContentUI extends NestedRipsUI<GeneralNoticeContentUILogic, C15AF> implements InterfaceC1512505pI, IGeneralNoticeContentApi, InterfaceC205156159j {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C15AM Companion;
    public static final ConcurrentHashMap<String, Boolean> pageLifeMap;
    public final Set<String> alreadyClickNoticeIdSet;
    public final Set<String> alreadyReadedNoticeIdSet;
    public final Function2<Integer, View, Unit> bindCallback;
    public final Function1<C2047507tO, Unit> callback;
    public C15AD generalNoticeParams;
    public boolean hasClickUnreadTipsView;
    public boolean hasShowLastUnreadItemAnim;
    public final ReadOnlyProperty iGeneralNoticeTitleApi$delegate;
    public final ReadOnlyProperty iGeneralNoticeTopBusinessLogicApi$delegate;
    public boolean isFirstResume;
    public C15AU mAdapter;
    public DoubleBallSwipeRefreshLayout mDoubleBallSwipeRefreshLayout;
    public final ReadOnlyProperty mGeneralNoticeTypeListApi$delegate;
    public boolean mIsFirstRefreshResult;
    public DoubleColorBallAnimationView mLoadingView;
    public NotificationRecyclerView mRecyclerView;
    public boolean mShowError;
    public DuxVacantView mStatusView;
    public DmtTextView mUnreadMessageTipsCount;
    public View mUnreadMessageTipsView;
    public HashMap<String, MessageExtraStruct> messageExtraBuffer;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d270e;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeContentApi
    public C15AU getAdapter() {
        return this.mAdapter;
    }

    public final Function1<C2047507tO, Unit> getCallback() {
        return this.callback;
    }

    @Override // X.InterfaceC205156159j
    public String getPageEnterFrom() {
        return this.generalNoticeParams.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C15AF initialState() {
        return new C15AF(0);
    }

    private final int getUnreadTipsCount() {
        return Math.min(this.generalNoticeParams.LJI, 99);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC205156159j
    public boolean canShowTopFold() {
        return ((GeneralNoticeContentUILogic) getLogic()).canShowTopFold();
    }

    public final IGeneralNoticeTitleLogicApi getIGeneralNoticeTitleApi() {
        return (IGeneralNoticeTitleLogicApi) this.iGeneralNoticeTitleApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final IGeneralNoticeTopBusinessLogicApi getIGeneralNoticeTopBusinessLogicApi() {
        return (IGeneralNoticeTopBusinessLogicApi) this.iGeneralNoticeTopBusinessLogicApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final IGeneralNoticeTypeListApi getMGeneralNoticeTypeListApi() {
        return (IGeneralNoticeTypeListApi) this.mGeneralNoticeTypeListApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // X.InterfaceC205156159j
    public RecyclerView.LayoutManager getRecyclerViewLayoutManager() {
        NotificationRecyclerView notificationRecyclerView = this.mRecyclerView;
        if (notificationRecyclerView != null) {
            return notificationRecyclerView.getLayoutManager();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC205156159j
    public List<NoticeFoldStruct> getTopFoldList() {
        return ((GeneralNoticeContentUILogic) getLogic()).getTopFoldList();
    }

    public final void netError() {
        Worker.postMain(new Runnable() { // from class: X.15AC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DuxVacantView duxVacantView;
                IGeneralNoticeTopBusinessLogicApi iGeneralNoticeTopBusinessLogicApi = this.a.getIGeneralNoticeTopBusinessLogicApi();
                if (iGeneralNoticeTopBusinessLogicApi != null && iGeneralNoticeTopBusinessLogicApi.canShowBusinessSubTabList() && (duxVacantView = this.a.mStatusView) != null) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.bottomMargin = (int) UIUtils.dip2Px(this.a.getMyView().getContext(), 52.5f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxVacantView, layoutParams);
                }
                this.a.showErrorStatus();
                C1745020vOz.LIZIZ(this.a.getMyView().getContext(), R.string.network_unavailable, 0, 12);
            }
        }, 100);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        pageLifeMap.clear();
        this.alreadyClickNoticeIdSet.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeContentApi
    public void onRefresh() {
        ((GeneralNoticeContentUILogic) getLogic()).onRefresh(-1);
    }

    public final void showLoadMoreError() {
        C15AU c15au = this.mAdapter;
        if (c15au == null) {
            return;
        }
        c15au.LLLLLLZZ();
    }

    public final void resetStatusView() {
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.mLoadingView;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(8);
        }
        DuxVacantView duxVacantView = this.mStatusView;
        if (duxVacantView != null) {
            duxVacantView.setVisibility(8);
        }
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.mDoubleBallSwipeRefreshLayout;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.LJIIIIZZ(false, false);
        }
    }

    public final void showLoadMoreLoading() {
        C15AU c15au = this.mAdapter;
        if (c15au == null) {
            return;
        }
        c15au.showLoadMoreLoading();
        PlatformAbility.LIZIZ.getSocialNotice().LJJLJ(this.generalNoticeParams.LIZJ, 4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1512505pI
    public void loadMore() {
        int iIntValue;
        Integer businessTabId;
        if (!((GeneralNoticeContentUILogic) getLogic()).isLoadingMore()) {
            ((GeneralNoticeContentUILogic) getLogic()).cancelPreTask();
        }
        GeneralNoticeContentUILogic generalNoticeContentUILogic = (GeneralNoticeContentUILogic) getLogic();
        int i = this.generalNoticeParams.LIZ;
        IGeneralNoticeTopBusinessLogicApi iGeneralNoticeTopBusinessLogicApi = getIGeneralNoticeTopBusinessLogicApi();
        if (iGeneralNoticeTopBusinessLogicApi != null && (businessTabId = iGeneralNoticeTopBusinessLogicApi.getBusinessTabId()) != null) {
            iIntValue = businessTabId.intValue();
        } else {
            iIntValue = 0;
        }
        String str = this.generalNoticeParams.LJIIL;
        if (str == null) {
            str = "";
        }
        generalNoticeContentUILogic.loadMoreList(i, iIntValue, str);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        super.onResume();
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap<String, String> map = C1867580yaf.LIZ;
        C1867580yaf.LIZ(System.currentTimeMillis() - jCurrentTimeMillis, "GeneralNoticeFragment_onResume");
        if (this.isFirstResume) {
            this.isFirstResume = false;
            return;
        }
        try {
            C15AU c15au = this.mAdapter;
            if (c15au != null) {
                c15au.notifyDataSetChanged();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.gen.v.ri.gen39", "ores3", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void showLoadError() {
        C15AU c15au = this.mAdapter;
        if (c15au == null) {
            return;
        }
        if (c15au.isShowFooter()) {
            c15au.setShowFooter(false);
            c15au.notifyDataSetChanged();
        }
        showErrorStatus();
        c15au.clearData();
        View view = this.mUnreadMessageTipsView;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GeneralNoticeContentUI.class, "mGeneralNoticeTypeListApi", "getMGeneralNoticeTypeListApi()Lcom/ss/android/ugc/aweme/notification/general/view/rips/api/IGeneralNoticeTypeListApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GeneralNoticeContentUI.class, "iGeneralNoticeTopBusinessLogicApi", "getIGeneralNoticeTopBusinessLogicApi()Lcom/ss/android/ugc/aweme/notification/general/view/rips/api/IGeneralNoticeTopBusinessLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GeneralNoticeContentUI.class, "iGeneralNoticeTitleApi", "getIGeneralNoticeTitleApi()Lcom/ss/android/ugc/aweme/notification/general/view/rips/api/IGeneralNoticeTitleLogicApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        Companion = new C15AM();
        pageLifeMap = new ConcurrentHashMap<>();
    }

    private final void showEmptyStatus() {
        changeLoadingViewStatus(false);
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.mDoubleBallSwipeRefreshLayout;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.LJIIIIZZ(false, false);
        }
        DuxVacantView duxVacantView = this.mStatusView;
        if (duxVacantView != null) {
            duxVacantView.setVisibility(0);
            AhaUtil.Companion companion = AhaUtil.Companion;
            companion.getClass();
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f111ef9);
            String str = "";
            if (strLJFF == null) {
                strLJFF = "";
            }
            duxVacantView.setTitle(strLJFF);
            companion.getClass();
            String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f113fe8);
            if (strLJFF2 != null) {
                str = strLJFF2;
            }
            duxVacantView.setDesc(str);
            duxVacantView.getTitleView().setTextSize(1, 17.0f);
            duxVacantView.getStatusImageView().setImageResource(R.drawable.__res_0x7f08348c);
            duxVacantView.getStatusImageView().setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            duxVacantView.getBtnView().setVisibility(8);
        }
    }

    public final void showErrorStatus() {
        C15AU c15au = this.mAdapter;
        if (c15au != null) {
            c15au.clearData();
        }
        changeLoadingViewStatus(false);
        this.mShowError = true;
        DuxVacantView duxVacantView = this.mStatusView;
        if (duxVacantView != null) {
            duxVacantView.setVisibility(0);
            AhaUtil.Companion.getClass();
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f110b75);
            if (strLJFF == null) {
                strLJFF = "网络错误";
            }
            duxVacantView.setTitle(strLJFF);
            duxVacantView.getTitleView().setTextSize(1, 17.0f);
            String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f110afb);
            if (strLJFF2 == null) {
                strLJFF2 = "请检查网络连接后重试";
            }
            duxVacantView.setDesc(strLJFF2);
            duxVacantView.getStatusImageView().setImageResource(R.drawable.__res_0x7f08348a);
            duxVacantView.getStatusImageView().setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            duxVacantView.getBtnView().setText("刷新");
            DuxButton btnView = duxVacantView.getBtnView();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(btnView, new ACListenerS16S0200000_2(btnView, this, 839));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showLoadEmpty() {
        DuxVacantView duxVacantView;
        PlatformAbility.LIZIZ.getSocialNotice().onSuccess(this.generalNoticeParams.LIZJ);
        C15AU c15au = this.mAdapter;
        if (c15au == null) {
            return;
        }
        View view = this.mUnreadMessageTipsView;
        if (view != null) {
            view.setVisibility(8);
        }
        c15au.clearData();
        this.mShowError = false;
        if (((GeneralNoticeContentUILogic) getLogic()).canShowTopFoldList()) {
            c15au.setShowFooter(true);
            c15au.notifyDataSetChanged();
            c15au.LLLLLLLLLL();
            resetStatusView();
            return;
        }
        c15au.setShowFooter(false);
        c15au.notifyDataSetChanged();
        IGeneralNoticeTopBusinessLogicApi iGeneralNoticeTopBusinessLogicApi = getIGeneralNoticeTopBusinessLogicApi();
        if (iGeneralNoticeTopBusinessLogicApi != null && iGeneralNoticeTopBusinessLogicApi.canShowBusinessSubTabList() && (duxVacantView = this.mStatusView) != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.bottomMargin = (int) UIUtils.dip2Px(getMyView().getContext(), 52.5f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxVacantView, layoutParams);
        }
        showEmptyStatus();
    }

    private final void adaptBigFontMode() {
        View view;
        Context context = getMyView().getContext();
        if ((context instanceof FragmentActivity) && context != null && (view = this.mUnreadMessageTipsView) != null) {
            float f = 20;
            GeneralNoticeRipsFragment.j.getClass();
            float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, ((GeneralNoticeRipsFragment.f11451m.getValue().floatValue() * f) + f) / 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060004));
            gradientDrawable.setCornerRadii(new float[]{fRoundToInt, fRoundToInt, 0.0f, 0.0f, 0.0f, 0.0f, fRoundToInt, fRoundToInt});
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060056));
            gradientDrawable2.setCornerRadii(new float[]{fRoundToInt, fRoundToInt, 0.0f, 0.0f, 0.0f, 0.0f, fRoundToInt, fRoundToInt});
            view.setBackground(new LayerDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2}));
        }
    }

    private final void initData() {
        boolean z;
        Context context;
        if (this.generalNoticeParams.LIZJ > 1000) {
            AnonymousClass1582.LIZIZ++;
            int i = AnonymousClass1582.LIZIZ;
            if (this.generalNoticeParams.LIZJ > 1000) {
                z = true;
            } else {
                z = false;
            }
            ConcurrentHashMap<Integer, Long> concurrentHashMap = C205075156g.LIZ;
            if (NoticePreferenceSwitch.LIZ() && z) {
                C205075156g.LIZJ.put(Integer.valueOf(i), new C0URK(SystemClock.elapsedRealtime()));
            }
            Context context2 = getMyView().getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            int intExtra = ((Activity) context2).getIntent().getIntExtra("unRead_message_count", -1);
            int i2 = this.generalNoticeParams.LIZ;
            if (YellowPointMonitorUtils.LIZ()) {
                YellowPointMonitorUtils.LIZJ.LIZ.put(Integer.valueOf(i2), Integer.valueOf(intExtra));
            }
            C15AU c15au = this.mAdapter;
            if (c15au != null) {
                c15au.C = this;
            }
            NotificationRecyclerView notificationRecyclerView = this.mRecyclerView;
            if (notificationRecyclerView != null) {
                context = notificationRecyclerView.getContext();
            } else {
                context = null;
            }
            FixedLinearlayoutManager fixedLinearlayoutManager = new FixedLinearlayoutManager(context, 0);
            fixedLinearlayoutManager.setStackFromEnd(false);
            NotificationRecyclerView notificationRecyclerView2 = this.mRecyclerView;
            if (notificationRecyclerView2 != null) {
                notificationRecyclerView2.setLayoutManager(fixedLinearlayoutManager);
            }
            View view = this.mUnreadMessageTipsView;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS78S0100000_41(this, 3));
            }
            C15AU c15au2 = this.mAdapter;
            if (c15au2 != null) {
                c15au2.l = true;
            }
            onRefresh(i);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initData error,cause mType is illegal:");
        sb.append(this.generalNoticeParams.LIZJ);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    private final void initRecyclerView() {
        LiveData liveData;
        NotificationRecyclerView notificationRecyclerView;
        NotificationRecyclerView notificationRecyclerView2 = this.mRecyclerView;
        Intrinsics.checkNotNull(notificationRecyclerView2);
        Context context = getMyView().getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        notificationRecyclerView2.addOnScrollListener(new C1363380lTR(context));
        PlatformAbility.LIZIZ.getPerfOpt().LJIILIIL(this.mRecyclerView);
        C15AU c15au = this.mAdapter;
        if (c15au != null) {
            c15au.o = this;
        }
        C15AU c15au2 = this.mAdapter;
        if (c15au2 != null) {
            c15au2.setShowFooter(false);
        }
        C15AU c15au3 = this.mAdapter;
        if (c15au3 != null) {
            c15au3.LLLLLLLLLL();
        }
        NotificationRecyclerView notificationRecyclerView3 = this.mRecyclerView;
        Intrinsics.checkNotNull(notificationRecyclerView3);
        notificationRecyclerView3.setAdapter(this.mAdapter);
        if (!this.generalNoticeParams.LJIILIIL && (notificationRecyclerView = this.mRecyclerView) != null) {
            notificationRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.15AP
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    if (parent.getChildAdapterPosition(view) == 0) {
                        GeneralNoticeRipsFragment.j.getClass();
                        outRect.top = GeneralNoticeRipsFragment.l;
                    }
                }
            });
        }
        Context context2 = getMyView().getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        GeneralNotificationViewModel generalNotificationViewModelLIZ = C1471205id.LIZ((FragmentActivity) context2);
        if (generalNotificationViewModelLIZ != null && (liveData = (LiveData) generalNotificationViewModelLIZ.b.getValue()) != null) {
            Context context3 = getMyView().getContext();
            Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            liveData.observe((ComponentActivity) context3, new C1313204yF(new ALambdaS925S0100000_41(this, 66)));
        }
    }

    private final void observeFields() {
        RipsLiveDataDslKt.LIZIZ(getUiState(), new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeContentUI.observeFields.1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C15AF) obj).d;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C15AF) obj).d = (BaseNotice) obj2;
            }
        }).observe(getLifecycleOwner(), new C1313204yF(new ALambdaS925S0100000_41(this, 71)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeContentUI.observeFields.3
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C15AF) obj).b;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C15AF) obj).b = (C15AH) obj2;
            }
        }).observe(getLifecycleOwner(), new C1313204yF(new ALambdaS925S0100000_41(this, 72)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeContentUI.observeFields.5
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C15AF) obj).c;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C15AF) obj).c = (C15AK) obj2;
            }
        }).observe(getLifecycleOwner(), new C1313204yF(new ALambdaS925S0100000_41(this, 73)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeContentUI.observeFields.7
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C15AF) obj).a;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C15AF) obj).a = (LoadingState) obj2;
            }
        }).observe(getLifecycleOwner(), new C1313204yF(new ALambdaS925S0100000_41(this, 74)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeContentUI.observeFields.9
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C15AF) obj).f);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C15AF) obj).f = ((Boolean) obj2).booleanValue();
            }
        }).observe(getLifecycleOwner(), new C1313204yF(new ALambdaS925S0100000_41(this, 67)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeContentUI.observeFields.11
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C15AF) obj).g;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C15AF) obj).g = (Integer) obj2;
            }
        }).observe(getLifecycleOwner(), new C1313204yF(new ALambdaS925S0100000_41(this, 68)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeContentUI.observeFields.13
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C15AF) obj).e;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C15AF) obj).e = (List) obj2;
            }
        }).observe(getLifecycleOwner(), new C1313204yF(new ALambdaS925S0100000_41(this, 69)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeContentUI.observeFields.15
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C15AF) obj).h;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C15AF) obj).h = (C15AN) obj2;
            }
        }).observe(getLifecycleOwner(), new C1313204yF(new ALambdaS925S0100000_41(this, 70)));
    }

    public final void changeLoadingViewStatus(boolean z) {
        int i;
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.mLoadingView;
        if (doubleColorBallAnimationView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            doubleColorBallAnimationView.setVisibility(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeContentApi
    public void jump(Map<String, String> eventParams) {
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        ((GeneralNoticeContentUILogic) getLogic()).jump(eventParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onRefresh(int i) {
        ((GeneralNoticeContentUILogic) getLogic()).onRefresh(i);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initView(myView);
        initRecyclerView();
        initData();
        observeFields();
    }

    @Override // com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeContentApi
    public void switchNoticeType(C1034140cuP selectedType) {
        Intrinsics.checkNotNullParameter(selectedType, "selectedType");
        NotificationRecyclerView notificationRecyclerView = this.mRecyclerView;
        if (notificationRecyclerView != null) {
            notificationRecyclerView.scrollToPosition(0);
        }
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.mDoubleBallSwipeRefreshLayout;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.setRefreshing(true);
        }
        onRefresh();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object obj = getInjectionAware().get(Context.class, null);
        if (!(obj instanceof FragmentActivity)) {
            obj = null;
        }
        Context context = (Context) obj;
        if (context != null) {
            boolean z = C15AJ.LIZ;
            View viewLIZ = C15AJ.LIZ((Activity) context, layoutResource(), new ALambdaS566S0200000_41(parent, this, 76));
            if (viewLIZ != null) {
                return viewLIZ;
            }
        }
        return super.onCreateView(parent);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GeneralNoticeContentUI(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        DisplayTiming displayTiming = DisplayTiming.WithFirstFrame;
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.High, displayTiming);
        this.generalNoticeParams = (C15AD) getInjectionAware().get(C15AD.class, null);
        this.mGeneralNoticeTypeListApi$delegate = getInjectionAware().LJIIIZ(this, IGeneralNoticeTypeListApi.class, null);
        this.isFirstResume = true;
        this.alreadyReadedNoticeIdSet = new LinkedHashSet();
        this.alreadyClickNoticeIdSet = new LinkedHashSet();
        this.iGeneralNoticeTopBusinessLogicApi$delegate = getInjectionAware().LJI(this, IGeneralNoticeTopBusinessLogicApi.class, null);
        this.iGeneralNoticeTitleApi$delegate = getInjectionAware().LJI(this, IGeneralNoticeTitleLogicApi.class, null);
        this.callback = new ALambdaS925S0100000_41(this, 65);
        this.messageExtraBuffer = new HashMap<>();
        this.bindCallback = new ALambdaS978S0100000_41(this, 6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC205156159j
    public void handleClickFoldNotice(NoticeFoldStruct foldNotice) {
        Object next;
        int iIntValue;
        Intrinsics.checkNotNullParameter(foldNotice, "foldNotice");
        Iterator<T> it = ((GeneralNoticeContentUILogic) getLogic()).getTopFoldList().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((NoticeFoldStruct) next).LIZJ() == foldNotice.LIZJ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NoticeFoldStruct noticeFoldStruct = (NoticeFoldStruct) next;
        if (noticeFoldStruct != null) {
            C157D socialNotice = PlatformAbility.LIZIZ.getSocialNotice();
            Context context = getMyView().getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            int iLIZJ = noticeFoldStruct.LIZJ() + 1000;
            if (!Intrinsics.areEqual(this.generalNoticeParams.LIZIZ, "homepage_navigation") && !Intrinsics.areEqual(this.generalNoticeParams.LIZIZ, "notification_navigation") && !Intrinsics.areEqual(this.generalNoticeParams.LIZIZ, "personal_homepage") && !Intrinsics.areEqual(this.generalNoticeParams.LIZIZ, "personal_navigation")) {
                RedPointManager redPointManager = RedPointManager.y;
                int iLIZJ2 = noticeFoldStruct.LIZJ();
                iIntValue = redPointManager.LJIIIZ(iLIZJ2);
                C157A.LIZ(iLIZJ2, iIntValue, null);
            } else {
                Integer numLJI = noticeFoldStruct.LJI();
                if (numLJI != null) {
                    iIntValue = numLJI.intValue();
                } else {
                    iIntValue = 0;
                }
            }
            String name = noticeFoldStruct.getName();
            Intent intent = new Intent();
            intent.putExtra("hide_back_unread_count", this.generalNoticeParams.LIZLLL);
            intent.putExtra("notice_demote_status", noticeFoldStruct.LIZ());
            intent.putExtra("enter_from", this.generalNoticeParams.LIZIZ);
            socialNotice.LJIILIIL(context, iLIZJ, iIntValue, name, intent);
            noticeFoldStruct.LJIIIZ(0);
            noticeFoldStruct.LJIIIIZZ();
        }
        C15AU c15au = this.mAdapter;
        if (c15au != null) {
            c15au.notifyItemChanged(0);
        }
    }

    private final void initView(View view) {
        String string;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (GeneralNoticeCompactStyleExperiment.LIZ(this.generalNoticeParams.LIZIZ) && PlatformAbility.LIZIZ.getApplication().isNightMode() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sd__res_0x7f0a799c)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getMyView().getContext(), R.color.__res_0x7f060004));
        }
        if (C205154159h.LIZ(this.generalNoticeParams.LIZIZ)) {
            ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bix)).inflate();
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jw_);
            this.mDoubleBallSwipeRefreshLayout = doubleBallSwipeRefreshLayout;
            if (doubleBallSwipeRefreshLayout != null) {
                doubleBallSwipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.15AL
                    @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
                    public final void onRefresh() {
                        this.a.onRefresh();
                    }
                });
            }
        } else {
            ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.biw)).inflate();
        }
        this.mLoadingView = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.loading);
        this.mStatusView = (DuxVacantView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sed);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.notification.view.NotificationRecyclerView");
        NotificationRecyclerView notificationRecyclerView = (NotificationRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.mRecyclerView = notificationRecyclerView;
        SimpleItemAnimator simpleItemAnimator = (SimpleItemAnimator) notificationRecyclerView.getItemAnimator();
        Intrinsics.checkNotNull(simpleItemAnimator);
        simpleItemAnimator.setSupportsChangeAnimations(false);
        Lazy lazy = AbTestNoticeClassification.LIZ;
        if (!AbTestNoticeClassification.LIZIZ && getUnreadTipsCount() > C00D8.LIZ && this.generalNoticeParams.LJIILIIL) {
            View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3uo_res_0x7f0ac1a0)).inflate();
            this.mUnreadMessageTipsView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3um_res_0x7f0ac19e);
            DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3uj_res_0x7f0ac19b);
            this.mUnreadMessageTipsCount = dmtTextView;
            if (dmtTextView != null) {
                Context contextLJIIIIZZ = getRipsContext().LJIIIIZZ();
                if (contextLJIIIIZZ != null) {
                    string = contextLJIIIIZZ.getString(R.string.__res_0x7f110bbc, Integer.valueOf(getUnreadTipsCount()));
                } else {
                    string = null;
                }
                dmtTextView.setText(string);
            }
        }
        int i = this.generalNoticeParams.LIZJ;
        Context context = getMyView().getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C15AD c15ad = this.generalNoticeParams;
        this.mAdapter = new C15AU(i, c15ad.LJI, (FragmentActivity) context, c15ad.LIZIZ);
        adaptBigFontMode();
    }

    public final void onLoadMoreResult(List<? extends BaseNotice> list, boolean z) {
        Integer numValueOf;
        IMModuleTag iMModuleTag = IMModuleTag.GENERAL_NOTICE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadMoreResult, loadMore type, list?.size = ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        PlatformAbility.LIZIZ.getSocialNotice().onSuccess(this.generalNoticeParams.LIZJ);
        C15AU c15au = this.mAdapter;
        if (c15au == null || list == null) {
            return;
        }
        c15au.setData(list);
        c15au.notifyDataSetChanged();
        if (z) {
            c15au.resetLoadMoreState();
        } else {
            c15au.LLLLLLLLLL();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0094  */
    @Override // X.InterfaceC205156159j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.recyclerview.widget.RecyclerView.ViewHolder createGeneralNotificationHolder(android.view.ViewGroup r13, int r14) {
        /*
            r12 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r0 = 2147483647(0x7fffffff, float:NaN)
            java.lang.String r3 = "null cannot be cast to non-null type android.app.Activity"
            if (r14 != r0) goto L39
            com.ss.android.ugc.aweme.notification.general.FoldNoticeViewHolder r6 = new com.ss.android.ugc.aweme.notification.general.FoldNoticeViewHolder
            boolean r0 = X.C15AJ.LIZ
            android.view.View r0 = r12.getMyView()
            android.content.Context r2 = r0.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)
            android.app.Activity r2 = (android.app.Activity) r2
            kotlin.jvm.internal.ALambdaS832S0100000_1 r1 = new kotlin.jvm.internal.ALambdaS832S0100000_1
            r0 = 364(0x16c, float:5.1E-43)
            r1.<init>(r13, r0)
            r0 = 2131559664(0x7f0d04f0, float:1.8744678E38)
            android.view.View r0 = X.C15AJ.LIZ(r2, r0, r1)
            r6.<init>(r0)
            r6.b = r12
            com.ss.android.ugc.aweme.notification.adapter.general.GeneralNotificationFoldAdapter r1 = r6.d
            java.lang.String r0 = r12.getPageEnterFrom()
            r1.d = r0
            return r6
        L39:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GENERAL_NOTICE
            java.lang.String r0 = "createGeneralNotificationHolder start"
            r1 = 0
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r1)
            com.ss.android.ugc.aweme.notification.general.GeneralNotificationHolder r6 = new com.ss.android.ugc.aweme.notification.general.GeneralNotificationHolder
            boolean r0 = X.C15AJ.LIZ
            X.15AM r0 = com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeContentUI.Companion
            r0.getClass()
            int r5 = X.C15AM.LIZ(r14)
            android.view.View r0 = r12.getMyView()
            android.content.Context r4 = r0.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r3)
            android.app.Activity r4 = (android.app.Activity) r4
            kotlin.jvm.internal.ALambdaS185S0101000_41 r3 = new kotlin.jvm.internal.ALambdaS185S0101000_41
            r0 = 5
            r3.<init>(r13, r14, r0)
            android.view.View r7 = X.C15AJ.LIZ(r4, r5, r3)
            kotlin.jvm.functions.Function1<X.07tO, kotlin.Unit> r8 = r12.callback
            java.util.HashMap<java.lang.String, com.ss.android.ugc.aweme.socialnotice.bean.MessageExtraStruct> r9 = r12.messageExtraBuffer
            boolean r0 = com.ss.android.ugc.aweme.experiment.AbTestNoticeClassification.LIZIZ
            if (r0 != 0) goto L94
            X.15AD r4 = r12.generalNoticeParams
            int r3 = r4.LJI
            int r0 = X.C00D8.LIZ
            if (r3 <= r0) goto L94
            boolean r0 = r4.LJIILIIL
            if (r0 == 0) goto L94
            kotlin.jvm.functions.Function2<java.lang.Integer, android.view.View, kotlin.Unit> r10 = r12.bindCallback
        L7b:
            X.15AD r0 = r12.generalNoticeParams
            java.lang.String r11 = r0.LIZIZ
            boolean r0 = X.C205154159h.LIZ(r11)
            if (r0 == 0) goto L92
            com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTypeListApi r13 = r12.getMGeneralNoticeTypeListApi()
        L89:
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r0 = "createGeneralNotificationHolder end"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r1)
            return r6
        L92:
            r13 = r1
            goto L89
        L94:
            r10 = r1
            goto L7b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeContentUI.createGeneralNotificationHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    public final void onRefreshResult(List<? extends BaseNotice> list, boolean z) {
        Integer numValueOf;
        IMModuleTag iMModuleTag = IMModuleTag.GENERAL_NOTICE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRefreshResult, loadMore type, list?.size = ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        PlatformAbility.LIZIZ.getSocialNotice().onSuccess(this.generalNoticeParams.LIZJ);
        C15AU c15au = this.mAdapter;
        if (c15au == null) {
            return;
        }
        c15au.setShowFooter(true);
        if (list == null) {
            return;
        }
        if (!z) {
            c15au.LLLLLLLLLL();
        } else {
            c15au.resetLoadMoreState();
        }
        NoticeSessionProcessor noticeSessionProcessor = C20460614v3.a;
        C20460614v3.LIZLLL(list, this.generalNoticeParams.LIZ, false, null);
        resetStatusView();
        c15au.setData(list);
        c15au.notifyDataSetChanged();
        NotificationRecyclerView notificationRecyclerView = this.mRecyclerView;
        if (notificationRecyclerView != null) {
            notificationRecyclerView.scrollToPosition(0);
        }
        if (!AbTestNoticeClassification.LIZIZ && getUnreadTipsCount() > C00D8.LIZ && this.generalNoticeParams.LJIILIIL && !this.mIsFirstRefreshResult) {
            View view = this.mUnreadMessageTipsView;
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            View view2 = this.mUnreadMessageTipsView;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        this.mIsFirstRefreshResult = true;
        if (Intrinsics.areEqual(this.generalNoticeParams.LIZIZ, "homepage_navigation") || Intrinsics.areEqual(this.generalNoticeParams.LIZIZ, "notification_navigation") || Intrinsics.areEqual(this.generalNoticeParams.LIZIZ, "personal_homepage") || Intrinsics.areEqual(this.generalNoticeParams.LIZIZ, "personal_navigation")) {
            C851220XKr.LIZIZ.LJ();
        }
        C1867490yaW c1867490yaW = C1867580yaf.LIZIZ;
        if (c1867490yaW.LIZ > 0) {
            c1867490yaW.LIZLLL = System.currentTimeMillis();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0144  */
    @Override // X.InterfaceC205156159j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindBasicViewHolder(final androidx.recyclerview.widget.RecyclerView.ViewHolder r32, final com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r33, final java.lang.String r34, int r35, int r36, int r37) {
        /*
            Method dump skipped, instructions count: 682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeContentUI.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, java.lang.String, int, int, int):void");
    }
}
