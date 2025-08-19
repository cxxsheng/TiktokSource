package com.ss.android.ugc.aweme.feed.ui.shareim;

import X.C0K4B;
import X.C1064203zB;
import X.C1082710eAk;
import X.C1083060eBJ;
import X.C1083110eBO;
import X.C618000O5r;
import X.C618010O5s;
import X.InterfaceC945000aad;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS162S0100000_24;
import Y.ASListenerS15S0100000_24;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.shareim.ShareWithImDialog;
import com.ss.android.ugc.aweme.feed.ui.shareim.layout.MaxHeightRecyclerView;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes18.dex */
public final class ShareWithImDialog extends BottomSheetDialog implements LifecycleOwner, ViewModelStoreOwner, InterfaceC945000aad {
    public static boolean showing;
    public ViewModelStore _viewModelStore;
    public ActionsManager actionsManager;
    public IUserActiveViewModel activeStatusViewModel;
    public final List<BottomSheetBehavior.BottomSheetCallback> callbacks;
    public View designBottomSheet;
    public Function0<Unit> dismissListener;
    public Runnable dismissRunnable;
    public long enterTime;
    public boolean hasScrolled;
    public final View headerView;
    public RecyclerView imContactList;
    public long initTime;
    public boolean isIMEnable;
    public final boolean isLive;
    public final boolean isMsgFakeAweme;
    public LinearLayoutManager layoutManager;
    public FragmentActivity lifecycleOwner;
    public final LifecycleRegistry lifecycleRegistry;
    public boolean needMobScroll;
    public final C618000O5r recyclerViewDecoration;
    public LinearLayout rootView;
    public final int screenHeight;
    public C1083060eBJ shareWithImAdapter;
    public final C1083110eBO shareWithImBean;
    public final Lazy shareWithImModel$delegate;
    public View topTip;
    public static final C618010O5s Companion = new Object() { // from class: X.0O5s
    };
    public static final int HORIZONTAL_PADDING_PX = (int) UIUtils.dip2Px(ApplicationHolder.getApplication(), 16.0f);
    public static final int VERTICAL_PADDING_PX = (int) UIUtils.dip2Px(ApplicationHolder.getApplication(), 10.0f);
    public static List<Runnable> runnableList = new ArrayList();
    public static float topTipsHeight = 24.0f;
    public static float itemHeightWithPadding = 56.0f;
    public static final float ITEM_BG_CORNER_RADIUS = UIUtils.dip2Px(ApplicationHolder.getApplication(), 8.0f);
    public static final float CORNER_HEIGHT = UIUtils.dip2Px(ApplicationHolder.getApplication(), 6.0f);
    public static final float HORIZONTAL_MARGIN = UIUtils.dip2Px(ApplicationHolder.getApplication(), 12.0f);

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.lifecycleRegistry;
    }

    private final boolean hasHorizontalScrolled() {
        View view = this.headerView;
        if (view instanceof C1064203zB) {
            view.getClass();
            return false;
        }
        return false;
    }

    public final C0K4B getShareWithImModel() {
        return (C0K4B) this.shareWithImModel$delegate.getValue();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_feed_ui_shareim_ShareWithImDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        if (this._viewModelStore == null) {
            this._viewModelStore = new ViewModelStore();
        }
        ViewModelStore viewModelStore = this._viewModelStore;
        Intrinsics.checkNotNull(viewModelStore, "null cannot be cast to non-null type androidx.lifecycle.ViewModelStore");
        return viewModelStore;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        MutableLiveData<Boolean> mutableLiveData;
        C0K4B shareWithImModel = getShareWithImModel();
        if (shareWithImModel != null && (mutableLiveData = shareWithImModel.d) != null) {
            mutableLiveData.postValue(Boolean.TRUE);
        }
        super.onBackPressed();
        if (this.isLive) {
        } else {
            throw null;
        }
    }

    private final void sendMessageOnDismiss() {
        LinkedHashSet<IMContact> linkedHashSet;
        C1083060eBJ c1083060eBJ = this.shareWithImAdapter;
        if (c1083060eBJ != null && (linkedHashSet = c1083060eBJ.e) != null && linkedHashSet.size() > 0 && 1 != 0) {
            CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.toList(linkedHashSet));
            IMProxy.get().getShareService();
            getContext();
            CollectionsKt___CollectionsKt.toList(linkedHashSet);
            throw null;
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        IUserActiveViewModel iUserActiveViewModel = this.activeStatusViewModel;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.onDialogDismiss();
        }
        Function0<Unit> function0 = this.dismissListener;
        if (function0 != null) {
            function0.invoke();
        }
        super.dismiss();
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        ViewModelStore viewModelStore = this._viewModelStore;
        if (viewModelStore != null) {
            viewModelStore.clear();
        }
        Runnable runnable = this.dismissRunnable;
        if (runnable != null) {
            runnable.run();
        }
        sendMessageOnDismiss();
    }

    public final void expandLayout() {
        ViewTreeObserver viewTreeObserver;
        C1083060eBJ c1083060eBJ = this.shareWithImAdapter;
        if (c1083060eBJ != null) {
            c1083060eBJ.notifyDataSetChanged();
        }
        View viewFindViewById = findViewById(R.id.ehu);
        if (!(viewFindViewById instanceof View)) {
            viewFindViewById = null;
        }
        BottomSheetBehavior.from(viewFindViewById).setState(3);
        RecyclerView recyclerView = this.imContactList;
        if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0eBM
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    int childCount;
                    int size;
                    RecyclerView recyclerView2;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    RecyclerView recyclerView3;
                    List<IMContact> list;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.a.layoutManager.findFirstVisibleItemPosition();
                    this.a.layoutManager.findLastVisibleItemPosition();
                    C1083060eBJ c1083060eBJ2 = this.a.shareWithImAdapter;
                    if (c1083060eBJ2 != null) {
                        c1083060eBJ2.LLLLIL();
                    }
                    RecyclerView recyclerView4 = this.a.imContactList;
                    if (recyclerView4 != null) {
                        childCount = recyclerView4.getChildCount();
                    } else {
                        childCount = 0;
                    }
                    ShareWithImDialog shareWithImDialog = this.a;
                    long j = shareWithImDialog.initTime;
                    C1083060eBJ c1083060eBJ3 = shareWithImDialog.shareWithImAdapter;
                    if (c1083060eBJ3 != null && (list = c1083060eBJ3.b) != null) {
                        size = list.size();
                    } else {
                        size = 0;
                    }
                    C1082700eAj.LIZ(size, j, jCurrentTimeMillis, true);
                    Rect rect = new Rect();
                    if (childCount != 0 && (recyclerView2 = this.a.imContactList) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView2, 0)) != null && (recyclerView3 = this.a.imContactList) != null) {
                        recyclerView3.getDecoratedBoundsWithMargins(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, rect);
                    }
                    UnitUtils.px2dp(rect.bottom - rect.top);
                    this.a.getClass();
                    throw null;
                }
            });
        }
    }

    private final void initViewModel() {
        IUserActiveViewModel iUserActiveViewModelLIZJ;
        MutableLiveData<List<IMContact>> mutableLiveData;
        IImUserActiveService userActiveStatusService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getUserActiveStatusService();
        List<String> listMutableListOf = null;
        if (userActiveStatusService != null) {
            iUserActiveViewModelLIZJ = userActiveStatusService.LIZJ(getContext(), UserActiveFetchScene.LONG_PRESS_PULL);
        } else {
            iUserActiveViewModelLIZJ = null;
        }
        this.activeStatusViewModel = iUserActiveViewModelLIZJ;
        if (this.isIMEnable && !IMProxy.get().isImReduction()) {
            C0K4B shareWithImModel = getShareWithImModel();
            if (shareWithImModel != null && (mutableLiveData = shareWithImModel.c) != null) {
                mutableLiveData.observe(this, new AObjectS162S0100000_24(this, 75));
            }
            final C0K4B shareWithImModel2 = getShareWithImModel();
            if (shareWithImModel2 != null) {
                IImContactService.ILoadCallback iLoadCallback = new IImContactService.ILoadCallback() { // from class: X.0L8a
                    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
                    public final void onLoadError(Throwable t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        C0K4B c0k4b = shareWithImModel2;
                        c0k4b.a = false;
                        c0k4b.c.postValue(new ArrayList());
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        String strLIZIZ = FunctoolsKt.LIZIZ(this);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Load Message Error: ");
                        sb.append(t2.getMessage());
                        String strRelease = StringBuilderCache.release(sb);
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZIZ(strLIZIZ, strRelease, null);
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
                    public final void onLoadSuccess(List<IMContact> list) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(list, "list");
                        InterfaceC1084320eDL commonService = C1093580eSH.LIZIZ.getCommonService();
                        shareWithImModel2.getClass();
                        if (commonService.LJFF(null)) {
                            shareWithImModel2.getClass();
                        }
                        C0K4B c0k4b = shareWithImModel2;
                        if (list.size() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c0k4b.a = z;
                        shareWithImModel2.c.postValue(list);
                    }
                };
                Long lLLFII = IMProxy.get().getExperimentService().LLFII(null, null);
                if (lLLFII != null) {
                    listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(String.valueOf(lLLFII.longValue()));
                }
                IExternalContactService contactService = IMProxy.get().getContactService();
                C1082710eAk c1082710eAk = new C1082710eAk();
                c1082710eAk.LJII = listMutableListOf;
                contactService.LJJJZ(c1082710eAk, iLoadCallback);
                return;
            }
            return;
        }
        if (this.headerView == null) {
            cancel("direct_exit");
        }
        expandLayout();
    }

    private final void initView() {
        LinearLayout linearLayout;
        MaxHeightRecyclerView maxHeightRecyclerView;
        int measuredHeight;
        View viewFindViewById = findViewById(R.id.root);
        if ((viewFindViewById instanceof LinearLayout) && (linearLayout = (LinearLayout) viewFindViewById) != null) {
            linearLayout.setBackground(ContextCompat.getDrawable(linearLayout.getContext(), R.drawable.__res_0x7f0812d2));
        } else {
            linearLayout = null;
        }
        this.rootView = linearLayout;
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setGravity(80);
        }
        this.enterTime = System.currentTimeMillis();
        View viewFindViewById2 = findViewById(R.id.sov);
        if (viewFindViewById2 instanceof MaxHeightRecyclerView) {
            maxHeightRecyclerView = (MaxHeightRecyclerView) viewFindViewById2;
        } else {
            maxHeightRecyclerView = null;
        }
        if (maxHeightRecyclerView != null) {
            Context context = maxHeightRecyclerView.getContext();
            if (context == null) {
                return;
            }
            C1083060eBJ c1083060eBJ = new C1083060eBJ(context);
            c1083060eBJ.c = new Function4<View, Boolean, Runnable, String, Unit>() { // from class: com.ss.android.ugc.aweme.feed.ui.shareim.ShareWithImDialog$initView$3$1$1
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(View view, Boolean bool, Runnable runnable, String str) {
                    View view2 = view;
                    boolean zBooleanValue = bool.booleanValue();
                    Runnable runnable2 = runnable;
                    String str2 = str;
                    Intrinsics.checkNotNullParameter(view2, "view");
                    ShareWithImDialog shareWithImDialog = this.this$0;
                    shareWithImDialog.dismissRunnable = runnable2;
                    if (zBooleanValue) {
                        if (str2 == null || str2.length() == 0) {
                            str2 = "button";
                        }
                        shareWithImDialog.cancel(str2);
                    } else if (runnable2 != null) {
                        runnable2.run();
                    }
                    return Unit.INSTANCE;
                }
            };
            maxHeightRecyclerView.setHasFixedSize(false);
            getShareWithImModel();
            c1083060eBJ.f = this;
            getShareWithImModel();
            maxHeightRecyclerView.setAdapter(c1083060eBJ);
            maxHeightRecyclerView.addItemDecoration(this.recyclerViewDecoration);
            View view = this.headerView;
            if (view != null) {
                ((ArrayList) c1083060eBJ.a).add(view);
                boolean z = view instanceof C1064203zB;
            }
            this.shareWithImAdapter = c1083060eBJ;
            maxHeightRecyclerView.setLayoutManager(this.layoutManager);
            maxHeightRecyclerView.addOnScrollListener(new ASListenerS15S0100000_24(this, 6));
            View view2 = this.headerView;
            if (view2 != null) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            }
            int screenHeight = (UIUtils.getScreenHeight(maxHeightRecyclerView.getContext()) * 2) / 3;
            View view3 = this.headerView;
            if (view3 != null) {
                measuredHeight = view3.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
            maxHeightRecyclerView.setMaxHeight(Math.min(screenHeight, (int) (measuredHeight + (UIUtils.dip2Px(maxHeightRecyclerView.getContext(), itemHeightWithPadding) * 5.5f) + CORNER_HEIGHT)));
        } else {
            maxHeightRecyclerView = null;
        }
        this.imContactList = maxHeightRecyclerView;
        View viewFindViewById3 = findViewById(R.id._01h_res_0x7f0aafcd);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
        } else {
            viewFindViewById3 = null;
        }
        this.topTip = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, new ACListenerS40S0100000_2(this, 2151));
            viewFindViewById4.setContentDescription("关闭");
            viewFindViewById4.setImportantForAccessibility(1);
        }
        View viewFindViewById5 = findViewById(R.id.ehu);
        if (viewFindViewById5 != null) {
            viewFindViewById5.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(viewFindViewById5.getResources(), R.color.transparent));
        } else {
            viewFindViewById5 = null;
        }
        this.designBottomSheet = viewFindViewById5;
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(findViewById(R.id.ehu));
        bottomSheetBehaviorFrom.setPeekHeight(0);
        bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0eBN
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                Iterator<BottomSheetBehavior.BottomSheetCallback> it = this.LIZ.callbacks.iterator();
                while (it.hasNext()) {
                    it.next().onSlide(bottomSheet, f);
                }
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                Iterator<BottomSheetBehavior.BottomSheetCallback> it = this.LIZ.callbacks.iterator();
                while (it.hasNext()) {
                    it.next().onStateChanged(bottomSheet, i);
                }
            }
        });
        bottomSheetBehaviorFrom.setHideable(true);
        addBehaviorCallBack(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.04t0
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i != 4) {
                    if (i == 5) {
                        ShareWithImDialog shareWithImDialog = this.LIZ;
                        if (!shareWithImDialog.isLive) {
                            shareWithImDialog.getClass();
                            throw null;
                        }
                    } else {
                        return;
                    }
                }
                this.LIZ.cancel("direct_exit");
            }
        });
        throw null;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_feed_ui_shareim_ShareWithImDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BottomSheetDialog bottomSheetDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(bottomSheetDialog);
        }
        super.onStart();
    }

    @Override // X.InterfaceC945000aad
    public void dismiss(String exitMethod) {
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        dismiss();
    }

    private final FragmentActivity findFragmentActivity(Context context) {
        while ((context instanceof ContextWrapper) && !(context instanceof FragmentActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(context, "getBaseContext(...)");
        }
        if (context instanceof FragmentActivity) {
            return (FragmentActivity) context;
        }
        return null;
    }

    public final void addBehaviorCallBack(BottomSheetBehavior.BottomSheetCallback bottomSheetCallback) {
        Intrinsics.checkNotNullParameter(bottomSheetCallback, "bottomSheetCallback");
        if (!this.callbacks.contains(bottomSheetCallback)) {
            this.callbacks.add(bottomSheetCallback);
        }
    }

    public final void fetchActiveStatus(List<? extends IMContact> list) {
        IUserActiveViewModel iUserActiveViewModel;
        if (list != null && (iUserActiveViewModel = this.activeStatusViewModel) != null) {
            iUserActiveViewModel.l80(CollectionsKt___CollectionsKt.toMutableList((Collection) list), UserActiveFetchScene.LONG_PRESS_PULL, 0);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        setContentView(R.layout.__res_0x7f0d083e);
        initView();
        initViewModel();
    }

    public final void cancel(String exitMethod) {
        int i;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        C0K4B shareWithImModel = getShareWithImModel();
        if (shareWithImModel != null && (mutableLiveData = shareWithImModel.d) != null) {
            mutableLiveData.postValue(Boolean.TRUE);
        }
        cancel();
        if (!this.isLive) {
            if (!this.hasScrolled && !hasHorizontalScrolled()) {
                i = 0;
            } else {
                i = 1;
            }
            long j = this.enterTime;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("exit_method", exitMethod);
            eventMapBuilderNewBuilder.appendParam("has_scrolled", i);
            eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - j);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_trans_layer_all_methods", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.shareim.FeedLongPressPanelMob", "com.ss.android.ugc.aweme.feed.ui.shareim.FeedLongPressPanelMob", "mobExitTransLayerFromAllMethods", "(Ljava/lang/String;ZJ)V", "0");
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0O5r] */
    public ShareWithImDialog(final Context context, C1083110eBO shareWithImBean, View view) {
        super(context, R.style.__res_0x7f120732);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareWithImBean, "shareWithImBean");
        this.headerView = view;
        this.layoutManager = new LinearLayoutManager(context);
        this.callbacks = new ArrayList();
        this.needMobScroll = true;
        this.isIMEnable = true;
        this.screenHeight = ScreenUtils.getScreenHeight(context);
        this.recyclerViewDecoration = new RecyclerView.ItemDecoration(context) { // from class: X.0O5r
            public final Paint a;
            public final Paint b;
            public final Rect c;
            public final RectF d;
            public final Path e;
            public final List<Float> f;
            public float g;
            public float h;

            {
                Intrinsics.checkNotNullParameter(context, "context");
                Paint paint = new Paint();
                paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.LineReverse2));
                paint.setStrokeWidth(1.0f);
                paint.setStyle(Paint.Style.FILL);
                this.a = paint;
                Paint paint2 = new Paint();
                paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.BGReverse));
                this.b = paint2;
                this.c = new Rect();
                this.d = new RectF();
                this.e = new Path();
                this.f = new ArrayList();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
                C1083060eBJ c1083060eBJ;
                RecyclerView.LayoutManager layoutManager;
                Intrinsics.checkNotNullParameter(c, "c");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.onDraw(c, parent, state);
                RecyclerView.Adapter adapter = parent.getAdapter();
                if (adapter instanceof C1083060eBJ) {
                    c1083060eBJ = (C1083060eBJ) adapter;
                } else {
                    c1083060eBJ = null;
                }
                ((ArrayList) this.f).clear();
                int childCount = parent.getChildCount();
                if (childCount >= 0) {
                    int i = 0;
                    while (true) {
                        if (c1083060eBJ != null) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (layoutManager = parent.getLayoutManager()) != null) {
                                int position = layoutManager.getPosition(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                                if (c1083060eBJ.getItemViewType(position) >= 1000) {
                                    parent.getDecoratedBoundsWithMargins(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, this.c);
                                    if (position == c1083060eBJ.LLLLIL()) {
                                        this.d.top = this.c.top;
                                    } else if (i == parent.getChildCount() - 1) {
                                        RectF rectF = this.d;
                                        float f = this.c.left;
                                        C618010O5s c618010O5s = ShareWithImDialog.Companion;
                                        c618010O5s.getClass();
                                        float f2 = ShareWithImDialog.HORIZONTAL_MARGIN;
                                        rectF.left = f + f2;
                                        RectF rectF2 = this.d;
                                        Rect rect = this.c;
                                        rectF2.bottom = rect.bottom;
                                        float f3 = rect.right;
                                        c618010O5s.getClass();
                                        rectF2.right = f3 - f2;
                                        float f4 = this.c.left;
                                        c618010O5s.getClass();
                                        this.g = f4 + f2;
                                        float f5 = this.c.right;
                                        c618010O5s.getClass();
                                        this.h = f5 - f2;
                                    } else if (i == 0) {
                                        RectF rectF3 = this.d;
                                        float f6 = this.c.top;
                                        ShareWithImDialog.Companion.getClass();
                                        rectF3.top = f6 - ShareWithImDialog.CORNER_HEIGHT;
                                    }
                                    ((ArrayList) this.f).add(Float.valueOf(this.c.bottom));
                                }
                            }
                        }
                        this.c.setEmpty();
                        if (i == childCount) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                RectF rectF4 = this.d;
                C618010O5s c618010O5s2 = ShareWithImDialog.Companion;
                c618010O5s2.getClass();
                float f7 = ShareWithImDialog.ITEM_BG_CORNER_RADIUS;
                c618010O5s2.getClass();
                this.e.reset();
                float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(f7, 0.0f);
                float fCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(f7, 0.0f);
                float fCoerceAtLeast3 = RangesKt___RangesKt.coerceAtLeast(0.0f, 0.0f);
                float fCoerceAtLeast4 = RangesKt___RangesKt.coerceAtLeast(0.0f, 0.0f);
                this.e.addRoundRect(rectF4, new float[]{fCoerceAtLeast, fCoerceAtLeast, fCoerceAtLeast2, fCoerceAtLeast2, fCoerceAtLeast3, fCoerceAtLeast3, fCoerceAtLeast4, fCoerceAtLeast4}, Path.Direction.CW);
                c.drawPath(this.e, this.b);
                Iterator it = ((ArrayList) this.f).iterator();
                while (it.hasNext()) {
                    float fFloatValue = ((Number) it.next()).floatValue();
                    c.drawLine(this.g, fFloatValue, this.h, fFloatValue, this.a);
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                C1083060eBJ c1083060eBJ;
                float f;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view2, parent, state);
                int childAdapterPosition = parent.getChildAdapterPosition(view2);
                RecyclerView.Adapter adapter = parent.getAdapter();
                if ((adapter instanceof C1083060eBJ) && (c1083060eBJ = (C1083060eBJ) adapter) != null && c1083060eBJ.getItemViewType(childAdapterPosition) >= 1000) {
                    int i = ShareWithImDialog.HORIZONTAL_PADDING_PX;
                    outRect.left = i * 2;
                    outRect.right = i * 2;
                    int i2 = ShareWithImDialog.VERTICAL_PADDING_PX;
                    outRect.bottom = i2;
                    float f2 = i2;
                    if (childAdapterPosition == c1083060eBJ.LLLLIL()) {
                        ShareWithImDialog.Companion.getClass();
                        f = ShareWithImDialog.CORNER_HEIGHT;
                    } else {
                        f = 0.0f;
                    }
                    outRect.top = (int) (f2 + f);
                }
            }
        };
        throw null;
    }
}
