package com.ss.android.ugc.aweme.im.sdk.chat.media.mango;

import X.C05IC;
import X.C0BMX;
import X.C1273204rn;
import X.C1707880uR5;
import X.C1722460uob;
import X.C1723450uqC;
import X.C1728530uyO;
import X.C1732900v5R;
import X.C1847060y3Z;
import X.C1854550yFe;
import X.C1DDU;
import X.C1DDV;
import X.C1DDX;
import X.C20433414qf;
import X.C2256591DDy;
import X.C2288608rB;
import X.C5664022p;
import X.InterfaceC2256421DDh;
import X.InterfaceC2256481DDn;
import X.InterfaceC398260Fcj;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji.ImNestedCoordinatorLayout;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSocialEffectSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGame;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGameDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.group.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.DuetData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS1030S0100000_48;
import kotlin.jvm.internal.ALambdaS158S0110000_48;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class EffectGameDialogFragment extends BottomSheetDialogFragment implements InterfaceC2256481DDn, InterfaceC398260Fcj, SceneInterface {
    public View container;
    public Conversation conversation;
    public C5664022p effectGameViewModel;
    public View errorRetry;
    public View errorRootView;
    public AppBarLayout hotAppBarLayout;
    public ImNestedCoordinatorLayout imNestedCoordinatorLayout;
    public RecyclerView recentRv;
    public DuxTextView recentTv;
    public RecyclerView recommendRv;
    public DuxTextView recommendTv;
    public View rootView;
    public InterfaceC2256421DDh routeDataDelegate;
    public int segmentListOffset;
    public final /* synthetic */ C1847060y3Z $$delegate_0 = new C1847060y3Z(0);
    public final C1DDX effectConfig = ImSocialEffectSetting.LIZ();
    public final Lazy panelHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 215));
    public int bottomState = 4;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // X.InterfaceC398260Fcj
    public int getDp(int i) {
        return this.$$delegate_0.getDp(i);
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/chat/media/mango/EffectGameDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "EffectGameDialogFragment";
    }

    public <T> T hookLayoutInflater(Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return (T) this.$$delegate_0.LIZ(block);
    }

    public final InterfaceC2256421DDh getRouteDataDelegate() {
        return this.routeDataDelegate;
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        EventBusWrapper.register(this);
    }

    private final float getPanelHeight() {
        return ((Number) this.panelHeight$delegate.getValue()).floatValue();
    }

    private final void initPanelView() {
        View viewLIZ = ViewExtentionKt.LIZ(R.id.lc0, this);
        if (viewLIZ != null) {
            ViewGroup.LayoutParams layoutParams = viewLIZ.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = (int) getPanelHeight();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, layoutParams);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View viewFindViewById;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null) {
            final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            bottomSheetBehaviorFrom.setHideable(false);
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0BCl
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View p0, int i) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    if (i == 1) {
                        bottomSheetBehaviorFrom.setState(3);
                    }
                }
            });
        }
    }

    private final void initData() {
        boolean zIsGroupChat;
        MutableLiveData<EffectGameResponse> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<EffectGame> mutableLiveData3;
        C5664022p c5664022p = this.effectGameViewModel;
        if (c5664022p != null && (mutableLiveData3 = c5664022p.b) != null) {
            mutableLiveData3.observe(this, new C2288608rB(new ALambdaS932S0100000_48(this, 188)));
        }
        C5664022p c5664022p2 = this.effectGameViewModel;
        if (c5664022p2 != null && (mutableLiveData2 = c5664022p2.c) != null) {
            mutableLiveData2.observe(this, new C2288608rB(new ALambdaS932S0100000_48(this, 189)));
        }
        C5664022p c5664022p3 = this.effectGameViewModel;
        if (c5664022p3 != null && (mutableLiveData = c5664022p3.a) != null) {
            mutableLiveData.observe(this, new C2288608rB(new ALambdaS932S0100000_48(this, BuildConfig.VERSION_CODE)));
        }
        C5664022p c5664022p4 = this.effectGameViewModel;
        if (c5664022p4 != null) {
            Conversation conversation = this.conversation;
            if (conversation != null) {
                zIsGroupChat = conversation.isGroupChat();
            } else {
                zIsGroupChat = false;
            }
            C1DDX c1ddx = C5664022p.f;
            c5664022p4.Yk1(zIsGroupChat, true, true);
        }
    }

    private final void initRecentView() {
        setRecentVisible(false);
        DuxTextView duxTextView = this.recentTv;
        if (duxTextView != null) {
            duxTextView.setText(this.effectConfig.LJJIIJ());
        }
        RecyclerView recyclerView = this.recentRv;
        if (recyclerView != null) {
            recyclerView.setAdapter(new C05IC(new ALambdaS932S0100000_48(this, 191), new ALambdaS932S0100000_48(this, 192)));
        }
        RecyclerView recyclerView2 = this.recentRv;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        RecyclerView recyclerView3 = this.recentRv;
        if (recyclerView3 != null) {
            final int dp2px = UnitExtKt.getDp2px(4.0f);
            recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration(dp2px) { // from class: X.08m7
                public final int a;

                {
                    this.a = dp2px;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, int i, RecyclerView parent) {
                    int i2;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    super.getItemOffsets(outRect, i, parent);
                    if (i == 0) {
                        i2 = 0;
                    } else {
                        i2 = this.a;
                    }
                    outRect.set(i2, 0, this.a, 0);
                }
            });
        }
        RecyclerView recyclerView4 = this.recentRv;
        if (recyclerView4 != null) {
            recyclerView4.setItemAnimator(null);
        }
    }

    private final void initRecommendView() {
        RecyclerView recyclerView = this.recommendRv;
        if (recyclerView != null) {
            recyclerView.setAdapter(new C1DDV(this.effectGameViewModel, new ALambdaS932S0100000_48(this, 193), new ALambdaS932S0100000_48(this, 194)));
        }
        RecyclerView recyclerView2 = this.recommendRv;
        if (recyclerView2 != null) {
            recyclerView2.setHasFixedSize(true);
        }
        DuxTextView duxTextView = this.recommendTv;
        if (duxTextView != null) {
            duxTextView.setText(this.effectConfig.LJJIIJZLJL());
        }
        RecyclerView recyclerView3 = this.recommendRv;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new GridLayoutManager(getContext(), 2));
        }
        RecyclerView recyclerView4 = this.recommendRv;
        if (recyclerView4 != null) {
            recyclerView4.addItemDecoration(new C0BMX(2, (int) UIUtils.dip2Px(getActivity(), 10.0f)));
        }
        RecyclerView recyclerView5 = this.recommendRv;
        if (recyclerView5 != null) {
            recyclerView5.setItemAnimator(null);
        }
    }

    private final void initView() {
        this.recentTv = (DuxTextView) ViewExtentionKt.LIZ(R.id.lc5, this);
        this.recentRv = (RecyclerView) ViewExtentionKt.LIZ(R.id.lc3, this);
        this.recommendTv = (DuxTextView) ViewExtentionKt.LIZ(R.id.ldb, this);
        this.recommendRv = (RecyclerView) ViewExtentionKt.LIZ(R.id.lda, this);
        this.imNestedCoordinatorLayout = (ImNestedCoordinatorLayout) ViewExtentionKt.LIZ(R.id.lcz, this);
        this.hotAppBarLayout = (AppBarLayout) ViewExtentionKt.LIZ(R.id.lcy, this);
        this.errorRootView = ViewExtentionKt.LIZ(R.id.lcx, this);
        this.errorRetry = ViewExtentionKt.LIZ(R.id.lcw, this);
        AppBarLayout appBarLayout = this.hotAppBarLayout;
        if (appBarLayout != null) {
            appBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.1DDk
                @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                public final void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                    this.a.segmentListOffset = i;
                }
            });
        }
        initPanelView();
        initRecentView();
        initRecommendView();
        initErrorView(false);
        ImNestedCoordinatorLayout imNestedCoordinatorLayout = this.imNestedCoordinatorLayout;
        if (imNestedCoordinatorLayout != null) {
            imNestedCoordinatorLayout.setNeedInterceptScroll(new ALambdaS1030S0100000_48(this, 1));
        }
    }

    public final void setRouteDataDelegate(InterfaceC2256421DDh interfaceC2256421DDh) {
        this.routeDataDelegate = interfaceC2256421DDh;
    }

    public final void initErrorView(boolean z) {
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS158S0110000_48(z, this, 0));
    }

    @Subscribe
    public final void closePanel(C1728530uyO event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mango/ui, close by event from ");
        sb.append(event.LIZ);
        IMLog.i(StringBuilderCache.release(sb));
        dismissAllowingStateLoss();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.1DCq
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AppCompatDialog appCompatDialog;
                View viewFindViewById;
                ViewParent parent;
                View view = null;
                if ((dialogInterface instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialogInterface) != null && (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) != null) {
                    viewFindViewById.setBackgroundColor(0);
                    final EffectGameDialogFragment effectGameDialogFragment = this.a;
                    Object parent2 = viewFindViewById.getParent();
                    if (parent2 instanceof CoordinatorLayout) {
                        view = (View) parent2;
                    }
                    effectGameDialogFragment.container = viewFindViewById;
                    BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                    if (bottomSheetBehaviorFrom != null) {
                        bottomSheetBehaviorFrom.setPeekHeight(0);
                        bottomSheetBehaviorFrom.setFitToContents(true);
                        bottomSheetBehaviorFrom.setSkipCollapsed(true);
                        bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.1DCr
                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onSlide(View bottomSheet, float f) {
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            }

                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onStateChanged(View bottomSheet, int i) {
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                if (i == 4 || i == 5) {
                                    effectGameDialogFragment.dismissAllowingStateLoss();
                                }
                                effectGameDialogFragment.bottomState = i;
                            }
                        });
                    }
                    if (view != null && (parent = view.getParent()) != null) {
                        parent.requestLayout();
                    }
                }
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        Object objHookLayoutInflater = hookLayoutInflater(new ALambdaS573S0200000_48(this, bundle, 32));
        Intrinsics.checkNotNullExpressionValue(objHookLayoutInflater, "hookLayoutInflater(...)");
        return (LayoutInflater) objHookLayoutInflater;
    }

    private final void setRecentVisible(boolean z) {
        if (z) {
            DuxTextView duxTextView = this.recentTv;
            if (duxTextView != null) {
                C1707880uR5.LJFF(duxTextView);
            }
            RecyclerView recyclerView = this.recentRv;
            if (recyclerView != null) {
                C1707880uR5.LJFF(recyclerView);
            }
        } else {
            DuxTextView duxTextView2 = this.recentTv;
            if (duxTextView2 != null) {
                C1707880uR5.LIZLLL(duxTextView2);
            }
            RecyclerView recyclerView2 = this.recentRv;
            if (recyclerView2 != null) {
                C1707880uR5.LIZLLL(recyclerView2);
            }
        }
        View view = this.rootView;
        if (view != null) {
            view.requestLayout();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        View view = this.container;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = (int) getPanelHeight();
            View view2 = this.container;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
            }
        }
    }

    public final void setRecentList(EffectGameResponse effectGameResponse) {
        C05IC c05ic;
        final List<EffectGame> recentEffectList = effectGameResponse.getRecentEffectList();
        boolean z = false;
        if (recentEffectList != null && recentEffectList.size() > 0) {
            z = true;
        }
        setRecentVisible(z);
        if (z) {
            RecyclerView recyclerView = this.recentRv;
            RecyclerView.Adapter adapter = null;
            if (recyclerView != null) {
                adapter = recyclerView.getAdapter();
            }
            if ((adapter instanceof C05IC) && (c05ic = (C05IC) adapter) != null) {
                if (recentEffectList == null) {
                    recentEffectList = new ArrayList<>();
                }
                final List<EffectGame> list = c05ic.c;
                DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new C1DDU(list, recentEffectList) { // from class: X.1DDa
                    public final List<EffectGame> c;
                    public final List<EffectGame> d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(list, recentEffectList);
                        Intrinsics.checkNotNullParameter(list, "oldList");
                        Intrinsics.checkNotNullParameter(recentEffectList, "newList");
                        this.c = list;
                        this.d = recentEffectList;
                    }

                    @Override // X.C1DDU, androidx.recyclerview.widget.DiffUtil.Callback
                    public final boolean areContentsTheSame(int i, int i2) {
                        return Intrinsics.areEqual(this.c.get(i).getIconUrl(), this.d.get(i2).getIconUrl());
                    }
                });
                Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
                ((ArrayList) c05ic.c).clear();
                ((ArrayList) c05ic.c).addAll(recentEffectList);
                diffResultCalculateDiff.dispatchUpdatesTo(c05ic);
            }
        }
    }

    public final void setRecommendList(EffectGameResponse effectGameResponse) {
        RecyclerView.Adapter adapter;
        C1DDV c1ddv;
        RecyclerView.LayoutManager layoutManager;
        final LinearLayoutManager linearLayoutManager;
        RecyclerView recyclerView;
        LinearLayout.LayoutParams layoutParams;
        DuxTextView duxTextView = this.recommendTv;
        final Integer numValueOf = null;
        if (duxTextView != null) {
            ViewGroup.LayoutParams layoutParams2 = duxTextView.getLayoutParams();
            if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                List<EffectGame> recentEffectList = effectGameResponse.getRecentEffectList();
                int dp2px = 0;
                if (recentEffectList != null && recentEffectList.size() > 0) {
                    dp2px = UnitExtKt.getDp2px(20.0f);
                }
                layoutParams.topMargin = dp2px;
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
        }
        List<EffectGame> recommendEffectList = effectGameResponse.getRecommendEffectList();
        RecyclerView recyclerView2 = this.recommendRv;
        if (recyclerView2 != null) {
            adapter = recyclerView2.getAdapter();
        } else {
            adapter = null;
        }
        if ((adapter instanceof C1DDV) && (c1ddv = (C1DDV) adapter) != null) {
            RecyclerView recyclerView3 = this.recommendRv;
            if (recyclerView3 != null) {
                layoutManager = recyclerView3.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if (layoutManager instanceof LinearLayoutManager) {
                linearLayoutManager = (LinearLayoutManager) layoutManager;
                if (linearLayoutManager != null) {
                    numValueOf = Integer.valueOf(linearLayoutManager.findFirstVisibleItemPosition());
                }
            } else {
                linearLayoutManager = null;
            }
            if (recommendEffectList == null) {
                recommendEffectList = new ArrayList<>();
            }
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new C1DDU(c1ddv.d, recommendEffectList));
            Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
            ((ArrayList) c1ddv.d).clear();
            ((ArrayList) c1ddv.d).addAll(recommendEffectList);
            diffResultCalculateDiff.dispatchUpdatesTo(c1ddv);
            if ((numValueOf == null || numValueOf.intValue() != -1) && (recyclerView = this.recommendRv) != null) {
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0LkP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Integer num = numValueOf;
                        if (num != null) {
                            LinearLayoutManager linearLayoutManager2 = linearLayoutManager;
                            int iIntValue = num.intValue();
                            if (linearLayoutManager2 != null) {
                                linearLayoutManager2.scrollToPosition(iIntValue);
                            }
                        }
                    }
                });
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String cid;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        InterfaceC2256421DDh interfaceC2256421DDh = this.routeDataDelegate;
        if (interfaceC2256421DDh != null) {
            cid = interfaceC2256421DDh.getCid();
        } else {
            cid = null;
        }
        this.conversation = c20433414qfLIZ.LJII(cid);
        C1DDX c1ddx = C5664022p.f;
        this.effectGameViewModel = (C5664022p) ViewModelProviders.of(this).get(C5664022p.class);
        initView();
        initData();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1c7c, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void gotoShootPage(Context context, EffectGame effectGame, String str) {
        Context applicationContext = context;
        SessionInfo sessionInfoLJJIJ = C1854550yFe.LJJIJ(str);
        String effectId = effectGame.getEffectId();
        boolean zM905isDuetTogether = effectGame.m905isDuetTogether();
        if (applicationContext == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        }
        C1732900v5R c1732900v5R = new C1732900v5R();
        c1732900v5R.LIZ = false;
        c1732900v5R.LIZJ = true;
        c1732900v5R.LIZIZ = effectId;
        if (zM905isDuetTogether) {
            DuetData duetData = new DuetData(-1, null, -1);
            duetData.setDuetRule(0);
            c1732900v5R.LIZLLL = duetData;
        }
        C1722460uob.LIZIZ(applicationContext, sessionInfoLJJIJ, effectId, "click_prop_choose_panel_play_btn", "sticker_shoot", null, c1732900v5R, null, 288);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mobEvent(com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGame r23, java.lang.String r24, java.lang.String r25, java.lang.Integer r26) {
        /*
            r22 = this;
            r0 = r22
            X.022p r7 = r0.effectGameViewModel
            if (r7 == 0) goto Lb8
            com.bytedance.im.core.model.Conversation r2 = r0.conversation
            X.1DDh r1 = r0.routeDataDelegate
            if (r26 == 0) goto Ld4
            int r0 = r26.intValue()
            if (r0 == 0) goto Ld4
            java.lang.String r20 = r26.toString()
        L16:
            int r0 = r23.getShowPosition()
            r3 = 1
            int r0 = r0 + 1
            java.lang.String r21 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "eventName"
            r8 = r24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = r23.getEffectId()
            if (r0 == 0) goto Lb8
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r23.getEffectId()
            r5.append(r0)
            r5.append(r8)
            r4 = r25
            r5.append(r4)
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            java.util.Map<java.lang.String, java.lang.Boolean> r0 = r7.d
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r6)
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 != 0) goto Lb8
            java.util.Map<java.lang.String, java.lang.Boolean> r0 = r7.d
            r0.put(r6, r5)
            if (r1 == 0) goto Ld2
            java.lang.String r9 = r1.getEnterFrom()
        L60:
            r10 = 0
            if (r2 == 0) goto Ld0
            int r0 = r2.getConversationType()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L6b:
            java.lang.String r18 = ""
            if (r5 == 0) goto Lcd
            int r0 = r5.intValue()
            if (r0 != r3) goto Lc3
            java.lang.String r11 = "private"
        L77:
            java.lang.String r12 = r23.getEffectId()
            java.lang.String r13 = r23.getTitle()
            boolean r0 = r23.m905isDuetTogether()
            if (r0 == 0) goto Lc0
            java.lang.String r14 = "1"
        L87:
            if (r1 == 0) goto Lbe
            java.lang.String r15 = r1.getCid()
        L8d:
            if (r2 == 0) goto Lbc
            java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJIL(r2)
        L93:
            java.lang.String r0 = "-1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9d
            r1 = r18
        L9d:
            if (r2 == 0) goto Lb9
            java.lang.String r17 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJJI(r2)
            boolean r0 = r2.isGroupChat()
            if (r0 != r3) goto Lb1
            int r0 = r2.getMemberCount()
            java.lang.String r18 = java.lang.String.valueOf(r0)
        Lb1:
            r19 = r4
            r16 = r1
            X.C1848810y6O.LIZIZ(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
        Lb8:
            return
        Lb9:
            r17 = 0
            goto Lb1
        Lbc:
            r1 = 0
            goto L93
        Lbe:
            r15 = 0
            goto L8d
        Lc0:
            java.lang.String r14 = "0"
            goto L87
        Lc3:
            int r5 = r5.intValue()
            r0 = 2
            if (r5 != r0) goto Lcd
            java.lang.String r11 = "group"
            goto L77
        Lcd:
            r11 = r18
            goto L77
        Ld0:
            r5 = 0
            goto L6b
        Ld2:
            r9 = 0
            goto L60
        Ld4:
            r20 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGameDialogFragment.mobEvent(com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGame, java.lang.String, java.lang.String, java.lang.Integer):void");
    }
}
