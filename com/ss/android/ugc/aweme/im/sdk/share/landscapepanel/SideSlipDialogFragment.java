package com.ss.android.ugc.aweme.im.sdk.share.landscapepanel;

import X.C1740710vI2;
import X.C1745020vOz;
import X.C1748690vUu;
import X.C1839820xrt;
import X.C1841940xvJ;
import X.C1843770xyG;
import X.C1854550yFe;
import X.C2304011F0i;
import X.C2348771Gq8;
import X.C396430FZm;
import X.C396570Fa0;
import X.C397990FcI;
import X.C398270Fck;
import X.InterfaceC1842560xwJ;
import X.InterfaceC1847080y3b;
import X.InterfaceC1858670yMI;
import X.InterfaceC2348781Gq9;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS173S0100000_36;
import Y.AUListenerS228S0200000_36;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.compatible.LegacyLoggerKt;
import com.ss.android.ugc.aweme.im.extension.FunctionExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.group.monitor.ImMemberListMonitor;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.share.landscapepanel.SideSlipDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.share.panel.FadingEdgeRecyclerView;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelTextConfigExp;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes31.dex */
public class SideSlipDialogFragment extends DialogFragment implements InterfaceC1842560xwJ, SceneInterface {
    public static final C1839820xrt Companion = new Object() { // from class: X.0xrt
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public boolean hasShared;
    public boolean isNewStyle;
    public boolean isShowHalfDialog;
    public final Lazy mAdapter$delegate;
    public Callback<RelationPanelData> mCallBack;
    public int mCurrentType;
    public EnterRelationParams mEnterRelationParams;
    public LinkedHashSet<IMContact> mInitSelectedMember;
    public BaseContent mInitShareContent;
    public SharePackage mInitSharePackage;
    public C398270Fck mItemDecoration;
    public final Lazy mLastSelectedMember$delegate;
    public final Lazy mMemberListViewModel$delegate;
    public String mNoticeStr;
    public List<? extends SharePackage> mSharePackageList;
    public IUserActiveViewModel mUserActiveStatusViewModel;
    public FadingEdgeRecyclerView memberListView;
    public int orientation;
    public View rootView;
    public final C396570Fa0 selectMemberAdapterManager;
    public LinearLayout selectMemberHeadListContainer;
    public SelectedMemberHeadListView selectMemberHeadListView;
    public ViewGroup sendBottomLayout;
    public DmtStatusView statusView;
    public ImTextTitleBar titleBar;
    public DmtTextView tvSend;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/share/landscapepanel/SideSlipDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SideSlipDialogFragment";
    }

    public final int getMCurrentType() {
        return this.mCurrentType;
    }

    public final ImTextTitleBar getTitleBar() {
        return this.titleBar;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
    }

