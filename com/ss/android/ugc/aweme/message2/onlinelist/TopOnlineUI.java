package com.ss.android.ugc.aweme.message2.onlinelist;

import X.C1736950vBy;
import X.C1738320vEB;
import X.C1849320y7D;
import X.C1850800y9b;
import X.C1851440yAd;
import X.C1851600yAt;
import X.C1852670yCc;
import X.C1852690yCe;
import X.C1852770yCm;
import X.C1852780yCn;
import X.C1853280yDb;
import X.C1854520yFb;
import X.C1864940yWP;
import X.C1866710yZG;
import X.C1881380ywv;
import X.C1I31;
import X.C579310Mh4;
import X.C962640b35;
import X.C963210b40;
import X.C969000bDL;
import X.InterfaceC1728110uxi;
import X.InterfaceC1852750yCk;
import X.InterfaceC559030LpS;
import X.InterpolatorC827910WTa;
import Y.AObserverS266S0100000_36;
import Y.ASListenerS24S0100000_36;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.SharedElementCallback;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.transition.Transition;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.OvershootInterpolator;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.business.friends.wrapper.TransitionSceneStub;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMActiveStatusAccurateSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ActiveUserListAnimDisableExp;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessageTabEventObservableApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LayoutManagerApi;
import com.ss.android.ugc.aweme.im.sdk.relations.TopOnlineRecyclerView;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.SchoolDailyShoot;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.TopRecommendOnlineUserListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ActiveStatusAccurateHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopWindowType;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.message2.onlinelist.OnlineListMonitor;
import com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineFolderApi;
import com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineUI;
import com.ss.android.ugc.aweme.message2.onlinelist.fold.SkylightFolderRepository;
import com.ss.android.ugc.aweme.message2.settings.SkylineTransitionDelaySettings;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.vh.HViewHolder;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS155S0400000_36;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class TopOnlineUI extends RipsUI<TopOnlineLogic, C1852670yCc> implements C1I31 {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1852770yCm Companion;
    public static final Lazy<Integer> MARGIN_LEFT_RIGHT$delegate;
    public Job activeStatusAccurateJob;
    public final CompositeDisposable compositeDisposable;
    public View divider;
    public final ReadOnlyProperty fragmentCompactApi$delegate;
    public AnimatorSet heightAnimator;
    public C1852670yCc lastState;
    public final ReadOnlyProperty layoutManagerApi$delegate;
    public final C1852690yCe mItemDecoration;
    public TopOnlineRecyclerView mOnlineListView;
    public final Runnable mOnlineRunnable;
    public final ASListenerS24S0100000_36 mScrollListener;
    public final InterfaceC1852750yCk mTopRecommendOnlineUserListAdapter;
    public final ReadOnlyProperty messageTabClickObservableApi$delegate;
    public Function0<Unit> resetAnimTask;
    public final ReadOnlyProperty topOnlineFolderApi$delegate;

    private final void observeMomentPublishState() {
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1b40;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1852670yCc initialState() {
        return new C1852670yCc(0);
    }

    private final MessageTabEventObservableApi getMessageTabClickObservableApi() {
        return (MessageTabEventObservableApi) this.messageTabClickObservableApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final FragmentCompactApi getFragmentCompactApi() {
        return (FragmentCompactApi) this.fragmentCompactApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final LayoutManagerApi getLayoutManagerApi() {
        return (LayoutManagerApi) this.layoutManagerApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    @Override // X.C1I31
    public TransitionSceneStub getSkylineTypeProxy() {
        return PlatformAbility.LIZIZ.getFriends().LJIJJ();
    }

    public final TopOnlineFolderApi getTopOnlineFolderApi() {
        return (TopOnlineFolderApi) this.topOnlineFolderApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        super.onResume();
        C1854520yFb.LIZ(new ALambdaS867S0100000_36(this, 826), true);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onStop() {
        super.onStop();
        C1854520yFb.LIZ(new ALambdaS867S0100000_36(this, 827), true);
    }

    public void resetAnim() {
        Function0<Unit> function0 = this.resetAnimTask;
        if (function0 != null) {
            function0.invoke();
        }
        this.resetAnimTask = null;
    }

    private final void disableAnim() {
        TopOnlineRecyclerView topOnlineRecyclerView;
        if (((Number) ActiveUserListAnimDisableExp.LIZ.getValue()).intValue() == 0 && (topOnlineRecyclerView = this.mOnlineListView) != null) {
            topOnlineRecyclerView.setItemAnimator(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (C1850800y9b.LIZ) {
            C1850800y9b.LIZIZ = jCurrentTimeMillis;
            C1850800y9b.LIZ = false;
        }
    }

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public View getPublishTransitionView() {
        RecyclerView.LayoutManager layoutManager;
        LinearLayoutManager linearLayoutManager;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        View view;
        TopOnlineRecyclerView topOnlineRecyclerView = this.mOnlineListView;
        if (topOnlineRecyclerView != null) {
            layoutManager = topOnlineRecyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (!(layoutManager instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager) == null) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(linearLayoutManager.findFirstVisibleItemPosition());
        if (numValueOf.intValue() < 0) {
            return null;
        }
        int iIntValue = numValueOf.intValue();
        TopOnlineRecyclerView topOnlineRecyclerView2 = this.mOnlineListView;
        if (topOnlineRecyclerView2 == null || (viewHolderFindViewHolderForAdapterPosition = topOnlineRecyclerView2.findViewHolderForAdapterPosition(iIntValue)) == null || (view = viewHolderFindViewHolderForAdapterPosition.itemView) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u5o);
    }

    public final void logEndScroll() {
        String str;
        RecommendFriendsInfo recommendFriendsInfo;
        List<BaseInfo> list;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        C1852670yCc value = getUiState().getValue();
        BaseInfo baseInfo = null;
        if (value != null && (list = value.a) != null) {
            baseInfo = (BaseInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        }
        if (!(baseInfo instanceof RecommendFriendsInfo) || (recommendFriendsInfo = (RecommendFriendsInfo) baseInfo) == null || (str = recommendFriendsInfo.v) == null) {
            str = "";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("request_id", str);
        C1866710yZG.LJFF("slide_online_board", c1849320y7D.builder());
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        TopOnlineRecyclerView topOnlineRecyclerView = this.mOnlineListView;
        if (topOnlineRecyclerView != null) {
            topOnlineRecyclerView.setAdapter(null);
        }
        PlatformAbility.LIZIZ.getFriends().LJJIJ(this);
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        this.compositeDisposable.clear();
    }

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public void playPublishAnimAfterLandingIM() {
        RecyclerView.ViewHolder viewHolderByUid = getViewHolderByUid(PlatformAbility.LIZIZ.getAccount().getCurUserId());
        final ALambdaS920S0100000_36 aLambdaS920S0100000_36 = new ALambdaS920S0100000_36(this, 467);
        if (viewHolderByUid != null) {
            aLambdaS920S0100000_36.invoke(viewHolderByUid);
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TopOnlineUI_playPublishAnimAfterLandingIM");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0yCf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView.ViewHolder viewHolderByUid2 = this.a.getViewHolderByUid(PlatformAbility.LIZIZ.getAccount().getCurUserId());
                if (viewHolderByUid2 != null) {
                    aLambdaS920S0100000_36.invoke(viewHolderByUid2);
                }
            }
        }, 800L);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0yCm] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TopOnlineUI.class, "messageTabClickObservableApi", "getMessageTabClickObservableApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/MessageTabEventObservableApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TopOnlineUI.class, "fragmentCompactApi", "getFragmentCompactApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/FragmentCompactApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(TopOnlineUI.class, "topOnlineFolderApi", "getTopOnlineFolderApi()Lcom/ss/android/ugc/aweme/message2/onlinelist/TopOnlineFolderApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(TopOnlineUI.class, "layoutManagerApi", "getLayoutManagerApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/list/LayoutManagerApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        Companion = new Object() { // from class: X.0yCm
        };
        MARGIN_LEFT_RIGHT$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(790));
    }

    private final void excludePropertyAnimView() {
        FragmentActivity fragmentActivityLJIJJ;
        Window window;
        Transition sharedElementReenterTransition;
        TopOnlineRecyclerView topOnlineRecyclerView = this.mOnlineListView;
        Context context = null;
        if (topOnlineRecyclerView != null) {
            context = topOnlineRecyclerView.getContext();
        }
        Context contextLJIIIIZZ = ZoomUtils.LJIIIIZZ(context);
        if (contextLJIIIIZZ != null && (fragmentActivityLJIJJ = IMExtKt.LJIJJ(contextLJIIIIZZ)) != null && (window = fragmentActivityLJIJJ.getWindow()) != null && (sharedElementReenterTransition = window.getSharedElementReenterTransition()) != null) {
            sharedElementReenterTransition.excludeTarget(R.id.nlg, true);
            sharedElementReenterTransition.excludeTarget(R.id.nlj, true);
            sharedElementReenterTransition.excludeTarget(R.id.rid, true);
            PlatformAbility.LIZIZ.getAwemeMain().X0();
            sharedElementReenterTransition.excludeTarget(R.id.zt1, true);
        }
    }

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public List<View> getAllSkylineView() {
        List<View> children;
        TopOnlineRecyclerView topOnlineRecyclerView = this.mOnlineListView;
        if (topOnlineRecyclerView != null && (children = ViewKt.getChildren(topOnlineRecyclerView)) != null) {
            ArrayList arrayList = new ArrayList();
            for (View view : children) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bed), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4u9_res_0x7f0ac800), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u5q), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u5o), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u5p)}));
            }
            List<View> listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList);
            if (listFilterNotNull != null) {
                return listFilterNotNull;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public void preparePublishAnim() {
        View itemViewByUid = getItemViewByUid(PlatformAbility.LIZIZ.getAccount().getCurUserId());
        if (itemViewByUid != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemViewByUid, R.id.nlj);
            View view = null;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById)) {
                prepareScaleAnim(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemViewByUid, R.id.nlg);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2)) {
                prepareScaleAnim(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemViewByUid, R.id.rid);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3)) {
                prepareScaleAnim(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            }
            excludePropertyAnimView();
            this.resetAnimTask = new ALambdaS155S0400000_36(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, view, 18);
        }
    }

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public void rePositionAnimSkylineView() {
        List<View> children;
        TopOnlineRecyclerView topOnlineRecyclerView = this.mOnlineListView;
        if (topOnlineRecyclerView != null && (children = ViewKt.getChildren(topOnlineRecyclerView)) != null) {
            for (View view : children) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bed);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4u9_res_0x7f0ac800);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yiq);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u5q);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u5p);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u5o);
                if (IMExtKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2)) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                }
                resizeView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                resizeView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                resizeView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
        }
    }

    public final void tryRemoveSchoolDailyEntrance() {
        Object next;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.mTopRecommendOnlineUserListAdapter.getData());
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof SchoolDailyShoot) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        BaseInfo baseInfo = (BaseInfo) next;
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends BaseInfo>) arrayList, baseInfo);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryRemoveSchoolDailyEntrance ");
        sb.append(iIndexOf);
        IMLog.i(StringBuilderCache.release(sb));
        if (iIndexOf >= 0) {
            arrayList.remove(iIndexOf);
            this.mTopRecommendOnlineUserListAdapter.LLJJL(baseInfo);
        }
    }

    public final void tryScrollToTop() {
        TopOnlineRecyclerView topOnlineRecyclerView;
        TopOnlineRecyclerView topOnlineRecyclerView2;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        Boolean boolValueOf3 = null;
        String strJ0 = platformAbility.getAwemeMain().J0((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null));
        TopOnlineRecyclerView topOnlineRecyclerView3 = this.mOnlineListView;
        if ((topOnlineRecyclerView3 == null || (!topOnlineRecyclerView3.a && !topOnlineRecyclerView3.isComputingLayout())) && ((topOnlineRecyclerView = this.mOnlineListView) == null || !topOnlineRecyclerView.isInLayout())) {
            platformAbility.getAwemeMain().h1();
            if (Intrinsics.areEqual("NOTIFICATION", strJ0) && (topOnlineRecyclerView2 = this.mOnlineListView) != null) {
                topOnlineRecyclerView2.smoothScrollToPosition(0);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentTabName=");
        sb.append(strJ0);
        sb.append(", isScrolling=");
        TopOnlineRecyclerView topOnlineRecyclerView4 = this.mOnlineListView;
        if (topOnlineRecyclerView4 != null) {
            boolValueOf = Boolean.valueOf(topOnlineRecyclerView4.a);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", isComputingLayout=");
        TopOnlineRecyclerView topOnlineRecyclerView5 = this.mOnlineListView;
        if (topOnlineRecyclerView5 != null) {
            boolValueOf2 = Boolean.valueOf(topOnlineRecyclerView5.isComputingLayout());
        } else {
            boolValueOf2 = null;
        }
        sb.append(boolValueOf2);
        sb.append(", isInLayout=");
        TopOnlineRecyclerView topOnlineRecyclerView6 = this.mOnlineListView;
        if (topOnlineRecyclerView6 != null) {
            boolValueOf3 = Boolean.valueOf(topOnlineRecyclerView6.isInLayout());
        }
        sb.append(boolValueOf3);
        IMLog.i(StringBuilderCache.release(sb));
    }

    private final void prepareScaleAnim(View view) {
        view.clearAnimation();
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }

    public final void resetScaleAnim(View view) {
        view.clearAnimation();
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
    }

    private final View getRealShowAvatar(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bed);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4u9_res_0x7f0ac800);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (IMExtKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2)) {
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    private final boolean isPageReallyVisible(boolean z) {
        if (!z) {
            return false;
        }
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Activity activity = (Activity) getInjectionAware().get(Activity.class, null);
        c1736950vByLIZJ.getClass();
        if (C1736950vBy.LJI(activity, false, false)) {
            return false;
        }
        return z;
    }

    @Subscribe
    public final void onAwemeDeleteEvent(C1852780yCn event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String aid = event.LIZ.getAid();
        if (aid != null) {
            PlatformAbility.LIZIZ.getMoment().LJII(aid);
        }
    }

    @Subscribe
    public final void onFullChatEvent(C1738320vEB fullChatRoomEvent) {
        Intrinsics.checkNotNullParameter(fullChatRoomEvent, "fullChatRoomEvent");
        C1854520yFb.LIZIZ(new ALambdaS561S0200000_36(fullChatRoomEvent, this, 159), false);
    }

    public static final boolean getPositionByUid$isSelf(IconInfo iconInfo) {
        if (iconInfo.LJJI() != TopWindowType.CloseFriend.getType() && iconInfo.LJJI() != TopWindowType.CloneXSelf.getType() && !C1851440yAd.LIZ(iconInfo) && iconInfo.LJJI() != TopWindowType.SelfVisibleAvatar.getType()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0JhQ, java.lang.Runnable] */
    private final void listenerShareAnimEnd(final Function0<Unit> function0) {
        Context context;
        final FragmentActivity fragmentActivityLJIJJ;
        TopOnlineRecyclerView topOnlineRecyclerView = this.mOnlineListView;
        if (topOnlineRecyclerView != null) {
            context = topOnlineRecyclerView.getContext();
        } else {
            context = null;
        }
        Context contextLJIIIIZZ = ZoomUtils.LJIIIIZZ(context);
        if (contextLJIIIIZZ != null && (fragmentActivityLJIJJ = IMExtKt.LJIJJ(contextLJIIIIZZ)) != null) {
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final ?? r3 = new Runnable() { // from class: X.0JhQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    booleanRef.element = true;
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "TopOnlineUI$listenerShareAnimEnd$postDelayCallBack$1_run");
                    final Function0<Unit> function02 = function0;
                    Runnable runnable = new Runnable() { // from class: X.0JbE
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            function02.invoke();
                        }
                    };
                    Lazy lazy = SkylineTransitionDelaySettings.LIZ;
                    transmitHandler.postDelayed(runnable, ((Number) SkylineTransitionDelaySettings.LIZ.getValue()).longValue());
                    ActivityCompat.setExitSharedElementCallback(fragmentActivityLJIJJ, null);
                }
            };
            TimonTransmit.android_view_View_postDelayed(getRootView(), r3, 1500L);
            fragmentActivityLJIJJ.setExitSharedElementCallback(new SharedElementCallback() { // from class: X.0yCg
                @Override // android.app.SharedElementCallback
                public final void onSharedElementEnd(List<String> list, List<View> list2, List<View> list3) {
                    super.onSharedElementEnd(list, list2, list3);
                    if (!booleanRef.element) {
                        TimonTransmit.android_view_View_removeCallbacks(this.getRootView(), r3);
                        r3.run();
                    }
                }
            });
        }
    }

    private final void stopActiveStatusAccurateJob(String str) {
        if (!ActiveStatusAccurateHelper.LIZIZ("skylight")) {
            return;
        }
        Job job = this.activeStatusAccurateJob;
        if (job != null) {
            JobKt__JobKt.cancel$default(job, str, null, 2, null);
        }
        IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopOnlineUI stopActiveStatusAccurateJob,reason=");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public final View getItemViewByUid(String str) {
        boolean z;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        Integer numValueOf = Integer.valueOf(getPositionByUid(str));
        if (numValueOf.intValue() >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return null;
        }
        int iIntValue = numValueOf.intValue();
        TopOnlineRecyclerView topOnlineRecyclerView = this.mOnlineListView;
        if (topOnlineRecyclerView == null || (viewHolderFindViewHolderForAdapterPosition = topOnlineRecyclerView.findViewHolderForAdapterPosition(iIntValue)) == null) {
            return null;
        }
        return viewHolderFindViewHolderForAdapterPosition.itemView;
    }

    public final RecyclerView.ViewHolder getViewHolderByUid(String str) {
        boolean z;
        Integer numValueOf = Integer.valueOf(getPositionByUid(str));
        if (numValueOf.intValue() >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return null;
        }
        int iIntValue = numValueOf.intValue();
        TopOnlineRecyclerView topOnlineRecyclerView = this.mOnlineListView;
        if (topOnlineRecyclerView == null) {
            return null;
        }
        return topOnlineRecyclerView.findViewHolderForAdapterPosition(iIntValue);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineUI$startActiveStatusAccurateJob$1", f = "TopOnlineUI.kt", i = {}, l = {411, 420}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineUI$startActiveStatusAccurateJob$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2432431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ long $delay;
        public int label;
        public final /* synthetic */ TopOnlineUI this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2432431(long j, TopOnlineUI topOnlineUI, Continuation<? super C2432431> continuation) {
            super(2, continuation);
            this.$delay = j;
            this.this$0 = topOnlineUI;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2432431(this.$delay, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                long j = this.$delay;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Flow flow = FlowKt.flow(new TopOnlineUI$startActiveStatusAccurateJob$1$heartbeatFlow$1(null));
            final TopOnlineUI topOnlineUI = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0yC9
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    RecyclerView.LayoutManager layoutManager;
                    LinearLayoutManager linearLayoutManager;
                    int iFindFirstCompletelyVisibleItemPosition;
                    int iFindLastCompletelyVisibleItemPosition;
                    int iCoerceAtMost;
                    int iCoerceAtLeast;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
                    InterfaceC1401750mTK interfaceC1401750mTK;
                    C1851920yBP c1851920yBPLJIILJJIL;
                    String str;
                    int iIntValue = ((Number) obj2).intValue();
                    if (!ActiveStatusAccurateHelper.LIZLLL("skylight")) {
                        return Unit.INSTANCE;
                    }
                    TopOnlineFolderApi topOnlineFolderApi = topOnlineUI.getTopOnlineFolderApi();
                    if (topOnlineFolderApi != null && Intrinsics.areEqual(topOnlineFolderApi.isFold(), Boxing.boxBoolean(true))) {
                        return Unit.INSTANCE;
                    }
                    int iFindFirstCompletelyVisibleItemPosition2 = topOnlineUI.getLayoutManagerApi().findFirstCompletelyVisibleItemPosition();
                    if (iFindFirstCompletelyVisibleItemPosition2 > 0) {
                        IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("TopOnlineUI startActiveStatusAccurateJob return, sessionListUITopPosition=");
                        sb.append(iFindFirstCompletelyVisibleItemPosition2);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        return Unit.INSTANCE;
                    }
                    IMModuleTag iMModuleTag2 = IMModuleTag.ACTIVE_STATUS;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("TopOnlineUI heartbeatFlow collect, index=");
                    sb2.append(iIntValue);
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    TopOnlineRecyclerView topOnlineRecyclerView = topOnlineUI.mOnlineListView;
                    if (topOnlineRecyclerView != null && (layoutManager = topOnlineRecyclerView.getLayoutManager()) != null) {
                        TopOnlineUI topOnlineUI2 = topOnlineUI;
                        if ((layoutManager instanceof LinearLayoutManager) && (iCoerceAtMost = RangesKt___RangesKt.coerceAtMost((iFindFirstCompletelyVisibleItemPosition = (linearLayoutManager = (LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition()), (iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition()))) <= (iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iFindFirstCompletelyVisibleItemPosition, iFindLastCompletelyVisibleItemPosition))) {
                            while (true) {
                                TopOnlineRecyclerView topOnlineRecyclerView2 = topOnlineUI2.mOnlineListView;
                                if (topOnlineRecyclerView2 != null && (viewHolderFindViewHolderForAdapterPosition = topOnlineRecyclerView2.findViewHolderForAdapterPosition(iCoerceAtMost)) != null) {
                                    if (viewHolderFindViewHolderForAdapterPosition instanceof C1852390yCA) {
                                        Object obj3 = ((LinkedHashMap) ((HViewHolder) viewHolderFindViewHolderForAdapterPosition).e.LIZ).get(InterfaceC1851850yBI.class);
                                        if (obj3 instanceof InterfaceC1401750mTK) {
                                            interfaceC1401750mTK = (InterfaceC1401750mTK) obj3;
                                        } else {
                                            interfaceC1401750mTK = null;
                                        }
                                        InterfaceC1851850yBI interfaceC1851850yBI = (InterfaceC1851850yBI) interfaceC1401750mTK;
                                        if (interfaceC1851850yBI != null && (c1851920yBPLJIILJJIL = interfaceC1851850yBI.LJIILJJIL()) != null && c1851920yBPLJIILJJIL.LIZIZ > 0 && (str = c1851920yBPLJIILJJIL.LIZJ) != null && str.length() != 0) {
                                            Lazy lazy = ActiveStatusAccurateHelper.LIZ;
                                            ActiveStatusAccurateHelper.LIZJ(iIntValue, Boxing.boxLong(c1851920yBPLJIILJJIL.LIZIZ), "skylight", str, c1851920yBPLJIILJJIL.LIZ);
                                        }
                                    }
                                    if (iCoerceAtMost == iCoerceAtLeast) {
                                        break;
                                    }
                                    iCoerceAtMost++;
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 2;
            if (flow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    private final int getPositionByUid(String str) {
        boolean zAreEqual;
        int i = 0;
        for (BaseInfo baseInfo : this.mTopRecommendOnlineUserListAdapter.getData()) {
            if (baseInfo instanceof RecommendFriendsInfo) {
                zAreEqual = Intrinsics.areEqual(((RecommendFriendsInfo) baseInfo).LJIILLIIL(false), str);
            } else if ((baseInfo instanceof IconInfo) && getPositionByUid$isSelf((IconInfo) baseInfo)) {
                zAreEqual = Intrinsics.areEqual(PlatformAbility.LIZIZ.getAccount().getCurUserId(), str);
            } else {
                i++;
            }
            if (zAreEqual) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public void resetAllSkylineViewTransitionName(String name) {
        List<View> children;
        Intrinsics.checkNotNullParameter(name, "name");
        TopOnlineRecyclerView topOnlineRecyclerView = this.mOnlineListView;
        if (topOnlineRecyclerView != null && (children = ViewKt.getChildren(topOnlineRecyclerView)) != null) {
            for (View view : children) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bed);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTransitionName(name);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4u9_res_0x7f0ac800);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setTransitionName(name);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yiq);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setTransitionName(name);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u5q);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setTransitionName(name);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u5p);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setTransitionName(name);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u5o);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setTransitionName(name);
                }
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0yCe] */
    public TopOnlineUI(InterfaceC1728110uxi ripsContext) {
        DisplayTiming displayTiming;
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        if (C963210b40.LIZ && C969000bDL.LIZ(SkylightFolderRepository.LJII)) {
            displayTiming = DisplayTiming.AfterFirstFrame;
        } else {
            displayTiming = DisplayTiming.WithFirstFrame;
        }
        super(ripsContext, false, false, TaskPriority.High, TaskPriority.Low, displayTiming, false);
        this.mTopRecommendOnlineUserListAdapter = new TopRecommendOnlineUserListAdapter(this);
        AnimatorSet animatorSet = null;
        this.messageTabClickObservableApi$delegate = getInjectionAware().LJI(this, MessageTabEventObservableApi.class, null);
        this.fragmentCompactApi$delegate = getInjectionAware().LJIIIZ(this, FragmentCompactApi.class, null);
        this.topOnlineFolderApi$delegate = getInjectionAware().LJI(this, TopOnlineFolderApi.class, null);
        this.layoutManagerApi$delegate = getInjectionAware().LJIIIZ(this, LayoutManagerApi.class, null);
        if (C962640b35.LIZIZ) {
            animatorSet = new AnimatorSet();
            animatorSet.setInterpolator(new InterpolatorC827910WTa(0.48f, 0.04f, 0.52f, 0.96f));
            animatorSet.setDuration(C1864940yWP.LIZJ);
        }
        this.heightAnimator = animatorSet;
        this.mScrollListener = new ASListenerS24S0100000_36(this, 6);
        this.mItemDecoration = new RecyclerView.ItemDecoration() { // from class: X.0yCe
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view) == 0) {
                    TopOnlineUI.Companion.getClass();
                    outRect.left = TopOnlineUI.MARGIN_LEFT_RIGHT$delegate.getValue().intValue();
                } else {
                    if (parent.getChildAdapterPosition(view) != this.a.mTopRecommendOnlineUserListAdapter.getItemCount() - 1) {
                        return;
                    }
                    TopOnlineUI.Companion.getClass();
                    outRect.right = TopOnlineUI.MARGIN_LEFT_RIGHT$delegate.getValue().intValue();
                }
            }
        };
        this.mOnlineRunnable = new Runnable() { // from class: X.0yCj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.a.divider;
                if (view != null) {
                    C1707880uR5.LJFF(view);
                }
                UIUtils.updateLayoutMargin(this.a.divider, 0, -3, 0, -3);
            }
        };
        this.compositeDisposable = new CompositeDisposable();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        TopOnlineRecyclerView topOnlineRecyclerView;
        ViewTreeObserver viewTreeObserver;
        LiveData<Object> onMessageTabDoubleClick;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getFriends().LJJJJI(this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.scg);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TopOnlineRecyclerView) {
            topOnlineRecyclerView = (TopOnlineRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            topOnlineRecyclerView = null;
        }
        this.mOnlineListView = topOnlineRecyclerView;
        platformAbility.getMoment().LJJIIZI(this.mOnlineListView);
        TopOnlineRecyclerView topOnlineRecyclerView2 = this.mOnlineListView;
        if (topOnlineRecyclerView2 != null) {
            topOnlineRecyclerView2.setNestedScrollingEnabled(false);
        }
        TopOnlineRecyclerView topOnlineRecyclerView3 = this.mOnlineListView;
        if (topOnlineRecyclerView3 != null) {
            topOnlineRecyclerView3.setLayoutManager(new LinearLayoutManager((Context) getInjectionAware().get(Context.class, null), 0, false));
        }
        TopOnlineRecyclerView topOnlineRecyclerView4 = this.mOnlineListView;
        if (topOnlineRecyclerView4 != null) {
            Object obj = this.mTopRecommendOnlineUserListAdapter;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.relations.adapter.TopRecommendOnlineUserListAdapter");
            topOnlineRecyclerView4.setAdapter((RecyclerView.Adapter) obj);
        }
        TopOnlineRecyclerView topOnlineRecyclerView5 = this.mOnlineListView;
        if (topOnlineRecyclerView5 != null) {
            topOnlineRecyclerView5.setItemViewCacheSize(0);
        }
        TopOnlineRecyclerView topOnlineRecyclerView6 = this.mOnlineListView;
        if (topOnlineRecyclerView6 != null) {
            topOnlineRecyclerView6.addOnScrollListener(this.mScrollListener);
        }
        TopOnlineRecyclerView topOnlineRecyclerView7 = this.mOnlineListView;
        if (topOnlineRecyclerView7 != null) {
            topOnlineRecyclerView7.addItemDecoration(this.mItemDecoration);
        }
        disableAnim();
        TopOnlineRecyclerView topOnlineRecyclerView8 = this.mOnlineListView;
        if (topOnlineRecyclerView8 != null) {
            TimonTransmit.android_view_View_post(topOnlineRecyclerView8, this.mOnlineRunnable);
        }
        LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
        getUiState().observe(lifecycleOwner, new C1881380ywv(new ALambdaS509S0200000_36(this, myView, 86)));
        C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 828), true);
        getLogic().getScrollToTopEvent().observe(lifecycleOwner, new C1881380ywv(new ALambdaS920S0100000_36(this, 460)));
        getLogic().getRefreshEvent().observe(lifecycleOwner, new C1881380ywv(new ALambdaS920S0100000_36(this, 461)));
        MutableLiveData<String> onHiddenChange = getLogic().getOnHiddenChange();
        if (onHiddenChange != null) {
            onHiddenChange.observe(lifecycleOwner, new C1881380ywv(new ALambdaS920S0100000_36(this, 462)));
        }
        getLogic().getItemChangeEventForResume().observe(lifecycleOwner, new C1881380ywv(new ALambdaS920S0100000_36(this, 463)));
        getLogic().getRemoveSchoolEvent().observe(lifecycleOwner, new C1881380ywv(new ALambdaS920S0100000_36(this, 464)));
        getLogic().getUpdateBubbleEvent().observe(lifecycleOwner, new C1881380ywv(new ALambdaS920S0100000_36(this, 465)));
        getLogic().getItemChangeEvent().observe(lifecycleOwner, new C1881380ywv(new ALambdaS920S0100000_36(this, 466)));
        getLogic().getItemRemoveEvent().observe(lifecycleOwner, new C1881380ywv(new ALambdaS920S0100000_36(this, 457)));
        MessageTabEventObservableApi messageTabClickObservableApi = getMessageTabClickObservableApi();
        if (messageTabClickObservableApi != null && (onMessageTabDoubleClick = messageTabClickObservableApi.getOnMessageTabDoubleClick()) != null) {
            onMessageTabDoubleClick.observe(lifecycleOwner, new AObserverS266S0100000_36(this, 14));
        }
        TopOnlineRecyclerView topOnlineRecyclerView9 = this.mOnlineListView;
        if (topOnlineRecyclerView9 != null && (viewTreeObserver = topOnlineRecyclerView9.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver, new ViewTreeObserver.OnDrawListener() { // from class: X.0yCY
                @Override // android.view.ViewTreeObserver.OnDrawListener
                public final void onDraw() {
                    RecommendFriendsInfo recommendFriendsInfo;
                    String str;
                    Disposable disposable;
                    Object objLastOrNull = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) this.a.mTopRecommendOnlineUserListAdapter.getData());
                    if (objLastOrNull instanceof RecommendFriendsInfo) {
                        recommendFriendsInfo = (RecommendFriendsInfo) objLastOrNull;
                    } else {
                        recommendFriendsInfo = null;
                    }
                    if (recommendFriendsInfo != null && recommendFriendsInfo.f10812t) {
                        str = "fake_data_action-fake";
                    } else {
                        str = "fake_data_action-cache";
                    }
                    if (OnlineListMonitor.LIZLLL > 0) {
                        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                        c1849320y7D.LJIJJLI(System.currentTimeMillis() - OnlineListMonitor.LIZLLL, "first_frame_duration");
                        c1849320y7D.LJJIFFI("source", str);
                        C1866710yZG.LJFF("im_skylight_performance", c1849320y7D.builder());
                        OnlineListMonitor.LIZLLL = 0L;
                        Disposable disposable2 = OnlineListMonitor.LJ;
                        if (disposable2 != null && !disposable2.isDisposed() && (disposable = OnlineListMonitor.LJ) != null) {
                            disposable.dispose();
                        }
                    }
                    Handler handler = this.a.getHandler();
                    if (handler != null) {
                        final TopOnlineUI topOnlineUI = this.a;
                        handler.post(new Runnable() { // from class: X.0yCZ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ViewTreeObserver viewTreeObserver2;
                                TopOnlineRecyclerView topOnlineRecyclerView10;
                                ViewTreeObserver viewTreeObserver3;
                                TopOnlineRecyclerView topOnlineRecyclerView11 = topOnlineUI.mOnlineListView;
                                if (topOnlineRecyclerView11 != null && (viewTreeObserver2 = topOnlineRecyclerView11.getViewTreeObserver()) != null && viewTreeObserver2.isAlive() && (topOnlineRecyclerView10 = topOnlineUI.mOnlineListView) != null && (viewTreeObserver3 = topOnlineRecyclerView10.getViewTreeObserver()) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewTreeObserver3, this);
                                }
                            }
                        });
                    }
                }
            });
        }
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        observeMomentPublishState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, X.0yCh, androidx.recyclerview.widget.RecyclerView$OnScrollListener] */
    private final void waitSmoothScrollToPosition(int i, final Function0<Unit> function0) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r1 = new RecyclerView.OnScrollListener() { // from class: X.0yCh
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
                TopOnlineRecyclerView topOnlineRecyclerView;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                if (i2 == 0) {
                    RecyclerView.OnScrollListener onScrollListener = objectRef.element;
                    if (onScrollListener != null && (topOnlineRecyclerView = this.mOnlineListView) != null) {
                        topOnlineRecyclerView.removeOnScrollListener(onScrollListener);
                    }
                    function0.invoke();
                }
            }
        };
        objectRef.element = r1;
        TopOnlineRecyclerView topOnlineRecyclerView = this.mOnlineListView;
        if (topOnlineRecyclerView != 0) {
            topOnlineRecyclerView.addOnScrollListener(r1);
        }
        TopOnlineRecyclerView topOnlineRecyclerView2 = this.mOnlineListView;
        if (topOnlineRecyclerView2 != null) {
            topOnlineRecyclerView2.smoothScrollToPosition(i);
        }
    }

    private final void resizeView(View view, View view2) {
        if (view2 == null || view == null) {
            return;
        }
        view.getLayoutParams().width = view2.getWidth();
        view.getLayoutParams().height = view2.getHeight();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, view2.getLayoutParams());
        view.requestLayout();
    }

    private final void startActiveStatusAccurateJob(String str, long j) {
        if (!ActiveStatusAccurateHelper.LIZIZ("skylight")) {
            return;
        }
        Job job = this.activeStatusAccurateJob;
        if (job != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start-source=");
            sb.append(str);
            JobKt__JobKt.cancel$default(job, StringBuilderCache.release(sb), null, 2, null);
        }
        this.activeStatusAccurateJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(getLifecycleOwner()), null, null, new C2432431(j, this, null), 3, null);
    }

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public void setViewPublishTransitionByUid(String uid, String publishName) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(publishName, "publishName");
        Integer numValueOf = Integer.valueOf(getPositionByUid(uid));
        if (numValueOf.intValue() >= 0 && 1 != 0) {
            int iIntValue = numValueOf.intValue();
            TopOnlineRecyclerView topOnlineRecyclerView = this.mOnlineListView;
            if (topOnlineRecyclerView != null && (viewHolderFindViewHolderForAdapterPosition = topOnlineRecyclerView.findViewHolderForAdapterPosition(iIntValue)) != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u5o)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTransitionName(publishName);
            }
        }
    }

    public final void updateActiveStatusAccurateJob(String str, boolean z) {
        if (!ActiveStatusAccurateHelper.LIZIZ("skylight")) {
            return;
        }
        if (isPageReallyVisible(z)) {
            startActiveStatusAccurateJob(str, ((C1853280yDb) IMActiveStatusAccurateSetting.LIZIZ.getValue()).LIZIZ());
        } else {
            stopActiveStatusAccurateJob(str);
        }
    }

    public final boolean fold(final C1852670yCc c1852670yCc, final View view) {
        final TopOnlineRecyclerView topOnlineRecyclerView;
        if (!C962640b35.LIZIZ || (topOnlineRecyclerView = this.mOnlineListView) == null) {
            return false;
        }
        topOnlineRecyclerView.setVisibility(0);
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xxxx wyh TopOnlineUI is folding, item size is");
        sb.append(c1852670yCc.a.size());
        sb.append(", state is ");
        sb.append(c1852670yCc);
        sb.append(", lastState is ");
        sb.append(this.lastState);
        sb.append(", is equal = ");
        sb.append(Intrinsics.areEqual(c1852670yCc, this.lastState));
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1852670yCc c1852670yCc2 = this.lastState;
        if (c1852670yCc2 != null && c1852670yCc.e == c1852670yCc2.e && !c1852670yCc.h) {
            if (!c1852670yCc.e) {
                return false;
            }
            return true;
        }
        final int measuredHeight = view.getMeasuredHeight();
        final float alpha = topOnlineRecyclerView.getAlpha();
        if (c1852670yCc.h) {
            topOnlineRecyclerView.invalidate();
        }
        TimonTransmit.android_view_View_post(topOnlineRecyclerView, new Runnable() { // from class: X.0yCd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final int measuredHeight2;
                final float f;
                TopOnlineRecyclerView topOnlineRecyclerView2;
                if (!c1852670yCc.e && (topOnlineRecyclerView2 = topOnlineRecyclerView) != null) {
                    measuredHeight2 = topOnlineRecyclerView2.getMeasuredHeight();
                } else {
                    measuredHeight2 = 0;
                }
                if (c1852670yCc.e) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                IMModuleTag iMModuleTag2 = IMModuleTag.TOP_ONLINE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("xxxx wyh TopOnlineUI fold animate , fromHeight is ");
                sb2.append(measuredHeight);
                sb2.append(", toHeight is ");
                sb2.append(measuredHeight2);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                if (measuredHeight == measuredHeight2 && alpha == f) {
                    return;
                }
                if (c1852670yCc.f) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    final View view2 = view;
                    final int i = measuredHeight;
                    final TopOnlineRecyclerView topOnlineRecyclerView3 = topOnlineRecyclerView;
                    final float f2 = alpha;
                    valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0XGN
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator it) {
                            Float f3;
                            Intrinsics.checkNotNullParameter(it, "it");
                            Object animatedValue = it.getAnimatedValue();
                            if ((animatedValue instanceof Float) && (f3 = (Float) animatedValue) != null) {
                                float fFloatValue = f3.floatValue();
                                IMExtKt.setHeight(view2, (int) (i + ((measuredHeight2 - r2) * fFloatValue)));
                                TopOnlineRecyclerView topOnlineRecyclerView4 = topOnlineRecyclerView3;
                                float f4 = f2;
                                topOnlineRecyclerView4.setAlpha(f4 + ((f - f4) * fFloatValue));
                            }
                        }
                    });
                    AnimatorSet animatorSet = this.heightAnimator;
                    final View view3 = view;
                    final TopOnlineRecyclerView topOnlineRecyclerView4 = topOnlineRecyclerView;
                    C05XI.LIZ(animatorSet, new C1852760yCl() { // from class: X.0yCi
                        public DelegateAnimatorListener _d_p;

                        @Override // X.C1852760yCl, android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            IMExtKt.setHeight(view3, measuredHeight2);
                            topOnlineRecyclerView4.setAlpha(f);
                        }

                        @Override // X.C1852760yCl, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            IMExtKt.setHeight(view3, measuredHeight2);
                            topOnlineRecyclerView4.setAlpha(f);
                        }
                    }, valueAnimatorOfFloat);
                    return;
                }
                IMExtKt.setHeight(view, measuredHeight2);
                topOnlineRecyclerView.setAlpha(f);
            }
        });
        if (!c1852670yCc.e) {
            return false;
        }
        return true;
    }

    public final void playPublishColorRingAnim(RecyclerView.ViewHolder viewHolder, Function0<Unit> function0) {
        Object next;
        View itemView = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rid);
        String str = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById)) {
            prepareScaleAnim(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        Iterator<T> it = this.mTopRecommendOnlineUserListAdapter.getData().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                BaseInfo baseInfo = (BaseInfo) next;
                if ((baseInfo instanceof IconInfo) && ((IconInfo) baseInfo).LJJI() == TopWindowType.CloseFriend.getType()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        BaseInfo baseInfo2 = (BaseInfo) next;
        if (baseInfo2 == null) {
            return;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        Integer numLJIILIIL = platformAbility.getMoment().LJIILIIL(platformAbility.getAccount().getCurUserId());
        if (numLJIILIIL != null) {
            if (numLJIILIIL.intValue() == 1) {
                str = "moment_impl_top_online_color_ring_lottie_cf.json";
            } else if (numLJIILIIL.intValue() == 2) {
                str = "moment_impl_top_online_color_ring_lottie_familiar.json";
            }
        }
        Object obj = ((C1851600yAt) viewHolder).q;
        if (obj != null) {
            platformAbility.getMoment().LJJII(obj, baseInfo2, str, function0);
        }
    }

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public void prepareExitAnim(String enterPageUid, String uid) {
        Intrinsics.checkNotNullParameter(enterPageUid, "enterPageUid");
        Intrinsics.checkNotNullParameter(uid, "uid");
        View itemViewByUid = getItemViewByUid(uid);
        if (itemViewByUid != null || (itemViewByUid = getItemViewByUid(enterPageUid)) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemViewByUid, R.id.nlj);
            View view = null;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById)) {
                prepareScaleAnim(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemViewByUid, R.id.nlg);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2)) {
                prepareScaleAnim(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemViewByUid, R.id.rid);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3)) {
                prepareScaleAnim(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            }
            excludePropertyAnimView();
            this.resetAnimTask = new ALambdaS155S0400000_36(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, view, 17);
        }
    }

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public void playPublishAnimViewAfterShareAnim(final long j, final long j2, Function0<Unit> finishCallback) {
        Intrinsics.checkNotNullParameter(finishCallback, "finishCallback");
        listenerShareAnimEnd(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineUI.playPublishAnimViewAfterShareAnim.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                RecyclerView.ViewHolder viewHolderByUid = TopOnlineUI.this.getViewHolderByUid(PlatformAbility.LIZIZ.getAccount().getCurUserId());
                if (viewHolderByUid != null) {
                    TopOnlineUI.this.playPublishBubbleAnim(viewHolderByUid, j, j2);
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public void scrollByUid(String uid, String enterPageUid, Function0<Unit> complete) {
        boolean z;
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(enterPageUid, "enterPageUid");
        Intrinsics.checkNotNullParameter(complete, "complete");
        Integer numValueOf = Integer.valueOf(getPositionByUid(uid));
        int iIntValue = 0;
        if (numValueOf.intValue() >= 0) {
            z = true;
        } else {
            z = false;
        }
        RecyclerView.LayoutManager layoutManager = null;
        if (z) {
            iIntValue = numValueOf.intValue();
        } else {
            Integer numValueOf2 = Integer.valueOf(getPositionByUid(enterPageUid));
            if (numValueOf2.intValue() >= 0) {
                iIntValue = numValueOf2.intValue();
            }
        }
        TopOnlineRecyclerView topOnlineRecyclerView = this.mOnlineListView;
        if (topOnlineRecyclerView != null) {
            layoutManager = topOnlineRecyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            if (iIntValue >= linearLayoutManager.findFirstCompletelyVisibleItemPosition() && iIntValue <= linearLayoutManager.findLastCompletelyVisibleItemPosition()) {
                TopOnlineRecyclerView topOnlineRecyclerView2 = this.mOnlineListView;
                if (topOnlineRecyclerView2 != null) {
                    topOnlineRecyclerView2.smoothScrollToPosition(iIntValue);
                }
                complete.invoke();
                return;
            }
            waitSmoothScrollToPosition(iIntValue, complete);
            return;
        }
        complete.invoke();
    }

    public final void playPublishBubbleAnim(RecyclerView.ViewHolder viewHolder, long j, long j2) {
        View itemView = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nlj);
        View view = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && ViewExtensionsKt.isVisibile(itemView)) {
            playScaleAnim(itemView, j, j2, AFLambdaS334S0000000_36.get$arr$(791));
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nlg);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2)) {
            playScaleAnim(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, j, j2, AFLambdaS334S0000000_36.get$arr$(791));
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rid);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setPivotX(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getWidth() / 2);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setPivotY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getHeight());
            playScaleAnim(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, j, PlatformAbility.LIZIZ.getMoment().LJJJJ(), AFLambdaS334S0000000_36.get$arr$(791));
            view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        }
        this.resetAnimTask = new ALambdaS155S0400000_36(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, view, 16);
    }

    public final void playScaleAnim(final View view, long j, long j2, final Function0<Unit> function0) {
        view.clearAnimation();
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction = view.animate().scaleX(1.0f).scaleY(1.0f).withEndAction(new Runnable() { // from class: X.03px
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.requestLayout();
                view.invalidate();
                function0.invoke();
            }
        });
        viewPropertyAnimatorWithEndAction.setListener(new Animator.AnimatorListener() { // from class: X.03iv
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.requestLayout();
                function0.invoke();
            }
        });
        viewPropertyAnimatorWithEndAction.setInterpolator(new OvershootInterpolator()).setStartDelay(j).setDuration(j2).start();
    }

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public void playExitAnimViewAfterShareAnim(final String enterPageUid, final String uid, final long j, final long j2, final Function0<Unit> finishCallback) {
        Intrinsics.checkNotNullParameter(enterPageUid, "enterPageUid");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(finishCallback, "finishCallback");
        listenerShareAnimEnd(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineUI.playExitAnimViewAfterShareAnim.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                View itemViewByUid = TopOnlineUI.this.getItemViewByUid(uid);
                if (itemViewByUid != null || (itemViewByUid = TopOnlineUI.this.getItemViewByUid(enterPageUid)) != null) {
                    TopOnlineUI topOnlineUI = TopOnlineUI.this;
                    long j3 = j;
                    long j4 = j2;
                    Function0<Unit> function0 = finishCallback;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemViewByUid, R.id.nlj);
                    View view = null;
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById)) {
                        topOnlineUI.playScaleAnim(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, j3, j4, function0);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemViewByUid, R.id.nlg);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2)) {
                        topOnlineUI.playScaleAnim(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, j3, j4, function0);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemViewByUid, R.id.rid);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3)) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setPivotX(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getWidth() / 2);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setPivotY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getHeight());
                        topOnlineUI.playScaleAnim(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, j3, PlatformAbility.LIZIZ.getMoment().LJJJJ(), function0);
                        view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                    }
                    topOnlineUI.resetAnimTask = new ALambdaS155S0400000_36(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, topOnlineUI, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, view, 15);
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.C1I31, X.InterfaceC2381021I2n
    public boolean setViewTransitionNameByUid(String enterPageUid, String uid, String avatarName, String contentName, String avatarSubstituteName) {
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View realShowAvatar;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        Intrinsics.checkNotNullParameter(enterPageUid, "enterPageUid");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(avatarName, "avatarName");
        Intrinsics.checkNotNullParameter(contentName, "contentName");
        Intrinsics.checkNotNullParameter(avatarSubstituteName, "avatarSubstituteName");
        Integer numValueOf = Integer.valueOf(getPositionByUid(uid));
        boolean z2 = true;
        int iIntValue = 0;
        if (numValueOf.intValue() >= 0) {
            z = true;
        } else {
            z = false;
        }
        View view = null;
        if (z) {
            iIntValue = numValueOf.intValue();
            z2 = false;
        } else {
            Integer numValueOf2 = Integer.valueOf(getPositionByUid(enterPageUid));
            if (numValueOf2.intValue() >= 0) {
                iIntValue = numValueOf2.intValue();
            }
        }
        TopOnlineRecyclerView topOnlineRecyclerView = this.mOnlineListView;
        if (topOnlineRecyclerView != null && (viewHolderFindViewHolderForAdapterPosition = topOnlineRecyclerView.findViewHolderForAdapterPosition(iIntValue)) != null) {
            view = viewHolderFindViewHolderForAdapterPosition.itemView;
        }
        if (!z2 && (realShowAvatar = getRealShowAvatar(view)) != null) {
            realShowAvatar.setTransitionName(avatarName);
        }
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u5q)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTransitionName(contentName);
        }
        return z2;
    }
}
