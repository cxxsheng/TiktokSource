package com.ss.android.ugc.aweme.im.sdk.relations.select;

import X.AbstractC397190Fb0;
import X.C1104904Ds;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS696S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.CallingInviteFiendBottomSheetFragmentV2;
import com.ss.android.ugc.aweme.im.sdk.relations.IndexView;
import com.ss.android.ugc.aweme.im.sdk.relations.SearchHeadListView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes54.dex */
public abstract class BaseSelectModelViewFragment<VM extends AbstractC397190Fb0<?>> extends BaseSelectFragment<VM> {
    public ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public BottomSheetDialog f10834t;
    public final boolean u = true;
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8((BaseSelectModelViewFragment) this, 297));

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public boolean JV() {
        return !(this instanceof CallingInviteFiendBottomSheetFragmentV2);
    }

    public View getCloseView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public int getLayoutResId() {
        return R.layout.__res_0x7f0d183f;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/relations/select/BaseSelectModelViewFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseSelectModelViewFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean handleOnResume() {
        return true;
    }

    public abstract String jW();

    public int kW() {
        return R.color.TextReverse3;
    }

    public View lW() {
        return null;
    }

    public abstract void oW();

    public void pW() {
    }

    public void updateConfirmButton() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public void updateTitleBar() {
        updateConfirmButton();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final TextView OV() {
        ViewGroup viewGroup = this.s;
        if (viewGroup != null) {
            return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.lqa);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final IndexView PV() {
        ViewGroup viewGroup = this.s;
        if (viewGroup != null) {
            return (IndexView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.lqd);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final C1104904Ds RV() {
        ViewGroup viewGroup = this.s;
        if (viewGroup != null) {
            return (C1104904Ds) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.lqe);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public SearchHeadListView WV() {
        ViewGroup viewGroup = this.s;
        if (viewGroup != null) {
            return (SearchHeadListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.w98);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final RecyclerView getMemberListView() {
        ViewGroup viewGroup = this.s;
        if (viewGroup != null) {
            return (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qpe);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final DmtStatusView getStatusView() {
        ViewGroup viewGroup = this.s;
        if (viewGroup != null) {
            return (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.uje);
        }
        return null;
    }

    public final DmtTextView hW() {
        return (DmtTextView) this.v.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final ViewGroup getDecorView() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        BottomSheetDialog bottomSheetDialog = this.f10834t;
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

    public final int mW() {
        if (PlatformAbility.LIZIZ.getPad().LJI()) {
            return (Math.min(UIUtils.getScreenHeight(getContext()), UIUtils.getScreenWidth(getContext())) * 3) / 4;
        }
        return (UIUtils.getScreenHeight(getContext()) * 3) / 4;
    }

    public final void nW() {
        Object systemService;
        InputMethodManager inputMethodManager;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        try {
            FragmentActivity activity = getActivity();
            IBinder windowToken = null;
            if (activity != null) {
                systemService = activity.getSystemService("input_method");
            } else {
                systemService = null;
            }
            if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                FragmentActivity activity2 = getActivity();
                if (activity2 != null && (window = activity2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                    windowToken = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWindowToken();
                }
                inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.rel.sel2.bas212", "hisofinpifnee", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Object parent;
        View viewFindViewById;
        View viewFindViewById2;
        TextView textView;
        View viewFindViewById3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.initParams();
        Context context = getContext();
        if (context != null) {
            this.f10834t = PlatformAbility.LIZIZ.getPad().LJIILIIL(this, context, R.style.__res_0x7f1208a2);
        }
        BottomSheetDialog bottomSheetDialog = this.f10834t;
        if (bottomSheetDialog != null) {
            ViewGroup viewGroup = this.s;
            Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.view.View");
            bottomSheetDialog.setContentView(viewGroup);
        }
        BottomSheetDialog bottomSheetDialog2 = this.f10834t;
        if (bottomSheetDialog2 != null && (viewFindViewById3 = bottomSheetDialog2.findViewById(R.id.pl3)) != null) {
            viewFindViewById3.getLayoutParams().height = mW();
        }
        BottomSheetDialog bottomSheetDialog3 = this.f10834t;
        int i = 8;
        if (bottomSheetDialog3 != null && (textView = (TextView) bottomSheetDialog3.findViewById(R.id._0nn_res_0x7f0aad8b)) != null) {
            if (StringUtils.isEmpty(getTitle())) {
                textView.setVisibility(8);
            } else {
                textView.setText(getTitle());
            }
        }
        DmtTextView dmtTextViewHW = hW();
        if (dmtTextViewHW != null) {
            dmtTextViewHW.setText(jW());
            dmtTextViewHW.setBackground(ContextCompat.getDrawable(dmtTextViewHW.getContext(), R.color.__res_0x7f06002e));
            dmtTextViewHW.setTextColor(kW());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewHW, new ACListenerS40S0100000_2(this, 2891));
        }
        View viewLW = lW();
        if (viewLW != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLW, new ACListenerS40S0100000_2(this, 2889));
        }
        View closeView = getCloseView();
        if (closeView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(closeView, new ACListenerS40S0100000_2(this, 2890));
        }
        BottomSheetDialog bottomSheetDialog4 = this.f10834t;
        if (bottomSheetDialog4 != null && (viewFindViewById2 = bottomSheetDialog4.findViewById(R.id.w98)) != null) {
            if (this.u) {
                i = 0;
            }
            viewFindViewById2.setVisibility(i);
        }
        ViewGroup viewGroup2 = this.s;
        if (viewGroup2 != null) {
            parent = viewGroup2.getParent();
        } else {
            parent = null;
        }
        BottomSheetBehavior.from((View) parent).setPeekHeight(mW());
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getMain(), null, new BaseSelectModelViewFragment$initDialogView$8(this, null), 2, null);
        BottomSheetDialog bottomSheetDialog5 = this.f10834t;
        if (bottomSheetDialog5 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(bottomSheetDialog5, new ADListenerS696S0100000_2(this, 13));
        }
        TV().LIZ(CollectionsKt__CollectionsKt.mutableListOf("active", "inRoom", "inChatGroup"));
        BottomSheetDialog bottomSheetDialog6 = this.f10834t;
        if (bottomSheetDialog6 != null && (viewFindViewById = bottomSheetDialog6.findViewById(R.id.kkm)) != null) {
            ViewCompat.setNestedScrollingEnabled(viewFindViewById, false);
        }
        super.onViewCreated(view, bundle);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        Intrinsics.checkNotNull(viewOnCreateView, "null cannot be cast to non-null type android.view.ViewGroup");
        this.s = (ViewGroup) viewOnCreateView;
        Context context = getContext();
        if (context != null) {
            return new FrameLayout(context);
        }
        return null;
    }
}
