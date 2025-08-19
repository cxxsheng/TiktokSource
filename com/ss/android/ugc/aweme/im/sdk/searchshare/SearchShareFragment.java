package com.ss.android.ugc.aweme.im.sdk.searchshare;

import X.AbstractC1842950xww;
import X.C08NT;
import X.C0BMO;
import X.C0K4F;
import X.C0MR5;
import X.C0XDY;
import X.C0XKR;
import X.C1301080jqx;
import X.C1309904xi;
import X.C1353460lDR;
import X.C1363380lTR;
import X.C1373505Ja;
import X.C1435805cv;
import X.C1672430tVu;
import X.C1672440tVv;
import X.C1707880uR5;
import X.C1718820uij;
import X.C1734510v82;
import X.C1736950vBy;
import X.C1738000vDf;
import X.C1740710vI2;
import X.C1748690vUu;
import X.C1748700vUv;
import X.C1754140vdh;
import X.C1754270vdu;
import X.C1835430xko;
import X.C1838770xqC;
import X.C1839320xr5;
import X.C1839400xrD;
import X.C1839840xrv;
import X.C1841050xts;
import X.C1841940xvJ;
import X.C1843040xx5;
import X.C1843070xx8;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C1DEC;
import X.C396430FZm;
import X.C396570Fa0;
import X.C398270Fck;
import X.C559630LqQ;
import X.C579310Mh4;
import X.InterfaceC1512505pI;
import X.InterfaceC1751310vZ8;
import X.InterfaceC1840010xsC;
import X.InterfaceC1842370xw0;
import X.InterfaceC1843220xxN;
import X.InterfaceC398250Fci;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS40S0200000_28;
import Y.ACListenerS48S0200000_36;
import Y.ACListenerS6S0110000_2;
import Y.ACallableS129S0200000_36;
import Y.ADListenerS718S0100000_36;
import Y.AObjectS165S0100000_28;
import Y.AObjectS173S0100000_36;
import Y.ASListenerS10S0200000_34;
import Y.AUListenerS212S0100000_28;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.model.pad.IMPadComponent;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.infra.utils.LayoutParamsExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.emoji.utils.TouchAnimationUtils;
import com.ss.android.ugc.aweme.im.picker.monitor.ContactSelectPanelMonitor;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.sdk.group.PreloadGroupListManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment;
import com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter;
import com.ss.android.ugc.aweme.im.sdk.searchshare.huolongguo.HuolongguoChatSearchShareListAdapter;
import com.ss.android.ugc.aweme.im.sdk.searchshare.view.SearchShareHeadView;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogAnchorConfig;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public class SearchShareFragment extends BottomSheetDialogFragment implements InterfaceC398250Fci, IMPadComponent, InterfaceC1512505pI, SceneInterface {
    public static final C1672430tVu Companion = new C1672430tVu();
    public static final int DP_4;
    public static final int DP_46;
    public static final int DP_56;
    public static final int SEARCH_HEIGHT;
    public static final int virtualBarHeight;
    public int INIT_HEIGHT;
    public ViewGroup bottomSheetContentView;
    public final List<Triple<IMContact, Integer, Integer>> choiceOperationList;
    public Function2<? super Integer, ? super Integer, Boolean> clickCallback;
    public BottomSheetDialog dialog;
    public boolean enableFragmentHeightConstants;
    public boolean enableLargeMode;
    public boolean enableMsgListHeadViewLarge;
    public final C0BMO factory;
    public final FpsTracer fpsTracer;
    public Object handle;
    public boolean isContactSelectShortViewHolder;
    public final Lazy lostFrameMobHelper$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(676));
    public final Lazy mAdapter$delegate;
    public boolean mAnimRunning;
    public BottomSheetBehavior<View> mBottomSheetBehavior;
    public Callback<RelationPanelData> mCallBack;
    public boolean mCanDoAnim;
    public int mCurrentType;
    public EnterRelationParams mEnterRelationParams;
    public View mHeaderView;
    public int mHeight;
    public LinkedHashSet<IMContact> mInitSelectedMember;
    public BaseContent mInitShareContent;
    public SharePackage mInitSharePackage;
    public boolean mIsFinishActivity;
    public boolean mIsOnTop;
    public C398270Fck mItemDecoration;
    public final Lazy mMemberListViewModel$delegate;
    public String mNoticeStr;
    public boolean mPreloadedContacts;
    public IImShareCallback mShareCallback;
    public List<? extends SharePackage> mSharePackageList;
    public IUserActiveViewModel mUserActiveStatusViewModel;
    public DmtTextView noticeView;
    public final C396570Fa0 selectMemberAdapterManager;
    public ITipParams tipsParams;
    public Handler uiHandler;

    @JvmStatic
    public static final void preloadView(Activity activity) {
        Companion.getClass();
        C1672430tVu.LIZ(activity);
    }

    public void addRecUserListIfLoadDone(List<? extends IMContact> list) {
    }

    public int getLayoutResId() {
        return R.layout.__res_0x7f0d182f;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public float getPadAdaptContentPaddingTop() {
        return 6.0f;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public int getPadAdaptMaxHeight(float f, float f2) {
        return -1;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public PadBubbleDialogAnchorConfig getPadBubbleAnchorConfig() {
        return null;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public SearchShareFragment getPointer() {
        return this;
    }

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/searchshare/SearchShareFragment";
    }

    public String getSceneSimpleName() {
        return "SearchShareFragment";
    }

    public void handleDataBeforeViewModelClear() {
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public boolean isNeedTopBar() {
        return true;
    }

    public final ViewGroup getBottomSheetContentView() {
        return this.bottomSheetContentView;
    }

    @Override // X.InterfaceC398250Fci
    public C0BMO getFactory() {
        return this.factory;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public Object getHandle() {
        return this.handle;
    }

    public final int getINIT_HEIGHT() {
        return this.INIT_HEIGHT;
    }

    public final boolean getMAnimRunning() {
        return this.mAnimRunning;
    }

    public final Callback<RelationPanelData> getMCallBack() {
        return this.mCallBack;
    }

    public final int getMCurrentType() {
        return this.mCurrentType;
    }

    public final EnterRelationParams getMEnterRelationParams() {
        return this.mEnterRelationParams;
    }

    public final View getMHeaderView() {
        return this.mHeaderView;
    }

    public final int getMHeight() {
        return this.mHeight;
    }

    public final BaseContent getMInitShareContent() {
        return this.mInitShareContent;
    }

    public final SharePackage getMInitSharePackage() {
        return this.mInitSharePackage;
    }

    public boolean getMIsFinishActivity() {
        return this.mIsFinishActivity;
    }

    public final boolean getMPreloadedContacts() {
        return this.mPreloadedContacts;
    }

    public final DmtTextView getNoticeView() {
        return this.noticeView;
    }

    public int getSearchHeight() {
        return SEARCH_HEIGHT;
    }

    public C396570Fa0 getSelectMemberAdapterManager() {
        return this.selectMemberAdapterManager;
    }

    public IMPadComponent.Type type() {
        return IMPadComponent.Type.IPadTopBarDialogAdapter;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public /* bridge */ /* synthetic */ Object getPointer() {
        getPointer();
        return this;
    }

    public final C1738000vDf getLostFrameMobHelper() {
        return (C1738000vDf) this.lostFrameMobHelper$delegate.getValue();
    }

    public AbstractC1842950xww<IMContact> getMAdapter() {
        return (AbstractC1842950xww) this.mAdapter$delegate.getValue();
    }

    public final SearchShareListViewModel getMMemberListViewModel() {
        return (SearchShareListViewModel) this.mMemberListViewModel$delegate.getValue();
    }

    public final RecyclerView getMemberListView() {
        ViewGroup viewGroup = this.bottomSheetContentView;
        if (viewGroup != null) {
            return (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qpe);
        }
        return null;
    }

    public final TextView getMoreBtn() {
        ViewGroup viewGroup = this.bottomSheetContentView;
        if (viewGroup != null) {
            return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.rje);
        }
        return null;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public C1DEC getPadAdaptDialogConfig() {
        return new C1DEC(R.color.BGPrimary, null, true, 990);
    }

    public final SearchShareHeadView getSearchHeadListView() {
        ViewGroup viewGroup = this.bottomSheetContentView;
        if (viewGroup != null) {
            return (SearchShareHeadView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.w98);
        }
        return null;
    }

    public final DmtStatusView getStatusView() {
        ViewGroup viewGroup = this.bottomSheetContentView;
        if (viewGroup != null) {
            return (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.uje);
        }
        return null;
    }

    public boolean handleBackPressed() {
        SearchShareHeadView searchHeadListView = getSearchHeadListView();
        if (searchHeadListView != null) {
            searchHeadListView.LIZ();
            return false;
        }
        return false;
    }

    public boolean hasWechatEntry() {
        EnterRelationParams enterRelationParams = this.mEnterRelationParams;
        if (enterRelationParams == null || !enterRelationParams.q) {
            return false;
        }
        return true;
    }

    public final void hideRequestLoading() {
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            statusView.reset();
            statusView.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        handleOnPause();
        this.mIsOnTop = false;
    }

    public void onSearchViewClickGetFocus() {
        String str = C1848800y6N.LIZ;
        C1866710yZG.LJFF("im_share_list_enter_search", C1866710yZG.LIZLLL().builder());
    }

    public final void setBottomSheetCallback() {
        BottomSheetBehavior<View> bottomSheetBehavior = getBottomSheetBehavior();
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0xxD
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View p0, int i) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    SearchShareFragment searchShareFragment = this.LIZ;
                    boolean z = true;
                    if (i == 1) {
                        z = false;
                    }
                    searchShareFragment.mCanDoAnim = z;
                    if (i == 5) {
                        searchShareFragment.dismissAllowingStateLoss();
                    }
                    this.LIZ.onDialogShow();
                }
            });
        }
    }

    private final boolean handleOnResume() {
        InterfaceC1840010xsC interfaceC1840010xsC;
        EnterRelationParams enterRelationParams = this.mEnterRelationParams;
        if (enterRelationParams != null && (interfaceC1840010xsC = enterRelationParams.H1) != null) {
            interfaceC1840010xsC.onDialogShow();
        }
        if (getMMemberListViewModel().ml1()) {
            return true;
        }
        return false;
    }

    private final void initFpsMonitor() {
        C1738000vDf lostFrameMobHelper = getLostFrameMobHelper();
        FpsTracer fpsTracer = this.fpsTracer;
        RecyclerView memberListView = getMemberListView();
        lostFrameMobHelper.getClass();
        Intrinsics.checkNotNullParameter(fpsTracer, "fpsTracer");
        if (memberListView != null) {
            memberListView.addOnScrollListener(new ASListenerS10S0200000_34(fpsTracer, lostFrameMobHelper, 0));
        }
    }

    private final void initFragmentSize() {
        initExperimentParams();
        if (this.enableFragmentHeightConstants) {
            int i = C1843070xx8.LIZ;
            int screenHeight = (int) (C1843070xx8.LJII * UIUtils.getScreenHeight(getContext()));
            this.INIT_HEIGHT = screenHeight;
            this.mHeight = screenHeight;
        }
    }

    public void executePadAdaptOperation() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup = this.bottomSheetContentView;
        if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.kmg)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    public final ViewGroup getDecorView() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        BottomSheetDialog bottomSheetDialog = this.dialog;
        if (bottomSheetDialog != null && (window = bottomSheetDialog.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        if (!(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.mIsOnTop = true;
        this.mCanDoAnim = true;
        if (handleOnResume()) {
            return;
        }
        getMMemberListViewModel().refresh();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        EnterRelationParams enterRelationParams = this.mEnterRelationParams;
        if (enterRelationParams != null && enterRelationParams.f10891J) {
            setPeekHeight(this.mHeight);
            setBottomSheetCallback();
        }
        initSearchView();
    }

    public final void showRequestLoading() {
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(statusView.getContext());
            builderCreateDefaultBuilder.useDefaultLoadingView();
            statusView.setBuilder(builderCreateDefaultBuilder);
            statusView.reset();
            statusView.showLoading();
            statusView.setVisibility(0);
        }
    }

    private final BottomSheetBehavior<View> getBottomSheetBehavior() {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        Object behavior;
        CoordinatorLayout.LayoutParams layoutParams2;
        View view;
        BottomSheetBehavior<View> bottomSheetBehavior = this.mBottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            return bottomSheetBehavior;
        }
        View view2 = getView();
        BottomSheetBehavior<View> bottomSheetBehavior2 = null;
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
        if (behavior instanceof BottomSheetBehavior) {
            bottomSheetBehavior2 = (BottomSheetBehavior) behavior;
        }
        this.mBottomSheetBehavior = bottomSheetBehavior2;
        return bottomSheetBehavior2;
    }

    private final void handleOnPause() {
        InterfaceC1840010xsC interfaceC1840010xsC;
        EnterRelationParams enterRelationParams = this.mEnterRelationParams;
        if (enterRelationParams != null && (interfaceC1840010xsC = enterRelationParams.H1) != null) {
            interfaceC1840010xsC.onDialogDismiss();
        }
        RecyclerView memberListView = getMemberListView();
        if (memberListView != null) {
            memberListView.setPadding(memberListView.getPaddingLeft(), memberListView.getPaddingTop(), memberListView.getPaddingRight(), 0);
        }
    }

    private final boolean shouldFilterFollowOneOrNot() {
        String string;
        SharePackage sharePackage;
        Bundle extras;
        EnterRelationParams enterRelationParams = this.mEnterRelationParams;
        if (enterRelationParams != null && (sharePackage = enterRelationParams.b) != null && (extras = sharePackage.getExtras()) != null) {
            string = extras.getString("aweType");
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "2610")) {
            return true;
        }
        return false;
    }

    private final boolean shouldFilterGroupChat() {
        String string;
        boolean z;
        SharePackage sharePackage;
        Bundle extras;
        EnterRelationParams enterRelationParams = this.mEnterRelationParams;
        if (enterRelationParams != null && (sharePackage = enterRelationParams.b) != null && (extras = sharePackage.getExtras()) != null) {
            string = extras.getString("im_extra");
        } else {
            string = null;
        }
        ShareWebContent.ImExtra imExtra = (ShareWebContent.ImExtra) C0K4F.LIZIZ(ShareWebContent.ImExtra.class, string);
        if (imExtra != null) {
            z = imExtra.forbidGroupChat;
        } else {
            z = false;
        }
        EnterRelationParams enterRelationParams2 = this.mEnterRelationParams;
        if ((enterRelationParams2 == null || !enterRelationParams2.p) && !z) {
            return false;
        }
        return true;
    }

    private final void showNotice() {
        String str = this.mNoticeStr;
        if (str != null && str.length() > 0) {
            DmtTextView dmtTextView = this.noticeView;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            DmtTextView dmtTextView2 = this.noticeView;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(this.mNoticeStr);
                return;
            }
            return;
        }
        DmtTextView dmtTextView3 = this.noticeView;
        if (dmtTextView3 == null) {
            return;
        }
        dmtTextView3.setVisibility(8);
    }

    public View createEmptyView() {
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.title(R.string.__res_0x7f113fee);
        builder.desc(R.string.__res_0x7f113fed);
        builder.button(ButtonStyle.SOLID, R.string.__res_0x7f113fd7, new ACListenerS40S0100000_2(this, 2899));
        dmtDefaultView.setStatus(builder.build());
        return dmtDefaultView;
    }

    public boolean hasGroupEntry() {
        String string;
        Bundle extras;
        SharePackage sharePackage = this.mInitSharePackage;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            string = extras.getString("disableCreateGroup", "0");
        } else {
            string = null;
        }
        if (!Intrinsics.areEqual(string, ProfileManager.VERSION) && !shouldFilterGroupChat()) {
            return true;
        }
        return false;
    }

    public final void onDialogShow() {
        Object parent;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2;
        View view3 = getView();
        Object parent2 = null;
        if (view3 != null) {
            parent = view3.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            parent2 = view2.getParent();
        }
        if ((parent2 instanceof View) && (view = (View) parent2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9__res_0x7f0a9185)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setImportantForAccessibility(1);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClickable(true);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setFocusable(true);
            C1435805cv.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "关闭");
        }
    }

    public void setIvSearchLayout() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        SearchShareHeadView searchHeadListView = getSearchHeadListView();
        ViewGroup.LayoutParams layoutParams = null;
        if (searchHeadListView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchHeadListView, R.id.ka__res_0x7f0a4648)) != null) {
            layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            int i = DP_4;
            marginLayoutParams.setMarginStart(i);
            marginLayoutParams.setMarginEnd(i);
            marginLayoutParams.leftMargin = i;
            marginLayoutParams.rightMargin = i;
        }
    }

    static {
        int screenHeight;
        int iLIZLLL = C0XKR.LIZLLL(C1740710vI2.LIZJ());
        virtualBarHeight = iLIZLLL;
        if (PlatformAbility.LIZIZ.getPad().LJI()) {
            screenHeight = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 654.0f);
        } else {
            screenHeight = (int) (ScreenUtils.getScreenHeight(C1740710vI2.LIZJ()) - iLIZLLL);
        }
        SEARCH_HEIGHT = screenHeight;
        DP_4 = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 4.0f);
        DP_46 = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 46.0f);
        DP_56 = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 56.0f);
    }

    private final void initDyliteSocialGoldTitle() {
        Bundle extras;
        FrameLayout frameLayout;
        ViewStub viewStub;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1842370xw0 gold = platformAbility.getGold();
        SharePackage sharePackage = this.mInitSharePackage;
        View viewInflate = null;
        if (sharePackage != null) {
            extras = sharePackage.getExtras();
        } else {
            extras = null;
        }
        if (gold.showDyliteSocialGold(extras)) {
            try {
                ViewGroup viewGroup = this.bottomSheetContentView;
                if (viewGroup != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gqc)) != null) {
                    viewInflate = viewStub.inflate();
                }
                if ((viewInflate instanceof FrameLayout) && (frameLayout = (FrameLayout) viewInflate) != null) {
                    InterfaceC1842370xw0 gold2 = platformAbility.getGold();
                    FragmentActivity fragmentActivityRequireActivity = requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    frameLayout.addView(gold2.LIZJ(fragmentActivityRequireActivity));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.sea7.sea32", "indylsoc1goltit", "java/lang/Throwable", ProfileManager.VERSION);
                C559630LqQ.LJI(th, false, false, 14);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initDyliteSocialGoldTitle :");
                sb.append(th);
                IMLog.i("SearchShareFragment", StringBuilderCache.release(sb));
            }
        }
    }

    private final void initEvent() {
        String string;
        Bundle extras;
        SharePackage sharePackage = this.mInitSharePackage;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            string = extras.getString("im_extra");
        } else {
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            try {
                Intrinsics.checkNotNull(string);
                JSONObject jSONObjectOptJSONObject = new JSONObject(string).optJSONObject("track_data");
                if (jSONObjectOptJSONObject != null) {
                    C1866710yZG.LJI("message_panel_show", jSONObjectOptJSONObject);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sea7.sea32", "ine", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
        }
    }

    private final void initExperimentParams() {
        ShowType showType;
        boolean z;
        boolean z2;
        boolean z3;
        ListParams listParams;
        if (!C1839400xrD.LIZ()) {
            return;
        }
        EnterRelationParams enterRelationParams = this.mEnterRelationParams;
        if (enterRelationParams != null && (listParams = enterRelationParams.a) != null) {
            showType = listParams.LJIIJJI;
        } else {
            showType = null;
        }
        boolean z4 = false;
        if (showType == ShowType.SHORT_NEW) {
            z = true;
        } else {
            z = false;
        }
        this.isContactSelectShortViewHolder = z;
        int i = C1839400xrD.LIZ;
        if ((i & 4) != 0 && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.enableFragmentHeightConstants = z2;
        if (C1839400xrD.LIZIZ() && this.isContactSelectShortViewHolder) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.enableLargeMode = z3;
        if ((i & 2) != 0 && this.isContactSelectShortViewHolder) {
            z4 = true;
        }
        this.enableMsgListHeadViewLarge = z4;
    }

    private final void initSearchView() {
        final FrameLayout frameLayout;
        SearchShareHeadView searchHeadListView = getSearchHeadListView();
        if (searchHeadListView != null) {
            searchHeadListView.setSoftInputMode(16);
        }
        setIvSearchLayout();
        ViewGroup viewGroup = this.bottomSheetContentView;
        if (viewGroup != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.c1r);
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0200000_28(this, frameLayout, 11));
            }
        } else {
            frameLayout = null;
        }
        C1435805cv.LIZJ(frameLayout, C1740710vI2.LIZJ().getString(R.string.__res_0x7f113bee));
        KeyboardUtils.LIZ(this, getView(), new C0XDY() { // from class: X.0kAx
            public boolean LIZ;

            @Override // X.C0XDY
            public final void onHide() {
                if (!this.LIZ) {
                    return;
                }
                this.LIZ = false;
            }

            @Override // X.C0XDY
            public final void onShow() {
                Float fValueOf;
                if (!this.LIZ && this.LIZIZ.mIsOnTop) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS212S0100000_28(frameLayout, 16));
                    valueAnimatorOfFloat.setDuration(300L);
                    FrameLayout frameLayout2 = frameLayout;
                    if (frameLayout2 != null) {
                        fValueOf = Float.valueOf(frameLayout2.getAlpha());
                    } else {
                        fValueOf = null;
                    }
                    if (Intrinsics.areEqual(fValueOf, 0.0f)) {
                        valueAnimatorOfFloat.start();
                    }
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.LIZIZ.getINIT_HEIGHT(), this.LIZIZ.getSearchHeight());
                    valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
                    valueAnimatorOfInt.addUpdateListener(new AUListenerS212S0100000_28(this.LIZIZ, 17));
                    valueAnimatorOfInt.setDuration(300L);
                    SearchShareFragment searchShareFragment = this.LIZIZ;
                    if (searchShareFragment.mCanDoAnim && searchShareFragment.getMHeight() != this.LIZIZ.getSearchHeight()) {
                        valueAnimatorOfInt.start();
                    }
                    this.LIZ = true;
                }
            }
        });
    }

    private final void resetSoftInput() {
        Activity activity;
        Window window;
        Activity activity2;
        Window window2;
        if (C1754270vdu.LIZIZ().LJJZZIII(getContext())) {
            Context context = getContext();
            if ((context instanceof Activity) && (activity2 = (Activity) context) != null && (window2 = activity2.getWindow()) != null) {
                window2.setSoftInputMode(48);
                return;
            }
            return;
        }
        if (!(getContext() instanceof Activity)) {
            return;
        }
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        FragmentActivity activity3 = getActivity();
        c1736950vByLIZJ.getClass();
        if (!C1736950vBy.LJI(activity3, false, true)) {
            return;
        }
        Context context2 = getContext();
        if (!(context2 instanceof Activity) || (activity = (Activity) context2) == null || (window = activity.getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(48);
    }

    public void changeSearchHeadContentHeight() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (getMMemberListViewModel().B) {
            ViewGroup viewGroup = this.bottomSheetContentView;
            if (viewGroup != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.w97);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            IMViewExtKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, DuxUnitExtensionKt.LJIIIIZZ(36));
            SearchShareHeadView searchHeadListView = getSearchHeadListView();
            if (searchHeadListView != null) {
                searchHeadListView.d.setHint(R.string.__res_0x7f113c6e);
                searchHeadListView.d.setTextSize(15.0f);
                IMViewExtKt.LJIIJ(DuxUnitExtensionKt.LJIIIIZZ(24), DuxUnitExtensionKt.LJIIIIZZ(24), searchHeadListView.c);
            }
        }
    }

    @Override // X.InterfaceC1512505pI
    public void loadMore() {
        if (getMMemberListViewModel().tl1()) {
            if (C1843040xx5.LIZ <= 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCreateTime=");
                sb.append(C1843040xx5.LIZ);
                IMLog.i(StringBuilderCache.release(sb));
            } else {
                C1843040xx5.LJ = System.currentTimeMillis();
            }
            SearchShareListViewModel mMemberListViewModel = getMMemberListViewModel();
            mMemberListViewModel.getClass();
            IMLog.i("loadMore");
            mMemberListViewModel.rl1().LJI();
            getMAdapter().showLoadMoreLoading();
        }
    }

    public void showEmptyView() {
        if (getMMemberListViewModel().ml1()) {
            DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
            builder.title(R.string.__res_0x7f114903);
            builder.desc(R.string.__res_0x7f1148fc);
            dmtDefaultView.setStatus(builder.build());
            DmtStatusView statusView = getStatusView();
            if (statusView != null) {
                DmtStatusView.Builder builder2 = new DmtStatusView.Builder(getContext());
                builder2.setEmptyView(dmtDefaultView);
                statusView.setBuilder(builder2);
            }
        } else {
            DmtStatusView statusView2 = getStatusView();
            if (statusView2 != null) {
                DmtStatusView.Builder builder3 = new DmtStatusView.Builder(getContext());
                builder3.setEmptyView(createEmptyView());
                statusView2.setBuilder(builder3);
            }
        }
        DmtStatusView statusView3 = getStatusView();
        if (statusView3 != null) {
            statusView3.reset();
        }
        DmtStatusView statusView4 = getStatusView();
        if (statusView4 != null) {
            statusView4.showEmpty();
        }
        DmtStatusView statusView5 = getStatusView();
        if (statusView5 != null) {
            statusView5.setVisibility(0);
        }
    }

    public SearchShareFragment() {
        FpsTracer fpsTracer = new FpsTracer("contact_select_panel");
        fpsTracer.setDropFrameCallback(new FpsTracer.IDropFrameCallback() { // from class: X.0xwK
            @Override // com.bytedance.apm.trace.fps.FpsTracer.IDropFrameCallback
            public final void LIZ(JSONObject jSONObject) throws JSONException {
                Integer numValueOf;
                jSONObject.put("new_panel", "0");
                C1738000vDf lostFrameMobHelper = this.LIZ.getLostFrameMobHelper();
                Intrinsics.checkNotNull(jSONObject);
                EnterRelationParams mEnterRelationParams = this.LIZ.getMEnterRelationParams();
                if (mEnterRelationParams != null) {
                    numValueOf = Integer.valueOf(mEnterRelationParams.d);
                } else {
                    numValueOf = null;
                }
                C1738000vDf.LIZ(lostFrameMobHelper, jSONObject, String.valueOf(numValueOf), false, 24);
            }
        });
        fpsTracer.setIFPSCallBack(new FpsTracer.IFPSCallBack() { // from class: X.0xwL
            @Override // com.bytedance.apm.trace.fps.FpsTracer.IFPSCallBack
            public final void fpsCallBack(double d) {
                this.LIZ.getLostFrameMobHelper().LIZJ = d;
            }
        });
        this.fpsTracer = fpsTracer;
        this.INIT_HEIGHT = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 568.0f);
        this.selectMemberAdapterManager = new C396570Fa0();
        this.choiceOperationList = new ArrayList();
        this.mAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 736));
        this.factory = new C0BMO();
        this.mMemberListViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 737));
        this.mCurrentType = 24;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchShareFragment_<init>_uiHandler");
        this.uiHandler = transmitHandler;
        this.mHeight = this.INIT_HEIGHT;
        this.mCanDoAnim = true;
        this.mIsFinishActivity = true;
    }

    public View createHeaderView() {
        CharSequence text;
        View view = this.mHeaderView;
        if (view != null) {
            Intrinsics.checkNotNull(view);
            return view;
        }
        View viewLIZ = C1353460lDR.LIZ(getActivity(), R.layout.__res_0x7f0d1a1e, new ALambdaS859S0100000_28(this, 359));
        this.noticeView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.sdh);
        if (hasGroupEntry()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.j_e);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            C1707880uR5.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.j_f);
            DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.j_h);
            FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.j_e);
            C1835430xko c1835430xko = C1838770xqC.LIZ;
            ((ArrayList) C1838770xqC.LIZLLL()).isEmpty();
            Intrinsics.checkNotNull(imageView);
            Intrinsics.checkNotNull(dmtTextView);
            Intrinsics.checkNotNull(frameLayout);
            resizeView(imageView, dmtTextView, frameLayout);
            dmtTextView.setText(getString(R.string.__res_0x7f1149d1));
            imageView.setImageResource(R.drawable.im_ic_search_shareg_group);
            C1435805cv.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, dmtTextView.getText().toString());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS48S0200000_36(this, viewLIZ, 23));
        }
        if (hasWechatEntry()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id._5ak_res_0x7f0acb11);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                C1707880uR5.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id._5al_res_0x7f0acb12);
            DmtTextView dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id._5an_res_0x7f0acb14);
            if (dmtTextView2 != null) {
                dmtTextView2.setText(getString(R.string.__res_0x7f114a5e));
            }
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.im_ic_search_wechat_share);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, getWechatEntryClickListener(true));
            }
            if (dmtTextView2 != null) {
                text = dmtTextView2.getText();
            } else {
                text = null;
            }
            C1435805cv.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, String.valueOf(text));
        }
        return viewLIZ;
    }

    public void forceLight() {
        SearchShareHeadView searchHeadListView = getSearchHeadListView();
        if (searchHeadListView != null) {
            searchHeadListView.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(searchHeadListView.getResources(), R.color.TextReverse));
            searchHeadListView.d.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(searchHeadListView.getResources(), R.color.TextReverse3));
            searchHeadListView.c.setImageResource(R.drawable.im_ic_im_chat_search_light);
            searchHeadListView.e.setImageResource(R.drawable.im_ic_clear_keyword_light);
        }
        View view = getView();
        if (view != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pl3);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(ThemeHelperKt.getLightDrawable(context, R.drawable.im_bg_search_share));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kmg);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                Context context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(ThemeHelperKt.getLightDrawable(context2, R.drawable.im_bg_textquaternary2_radius_2));
            }
            SearchShareHeadView searchHeadListView2 = getSearchHeadListView();
            if (searchHeadListView2 != null) {
                Context context3 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                searchHeadListView2.setBackground(ThemeHelperKt.getLightDrawable(context3, R.drawable.im_bg_radius_4_bg_input4));
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c2r)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.TextReverse2));
        }
    }

    public void initParams() {
        SharePackage sharePackage;
        Bundle extras;
        EnterRelationParams enterRelationParams = this.mEnterRelationParams;
        if (enterRelationParams != null) {
            this.mCurrentType = enterRelationParams.d;
            SharePackage sharePackage2 = enterRelationParams.b;
            this.mInitSharePackage = sharePackage2;
            if (sharePackage2 != null && (extras = sharePackage2.getExtras()) != null) {
                extras.remove("ignore_pipe_line_video_success_report");
            }
            List<? extends SharePackage> list = enterRelationParams.h;
            this.mSharePackageList = list;
            this.mInitSelectedMember = enterRelationParams.x;
            BaseContent baseContentLIZ = null;
            if (this.mInitSharePackage == null && C1748690vUu.LIZIZ(list)) {
                List<? extends SharePackage> list2 = this.mSharePackageList;
                if (list2 != null) {
                    sharePackage = (SharePackage) CollectionsKt___CollectionsKt.getOrNull(list2, 0);
                } else {
                    sharePackage = null;
                }
                this.mInitSharePackage = sharePackage;
            }
            SharePackage sharePackage3 = this.mInitSharePackage;
            if (sharePackage3 != null) {
                if (!Intrinsics.areEqual(sharePackage3.getExtras().getString("expect_mob_event_name"), "share_live")) {
                    ImTask.callInBackground("DismissShareEvent_initParams", new ACallableS129S0200000_36(sharePackage3, this, 11));
                }
                this.mNoticeStr = sharePackage3.getExtras().getString("im_share_notice_text");
            }
            SharePackage sharePackage4 = this.mInitSharePackage;
            if (sharePackage4 != null) {
                baseContentLIZ = C1841940xvJ.LIZ(sharePackage4);
            }
            this.mInitShareContent = baseContentLIZ;
            BaseContent.wrapForward(baseContentLIZ, enterRelationParams.H);
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.finish();
    }

    public void initViewModel() {
        String str;
        if (this.mUserActiveStatusViewModel == null) {
            Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
            ImUserActiveServiceImpl imUserActiveServiceImplLIZ = C396430FZm.LIZ();
            FragmentActivity activity = getActivity();
            UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.SHARE_PULL;
            imUserActiveServiceImplLIZ.getClass();
            this.mUserActiveStatusViewModel = ImUserActiveServiceImpl.LJIILIIL(activity, userActiveFetchScene, true, true);
        }
        LinkedHashSet<IMContact> linkedHashSet = this.mInitSelectedMember;
        if (linkedHashSet != null) {
            SearchShareListViewModel mMemberListViewModel = getMMemberListViewModel();
            List<IMContact> contactList = CollectionsKt___CollectionsKt.toList(linkedHashSet);
            mMemberListViewModel.getClass();
            Intrinsics.checkNotNullParameter(contactList, "contactList");
            mMemberListViewModel.i.postValue(contactList);
        }
        getMMemberListViewModel().f3813m.observe(this, new C1309904xi(new ALambdaS920S0100000_36(this, 411)));
        getMMemberListViewModel().g.observe(this, new AObjectS173S0100000_36(this, 61));
        getMMemberListViewModel().q.observe(this, new C1309904xi(new ALambdaS920S0100000_36(this, 412)));
        getMMemberListViewModel().p.observe(this, new C1309904xi(new ALambdaS892S0100000_8(this, 292)));
        getMMemberListViewModel().j.observe(this, new AObjectS165S0100000_28(this, 84));
        getMMemberListViewModel().h.observe(this, new AObjectS173S0100000_36(this, 62));
        getMMemberListViewModel().i.observe(this, new C1309904xi(new ALambdaS920S0100000_36(this, 413)));
        getMMemberListViewModel().nl1(0);
        if (getMMemberListViewModel().n == 24 || getMMemberListViewModel().n == 50 || getMMemberListViewModel().n == 47) {
            PreloadGroupListManager.LIZ("SearchShareFragment", true);
        }
        SearchShareListViewModel mMemberListViewModel2 = getMMemberListViewModel();
        EnterRelationParams enterRelationParams = this.mEnterRelationParams;
        if (enterRelationParams == null || (str = enterRelationParams.F) == null) {
            str = "";
        }
        mMemberListViewModel2.K = str;
    }

    public void initViews() {
        SearchShareListAdapter searchShareListAdapter;
        SearchShareListAdapter searchShareListAdapter2;
        if (!getMMemberListViewModel().B) {
            addHeaderView(createHeaderView());
        }
        boolean z = false;
        showHeadViewIf(0);
        SearchShareHeadView searchHeadListView = getSearchHeadListView();
        if (searchHeadListView != null) {
            searchHeadListView.setListViewModel(getMMemberListViewModel());
        }
        changeSearchHeadContentHeight();
        RecyclerView memberListView = getMemberListView();
        if (memberListView != null) {
            memberListView.setLayoutManager(new LinearLayoutManager(memberListView.getContext()));
            memberListView.setAdapter(getMAdapter());
            final Context context = memberListView.getContext();
            memberListView.addOnScrollListener(new C1363380lTR(context) { // from class: X.0xxC
                @Override // X.C1363380lTR, androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                    SearchShareHeadView searchHeadListView2;
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrollStateChanged(recyclerView, i);
                    if (i == 1 && (searchHeadListView2 = this.b.getSearchHeadListView()) != null) {
                        searchHeadListView2.LIZ();
                    }
                }
            });
            memberListView.addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: X.0Fcn
                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public void onRequestDisallowInterceptTouchEvent(boolean z2) {
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public final boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
                    C398270Fck c398270Fck = this.a.mItemDecoration;
                    if (c398270Fck == null || !c398270Fck.f1560t) {
                        return false;
                    }
                    if (motionEvent.getY() < UIUtils.dip2Px(recyclerView.getContext(), 32.0f)) {
                        return true;
                    }
                    return false;
                }
            });
        }
        C1854550yFe.LJJLIIIIJ(getMMemberListViewModel().n);
        getMAdapter().registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0xx7
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                final EditText editText;
                super.onChanged();
                SearchShareHeadView searchHeadListView2 = this.LIZ.getSearchHeadListView();
                if (searchHeadListView2 != null && (editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchHeadListView2, R.id.w8m)) != null) {
                    final boolean zIsFocused = editText.isFocused();
                    SearchShareHeadView searchHeadListView3 = this.LIZ.getSearchHeadListView();
                    if (searchHeadListView3 != null) {
                        TimonTransmit.android_view_View_postDelayed(searchHeadListView3, new Runnable() { // from class: X.0xxJ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (zIsFocused) {
                                    editText.requestFocus();
                                }
                            }
                        }, 100L);
                    }
                }
            }
        });
        EnterRelationParams enterRelationParams = this.mEnterRelationParams;
        if (enterRelationParams != null && enterRelationParams.d == 51) {
            z = true;
        }
        if (z) {
            AbstractC1842950xww<IMContact> mAdapter = getMAdapter();
            if ((mAdapter instanceof HuolongguoChatSearchShareListAdapter) && (searchShareListAdapter2 = (SearchShareListAdapter) mAdapter) != null) {
                searchShareListAdapter2.D = new C08NT() { // from class: X.0xxA
                    @Override // X.C08NT
                    public final void LIZ(boolean z2) {
                        EnterRelationParams mEnterRelationParams = this.LIZ.getMEnterRelationParams();
                        if (mEnterRelationParams != null && mEnterRelationParams.f10891J) {
                            this.LIZ.dismiss();
                            return;
                        }
                        this.LIZ.setMIsFinishActivity(z2);
                        BottomSheetDialog bottomSheetDialog = this.LIZ.dialog;
                        if (bottomSheetDialog == null) {
                            return;
                        }
                        bottomSheetDialog.dismiss();
                    }
                };
            }
        } else {
            AbstractC1842950xww<IMContact> mAdapter2 = getMAdapter();
            if ((mAdapter2 instanceof SearchShareListAdapter) && (searchShareListAdapter = (SearchShareListAdapter) mAdapter2) != null) {
                searchShareListAdapter.f10854J = this.choiceOperationList;
                searchShareListAdapter.D = new C08NT() { // from class: X.0xxB
                    @Override // X.C08NT
                    public final void LIZ(boolean z2) {
                        EnterRelationParams mEnterRelationParams = this.LIZ.getMEnterRelationParams();
                        if (mEnterRelationParams != null && mEnterRelationParams.f10891J) {
                            this.LIZ.dismiss();
                            return;
                        }
                        this.LIZ.setMIsFinishActivity(z2);
                        BottomSheetDialog bottomSheetDialog = this.LIZ.dialog;
                        if (bottomSheetDialog == null) {
                            return;
                        }
                        bottomSheetDialog.dismiss();
                    }
                };
                searchShareListAdapter.E = this.mShareCallback;
                searchShareListAdapter.I = this.tipsParams;
                searchShareListAdapter.F = this.clickCallback;
                searchShareListAdapter.H = this.mCallBack;
            }
        }
        showNotice();
        if (getMMemberListViewModel().B) {
            TextView moreBtn = getMoreBtn();
            if (moreBtn != null) {
                C1707880uR5.LJFF(moreBtn);
            }
            TouchAnimationUtils.alphaAnimation(getMoreBtn());
            TextView moreBtn2 = getMoreBtn();
            if (moreBtn2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(moreBtn2, new ACListenerS16S0200000_2(moreBtn2, this, OpenOptimizeTakePhotoMaxW.OPTION_W));
            }
            updateMoreBtn(getMoreBtn());
        }
        if (getMMemberListViewModel().E && PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            forceLight();
        }
        initDyliteSocialGoldTitle();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        InterfaceC1840010xsC interfaceC1840010xsC;
        SharePackage sharePackageSl1;
        IImShareCallback iImShareCallback;
        Bundle extras;
        SharePackage sharePackageSl12;
        Bundle extras2;
        InterfaceC1843220xxN interfaceC1843220xxN;
        int i;
        long j;
        int i2;
        super.onDestroy();
        if (C1843040xx5.LIZ > 0 && C1843040xx5.LIZIZ > 0 && C1843040xx5.LIZJ > 0 && C1843040xx5.LIZLLL > 0) {
            long j2 = C1843040xx5.LJFF;
            if (j2 > 0 && (i2 = C1843040xx5.LJI) > 0) {
                j = j2 / i2;
            } else {
                j = 0;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIJJLI(C1843040xx5.LIZJ - C1843040xx5.LIZIZ, "load_data_cost");
            c1849320y7D.LJIJJLI(j, "load_more_data_average_cost");
            c1849320y7D.LJIJJLI(C1843040xx5.LIZLLL - C1843040xx5.LIZ, "cost_total");
            C1866710yZG.LJFF("search_share_page_perf", c1849320y7D.builder());
            C1843040xx5.LIZ = 0L;
            C1843040xx5.LIZIZ = 0L;
            C1843040xx5.LIZJ = 0L;
            C1843040xx5.LIZLLL = 0L;
            C1843040xx5.LJ = 0L;
            C1843040xx5.LJFF = 0L;
            C1843040xx5.LJI = 0;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreateTime=");
            sb.append(C1843040xx5.LIZ);
            sb.append(", firstPageDataLoadStartTime=");
            sb.append(C1843040xx5.LIZIZ);
            sb.append(", firstPageDataLoadEndTime=");
            sb.append(C1843040xx5.LIZJ);
            sb.append(", firstPageDataOnScreenTime=");
            sb.append(C1843040xx5.LIZLLL);
            IMLog.i(StringBuilderCache.release(sb));
        }
        resetSoftInput();
        EventBusWrapper.unregister(this);
        Callback<RelationPanelData> callback = this.mCallBack;
        if (callback != null) {
            RelationPanelData relationPanelData = new RelationPanelData();
            if (getMMemberListViewModel().kl1().isEmpty()) {
                i = 3;
            } else {
                i = 1;
            }
            relationPanelData.setShareStatus(i);
            if (relationPanelData.getShareStatus() == 1) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (IMContact iMContact : getMMemberListViewModel().kl1()) {
                    if (iMContact instanceof IMConversation) {
                        String conversationId = ((IMConversation) iMContact).getConversationId();
                        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                        arrayList.add(conversationId);
                    } else if (iMContact instanceof IMUser) {
                        String secUid = iMContact.getSecUid();
                        if (secUid == null) {
                            secUid = "";
                        }
                        arrayList2.add(secUid);
                    }
                }
                relationPanelData.getExtra().putStringArray("group_ids", (String[]) arrayList.toArray(new String[0]));
                relationPanelData.getExtra().putStringArray("sec_ids", (String[]) arrayList2.toArray(new String[0]));
                relationPanelData.getExtra().putSerializable("selected_contact", CollectionsKt___CollectionsKt.toHashSet(getMMemberListViewModel().kl1()));
            }
            callback.run(relationPanelData);
        }
        EnterRelationParams enterRelationParams = this.mEnterRelationParams;
        if (enterRelationParams != null) {
            interfaceC1840010xsC = enterRelationParams.H1;
        } else {
            interfaceC1840010xsC = null;
        }
        if ((interfaceC1840010xsC instanceof InterfaceC1843220xxN) && (interfaceC1843220xxN = (InterfaceC1843220xxN) interfaceC1840010xsC) != null) {
            if (getMMemberListViewModel().i.getValue() == null) {
                CollectionsKt__CollectionsKt.emptyList();
            }
            interfaceC1843220xxN.LIZLLL();
        }
        handleDataBeforeViewModelClear();
        C1373505Ja.LIZ.clear();
        getMMemberListViewModel().onCleared();
        QmiHandler.removeCallbacksAndMessages2(this.uiHandler, null);
        if (getMMemberListViewModel().n == 24 || getMMemberListViewModel().n == 50 || getMMemberListViewModel().n == 47) {
            PreloadGroupListManager.LIZ("SearchShareFragment", false);
        }
        EventBusWrapper.post(new C1839840xrv());
        SharePackage sharePackageSl13 = getMMemberListViewModel().sl1();
        if (sharePackageSl13 != null && (extras = sharePackageSl13.getExtras()) != null && !extras.getBoolean("key_disable_friend_list_push_guide_on_close") && (sharePackageSl12 = getMMemberListViewModel().sl1()) != null && (extras2 = sharePackageSl12.getExtras()) != null && extras2.getBoolean("key_enable_share_panel_push_guide")) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            platformAbility.getLive().showDefaultNotificationSettingDialog(getActivity(), platformAbility.getAwemePush().LJIIL());
        }
        if (getMMemberListViewModel().G && (sharePackageSl1 = getMMemberListViewModel().sl1()) != null && (iImShareCallback = getMMemberListViewModel().I) != null) {
            iImShareCallback.onShareCancel(sharePackageSl1);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C1734510v82.LIZ(activity).a.setValue(Boolean.FALSE);
        }
        IUserActiveViewModel iUserActiveViewModel = this.mUserActiveStatusViewModel;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.Dz0();
        }
        EventBusWrapper.post(new C1718820uij(null));
        EventBusWrapper.post(new C1841050xts());
        PlatformAbility.LIZIZ.getPad().LJIILL(this);
    }

    public final void setBottomSheetContentView(ViewGroup viewGroup) {
        this.bottomSheetContentView = viewGroup;
    }

    public final void setClickCallback(Function2<? super Integer, ? super Integer, Boolean> function2) {
        this.clickCallback = function2;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public void setHandle(Object obj) {
        this.handle = obj;
    }

    public final void setINIT_HEIGHT(int i) {
        this.INIT_HEIGHT = i;
    }

    public final void setMCallBack(Callback<RelationPanelData> callback) {
        this.mCallBack = callback;
    }

    public final void setMCurrentType(int i) {
        this.mCurrentType = i;
    }

    public final void setMEnterRelationParams(EnterRelationParams enterRelationParams) {
        this.mEnterRelationParams = enterRelationParams;
    }

    public final void setMHeaderView(View view) {
        this.mHeaderView = view;
    }

    public final void setMHeight(int i) {
        this.mHeight = i;
    }

    public final void setMInitShareContent(BaseContent baseContent) {
        this.mInitShareContent = baseContent;
    }

    public final void setMInitSharePackage(SharePackage sharePackage) {
        this.mInitSharePackage = sharePackage;
    }

    public void setMIsFinishActivity(boolean z) {
        this.mIsFinishActivity = z;
    }

    public final void setMPreloadedContacts(boolean z) {
        this.mPreloadedContacts = z;
    }

    public final void setNoticeView(DmtTextView dmtTextView) {
        this.noticeView = dmtTextView;
    }

    public final void setShareCallback(IImShareCallback iImShareCallback) {
        this.mShareCallback = iImShareCallback;
    }

    public final void setTipsParams(ITipParams iTipParams) {
        this.tipsParams = iTipParams;
    }

    private final View.OnClickListener getWechatEntryClickListener(boolean z) {
        return new ACListenerS6S0110000_2(this, z, 20);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1672440tVv event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    public void onMemberShared(List<? extends IMContact> list) {
        getMAdapter().notifyDataSetChanged();
    }

    public final void setCallBack(final Callback<RelationPanelData> callback) {
        this.mCallBack = new Callback<RelationPanelData>() { // from class: X.0xwB
            public volatile boolean LIZ;

            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(RelationPanelData relationPanelData) {
                RelationPanelData relationPanelData2 = relationPanelData;
                if (relationPanelData2 != null && (relationPanelData2.getShareStatus() == 4 || relationPanelData2.getShareStatus() == 5)) {
                    Callback<RelationPanelData> callback2 = callback;
                    if (callback2 != null) {
                        callback2.run(relationPanelData2);
                        return;
                    }
                    return;
                }
                if (!this.LIZ) {
                    Callback<RelationPanelData> callback3 = callback;
                    if (callback3 != null) {
                        callback3.run(relationPanelData2);
                    }
                    this.LIZ = true;
                    return;
                }
                IMLog.i("SearchShareFragment", "Callback has been invoked");
            }
        };
    }

    private final void addHeaderView(View view) {
        this.mHeaderView = view;
        getMAdapter().LLLLZLLIL(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<IMContact> tryFilterFollowOneOrNot(List<? extends IMContact> list) {
        if (shouldFilterFollowOneOrNot()) {
            if (list != 0) {
                return C1748700vUv.LJIIIZ(list);
            }
            return null;
        }
        return list;
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        IUserActiveViewModel iUserActiveViewModel = this.mUserActiveStatusViewModel;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.LLILZIL(z);
        }
    }

    public void showHeadViewIf(int i) {
        SearchShareHeadView searchHeadListView = getSearchHeadListView();
        if (searchHeadListView != null) {
            searchHeadListView.setVisibility(i);
        }
    }

    public final void appendCommentShareExtraParams(EnterRelationParams.Builder builder) {
        Bundle bundleLJJIII = PlatformAbility.LIZIZ.getAwemeComment().LJJIII(this.mInitSharePackage);
        if (bundleLJJIII != null) {
            builder.LIZLLL(bundleLJJIII);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0xxK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.onDialogShow();
                }
            }, 1500L);
        }
    }

    @Subscribe
    public final void onEvent(C1301080jqx event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EnterRelationParams enterRelationParams = this.mEnterRelationParams;
        if (enterRelationParams != null && enterRelationParams.f10891J) {
            dismiss();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.finish();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment$onViewCreated$3", f = "SearchShareFragment.kt", i = {}, l = {439}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment$onViewCreated$3, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchShareFragment.this.new AnonymousClass3(continuation);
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
                if (DelayKt.delay(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            BottomSheetDialog bottomSheetDialog = SearchShareFragment.this.dialog;
            if (bottomSheetDialog != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Window window;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        EnterRelationParams enterRelationParams = this.mEnterRelationParams;
        if (enterRelationParams != null && enterRelationParams.z == 4 && (window = dialogOnCreateDialog.getWindow()) != null) {
            window.setWindowAnimations(R.style.__res_0x7f120733);
        }
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0xul
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AppCompatDialog appCompatDialog;
                View viewFindViewById;
                if ((dialogInterface instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialogInterface) != null && (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) != null) {
                    viewFindViewById.setBackgroundColor(0);
                }
                EventBusWrapper.post(new C1841050xts());
            }
        });
        return dialogOnCreateDialog;
    }

    @Subscribe(priority = 1)
    public final void onEvent(C1839320xr5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (getMMemberListViewModel().n == 47) {
            return;
        }
        EnterRelationParams enterRelationParams = this.mEnterRelationParams;
        if (enterRelationParams != null && enterRelationParams.f10891J) {
            dismissAllowingStateLoss();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<IMContact> filterBySource(List<? extends IMContact> list) {
        Bundle extras;
        String string;
        if (list == 0) {
            return null;
        }
        SharePackage sharePackage = this.mInitSharePackage;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString("filter_scene")) != null && string.hashCode() == 53350746 && string.equals("exchange_answer")) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                IMContact iMContact = (IMContact) obj;
                if (!(iMContact instanceof IMUser) || !Intrinsics.areEqual(C1754140vdh.LIZ("exchange_answer_reverse_receiver", iMContact.getSecUid()), Boolean.TRUE)) {
                    arrayList.add(obj);
                }
            }
            return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        }
        return list;
    }

    public SearchShareListViewModel createViewModel(LifecycleOwner lifecycleOwner) throws IllegalAccessException {
        ViewModel viewModel;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = UserPublishActiveness.INVALID_VALUE;
        int i = DP_56;
        if (i > 0) {
            int searchHeight = getSearchHeight() / i;
            intRef.element = searchHeight;
            if (searchHeight < 15) {
                searchHeight = 15;
            }
            intRef.element = searchHeight;
        }
        ALambdaS509S0200000_36 aLambdaS509S0200000_36 = new ALambdaS509S0200000_36(this, intRef, 72);
        if (lifecycleOwner instanceof Fragment) {
            viewModel = ViewModelProviders.of((Fragment) lifecycleOwner, getFactory()).get(SearchShareListViewModel.class.getName(), (Class<ViewModel>) SearchShareListViewModel.class);
            aLambdaS509S0200000_36.invoke(viewModel);
        } else if (lifecycleOwner instanceof FragmentActivity) {
            viewModel = ViewModelProviders.of((FragmentActivity) lifecycleOwner, getFactory()).get(SearchShareListViewModel.class.getName(), (Class<ViewModel>) SearchShareListViewModel.class);
            aLambdaS509S0200000_36.invoke(viewModel);
        } else {
            throw new IllegalAccessException("owner must be either FragmentActivity or Fragment");
        }
        return (SearchShareListViewModel) viewModel;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        EnterRelationParams enterRelationParams;
        Window window;
        int i;
        super.onCreate(bundle);
        C1843040xx5.LIZ = System.currentTimeMillis();
        Bundle arguments = getArguments();
        EnterRelationParams enterRelationParams2 = null;
        if (arguments != null) {
            enterRelationParams = (EnterRelationParams) arguments.getParcelable("key_enter_relation_select_params");
        } else {
            enterRelationParams = null;
        }
        if (enterRelationParams instanceof EnterRelationParams) {
            enterRelationParams2 = enterRelationParams;
        }
        this.mEnterRelationParams = enterRelationParams2;
        initFragmentSize();
        EnterRelationParams enterRelationParams3 = this.mEnterRelationParams;
        if (enterRelationParams3 != null && (i = enterRelationParams3.P) > 0) {
            this.mHeight = i;
        }
        EventBusWrapper.register(this);
        EnterRelationParams enterRelationParams4 = this.mEnterRelationParams;
        if (enterRelationParams4 != null && enterRelationParams4.f10891J) {
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.setWindowAnimations(0);
            }
        } else {
            setShowsDialog(false);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C1734510v82.LIZ(activity).a.setValue(Boolean.TRUE);
        }
        C1866710yZG.LJFF("select_panel_enter", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_new_panel", "0")));
        PlatformAbility.LIZIZ.getPad().LJIIL(this);
    }

    public final void setPeekHeight(int i) {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams2;
        BottomSheetBehavior bottomSheetBehavior;
        CoordinatorLayout.LayoutParams layoutParams3;
        View view;
        View view2 = getView();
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
        if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams3 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
            behavior = layoutParams3.getBehavior();
        }
        if ((behavior instanceof BottomSheetBehavior) && (bottomSheetBehavior = (BottomSheetBehavior) behavior) != null) {
            bottomSheetBehavior.setPeekHeight(i);
        }
        View view3 = getView();
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.pl3)) != null && (layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
            layoutParams2.height = i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0012  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054 A[PHI: r9
      0x0054: PHI (r9v1 boolean) = (r9v0 boolean), (r9v3 boolean) binds: [B:26:0x0051, B:8:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> tryUpdateMemberList(java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact> r11) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment.tryUpdateMemberList(java.util.List):java.util.List");
    }

    public void onMemberLoaded(List<? extends IMContact> list) {
        boolean z;
        IUserActiveViewModel iUserActiveViewModel;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        getMAdapter().B = false;
        List<IMContact> listTryFilterFollowOneOrNot = tryFilterFollowOneOrNot(tryUpdateMemberList(list));
        View view = this.mHeaderView;
        if (view != null) {
            getMAdapter().LLLLZLLIL(view);
        }
        if (hasGroupEntry()) {
            View view2 = this.mHeaderView;
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.j_e)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
            }
            View view3 = this.mHeaderView;
            if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.j_g)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
            }
        }
        if (hasWechatEntry()) {
            View view4 = this.mHeaderView;
            if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._5ak_res_0x7f0acb11)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
            View view5 = this.mHeaderView;
            if (view5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._5am_res_0x7f0acb13)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
        }
        showNotice();
        if (listTryFilterFollowOneOrNot != null && !listTryFilterFollowOneOrNot.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            getMAdapter().LLLLZLL(CollectionsKt__CollectionsKt.emptyList());
            showEmptyView();
            showHeadViewIf(8);
        } else {
            showHeadViewIf(0);
            DmtStatusView statusView = getStatusView();
            if (statusView != null) {
                statusView.setVisibility(8);
            }
            getMAdapter().LLLLZLL(listTryFilterFollowOneOrNot);
            Context context = getContext();
            if (context == null) {
                context = C1740710vI2.LIZJ();
            }
            Intrinsics.checkNotNull(context);
            if (NetworkUtils.isNetworkAvailable(context) && (iUserActiveViewModel = this.mUserActiveStatusViewModel) != null) {
                iUserActiveViewModel.l80(CollectionsKt___CollectionsKt.toMutableList((Collection) listTryFilterFollowOneOrNot), UserActiveFetchScene.SHARE_PULL, 0);
            }
        }
        addRecUserListIfLoadDone(listTryFilterFollowOneOrNot);
    }

    public void onMemberSearched(List<? extends IMContact> list) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        getMAdapter().B = true;
        List<IMContact> listTryUpdateMemberList = tryUpdateMemberList(list);
        if (hasGroupEntry()) {
            View view = this.mHeaderView;
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_e)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
            }
            View view2 = this.mHeaderView;
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.j_g)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(4);
            }
        }
        if (hasWechatEntry()) {
            View view3 = this.mHeaderView;
            if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._5ak_res_0x7f0acb11)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            View view4 = this.mHeaderView;
            if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._5am_res_0x7f0acb13)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
            }
        }
        if (listTryUpdateMemberList != null && !listTryUpdateMemberList.isEmpty()) {
            DmtStatusView statusView = getStatusView();
            if (statusView != null) {
                statusView.setVisibility(8);
            }
            RecyclerView memberListView = getMemberListView();
            if (memberListView != null) {
                memberListView.smoothScrollToPosition(0);
            }
        } else {
            showEmptyView();
        }
        getMAdapter().LLLLZLL(listTryUpdateMemberList);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateMoreBtn(android.widget.TextView r5) {
        /*
            r4 = this;
            if (r5 != 0) goto L3
            return
        L3:
            com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel r0 = r4.getMMemberListViewModel()
            androidx.lifecycle.MutableLiveData<java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact>> r0 = r0.i
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            r1 = 0
            if (r0 == 0) goto L78
            int r3 = r0.size()
        L16:
            r0 = 1
            if (r3 <= 0) goto L1a
            r1 = 1
        L1a:
            r5.setEnabled(r1)
            if (r3 > r0) goto L6d
            com.ss.android.ugc.aweme.im.service.model.EnterRelationParams r0 = r4.mEnterRelationParams
            r2 = 0
            if (r0 == 0) goto L6b
            java.lang.String r0 = r0.v1
        L26:
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L6d
            com.ss.android.ugc.aweme.im.service.model.EnterRelationParams r0 = r4.mEnterRelationParams
            if (r0 == 0) goto L32
            java.lang.String r2 = r0.v1
        L32:
            boolean r0 = r5.isEnabled()
            if (r0 == 0) goto L7a
            r0 = 2131247052(0x7f083fcc, float:1.8110626E38)
            r5.setBackgroundResource(r0)
            android.content.Context r1 = r4.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0 = 2131099796(0x7f060094, float:1.7811955E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r5.setTextColor(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            r0 = 40
            r1.append(r0)
            r1.append(r3)
            r0 = 41
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r5.setText(r0)
            return
        L6b:
            r0 = r2
            goto L26
        L6d:
            com.ss.android.ugc.aweme.im.service.model.EnterRelationParams r0 = r4.mEnterRelationParams
            if (r0 == 0) goto L75
            java.lang.String r2 = r0.b1
            if (r2 != 0) goto L32
        L75:
            java.lang.String r2 = ""
            goto L32
        L78:
            r3 = 0
            goto L16
        L7a:
            com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel r0 = r4.getMMemberListViewModel()
            boolean r0 = r0.E
            r3 = 2131247059(0x7f083fd3, float:1.811064E38)
            if (r0 == 0) goto Lce
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0vI1 r0 = r0.getApplication()
            boolean r0 = r0.isNightMode()
            if (r0 == 0) goto Lce
            android.content.Context r1 = r5.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.graphics.drawable.Drawable r0 = com.bytedance.dux.theme.ThemeHelperKt.getLightDrawable(r1, r3)
            r5.setBackground(r0)
        La1:
            android.content.Context r1 = r4.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel r0 = r4.getMMemberListViewModel()
            boolean r0 = r0.E
            if (r0 == 0) goto Lca
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0vI1 r0 = r0.getApplication()
            boolean r0 = r0.isNightMode()
            if (r0 == 0) goto Lca
            r0 = 2131100047(0x7f06018f, float:1.7812464E38)
        Lbf:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r5.setTextColor(r0)
            r5.setText(r2)
            return
        Lca:
            r0 = 2131100034(0x7f060182, float:1.7812438E38)
            goto Lbf
        Lce:
            r5.setBackgroundResource(r3)
            goto La1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment.updateMoreBtn(android.widget.TextView):void");
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(manager, "manager");
        showAllowingStateLoss(manager, str);
    }

    public void moreBtnClickAction(int i, Bundle bundle) {
        InterfaceC1843220xxN interfaceC1843220xxN;
        EnterRelationParams enterRelationParams = this.mEnterRelationParams;
        InterfaceC1840010xsC interfaceC1840010xsC = null;
        if (enterRelationParams != null) {
            interfaceC1840010xsC = enterRelationParams.H1;
        }
        if ((interfaceC1840010xsC instanceof InterfaceC1843220xxN) && (interfaceC1843220xxN = (InterfaceC1843220xxN) interfaceC1840010xsC) != null) {
            if (getMMemberListViewModel().i.getValue() == null) {
                CollectionsKt__CollectionsKt.emptyList();
            }
            interfaceC1843220xxN.LIZ();
        }
    }

    public final void showAllowingStateLoss(FragmentManager manager, String str) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(manager, "manager");
        IMLog.i("SearchShareFragment", "showAllowingStateLoss");
        try {
            Field declaredField = DialogFragment.class.getDeclaredField("mDismissed");
            Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
            declaredField.setAccessible(true);
            declaredField.set(this, Boolean.FALSE);
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sea7.sea32", "sall1sta1los", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            IMLog.LIZJ("showAllowingStateLoss IllegalAccessException mDismissed");
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.sea7.sea32", "sall1sta1los", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            IMLog.LIZJ("showAllowingStateLoss NoSuchFieldException mDismissed");
        }
        try {
            Field declaredField2 = DialogFragment.class.getDeclaredField("mShownByMe");
            Intrinsics.checkNotNullExpressionValue(declaredField2, "getDeclaredField(...)");
            declaredField2.setAccessible(true);
            declaredField2.set(this, Boolean.TRUE);
        } catch (IllegalAccessException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.sd.sea7.sea32", "sall1sta1los", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            IMLog.LIZJ("showAllowingStateLoss IllegalAccessException mShownByMe");
        } catch (NoSuchFieldException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.i.sd.sea7.sea32", "sall1sta1los", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            IMLog.LIZJ("showAllowingStateLoss NoSuchFieldException mShownByMe");
        }
        FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(this, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Object parent;
        View view2;
        Object parent2;
        View view3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        BottomSheetDialog bottomSheetDialog;
        Window window;
        WindowManager.LayoutParams attributes;
        Intrinsics.checkNotNullParameter(view, "view");
        EnterRelationParams enterRelationParams = this.mEnterRelationParams;
        if (enterRelationParams != null) {
            int i = enterRelationParams.P1;
            RecyclerView memberListView = getMemberListView();
            if (memberListView != null && i >= 0) {
                memberListView.setPadding(memberListView.getPaddingLeft(), memberListView.getPaddingTop(), memberListView.getPaddingRight(), i);
            }
        }
        EnterRelationParams enterRelationParams2 = this.mEnterRelationParams;
        if (enterRelationParams2 == null || !enterRelationParams2.f10891J) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1751310vZ8 pad = platformAbility.getPad();
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            BottomSheetDialog bottomSheetDialogLJIILIIL = pad.LJIILIIL(this, context, R.style.__res_0x7f1208a2);
            this.dialog = bottomSheetDialogLJIILIIL;
            if (bottomSheetDialogLJIILIIL != null) {
                ViewGroup viewGroup = this.bottomSheetContentView;
                Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.view.View");
                bottomSheetDialogLJIILIIL.setContentView(viewGroup);
            }
            if (!platformAbility.getPad().LJI() && (bottomSheetDialog = this.dialog) != null && (window = bottomSheetDialog.getWindow()) != null && (attributes = window.getAttributes()) != null) {
                attributes.windowAnimations = R.style.__res_0x7f1208f6;
            }
            this.mHeight = this.INIT_HEIGHT;
            ViewGroup viewGroup2 = this.bottomSheetContentView;
            if (viewGroup2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.pl3)) != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                layoutParams.height = this.mHeight;
            }
            ViewGroup viewGroup3 = this.bottomSheetContentView;
            if (viewGroup3 != null) {
                parent = viewGroup3.getParent();
            } else {
                parent = null;
            }
            if (parent instanceof View) {
                view2 = (View) parent;
            } else {
                view2 = null;
            }
            BottomSheetBehavior.from(view2).setPeekHeight(this.mHeight);
            ViewGroup viewGroup4 = this.bottomSheetContentView;
            if (viewGroup4 != null) {
                parent2 = viewGroup4.getParent();
            } else {
                parent2 = null;
            }
            if (parent2 instanceof View) {
                view3 = (View) parent2;
            } else {
                view3 = null;
            }
            BottomSheetBehavior.from(view3).setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0xxE
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View p0, int i2) {
                    BottomSheetDialog bottomSheetDialog2;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    SearchShareFragment searchShareFragment = this.LIZ;
                    boolean z = true;
                    if (i2 == 1) {
                        z = false;
                    }
                    searchShareFragment.mCanDoAnim = z;
                    if (i2 == 5 && (bottomSheetDialog2 = searchShareFragment.dialog) != null) {
                        bottomSheetDialog2.dismiss();
                    }
                }
            });
            if (!platformAbility.getPad().LJI()) {
                BottomSheetDialog bottomSheetDialog2 = this.dialog;
                if (bottomSheetDialog2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog2);
                }
            } else {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new AnonymousClass3(null), 3, null);
            }
            BottomSheetDialog bottomSheetDialog3 = this.dialog;
            if (bottomSheetDialog3 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(bottomSheetDialog3, new ADListenerS718S0100000_36(this, 13));
            }
        }
        super.onViewCreated(view, bundle);
        initParams();
        initViews();
        initViewModel();
        initEvent();
        initFpsMonitor();
        ContactSelectPanelMonitor.LJI();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZ = C1353460lDR.LIZ(getActivity(), getLayoutResId(), new ALambdaS310S0300000_36(inflater, this, viewGroup, 31));
        if (viewLIZ instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) viewLIZ;
        } else {
            viewGroup2 = null;
        }
        this.bottomSheetContentView = viewGroup2;
        EnterRelationParams enterRelationParams = this.mEnterRelationParams;
        if (enterRelationParams != null && enterRelationParams.f10891J) {
            return viewGroup2;
        }
        if (getContext() == null) {
            return null;
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new FrameLayout(context);
    }

    private final void resizeView(ImageView imageView, DmtTextView dmtTextView, FrameLayout frameLayout) {
        if (this.enableMsgListHeadViewLarge) {
            int i = C1843070xx8.LIZIZ;
            C0MR5.LIZJ(imageView, Integer.valueOf(i), Integer.valueOf(i));
            dmtTextView.setTextSize(1, C1843070xx8.LIZJ);
            dmtTextView.setTypeface(Typeface.create("medium", 1));
            C0MR5.LIZJ(frameLayout, null, Integer.valueOf(C1843070xx8.LIZ));
            LayoutParamsExtKt.LIZLLL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i + 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), dmtTextView);
        }
        if (this.enableLargeMode) {
            C0MR5.LIZ(dmtTextView);
        }
    }

    public final void latestSelectContactCallback(IMContact iMContact, int i, boolean z, boolean z2) {
        if (z) {
            String str = C1848800y6N.LIZ;
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIL(i + 1, "index");
            C1866710yZG.LJFF("im_share_list_select_search_result", c1849320y7D.builder());
        }
    }

    public static /* synthetic */ void moreBtnClickAction$default(SearchShareFragment searchShareFragment, int i, Bundle bundle, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                i = 1;
            }
            if ((i2 & 2) != 0) {
                bundle = null;
            }
            searchShareFragment.moreBtnClickAction(i, bundle);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: moreBtnClickAction");
    }
}
