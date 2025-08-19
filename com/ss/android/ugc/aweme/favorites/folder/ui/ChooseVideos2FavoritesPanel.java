package com.ss.android.ugc.aweme.favorites.folder.ui;

import X.AbstractC1023460cdB;
import X.C083W;
import X.C0XH9;
import X.C1090930eO0;
import X.C10G5;
import X.C10GE;
import X.C10GH;
import X.C10H7;
import X.C10IV;
import X.C1308404xT;
import X.C1315180kDh;
import X.C19252910Ds;
import X.C19270310Kk;
import X.C21012084x;
import X.C21629419e5;
import X.C2258008mF;
import X.C562600LvD;
import X.InterfaceC1017920cUF;
import X.InterfaceC1023630cdS;
import X.InterfaceC1477705jg;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS118S0100000_31;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.titlebar.DuxTextTitleBar;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.experiment.ProfileCollectLargeFontModeExp;
import com.ss.android.ugc.aweme.favorites.exp.FavoritesOptBySocialExp;
import com.ss.android.ugc.aweme.favorites.folder.FavoritesExternalKt;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesApiWrapper;
import com.ss.android.ugc.aweme.favorites.folder.step.StepChooseVideos2Favorites;
import com.ss.android.ugc.aweme.favorites.folder.ui.ChooseVideos2FavoritesPanel;
import com.ss.android.ugc.aweme.favorites.ui.FavoritesVideoListAdapter;
import com.ss.android.ugc.aweme.favorites.ui.video.ActionsOnFavoritesVideos;
import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxRevisitLayoutStyleExp;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.o.c2feed.core.WrapStaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.profile.adapter.AmeDecoration2Staggered;
import com.ss.android.ugc.aweme.profile.experiment.ProfileCoverDiggTintExp;
import com.ss.android.ugc.aweme.profile.ui.view.ProfileSerialGradientView;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS475S0000000_13;
import kotlin.jvm.internal.ALambdaS261S0300000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class ChooseVideos2FavoritesPanel extends BottomSheetDialogFragment implements C0XH9<Aweme>, InterfaceC1023630cdS<Aweme>, InterfaceC1017920cUF {
    public static final C10H7 Companion = new Object() { // from class: X.10H7
    };
    public FavoritesVideoListAdapter adapter;
    public Function3<? super Dialog, ? super Integer, ? super FavoritesFolderInfo, Unit> callback;
    public ConstraintLayout containerView;
    public FavoritesFolderInfo currentFolderInfo;
    public final Lazy desiredPanelHeight$delegate;
    public boolean displayResumeAnimation;
    public ProfileSerialGradientView gradientView;
    public boolean hasMore;
    public boolean isWaterfallLayout;
    public RecyclerView listView;
    public boolean needRefresh;
    public final C10IV onVideoCheckboxClickListener;
    public final InterfaceC1477705jg onVideoClickListener;
    public BaseListPresenter<AbstractC1023460cdB<Aweme, List<Aweme>>> presenter;
    public DmtStatusView statusView;
    public DuxTextTitleBar titleBar;
    public final Lazy videoListViewModel$delegate;

    public static void androidx_recyclerview_widget_RecyclerView_fork_by_sceneContext_setId(RecyclerView recyclerView, int i) {
        recyclerView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(recyclerView, "com.ss.android.ugc.aweme.favorites.folder.ui.ChooseVideos2FavoritesPanel.createListContentView()");
    }

    @Override // X.InterfaceC1023630cdS
    public /* bridge */ /* synthetic */ void onDelete(C083W c083w) {
    }

    @Override // X.InterfaceC1023630cdS
    public /* bridge */ /* synthetic */ void onItemChanged(int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public /* bridge */ /* synthetic */ void onItemDeletedNew(int i, String str) {
    }

    @Override // X.InterfaceC1023630cdS
    public /* bridge */ /* synthetic */ boolean onItemInsertedNew(C21012084x<Aweme> c21012084x) {
        return false;
    }

    @Override // X.C0XH9
    public void onLoadLatestResult(List<Aweme> list, boolean z) {
    }

    @Override // X.C0XH9
    public void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public void showLoadLatestLoading() {
    }

    public final Function3<Dialog, Integer, FavoritesFolderInfo, Unit> getCallback() {
        return this.callback;
    }

    @Override // X.InterfaceC1017920cUF
    public boolean hasMore() {
        return this.hasMore;
    }

    @Override // X.InterfaceC1017920cUF
    public void preload() {
        loadMore();
    }

    public ChooseVideos2FavoritesPanel() {
        this(AFLambdaS475S0000000_13.get$arr$(0));
    }

    private final int getDesiredPanelHeight() {
        return ((Number) this.desiredPanelHeight$delegate.getValue()).intValue();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0olA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        super/*androidx.fragment.app.DialogFragment*/.dismiss();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.fol29.ui.ChooseVideos2FavoritesPanel$dismiss$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final C10G5 getVideoListViewModel() {
        return (C10G5) this.videoListViewModel$delegate.getValue();
    }

    @Override // X.C0XH9
    public void showLoading() {
        DmtStatusView dmtStatusView = this.statusView;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        dmtStatusView.showLoading();
    }

    private final void loadMore() {
        BaseListPresenter<AbstractC1023460cdB<Aweme, List<Aweme>>> baseListPresenter = this.presenter;
        if (baseListPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            baseListPresenter = null;
        }
        baseListPresenter.sendRequest(4);
    }

    private final void refreshData() {
        BaseListPresenter<AbstractC1023460cdB<Aweme, List<Aweme>>> baseListPresenter = this.presenter;
        if (baseListPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            baseListPresenter = null;
        }
        baseListPresenter.sendRequest(1);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        FavoritesVideoListAdapter favoritesVideoListAdapter = this.adapter;
        if (favoritesVideoListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            favoritesVideoListAdapter = null;
        }
        favoritesVideoListAdapter.onDestroy();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        FavoritesVideoListAdapter favoritesVideoListAdapter = this.adapter;
        if (favoritesVideoListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            favoritesVideoListAdapter = null;
        }
        favoritesVideoListAdapter.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        Window window;
        super.onResume();
        if (this.displayResumeAnimation) {
            this.displayResumeAnimation = false;
            return;
        }
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setWindowAnimations(-1);
    }

    @Override // X.C0XH9
    public void showLoadMoreLoading() {
        if (getView() == null) {
            return;
        }
        FavoritesVideoListAdapter favoritesVideoListAdapter = this.adapter;
        if (favoritesVideoListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            favoritesVideoListAdapter = null;
        }
        favoritesVideoListAdapter.showLoadMoreLoading();
    }

    @Override // X.C0XH9
    public void showLoadEmpty() {
        if (getVideoListViewModel().f) {
            loadMore();
            return;
        }
        DmtStatusView dmtStatusView = this.statusView;
        RecyclerView recyclerView = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        dmtStatusView.setVisibility(0);
        DmtStatusView dmtStatusView2 = this.statusView;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView2 = null;
        }
        dmtStatusView2.showEmpty();
        RecyclerView recyclerView2 = this.listView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listView");
        } else {
            recyclerView = recyclerView2;
        }
        recyclerView.setVisibility(4);
    }

    public final void onEnterClick() {
        FavoritesFolderInfo favoritesFolderInfo = this.currentFolderInfo;
        if (favoritesFolderInfo == null) {
            return;
        }
        List<String> listLJIILL = C10G5.LJIILL(getVideoListViewModel());
        DmtStatusView dmtStatusView = null;
        if (listLJIILL.isEmpty()) {
            this.callback.invoke(getDialog(), 0, null);
            return;
        }
        C10GE c10geLIZ = C19252910Ds.LIZ();
        c10geLIZ.getClass();
        c10geLIZ.LIZLLL = listLJIILL;
        DmtStatusView dmtStatusView2 = this.statusView;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView = dmtStatusView2;
        }
        dmtStatusView.showLoading();
        FavoritesApiWrapper.LJI(true, favoritesFolderInfo).subscribe(new AConsumerS118S0100000_31((Function1) new ALambdaS261S0300000_38(this, (ChooseVideos2FavoritesPanel) favoritesFolderInfo, (FavoritesFolderInfo) listLJIILL, (List<String>) 7), 20), new AConsumerS118S0100000_31((Function1) new ALambdaS922S0100000_38(this, 312), 20));
    }

    public final void tryRefreshList() {
        if (getView() == null) {
            return;
        }
        Context activity = getActivity();
        if (activity == null) {
            activity = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (!NetworkUtils.isNetworkAvailable(activity)) {
            if (!this.needRefresh) {
                Context activity2 = getActivity();
                if (activity2 == null) {
                    activity2 = AppContextManager.INSTANCE.getApplicationContext();
                }
                DuxToast.showText(activity2, R.string.network_unavailable);
            }
            this.needRefresh = true;
            return;
        }
        this.needRefresh = false;
        DmtStatusView dmtStatusView = this.statusView;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        dmtStatusView.showLoading();
        refreshData();
    }

    @Override // X.InterfaceC1023630cdS
    public void onItemDeletedWithPosition(int i) {
        onItemDeleted(i);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    public final void setCallback(Function3<? super Dialog, ? super Integer, ? super FavoritesFolderInfo, Unit> function3) {
        Intrinsics.checkNotNullParameter(function3, "<set-?>");
        this.callback = function3;
    }

    @Override // X.C0XH9
    public void showLoadMoreError(Exception exc) {
        FavoritesVideoListAdapter favoritesVideoListAdapter = this.adapter;
        if (favoritesVideoListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            favoritesVideoListAdapter = null;
        }
        favoritesVideoListAdapter.showLoadMoreError();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        this.isWaterfallLayout = JxRevisitLayoutStyleExp.LIZ();
        return new BottomSheetDialog(requireContext(), getTheme()) { // from class: com.ss.android.ugc.aweme.favorites.folder.ui.ChooseVideos2FavoritesPanel.onCreateDialog.1
            @Override // android.app.Dialog
            public void onBackPressed() {
                ChooseVideos2FavoritesPanel chooseVideos2FavoritesPanel = ChooseVideos2FavoritesPanel.this;
                chooseVideos2FavoritesPanel.callback.invoke(chooseVideos2FavoritesPanel.getDialog(), 2, null);
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
            public void onCreate(Bundle bundle2) {
                View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
                Window window;
                super.onCreate(bundle2);
                if (!C19252910Ds.LIZ().LJIILIIL && (window = getWindow()) != null) {
                    window.setDimAmount(0.0f);
                }
                ChooseVideos2FavoritesPanel.this.configBottomSheetBehavior(getWindow());
                Window window2 = getWindow();
                if (window2 != null) {
                    C1090930eO0.LIZ(window2, -1);
                }
                Dialog dialog = ChooseVideos2FavoritesPanel.this.getDialog();
                if (dialog != null) {
                    dialog.setCanceledOnTouchOutside(false);
                }
                Window window3 = getWindow();
                if (window3 != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window3, R.id.v9__res_0x7f0a9185)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, new ACListenerS40S0100000_2(ChooseVideos2FavoritesPanel.this, 2014));
                }
            }
        };
    }

    @Override // X.C0XH9
    public void showLoadError(Exception exc) {
        if (getView() == null) {
            return;
        }
        DmtStatusView dmtStatusView = this.statusView;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        dmtStatusView.showError();
        this.needRefresh = true;
    }

    public ChooseVideos2FavoritesPanel(Function3<? super Dialog, ? super Integer, ? super FavoritesFolderInfo, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        this.needRefresh = true;
        this.hasMore = true;
        this.displayResumeAnimation = true;
        this.videoListViewModel$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(259));
        this.onVideoClickListener = new InterfaceC1477705jg() { // from class: X.10H6
            @Override // X.InterfaceC1477705jg
            public final /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i) {
            }

            @Override // X.InterfaceC1477705jg
            public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i) {
            }

            @Override // X.InterfaceC1477705jg
            public final void onClick(View view, Aweme aweme, String str) {
                this.a.onVideoClicked(view, aweme, str);
            }
        };
        this.onVideoCheckboxClickListener = new C10IV() { // from class: X.10H4
            @Override // X.C10IV
            public final void LIZ(boolean z) {
                int iIntValue;
                Integer value = this.LIZ.getVideoListViewModel().b.getValue();
                if (value != null) {
                    iIntValue = value.intValue();
                } else {
                    iIntValue = 0;
                }
                if (z) {
                    iIntValue++;
                } else if (iIntValue > 0) {
                    iIntValue--;
                }
                this.LIZ.getVideoListViewModel().b.setValue(Integer.valueOf(iIntValue));
            }
        };
        this.desiredPanelHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 223));
    }

    @Override // X.InterfaceC1017920cUF
    public void handleHasMore(boolean z) {
        FavoritesVideoListAdapter favoritesVideoListAdapter = this.adapter;
        FavoritesVideoListAdapter favoritesVideoListAdapter2 = null;
        if (favoritesVideoListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            favoritesVideoListAdapter = null;
        }
        favoritesVideoListAdapter.N = z;
        if (!z) {
            FavoritesVideoListAdapter favoritesVideoListAdapter3 = this.adapter;
            if (favoritesVideoListAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                favoritesVideoListAdapter3 = null;
            }
            favoritesVideoListAdapter3.o = null;
            FavoritesVideoListAdapter favoritesVideoListAdapter4 = this.adapter;
            if (favoritesVideoListAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                favoritesVideoListAdapter4 = null;
            }
            favoritesVideoListAdapter4.setShowFooter(true);
            FavoritesVideoListAdapter favoritesVideoListAdapter5 = this.adapter;
            if (favoritesVideoListAdapter5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                favoritesVideoListAdapter2 = favoritesVideoListAdapter5;
            }
            favoritesVideoListAdapter2.LLLLLLLLLL();
        }
    }

    @Override // X.InterfaceC1023630cdS
    public void onItemDeleted(int i) {
        if (getView() == null) {
            return;
        }
        FavoritesVideoListAdapter favoritesVideoListAdapter = this.adapter;
        if (favoritesVideoListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            favoritesVideoListAdapter = null;
        }
        favoritesVideoListAdapter.notifyItemRemoved(i);
        FavoritesVideoListAdapter favoritesVideoListAdapter2 = this.adapter;
        if (favoritesVideoListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            favoritesVideoListAdapter2 = null;
        }
        if (favoritesVideoListAdapter2.getBasicItemCount() == 0) {
            DmtStatusView dmtStatusView = this.statusView;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView = null;
            }
            dmtStatusView.showEmpty();
            updateBackground(true);
        }
    }

    private final void initRecyclerView(RecyclerView recyclerView) {
        if (this.isWaterfallLayout) {
            recyclerView.setLayoutManager(new WrapStaggeredGridLayoutManager(2, 1));
            recyclerView.addItemDecoration(new AmeDecoration2Staggered());
            recyclerView.addItemDecoration(C19270310Kk.LIZIZ.LJJIJL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 1.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        } else {
            recyclerView.setLayoutManager(new WrapGridLayoutManager(getContext(), 3, 0));
            recyclerView.addItemDecoration(C19270310Kk.LIZIZ.LJJIJL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 1.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        }
    }

    private final void updateBackground(boolean z) {
        if (!TiktokSkinHelper.isNightMode() && this.isWaterfallLayout) {
            View view = null;
            if (z) {
                ConstraintLayout constraintLayout = this.containerView;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("containerView");
                    constraintLayout = null;
                }
                constraintLayout.setBackgroundColor(0);
                ProfileSerialGradientView profileSerialGradientView = this.gradientView;
                if (profileSerialGradientView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("gradientView");
                } else {
                    view = profileSerialGradientView;
                }
                ViewExtensionsKt.makeGone(view);
                return;
            }
            ProfileSerialGradientView profileSerialGradientView2 = this.gradientView;
            if (profileSerialGradientView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gradientView");
                profileSerialGradientView2 = null;
            }
            ViewExtensionsKt.LJIIIIZZ(profileSerialGradientView2);
            ConstraintLayout constraintLayout2 = this.containerView;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerView");
            } else {
                view = constraintLayout2;
            }
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f061629));
        }
    }

    @Subscribe(sticky = true)
    public final void onVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (ProfileCoverDiggTintExp.LIZ() && event.LIZ == 13) {
            Object obj = event.LIZIZ;
            FavoritesVideoListAdapter favoritesVideoListAdapter = null;
            if ((obj instanceof String) && obj != null) {
                FavoritesVideoListAdapter favoritesVideoListAdapter2 = this.adapter;
                if (favoritesVideoListAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    favoritesVideoListAdapter2 = null;
                }
                List<T> list = favoritesVideoListAdapter2.mItems;
                Intrinsics.checkNotNullExpressionValue(list, "getData(...)");
                for (Object obj2 : list) {
                    if (Intrinsics.areEqual(((Aweme) obj2).getAid(), obj)) {
                        if (obj2 != null) {
                            FavoritesVideoListAdapter favoritesVideoListAdapter3 = this.adapter;
                            if (favoritesVideoListAdapter3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                                favoritesVideoListAdapter3 = null;
                            }
                            FavoritesVideoListAdapter favoritesVideoListAdapter4 = this.adapter;
                            if (favoritesVideoListAdapter4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                                favoritesVideoListAdapter4 = null;
                            }
                            int iIndexOf = favoritesVideoListAdapter4.mItems.indexOf(obj2);
                            FavoritesVideoListAdapter favoritesVideoListAdapter5 = this.adapter;
                            if (favoritesVideoListAdapter5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                            } else {
                                favoritesVideoListAdapter = favoritesVideoListAdapter5;
                            }
                            favoritesVideoListAdapter3.notifyItemChanged(iIndexOf + (favoritesVideoListAdapter.LLLLZIL() ? 1 : 0), 101);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    public final void openFolderDetailPage(FavoritesFolderInfo favoritesFolderInfo) {
        long jLongValue;
        if (favoritesFolderInfo == null) {
            return;
        }
        StepChooseVideos2Favorites.LJFF.getClass();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(C10GH.LIZ(), "//user/my_collection_activity");
        Bundle bundle = new Bundle();
        bundle.putInt("user_favorites_type_key", 0);
        Long id = favoritesFolderInfo.getId();
        if (id != null) {
            jLongValue = id.longValue();
        } else {
            jLongValue = 0;
        }
        bundle.putLong("folder_id", jLongValue);
        bundle.putLong("state_enter_from", 1L);
        bundle.putString("enter_from", C19252910Ds.LIZ().LIZIZ);
        bundle.putSerializable("current_selected_folder_info", favoritesFolderInfo);
        bundle.putBoolean("is_from_after_folder_add_video_after_created_in_profile", true);
        bundle.putBoolean("is_from_profile_sub_tab", false);
        smartRouteBuildRoute.withParam(bundle);
        smartRouteBuildRoute.open();
    }

    public final void configBottomSheetBehavior(Window window) {
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(UtilityKotlinExtentionsKt.LIZLLL(R.color.BGReverse));
            float f = 12;
            gradientDrawable.setCornerRadii(new float[]{TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), 0.0f, 0.0f, 0.0f, 0.0f});
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackground(gradientDrawable);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getLayoutParams();
            layoutParams.height = getDesiredPanelHeight();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, layoutParams);
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
            bottomSheetBehaviorFrom.setHideable(false);
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setPeekHeight(getDesiredPanelHeight());
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.04mF
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f2) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View v, int i) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (i == 5) {
                        ChooseVideos2FavoritesPanel chooseVideos2FavoritesPanel = this.LIZ;
                        chooseVideos2FavoritesPanel.callback.invoke(chooseVideos2FavoritesPanel.getDialog(), 2, null);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC1023630cdS
    public void onItemInserted(List<Aweme> list, int i) {
        if (getView() != null && list != null && !list.isEmpty()) {
            FavoritesVideoListAdapter favoritesVideoListAdapter = this.adapter;
            RecyclerView recyclerView = null;
            FavoritesVideoListAdapter favoritesVideoListAdapter2 = null;
            if (favoritesVideoListAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                favoritesVideoListAdapter = null;
            }
            if (favoritesVideoListAdapter.getBasicItemCount() == 0) {
                FavoritesVideoListAdapter favoritesVideoListAdapter3 = this.adapter;
                if (favoritesVideoListAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    favoritesVideoListAdapter2 = favoritesVideoListAdapter3;
                }
                favoritesVideoListAdapter2.setData(list);
                return;
            }
            FavoritesVideoListAdapter favoritesVideoListAdapter4 = this.adapter;
            if (favoritesVideoListAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                favoritesVideoListAdapter4 = null;
            }
            favoritesVideoListAdapter4.notifyItemInserted(i);
            RecyclerView recyclerView2 = this.listView;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listView");
            } else {
                recyclerView = recyclerView2;
            }
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.10H5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecyclerView recyclerView3 = this.a.listView;
                    RecyclerView recyclerView4 = null;
                    if (recyclerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("listView");
                        recyclerView3 = null;
                    }
                    recyclerView3.scrollToPosition(0);
                    RecyclerView recyclerView5 = this.a.listView;
                    if (recyclerView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("listView");
                    } else {
                        recyclerView4 = recyclerView5;
                    }
                    recyclerView4.requestFocus();
                }
            });
        }
    }

    @Override // X.C0XH9
    public void onLoadMoreResult(List<Aweme> list, boolean z) {
        FavoritesVideoListAdapter favoritesVideoListAdapter = this.adapter;
        RecyclerView recyclerView = null;
        if (favoritesVideoListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            favoritesVideoListAdapter = null;
        }
        favoritesVideoListAdapter.N = z;
        FavoritesVideoListAdapter favoritesVideoListAdapter2 = this.adapter;
        if (favoritesVideoListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            favoritesVideoListAdapter2 = null;
        }
        favoritesVideoListAdapter2.resetLoadMoreState();
        FavoritesVideoListAdapter favoritesVideoListAdapter3 = this.adapter;
        if (favoritesVideoListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            favoritesVideoListAdapter3 = null;
        }
        favoritesVideoListAdapter3.LLLLZI(list);
        if (list != null && list.isEmpty() && z) {
            loadMore();
        } else {
            DmtStatusView dmtStatusView = this.statusView;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView = null;
            }
            dmtStatusView.setVisibility(4);
            RecyclerView recyclerView2 = this.listView;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listView");
                recyclerView2 = null;
            }
            if (recyclerView2.getVisibility() == 4) {
                RecyclerView recyclerView3 = this.listView;
                if (recyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listView");
                } else {
                    recyclerView = recyclerView3;
                }
                recyclerView.setVisibility(0);
            }
        }
        this.hasMore = z;
        handleHasMore(z);
    }

    @Override // X.C0XH9
    public void onRefreshResult(List<Aweme> list, boolean z) {
        FavoritesVideoListAdapter favoritesVideoListAdapter = this.adapter;
        RecyclerView recyclerView = null;
        if (favoritesVideoListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            favoritesVideoListAdapter = null;
        }
        favoritesVideoListAdapter.resetLoadMoreState();
        FavoritesVideoListAdapter favoritesVideoListAdapter2 = this.adapter;
        if (favoritesVideoListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            favoritesVideoListAdapter2 = null;
        }
        favoritesVideoListAdapter2.N = z;
        FavoritesVideoListAdapter favoritesVideoListAdapter3 = this.adapter;
        if (favoritesVideoListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            favoritesVideoListAdapter3 = null;
        }
        favoritesVideoListAdapter3.setData(list);
        this.hasMore = z;
        DmtStatusView dmtStatusView = this.statusView;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        dmtStatusView.setVisibility(4);
        RecyclerView recyclerView2 = this.listView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listView");
            recyclerView2 = null;
        }
        boolean z2 = false;
        if (recyclerView2.getVisibility() == 4) {
            RecyclerView recyclerView3 = this.listView;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listView");
            } else {
                recyclerView = recyclerView3;
            }
            recyclerView.setVisibility(0);
        }
        handleHasMore(z);
        if (list == null || list.isEmpty()) {
            z2 = true;
        }
        updateBackground(z2);
    }

    private final void createListContentView(ConstraintLayout constraintLayout, Context context) {
        ProfileSerialGradientView profileSerialGradientView = new ProfileSerialGradientView(context);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BalanceExecutionNormalLow.ID, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.topToTop = 0;
        layoutParams.leftToLeft = 0;
        layoutParams.rightToRight = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(profileSerialGradientView, layoutParams);
        ViewExtensionsKt.makeGone(profileSerialGradientView);
        this.gradientView = profileSerialGradientView;
        constraintLayout.addView(profileSerialGradientView);
        RecyclerView recyclerView = new RecyclerView(context);
        androidx_recyclerview_widget_RecyclerView_fork_by_sceneContext_setId(recyclerView, R.id.vq4);
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-1, -2);
        layoutParams2.topToTop = 0;
        layoutParams2.leftToLeft = 0;
        layoutParams2.rightToRight = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, layoutParams2);
        initRecyclerView(recyclerView);
        C1315180kDh.LIZIZ(recyclerView, this, 2, true);
        this.listView = recyclerView;
        constraintLayout.addView(recyclerView);
        DmtStatusView dmtStatusView = new DmtStatusView(context);
        ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-1, -1);
        RecyclerView recyclerView2 = this.listView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listView");
            recyclerView2 = null;
        }
        layoutParams3.topToBottom = recyclerView2.getId();
        layoutParams3.leftToLeft = 0;
        layoutParams3.rightToRight = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, layoutParams3);
        DmtDefaultStatus dmtDefaultStatusLIZIZ = C2258008mF.LIZIZ(getContext(), new ACListenerS40S0100000_2(this, 2013));
        DmtStatusView.Builder builder = new DmtStatusView.Builder(context);
        builder.LIZ(R.string.__res_0x7f116317);
        builder.setErrorViewStatus(dmtDefaultStatusLIZIZ);
        builder.useDefaultLoadingView();
        dmtStatusView.setBuilder(builder);
        this.statusView = dmtStatusView;
        constraintLayout.addView(dmtStatusView);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Long id;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        getVideoListViewModel().a.setValue(ActionsOnFavoritesVideos.ACTION_ADD_VIDEOS);
        C10G5 videoListViewModel = getVideoListViewModel();
        FavoritesFolderInfo favoritesFolderInfo = C19252910Ds.LIZ().LJIIIIZZ;
        if (favoritesFolderInfo != null) {
            id = favoritesFolderInfo.getId();
        } else {
            id = null;
        }
        videoListViewModel.i = id;
        FavoritesVideoListAdapter favoritesVideoListAdapter = new FavoritesVideoListAdapter(this.onVideoClickListener, getVideoListViewModel());
        favoritesVideoListAdapter.E = this.onVideoCheckboxClickListener;
        favoritesVideoListAdapter.M = this;
        favoritesVideoListAdapter.F = true;
        favoritesVideoListAdapter.LLLLLIL("没有更多视频啦");
        favoritesVideoListAdapter.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823");
        RecyclerView recyclerView = this.listView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listView");
            recyclerView = null;
        }
        recyclerView.setAdapter(favoritesVideoListAdapter);
        boolean z = this.isWaterfallLayout;
        favoritesVideoListAdapter.K = z;
        if (z) {
            favoritesVideoListAdapter.p = null;
        }
        this.adapter = favoritesVideoListAdapter;
        BaseListPresenter<AbstractC1023460cdB<Aweme, List<Aweme>>> baseListPresenter = new BaseListPresenter<>();
        this.presenter = baseListPresenter;
        baseListPresenter.LJJ(this);
        BaseListPresenter<AbstractC1023460cdB<Aweme, List<Aweme>>> baseListPresenter2 = this.presenter;
        if (baseListPresenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            baseListPresenter2 = null;
        }
        baseListPresenter2.LJJJJL(this);
        BaseListPresenter<AbstractC1023460cdB<Aweme, List<Aweme>>> baseListPresenter3 = this.presenter;
        if (baseListPresenter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            baseListPresenter3 = null;
        }
        baseListPresenter3.bindModel(getVideoListViewModel());
        this.currentFolderInfo = C19252910Ds.LIZ().LJIIIIZZ;
        DuxTextTitleBar duxTextTitleBar = this.titleBar;
        if (duxTextTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            duxTextTitleBar = null;
        }
        ViewGroup.LayoutParams layoutParams = duxTextTitleBar.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        DuxTextTitleBar duxTextTitleBar2 = this.titleBar;
        if (duxTextTitleBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            duxTextTitleBar2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextTitleBar2, layoutParams);
        tryRefreshList();
        updateBackground(true);
    }

    public final void onVideoClicked(View view, Aweme aweme, String str) {
        if (!NoDoubleClickUtils.isDoubleClick(view) && aweme != null && getActivity() != null) {
            if (!NetworkStateManager.getInstance().LIZ()) {
                DmtToast.makeNeutralToast(getContext(), R.string.network_unavailable).show();
                return;
            }
            C562600LvD.LIZ = getVideoListViewModel();
            FavoritesExternalKt.LJ(view, getActivity(), new ALambdaS511S0200000_38(aweme, C19252910Ds.LIZ().LJIIIIZZ, 33));
            VideoPreLoadHelper.LIZ(aweme);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context == null && (context = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-1, -1));
        DuxTextTitleBar duxTextTitleBar = new DuxTextTitleBar(context, null);
        TextView startText = duxTextTitleBar.getStartText();
        startText.setText("取消");
        startText.setTextColor(UtilityKotlinExtentionsKt.LIZLLL(R.color.TextReverse));
        Intrinsics.checkNotNull(startText);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(startText, new ACListenerS16S0200000_2(startText, this, 474));
        if (ProfileCollectLargeFontModeExp.LIZ()) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            startText.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
        TextView titleView = duxTextTitleBar.getTitleView();
        titleView.setText("添加视频");
        titleView.setTextColor(UtilityKotlinExtentionsKt.LIZLLL(R.color.TextReverse));
        if (ProfileCollectLargeFontModeExp.LIZ()) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            titleView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(17));
        }
        TextView endText = duxTextTitleBar.getEndText();
        if (FavoritesOptBySocialExp.LIZ()) {
            str = "添加";
        } else {
            str = "确定";
        }
        endText.setText(str);
        endText.setTextColor(ContextCompat.getColorStateList(context, R.color.__res_0x7f0609f8));
        Intrinsics.checkNotNull(endText);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(endText, new ACListenerS16S0200000_2(endText, this, 475));
        if (ProfileCollectLargeFontModeExp.LIZ()) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            endText.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
        endText.setEnabled(false);
        getVideoListViewModel().b.observe(this, new C1308404xT(new ALambdaS900S0100000_16(endText, 263)));
        duxTextTitleBar.setBackgroundColor(0);
        this.titleBar = duxTextTitleBar;
        linearLayout.addView(duxTextTitleBar);
        ConstraintLayout constraintLayout = new ConstraintLayout(context);
        this.containerView = constraintLayout;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, layoutParams);
        createListContentView(constraintLayout, context);
        linearLayout.addView(constraintLayout);
        return linearLayout;
    }
}
