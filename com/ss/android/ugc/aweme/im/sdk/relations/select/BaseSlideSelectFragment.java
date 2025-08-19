package com.ss.android.ugc.aweme.im.sdk.relations.select;

import X.AbstractC397190Fb0;
import X.C1104904Ds;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.CallingInviteFiendLandScapeFragmentV2;
import com.ss.android.ugc.aweme.im.sdk.relations.IndexView;
import com.ss.android.ugc.aweme.im.sdk.relations.SearchHeadListView;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSlideSelectFragment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes54.dex */
public abstract class BaseSlideSelectFragment<VM extends AbstractC397190Fb0<?>> extends BaseSelectFragment<VM> {
    public DrawerLayout s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f10835t;
    public final boolean u = true;
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8((BaseSlideSelectFragment) this, 298));

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public boolean JV() {
        return !(this instanceof CallingInviteFiendLandScapeFragmentV2);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public int getLayoutResId() {
        return R.layout.__res_0x7f0d183f;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/relations/select/BaseSlideSelectFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseSlideSelectFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean handleOnResume() {
        return true;
    }

    public void jW() {
    }

    public abstract String kW();

    public int lW() {
        return R.color.TextReverse3;
    }

    public abstract void nW();

    public void updateConfirmButton() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public void updateTitleBar() {
        updateConfirmButton();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final ViewGroup getDecorView() {
        return getDecorView();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final TextView OV() {
        ViewGroup viewGroup = this.f10835t;
        if (viewGroup != null) {
            return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.lqa);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final IndexView PV() {
        ViewGroup viewGroup = this.f10835t;
        if (viewGroup != null) {
            return (IndexView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.lqd);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final C1104904Ds RV() {
        ViewGroup viewGroup = this.f10835t;
        if (viewGroup != null) {
            return (C1104904Ds) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.lqe);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public SearchHeadListView WV() {
        ViewGroup viewGroup = this.f10835t;
        if (viewGroup != null) {
            return (SearchHeadListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.w98);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final RecyclerView getMemberListView() {
        ViewGroup viewGroup = this.f10835t;
        if (viewGroup != null) {
            return (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qpe);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final DmtStatusView getStatusView() {
        ViewGroup viewGroup = this.f10835t;
        if (viewGroup != null) {
            return (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.uje);
        }
        return null;
    }

    public final DmtTextView hW() {
        return (DmtTextView) this.v.getValue();
    }

    public final void mW() {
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.rel.sel2.bas219", "hisofinpifnee", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        int screenHeight;
        Intrinsics.checkNotNullParameter(view, "view");
        super.initParams();
        ViewGroup viewGroup = this.f10835t;
        if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.pl3)) != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
            if (PlatformAbility.LIZIZ.getPad().LJI()) {
                screenHeight = (Math.min(UIUtils.getScreenHeight(getContext()), UIUtils.getScreenWidth(getContext())) * 3) / 4;
            } else {
                screenHeight = (UIUtils.getScreenHeight(getContext()) * 3) / 4;
            }
            layoutParams.width = screenHeight;
        }
        ViewGroup viewGroup2 = this.f10835t;
        int i = 8;
        if (viewGroup2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._0nn_res_0x7f0aad8b)) != null) {
            if (StringUtils.isEmpty(getTitle())) {
                textView.setVisibility(8);
            } else {
                textView.setText(getTitle());
            }
        }
        DmtTextView dmtTextViewHW = hW();
        if (dmtTextViewHW != null) {
            dmtTextViewHW.setText(kW());
            Context context = dmtTextViewHW.getContext();
            jW();
            dmtTextViewHW.setBackground(ContextCompat.getDrawable(context, R.color.__res_0x7f06002e));
            dmtTextViewHW.setTextColor(lW());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewHW, new ACListenerS40S0100000_2(this, 2892));
        }
        ViewGroup viewGroup3 = this.f10835t;
        if (viewGroup3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.w98)) != null) {
            if (this.u) {
                i = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(i);
        }
        TV().LIZ(CollectionsKt__CollectionsKt.mutableListOf("active", "inRoom", "inChatGroup"));
        DrawerLayout drawerLayout = this.s;
        if (drawerLayout != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(drawerLayout, R.id.qen)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2893));
        }
        DrawerLayout drawerLayout2 = this.s;
        if (drawerLayout2 != null) {
            drawerLayout2.addDrawerListener(new DrawerLayout.DrawerListener(this) { // from class: X.04rZ
                public final /* synthetic */ BaseSlideSelectFragment<AbstractC397190Fb0<?>> LIZ;

                @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
                public final void onDrawerOpened(View drawerView) {
                    Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                }

                @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
                public final void onDrawerSlide(View drawerView, float f) {
                    Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                }

                @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
                public final void onDrawerStateChanged(int i2) {
                }

                {
                    this.LIZ = this;
                }

                @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
                public final void onDrawerClosed(View drawerView) {
                    Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                    this.LIZ.finish();
                }
            });
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getMain(), null, new BaseSlideSelectFragment$initSlideView$6(this, null), 2, null);
        super.onViewCreated(view, bundle);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d180b, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.drawerlayout.widget.DrawerLayout");
        this.s = (DrawerLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        Intrinsics.checkNotNull(viewOnCreateView, "null cannot be cast to non-null type android.view.ViewGroup");
        this.f10835t = (ViewGroup) viewOnCreateView;
        DrawerLayout drawerLayout = this.s;
        if (drawerLayout != null && (viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(drawerLayout, R.id.qrw)) != null) {
            viewGroup2.addView(this.f10835t);
        }
        return this.s;
    }
}
