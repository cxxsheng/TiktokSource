package com.ss.android.ugc.aweme.closefriends;

import X.AnonymousClass1173;
import X.C037Y;
import X.C03L3;
import X.C040G;
import X.C043C;
import X.C05AE;
import X.C0G0B;
import X.C0WUU;
import X.C103Y;
import X.C1044620dBJ;
import X.C1121080fAd;
import X.C113D;
import X.C113Q;
import X.C117J;
import X.C117R;
import X.C1301904wQ;
import X.C1373670lk2;
import X.C1919730zwm;
import X.C19362310iI;
import X.C19383910lm;
import X.C194901116y;
import X.C194902116z;
import X.C20224513y4;
import X.C2187408ar;
import X.C382230Ery;
import X.C382980EtB;
import X.C828230WUg;
import X.C8284035j;
import X.InterfaceC1402580mUf;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS125S0100000_38;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsFunctionDialog;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsManageViewModel;
import com.ss.android.ugc.aweme.closefriends.exp.CloseFriendsAddMinCountSettings;
import com.ss.android.ugc.aweme.closefriends.experiment.CloseFriendsSettings;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsInviteDialogConfig;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class CloseFriendsInviteDialog extends BottomSheetDialogFragment {
    public static boolean hasWidgetGuideShow;
    public DmtTextView closeFriendsDesc;
    public int dialogType;
    public Function0<Unit> dismissCallBack;
    public View emptyGuideView;
    public C117R enterPageOnBoardingUILogic;
    public ImageView exitView;
    public RecyclerView friendInviteList;
    public boolean hasMobCloseFriendsNoticeShow;
    public boolean hasShowToast;
    public boolean ignoreSubmitInDismiss;
    public boolean isNewJourneyGuideMode;
    public List<? extends Object> lastSortedList;
    public Function0<Unit> onPublishListener;
    public String publishBtnText;
    public DmtStatusView.Builder statusBuilder;
    public DmtStatusView statusView;
    public Function0<Unit> successCallback;
    public View widgetGuideView;
    public static final C194902116z Companion = new C194902116z();
    public static final String TAG = "CloseFriendsInviteDialog";
    public static final String INVITE_FRAGMENT_TAG = "CloseFriendsInviteDialog";
    public CloseFriendsInviteDialogConfig config = new CloseFriendsInviteDialogConfig("moment_popup", "close_friends_moment_popup");
    public final int maxWidgetGuideCount = 5;
    public boolean firstShowNetworkErrorToast = true;
    public boolean enableDismissCallback = true;
    public final Lazy fakeSearchBar$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 132));
    public final Lazy shareViewV2$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 138));
    public final Lazy btnGoNext$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 130));
    public final Lazy normalContentView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 135));
    public final Lazy allContentView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 129));
    public final Lazy searchView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 137));
    public final Lazy closeFriendsViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 131));
    public final Lazy mStatusViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 134));
    public final Lazy adapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 128));
    public String dialogEventType = "cf_invite_dialog";
    public final Lazy shouldShowWidgetGuide$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 139));

    public void dismissDialog() {
        dismiss();
    }

    /* renamed from: com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog$initSearch$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass2(Object obj) {
            super(0, obj, CloseFriendsInviteDialog.class, "quitSearch", "quitSearch()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((CloseFriendsInviteDialog) this.receiver).quitSearch();
        }
    }

    private final void initData() {
        refreshNextBtnState$default(this, null, 1, null);
    }

    public final boolean isNewMomentPanelEnabled() {
        if (this.dialogType != 0) {
            return true;
        }
        return false;
    }

    private final View getAllContentView() {
        return (View) this.allContentView$delegate.getValue();
    }

    private final IUserActiveViewModel getMStatusViewModel() {
        return (IUserActiveViewModel) this.mStatusViewModel$delegate.getValue();
    }

    private final CfShareEntranceView getShareViewV2() {
        return (CfShareEntranceView) this.shareViewV2$delegate.getValue();
    }

    private final boolean getShouldShowWidgetGuide() {
        return ((Boolean) this.shouldShowWidgetGuide$delegate.getValue()).booleanValue();
    }

    private final boolean isSearchingMode() {
        CfSearchView searchView = getSearchView();
        if (searchView == null || !ViewExtensionsKt.isVisibile(searchView)) {
            return false;
        }
        return true;
    }

    private final void setViewAccessbility() {
        ImageView imageView = this.exitView;
        if (imageView != null) {
            C05AE.LIZ(imageView, "关闭");
        }
    }

    public final CloseFriendsInviteAdapter getAdapter() {
        return (CloseFriendsInviteAdapter) this.adapter$delegate.getValue();
    }

    public final DuxButton getBtnGoNext() {
        return (DuxButton) this.btnGoNext$delegate.getValue();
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

    public final void mobCloseFriendsWidgetNoticeClick() {
        TrackerAttributionWrapper.LIZLLL("close_friends_widget_notice_click", "com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog", "com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog", "mobCloseFriendsWidgetNoticeClick", "()V", "0");
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        IUserActiveViewModel mStatusViewModel = getMStatusViewModel();
        if (mStatusViewModel != null) {
            mStatusViewModel.LLILZIL(false);
        }
    }

    private final int getLayoutId() {
        int i = this.dialogType;
        if (i == 4) {
            return R.layout.__res_0x7f0d12e7;
        }
        if (C828230WUg.LIZ() && i == 1) {
            return R.layout.__res_0x7f0d12e1;
        }
        return R.layout.__res_0x7f0d12e3;
    }

    private final void mobCloseFriendsWidgetNoticeShow() {
        this.hasMobCloseFriendsNoticeShow = true;
        TrackerAttributionWrapper.LIZLLL("close_friends_widget_notice_show", "com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog", "com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog", "mobCloseFriendsWidgetNoticeShow", "()V", "0");
    }

    public final boolean hasWidgetInstalled() {
        InterfaceC1402580mUf interfaceC1402580mUfLJJII = MomentService.INSTANCE.LJJII();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return interfaceC1402580mUfLJJII.LIZ(contextRequireContext);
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

    private final String getObdFrom() {
        if (!Intrinsics.areEqual(this.config.getMobEnterFrom(), "moment_memory_anchor_page") && !Intrinsics.areEqual(this.config.getMobEnterFrom(), "flash_mob_page_memory") && !Intrinsics.areEqual(this.config.getMobEnterFrom(), "friends_list")) {
            if (AnonymousClass1173.LIZIZ(this.config)) {
                return "camera_publish";
            }
            return "moment_onboard_reenter";
        }
        return this.config.getMobEnterFrom();
    }

    private final String getShareActionEnterMethod() {
        String str;
        int i = this.dialogType;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        str = "";
                    } else {
                        str = "privacy_status_settings";
                    }
                } else {
                    str = "close_friends_choose_popup";
                }
            } else {
                str = "close_friends_guide_popup";
            }
        } else {
            str = "close_friends_unlock_popup";
        }
        if (AnonymousClass1173.LIZIZ(this.config)) {
            if (!com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService.LIZIZ.LIZ()) {
                return "camera_publish_before_obd";
            }
            return "camera_publish_after_obd";
        }
        return str;
    }

    private final void initObserver() {
        MediatorLiveData<C113D> mediatorLiveData;
        CloseFriendsManageViewModel closeFriendsViewModel = getCloseFriendsViewModel();
        if (closeFriendsViewModel != null && (mediatorLiveData = closeFriendsViewModel.d) != null) {
            mediatorLiveData.observe(this, new C03L3(new ALambdaS922S0100000_38(this, 137)));
        }
        if (getCloseFriendsViewModel() != null) {
            CloseFriendsDataService.INSTANCE.LIZJ(C382230Ery.LIZ(new ALambdaS922S0100000_38((LifecycleOwner) this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)), new ALambdaS922S0100000_38(new ALambdaS869S0100000_38(this, 133), (Function0<Unit>) 146));
        }
    }

    private final void initSearch() {
        View fakeSearchBar = getFakeSearchBar();
        if (fakeSearchBar != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, fakeSearchBar, new ALambdaS922S0100000_38(this, 138));
        }
        CfSearchView searchView = getSearchView();
        if (searchView != null) {
            searchView.LIZIZ(this, getCloseFriendsViewModel(), this.dialogType, this.config);
        }
        CfSearchView searchView2 = getSearchView();
        if (searchView2 != null) {
            searchView2.setOnQuitSearch(new AnonymousClass2(this));
        }
    }

    private final void initShare() {
        CfShareEntranceView shareViewV2 = getShareViewV2();
        if (this.dialogType == 4) {
            if (shareViewV2 != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(shareViewV2, R.id.whf);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                }
            } else {
                return;
            }
        } else if (shareViewV2 == null) {
            return;
        }
        shareViewV2.setVisibility(8);
    }

    private final void mobCloseFriendsEmpty() {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "close_friends_moment");
        int i = this.dialogType;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        str = "";
                    } else {
                        str = "privacy_status_settings";
                    }
                } else {
                    str = "close_friends_choose_popup";
                }
            } else {
                str = "close_friends_guide_popup";
            }
        } else {
            str = "close_friends_unlock_popup";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_moment_add_friends_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog", "com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog", "mobCloseFriendsEmpty", "()V", "0");
    }

    private final void mobCloseFriendsGuidePopupShow() {
        String cameraPreviousPage;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (this.config.isClickTopIcon()) {
            cameraPreviousPage = "moment_page_add_friend";
        } else {
            cameraPreviousPage = this.config.getCameraPreviousPage();
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", cameraPreviousPage);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_guide_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog", "com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog", "mobCloseFriendsGuidePopupShow", "()V", "0");
    }

    private final void mobCloseFriendsManagePanelForTypePublishShow() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.config.getMobEnterFrom());
        eventMapBuilderNewBuilder.appendParam("previous_page", this.config.getCameraPreviousPage());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_choose_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog", "com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog", "mobCloseFriendsManagePanelForTypePublishShow", "()V", "0");
    }

    private final void mobUnlockPopupShow() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.config.getMobEnterFrom());
        eventMapBuilderNewBuilder.appendParam("is_obd", com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService.LIZIZ.LIZ() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("previous_page", getObdFrom());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_unlock_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog", "com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog", "mobUnlockPopupShow", "()V", "0");
    }

    private final boolean showHideWidgetGuide() {
        View view;
        if (!this.isNewJourneyGuideMode && getShouldShowWidgetGuide()) {
            if (!this.hasMobCloseFriendsNoticeShow || (view = this.widgetGuideView) == null || view.getVisibility() != 0) {
                mobCloseFriendsWidgetNoticeShow();
            }
            View view2 = this.widgetGuideView;
            if (view2 != null) {
                C1373670lk2.LJI(view2);
            }
            return true;
        }
        View view3 = this.widgetGuideView;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        try {
            super.dismissAllowingStateLoss();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.clo23", "dis", "java/lang/IllegalStateException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
        if (!this.ignoreSubmitInDismiss && this.dialogType == 1 && MomentService.INSTANCE.LJJJJI(this.config.getScene())) {
            doSubmitAction(true);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Window window;
        super.onStop();
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Dialog dialog = getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    window.setWindowAnimations(R.style.__res_0x7f120920);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.clo23", "osto", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    private final View generateErrorView() {
        DmtTextView dmtTextView = new DmtTextView(requireContext());
        dmtTextView.setTextSize(14.0f);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.TextReverse3));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "网络错误，点击重试");
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.116v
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

    private final void initStatusView() {
        DmtStatusView dmtStatusView;
        Context context = getContext();
        if (context != null) {
            this.emptyGuideView = new C040G(context);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            View view = this.emptyGuideView;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            }
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setEmptyView(this.emptyGuideView);
        builderCreateDefaultBuilder.setErrorView(generateErrorView());
        this.statusBuilder = builderCreateDefaultBuilder;
        DmtStatusView dmtStatusView2 = this.statusView;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
        }
        if (isNewMomentPanelEnabled() && (dmtStatusView = this.statusView) != null) {
            dmtStatusView.setBackgroundResource(R.drawable.__res_0x7f0820b7);
        }
    }

    private final void mobUnlockInvite() {
        String mobEnterFrom;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_obd", com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService.LIZIZ.LIZ() ? 1 : 0);
        CloseFriendsInviteDialogConfig closeFriendsInviteDialogConfig = this.config;
        if (closeFriendsInviteDialogConfig == null || (mobEnterFrom = closeFriendsInviteDialogConfig.getMobEnterFrom()) == null) {
            mobEnterFrom = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", mobEnterFrom);
        if (AnonymousClass1173.LIZIZ(this.config)) {
            eventMapBuilderNewBuilder.appendParam("previous_page", "camera_publish");
        } else {
            eventMapBuilderNewBuilder.appendParam("previous_page", getObdFrom());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_unlock_invite_icon", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog", "com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog", "mobUnlockInvite", "()V", "0");
    }

    private final void prepareData() {
        int i;
        CloseFriendsInviteDialogConfig closeFriendsInviteDialogConfig;
        Bundle arguments = getArguments();
        Serializable serializable = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("dialog_config");
        }
        if ((serializable instanceof CloseFriendsInviteDialogConfig) && (closeFriendsInviteDialogConfig = (CloseFriendsInviteDialogConfig) serializable) != null) {
            this.config = closeFriendsInviteDialogConfig;
        }
        this.isNewJourneyGuideMode = C117J.LIZ(this.config);
        this.dialogEventType = "cf_invite_dialog_once";
        if (Intrinsics.areEqual(this.config.getScene(), "scene_relation_panel_with_publication_ability")) {
            i = 4;
        } else if (this.isNewJourneyGuideMode && C8284035j.LIZ()) {
            i = 1;
        } else if (com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService.LIZIZ.getTwoWayCloseFriendEnable()) {
            i = 3;
        } else {
            i = 0;
        }
        this.dialogType = i;
    }

    public final void onSearchClick() {
        BottomSheetBehavior<View> bottomSheetBehavior;
        Object parent;
        ViewParent parent2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view;
        switchUserListNestedScrollEnable(false);
        if (!this.isNewJourneyGuideMode && (bottomSheetBehavior = getBottomSheetBehavior()) != null) {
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
        startSwitchSearchAnim(new ALambdaS869S0100000_38(this, 136));
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "close_friends_moment");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_friend", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog", "com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog", "onSearchClick", "()V", "0");
    }

    public final void quitSearch() {
        BottomSheetBehavior<View> bottomSheetBehavior;
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        ViewParent parent2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view;
        switchUserListNestedScrollEnable(true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (!this.isNewJourneyGuideMode && (bottomSheetBehavior = getBottomSheetBehavior()) != null) {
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
        C043C.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new View[]{getShareViewV2(), this.widgetGuideView}));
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
        prepareData();
        setStyle(1, R.style.__res_0x7f1207e4);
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog$startSwitchSearchAnim$1", f = "CloseFriendsInviteDialog.kt", i = {}, l = {827}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog$startSwitchSearchAnim$1, reason: invalid class name */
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
            return CloseFriendsInviteDialog.this.new AnonymousClass1(this.$onEnd, continuation);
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
            Dialog dialog = CloseFriendsInviteDialog.this.getDialog();
            if (dialog != null && dialog.isShowing()) {
                this.$onEnd.invoke();
            }
            return Unit.INSTANCE;
        }
    }

    private final void initTitle(TextView textView) {
        int i = this.dialogType;
        if (i != 1 && i != 2) {
            final ALambdaS563S0200000_38 aLambdaS563S0200000_38 = new ALambdaS563S0200000_38(this, textView, 10);
            FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0Jap
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    aLambdaS563S0200000_38.invoke();
                }
            });
            CloseFriendsDataService.INSTANCE.LIZJ(C382230Ery.LIZ(new ALambdaS922S0100000_38(this, 140)), new ALambdaS922S0100000_38(aLambdaS563S0200000_38, (Function0<Unit>) 139));
        }
    }

    private final void mobSubmit(int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", "add");
        eventMapBuilderNewBuilder.appendParam("enter_from", "close_friends_unlock_popup");
        eventMapBuilderNewBuilder.appendParam("select_num", i);
        eventMapBuilderNewBuilder.appendParam("previous_page", getObdFrom());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_choose", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog", "com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog", "mobSubmit", "(I)V", "0");
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        EventBusWrapper.post(new C1121080fAd(true, this.dialogEventType));
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(32);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.enableDismissCallback) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "CloseFriendsInviteDialog_onDismiss");
            transmitHandler.post(new Runnable() { // from class: X.117L
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Function0<Unit> function0 = this.a.dismissCallBack;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
        }
        IUserActiveViewModel mStatusViewModel = getMStatusViewModel();
        if (mStatusViewModel != null) {
            mStatusViewModel.Dz0();
        }
        this.enableDismissCallback = true;
        EventBusWrapper.post(new C1121080fAd(false, this.dialogEventType));
    }

    private final SpannableString functionGuideTitle(String str) {
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            String str3 = C1301904wQ.LIZ;
            str2 = C1301904wQ.LIZ;
        }
        SpannableString spannableString = new SpannableString(str2);
        if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "功能说明", false, 2, (Object) null)) {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str2, "功能说明", 0, false, 6, (Object) null);
            int i = iIndexOf$default + 4;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.04wS
                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Context context;
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    if (!NoDoubleClickUtils.isDoubleClick(this.a.getView()) && (context = this.a.getContext()) != null) {
                        CloseFriendsFunctionDialog.Companion.getClass();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CloseFriendsFunctionDialog(context));
                    }
                }
            }, iIndexOf$default, i, 33);
            Context context = getContext();
            if (context != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0601f2)), iIndexOf$default, i, 33);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new UnderlineSpan() { // from class: com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog.functionGuideTitle.3
                @Override // android.text.style.UnderlineSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setUnderlineText(false);
                }
            }, iIndexOf$default, i, 33);
        }
        return spannableString;
    }

    private final String getUidListString(Map<String, Boolean> map) {
        if (map == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Boolean> entry : map.entrySet()) {
            if (entry.getValue().booleanValue()) {
                sb.append(entry.getKey());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        if (sb.length() > 0 && StringsKt___StringsKt.last(sb) == ',') {
            sb.deleteCharAt(sb.length() - 1);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final void mobCloseFriendsPopupShow(boolean z) {
        String mobEnterFrom;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        CloseFriendsInviteDialogConfig closeFriendsInviteDialogConfig = this.config;
        if (closeFriendsInviteDialogConfig == null || (mobEnterFrom = closeFriendsInviteDialogConfig.getMobEnterFrom()) == null) {
            mobEnterFrom = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", mobEnterFrom);
        if (z) {
            if (this.config.getMomentPreviousPage() != null) {
                eventMapBuilderNewBuilder.appendParam("previous_page", this.config.getMomentPreviousPage());
            } else if (this.config.isClickTopIcon()) {
                eventMapBuilderNewBuilder.appendParam("previous_page", "moment_page_add_friend");
            } else if (this.config.isFromCamera()) {
                eventMapBuilderNewBuilder.appendParam("previous_page", "moment_camera_post_page");
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_choose_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog", "com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog", "mobCloseFriendsPopupShow", "(Z)V", "0");
    }

    private final void refreshNextBtnState(Integer num) {
        int iLIZ;
        boolean z;
        String strRelease;
        float f;
        if (this.isNewJourneyGuideMode && !C8284035j.LIZ()) {
            if (num != null) {
                iLIZ = num.intValue();
            } else {
                iLIZ = CloseFriendsDataService.INSTANCE.LIZ();
            }
            int iIntValue = ((Number) CloseFriendsAddMinCountSettings.LIZ.getValue()).intValue();
            if (iLIZ >= iIntValue) {
                z = true;
            } else {
                z = false;
            }
            DuxButton btnGoNext = getBtnGoNext();
            if (btnGoNext != null) {
                if (z) {
                    strRelease = "选好了";
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("至少添加");
                    sb.append(iIntValue);
                    sb.append("位密友");
                    strRelease = StringBuilderCache.release(sb);
                }
                btnGoNext.setText(strRelease);
                btnGoNext.setEnabled(z);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.34f;
                }
                btnGoNext.setAlpha(f);
            }
        }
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
        C043C.LIZ(CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new View[]{getShareViewV2(), this.widgetGuideView}), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, i);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass1(function0, null), 2, null);
    }

    public final String getForceBlockText(Integer num) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("至少");
        String strReplace$default = "添加";
        C382980EtB.LIZ.getClass();
        if (com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService.LIZIZ.LIZLLL()) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default("添加", "添加", "标记", false, 4, (Object) null);
        }
        sb.append(strReplace$default);
        sb.append(' ');
        sb.append(1);
        sb.append(" 个密友（%d/");
        sb.append(1);
        sb.append((char) 65289);
        String str = String.format(StringBuilderCache.release(sb), Arrays.copyOf(new Object[]{num}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String getPreviousPage(String str) {
        boolean z;
        String choosePreviousPage = this.config.getChoosePreviousPage();
        if (choosePreviousPage != null && choosePreviousPage.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            String choosePreviousPage2 = this.config.getChoosePreviousPage();
            if (choosePreviousPage2 == null) {
                return "";
            }
            return choosePreviousPage2;
        }
        if (this.dialogType == 4) {
            return this.config.getCameraPreviousPage();
        }
        if (this.config.getMomentPreviousPage() != null) {
            String momentPreviousPage = this.config.getMomentPreviousPage();
            if (momentPreviousPage == null) {
                return "";
            }
            return momentPreviousPage;
        }
        if (!TextUtils.equals(str, "privacy_setting") && !TextUtils.equals(str, "popup") && !TextUtils.equals(str, "online_status")) {
            return "";
        }
        return "online_status";
    }

    private final String getUidListString(List<String> list) {
        if (list == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (sb.length() > 0 && StringsKt___StringsKt.last(sb) == ',') {
            sb.deleteCharAt(sb.length() - 1);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final void doSubmitAction(boolean z) {
        String str;
        long jLongValue;
        String targetUidList;
        int size;
        Map<String, Boolean> map;
        this.ignoreSubmitInDismiss = true;
        if (Intrinsics.areEqual(this.config.getScene(), "new_journey_message_tab")) {
            str = "message";
        } else {
            str = "moment_camera_page";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_moment_onboarding_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog", "com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog", "doSubmitAction", "(Z)V", "0");
        if (C8284035j.LIZ()) {
            DuxButton btnGoNext = getBtnGoNext();
            if (btnGoNext != null) {
                btnGoNext.startLoading();
            }
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            RelationLog.i(TAG2, "start onboard");
            Lazy lazy = CloseFriendsOperation.LIZ;
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(curUserId);
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            Map<String, Boolean> map2 = null;
            List<String> list = null;
            if (z) {
                CloseFriendsManageViewModel closeFriendsViewModel = getCloseFriendsViewModel();
                if (closeFriendsViewModel != null) {
                    list = closeFriendsViewModel.f;
                }
                targetUidList = getUidListString(list);
            } else {
                CloseFriendsManageViewModel closeFriendsViewModel2 = getCloseFriendsViewModel();
                if (closeFriendsViewModel2 != null) {
                    map2 = closeFriendsViewModel2.e;
                }
                targetUidList = getUidListString(map2);
            }
            Intrinsics.checkNotNullParameter(targetUidList, "targetUidList");
            C0G0B.LIZ(((ICloseFriendsOperationApi) CloseFriendsOperation.LIZ.getValue()).changeCloseFriendsStatus(jLongValue, 2, 6, targetUidList)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS907S0100000_23(this, 301), 28), new AConsumerS125S0100000_38((Function1) new ALambdaS907S0100000_23(this, 302), 28));
            mobUnlockInvite();
            if (!z) {
                CloseFriendsManageViewModel closeFriendsViewModel3 = getCloseFriendsViewModel();
                if (closeFriendsViewModel3 != null && (map = closeFriendsViewModel3.e) != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                        if (((Boolean) entry.getValue()).booleanValue()) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    size = linkedHashMap.size();
                } else {
                    size = 0;
                }
                mobSubmit(size);
                return;
            }
            return;
        }
        dismiss();
    }

    private final void initViewsInPublicationScene(View view) {
        SpannableString spannableString;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1554));
        }
        ImageView imageView = this.exitView;
        if (imageView != null) {
            ViewExtensionsKt.LJIIIIZZ(imageView);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._350_res_0x7f0ac366);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        DmtTextView dmtTextView = this.closeFriendsDesc;
        if (dmtTextView != null) {
            ViewExtensionsKt.makeGone(dmtTextView);
        }
        View normalContentView = getNormalContentView();
        ViewGroup.LayoutParams layoutParams = null;
        if (normalContentView != null) {
            layoutParams = normalContentView.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMarginStart(UnitUtils.dp2px(12.0d));
            marginLayoutParams.setMarginEnd(UnitUtils.dp2px(12.0d));
        }
        DuxButton btnGoNext = getBtnGoNext();
        if (btnGoNext != null) {
            ViewExtensionsKt.makeGone(btnGoNext);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._21z_res_0x7f0abc73);
        if (textView != null) {
            String string = this.publishBtnText;
            if (string == null) {
                BrandService brandService = BrandService.INSTANCE;
                brandService.getClass();
                string = brandService.getString(R.string.__res_0x7f11337e, BrandService.LIZIZ);
            }
            if (this.dialogType == 4 && FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("   ");
                BrandService brandService2 = BrandService.INSTANCE;
                brandService2.getClass();
                sb.append(brandService2.getString("密友{social_brand}", BrandService.LIZIZ));
                spannableString = new SpannableString(StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("  ");
                sb2.append(string);
                spannableString = new SpannableString(StringBuilderCache.release(sb2));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C2187408ar(textView.getContext(), R.drawable.__res_0x7f081da0), 0, 1, 33);
            textView.setText(spannableString);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u6s);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            C1044620dBJ.LJJJLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, MomentService.INSTANCE.LJJJJLL().LIZ(44));
            ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            if (this.dialogType == 4 && FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL()) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackground(ContextCompat.getDrawable(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getContext(), R.drawable.__res_0x7f0848f5));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(this, 1555));
        }
    }

    private final List<Object> sortByCloseFriendType(List<Object> list) {
        List<Object[]> listListOf;
        Integer numValueOf;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof FriendList) {
                arrayList2.add(obj);
            }
        }
        int i = this.dialogType;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    this.lastSortedList = list;
                    return list;
                }
                listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[][]{new Integer[]{3}, new Integer[]{2}, new Integer[]{0}, new Integer[]{1}});
            } else {
                listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[][]{new Integer[]{2}, new Integer[]{0}, new Integer[]{3}, new Integer[]{1}});
            }
        } else if (MomentService.INSTANCE.LJJJJI(this.config.getScene())) {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[][]{new Integer[]{3}, new Integer[]{1}, new Integer[]{2}, new Integer[]{0}});
        } else {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[][]{new Integer[]{1, 3}, new Integer[]{2}, new Integer[]{0}});
        }
        for (Object[] objArr : listListOf) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                User user = ((FriendList) next).getUser();
                if (user != null) {
                    numValueOf = Integer.valueOf(user.getCloseFriendType());
                } else {
                    numValueOf = null;
                }
                if (ArraysKt___ArraysKt.contains((Integer[]) objArr, numValueOf)) {
                    arrayList3.add(next);
                }
            }
            arrayList.addAll(arrayList3);
        }
        this.lastSortedList = arrayList;
        return arrayList;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Dialog dialog;
        View viewFindViewById;
        String string;
        View viewFindViewById2;
        BottomSheetBehavior bottomSheetBehaviorFrom;
        int screenHeight;
        Number numberValueOf;
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        BottomSheetBehavior bottomSheetBehavior;
        View view;
        FragmentActivity activity;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C117R c194901116y;
        super.onActivityCreated(bundle);
        CoordinatorLayout.Behavior behavior = null;
        if (this.dialogType == 1) {
            final CloseFriendsInviteDialogConfig config = this.config;
            View view2 = getView();
            if (view2 != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.tv_title);
            } else {
                textView = null;
            }
            DmtTextView dmtTextView = this.closeFriendsDesc;
            DuxButton btnGoNext = getBtnGoNext();
            View view3 = getView();
            if (view3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._350_res_0x7f0ac366);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            View view4 = getView();
            if (view4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.m8e);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            final C0WUU c0wuu = new C0WUU(textView, dmtTextView, btnGoNext, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, getDialog());
            Intrinsics.checkNotNullParameter(config, "config");
            if (AnonymousClass1173.LIZ(config)) {
                c194901116y = new C117R(config, c0wuu) { // from class: X.1171
                    public final CloseFriendsInviteDialogConfig LIZ;
                    public final C0WUU LIZIZ;

                    @Override // X.C117R
                    public final void initView() {
                        C0WUT.LIZ(this.LIZIZ, AFLambdaS305S0000000_9.get$arr$(154));
                    }

                    @Override // X.C117R
                    public final void LIZ() {
                        if (MomentService.INSTANCE.LJJJJI(this.LIZ.getScene())) {
                            TextView textView2 = this.LIZIZ.LIZ;
                            if (textView2 != null) {
                                textView2.setText("添加朋友成为密友");
                            }
                            TextView textView3 = this.LIZIZ.LIZIZ;
                            if (textView3 != null) {
                                BrandService brandService = BrandService.INSTANCE;
                                brandService.getClass();
                                textView3.setText(brandService.getString("获得专属聊天气泡和火花；解锁密友{social_brand}}", BrandService.LIZIZ));
                            }
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(config, "config");
                        Intrinsics.checkNotNullParameter(c0wuu, "onboardingUI");
                        this.LIZ = config;
                        this.LIZIZ = c0wuu;
                    }
                };
            } else if (AnonymousClass1173.LIZIZ(config)) {
                c194901116y = new C194901116y(config, c0wuu);
            } else {
                c194901116y = null;
            }
            this.enterPageOnBoardingUILogic = c194901116y;
            if (c194901116y != null) {
                c194901116y.initView();
            }
            CfSearchView searchView = getSearchView();
            if (searchView != null) {
                searchView.setFromCameraPublish(AnonymousClass1173.LIZIZ(this.config));
            }
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            Window window = dialog2.getWindow();
            if (window != null) {
                window.setWindowAnimations(R.style.__res_0x7f12091f);
            }
            if (this.dialogType == 1 && AnonymousClass1173.LIZ(this.config)) {
                Window window2 = dialog2.getWindow();
                if (window2 != null) {
                    window2.setWindowAnimations(R.style.__res_0x7f1207e6);
                }
                if (!C828230WUg.LIZ() && (activity = getActivity()) != null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            activity.setTranslucent(false);
                        } else {
                            Method declaredMethod = Activity.class.getDeclaredMethod("convertFromTranslucent", new Class[0]);
                            declaredMethod.setAccessible(true);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, activity, new Object[0]);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.ExtensionsKt", "makeTranslucentClose", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
            if (getResources().getConfiguration().orientation == 2) {
                screenHeight = ScreenUtils.getScreenWidth(getActivity());
            } else {
                screenHeight = ScreenUtils.getScreenHeight(getActivity());
            }
            int navigationBarHeight = (screenHeight - ScreenUtils.getNavigationBarHeight(getActivity())) - ScreenUtils.getStatusBarHeight();
            if (this.isNewJourneyGuideMode) {
                numberValueOf = Integer.valueOf(navigationBarHeight);
            } else if (Intrinsics.areEqual(this.config.getScene(), "im_online_setting")) {
                numberValueOf = Integer.valueOf(UnitUtils.dp2px(547.0d));
            } else {
                numberValueOf = Float.valueOf(navigationBarHeight * 0.73f);
            }
            View view5 = getView();
            if (view5 != null) {
                parent = view5.getParent();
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
                bottomSheetBehavior.setPeekHeight(numberValueOf.intValue());
                bottomSheetBehavior.setHideable(true);
            }
            if (layoutParams2 != null) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = numberValueOf.intValue();
            }
        }
        int i = this.dialogType;
        if ((!C828230WUg.LIZ() || i != 1) && (dialog = getDialog()) != null && (viewFindViewById = dialog.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
            Context context = viewFindViewById.getContext();
            if (context == null || (string = context.getString(R.string.__res_0x7f113362)) == null) {
                string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f113362);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            viewFindViewById.setContentDescription(string);
            viewFindViewById.setImportantForAccessibility(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS16S0200000_2(viewFindViewById, this, 353));
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (viewFindViewById2 = dialog3.findViewById(R.id.ehu)) != null && (bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById2)) != null) {
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.1172
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View p0, int i2) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    if (i2 == 5) {
                        CloseFriendsInviteDialog closeFriendsInviteDialog = this.LIZ;
                        if (closeFriendsInviteDialog.dialogType == 4) {
                            closeFriendsInviteDialog.enableDismissCallback = false;
                        }
                        closeFriendsInviteDialog.dismiss();
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0222  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initViews(android.view.View r14) {
        /*
            Method dump skipped, instructions count: 913
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog.initViews(android.view.View):void");
    }

    private final List<Object> modifiedList(List<Object> list, Pair<String, Integer> pair) {
        List<? extends Object> list2;
        Object next;
        FriendList friendList;
        User user;
        FriendList friendList2;
        User user2;
        List<? extends Object> list3 = this.lastSortedList;
        if (list3 == null || list3.isEmpty() || (list2 = this.lastSortedList) == null) {
            return list;
        }
        Iterator<T> it = list2.iterator();
        while (true) {
            String uid = null;
            if (it.hasNext()) {
                next = it.next();
                if ((next instanceof FriendList) && (friendList2 = (FriendList) next) != null && (user2 = friendList2.getUser()) != null) {
                    uid = user2.getUid();
                }
                if (Intrinsics.areEqual(uid, pair.getFirst())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if ((next instanceof FriendList) && (friendList = (FriendList) next) != null && (user = friendList.getUser()) != null) {
            user.setCloseFriendType(pair.getSecond().intValue());
        }
        this.lastSortedList = list2;
        return CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews(view);
        Dialog dialog = getDialog();
        if (dialog != null) {
            int i = this.dialogType;
            if (C828230WUg.LIZ() && i == 1) {
                z = true;
            } else {
                z = false;
            }
            dialog.setCanceledOnTouchOutside(!z);
        }
        initObserver();
        initData();
        int i2 = this.dialogType;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        mobCloseFriendsPopupShow(false);
                    } else {
                        mobCloseFriendsManagePanelForTypePublishShow();
                    }
                } else {
                    mobCloseFriendsPopupShow(true);
                }
            } else {
                mobCloseFriendsGuidePopupShow();
            }
        } else {
            mobUnlockPopupShow();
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

    public final void onSuccess(boolean z, List<? extends Object> list, boolean z2) {
        int size;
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
                switchUserListNestedScrollEnable(false);
                View allContentView = getAllContentView();
                if (allContentView != null) {
                    allContentView.setVisibility(8);
                }
                DmtStatusView dmtStatusView = this.statusView;
                if (dmtStatusView != null && !dmtStatusView.isShowingEmpty()) {
                    mobCloseFriendsEmpty();
                }
                DmtStatusView dmtStatusView2 = this.statusView;
                if (dmtStatusView2 != null) {
                    dmtStatusView2.showEmpty();
                }
                DmtTextView dmtTextView = this.closeFriendsDesc;
                if (dmtTextView != null) {
                    ViewExtensionsKt.makeGone(dmtTextView);
                    return;
                }
                return;
            }
            switchUserListNestedScrollEnable(true);
            if (showHideWidgetGuide() && !hasWidgetGuideShow) {
                hasWidgetGuideShow = true;
                Lazy lazy = CloseFriendsRelationKeva.LIZ;
                ((Keva) lazy.getValue()).storeInt(CloseFriendsRelationKeva.LIZ("key_widget_guide_count"), ((Keva) lazy.getValue()).getInt(CloseFriendsRelationKeva.LIZ("key_widget_guide_count"), 0) + 1);
            }
            View allContentView2 = getAllContentView();
            if (allContentView2 != null) {
                allContentView2.setVisibility(0);
            }
            DmtStatusView dmtStatusView3 = this.statusView;
            if (dmtStatusView3 != null) {
                dmtStatusView3.reset();
            }
        } else {
            RecyclerView recyclerView = this.friendInviteList;
            if (recyclerView != null) {
                recyclerView.stopScroll();
            }
        }
        addMultiItemIfNeed(list, z, size, true, null);
        IUserActiveViewModel mStatusViewModel = getMStatusViewModel();
        if (mStatusViewModel != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (Object obj : list) {
                if (!(obj instanceof FriendList) || (friendList = (FriendList) obj) == null || (user = friendList.getUser()) == null) {
                    user = new User();
                }
                arrayList.add(user);
            }
            mStatusViewModel.l80(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList), UserActiveFetchScene.FRIEND_LIST, !z ? 1 : 0);
        }
    }

    public final void onCloseFriendsStatusChange(List<? extends Object> list, Throwable th, C113Q c113q) {
        int size;
        boolean z;
        int iIntValue;
        Context context;
        String string;
        CfSearchView searchView;
        CloseFriendsInviteAdapter closeFriendsInviteAdapter;
        Integer numValueOf;
        if (getAdapter().a == 1) {
            size = list.size() - 1;
        } else {
            size = UserPublishActiveness.INVALID_VALUE;
        }
        if (!this.isNewJourneyGuideMode && !isSearchingMode() && !C8284035j.LIZ() && C037Y.LIZ()) {
            z = false;
        } else {
            z = true;
        }
        if (!Intrinsics.areEqual(this.config.getScene(), "scene_permission_panel") && !z && c113q.LIZIZ && !hasWidgetInstalled() && ((Keva) CloseFriendsRelationKeva.LIZ.getValue()).getInt(CloseFriendsRelationKeva.LIZ("key_widget_guide_count"), 0) < CloseFriendsSettings.LIZ().getWidgetCloseFriendsListGuideLimit()) {
            View view = this.widgetGuideView;
            if (view != null) {
                numValueOf = Integer.valueOf(view.getVisibility());
            } else {
                numValueOf = null;
            }
            View view2 = this.widgetGuideView;
            if (view2 != null) {
                C1373670lk2.LJI(view2);
            }
            if (!this.hasMobCloseFriendsNoticeShow || numValueOf == null || numValueOf.intValue() != 0) {
                mobCloseFriendsWidgetNoticeShow();
            }
        }
        if (!c113q.LIZLLL || c113q.LIZ != null) {
            String uid = c113q.LIZJ.getUid();
            if (uid == null) {
                uid = "";
            }
            Integer num = c113q.LJI;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            addMultiItemIfNeed(list, false, size, false, new Pair<>(uid, Integer.valueOf(iIntValue)));
        }
        if (isSearchingMode() && (searchView = getSearchView()) != null && (closeFriendsInviteAdapter = searchView.a) != null) {
            closeFriendsInviteAdapter.notifyDataSetChanged();
        }
        if (th == null && c113q.LIZLLL && (context = getContext()) != null) {
            if (c113q.LIZIZ) {
                String string2 = context.getString(R.string.__res_0x7f113384);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                StringBuilder sb = StringBuilderCache.get();
                String str = String.format(string2, Arrays.copyOf(new Object[]{UserNameUtils.LIZIZ(c113q.LIZJ, "")}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sb.append(str);
                sb.append(" 为密友");
                string = StringBuilderCache.release(sb);
            } else {
                string = context.getString(R.string.__res_0x7f113383);
                Intrinsics.checkNotNull(string);
            }
            DmtToast.makeNeutralToast(context, string).show();
        }
    }

    public static /* synthetic */ void doSubmitAction$default(CloseFriendsInviteDialog closeFriendsInviteDialog, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        closeFriendsInviteDialog.doSubmitAction(z);
    }

    public static /* synthetic */ void refreshNextBtnState$default(CloseFriendsInviteDialog closeFriendsInviteDialog, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        closeFriendsInviteDialog.refreshNextBtnState(num);
    }

    private final void addMultiItemIfNeed(List<? extends Object> list, boolean z, int i, boolean z2, Pair<String, Integer> pair) {
        int i2;
        String uid;
        FriendList friendList;
        User user;
        CloseFriendsManageViewModel closeFriendsViewModel;
        Map<String, Boolean> map;
        Dialog dialog;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewTreeObserver viewTreeObserver;
        MutableLiveData<Integer> mutableLiveData;
        int size;
        Map<String, Boolean> map2;
        FriendList friendList2;
        User user2;
        String uid2;
        CloseFriendsManageViewModel closeFriendsViewModel2;
        List<String> list2;
        Map<String, Boolean> map3;
        boolean z3;
        CloseFriendsManageViewModel closeFriendsViewModel3;
        List<String> list3;
        Map<String, Boolean> map4;
        FriendList friendList3;
        User user3;
        List<Object> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            i2 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            next.getClass();
            mutableList.add(0, next);
        }
        int size2 = i + arrayList.size();
        if (!C19362310iI.LIZIZ.LJIIIIZZ()) {
            if (pair == null) {
                mutableList = sortByCloseFriendType(mutableList);
            } else {
                mutableList = modifiedList(mutableList, pair);
            }
        }
        if (isNewMomentPanelEnabled()) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : mutableList) {
                if (!(obj instanceof FriendList) || (friendList3 = (FriendList) obj) == null || (user3 = friendList3.getUser()) == null || (!user3.isBlock)) {
                    arrayList2.add(obj);
                }
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        }
        getAdapter().LLLLZIL(mutableList, new C19383910lm(size2), !z2);
        CloseFriendsManageViewModel closeFriendsViewModel4 = getCloseFriendsViewModel();
        if (closeFriendsViewModel4 != null && (map4 = closeFriendsViewModel4.e) != null) {
            ((LinkedHashMap) map4).clear();
        }
        CloseFriendsManageViewModel closeFriendsViewModel5 = getCloseFriendsViewModel();
        if (closeFriendsViewModel5 != null && (list3 = closeFriendsViewModel5.f) != null) {
            ((ArrayList) list3).clear();
        }
        CloseFriendsManageViewModel closeFriendsViewModel6 = getCloseFriendsViewModel();
        if (closeFriendsViewModel6 != null) {
            closeFriendsViewModel6.g = false;
        }
        int i3 = 0;
        for (Object obj2 : mutableList) {
            if ((obj2 instanceof FriendList) && (friendList2 = (FriendList) obj2) != null && (user2 = friendList2.getUser()) != null && (uid2 = user2.getUid()) != null) {
                if (C1919730zwm.LIZIZ(user2)) {
                    i3++;
                }
                if (i3 == 100 && (closeFriendsViewModel3 = getCloseFriendsViewModel()) != null) {
                    closeFriendsViewModel3.g = true;
                }
                CloseFriendsManageViewModel closeFriendsViewModel7 = getCloseFriendsViewModel();
                if (closeFriendsViewModel7 != null && (map3 = closeFriendsViewModel7.e) != null) {
                    if (C1919730zwm.LIZIZ(user2) && i3 <= 99) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    map3.put(uid2, Boolean.valueOf(z3));
                }
                if (user2.getCloseFriendType() == 3 && (closeFriendsViewModel2 = getCloseFriendsViewModel()) != null && (list2 = closeFriendsViewModel2.f) != null) {
                    C20224513y4.LIZ(uid2, list2);
                }
            }
        }
        CloseFriendsManageViewModel closeFriendsViewModel8 = getCloseFriendsViewModel();
        if (closeFriendsViewModel8 != null && (mutableLiveData = closeFriendsViewModel8.h) != null) {
            CloseFriendsManageViewModel closeFriendsViewModel9 = getCloseFriendsViewModel();
            if (closeFriendsViewModel9 != null && (map2 = closeFriendsViewModel9.e) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : ((LinkedHashMap) map2).entrySet()) {
                    if (((Boolean) entry.getValue()).booleanValue()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                size = linkedHashMap.size();
            } else {
                size = 0;
            }
            mutableLiveData.setValue(Integer.valueOf(size));
        }
        if (this.dialogType == 1 && (closeFriendsViewModel = getCloseFriendsViewModel()) != null && (map = closeFriendsViewModel.e) != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : ((LinkedHashMap) map).entrySet()) {
                if (((Boolean) entry2.getValue()).booleanValue()) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            if (linkedHashMap2.size() > 0 && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewTreeObserver = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver, new ViewTreeObserver.OnDrawListener() { // from class: X.1170
                    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Object, java.lang.String] */
                    @Override // android.view.ViewTreeObserver.OnDrawListener
                    public final void onDraw() {
                        CloseFriendsInviteDialog closeFriendsInviteDialog;
                        int i4;
                        Dialog dialog2;
                        Window window2;
                        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
                        Window window3;
                        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3;
                        CloseFriendsInviteDialog closeFriendsInviteDialog2 = this.a;
                        if (!closeFriendsInviteDialog2.hasShowToast) {
                            Dialog dialog3 = closeFriendsInviteDialog2.getDialog();
                            if (dialog3 != null && (window3 = dialog3.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3)) != null && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3.getMeasuredWidth() == 0) {
                                return;
                            }
                            this.a.hasShowToast = true;
                            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            CloseFriendsManageViewModel closeFriendsViewModel10 = this.a.getCloseFriendsViewModel();
                            if (closeFriendsViewModel10 != null && closeFriendsViewModel10.g) {
                                closeFriendsInviteDialog = this.a;
                                i4 = R.string.__res_0x7f1133d2;
                            } else {
                                closeFriendsInviteDialog = this.a;
                                i4 = R.string.__res_0x7f1133d4;
                            }
                            ?? string = closeFriendsInviteDialog.getString(i4);
                            Intrinsics.checkNotNull(string);
                            objectRef.element = string;
                            final Context context = this.a.getContext();
                            if (context == null || (dialog2 = this.a.getDialog()) == null || (window2 = dialog2.getWindow()) == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) == null) {
                                return;
                            }
                            TimonTransmit.android_view_View_postDelayed(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, new Runnable() { // from class: X.05Ft
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    DuxToast.showText(context, objectRef.element);
                                }
                            }, 300L);
                        }
                    }
                });
            }
        }
        String highLightUid = this.config.getHighLightUid();
        if (highLightUid != null && highLightUid.length() != 0 && z2) {
            for (Object obj3 : mutableList) {
                if ((obj3 instanceof FriendList) && (friendList = (FriendList) obj3) != null && (user = friendList.getUser()) != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                if (Intrinsics.areEqual(uid, this.config.getHighLightUid())) {
                    if (i2 >= 0 && i2 < getAdapter().getItemCount()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("scrollToPosition, index=");
                        sb.append(i2);
                        C103Y.LIZ(StringBuilderCache.release(sb));
                        RecyclerView recyclerView = this.friendInviteList;
                        if (recyclerView != null) {
                            recyclerView.scrollToPosition(i2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                i2++;
            }
        }
    }
}
