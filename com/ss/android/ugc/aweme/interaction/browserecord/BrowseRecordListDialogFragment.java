package com.ss.android.ugc.aweme.interaction.browserecord;

import X.AnonymousClass1146;
import X.AnonymousClass1148;
import X.AnonymousClass1164;
import X.C0G0B;
import X.C0XNL;
import X.C1052020dNF;
import X.C1068910doU;
import X.C1072340du1;
import X.C114A;
import X.C114B;
import X.C1404960mYV;
import X.C19452010wl;
import X.C19512111Fk;
import X.C1973707hU;
import X.C21629519e6;
import X.C2255491D9s;
import X.C3049010a;
import X.C817760Vvn;
import X.C941050aUG;
import X.C963780b4v;
import X.InterfaceC1053180dP7;
import X.InterfaceC1057080dVP;
import X.InterfaceC1057810dWa;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.util.CommentDisplayHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseListResponse;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseRecordListDialogParams;
import com.ss.android.ugc.aweme.interaction.browserecord.BrowseRecordListDialogFragment;
import com.ss.android.ugc.aweme.interaction.browserecord.adapter.BrowseRecordAdapter;
import com.ss.android.ugc.aweme.interaction.browserecord.adapter.BrowseRecordAdapterItem;
import com.ss.android.ugc.aweme.interaction.browserecord.adapter.BrowseRecordTopFloatHolder;
import com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseRecordViewModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.BottomSheetNestedLayout;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class BrowseRecordListDialogFragment extends DialogFragment implements View.OnClickListener, C114B, InterfaceC1057810dWa, SceneInterface {
    public static final AnonymousClass1148 Companion = new AnonymousClass1148();
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public ICommentListPageContainer commentListPageContainer;
    public boolean curDifferentAweme;
    public boolean hasMobEnterWithDifferentAweme;
    public boolean isStory;
    public boolean isVisibleToUser;
    public final Lazy mAdapter$delegate;
    public Aweme mAweme;
    public final Lazy mBack$delegate;
    public C114A mBrowseRecordListListener;
    public boolean mCallCancel;
    public DmtTextView mEmptyView;
    public final String mEnterFrom;
    public long mFragmentStartTime;
    public final Lazy mInfo$delegate;
    public final long mMaxExpireTime;
    public final Lazy mParams$delegate;
    public RecyclerView mRecyclerView;
    public ViewGroup mRootLayout;
    public final Lazy mStatusView$delegate;
    public final Lazy mTitle$delegate;
    public IUserActiveViewModel mUserActiveStatusViewModel;
    public final Lazy mViewModel$delegate;
    public VideoCommentPageParam pageParam;
    public boolean skipOnResumeMob;
    public BrowseRecordTopFloatHolder.Params topFloatBarParams;

    @JvmStatic
    public static final BrowseRecordListDialogFragment newInstance(BrowseRecordListDialogParams browseRecordListDialogParams) {
        Companion.getClass();
        return AnonymousClass1148.LIZ(browseRecordListDialogParams);
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/interaction/browserecord/BrowseRecordListDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BrowseRecordListDialogFragment";
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_interaction_browserecord_BrowseRecordListDialogFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // X.InterfaceC1057810dWa
    public void onCommentPageScreenStateChange(boolean z) {
    }

    @Override // X.InterfaceC1057810dWa
    public RecyclerView provideScrollView() {
        return this.mRecyclerView;
    }

    private final boolean enableCommentMultiScreenOpt() {
        return C1068910doU.LIZIZ.LJII();
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // X.C114B
    public void onLoadingMore() {
        getMAdapter().showLoadMoreLoading();
    }

    private final BrowseRecordAdapter getMAdapter() {
        return (BrowseRecordAdapter) this.mAdapter$delegate.getValue();
    }

    private final ImageView getMBack() {
        return (ImageView) this.mBack$delegate.getValue();
    }

    private final String getMContent() {
        if (this.isStory) {
            return "fast_output";
        }
        return "normal_output";
    }

    private final Context getMContext() {
        Context context = getContext();
        if (context == null) {
            return AppContextManager.INSTANCE.getApplicationContext();
        }
        return context;
    }

    private final ImageView getMInfo() {
        return (ImageView) this.mInfo$delegate.getValue();
    }

    private final DmtTextView getMTitle() {
        return (DmtTextView) this.mTitle$delegate.getValue();
    }

    private final BrowseRecordViewModel getMViewModel() {
        return (BrowseRecordViewModel) this.mViewModel$delegate.getValue();
    }

    private final boolean isBrowseRecordSwitchOn() {
        return AnonymousClass1164.LIZIZ.LJIILLIIL().LIZ();
    }

    private final boolean isDialogStyle() {
        BrowseRecordListDialogParams mParams = getMParams();
        if (mParams != null) {
            return mParams.isDialogStyle();
        }
        return true;
    }

    private final void resetColor() {
        BrowseRecordAdapter mAdapter = getMAdapter();
        isLightOrDarkMode();
        mAdapter.getClass();
    }

    public final BrowseRecordListDialogParams getMParams() {
        return (BrowseRecordListDialogParams) this.mParams$delegate.getValue();
    }

    public final DmtStatusView getMStatusView() {
        return (DmtStatusView) this.mStatusView$delegate.getValue();
    }

    private final long getDisPlayCount() {
        if (!isMyStory24BrowseRecord() && !isMyMomentBrowseRecord()) {
            BrowseRecordListDialogParams mParams = getMParams();
            if (mParams != null) {
                return mParams.getBrowseCount();
            }
            return 0L;
        }
        return getStory24UvCount();
    }

    private final String getExpireTime() {
        if (isMomentBrowseRecordDialog()) {
            BrandService brandService = BrandService.INSTANCE;
            brandService.getClass();
            return brandService.getString(R.string.__res_0x7f112d18, BrandService.LIZIZ);
        }
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f112cde);
        Intrinsics.checkNotNull(strLJFF);
        return strLJFF;
    }

    private final boolean isLightOrDarkMode() {
        if (getActivity() != null) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            return commentServiceLLLL.LJJII(activity);
        }
        return false;
    }

    private final boolean isMyMomentBrowseRecord() {
        if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL() && C21629519e6.LJIJI(this.mAweme) && C21629519e6.LJJJJLL(this.mAweme)) {
            return true;
        }
        return false;
    }

    private final boolean isMyStory24BrowseRecord() {
        if (C21629519e6.LJJJZ(this.mAweme) && C21629519e6.LJJJJLL(this.mAweme)) {
            return true;
        }
        return false;
    }

    private final boolean isShouldDistinguishDiggHolder() {
        BrowseRecordListDialogParams mParams;
        if (!isMomentBrowseRecordDialog() || (mParams = getMParams()) == null || !Intrinsics.areEqual(mParams.getShouldShowDiggActive(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    private final void resetPadding() {
        if (isMomentBrowseRecordDialog()) {
            RecyclerView recyclerView = this.mRecyclerView;
            if ((recyclerView instanceof View) && recyclerView != null) {
                C1072340du1.LJ(recyclerView, 0);
            }
        }
    }

    private final boolean showPermissionCard() {
        if (isMomentBrowseRecordDialog() || ((C21629519e6.LJJJZ(this.mAweme) && MomentService.INSTANCE.LJIIL()) || isBrowseRecordSwitchOn())) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        try {
            dismissAllowingStateLoss();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bro3.bro11", "dis", "java/lang/IllegalStateException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
        IUserActiveViewModel iUserActiveViewModel = this.mUserActiveStatusViewModel;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.Dz0();
        }
        BrowseRecordViewModel mViewModel = getMViewModel();
        if (mViewModel != null) {
            ((ArrayList) mViewModel.l).remove(this);
        }
        _$_clearFindViewByIdCache();
    }

    @Override // X.C114B
    public void onLoading() {
        BrowseRecordViewModel mViewModel = getMViewModel();
        if (mViewModel != null) {
            mViewModel.o = 3;
        }
        getMStatusView().showLoading();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0jup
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

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Dialog dialog;
        Window window;
        if (!this.mCallCancel && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(0);
        }
        super.onStop();
    }

    private final void initUserActiveViewModel() {
        IUserActiveViewModel iUserActiveViewModelLIZJ;
        IImUserActiveService userActiveStatusService;
        if (this.mUserActiveStatusViewModel == null) {
            int i = 0;
            IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
            if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (userActiveStatusService = iIMServiceCreateIIMServicebyMonsterPlugin.getUserActiveStatusService()) != null) {
                iUserActiveViewModelLIZJ = userActiveStatusService.LIZJ(getActivity(), UserActiveFetchScene.SHARE_PULL);
            } else {
                iUserActiveViewModelLIZJ = null;
            }
            this.mUserActiveStatusViewModel = iUserActiveViewModelLIZJ;
            if (iUserActiveViewModelLIZJ != null) {
                if (isConstDarkMode()) {
                    i = 1;
                } else if (isLightOrDarkMode()) {
                    i = 2;
                }
                iUserActiveViewModelLIZJ.QE(i);
            }
        }
    }

    private final boolean isConstDarkMode() {
        if (getMContext() instanceof FragmentActivity) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Context mContext = getMContext();
            Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            return commentServiceLLLL.LJJIJIL((FragmentActivity) mContext);
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        LifecycleOwner lifecycleOwnerRy;
        super.onResume();
        if (this.isVisibleToUser) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            ICommentListPageContainer iCommentListPageContainer = this.commentListPageContainer;
            if (iCommentListPageContainer != null) {
                lifecycleOwnerRy = iCommentListPageContainer.Ry();
            } else {
                lifecycleOwnerRy = null;
            }
            InterfaceC1053180dP7 interfaceC1053180dP7 = (InterfaceC1053180dP7) commentServiceLLLL.LLLILZJ(InterfaceC1053180dP7.class, lifecycleOwnerRy);
            if (interfaceC1053180dP7 != null && interfaceC1053180dP7.Hg() == 3) {
                if (this.skipOnResumeMob) {
                    this.skipOnResumeMob = false;
                    return;
                }
                mobBrowseRecordListShow();
                BrowseRecordTopFloatHolder.Params params = this.topFloatBarParams;
                if (params == null) {
                    return;
                }
                mobTopFloatBarShow(params);
            }
        }
    }

    public BrowseRecordListDialogFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.mTitle$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 402));
        this.mStatusView$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 401));
        this.mBack$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 398));
        this.mInfo$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 399));
        this.mViewModel$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 403));
        this.mParams$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 400));
        this.mEnterFrom = "video_play_list";
        this.mAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 397));
        this.mMaxExpireTime = TimeUnit.DAYS.toSeconds(30L);
        this.skipOnResumeMob = true;
    }

    private final boolean calculateNeedFetch() {
        String enterFrom;
        long count;
        ConcurrentHashMap<String, Long> concurrentHashMap;
        RelationDynamicLabel relationLabel;
        if (getMViewModel() != null) {
            Aweme aweme = this.mAweme;
            BrowseRecordListDialogParams mParams = getMParams();
            String aid = null;
            if (mParams != null) {
                enterFrom = mParams.getEnterFrom();
            } else {
                enterFrom = null;
            }
            if (C1404960mYV.LIZ(aweme, enterFrom)) {
                Aweme aweme2 = this.mAweme;
                long jLongValue = 0;
                if (aweme2 != null && (relationLabel = aweme2.getRelationLabel()) != null) {
                    count = relationLabel.getCount();
                } else {
                    count = 0;
                }
                BrowseRecordViewModel mViewModel = getMViewModel();
                if (mViewModel != null && (concurrentHashMap = mViewModel.f) != null) {
                    Aweme aweme3 = this.mAweme;
                    if (aweme3 != null) {
                        aid = aweme3.getAid();
                    }
                    Long l = concurrentHashMap.get(aid);
                    if (l != null) {
                        jLongValue = l.longValue();
                    }
                }
                if (count > jLongValue) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    private final long getStory24UvCount() {
        BrowseRecordViewModel mViewModel;
        String enterFrom;
        long count;
        RelationDynamicLabel relationLabel;
        String aid = null;
        if (getActivity() == null) {
            mViewModel = null;
        } else {
            mViewModel = getMViewModel();
        }
        Aweme aweme = this.mAweme;
        BrowseRecordListDialogParams mParams = getMParams();
        if (mParams != null) {
            enterFrom = mParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        boolean zLIZ = C1404960mYV.LIZ(aweme, enterFrom);
        long jLongValue = 0;
        if (zLIZ) {
            Aweme aweme2 = this.mAweme;
            if (aweme2 != null && (relationLabel = aweme2.getRelationLabel()) != null) {
                count = relationLabel.getCount();
            } else {
                count = 0;
            }
            if (mViewModel != null) {
                Aweme aweme3 = this.mAweme;
                if (aweme3 != null) {
                    aid = aweme3.getAid();
                }
                Long lQ91 = mViewModel.q91(aid);
                if (lQ91 != null) {
                    jLongValue = lQ91.longValue();
                }
            }
            return RangesKt___RangesKt.coerceAtLeast(count, jLongValue);
        }
        if (mViewModel == null) {
            return 0L;
        }
        Aweme aweme4 = this.mAweme;
        if (aweme4 != null) {
            aid = aweme4.getAid();
        }
        Long lQ912 = mViewModel.q91(aid);
        if (lQ912 == null) {
            return 0L;
        }
        return lQ912.longValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean isMomentBrowseRecordDialog() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.mAweme
            boolean r0 = X.C21629519e6.LJIJI(r0)
            r5 = 0
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseRecordListDialogParams r0 = r6.getMParams()
            r4 = 0
            if (r0 == 0) goto L61
            java.lang.String r0 = r0.getPreviousPage()
        L14:
            java.lang.String r3 = "close_friends_moment_video_play_list"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            r2 = 1
            if (r0 != 0) goto L2f
            com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseRecordListDialogParams r0 = r6.getMParams()
            if (r0 == 0) goto L5f
            java.lang.String r1 = r0.getPreviousPage()
        L27:
            java.lang.String r0 = "homepage_familiar"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L56
        L2f:
            com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseRecordListDialogParams r0 = r6.getMParams()
            if (r0 == 0) goto L39
            java.lang.String r4 = r0.getEnterFrom()
        L39:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r3)
            if (r0 == 0) goto L56
            com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseRecordViewModel r0 = r6.getMViewModel()
            if (r0 == 0) goto L56
            int r1 = r0.a
            r0 = 2
            if (r1 != r0) goto L56
            com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseRecordViewModel r0 = r6.getMViewModel()
            if (r0 == 0) goto L56
            boolean r0 = r0.b
            if (r0 != r2) goto L56
        L54:
            r5 = 1
        L55:
            return r5
        L56:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.mAweme
            boolean r0 = r6.isMomentDetailFeed(r0)
            if (r0 == 0) goto L55
            goto L54
        L5f:
            r1 = r4
            goto L27
        L61:
            r0 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.browserecord.BrowseRecordListDialogFragment.isMomentBrowseRecordDialog():boolean");
    }

    private final void mobBrowseRecordListShow() {
        String enterFrom;
        String str;
        VideoCommentPageParam videoCommentPageParam = this.pageParam;
        if (videoCommentPageParam == null || (enterFrom = videoCommentPageParam.getEnterFrom()) == null) {
            BrowseRecordListDialogParams mParams = getMParams();
            if (mParams != null) {
                enterFrom = mParams.getEnterFrom();
            } else {
                enterFrom = null;
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            eventMapBuilderNewBuilder.appendParam("item_id", aweme.getAid());
            if (C21629519e6.LJJJIL(aweme)) {
                str = "picture";
            } else {
                str = UGCMonitor.TYPE_VIDEO;
            }
            eventMapBuilderNewBuilder.appendParam("item_type", str);
            eventMapBuilderNewBuilder.appendParam("authority_status", C2255491D9s.LIZ(aweme));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_play_list_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.browserecord.BrowseRecordListDialogFragment", "com.ss.android.ugc.aweme.interaction.browserecord.BrowseRecordListDialogFragment", "mobBrowseRecordListShow", "()V", "0");
    }

    private final View provideUnauthorizedPanel() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d1088, null, false);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ehv);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.icon);
        if (textView != null) {
            textView.setText(C19512111Fk.LIZIZ.getBrowseRecordPermissionSwitchDesc());
        }
        if (textView2 != null) {
            textView2.setText(C19512111Fk.LIZIZ.getBrowseRecordPermissionCommentPanelDesc());
        }
        Intrinsics.checkNotNull(textView);
        Intrinsics.checkNotNull(textView2);
        Intrinsics.checkNotNull(imageView);
        resetUnauthorizedPanelColor(textView, textView2, imageView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.button);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2984));
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void doLoadMore() {
        String aid;
        BrowseRecordViewModel mViewModel;
        long browseCount;
        Integer numValueOf;
        long maxCursor;
        BrowseRecordListDialogParams mParams = getMParams();
        if (mParams != null && (aid = mParams.getAid()) != null && (mViewModel = getMViewModel()) != null) {
            BrowseRecordListDialogParams mParams2 = getMParams();
            long minCursor = 0;
            if (mParams2 != null) {
                browseCount = mParams2.getBrowseCount();
            } else {
                browseCount = 0;
            }
            Aweme aweme = this.mAweme;
            if (aweme != null) {
                numValueOf = Integer.valueOf(aweme.cfItemType);
            } else {
                numValueOf = null;
            }
            BrowseListResponse browseListResponse = mViewModel.k.get(aid);
            if (browseListResponse != null && browseListResponse.getHasMore()) {
                Iterator it = ((ArrayList) mViewModel.l).iterator();
                while (it.hasNext()) {
                    ((C114B) it.next()).onLoadingMore();
                }
                BrowseListResponse browseListResponse2 = mViewModel.k.get(aid);
                if (browseListResponse2 != null) {
                    maxCursor = browseListResponse2.getMaxCursor();
                } else {
                    maxCursor = 0;
                }
                BrowseListResponse browseListResponse3 = mViewModel.k.get(aid);
                if (browseListResponse3 != null) {
                    minCursor = browseListResponse3.getMinCursor();
                }
                BrowseRecordViewModel.Yk1(mViewModel, aid, maxCursor, minCursor, browseCount, numValueOf, null, null, null, 384);
            }
        }
    }

    @Override // X.InterfaceC1057810dWa
    public String getTabDisplayTitle() {
        Object objValueOf;
        long browseCount;
        if (!isMyStory24BrowseRecord() && !isMyMomentBrowseRecord()) {
            BrowseRecordListDialogParams mParams = getMParams();
            if (mParams != null) {
                browseCount = mParams.getBrowseCount();
            } else {
                browseCount = 0;
            }
            objValueOf = CommentDisplayHelper.getDisplayCount(Long.valueOf(browseCount));
        } else {
            objValueOf = Long.valueOf(getStory24UvCount());
        }
        BrowseRecordListDialogParams mParams2 = getMParams();
        String browsePanelTitlePre = null;
        if (mParams2 != null && mParams2.getBrowsePanelTitlePre() != null) {
            StringBuilder sb = StringBuilderCache.get();
            BrowseRecordListDialogParams mParams3 = getMParams();
            if (mParams3 != null) {
                browsePanelTitlePre = mParams3.getBrowsePanelTitlePre();
            }
            sb.append(browsePanelTitlePre);
            sb.append(' ');
            sb.append(objValueOf);
            return StringBuilderCache.release(sb);
        }
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f112ecb, objValueOf);
        Intrinsics.checkNotNull(string);
        return string;
    }

    public final void onAuthClick() {
        String enterFrom;
        String str = this.mEnterFrom;
        String content = getMContent();
        Intrinsics.checkNotNullParameter(content, "content");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", "click");
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, content);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("videoplay_history_popups", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.browserecord.utils.BrowseRecordStatistics", "com.ss.android.ugc.aweme.interaction.browserecord.utils.BrowseRecordStatistics", "mobAuthBrowseRecordClick", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
        BrowseRecordListDialogParams mParams = getMParams();
        if (mParams != null) {
            enterFrom = mParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        AnonymousClass1146.LIZ(enterFrom, "agree", "on");
        BrowseRecordViewModel mViewModel = getMViewModel();
        if (mViewModel != null) {
            mViewModel.k.clear();
        }
        C0G0B.LIZ(AnonymousClass1164.LIZIZ.LJIILLIIL().LIZJ()).subscribe(new Observer<BaseResponse>() { // from class: X.05J2
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onNext(BaseResponse baseResponse) {
                Intrinsics.checkNotNullParameter(baseResponse, "baseResponse");
                BrowseRecordListDialogFragment.doRefresh$default(this.a, false, true, 1, null);
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.getMStatusView().showLoading();
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.getMStatusView().reset();
                Context context = this.a.getContext();
                if (context == null) {
                    context = AppContextManager.INSTANCE.getApplicationContext();
                }
                DmtToast.makeNegativeToast(context, R.string.__res_0x7f116590).show();
            }
        });
    }

    private final void initStatusView() {
        int i;
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        this.mEmptyView = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
        if (isLightOrDarkMode()) {
            i = R.color.__res_0x7f060198;
        } else if (isConstDarkMode()) {
            i = R.color.__res_0x7f060097;
        } else {
            i = R.color.TextReverse3;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
        DmtTextView dmtTextView = this.mEmptyView;
        if (dmtTextView != null) {
            dmtTextView.setText(C3049010a.LIZ());
        }
        DmtTextView dmtTextView2 = this.mEmptyView;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        DmtTextView dmtTextView3 = this.mEmptyView;
        if (dmtTextView3 != null) {
            dmtTextView3.setTextSize(2, 14.0f);
        }
        DmtTextView dmtTextView4 = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView4, new ACListenerS40S0100000_2(this, 2983));
        dmtTextView4.setText(R.string.load_status_click_retry);
        dmtTextView4.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        dmtTextView4.setTextSize(2, 14.0f);
        DmtStatusView mStatusView = getMStatusView();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        builderCreateDefaultBuilder.setColorMode(0);
        builderCreateDefaultBuilder.setErrorView(dmtTextView4);
        builderCreateDefaultBuilder.setEmptyView(this.mEmptyView);
        if (!isDialogStyle()) {
            builderCreateDefaultBuilder.LJFF(provideUnauthorizedPanel());
        }
        mStatusView.setBuilder(builderCreateDefaultBuilder);
    }

    private final void setDisplayCount() {
        Object tag;
        String str;
        DmtTextView mTitle = getMTitle();
        if (mTitle != null) {
            if (C21629519e6.LJJJJLL(this.mAweme) && C21629519e6.LJJJZ(this.mAweme)) {
                str = String.format(FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIJJLI(), Arrays.copyOf(new Object[]{CommentDisplayHelper.getDisplayCount(Long.valueOf(getDisPlayCount()))}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            } else {
                str = String.format(FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIJJLI(), Arrays.copyOf(new Object[]{CommentDisplayHelper.getDisplayCount(Long.valueOf(getDisPlayCount()))}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            }
            mTitle.setText(str);
        }
        DmtTextView mTitle2 = getMTitle();
        if (mTitle2 != null) {
            tag = mTitle2.getTag();
        } else {
            tag = null;
        }
        if (Intrinsics.areEqual(tag, "mutual")) {
            DmtTextView mTitle3 = getMTitle();
            if (mTitle3 != null) {
                mTitle3.setVisibility(8);
            }
            if (showPermissionCard()) {
                return;
            }
            C1973707hU c1973707hU = new C1973707hU(this.mAweme);
            if ((FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL() || !C21629519e6.LJJIL(this.mAweme)) && C19452010wl.LIZIZ.LJ().LIZ(c1973707hU)) {
                DmtTextView mTitle4 = getMTitle();
                if (mTitle4 != null) {
                    mTitle4.setVisibility(0);
                }
                RecyclerView recyclerView = this.mRecyclerView;
                if (recyclerView != null) {
                    recyclerView.setPadding(0, DimensUtilKt.LIZIZ(2), 0, 0);
                }
            }
        }
    }

    @Override // X.C114B
    public void setBrowseRecordListListener(C114A c114a) {
        this.mBrowseRecordListListener = c114a;
    }

    private final void logDebug(String str) {
        CrashlyticsWrapper.log(3, "browse_record", str);
    }

    @Override // X.InterfaceC1057810dWa
    public void setCommentListPageContainer(ICommentListPageContainer commentListPageContainer) {
        Intrinsics.checkNotNullParameter(commentListPageContainer, "commentListPageContainer");
        this.commentListPageContainer = commentListPageContainer;
    }

    private final String transformEnterFrom(String str) {
        if (Intrinsics.areEqual(str, "personal_homepage")) {
            return "personal_detail";
        }
        return str;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.mCallCancel = true;
        super.onCancel(dialog);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120925);
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        IUserActiveViewModel iUserActiveViewModel = this.mUserActiveStatusViewModel;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.LLILZIL(z);
        }
    }

    @Override // X.C114B
    public void onLoadMoreFailed(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        getMAdapter().LLLLLLLZIL(this.mRecyclerView, true);
    }

    @Override // X.InterfaceC1057810dWa
    public void onTabSelected(String str) {
        mobEnterBrowseRecord(str);
        mobBrowseRecordListShow();
        BrowseRecordTopFloatHolder.Params params = this.topFloatBarParams;
        if (params != null) {
            mobTopFloatBarShow(params);
        }
    }

    private final String getMobEnterMethod(VideoCommentPageParam videoCommentPageParam) {
        String enterMethod;
        if (videoCommentPageParam != null) {
            enterMethod = videoCommentPageParam.getEnterMethod();
        } else {
            enterMethod = null;
        }
        if (Intrinsics.areEqual(enterMethod, "click_interaction_play_tag")) {
            if (videoCommentPageParam == null) {
                return null;
            }
            return videoCommentPageParam.getEnterMethod();
        }
        return "click_label";
    }

    private final boolean isMomentDetailFeed(Aweme aweme) {
        if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL() && C21629519e6.LJIJI(aweme)) {
            return true;
        }
        return false;
    }

    private final boolean judgeFromBrowseCount(long j) {
        if (!isMomentBrowseRecordDialog() && !isMyStory24BrowseRecord() && !isMyMomentBrowseRecord()) {
            BrowseRecordListDialogParams mParams = getMParams();
            if (mParams != null && mParams.getBrowseCount() > 0) {
                return true;
            }
            return false;
        }
        if (j > 0) {
            return true;
        }
        return false;
    }

    private final void mobTopFloatBarShow(BrowseRecordTopFloatHolder.Params params) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", params.getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("cold_start_play_cnt", params.getCount());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("videoplay_list_coldstart_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.browserecord.BrowseRecordListDialogFragment", "com.ss.android.ugc.aweme.interaction.browserecord.BrowseRecordListDialogFragment", "mobTopFloatBarShow", "(Lcom/ss/android/ugc/aweme/interaction/browserecord/adapter/BrowseRecordTopFloatHolder$Params;)V", "0");
    }

    private final void monitorEmptyStatus(boolean z) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        try {
            jSONObject.put("empty", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bro3.bro11", "moempsta", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ApmAgent.monitorEvent("aweme_browse_record_list_content_monitor", jSONObject, null, null);
    }

    private final void monitorListCountEqual(boolean z) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i = 0;
        } else {
            i = 1;
        }
        try {
            jSONObject.put("equal", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bro3.bro11", "molicoueq", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ApmAgent.monitorEvent("aweme_browse_record_list_not_equal_browse_count_monitor", jSONObject, null, null);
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

    public void com_ss_android_ugc_aweme_interaction_browserecord_BrowseRecordListDialogFragment__onClick$___twin___(View view) {
        Integer numValueOf;
        if (!NoDoubleClickUtils.isDoubleClick(view) && view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.anp) {
                dismiss();
            } else {
                if (numValueOf.intValue() != R.id.l4__res_0x7f0a51bf) {
                    return;
                }
                DmtToast.makeNeutralToast(getMContext(), R.string.__res_0x7f11b792).show();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(R.style.__res_0x7f12091f);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.dimAmount = 0.0f;
            }
            window.setLayout(-1, -1);
        }
    }

    @Override // X.C114B
    public void onRefreshFailed(Throwable throwable) {
        String aid;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        getMStatusView().showError();
        BrowseRecordViewModel mViewModel = getMViewModel();
        if (mViewModel != null) {
            mViewModel.o = 2;
        }
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        EventBusWrapper.post(new C963780b4v(30, 0L, 0L, Boolean.TRUE, aid, null, null));
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            this.mFragmentStartTime = System.currentTimeMillis();
            return;
        }
        if (this.mFragmentStartTime == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.mFragmentStartTime;
        if (jCurrentTimeMillis < 0) {
            return;
        }
        AnonymousClass1146.LIZIZ(jCurrentTimeMillis, this.mEnterFrom);
        this.mFragmentStartTime = 0L;
    }

    private final void addExtraParams(Aweme aweme) {
        if (C21629519e6.LJJJZ(aweme)) {
            BrowseRecordViewModel mViewModel = getMViewModel();
            if (mViewModel != null) {
                mViewModel.b = MomentService.INSTANCE.LJIIL();
            }
            BrowseRecordViewModel mViewModel2 = getMViewModel();
            if (mViewModel2 != null) {
                mViewModel2.a = 4;
                return;
            }
            return;
        }
        if (C21629519e6.LJIJI(this.mAweme) && MomentService.INSTANCE.LJJI()) {
            BrowseRecordViewModel mViewModel3 = getMViewModel();
            if (mViewModel3 != null) {
                mViewModel3.b = true;
            }
            BrowseRecordViewModel mViewModel4 = getMViewModel();
            if (mViewModel4 == null) {
                return;
            }
            mViewModel4.a = 2;
            return;
        }
        BrowseRecordViewModel mViewModel5 = getMViewModel();
        if (mViewModel5 != null) {
            mViewModel5.b = false;
        }
        BrowseRecordViewModel mViewModel6 = getMViewModel();
        if (mViewModel6 == null) {
            return;
        }
        mViewModel6.a = 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void mobEnterBrowseRecord(java.lang.String r9) {
        /*
            r8 = this;
            r6 = r9
            java.lang.String r1 = "click_label"
            r7 = 0
            if (r6 == 0) goto Ld
            int r0 = r6.hashCode()
            switch(r0) {
                case -1964724130: goto L37;
                case -992841229: goto L40;
                case 109526449: goto L49;
                case 1678336381: goto L55;
                default: goto Ld;
            }
        Ld:
            r5 = r7
        Le:
            r0 = 1
            r8.hasMobEnterWithDifferentAweme = r0
            X.114G r2 = X.C114G.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r8.mAweme
            com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseRecordListDialogParams r0 = r8.getMParams()
            if (r0 == 0) goto L35
            java.lang.String r4 = r0.getBrowseRecordStatus()
        L1f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            if (r0 == 0) goto L27
            java.lang.String r6 = "click_list"
        L27:
            com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseRecordListDialogParams r0 = r8.getMParams()
            if (r0 == 0) goto L31
            java.lang.String r7 = r0.getPreviousPage()
        L31:
            r2.LIZLLL(r3, r4, r5, r6, r7)
            return
        L35:
            r4 = r7
            goto L1f
        L37:
            java.lang.String r0 = "click_tab"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L52
            goto Ld
        L40:
            java.lang.String r0 = "click_interaction_play_tag"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L5c
            goto Ld
        L49:
            java.lang.String r0 = "slide"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L52
            goto Ld
        L52:
            java.lang.String r5 = "comment"
            goto Le
        L55:
            boolean r0 = r6.equals(r1)
            if (r0 != 0) goto L5c
            goto Ld
        L5c:
            com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseRecordListDialogParams r0 = r8.getMParams()
            if (r0 == 0) goto Ld
            java.lang.String r5 = r0.getEnterFrom()
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.browserecord.BrowseRecordListDialogFragment.mobEnterBrowseRecord(java.lang.String):void");
    }

    private final void updateFooterView(long j) {
        int size;
        List<T> list;
        boolean z = true;
        if (C19452010wl.LIZIZ.LJFF().LJIIL(this.mAweme)) {
            getMAdapter().setShowFooter(true);
            return;
        }
        BrowseRecordAdapter mAdapter = getMAdapter();
        if (mAdapter != null && (list = mAdapter.mItems) != 0) {
            size = list.size();
        } else {
            size = 0;
        }
        BrowseRecordListDialogParams mParams = getMParams();
        if (mParams != null && Intrinsics.areEqual(mParams.getNeedResetFooterView(), Boolean.FALSE)) {
            getMAdapter().setShowFooter(true);
            return;
        }
        BrowseRecordAdapter mAdapter2 = getMAdapter();
        if (size >= j) {
            z = false;
        }
        mAdapter2.setShowFooter(z);
    }

    private final void initView(View view) {
        DmtTextView mTitle;
        this.mRootLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k46);
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new WrapLinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(getMAdapter());
        }
        setDisplayCount();
        ImageView mBack = getMBack();
        if (mBack != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mBack, this);
        }
        ImageView mInfo = getMInfo();
        if (mInfo != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mInfo, this);
        }
        ViewGroup viewGroup = this.mRootLayout;
        if (viewGroup instanceof BottomSheetNestedLayout) {
            Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type com.ss.android.ugc.aweme.views.BottomSheetNestedLayout");
            ((BottomSheetNestedLayout) viewGroup).setShowStateChangedListener(new ALambdaS912S0100000_28(this, 178));
        }
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        if (commentServiceLLLL.LJJIJIL(fragmentActivityRequireActivity) && (mTitle = getMTitle()) != null) {
            mTitle.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.TextPrimary));
        }
        initStatusView();
        resetColor();
        resetPadding();
    }

    @Override // X.InterfaceC1057810dWa
    public void onCommentRootChange(CommentRoot<?> commentRoot) {
        Aweme awemeLIZIZ;
        String aid;
        String aid2;
        boolean z;
        long playCount;
        AwemeStatistics statistics;
        String aid3 = null;
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        } else {
            awemeLIZIZ = null;
        }
        this.mAweme = awemeLIZIZ;
        getMAdapter().A = awemeLIZIZ;
        if (awemeLIZIZ != null) {
            aid = awemeLIZIZ.getAid();
        } else {
            aid = null;
        }
        BrowseRecordListDialogParams mParams = getMParams();
        if (mParams != null) {
            aid2 = mParams.getAid();
        } else {
            aid2 = null;
        }
        if (TextUtils.equals(aid, aid2)) {
            return;
        }
        BrowseRecordListDialogParams mParams2 = getMParams();
        if (mParams2 != null) {
            if (awemeLIZIZ != null) {
                aid3 = awemeLIZIZ.getAid();
            }
            mParams2.setAid(aid3);
        }
        BrowseRecordListDialogParams mParams3 = getMParams();
        if (mParams3 != null) {
            if (awemeLIZIZ != null && (statistics = awemeLIZIZ.getStatistics()) != null) {
                playCount = statistics.getPlayCount();
            } else {
                playCount = 0;
            }
            mParams3.setBrowseCount(playCount);
        }
        BrowseRecordListDialogParams mParams4 = getMParams();
        if (mParams4 != null) {
            if (!isMyStory24BrowseRecord() && !isMyMomentBrowseRecord()) {
                z = false;
            } else {
                z = true;
            }
            mParams4.setNeedResetFooterView(Boolean.valueOf(z));
        }
        BrowseRecordListDialogParams mParams5 = getMParams();
        if (mParams5 != null) {
            mParams5.setPlayUvCount(getStory24UvCount());
        }
        ICommentListPageContainer iCommentListPageContainer = this.commentListPageContainer;
        if (iCommentListPageContainer != null) {
            iCommentListPageContainer.Lo(this);
        }
    }

    public static void com_ss_android_ugc_aweme_interaction_browserecord_BrowseRecordListDialogFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(BrowseRecordListDialogFragment browseRecordListDialogFragment, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_interaction_browserecord_BrowseRecordListDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(browseRecordListDialogFragment, view);
        } else {
            OperateMonitor.onClick(view, browseRecordListDialogFragment.getClass().getName());
            com_ss_android_ugc_aweme_interaction_browserecord_BrowseRecordListDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(browseRecordListDialogFragment, view);
        }
    }

    private final boolean isEmptyBrowseCount(long j, long j2) {
        if (!isMyStory24BrowseRecord() && !isMyMomentBrowseRecord()) {
            if (j == 0) {
                return true;
            }
            return false;
        }
        if (j2 == 0) {
            return true;
        }
        return false;
    }

    private final long getPlayUvCount(String str, long j) {
        ConcurrentHashMap<String, Long> concurrentHashMap;
        Long l;
        if (isMomentBrowseRecordDialog()) {
            BrowseRecordViewModel mViewModel = getMViewModel();
            if (mViewModel != null && (concurrentHashMap = mViewModel.f) != null && (l = concurrentHashMap.get(str)) != null) {
                return l.longValue();
            }
            BrowseRecordViewModel mViewModel2 = getMViewModel();
            if (mViewModel2 == null) {
                return j;
            }
            return mViewModel2.e;
        }
        return j;
    }

    @JvmStatic
    public static final void show(FragmentManager fragmentManager, BrowseRecordListDialogParams params) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(params, "params");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("BrowseRecordListDialogFragment");
        if (!(fragmentFindFragmentByTag instanceof BrowseRecordListDialogFragment) || fragmentFindFragmentByTag == null) {
            fragmentFindFragmentByTag = AnonymousClass1148.LIZ(params);
        }
        if (!fragmentFindFragmentByTag.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(fragmentFindFragmentByTag, "BrowseRecordListDialogFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // X.InterfaceC1057810dWa
    public void onCommentPageDismiss(Activity activity, String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        this.isVisibleToUser = false;
        if (getUserVisibleHint() && isVisible() && this.mFragmentStartTime > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.mFragmentStartTime;
            if (jCurrentTimeMillis < 0) {
                return;
            }
            AnonymousClass1146.LIZIZ(jCurrentTimeMillis, this.mEnterFrom);
            this.mFragmentStartTime = 0L;
            this.hasMobEnterWithDifferentAweme = false;
        }
    }

    @Override // X.InterfaceC1057810dWa
    public void onCommentPageShow(Activity activity, Integer num) {
        this.isVisibleToUser = true;
        if (getUserVisibleHint() && isVisible()) {
            this.mFragmentStartTime = System.currentTimeMillis();
        }
        if (num != null && num.intValue() == 3 && this.curDifferentAweme && !this.hasMobEnterWithDifferentAweme) {
            mobEnterBrowseRecord(getMobEnterMethod(this.pageParam));
        }
    }

    public static void com_ss_android_ugc_aweme_interaction_browserecord_BrowseRecordListDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(BrowseRecordListDialogFragment browseRecordListDialogFragment, View view) {
        String simpleName;
        browseRecordListDialogFragment.com_ss_android_ugc_aweme_interaction_browserecord_BrowseRecordListDialogFragment__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(browseRecordListDialogFragment.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bro3.bro11", "com_ss_android_ugc_aweme_interaction_browserecord_BrowseRecordListDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private final void doRefresh(boolean z, boolean z2) {
        String aid;
        long browseCount;
        Integer numValueOf;
        BrowseRecordListDialogParams mParams = getMParams();
        if (mParams != null && (aid = mParams.getAid()) != null) {
            getMAdapter().clearData();
            addExtraParams(this.mAweme);
            BrowseRecordViewModel mViewModel = getMViewModel();
            if (mViewModel != null) {
                BrowseRecordListDialogParams mParams2 = getMParams();
                if (mParams2 != null) {
                    browseCount = mParams2.getBrowseCount();
                } else {
                    browseCount = 0;
                }
                Aweme aweme = this.mAweme;
                if (aweme != null) {
                    numValueOf = Integer.valueOf(aweme.cfItemType);
                } else {
                    numValueOf = null;
                }
                mViewModel.DS(aid, browseCount, numValueOf, 2, Boolean.valueOf(z), 0L, Boolean.valueOf(z2));
            }
        }
        setDisplayCount();
    }

    private final boolean getShouldNotHighLight(String str, List<BrowseItem> list) {
        String uid;
        Integer sourceType;
        if (isMomentBrowseRecordDialog() && !list.isEmpty() && (str == null || str.length() != 0)) {
            User user = list.get(0).getUser();
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            if (Intrinsics.areEqual(str, uid) && ((sourceType = list.get(0).getSourceType()) == null || sourceType.intValue() != 2)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1057810dWa
    public void onPageParamChange(VideoCommentPageParam videoCommentPageParam, boolean z) {
        LifecycleOwner lifecycleOwnerRy;
        Integer numValueOf;
        BrowseRecordTopFloatHolder.Params params;
        Map<String, Object> extra;
        this.pageParam = videoCommentPageParam;
        this.curDifferentAweme = z;
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        ICommentListPageContainer iCommentListPageContainer = this.commentListPageContainer;
        if (iCommentListPageContainer != null) {
            lifecycleOwnerRy = iCommentListPageContainer.Ry();
        } else {
            lifecycleOwnerRy = null;
        }
        InterfaceC1053180dP7 interfaceC1053180dP7 = (InterfaceC1053180dP7) commentServiceLLLL.LLLILZJ(InterfaceC1053180dP7.class, lifecycleOwnerRy);
        if (interfaceC1053180dP7 != null) {
            numValueOf = Integer.valueOf(interfaceC1053180dP7.Hg());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == 3) {
            mobBrowseRecordListShow();
        }
        if (!z) {
            if (videoCommentPageParam != null && (extra = videoCommentPageParam.getExtra()) != null && Intrinsics.areEqual(extra.get("should_send_mob_when_same_aweme"), (Object) 3)) {
                mobEnterBrowseRecord(getMobEnterMethod(videoCommentPageParam));
            }
            if (numValueOf != null && numValueOf.intValue() == 3 && (params = this.topFloatBarParams) != null) {
                mobTopFloatBarShow(params);
            }
            if (calculateNeedFetch()) {
                doRefresh$default(this, true, false, 2, null);
                return;
            }
            return;
        }
        doRefresh$default(this, calculateNeedFetch(), false, 2, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        boolean zIsStory;
        String strReplace$default;
        String insertUserList;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.mRecyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rou);
        BrowseRecordListDialogParams mParams = getMParams();
        if (mParams != null) {
            zIsStory = mParams.isStory();
        } else {
            zIsStory = false;
        }
        this.isStory = zIsStory;
        BrowseRecordViewModel mViewModel = getMViewModel();
        if (mViewModel != null) {
            BrowseRecordListDialogParams mParams2 = getMParams();
            if (mParams2 == null || (insertUserList = mParams2.getInsertUserList()) == null || (strReplace$default = StringsKt__StringsJVMKt.replace$default(insertUserList, " ", "", false, 4, (Object) null)) == null) {
                strReplace$default = "";
            }
            mViewModel.n = strReplace$default;
        }
        initUserActiveViewModel();
        initView(view);
        doRefresh$default(this, false, false, 3, null);
        EventBusWrapper.register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (isDialogStyle()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1061, viewGroup, false);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1062, viewGroup, false);
    }

    private final void updateBrowseCount(String str, long j, long j2) {
        if (j > 0) {
            BrowseRecordListDialogParams mParams = getMParams();
            if (mParams != null) {
                mParams.setBrowseCount(j);
            }
            BrowseRecordListDialogParams mParams2 = getMParams();
            if (mParams2 != null) {
                mParams2.setPlayUvCount(j2);
            }
            ICommentListPageContainer iCommentListPageContainer = this.commentListPageContainer;
            if (iCommentListPageContainer != null) {
                iCommentListPageContainer.Lo(this);
            }
            C114A c114a = this.mBrowseRecordListListener;
            if (c114a != null) {
                c114a.LIZIZ(j, getPlayUvCount(str, j2));
            }
        }
    }

    private final void resetUnauthorizedPanelColor(TextView textView, TextView textView2, ImageView imageView) {
        if (isLightOrDarkMode()) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appContextManager.getApplicationContext(), R.color.TextPrimary));
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appContextManager.getApplicationContext(), R.color.__res_0x7f060198));
            imageView.setImageDrawable(ContextCompat.getDrawable(appContextManager.getApplicationContext(), R.drawable.__res_0x7f081e24));
            return;
        }
        if (!isConstDarkMode()) {
            return;
        }
        AppContextManager appContextManager2 = AppContextManager.INSTANCE;
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appContextManager2.getApplicationContext(), R.color.__res_0x7f060095));
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appContextManager2.getApplicationContext(), R.color.__res_0x7f060097));
        imageView.setImageDrawable(ContextCompat.getDrawable(appContextManager2.getApplicationContext(), R.drawable.__res_0x7f081e25));
    }

    public static /* synthetic */ void doRefresh$default(BrowseRecordListDialogFragment browseRecordListDialogFragment, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        browseRecordListDialogFragment.doRefresh(z, z2);
    }

    @Override // X.C114B
    public void onLoadMoreResult(List<BrowseItem> list, boolean z, boolean z2, long j, long j2, String str) {
        String secUid;
        BrowseRecordAdapterItem browseRecordAdapterItem;
        Integer sourceType;
        Intrinsics.checkNotNullParameter(list, "list");
        updateBrowseCount(str, j, j2);
        BrowseRecordAdapter mAdapter = getMAdapter();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (BrowseItem browseItem : list) {
            if (isShouldDistinguishDiggHolder() && (sourceType = browseItem.getSourceType()) != null && sourceType.intValue() == 2) {
                browseRecordAdapterItem = new BrowseRecordAdapterItem(2, browseItem, null, null);
            } else {
                browseRecordAdapterItem = new BrowseRecordAdapterItem(0, browseItem, null, null);
            }
            arrayList.add(browseRecordAdapterItem);
        }
        mAdapter.addData(arrayList);
        IUserActiveViewModel iUserActiveViewModel = this.mUserActiveStatusViewModel;
        if (iUserActiveViewModel != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((BrowseItem) it.next()).getUser());
            }
            iUserActiveViewModel.l80(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2), UserActiveFetchScene.SHARE_PULL, 1);
        }
        IExternalExperimentService experimentService = IMProxy.get().getExperimentService();
        List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf("light_interaction_reverse_receiver");
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            User user = ((BrowseItem) it2.next()).getUser();
            if (user != null && (secUid = user.getSecUid()) != null) {
                arrayList3.add(secUid);
            }
        }
        experimentService.LJJLIIIJ(listListOf, arrayList3);
        if (!z2 && !isDialogStyle()) {
            getMAdapter().LLLLLLLLLL();
            updateFooterView(j2);
        } else {
            getMAdapter().resetLoadMoreState();
        }
    }

    @Override // X.C114B
    public void onRefreshResult(String str, List<BrowseItem> list, long j, boolean z, boolean z2, long j2, long j3, int i, Integer num) throws JSONException {
        String aid;
        boolean z3;
        int i2;
        String browseRecordStatus;
        LifecycleOwner lifecycleOwnerRy;
        String aid2;
        String browseRecordStatus2;
        String browseRecordStatus3;
        int i3;
        int i4;
        String insertUserList;
        String strV20;
        LifecycleOwner lifecycleOwnerRy2;
        String browseRecordStatus4;
        String aid3;
        String browseRecordStatus5;
        String secUid;
        BrowseRecordAdapterItem browseRecordAdapterItem;
        Integer sourceType;
        String enterFrom;
        LifecycleOwner lifecycleOwnerRy3;
        Integer numValueOf;
        BrowseRecordListDialogParams mParams;
        int browseCount;
        boolean z4;
        Object tag;
        String enterFrom2;
        DmtTextView mTitle;
        int i5;
        int i6;
        BrowseRecordViewModel mViewModel;
        Intrinsics.checkNotNullParameter(list, "list");
        BrowseRecordListDialogParams mParams2 = getMParams();
        String browseRecordStatus6 = null;
        if (mParams2 != null) {
            aid = mParams2.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(str, aid)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRefreshResult aid:");
            sb.append(str);
            sb.append(" != mAweme?.aid:");
            BrowseRecordListDialogParams mParams3 = getMParams();
            if (mParams3 != null) {
                browseRecordStatus6 = mParams3.getAid();
            }
            sb.append(browseRecordStatus6);
            CrashlyticsWrapper.log(6, "BrowseRecordListDialogFragment", StringBuilderCache.release(sb));
            return;
        }
        getMStatusView().reset();
        if (showPermissionCard()) {
            getMStatusView().showError2();
            BrowseRecordViewModel mViewModel2 = getMViewModel();
            if (mViewModel2 != null && (((i6 = mViewModel2.a) == 1 || i6 == 2) && (mViewModel = getMViewModel()) != null)) {
                mViewModel.o = -1;
            }
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                if (enableCommentMultiScreenOpt()) {
                    i5 = 4;
                } else {
                    i5 = 8;
                }
                recyclerView.setVisibility(i5);
            }
            DmtTextView mTitle2 = getMTitle();
            if (mTitle2 != null) {
                tag = mTitle2.getTag();
            } else {
                tag = null;
            }
            if (Intrinsics.areEqual(tag, "mutual") && (mTitle = getMTitle()) != null) {
                mTitle.setVisibility(8);
            }
            BrowseRecordListDialogParams mParams4 = getMParams();
            if (mParams4 != null) {
                enterFrom2 = mParams4.getEnterFrom();
            } else {
                enterFrom2 = null;
            }
            AnonymousClass1146.LIZ(transformEnterFrom(enterFrom2), "show", "");
            String str2 = this.mEnterFrom;
            String content = getMContent();
            Intrinsics.checkNotNullParameter(content, "content");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("event_type", "impression");
            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
            eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, content);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("videoplay_history_popups", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.browserecord.utils.BrowseRecordStatistics", "com.ss.android.ugc.aweme.interaction.browserecord.utils.BrowseRecordStatistics", "mobAuthBrowseRecordShow", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
            logDebug("onRefreshResult no browse record permission");
            this.topFloatBarParams = null;
            return;
        }
        setDisplayCount();
        if (j > this.mMaxExpireTime) {
            z3 = true;
        } else {
            z3 = false;
        }
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        long browseCount2 = 0;
        if (!z3 && ((mParams = getMParams()) == null || mParams.getBrowseCount() <= 20)) {
            BrowseRecordListDialogParams mParams5 = getMParams();
            if (mParams5 != null) {
                browseCount = (int) mParams5.getBrowseCount();
            } else {
                browseCount = 0;
            }
            if (browseCount == list.size()) {
                z4 = true;
            } else {
                z4 = false;
            }
            monitorListCountEqual(z4);
        }
        if (!z3) {
            if (judgeFromBrowseCount(j3) && !list.isEmpty()) {
                BrowseRecordListDialogParams mParams6 = getMParams();
                if (mParams6 != null) {
                    mParams6.setBrowseRecordStatus("with_viewer");
                }
                BrowseRecordViewModel mViewModel3 = getMViewModel();
                if (mViewModel3 != null) {
                    mViewModel3.o = 0;
                }
                BrowseRecordAdapter mAdapter = getMAdapter();
                BrowseRecordListDialogParams mParams7 = getMParams();
                if (mParams7 != null) {
                    insertUserList = mParams7.getInsertUserList();
                } else {
                    insertUserList = null;
                }
                mAdapter.C = getShouldNotHighLight(insertUserList, list);
                BrowseRecordViewModel mViewModel4 = getMViewModel();
                if (mViewModel4 != null) {
                    strV20 = mViewModel4.V20(str);
                } else {
                    strV20 = null;
                }
                getMAdapter().D = strV20;
                ArrayList arrayList = new ArrayList();
                int i7 = BrowseRecordTopFloatHolder.g;
                if (C941050aUG.LIZ(i, str)) {
                    BrowseRecordListDialogParams mParams8 = getMParams();
                    if (mParams8 != null) {
                        enterFrom = mParams8.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    BrowseRecordTopFloatHolder.Params params = new BrowseRecordTopFloatHolder.Params(str, i, enterFrom);
                    this.topFloatBarParams = params;
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                    ICommentListPageContainer iCommentListPageContainer = this.commentListPageContainer;
                    if (iCommentListPageContainer != null) {
                        lifecycleOwnerRy3 = iCommentListPageContainer.Ry();
                    } else {
                        lifecycleOwnerRy3 = null;
                    }
                    InterfaceC1053180dP7 interfaceC1053180dP7 = (InterfaceC1053180dP7) commentServiceLLLL.LLLILZJ(InterfaceC1053180dP7.class, lifecycleOwnerRy3);
                    if (interfaceC1053180dP7 != null && (numValueOf = Integer.valueOf(interfaceC1053180dP7.Hg())) != null && numValueOf.intValue() == 3 && num != null && num.intValue() == 2) {
                        mobTopFloatBarShow(params);
                    }
                    arrayList.add(new BrowseRecordAdapterItem(3, null, null, params));
                } else {
                    this.topFloatBarParams = null;
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (BrowseItem browseItem : list) {
                    if (isShouldDistinguishDiggHolder() && (sourceType = browseItem.getSourceType()) != null && sourceType.intValue() == 2) {
                        browseRecordAdapterItem = new BrowseRecordAdapterItem(2, browseItem, null, null);
                    } else {
                        browseRecordAdapterItem = new BrowseRecordAdapterItem(0, browseItem, null, null);
                    }
                    arrayList2.add(browseRecordAdapterItem);
                }
                arrayList.addAll(arrayList2);
                getMAdapter().setData(arrayList);
                IUserActiveViewModel iUserActiveViewModel = this.mUserActiveStatusViewModel;
                if (iUserActiveViewModel != null) {
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(((BrowseItem) it.next()).getUser());
                    }
                    iUserActiveViewModel.l80(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3), UserActiveFetchScene.SHARE_PULL, 0);
                }
                IExternalExperimentService experimentService = IMProxy.get().getExperimentService();
                List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf("light_interaction_reverse_receiver");
                ArrayList arrayList4 = new ArrayList();
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    User user = ((BrowseItem) it2.next()).getUser();
                    if (user != null && (secUid = user.getSecUid()) != null) {
                        arrayList4.add(secUid);
                    }
                }
                experimentService.LJJLIIIJ(listListOf, arrayList4);
                if (!z) {
                    getMAdapter().LLLLLLLLLL();
                    updateFooterView(j3);
                } else {
                    getMAdapter().resetLoadMoreState();
                }
                monitorEmptyStatus(false);
                CommentService.LIZ.getClass();
                CommentService commentServiceLLLL2 = CommentServiceImpl.LLLL();
                ICommentListPageContainer iCommentListPageContainer2 = this.commentListPageContainer;
                if (iCommentListPageContainer2 != null) {
                    lifecycleOwnerRy2 = iCommentListPageContainer2.Ry();
                } else {
                    lifecycleOwnerRy2 = null;
                }
                InterfaceC1057080dVP interfaceC1057080dVP = (InterfaceC1057080dVP) commentServiceLLLL2.LLLILZJ(InterfaceC1057080dVP.class, lifecycleOwnerRy2);
                if (interfaceC1057080dVP != null) {
                    BrowseRecordListDialogParams mParams9 = getMParams();
                    if (mParams9 != null) {
                        browseRecordStatus5 = mParams9.getBrowseRecordStatus();
                    } else {
                        browseRecordStatus5 = null;
                    }
                    interfaceC1057080dVP.J20(browseRecordStatus5);
                }
                updateBrowseCount(str, j2, j3);
                C114A c114a = this.mBrowseRecordListListener;
                if (c114a != null) {
                    c114a.LIZJ(Boolean.valueOf(z3), list);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onRefreshResult browseRecordStatus ");
                BrowseRecordListDialogParams mParams10 = getMParams();
                if (mParams10 != null) {
                    browseRecordStatus4 = mParams10.getBrowseRecordStatus();
                } else {
                    browseRecordStatus4 = null;
                }
                sb2.append(browseRecordStatus4);
                logDebug(StringBuilderCache.release(sb2));
                Aweme aweme = this.mAweme;
                if (aweme != null) {
                    aid3 = aweme.getAid();
                } else {
                    aid3 = null;
                }
                BrowseRecordListDialogParams mParams11 = getMParams();
                if (mParams11 != null) {
                    browseRecordStatus6 = mParams11.getBrowseRecordStatus();
                }
                EventBusWrapper.post(new C963780b4v(32, j2, j3, null, aid3, browseRecordStatus6, list));
                return;
            }
            BrowseRecordViewModel mViewModel5 = getMViewModel();
            if (mViewModel5 != null) {
                mViewModel5.o = 2;
            }
            if (judgeFromBrowseCount(j3) && list.isEmpty()) {
                BrowseRecordListDialogParams mParams12 = getMParams();
                if (mParams12 != null) {
                    mParams12.setBrowseRecordStatus("no_visible_viewer");
                }
                RecyclerView recyclerView3 = this.mRecyclerView;
                if (recyclerView3 != null) {
                    if (enableCommentMultiScreenOpt()) {
                        i4 = 4;
                    } else {
                        i4 = 8;
                    }
                    recyclerView3.setVisibility(i4);
                }
                DmtTextView dmtTextView = this.mEmptyView;
                if (dmtTextView != null) {
                    dmtTextView.setText(C3049010a.LIZ());
                }
                getMStatusView().showEmpty();
                monitorEmptyStatus(true);
            } else {
                BrowseRecordListDialogParams mParams13 = getMParams();
                if (mParams13 != null) {
                    browseCount2 = mParams13.getBrowseCount();
                }
                if (isEmptyBrowseCount(browseCount2, j3)) {
                    BrowseRecordListDialogParams mParams14 = getMParams();
                    if (mParams14 != null) {
                        mParams14.setBrowseRecordStatus("no_viewer");
                    }
                    RecyclerView recyclerView4 = this.mRecyclerView;
                    if (recyclerView4 != null) {
                        if (enableCommentMultiScreenOpt()) {
                            i3 = 4;
                        } else {
                            i3 = 8;
                        }
                        recyclerView4.setVisibility(i3);
                    }
                    DmtTextView dmtTextView2 = this.mEmptyView;
                    if (dmtTextView2 != null) {
                        dmtTextView2.setText(C3049010a.LIZ());
                    }
                    getMStatusView().showEmpty();
                    monitorEmptyStatus(true);
                }
            }
        } else {
            BrowseRecordViewModel mViewModel6 = getMViewModel();
            if (mViewModel6 != null) {
                mViewModel6.o = 1;
            }
            BrowseRecordListDialogParams mParams15 = getMParams();
            if (mParams15 != null) {
                mParams15.setBrowseRecordStatus("expire");
            }
            RecyclerView recyclerView5 = this.mRecyclerView;
            if (recyclerView5 != null) {
                if (enableCommentMultiScreenOpt()) {
                    i2 = 4;
                } else {
                    i2 = 8;
                }
                recyclerView5.setVisibility(i2);
            }
            DmtTextView dmtTextView3 = this.mEmptyView;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(getExpireTime());
            }
            getMStatusView().showEmpty();
            monitorEmptyStatus(true);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onRefreshResult browseRecordStatus ");
        BrowseRecordListDialogParams mParams16 = getMParams();
        if (mParams16 != null) {
            browseRecordStatus = mParams16.getBrowseRecordStatus();
        } else {
            browseRecordStatus = null;
        }
        sb3.append(browseRecordStatus);
        logDebug(StringBuilderCache.release(sb3));
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL3 = CommentServiceImpl.LLLL();
        ICommentListPageContainer iCommentListPageContainer3 = this.commentListPageContainer;
        if (iCommentListPageContainer3 != null) {
            lifecycleOwnerRy = iCommentListPageContainer3.Ry();
        } else {
            lifecycleOwnerRy = null;
        }
        InterfaceC1057080dVP interfaceC1057080dVP2 = (InterfaceC1057080dVP) commentServiceLLLL3.LLLILZJ(InterfaceC1057080dVP.class, lifecycleOwnerRy);
        if (interfaceC1057080dVP2 != null) {
            BrowseRecordListDialogParams mParams17 = getMParams();
            if (mParams17 != null) {
                browseRecordStatus3 = mParams17.getBrowseRecordStatus();
            } else {
                browseRecordStatus3 = null;
            }
            interfaceC1057080dVP2.J20(browseRecordStatus3);
        }
        C114A c114a2 = this.mBrowseRecordListListener;
        if (c114a2 != null) {
            BrowseRecordListDialogParams mParams18 = getMParams();
            if (mParams18 != null) {
                browseRecordStatus2 = mParams18.getBrowseRecordStatus();
            } else {
                browseRecordStatus2 = null;
            }
            c114a2.LIZ(browseRecordStatus2);
        }
        C114A c114a3 = this.mBrowseRecordListListener;
        if (c114a3 != null) {
            c114a3.LIZIZ(j2, getPlayUvCount(str, j3));
        }
        C114A c114a4 = this.mBrowseRecordListListener;
        if (c114a4 != null) {
            c114a4.LIZJ(Boolean.valueOf(z3), CollectionsKt__CollectionsKt.emptyList());
        }
        Aweme aweme2 = this.mAweme;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        BrowseRecordListDialogParams mParams19 = getMParams();
        if (mParams19 != null) {
            browseRecordStatus6 = mParams19.getBrowseRecordStatus();
        }
        EventBusWrapper.post(new C963780b4v(32, j2, j3, null, aid2, browseRecordStatus6, listEmptyList));
        this.topFloatBarParams = null;
    }
}
