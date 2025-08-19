package com.ss.android.ugc.aweme.closefriends;

import X.C043C;
import X.C113D;
import X.C113Q;
import X.C1307104xG;
import X.C19383910lm;
import X.C194896116t;
import X.C194899116w;
import X.C194944118p;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.MediatorLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsManageViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class CloseFriendsChooseDialog extends BottomSheetDialogFragment {
    public static final C194896116t Companion = new Object() { // from class: X.116t
    };
    public static final String TAG = "CloseFriendsInviteDialog";
    public final Lazy adapter$delegate;
    public TextView bottomBtn;
    public C194899116w bottomItemData;
    public DmtTextView closeFriendsDesc;
    public final Lazy closeFriendsViewModel$delegate;
    public ImageView exitView;
    public final Lazy fakeSearchBar$delegate;
    public boolean firstShowNetworkErrorToast = true;
    public RecyclerView friendInviteList;
    public final boolean isUseSearchFunc;
    public final Lazy mStatusViewModel$delegate;
    public final Lazy normalContentView$delegate;
    public final Lazy searchView$delegate;
    public DmtStatusView.Builder statusBuilder;
    public DmtStatusView statusView;

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d12de;
    }

    /* renamed from: com.ss.android.ugc.aweme.closefriends.CloseFriendsChooseDialog$initSearch$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass2(Object obj) {
            super(0, obj, CloseFriendsChooseDialog.class, "quitSearch", "quitSearch()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((CloseFriendsChooseDialog) this.receiver).quitSearch();
        }
    }

    private final CloseFriendsInviteAdapter getAdapter() {
        return (CloseFriendsInviteAdapter) this.adapter$delegate.getValue();
    }

    private final IUserActiveViewModel getMStatusViewModel() {
        return (IUserActiveViewModel) this.mStatusViewModel$delegate.getValue();
    }

    private final boolean isSearchingMode() {
        CfSearchView searchView = getSearchView();
        if (searchView == null || !ViewExtensionsKt.isVisibile(searchView)) {
            return false;
        }
        return true;
    }

    private final void mobCloseFriendsEmpty() {
        TrackerAttributionWrapper.LIZLLL("close_friends_moment_add_friends_show", "com.ss.android.ugc.aweme.closefriends.CloseFriendsChooseDialog", "com.ss.android.ugc.aweme.closefriends.CloseFriendsChooseDialog", "mobCloseFriendsEmpty", "()V", "0");
    }

    private final void mobCloseFriendsPopupShow() {
        TrackerAttributionWrapper.LIZLLL("close_friends_choose_popup_show", "com.ss.android.ugc.aweme.closefriends.CloseFriendsChooseDialog", "com.ss.android.ugc.aweme.closefriends.CloseFriendsChooseDialog", "mobCloseFriendsPopupShow", "()V", "0");
    }

    public final CloseFriendsManageViewModel getCloseFriendsViewModel() {
        return (CloseFriendsManageViewModel) this.closeFriendsViewModel$delegate.getValue();
    }

    public final View getFakeSearchBar() {
        return (View) this.fakeSearchBar$delegate.getValue();
    }

    public final View getNormalContentView() {
        return (View) this.normalContentView$delegate.getValue();
    }

    public final CfSearchView getSearchView() {
        return (CfSearchView) this.searchView$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        IUserActiveViewModel mStatusViewModel = getMStatusViewModel();
        if (mStatusViewModel != null) {
            mStatusViewModel.LLILZIL(false);
        }
    }

    private final void initObserver() {
        MediatorLiveData<C113D> mediatorLiveData;
        CloseFriendsManageViewModel closeFriendsViewModel = getCloseFriendsViewModel();
        if (closeFriendsViewModel != null && (mediatorLiveData = closeFriendsViewModel.d) != null) {
            mediatorLiveData.observe(this, new C1307104xG(new ALambdaS922S0100000_38(this, 134)));
        }
    }

    private final void initStatusView() {
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setErrorView(generateErrorView());
        this.statusBuilder = builderCreateDefaultBuilder;
        DmtStatusView dmtStatusView = this.statusView;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
    }

    private final BottomSheetBehavior<View> getBottomSheetBehavior() {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.Behavior behavior;
        CoordinatorLayout.LayoutParams layoutParams2;
        View view;
        View view2 = getView();
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
            behavior = layoutParams2.getBehavior();
        } else {
            behavior = null;
        }
        if (!(behavior instanceof BottomSheetBehavior)) {
            return null;
        }
        return (BottomSheetBehavior) behavior;
    }

    private final void initSearch() {
        if (this.isUseSearchFunc) {
            View fakeSearchBar = getFakeSearchBar();
            if (fakeSearchBar != null) {
                ViewExtensionFunctionsKt.onDebounceClick(500L, fakeSearchBar, new ALambdaS922S0100000_38(this, 135));
            }
            CfSearchView searchView = getSearchView();
            if (searchView != null) {
                searchView.LIZIZ(this, getCloseFriendsViewModel(), 0, null);
            }
            CfSearchView searchView2 = getSearchView();
            if (searchView2 != null) {
                searchView2.setOnQuitSearch(new AnonymousClass2(this));
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View view;
        super.onStart();
        View view2 = getView();
        Object parent = null;
        if (view2 != null) {
            parent = view2.getParent();
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            view.setBackgroundColor(0);
        }
        View view3 = getView();
        if (view3 != null) {
            TimonTransmit.android_view_View_postDelayed(view3, new Runnable() { // from class: X.0juo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Window window;
                    Dialog dialog = this.a.getDialog();
                    if (dialog != null && (window = dialog.getWindow()) != null) {
                        window.setWindowAnimations(R.style.__res_0x7f12091f);
                    }
                }
            }, 50L);
        }
    }

    public CloseFriendsChooseDialog() {
        IStoryService iStoryServiceStoryService;
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        this.isUseSearchFunc = (iExternalService == null || (iStoryServiceStoryService = iExternalService.storyService()) == null || !iStoryServiceStoryService.needCloseFriendDialogSearch()) ? false : true;
        this.searchView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, NitaOptAB.OPEN_ALL));
        this.fakeSearchBar$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 82));
        this.normalContentView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 83));
        this.closeFriendsViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 124));
        this.mStatusViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 125));
        this.adapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 123));
    }

    private final View generateErrorView() {
        DmtTextView dmtTextView = new DmtTextView(requireContext());
        dmtTextView.setTextSize(14.0f);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.TextReverse3));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "网络错误，点击重试");
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.116s
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                CloseFriendsManageViewModel closeFriendsViewModel = this.a.getCloseFriendsViewModel();
                if (closeFriendsViewModel != null) {
                    closeFriendsViewModel.qp(10);
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(ds.linkColor);
                ds.setUnderlineText(false);
            }
        }, 5, 9, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f0601f2)), 5, 9, 33);
        dmtTextView.setMovementMethod(LinkMovementMethod.getInstance());
        dmtTextView.setAutoLinkMask(0);
        dmtTextView.setText(spannableStringBuilder);
        dmtTextView.setGravity(17);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams);
        return dmtTextView;
    }

    public final void onSearchClick() {
        Object parent;
        ViewParent parent2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view;
        switchUserListNestedScrollEnable(false);
        BottomSheetBehavior<View> bottomSheetBehavior = getBottomSheetBehavior();
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setPeekHeight(ScreenUtils.getScreenHeight(getContext()));
            View view2 = getView();
            ViewGroup.LayoutParams layoutParams = null;
            if (view2 != null) {
                parent = view2.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof View) && (view = (View) parent) != null) {
                layoutParams = view.getLayoutParams();
            }
            if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.height = ScreenUtils.getScreenHeight(getContext());
            }
            View view3 = getView();
            if (view3 != null && (parent2 = view3.getParent()) != null) {
                parent2.requestLayout();
            }
        }
        startSwitchSearchAnim(new ALambdaS869S0100000_38(this, 126));
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "close_friends_moment");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_friend", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.CloseFriendsChooseDialog", "com.ss.android.ugc.aweme.closefriends.CloseFriendsChooseDialog", "onSearchClick", "()V", "0");
    }

    public final void quitSearch() {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        ViewParent parent2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view;
        switchUserListNestedScrollEnable(true);
        BottomSheetBehavior<View> bottomSheetBehavior = getBottomSheetBehavior();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setPeekHeight(ScreenUtils.getScreenHeight(getContext()));
            View view2 = getView();
            if (view2 != null) {
                parent = view2.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof View) && (view = (View) parent) != null) {
                layoutParams = view.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.height = (int) (ScreenUtils.getScreenHeight(getContext()) * 0.73f);
            }
            View view3 = getView();
            if (view3 != null && (parent2 = view3.getParent()) != null) {
                parent2.requestLayout();
            }
        }
        View view4 = getView();
        if (view4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._3_g_res_0x7f0ac41b);
        }
        C043C.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ArrayList());
        CfSearchView searchView = getSearchView();
        if (searchView != null) {
            searchView.setVisibility(8);
        }
        View normalContentView = getNormalContentView();
        if (normalContentView != null) {
            normalContentView.setVisibility(0);
        }
    }

    private final void switchUserListNestedScrollEnable(boolean z) {
        RecyclerView recyclerView = this.friendInviteList;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(z);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120ccc);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        IUserActiveViewModel mStatusViewModel = getMStatusViewModel();
        if (mStatusViewModel != null) {
            mStatusViewModel.Dz0();
        }
    }

    public final void onFailure(boolean z) {
        if (z) {
            DmtStatusView dmtStatusView = this.statusView;
            if (dmtStatusView != null) {
                dmtStatusView.showError();
                return;
            }
            return;
        }
        getAdapter().LLLLLLZZ();
    }

    public final void onLoading(boolean z) {
        if (z) {
            DmtStatusView dmtStatusView = this.statusView;
            if (dmtStatusView != null) {
                dmtStatusView.showLoading();
                return;
            }
            return;
        }
        getAdapter().showLoadMoreLoading();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.CloseFriendsChooseDialog$startSwitchSearchAnim$1", f = "CloseFriendsChooseDialog.kt", i = {}, l = {195}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.closefriends.CloseFriendsChooseDialog$startSwitchSearchAnim$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function0<Unit> $onEnd;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$onEnd = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CloseFriendsChooseDialog.this.new AnonymousClass1(this.$onEnd, continuation);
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
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Dialog dialog = CloseFriendsChooseDialog.this.getDialog();
            if (dialog != null && dialog.isShowing()) {
                this.$onEnd.invoke();
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.059y
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Object parent;
                ViewGroup.LayoutParams layoutParams;
                CoordinatorLayout.LayoutParams layoutParams2;
                BottomSheetBehavior bottomSheetBehavior;
                View view;
                double screenHeight = ScreenUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext()) * 0.6d;
                View view2 = this.a.getView();
                CoordinatorLayout.Behavior behavior = null;
                if (view2 != null) {
                    parent = view2.getParent();
                } else {
                    parent = null;
                }
                if ((parent instanceof View) && (view = (View) parent) != null) {
                    layoutParams = view.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                    layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
                    if (layoutParams2 != null) {
                        behavior = layoutParams2.getBehavior();
                    }
                } else {
                    layoutParams2 = null;
                }
                if ((behavior instanceof BottomSheetBehavior) && (bottomSheetBehavior = (BottomSheetBehavior) behavior) != null) {
                    bottomSheetBehavior.setPeekHeight((int) screenHeight);
                    bottomSheetBehavior.setHideable(true);
                }
                if (layoutParams2 != null) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).height = (int) screenHeight;
                }
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        return dialogOnCreateDialog;
    }

    private final void startSwitchSearchAnim(Function0<Unit> function0) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int[] iArr = new int[2];
        View normalContentView = getNormalContentView();
        if (normalContentView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(normalContentView, iArr);
        }
        int[] iArr2 = new int[2];
        View fakeSearchBar = getFakeSearchBar();
        if (fakeSearchBar != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(fakeSearchBar, iArr2);
        }
        int i = iArr[1] - iArr2[1];
        View view = getView();
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3_g_res_0x7f0ac41b);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        C043C.LIZ(new ArrayList(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, i);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass1(function0, null), 2, null);
    }

    private final void initViews(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        RoundedFrameLayout roundedFrameLayout;
        this.exitView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_close);
        this.statusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        this.bottomBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.djc);
        this.friendInviteList = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wnv);
        this.closeFriendsDesc = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc);
        getAdapter().o = new InterfaceC1512505pI() { // from class: X.116r
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                CloseFriendsManageViewModel closeFriendsViewModel = this.a.getCloseFriendsViewModel();
                if (closeFriendsViewModel != null) {
                    closeFriendsViewModel.Yk1();
                }
            }
        };
        getAdapter().b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823");
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        RecyclerView recyclerView = this.friendInviteList;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView2 = this.friendInviteList;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(getAdapter());
        }
        DmtTextView dmtTextView = this.closeFriendsDesc;
        if (dmtTextView != null) {
            dmtTextView.setText(BrandService.INSTANCE.getString(R.string.__res_0x7f113373));
        }
        ImageView imageView = this.exitView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 1551));
        }
        ImageView imageView2 = this.exitView;
        if (imageView2 != null) {
            ViewExtentionKt.LIZIZ(imageView2, !this.isUseSearchFunc);
        }
        if (this.isUseSearchFunc && (roundedFrameLayout = (RoundedFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3_g_res_0x7f0ac41b)) != null) {
            roundedFrameLayout.setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        initStatusView();
        C194899116w c194899116w = this.bottomItemData;
        ViewGroup.LayoutParams layoutParams = null;
        if (c194899116w != null) {
            TextView textView = this.bottomBtn;
            if (textView != null) {
                textView.setText((CharSequence) null);
            }
            TextView textView2 = this.bottomBtn;
            if (textView2 != null) {
                ViewExtensionFunctionsKt.onDebounceClick(500L, textView2, new ALambdaS511S0200000_38(this, c194899116w, 9));
            }
        }
        initSearch();
        View normalContentView = getNormalContentView();
        if (normalContentView != null) {
            layoutParams = normalContentView.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (this.isUseSearchFunc) {
                i = R.dimen.__res_0x7f0705f0;
            } else {
                i = R.dimen.__res_0x7f0705ef;
            }
            int dimension = (int) getResources().getDimension(i);
            marginLayoutParams.setMarginStart(dimension);
            marginLayoutParams.setMarginEnd(dimension);
        }
        View normalContentView2 = getNormalContentView();
        if (normalContentView2 != null) {
            normalContentView2.requestLayout();
        }
        IUserActiveViewModel mStatusViewModel = getMStatusViewModel();
        if (mStatusViewModel != null) {
            mStatusViewModel.QE(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews(view);
        initObserver();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        CloseFriendsManageViewModel closeFriendsViewModel = getCloseFriendsViewModel();
        if (closeFriendsViewModel != null) {
            closeFriendsViewModel.qp(10);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutId(), viewGroup, false);
    }

    private final void addMultiItemIfNeed(List<? extends Object> list, int i, boolean z) {
        List<Object> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            mutableList.add(0, next);
        }
        getAdapter().LLLLZIL(mutableList, new C19383910lm(i + arrayList.size()), !z);
    }

    public final void onCloseFriendsStatusChange(List<? extends Object> list, Throwable th, C113Q c113q) {
        int size;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        CfSearchView searchView;
        CloseFriendsInviteAdapter closeFriendsInviteAdapter;
        if (getAdapter().a == 1) {
            size = list.size() - 1;
        } else {
            size = UserPublishActiveness.INVALID_VALUE;
        }
        if (!c113q.LIZLLL || c113q.LIZ != null) {
            addMultiItemIfNeed(list, size, false);
        }
        if (this.isUseSearchFunc && isSearchingMode() && (searchView = getSearchView()) != null && (closeFriendsInviteAdapter = searchView.a) != null) {
            closeFriendsInviteAdapter.notifyDataSetChanged();
        }
        if (th != null || !c113q.LIZLLL) {
            return;
        }
        C194944118p c194944118p = new C194944118p();
        boolean z = c113q.LIZIZ;
        User user = c113q.LIZJ;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        C194944118p.LIZ(c194944118p, z, user, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, false, 48);
    }

    public final void onSuccess(boolean z, List<? extends Object> list, boolean z2) {
        int size;
        List<?> mutableList;
        User user;
        FriendList friendList;
        if (!NetworkUtils.isNetworkAvailable(requireContext()) && this.firstShowNetworkErrorToast) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11337c).show();
            this.firstShowNetworkErrorToast = false;
        }
        if (z2) {
            getAdapter().resetLoadMoreState();
            size = UserPublishActiveness.INVALID_VALUE;
        } else {
            getAdapter().LLLLLLLLLL();
            size = list.size() - 1;
        }
        if (z) {
            if (list.isEmpty()) {
                DmtStatusView dmtStatusView = this.statusView;
                if (dmtStatusView != null) {
                    dmtStatusView.showEmpty();
                }
                mobCloseFriendsEmpty();
                return;
            }
            mobCloseFriendsPopupShow();
            DmtStatusView dmtStatusView2 = this.statusView;
            if (dmtStatusView2 != null) {
                dmtStatusView2.reset();
            }
            addMultiItemIfNeed(list, size, true);
        } else {
            RecyclerView recyclerView = this.friendInviteList;
            if (recyclerView != null) {
                recyclerView.stopScroll();
            }
            addMultiItemIfNeed(list, size, true);
        }
        IUserActiveViewModel mStatusViewModel = getMStatusViewModel();
        if (mStatusViewModel != null) {
            Integer numValueOf = null;
            if (list != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (Object obj : list) {
                    if (!(obj instanceof FriendList) || (friendList = (FriendList) obj) == null || (user = friendList.getUser()) == null) {
                        user = new User();
                    }
                    arrayList.add(user);
                }
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            } else {
                mutableList = null;
            }
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetch active list size ");
            if (mutableList != null) {
                numValueOf = Integer.valueOf(mutableList.size());
            }
            sb.append(numValueOf);
            Logger.d(str, StringBuilderCache.release(sb));
            mStatusViewModel.l80(mutableList, UserActiveFetchScene.FRIEND_LIST, !z ? 1 : 0);
        }
    }
}