    public void onTitleBarLeftClick() {
        dismiss();
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final List<IMContact> getMLastSelectedMember() {
        return (List) this.mLastSelectedMember$delegate.getValue();
    }

    public BaseSelectListAdapter<IMContact> getMAdapter() {
        return (BaseSelectListAdapter) this.mAdapter$delegate.getValue();
    }

    public final RelationMemberListViewModel getMMemberListViewModel() {
        return (RelationMemberListViewModel) this.mMemberListViewModel$delegate.getValue();
    }

    public final FadingEdgeRecyclerView getMemberListView() {
        FadingEdgeRecyclerView fadingEdgeRecyclerView = this.memberListView;
        if (fadingEdgeRecyclerView != null) {
            return fadingEdgeRecyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("memberListView");
        return null;
    }

    public final LinearLayout getSelectMemberHeadListContainer() {
        LinearLayout linearLayout = this.selectMemberHeadListContainer;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectMemberHeadListContainer");
        return null;
    }

    public final SelectedMemberHeadListView getSelectMemberHeadListView() {
        SelectedMemberHeadListView selectedMemberHeadListView = this.selectMemberHeadListView;
        if (selectedMemberHeadListView != null) {
            return selectedMemberHeadListView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectMemberHeadListView");
        return null;
    }

    public final ViewGroup getSendBottomLayout() {
        ViewGroup viewGroup = this.sendBottomLayout;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sendBottomLayout");
        return null;
    }

    public final DmtStatusView getStatusView() {
        DmtStatusView dmtStatusView = this.statusView;
        if (dmtStatusView != null) {
            return dmtStatusView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("statusView");
        return null;
    }

    public final DmtTextView getTvSend() {
        DmtTextView dmtTextView = this.tvSend;
        if (dmtTextView != null) {
            return dmtTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvSend");
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            C2304011F0i.LIZ(dialog, "a1128.b328254", 1, this.mInitSharePackage, "LongPressPanelFragmentImpl");
            C2304011F0i.LIZ(dialog, "a1128.b328254", 2, this.mInitSharePackage, "LongPressPanelFragmentImpl");
        }
    }

    public final String getTitle() throws Resources.NotFoundException {
        int i;
        Resources resources = C1740710vI2.LIZJ().getResources();
        if (this.isNewStyle) {
            i = R.string.__res_0x7f11467d;
        } else {
            i = R.string.__res_0x7f11495b;
        }
        String string = resources.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return ImSharePanelTextConfigExp.LIZIZ(string, ImSharePanelTextConfigExp.LIZ().LJI());
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        Callback<RelationPanelData> callback;
        super.onDestroy();
        IUserActiveViewModel iUserActiveViewModel = this.mUserActiveStatusViewModel;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.Dz0();
        }
        if (this.isShowHalfDialog) {
            InterfaceC1858670yMI live = PlatformAbility.LIZIZ.getLive();
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            live.LJIJI((Activity) context);
        }
        if (!this.hasShared && (callback = this.mCallBack) != null) {
            RelationPanelData relationPanelData = new RelationPanelData();
            relationPanelData.setShareStatus(3);
            callback.run(relationPanelData);
        }
    }

    public void onTitleBarRightClick() {
        if (getContext() != null) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.2f);
            alphaAnimation.setDuration(200L);
            alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0xwH
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    this.a._$_findCachedViewById(R.id.x3__res_0x7f0a9d3f).setVisibility(4);
                }
            });
            _$_findCachedViewById(R.id.x3__res_0x7f0a9d3f).startAnimation(alphaAnimation);
            addGroupSelectFragment();
        }
    }

    public SideSlipDialogFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(RelationMemberListViewModel.class);
        this.mMemberListViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(this, orCreateKotlinClass, orCreateKotlinClass, 32));
        this.mCurrentType = 20;
        this.mLastSelectedMember$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(265));
        this.selectMemberAdapterManager = new C396570Fa0();
        this.mAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 304));
        this.orientation = -1;
    }

    private final void initHintView() {
        ViewGroup.LayoutParams layoutParams;
        DmtTextView titleTextView;
        DmtTextView hintTextView;
        DmtTextView hintTextView2;
        String str = this.mNoticeStr;
        if (str != null && str.length() != 0) {
            ImTextTitleBar imTextTitleBar = this.titleBar;
            if (imTextTitleBar != null) {
                imTextTitleBar.setHint(str);
            }
            ImTextTitleBar imTextTitleBar2 = this.titleBar;
            if (imTextTitleBar2 != null && (hintTextView2 = imTextTitleBar2.getHintTextView()) != null) {
                layoutParams = hintTextView2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = -UnitUtils.dp2px(1.0d);
            ImTextTitleBar imTextTitleBar3 = this.titleBar;
            if (imTextTitleBar3 != null && (hintTextView = imTextTitleBar3.getHintTextView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hintTextView, layoutParams2);
            }
            ImTextTitleBar imTextTitleBar4 = this.titleBar;
            if (imTextTitleBar4 != null && (titleTextView = imTextTitleBar4.getTitleTextView()) != null) {
                titleTextView.setTextSize(15.0f);
            }
        }
    }

    private final void initParams() {
        SharePackage sharePackage;
        EnterRelationParams enterRelationParams = this.mEnterRelationParams;
        if (enterRelationParams != null) {
            this.mInitSelectedMember = enterRelationParams.x;
            List<? extends SharePackage> list = enterRelationParams.h;
            this.mSharePackageList = list;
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
            SharePackage sharePackage2 = this.mInitSharePackage;
            if (sharePackage2 != null) {
                new C1854550yFe();
                C1854550yFe.LLILZ(sharePackage2, null, true, false, "chat_list");
                this.mNoticeStr = sharePackage2.getExtras().getString("im_share_notice_text");
            }
            SharePackage sharePackage3 = this.mInitSharePackage;
            if (sharePackage3 != null) {
                baseContentLIZ = C1841940xvJ.LIZ(sharePackage3);
            }
            this.mInitShareContent = baseContentLIZ;
            BaseContent.wrapForward(baseContentLIZ, enterRelationParams.H);
        }
    }

    private final void initSharePackage() {
        boolean z;
        Bundle extras;
        Bundle extras2;
        EnterRelationParams enterRelationParams;
        if (getArguments() != null) {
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
        }
        EnterRelationParams enterRelationParams3 = this.mEnterRelationParams;
        if (enterRelationParams3 != null) {
            SharePackage sharePackage = enterRelationParams3.b;
            this.mInitSharePackage = sharePackage;
            boolean z2 = false;
            if (sharePackage != null && (extras2 = sharePackage.getExtras()) != null) {
                z = extras2.getBoolean("need_clip_window", false);
            } else {
                z = false;
            }
            this.isShowHalfDialog = z;
            SharePackage sharePackage2 = this.mInitSharePackage;
            if (sharePackage2 != null && (extras = sharePackage2.getExtras()) != null && extras.getInt("dialog_ui_mode") == PlatformAbility.LIZIZ.getShare().getLANDSCAPE_UI_TYPE_V2()) {
                z2 = true;
            }
            this.isNewStyle = z2;
        }
    }

    private final void initViewModel() {
        MutableLiveData<List<IMContact>> mutableLiveData;
        MutableLiveData<List<IMContact>> mutableLiveData2;
        RelationMemberListViewModel mMemberListViewModel;
        if (this.mUserActiveStatusViewModel == null) {
            Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
            ImUserActiveServiceImpl imUserActiveServiceImplLIZ = C396430FZm.LIZ();
            UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.SELECT_FRIEND_PULL;
            imUserActiveServiceImplLIZ.getClass();
            this.mUserActiveStatusViewModel = ImUserActiveServiceImpl.LJIILJJIL(this, userActiveFetchScene, true, true);
        }
        LinkedHashSet<IMContact> linkedHashSet = this.mInitSelectedMember;
        if (linkedHashSet != null && (mMemberListViewModel = getMMemberListViewModel()) != null) {
            mMemberListViewModel.Gl1(CollectionsKt___CollectionsKt.toList(linkedHashSet));
        }
        RelationMemberListViewModel mMemberListViewModel2 = getMMemberListViewModel();
        if (mMemberListViewModel2 != null && (mutableLiveData2 = mMemberListViewModel2.g) != null) {
            mutableLiveData2.observe(this, new AObjectS173S0100000_36(this, 63));
        }
        RelationMemberListViewModel mMemberListViewModel3 = getMMemberListViewModel();
        if (mMemberListViewModel3 != null && (mutableLiveData = mMemberListViewModel3.f1555m) != null) {
            mutableLiveData.observe(this, new AObjectS173S0100000_36(this, 64));
        }
        RelationMemberListViewModel mMemberListViewModel4 = getMMemberListViewModel();
        if (mMemberListViewModel4 != null) {
            mMemberListViewModel4.vl1(3);
        }
        RelationMemberListViewModel mMemberListViewModel5 = getMMemberListViewModel();
        if (mMemberListViewModel5 != null) {
            mMemberListViewModel5.ul1(0);
        }
    }

    private final void initViews() {
        ViewGroup.LayoutParams layoutParams;
        View titleLayout;
        View titleLayout2;
        SelectedMemberHeadListView selectMemberHeadListView = getSelectMemberHeadListView();
        if (selectMemberHeadListView != null) {
            selectMemberHeadListView.setListViewModel(getMMemberListViewModel());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getTvSend(), new ACListenerS40S0100000_2(this, 2908));
        ImTextTitleBar imTextTitleBar = this.titleBar;
        if (imTextTitleBar != null && (titleLayout2 = imTextTitleBar.getTitleLayout()) != null) {
            layoutParams = titleLayout2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -2;
            }
        } else {
            layoutParams = null;
        }
        ImTextTitleBar imTextTitleBar2 = this.titleBar;
        if (imTextTitleBar2 != null && (titleLayout = imTextTitleBar2.getTitleLayout()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(titleLayout, layoutParams);
        }
        ImTextTitleBar imTextTitleBar3 = this.titleBar;
        if (imTextTitleBar3 != null) {
            imTextTitleBar3.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0xwG
                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void R3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void S3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void T3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void U3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void V3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void W3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void X3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void Y3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final void LIZ() {
                    ViewGroup rightView;
                    ImTextTitleBar titleBar = this.LIZ.getTitleBar();
                    if (titleBar != null) {
                        rightView = titleBar.getRightView();
                    } else {
                        rightView = null;
                    }
                    if (!C1373505Ja.LIZIZ(rightView, 1000L)) {
                        this.LIZ.onTitleBarRightClick();
                    }
                }

                @Override // X.InterfaceC1847080y3b
                public final void LIZIZ() {
                    View leftView;
                    ImTextTitleBar titleBar = this.LIZ.getTitleBar();
                    if (titleBar != null) {
                        leftView = titleBar.getLeftView();
                    } else {
                        leftView = null;
                    }
                    if (!C1373505Ja.LIZIZ(leftView, 500L)) {
                        this.LIZ.onTitleBarLeftClick();
                    }
                }
            });
        }
        FadingEdgeRecyclerView memberListView = getMemberListView();
        memberListView.setLayoutManager(new LinearLayoutManager(memberListView.getContext()));
        memberListView.setAdapter(getMAdapter());
        memberListView.addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: X.0Fco
            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public void onRequestDisallowInterceptTouchEvent(boolean z) {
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

    private final void showEmptyView() {
        DmtStatusView statusView = getStatusView();
        DmtStatusView.Builder builder = new DmtStatusView.Builder(getContext());
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(dmtDefaultView.getContext());
        builder2.title(R.string.__res_0x7f113fee);
        builder2.desc(R.string.__res_0x7f113fed);
        dmtDefaultView.setStatus(builder2.build());
        dmtDefaultView.LIZJ(Boolean.TRUE);
        builder.setEmptyView(dmtDefaultView);
        statusView.setBuilder(builder);
        getStatusView().reset();
        getStatusView().showEmpty();
    }

    public final void checkAndShare() {
        RelationMemberListViewModel mMemberListViewModel = getMMemberListViewModel();
        final List<IMContact> listPl1 = null;
        if (mMemberListViewModel != null) {
            listPl1 = mMemberListViewModel.pl1();
        }
        if (listPl1 != null && !listPl1.isEmpty()) {
            SharePackage sharePackage = this.mInitSharePackage;
            if (sharePackage == null) {
                return;
            }
            if (C1748690vUu.LIZIZ(listPl1)) {
                sharePackage.getExtras().putString("platform", "chat_list");
            }
            SharePackage sharePackage2 = this.mInitSharePackage;
            Intrinsics.checkNotNull(sharePackage2);
            Intrinsics.checkNotNull(listPl1);
            LegacyLoggerKt.LJIIJJI(sharePackage2, CollectionsKt___CollectionsKt.toMutableList((Collection) listPl1));
            new C2348771Gq8(getContext(), new InterfaceC2348781Gq9() { // from class: X.0xwE
                @Override // X.InterfaceC2348781Gq9
                public final void sendMsg() {
                    Bundle extras;
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    List<IMContact> list = listPl1;
                    Intrinsics.checkNotNull(list);
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                    SharePackage sharePackage3 = this.mInitSharePackage;
                    Intrinsics.checkNotNull(sharePackage3);
                    C580120MiN.LIZIZ(sharePackage3, string, mutableList);
                    if (C1845760y1T.LJ(mutableList, "", this.mInitSharePackage, null)) {
                        SharePackage sharePackage4 = this.mInitSharePackage;
                        if (sharePackage4 != null && (extras = sharePackage4.getExtras()) != null) {
                            extras.getBoolean("use_new_style_landscape_share_panel", false);
                        }
                        Callback<RelationPanelData> callback = this.mCallBack;
                        if (callback != null) {
                            RelationPanelData relationPanelData = new RelationPanelData();
                            relationPanelData.setShareStatus(1);
                            callback.run(relationPanelData);
                        }
                    }
                    SideSlipDialogFragment sideSlipDialogFragment = this;
                    sideSlipDialogFragment.hasShared = true;
                    sideSlipDialogFragment.dismiss();
                }
            }).sendMsg();
            return;
        }
        C1745020vOz.LIZIZ(getContext(), R.string.__res_0x7f1112fb, 0, 12);
    }

    private final void addGroupSelectFragment() {
        ArrayList arrayList;
        List<IMContact> listPl1;
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(FunctionExtensionKt.getTAG(LandscapeGroupListFragment.A));
        boolean z = true;
        Fragment fragment = fragmentFindFragmentByTag;
        if (fragmentFindFragmentByTag == null) {
            ImMemberListMonitor.LIZIZ(21);
            EnterRelationParams.V2.getClass();
            EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(21, null);
            RelationMemberListViewModel mMemberListViewModel = getMMemberListViewModel();
            if (mMemberListViewModel != null && (listPl1 = mMemberListViewModel.pl1()) != null) {
                arrayList = new ArrayList();
                for (Object obj : listPl1) {
                    IMContact iMContact = (IMContact) obj;
                    if ((iMContact instanceof IMConversation) && ((IMConversation) iMContact).getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = new ArrayList();
            }
            RelationMemberListViewModel mMemberListViewModel2 = getMMemberListViewModel();
            if (mMemberListViewModel2 != null) {
                int iQl1 = 10;
                if (mMemberListViewModel2.ql1() >= arrayList.size()) {
                    iQl1 = 10 - (mMemberListViewModel2.ql1() - arrayList.size());
                }
                builderLIZ.LIZ.f10892O = iQl1;
            }
            LinkedHashSet<IMContact> linkedHashSet = new LinkedHashSet<>(arrayList);
            EnterRelationParams enterRelationParams = builderLIZ.LIZ;
            enterRelationParams.x = linkedHashSet;
            enterRelationParams.b = this.mInitSharePackage;
            LandscapeGroupListFragment landscapeGroupListFragment = new LandscapeGroupListFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("key_enter_relation_select_params", builderLIZ.LIZ);
            landscapeGroupListFragment.setArguments(bundle);
            landscapeGroupListFragment.x = this;
            z = false;
            fragment = landscapeGroupListFragment;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_right, R.anim.slide_in_right, R.anim.slide_out_right);
        if (z) {
            fragmentTransactionBeginTransaction.show(fragment);
            fragmentTransactionBeginTransaction.addToBackStack(null);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.add(R.id.lce, fragment, FunctionExtensionKt.getTAG(LandscapeGroupListFragment.A));
            fragmentTransactionBeginTransaction.addToBackStack(null);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    public final void setMCurrentType(int i) {
        this.mCurrentType = i;
    }

    public final void setTitleBar(ImTextTitleBar imTextTitleBar) {
        this.titleBar = imTextTitleBar;
    }

    public final void setCallBack(final Callback<RelationPanelData> callback) {
        this.mCallBack = new Callback<RelationPanelData>() { // from class: X.0xoB
            public volatile boolean LIZ;

            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(RelationPanelData relationPanelData) {
                if (!this.LIZ) {
                    Callback<RelationPanelData> callback2 = callback;
                    if (callback2 != null) {
                        callback2.run(relationPanelData);
                    }
                    this.LIZ = true;
                    return;
                }
                IMLog.i(FunctionExtensionKt.getTAG(this), "Callback has been invoked");
            }
        };
    }

    public final void setMemberListView(FadingEdgeRecyclerView fadingEdgeRecyclerView) {
        Intrinsics.checkNotNullParameter(fadingEdgeRecyclerView, "<set-?>");
        this.memberListView = fadingEdgeRecyclerView;
    }

    public final void setSelectMemberHeadListContainer(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.selectMemberHeadListContainer = linearLayout;
    }

    public final void setSelectMemberHeadListView(SelectedMemberHeadListView selectedMemberHeadListView) {
        Intrinsics.checkNotNullParameter(selectedMemberHeadListView, "<set-?>");
        this.selectMemberHeadListView = selectedMemberHeadListView;
    }

    public final void setSendBottomLayout(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.sendBottomLayout = viewGroup;
    }

    public final void setStatusView(DmtStatusView dmtStatusView) {
        Intrinsics.checkNotNullParameter(dmtStatusView, "<set-?>");
        this.statusView = dmtStatusView;
    }

    public final void setTvSend(DmtTextView dmtTextView) {
        Intrinsics.checkNotNullParameter(dmtTextView, "<set-?>");
        this.tvSend = dmtTextView;
    }

    private final void onNewMemberSelected(IMContact iMContact) {
        SharePackage sharePackage = this.mInitSharePackage;
        if (sharePackage != null) {
            new C1854550yFe();
            C1854550yFe.LLILZ(sharePackage, iMContact, false, false, "chat_list");
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (newConfig.orientation != this.orientation) {
            dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1208df);
        initSharePackage();
        this.orientation = getResources().getConfiguration().orientation;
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

    @Override // X.InterfaceC1842560xwJ
    public void backFromTopFragment(final Intent intent) {
        if (getContext() != null) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300L);
            alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0xwF
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    this.a._$_findCachedViewById(R.id.x3__res_0x7f0a9d3f).setVisibility(0);
                    Intent intent2 = intent;
                    if (intent2 != null && intent2.getBooleanExtra("key_sure_result", false)) {
                        SideSlipDialogFragment sideSlipDialogFragment = this.a;
                        Serializable serializableExtra = intent2.getSerializableExtra("key_selected_contact");
                        if (serializableExtra != null) {
                            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type java.util.LinkedHashSet<com.ss.android.ugc.aweme.im.service.model.IMContact>");
                            LinkedHashSet linkedHashSet = (LinkedHashSet) serializableExtra;
                            RelationMemberListViewModel mMemberListViewModel = sideSlipDialogFragment.getMMemberListViewModel();
                            if (mMemberListViewModel != null) {
                                mMemberListViewModel.Fl1(CollectionsKt___CollectionsKt.toList(linkedHashSet));
                            }
                        }
                    }
                }
            });
            _$_findCachedViewById(R.id.x3__res_0x7f0a9d3f).startAnimation(alphaAnimation);
        }
    }

    public final void onMemberLoaded(List<? extends IMContact> list) {
        if (list != null && !list.isEmpty()) {
            getStatusView().setVisibility(8);
            IUserActiveViewModel iUserActiveViewModel = this.mUserActiveStatusViewModel;
            if (iUserActiveViewModel != null) {
                iUserActiveViewModel.l80(CollectionsKt___CollectionsKt.toMutableList((Collection) list), UserActiveFetchScene.SHARE_PULL, 0);
            }
        } else {
            showEmptyView();
        }
        ImTextTitleBar imTextTitleBar = this.titleBar;
        if (imTextTitleBar != null) {
            imTextTitleBar.setTitle(getTitle());
        }
        getMAdapter().LLLLZLL(list);
    }

    private final void extractNewSelectedMember(List<? extends IMContact> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!getMLastSelectedMember().contains(next)) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            onNewMemberSelected((IMContact) it2.next());
        }
        getMLastSelectedMember().clear();
        getMLastSelectedMember().addAll(list);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Bundle extras;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            C2304011F0i.LIZ(dialog2, "a1128.b328254", 3, this.mInitSharePackage, "LongPressPanelFragmentImpl");
        }
        SharePackage sharePackage = this.mInitSharePackage;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && extras.getBoolean("enable_match_room_dialog_anim", false)) {
            InterfaceC1858670yMI live = PlatformAbility.LIZIZ.getLive();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(FunctionExtensionKt.getTAG(this));
            sb.append(" [");
            sb.append(hashCode());
            sb.append(']');
            live.matchRoomOnDismissDialog(StringBuilderCache.release(sb));
        }
        super.onDismiss(dialog);
    }

    public final void onMemberSelected(List<? extends IMContact> list) {
        List listReversed;
        doHeadViewAnimation(list);
        if (list != null) {
            extractNewSelectedMember(list);
        }
        SelectedMemberHeadListView selectMemberHeadListView = getSelectMemberHeadListView();
        if (selectMemberHeadListView != null) {
            if (list != null) {
                listReversed = CollectionsKt___CollectionsKt.reversed(list);
            } else {
                listReversed = null;
            }
            C397990FcI c397990FcI = selectMemberHeadListView.d;
            ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(selectMemberHeadListView, 748);
            c397990FcI.getClass();
            C1843770xyG.LIZ(c397990FcI, listReversed, aLambdaS867S0100000_36);
        }
        getMAdapter().notifyDataSetChanged();
        if (list != null && !list.isEmpty()) {
            if (list.size() > 1) {
                getTvSend().setText(getString(R.string.__res_0x7f1112fd));
            } else {
                getTvSend().setText(getString(R.string.__res_0x7f114952));
            }
            IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getShareService().LJLLI(getTvSend(), false, Boolean.FALSE, null);
            getSendBottomLayout().setVisibility(0);
            return;
        }
        getSendBottomLayout().setVisibility(8);
    }

    private final void doHeadViewAnimation(List<? extends IMContact> list) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z && getSendBottomLayout().getVisibility() == 0) {
            ViewGroup.LayoutParams layoutParams = getSelectMemberHeadListView().getLayoutParams();
            getSelectMemberHeadListView().setVisibility(0);
            _$_findCachedViewById(R.id.xn9).setVisibility(8);
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
            duration.addUpdateListener(new AUListenerS228S0200000_36(layoutParams, this, 8));
            duration.start();
            return;
        }
        if (list == null || list.isEmpty() || getSendBottomLayout().getVisibility() != 8) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = getSelectMemberHeadListView().getLayoutParams();
        getSelectMemberHeadListView().setVisibility(0);
        _$_findCachedViewById(R.id.xn9).setVisibility(0);
        ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        duration2.addUpdateListener(new AUListenerS228S0200000_36(layoutParams2, this, 9));
        duration2.start();
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        int iLJIIIIZZ;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setSoftInputMode(3);
        }
        Window window2 = dialogOnCreateDialog.getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        Window window3 = dialogOnCreateDialog.getWindow();
        if (window3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window3, 67108864);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, Integer.MIN_VALUE);
            if (this.isShowHalfDialog) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, 32);
            }
            window3.requestFeature(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window3, 0);
            if (this.isNewStyle) {
                hideSystemUi$default(this, window3, false, 2, null);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3), 516);
            }
        }
        Window window4 = dialogOnCreateDialog.getWindow();
        if (window4 != null) {
            window4.setGravity(8388693);
        }
        Window window5 = dialogOnCreateDialog.getWindow();
        if (window5 != null) {
            if (this.isNewStyle) {
                iLJIIIIZZ = DuxUnitExtensionKt.LJIIIIZZ(375);
            } else {
                iLJIIIIZZ = -2;
            }
            window5.setLayout(iLJIIIIZZ, -1);
        }
        Window window6 = dialogOnCreateDialog.getWindow();
        if (window6 != null && (attributes = window6.getAttributes()) != null) {
            attributes.windowAnimations = R.style.__res_0x7f1208e0;
        }
        dialogOnCreateDialog.setCanceledOnTouchOutside(!this.isShowHalfDialog);
        dialogOnCreateDialog.setCancelable(true);
        return dialogOnCreateDialog;
    }

    private final void hideSystemUi(Window window, boolean z) {
        int i;
        if (z) {
            i = 4096;
        } else {
            i = 2048;
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, i | 256 | 512 | 1024 | 2 | 4 | GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Bundle extras;
        Intrinsics.checkNotNullParameter(view, "view");
        SharePackage sharePackage = this.mInitSharePackage;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && extras.getBoolean("enable_match_room_dialog_anim", false)) {
            InterfaceC1858670yMI live = PlatformAbility.LIZIZ.getLive();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(FunctionExtensionKt.getTAG(this));
            sb.append(" [");
            sb.append(hashCode());
            sb.append(']');
            live.LJIIJJI(StringBuilderCache.release(sb), this);
        }
        super.onViewCreated(view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int i;
        DmtTextView titleTextView;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.isNewStyle) {
            i = R.layout.__res_0x7f0d182c;
        } else {
            i = R.layout.__res_0x7f0d182b;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n89);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2909));
        }
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title_bar);
        this.titleBar = imTextTitleBar;
        if (imTextTitleBar != null && (titleTextView = imTextTitleBar.getTitleTextView()) != null) {
            titleTextView.setTypeface(Typeface.defaultFromStyle(0));
        }
        View view2 = this.rootView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view2 = null;
        }
        setSelectMemberHeadListView((SelectedMemberHeadListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.xov));
        View view3 = this.rootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view3 = null;
        }
        setMemberListView((FadingEdgeRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.qpe));
        View view4 = this.rootView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view4 = null;
        }
        setSendBottomLayout((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.n_f_res_0x7f0a5fab));
        View view5 = this.rootView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view5 = null;
        }
        setTvSend((DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._29__res_0x7f0abdc5));
        View view6 = this.rootView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view6 = null;
        }
        setStatusView((DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.uje));
        initParams();
        initViews();
        initHintView();
        initViewModel();
        RelationMemberListViewModel mMemberListViewModel = getMMemberListViewModel();
        if (mMemberListViewModel != null) {
            mMemberListViewModel.f = this.mCurrentType;
            mMemberListViewModel.Il1(this.mInitSharePackage);
            mMemberListViewModel.w = this.mInitShareContent;
            mMemberListViewModel.z = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getExperimentService().LJJJJJ();
        }
        RelationMemberListViewModel mMemberListViewModel2 = getMMemberListViewModel();
        if (mMemberListViewModel2 != null) {
            mMemberListViewModel2.refresh();
        }
        View view7 = this.rootView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return view7;
    }

    public static /* synthetic */ void hideSystemUi$default(SideSlipDialogFragment sideSlipDialogFragment, Window window, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = true;
            }
            sideSlipDialogFragment.hideSystemUi(window, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hideSystemUi");
    }
}
