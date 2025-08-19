package com.ss.android.ugc.aweme.im.sdk.searchshare;

import X.C0G0D;
import X.C1084600eDn;
import X.C1360660lP3;
import X.C1376980lpN;
import X.C1435805cv;
import X.C1707880uR5;
import X.C1740710vI2;
import X.C1748690vUu;
import X.C1748700vUv;
import X.C1754310vdy;
import X.C1840520xt1;
import X.C1840650xtE;
import X.C1841940xvJ;
import X.C1842280xvr;
import X.C1842410xw4;
import X.C1845760y1T;
import X.C1848800y6N;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C1DEC;
import X.C580120MiN;
import X.InterfaceC1751310vZ8;
import X.InterfaceC1840010xsC;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS712S0100000_28;
import Y.AObjectS148S0100000_8;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.coremedia.iso.boxes.UserBox;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.compatible.LegacyLoggerKt;
import com.ss.android.ugc.aweme.im.picker.monitor.ContactSelectPanelMonitor;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.group.PreloadGroupListManager;
import com.ss.android.ugc.aweme.im.sdk.group.utils.CreateGroupHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.SearchHeadListView;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.CreateGroupAndShareListAdapter;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS74S0500000_36;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public abstract class CreateGroupAndShareSelectFragment extends BaseSelectFragment<RelationMemberListViewModel> {
    public static final int S = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 4.0f);
    public static final int T = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 46.0f);
    public static final int U = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 16.0f);
    public ViewGroup A;
    public SearchHeadListView B;
    public View C;
    public boolean D;
    public TextView E;
    public final String F;
    public final Lazy G;
    public List<? extends IMContact> H;
    public BottomSheetDialog I;

    /* renamed from: J, reason: collision with root package name */
    public final TransmitHandler f10849J;
    public boolean K;
    public C1842410xw4 L;
    public Callback<C1842280xvr> M;
    public IImShareCallback N;

    /* renamed from: O, reason: collision with root package name */
    public InterfaceC1840010xsC f10850O;
    public ITipParams P;
    public boolean Q;
    public boolean R;
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 734));

    /* renamed from: t, reason: collision with root package name */
    public String f10851t = "";
    public LinkedHashSet<IMContact> u;
    public List<String> v;
    public boolean w;
    public SharePackage x;
    public List<? extends SharePackage> y;
    public BaseContent z;

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "group_create";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean VV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public int getLayoutResId() {
        return R.layout.__res_0x7f0d1805;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/searchshare/CreateGroupAndShareSelectFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CreateGroupAndShareSelectFragment";
    }

    public void nW() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final SearchHeadListView WV() {
        return this.B;
    }

    public int lW() {
        return C1840650xtE.LIZIZ;
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public void onSearchViewClickGetFocus() {
        C1848800y6N.LJJIJIL();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.D = false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final BaseSelectListAdapter<IMContact> getMAdapter() {
        return (BaseSelectListAdapter) this.G.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final RecyclerView getMemberListView() {
        ViewGroup viewGroup = this.A;
        if (viewGroup != null) {
            return (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qpe);
        }
        return null;
    }

    @Override // X.AbstractC1866010yY8, com.aweme.im.platform.host.model.pad.IMPadComponent
    public final C1DEC getPadAdaptDialogConfig() {
        return new C1DEC(R.color.BGPrimary, null, true, 990);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final DmtStatusView getStatusView() {
        ViewGroup viewGroup = this.A;
        if (viewGroup != null) {
            return (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.uje);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() {
        String string = getString(R.string.__res_0x7f114bcf);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final ImTextTitleBar getTitleBar() {
        ViewGroup viewGroup = this.A;
        if (viewGroup != null) {
            return (ImTextTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.title_bar);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean handleOnResume() {
        if (UV().sl1()) {
            return true;
        }
        return false;
    }

    public final View kW() {
        ViewGroup viewGroup = this.A;
        if (viewGroup != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.fel);
        }
        return null;
    }

    public int mW() {
        return ((Number) this.s.getValue()).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0010 A[PHI: r1
      0x0010: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:7:0x000e, B:5:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void YV() {
        /*
            r3 = this;
            super.YV()
            com.ss.android.ugc.aweme.im.service.model.EnterRelationParams r0 = r3.k
            java.lang.String r2 = ""
            if (r0 == 0) goto Ld
            java.lang.String r1 = r0.F
            if (r1 != 0) goto L10
        Ld:
            r1 = r2
            if (r0 == 0) goto L15
        L10:
            java.lang.String r0 = r0.E
            if (r0 == 0) goto L15
            r2 = r0
        L15:
            r0 = 0
            X.C1838230xpK.LIZIZ(r1, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment.YV():void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void cW() {
        SearchHeadListView searchHeadListView = this.B;
        if (searchHeadListView != null) {
            searchHeadListView.LIZJ();
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final ViewGroup getDecorView() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        BottomSheetDialog bottomSheetDialog = this.I;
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

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        if (this.g != null && !this.D) {
            this.D = true;
            KeyboardUtils.LIZ(this, getView(), new C1360660lP3(this));
        }
    }

    public View createHeaderView() {
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d18f2, null);
        this.B = (SearchHeadListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.w98);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        oW((ViewGroup) viewInflate);
        return viewInflate;
    }

    public final String getAwemeId() {
        SharePackage sharePackage;
        Object obj;
        Bundle extras;
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null) {
            sharePackage = enterRelationParams.b;
        } else {
            sharePackage = null;
        }
        String strLJIIZILJ = PlatformAbility.LIZIZ.getAwemeComment().LJIIZILJ(sharePackage);
        if (strLJIIZILJ == null) {
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                obj = extras.get("item_id_string");
            } else {
                obj = null;
            }
            if (!(obj instanceof String)) {
                return null;
            }
            return (String) obj;
        }
        return strLJIIZILJ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        IImShareCallback iImShareCallback;
        super.onDestroy();
        QmiHandler.removeCallbacksAndMessages2(this.f10849J, null);
        if (UV().f == 0) {
            PreloadGroupListManager.LIZ("CreateGroupAndShareSelectFragment", false);
        }
        if (!this.K) {
            C1842410xw4 c1842410xw4 = this.L;
            if (c1842410xw4 != null) {
                RelationPanelData relationPanelData = new RelationPanelData();
                relationPanelData.setShareStatus(3);
                c1842410xw4.run(relationPanelData);
            }
            SharePackage sharePackage = UV().v;
            if (sharePackage != null && (iImShareCallback = this.N) != null) {
                iImShareCallback.onShareCancel(sharePackage);
            }
        }
        pW();
    }

    public CreateGroupAndShareSelectFragment() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.F = string;
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 302));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CreateGroupAndShareSelectFragment_<init>_uiHandler");
        this.f10849J = transmitHandler;
    }

    @Override // X.AbstractC1866010yY8, com.aweme.im.platform.host.model.pad.IMPadComponent
    public final void executePadAdaptOperation() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup viewGroup = this.A;
        LinearLayout.LayoutParams layoutParams = null;
        if (viewGroup != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0w2_res_0x7f0aaf16);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qpe);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams.topMargin = 0;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, marginLayoutParams);
                }
            }
        }
        View view = this.g;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            if (layoutParams3 instanceof LinearLayout.LayoutParams) {
                layoutParams = (LinearLayout.LayoutParams) layoutParams3;
            }
            if (layoutParams == null) {
                layoutParams = new LinearLayout.LayoutParams(-1, -2);
            }
            layoutParams.width = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViewModel() {
        Object systemService;
        super.initViewModel();
        UV().vl1(3);
        LinkedHashSet<IMContact> linkedHashSet = this.u;
        if (linkedHashSet != null) {
            UV().Gl1(C1748700vUv.LJIIJJI(CollectionsKt___CollectionsKt.toList(linkedHashSet)));
        }
        UV().H0 = this.v;
        UV().P0 = this.w;
        if (UV().f == 0) {
            PreloadGroupListManager.LIZ("CreateGroupAndShareSelectFragment", true);
        }
        Context context = getContext();
        if (context != null) {
            systemService = context.getSystemService("accessibility");
        } else {
            systemService = null;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            ((LiveData) UV().N.getValue()).observe(this, new AObjectS148S0100000_8(this, 18));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public void initViews() throws Resources.NotFoundException {
        TextView textView;
        Resources resources;
        View viewKW;
        addHeaderView(createHeaderView());
        super.initViews();
        C1854550yFe.LJJLIIIIJ(UV().f);
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null && enterRelationParams.P > C1840650xtE.LIZ && (viewKW = kW()) != null) {
            ViewGroup.LayoutParams layoutParams = viewKW.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = U;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewKW, layoutParams);
        }
        ViewGroup viewGroup = this.A;
        String string = null;
        if (viewGroup != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.fef);
        } else {
            textView = null;
        }
        this.E = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 2898));
        }
        TextView textView2 = this.E;
        Context context = getContext();
        if (context != null && (resources = context.getResources()) != null) {
            string = resources.getString(R.string.__res_0x7f114bd0);
        }
        C1435805cv.LIZJ(textView2, string);
        getMAdapter().registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0xw2
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                final EditText editText;
                super.onChanged();
                SearchHeadListView searchHeadListView = this.LIZ.B;
                if (searchHeadListView != null && (editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchHeadListView, R.id.w8m)) != null) {
                    final boolean zIsFocused = editText.isFocused();
                    SearchHeadListView searchHeadListView2 = this.LIZ.B;
                    if (searchHeadListView2 != null) {
                        TimonTransmit.android_view_View_postDelayed(searchHeadListView2, new Runnable() { // from class: X.0xw5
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
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void showEmptyView() {
        if (UV().sl1()) {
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

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public void initParams() {
        SharePackage sharePackage;
        String str;
        ImTextTitleBar titleBar;
        View leftView;
        SharePackage sharePackage2;
        super.initParams();
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null) {
            this.u = enterRelationParams.x;
            this.v = enterRelationParams.p2;
            this.w = enterRelationParams.y;
            this.p = enterRelationParams.d;
            String str2 = enterRelationParams.E;
            if (str2 == null) {
                str2 = "CreateGroupAndShareSelectFragment";
            }
            this.f10851t = str2;
            SharePackage sharePackage3 = enterRelationParams.b;
            this.x = sharePackage3;
            List<? extends SharePackage> list = enterRelationParams.h;
            this.y = list;
            BaseContent baseContentLIZ = null;
            if (sharePackage3 == null && C1748690vUu.LIZIZ(list)) {
                List<? extends SharePackage> list2 = this.y;
                if (list2 != null) {
                    sharePackage2 = (SharePackage) CollectionsKt___CollectionsKt.getOrNull(list2, 0);
                } else {
                    sharePackage2 = null;
                }
                this.x = sharePackage2;
            }
            if ((Intrinsics.areEqual(this.f10851t, "long_press") || Intrinsics.areEqual(this.f10851t, "direct_share") || ((Boolean) DisableSearchShareGroupReportSettings.LIZ.getValue()).booleanValue()) && (sharePackage = this.x) != null) {
                if (!Intrinsics.areEqual(sharePackage.getItemType(), "sticker") && !Intrinsics.areEqual(sharePackage.getItemType(), "music") && !Intrinsics.areEqual(sharePackage.getItemType(), "template")) {
                    new C1854550yFe();
                    if (this.z == null) {
                        str = "";
                    } else {
                        str = "chat_forward";
                    }
                    C1854550yFe.LLILZIL(sharePackage, null, true, false, str, "create_group");
                } else {
                    new C1854550yFe();
                    C1854550yFe.LLILZIL(sharePackage, null, true, false, "create_group", "create_group");
                }
                sharePackage.getExtras().getString("im_share_notice_text");
            }
            SharePackage sharePackage4 = this.x;
            if (sharePackage4 != null) {
                baseContentLIZ = C1841940xvJ.LIZ(sharePackage4);
            }
            this.z = baseContentLIZ;
            BaseContent.wrapForward(baseContentLIZ, enterRelationParams.H);
            if (TextUtils.equals(this.f10851t, "long_press") && (titleBar = getTitleBar()) != null && (leftView = titleBar.getLeftView()) != null) {
                leftView.setVisibility(8);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009f A[PHI: r4
      0x009f: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:35:0x009d, B:33:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void pW() {
        /*
            r13 = this;
            boolean r0 = r13.R
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r13.R = r0
            boolean r0 = r13.K
            if (r0 == 0) goto Lf
            X.C1376980lpN.LIZIZ()
        Lf:
            X.0Fb0 r0 = r13.UV()
            androidx.lifecycle.MutableLiveData<java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact>> r0 = r0.f1555m
            java.lang.Object r1 = r0.getValue()
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L40
            java.util.ArrayList r8 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r8.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L2c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L45
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.im.service.model.IMContact r0 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r0
            java.lang.String r0 = r0.getUidS()
            r8.add(r0)
            goto L2c
        L40:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
        L45:
            X.0Fb0 r0 = r13.UV()
            com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel r0 = (com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel) r0
            java.util.List<java.lang.String> r2 = r0.L0
            if (r2 != 0) goto L54
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L54:
            java.util.Iterator r1 = r2.iterator()
        L58:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lc0
            java.lang.Object r0 = r1.next()
            boolean r0 = r8.contains(r0)
            if (r0 != 0) goto L58
            r10 = 1
        L69:
            androidx.recyclerview.widget.RecyclerView r0 = r13.getMemberListView()
            r12 = 0
            if (r0 == 0) goto Lbe
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.getLayoutManager()
        L74:
            boolean r0 = r0 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 == 0) goto Lbc
            androidx.recyclerview.widget.RecyclerView r0 = r13.getMemberListView()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r0.getLayoutManager()
            java.lang.String r0 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            int r11 = r1.findLastVisibleItemPosition()
        L8e:
            boolean r0 = r13.K
            r3 = r0 ^ 1
            com.ss.android.ugc.aweme.im.service.model.EnterRelationParams r0 = r13.k
            java.lang.String r5 = ""
            if (r0 == 0) goto L9c
            java.lang.String r4 = r0.F
            if (r4 != 0) goto L9f
        L9c:
            r4 = r5
            if (r0 == 0) goto La4
        L9f:
            java.lang.String r0 = r0.E
            if (r0 == 0) goto La4
            r5 = r0
        La4:
            boolean r6 = r13.Q
            int r9 = r2.size()
            com.ss.android.ugc.aweme.im.service.model.EnterRelationParams r0 = r13.k
            if (r0 == 0) goto Lb6
            com.ss.android.ugc.aweme.im.service.model.CreateGroupParams r0 = r0.j
            if (r0 == 0) goto Lb6
            java.util.Map r12 = r0.getMobExt()
        Lb6:
            r2 = 0
            r7 = r2
            X.C1376980lpN.LIZ(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        Lbc:
            r11 = 0
            goto L8e
        Lbe:
            r0 = r12
            goto L74
        Lc0:
            r10 = 0
            goto L69
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment.pW():void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public void updateTitleBar() throws Resources.NotFoundException {
        boolean z;
        String string;
        TextView textView = this.E;
        if (textView != null) {
            int iQl1 = UV().ql1();
            if (iQl1 >= mW()) {
                z = true;
            } else {
                z = false;
            }
            textView.setEnabled(z);
            boolean zIsEnabled = textView.isEnabled();
            int i = R.string.__res_0x7f114bcf;
            if (zIsEnabled) {
                textView.setBackgroundResource(R.drawable.__res_0x7f080181);
                Context context = getContext();
                Intrinsics.checkNotNull(context);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
                if (UV().v == null) {
                    string = getString(R.string.__res_0x7f114bcf);
                } else if (iQl1 > 1) {
                    Context context2 = getContext();
                    Intrinsics.checkNotNull(context2);
                    string = context2.getResources().getString(R.string.__res_0x7f114bd2, Integer.valueOf(iQl1));
                } else {
                    Context context3 = getContext();
                    Intrinsics.checkNotNull(context3);
                    string = context3.getResources().getString(R.string.__res_0x7f114bd0);
                }
                textView.setText(string);
                return;
            }
            textView.setBackgroundResource(R.drawable.im_create_group_and_share_btn_bg);
            Context context4 = getContext();
            Intrinsics.checkNotNull(context4);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context4, R.color.__res_0x7f060187));
            if (UV().v != null) {
                i = R.string.__res_0x7f114bd0;
            }
            textView.setText(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void dW() {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment.dW():void");
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    /* renamed from: jW, reason: merged with bridge method [inline-methods] */
    public RelationMemberListViewModel IV(LifecycleOwner lifecycleOwner) throws IllegalAccessException {
        ViewModel viewModel;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ALambdaS920S0100000_36 aLambdaS920S0100000_36 = new ALambdaS920S0100000_36(this, 408);
        if (lifecycleOwner instanceof Fragment) {
            viewModel = ViewModelProviders.of((Fragment) lifecycleOwner, this.f10833m).get(RelationMemberListViewModel.class.getName(), (Class<ViewModel>) RelationMemberListViewModel.class);
            aLambdaS920S0100000_36.invoke(viewModel);
        } else if (lifecycleOwner instanceof FragmentActivity) {
            viewModel = ViewModelProviders.of((FragmentActivity) lifecycleOwner, this.f10833m).get(RelationMemberListViewModel.class.getName(), (Class<ViewModel>) RelationMemberListViewModel.class);
            aLambdaS920S0100000_36.invoke(viewModel);
        } else {
            throw new IllegalAccessException("owner must be either FragmentActivity or Fragment");
        }
        return (RelationMemberListViewModel) viewModel;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberSearched(List<? extends IMContact> list) {
        if (list != null && !list.isEmpty()) {
            DmtStatusView statusView = getStatusView();
            if (statusView != null) {
                statusView.setVisibility(8);
            }
            RecyclerView memberListView = getMemberListView();
            if (memberListView != null) {
                C1707880uR5.LJFF(memberListView);
            }
            View viewKW = kW();
            if (viewKW != null) {
                C1707880uR5.LJFF(viewKW);
            }
        } else {
            showEmptyView();
            RecyclerView memberListView2 = getMemberListView();
            if (memberListView2 != null) {
                C1707880uR5.LIZLLL(memberListView2);
            }
            View viewKW2 = kW();
            if (viewKW2 != null) {
                C1707880uR5.LIZLLL(viewKW2);
            }
        }
        getMAdapter().LLLLZLL(list);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberSelected(List<? extends IMContact> list) {
        int size;
        int size2;
        super.onMemberSelected(list);
        Integer value = UV().l.getValue();
        if (value != null && value.intValue() == 1) {
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            List<? extends IMContact> list2 = this.H;
            if (list2 != null) {
                size2 = list2.size();
            } else {
                size2 = 0;
            }
            IMContact iMContact = null;
            if (size > size2) {
                if (list != null) {
                    iMContact = (IMContact) CollectionsKt___CollectionsKt.lastOrNull((List) list);
                }
                if ((iMContact instanceof IMUser) && iMContact != null) {
                    if (((ArrayList) UV().M).contains(iMContact)) {
                        ((ArrayList) UV().M).remove(iMContact);
                    }
                    ((ArrayList) UV().M).add(0, iMContact);
                    SearchHeadListView searchHeadListView = this.B;
                    if (searchHeadListView != null) {
                        searchHeadListView.LIZ();
                    }
                    SearchHeadListView searchHeadListView2 = this.B;
                    if (searchHeadListView2 != null) {
                        searchHeadListView2.LIZJ();
                    }
                }
            }
        }
        this.H = list;
    }

    public final ViewGroup oW(ViewGroup container) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(container, "container");
        SearchHeadListView searchHeadListView = (SearchHeadListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.w98);
        if (searchHeadListView != null) {
            searchHeadListView.setSoftInputMode(16);
        }
        ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.ka__res_0x7f0a4648).getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            int i = S;
            marginLayoutParams.setMarginStart(i);
            marginLayoutParams.setMarginEnd(i);
            marginLayoutParams.leftMargin = i;
            marginLayoutParams.rightMargin = i;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.c1r);
        this.C = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(searchHeadListView, 2897));
        }
        C1435805cv.LIZJ(this.C, container.getContext().getResources().getString(R.string.__res_0x7f113bee));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.w8m);
        if (textView != null) {
            textView.setHint(R.string.__res_0x7f11490b);
        }
        if (!this.D) {
            KeyboardUtils.LIZ(this, getView(), new C1360660lP3(this));
            this.D = true;
        }
        return container;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public void onMemberLoaded(List<? extends IMContact> list) {
        int size;
        ContactSelectPanelMonitor.LIZIZ(null, null);
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        C1840520xt1.LIZ(size, null, false);
        super.onMemberLoaded(list);
        RecyclerView memberListView = getMemberListView();
        if (memberListView != null) {
            C1707880uR5.LJFF(memberListView);
        }
        View viewKW = kW();
        if (viewKW != null) {
            C1707880uR5.LJFF(viewKW);
        }
        if (list != null && !list.isEmpty()) {
            RecyclerView memberListView2 = getMemberListView();
            if (memberListView2 != null) {
                C1707880uR5.LJFF(memberListView2);
            }
            RecyclerView memberListView3 = getMemberListView();
            if (memberListView3 != null) {
                memberListView3.smoothScrollToPosition(0);
            }
            TextView textView = this.E;
            if (textView != null) {
                textView.setVisibility(0);
            }
        } else {
            RecyclerView memberListView4 = getMemberListView();
            if (memberListView4 != null) {
                C1707880uR5.LIZLLL(memberListView4);
            }
            TextView textView2 = this.E;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            if (getMAdapter() instanceof CreateGroupAndShareListAdapter) {
                BaseSelectListAdapter<IMContact> mAdapter = getMAdapter();
                Intrinsics.checkNotNull(mAdapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.CreateGroupAndShareListAdapter");
                CreateGroupAndShareListAdapter createGroupAndShareListAdapter = (CreateGroupAndShareListAdapter) mAdapter;
                if (!createGroupAndShareListAdapter.G) {
                    ContactSelectPanelMonitor.LIZ(0);
                    C1840520xt1.LIZIZ();
                    createGroupAndShareListAdapter.G = true;
                }
            }
        }
        Throwable th = UV().F;
        if (th != null) {
            String message = th.getMessage();
            C1376980lpN.LIZIZ = false;
            C1376980lpN.LIZJ = null;
            C1376980lpN.LIZLLL = -1;
            C1376980lpN.LJ = message;
        }
    }

    public final void hW(List<? extends IMContact> selectedList, Function1<? super Conversation, Unit> function1) {
        String str;
        String str2;
        String str3;
        String str4;
        Bundle bundle;
        String string;
        Bundle bundle2;
        Long longOrNull;
        IMUser iMUser;
        String uid;
        Intrinsics.checkNotNullParameter(selectedList, "selectedList");
        this.Q = true;
        C1376980lpN.LIZIZ();
        showRequestLoading();
        String str5 = this.f10851t;
        EnterRelationParams enterRelationParams = this.k;
        String string2 = null;
        if (enterRelationParams != null) {
            str = enterRelationParams.F;
        } else {
            str = null;
        }
        C1854550yFe.LJJJLZIJ(str5, str);
        CreateGroupHelper createGroupHelper = C1754310vdy.LIZ;
        CreateGroupParams createGroupParams = new CreateGroupParams();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(selectedList, 10));
        for (IMContact iMContact : selectedList) {
            if ((iMContact instanceof IMUser) && (iMUser = (IMUser) iMContact) != null && (uid = iMUser.getUid()) != null) {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid);
            } else {
                longOrNull = null;
            }
            arrayList.add(Long.valueOf(C0G0D.LJII(longOrNull)));
        }
        createGroupParams.addUserIdList(arrayList);
        EnterRelationParams enterRelationParams2 = this.k;
        if (enterRelationParams2 != null) {
            str2 = enterRelationParams2.F;
        } else {
            str2 = null;
        }
        createGroupParams.setFrom(str2);
        Pair[] pairArr = new Pair[5];
        EnterRelationParams enterRelationParams3 = this.k;
        if (enterRelationParams3 != null) {
            str3 = enterRelationParams3.F;
        } else {
            str3 = null;
        }
        pairArr[0] = TuplesKt.to("enter_from", str3);
        EnterRelationParams enterRelationParams4 = this.k;
        if (enterRelationParams4 != null) {
            str4 = enterRelationParams4.E;
        } else {
            str4 = null;
        }
        pairArr[1] = TuplesKt.to("enter_method", str4);
        pairArr[2] = TuplesKt.to("call_from", "CreateGroupAndShareSelectFragment");
        pairArr[3] = TuplesKt.to("qos_type", "create_group_panel");
        pairArr[4] = TuplesKt.to(UserBox.TYPE, this.F);
        createGroupParams.setMobTechnicalExt(MapsKt__MapsKt.mapOf(pairArr));
        createGroupParams.setShowGroupPasswordCard(true);
        HashMap map = new HashMap();
        EnterRelationParams enterRelationParams5 = this.k;
        if (enterRelationParams5 != null && (bundle = enterRelationParams5.H0) != null && (string = bundle.getString("show_reason")) != null && StringExtKt.isNotNullOrEmpty(string)) {
            EnterRelationParams enterRelationParams6 = this.k;
            if (enterRelationParams6 != null && (bundle2 = enterRelationParams6.H0) != null) {
                string2 = bundle2.getString("show_reason");
            }
            map.put("show_reason", string2);
        }
        createGroupParams.setCallbackForInner(new ALambdaS74S0500000_36(this, (CreateGroupAndShareSelectFragment) function1, (Function1<? super Conversation, Unit>) createGroupParams, (CreateGroupParams) selectedList, (List<? extends IMContact>) map, (HashMap<String, String>) 0));
        createGroupHelper.getClass();
        CreateGroupHelper.LIZ(createGroupParams);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        BottomSheetDialog bottomSheetDialogLJIILIIL;
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        ViewParent parent;
        ViewParent parent2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup.LayoutParams layoutParams2;
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        int i2 = this.p;
        if (i2 != 49 && i2 != 51) {
            InterfaceC1751310vZ8 pad = PlatformAbility.LIZIZ.getPad();
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            bottomSheetDialogLJIILIIL = pad.LJIILIIL(this, context, R.style.__res_0x7f1208a2);
        } else {
            InterfaceC1751310vZ8 pad2 = PlatformAbility.LIZIZ.getPad();
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            bottomSheetDialogLJIILIIL = pad2.LJIILIIL(this, context2, R.style.__res_0x7f1208a0);
        }
        this.I = bottomSheetDialogLJIILIIL;
        if (bottomSheetDialogLJIILIIL != null) {
            ViewGroup viewGroup = this.A;
            Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.view.View");
            bottomSheetDialogLJIILIIL.setContentView(viewGroup);
        }
        BottomSheetDialog bottomSheetDialog = this.I;
        if (bottomSheetDialog != null && (window = bottomSheetDialog.getWindow()) != null) {
            window.setWindowAnimations(R.style.__res_0x7f1208ea);
        }
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams == null || (i = enterRelationParams.P) == 0) {
            i = C1840650xtE.LIZ;
        }
        if (PlatformAbility.LIZIZ.getPad().LJIIJ(this.I)) {
            ViewGroup viewGroup2 = this.A;
            if (viewGroup2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.oxu)) != null && (layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams()) != null) {
                layoutParams2.height = lW();
            }
        } else {
            ViewGroup viewGroup3 = this.A;
            if (viewGroup3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.pl3)) != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                layoutParams.height = i;
            }
        }
        ViewGroup viewGroup4 = this.A;
        View view2 = null;
        if (viewGroup4 != null) {
            parent = viewGroup4.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof View) {
            view2 = (View) parent;
        }
        BottomSheetBehavior.from(view2).setPeekHeight(i);
        ViewGroup viewGroup5 = this.A;
        if (viewGroup5 != null && (parent2 = viewGroup5.getParent()) != null) {
            parent2.requestDisallowInterceptTouchEvent(true);
        }
        BottomSheetDialog bottomSheetDialog2 = this.I;
        if (bottomSheetDialog2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog2);
        }
        BottomSheetDialog bottomSheetDialog3 = this.I;
        if (bottomSheetDialog3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(bottomSheetDialog3, new ADListenerS712S0100000_28(this, 15));
        }
        ContactSelectPanelMonitor.LJI();
        C1866710yZG.LJFF("select_panel_enter", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_new_panel", "0")));
        C1376980lpN.LIZ = System.currentTimeMillis();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        if (viewOnCreateView instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) viewOnCreateView;
        } else {
            viewGroup2 = null;
        }
        this.A = viewGroup2;
        if (getContext() == null) {
            return null;
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new FrameLayout(context);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public void latestSelectContactCallback(IMContact iMContact, int i, boolean z, boolean z2) {
        String str;
        if (z) {
            if (z2) {
                str = "select";
            } else {
                str = "cancel";
            }
            C1848800y6N.LJJIJL(i, str);
        }
    }

    public static boolean rW(SharePackage sharePackage, BaseContent baseContent, List list, IImShareCallback iImShareCallback) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        new C1854550yFe();
        C1854550yFe.LLILZIL(sharePackage, (IMContact) list.get(0), false, false, "chat_forward", "create_group");
        sharePackage.getExtras().putString("click_from", "create_group");
        LegacyLoggerKt.LJII(sharePackage, "", list);
        C1084600eDn.LIZIZ(sharePackage, list, "create_group", false, null, 12);
        C580120MiN.LIZIZ(sharePackage, string, list);
        PlatformAbility.LIZIZ.getPlayable().LIZ(null, sharePackage.getExtras().getString("item_id_string"));
        return C1845760y1T.LJFF(list, null, sharePackage, baseContent, iImShareCallback, null);
    }
}
