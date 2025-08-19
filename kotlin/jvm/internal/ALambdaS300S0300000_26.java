package kotlin.jvm.internal;

import X.C09HI;
import X.C09LB;
import X.C0ME3;
import X.C0YET;
import X.C0ZDW;
import X.C1176270gbe;
import X.C1179530ggu;
import X.C1210830hVO;
import X.C1215110hcI;
import X.C1215120hcJ;
import X.C1215130hcK;
import X.C1215140hcL;
import X.C1225350hso;
import X.C1230110i0U;
import X.C1230120i0V;
import X.C19U8;
import X.C2002107m4;
import X.C2233731COa;
import X.C673850QOm;
import X.C877210YMq;
import X.InterfaceC1058130dX6;
import X.InterfaceC1168960gPr;
import Y.ACallableS31S0201000_26;
import Y.AUListenerS168S0300000_26;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.text.SpannableString;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.event.monitor.C2CardMonitorAction;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.mob.ISearchContext;
import com.ss.android.ugc.aweme.discover.mob.SearchMaskVmParams;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra;
import com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM;
import com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.cover.CoverLoadPresenter;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.search.SearchMaskMobParams;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchMaskMobConfig;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.synccommand.commandstrategy.ShowTipsCommand;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.performance.SearchAsyncInflater;
import com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleProfilePageSwitchPresenter;
import com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleProfilePageSwitchPresenter$subFragmentLifecycleCallbacks$1;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class ALambdaS300S0300000_26 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS300S0300000_26(ShowTipsCommand showTipsCommand, C1215120hcJ c1215120hcJ, C1215130hcK c1215130hcK, int i) {
        super(0);
        this.$t = i;
        this.l2 = showTipsCommand;
        this.l0 = c1215120hcJ;
        this.l1 = c1215130hcK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS300S0300000_26(ArticleProfilePageSwitchPresenter articleProfilePageSwitchPresenter, Aweme aweme, ArticleProfilePageSwitchPresenter$subFragmentLifecycleCallbacks$1 articleProfilePageSwitchPresenter$subFragmentLifecycleCallbacks$1, int i) {
        super(0);
        this.$t = i;
        this.l1 = articleProfilePageSwitchPresenter;
        this.l0 = aweme;
        this.l2 = articleProfilePageSwitchPresenter$subFragmentLifecycleCallbacks$1;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS300S0300000_26 aLambdaS300S0300000_26) {
        ((AnnieXLynxView) aLambdaS300S0300000_26.l1).load((AnnieXLynxModel) aLambdaS300S0300000_26.l2, new ContextProviderFactory(), (IAnnieXLifeCycle) aLambdaS300S0300000_26.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS300S0300000_26 aLambdaS300S0300000_26) {
        ((MentionTextView) aLambdaS300S0300000_26.l0).LJJI(((TextExtraStruct) aLambdaS300S0300000_26.l2).getStart(), ((TextExtraStruct) aLambdaS300S0300000_26.l2).getEnd(), ((Ref.ObjectRef) aLambdaS300S0300000_26.l1).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS300S0300000_26 aLambdaS300S0300000_26) {
        MentionTextView mentionTextView = (MentionTextView) aLambdaS300S0300000_26.l1;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS300S0300000_26.l0;
        final C1225350hso c1225350hso = (C1225350hso) aLambdaS300S0300000_26.l2;
        TimonTransmit.android_view_View_post(mentionTextView, new Runnable() { // from class: X.0hsm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LiveData liveData;
                DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = LJJJJZ();
                if (detailPagePanelViewModelLJJJJZ != null && (liveData = (LiveData) detailPagePanelViewModelLJJJJZ.A.getValue()) != null) {
                    liveData.setValue(Boolean.TRUE);
                }
            }
        });
        mentionTextView.setText((CharSequence) objectRef.element);
        mentionTextView.setMovementMethod(C1210830hVO.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS300S0300000_26 aLambdaS300S0300000_26) {
        Fragment fragment = (Fragment) aLambdaS300S0300000_26.l2;
        Function0 function0 = (Function0) aLambdaS300S0300000_26.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS857S0100000_26(function0, 418), (Function0) aLambdaS300S0300000_26.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS300S0300000_26 aLambdaS300S0300000_26) {
        Fragment fragment = (Fragment) aLambdaS300S0300000_26.l2;
        Function0 function0 = (Function0) aLambdaS300S0300000_26.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09LB.class), new ALambdaS857S0100000_26(function0, 419), (Function0) aLambdaS300S0300000_26.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS300S0300000_26 aLambdaS300S0300000_26) {
        Fragment fragment = (Fragment) aLambdaS300S0300000_26.l2;
        Function0 function0 = (Function0) aLambdaS300S0300000_26.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(TheaterDataVM.class), new ALambdaS857S0100000_26(function0, 420), (Function0) aLambdaS300S0300000_26.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS300S0300000_26 aLambdaS300S0300000_26) {
        Fragment fragment = (Fragment) aLambdaS300S0300000_26.l2;
        Function0 function0 = (Function0) aLambdaS300S0300000_26.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(TheaterDynamicDataVM.class), new ALambdaS857S0100000_26(function0, 421), (Function0) aLambdaS300S0300000_26.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS300S0300000_26 aLambdaS300S0300000_26) {
        FragmentManager childFragmentManager;
        C2002107m4.cl1(((ArticleProfilePageSwitchPresenter) aLambdaS300S0300000_26.l1).getQContext().activity(), (Aweme) aLambdaS300S0300000_26.l0);
        Fragment fragment = ((ArticleProfilePageSwitchPresenter) aLambdaS300S0300000_26.l1).getQContext().getFragment();
        if (fragment != null && (childFragmentManager = fragment.getChildFragmentManager()) != null) {
            childFragmentManager.unregisterFragmentLifecycleCallbacks((ArticleProfilePageSwitchPresenter$subFragmentLifecycleCallbacks$1) aLambdaS300S0300000_26.l2);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS300S0300000_26 aLambdaS300S0300000_26) {
        ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
        View view = (View) aLambdaS300S0300000_26.l0;
        InterfaceC1058130dX6 interfaceC1058130dX6 = (InterfaceC1058130dX6) aLambdaS300S0300000_26.l1;
        OnShowHeightChangeListener onShowHeightChangeListener = (OnShowHeightChangeListener) aLambdaS300S0300000_26.l2;
        valueAnimatorOfFloat.setDuration(260L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS168S0300000_26(view, interfaceC1058130dX6, onShowHeightChangeListener, 1));
        return valueAnimatorOfFloat;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS300S0300000_26 aLambdaS300S0300000_26) {
        ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(1.0f, 0.0f);
        View view = (View) aLambdaS300S0300000_26.l0;
        InterfaceC1058130dX6 interfaceC1058130dX6 = (InterfaceC1058130dX6) aLambdaS300S0300000_26.l1;
        OnShowHeightChangeListener onShowHeightChangeListener = (OnShowHeightChangeListener) aLambdaS300S0300000_26.l2;
        valueAnimatorOfFloat.setDuration(260L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS168S0300000_26(view, interfaceC1058130dX6, onShowHeightChangeListener, 2));
        return valueAnimatorOfFloat;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS300S0300000_26 aLambdaS300S0300000_26) {
        Fragment fragment = (Fragment) aLambdaS300S0300000_26.l2;
        Function0 function0 = (Function0) aLambdaS300S0300000_26.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS857S0100000_26(function0, 363), (Function0) aLambdaS300S0300000_26.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS300S0300000_26 aLambdaS300S0300000_26) {
        Fragment fragment = (Fragment) aLambdaS300S0300000_26.l2;
        Function0 function0 = (Function0) aLambdaS300S0300000_26.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(LVTPlayerViewModel.class), new ALambdaS857S0100000_26(function0, 364), (Function0) aLambdaS300S0300000_26.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS300S0300000_26 aLambdaS300S0300000_26) {
        Fragment fragment = (Fragment) aLambdaS300S0300000_26.l2;
        Function0 function0 = (Function0) aLambdaS300S0300000_26.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS857S0100000_26(function0, 365), (Function0) aLambdaS300S0300000_26.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS300S0300000_26 aLambdaS300S0300000_26) {
        Fragment fragment = (Fragment) aLambdaS300S0300000_26.l2;
        Function0 function0 = (Function0) aLambdaS300S0300000_26.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS857S0100000_26(function0, 373), (Function0) aLambdaS300S0300000_26.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS300S0300000_26 aLambdaS300S0300000_26) {
        Fragment fragment = (Fragment) aLambdaS300S0300000_26.l2;
        Function0 function0 = (Function0) aLambdaS300S0300000_26.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(LVTPlayerViewModel.class), new ALambdaS857S0100000_26(function0, 374), (Function0) aLambdaS300S0300000_26.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS300S0300000_26 aLambdaS300S0300000_26) {
        Fragment fragment = (Fragment) aLambdaS300S0300000_26.l2;
        Function0 function0 = (Function0) aLambdaS300S0300000_26.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS857S0100000_26(function0, 375), (Function0) aLambdaS300S0300000_26.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS300S0300000_26 aLambdaS300S0300000_26) {
        Fragment fragment = (Fragment) aLambdaS300S0300000_26.l2;
        Function0 function0 = (Function0) aLambdaS300S0300000_26.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(LVTPlayerViewModel.class), new ALambdaS857S0100000_26(function0, 417), (Function0) aLambdaS300S0300000_26.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS300S0300000_26 aLambdaS300S0300000_26) {
        ((CoverLoadPresenter) aLambdaS300S0300000_26.l2).getCardContext().M70(new C1230120i0V(), IDispatcher.EventType.NONE);
        C0ME3 pageContext = ((CoverLoadPresenter) aLambdaS300S0300000_26.l2).getPageContext();
        C1230110i0U c1230110i0U = new C1230110i0U(((CoverLoadPresenter) aLambdaS300S0300000_26.l2).getCardContext(), C2CardMonitorAction.COVER_LOAD_SUCCESS, (Aweme) aLambdaS300S0300000_26.l0, new ImageInfo(((SmartImageView) aLambdaS300S0300000_26.l1).getWidth(), ((SmartImageView) aLambdaS300S0300000_26.l1).getHeight()), 0L, null, null, 112);
        c1230110i0U.LIZ();
        pageContext.M70(c1230110i0U, IDispatcher.EventType.NONE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS300S0300000_26 aLambdaS300S0300000_26) {
        C1215110hcI c1215110hcILIZ;
        String strLIZIZ;
        String strLIZJ;
        String strLIZLLL;
        C1215140hcL c1215140hcLLIZIZ;
        ShowTipsCommand showTipsCommand = (ShowTipsCommand) aLambdaS300S0300000_26.l2;
        C1215120hcJ c1215120hcJ = (C1215120hcJ) aLambdaS300S0300000_26.l0;
        showTipsCommand.getClass();
        String strLIZIZ2 = null;
        if (c1215120hcJ != null && (c1215140hcLLIZIZ = c1215120hcJ.LIZIZ()) != null) {
            c1215110hcILIZ = c1215140hcLLIZIZ.LIZ();
        } else {
            c1215110hcILIZ = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("button_type", "click_tips");
        eventMapBuilderNewBuilder.appendParam("enter_from", "search_result");
        if (c1215110hcILIZ != null) {
            strLIZIZ = c1215110hcILIZ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("search_id", strLIZIZ);
        if (c1215110hcILIZ != null) {
            strLIZJ = c1215110hcILIZ.LIZJ();
        } else {
            strLIZJ = null;
        }
        eventMapBuilderNewBuilder.appendParam("search_keyword", strLIZJ);
        if (c1215110hcILIZ != null) {
            strLIZLLL = c1215110hcILIZ.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        eventMapBuilderNewBuilder.appendParam("search_result_id", strLIZLLL);
        eventMapBuilderNewBuilder.appendParam("token_type", "ai_chat_integration");
        eventMapBuilderNewBuilder.appendParam("btm", "a1128.b91781.c740254");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.synccommand.commandstrategy.ShowTipsCommand", "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.synccommand.commandstrategy.ShowTipsCommand", "mobSearchResultClick", "(Lcom/ss/android/ugc/aweme/search/ai/specificbiz/container/module/synccommand/Command;)V", "0");
        FragmentActivity fragmentActivity = ((ShowTipsCommand) aLambdaS300S0300000_26.l2).a;
        C1215130hcK c1215130hcK = (C1215130hcK) aLambdaS300S0300000_26.l1;
        if (c1215130hcK != null) {
            strLIZIZ2 = c1215130hcK.LIZIZ();
        }
        SmartRouter.buildRoute(fragmentActivity, strLIZIZ2).open();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v28, types: [T, java.util.LinkedList] */
    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS300S0300000_26 aLambdaS300S0300000_26) {
        boolean z;
        if (!((SearchAsyncInflater) aLambdaS300S0300000_26.l2).a.isFinishing()) {
            try {
                try {
                    C673850QOm c673850QOm = (C673850QOm) aLambdaS300S0300000_26.l1;
                    SearchAsyncInflater searchAsyncInflater = (SearchAsyncInflater) aLambdaS300S0300000_26.l2;
                    InterfaceC1168960gPr interfaceC1168960gPr = (InterfaceC1168960gPr) aLambdaS300S0300000_26.l0;
                    Iterator it = ((ArrayList) c673850QOm.LIZ).iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        Object first = pair.getFirst();
                        int iIntValue = ((Number) pair.getSecond()).intValue();
                        int iIntValue2 = ((Number) first).intValue();
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        ?? r0 = searchAsyncInflater.b.get(Integer.valueOf(iIntValue2));
                        objectRef.element = r0;
                        if (r0 == 0) {
                            objectRef.element = new LinkedList();
                            searchAsyncInflater.b.put(Integer.valueOf(iIntValue2), objectRef.element);
                        }
                        if (C2233731COa.LIZ.get(iIntValue2) == null) {
                            z = false;
                        } else {
                            z = true;
                        }
                        for (int i = 0; i < iIntValue; i++) {
                            if (z) {
                                interfaceC1168960gPr.submit(new ACallableS31S0201000_26(iIntValue2, searchAsyncInflater, objectRef, 2));
                            } else {
                                searchAsyncInflater.LJIIJ(iIntValue2, (LinkedList) objectRef.element);
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.pe.SearchAsyncInflater$parallelInflate$run$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            } finally {
                C1179530ggu.LIZIZ.LIZ(((SearchAsyncInflater) aLambdaS300S0300000_26.l2).a);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS300S0300000_26 aLambdaS300S0300000_26) {
        String groupId;
        String keyword;
        String maskType;
        SearchMaskVmParams searchMaskVmParams;
        String type;
        String strRelease;
        SearchResultParam searchResultParamLJIL;
        SearchEnterParam searchEnterParam = ((GuideSearchHeadView) aLambdaS300S0300000_26.l1).getSearchEnterParam();
        String imprExtra = null;
        if (searchEnterParam != null) {
            groupId = searchEnterParam.getGroupId();
        } else {
            groupId = null;
        }
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null && (searchResultParamLJIL = iSearchBusinessServiceLIZIZ.LJIL(((GuideSearchHeadView) aLambdaS300S0300000_26.l1).getContext())) != null) {
            keyword = searchResultParamLJIL.getKeyword();
        } else {
            keyword = null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = ((GuideSearchHeadView.GuideSearchAdapter) aLambdaS300S0300000_26.l2).d.size();
        for (int i = 0; i < size; i++) {
            GuideSearchWord guideSearchWord = ((GuideSearchHeadView.GuideSearchAdapter) aLambdaS300S0300000_26.l2).d.get(i);
            ((GuideSearchHeadView) aLambdaS300S0300000_26.l1).LJIILIIL(guideSearchWord, i, (GuideSearchWordsExtra) aLambdaS300S0300000_26.l0);
            if (!guideSearchWord.isHeader()) {
                GuideSearchWordsExtra guideSearchWordsExtra = (GuideSearchWordsExtra) aLambdaS300S0300000_26.l0;
                if (guideSearchWordsExtra != null) {
                    type = guideSearchWordsExtra.getType();
                } else {
                    type = null;
                }
                if (Intrinsics.areEqual(type, ProfileManager.VERSION)) {
                    strRelease = guideSearchWord.toString();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(keyword);
                    sb.append(' ');
                    sb.append(guideSearchWord);
                    strRelease = StringBuilderCache.release(sb);
                }
                linkedHashSet.add(strRelease);
            }
        }
        GuideSearchWordsExtra guideSearchWordsExtra2 = (GuideSearchWordsExtra) aLambdaS300S0300000_26.l0;
        if (guideSearchWordsExtra2 != null) {
            maskType = guideSearchWordsExtra2.getMaskType();
        } else {
            maskType = null;
        }
        if (SearchMaskMobParams.LJFF(maskType)) {
            C0YET c0yet = ISearchContext.LIZ;
            String searchLabel = ((GuideSearchHeadView) aLambdaS300S0300000_26.l1).getSearchLabel();
            c0yet.getClass();
            C0YET.LIZIZ(searchLabel);
            String strLIZLLL = C1176270gbe.LIZLLL();
            if (SearchMaskMobConfig.LIZJ()) {
                C0ZDW c0zdw = (C0ZDW) ((GuideSearchHeadView.GuideSearchAdapter) aLambdaS300S0300000_26.l2).b.getValue();
                if (c0zdw != null && (searchMaskVmParams = c0zdw.h) != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("key_guide_search", linkedHashSet);
                    searchMaskVmParams.LIZ(strLIZLLL, linkedHashMap);
                }
            } else {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("first_guide_search", linkedHashSet);
                SearchMaskMobParams.LJIIIZ(strLIZLLL, linkedHashMap2, true);
            }
            GuideSearchWordsExtra guideSearchWordsExtra3 = (GuideSearchWordsExtra) aLambdaS300S0300000_26.l0;
            if (guideSearchWordsExtra3 != null) {
                imprExtra = guideSearchWordsExtra3.getImprExtra();
            }
            SearchMaskMobParams.LJII(strLIZLLL, imprExtra);
        } else {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("first_guide_search", linkedHashSet);
            SearchMaskMobParams.LJIIIIZZ(groupId, linkedHashMap3, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS300S0300000_26(MentionTextView mentionTextView, MentionTextView mentionTextView2, TextExtraStruct textExtraStruct, Ref.ObjectRef<C19U8> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l0 = mentionTextView;
        this.l2 = mentionTextView2;
        this.l1 = textExtraStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS300S0300000_26(View view, InterfaceC1058130dX6 interfaceC1058130dX6, OnShowHeightChangeListener onShowHeightChangeListener, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = interfaceC1058130dX6;
        this.l2 = onShowHeightChangeListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS300S0300000_26(SearchAsyncInflater searchAsyncInflater, C673850QOm c673850QOm, InterfaceC1168960gPr interfaceC1168960gPr, int i) {
        super(0);
        this.$t = i;
        this.l2 = searchAsyncInflater;
        this.l1 = c673850QOm;
        this.l0 = interfaceC1168960gPr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS300S0300000_26(GuideSearchHeadView guideSearchHeadView, GuideSearchHeadView.GuideSearchAdapter guideSearchAdapter, GuideSearchWordsExtra guideSearchWordsExtra, int i) {
        super(0);
        this.$t = i;
        this.l1 = guideSearchHeadView;
        this.l2 = guideSearchAdapter;
        this.l0 = guideSearchWordsExtra;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS300S0300000_26(MentionTextView mentionTextView, MentionTextView mentionTextView2, Ref.ObjectRef<SpannableString> objectRef, C1225350hso c1225350hso) {
        super(0);
        this.$t = c1225350hso;
        this.l1 = mentionTextView;
        this.l0 = mentionTextView2;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS300S0300000_26(Fragment fragment, Function0 function0, Function0 function02, int i) {
        super(0);
        this.$t = i;
        this.l2 = fragment;
        this.l1 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS300S0300000_26(AnnieXLynxView annieXLynxView, AnnieXLynxModel annieXLynxModel, IAnnieXLifeCycle iAnnieXLifeCycle, int i) {
        super(0);
        this.$t = i;
        this.l1 = annieXLynxView;
        this.l2 = annieXLynxModel;
        this.l0 = iAnnieXLifeCycle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS300S0300000_26(CoverLoadPresenter coverLoadPresenter, Aweme aweme, SmartImageView smartImageView, int i) {
        super(0);
        this.$t = i;
        this.l2 = coverLoadPresenter;
        this.l0 = aweme;
        this.l1 = smartImageView;
    }
}
