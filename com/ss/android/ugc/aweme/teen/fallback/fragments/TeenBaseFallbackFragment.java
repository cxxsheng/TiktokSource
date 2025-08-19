package com.ss.android.ugc.aweme.teen.fallback.fragments;

import X.InterfaceC1305120jxT;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.teen.host.utils.TeenPluginManager;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class TeenBaseFallbackFragment extends AbsFragment implements InterfaceC1305120jxT, View.OnAttachStateChangeListener {
    public Map<Integer, View> c = new LinkedHashMap();
    public DmtStatusView d;
    public boolean e;
    public boolean f;
    public TeenBaseFallbackFragment g;
    public List<InterfaceC1305120jxT> h;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/fallback/fragments/TeenBaseFallbackFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TeenBaseFallbackFragment";
    }

    public void initEvent() {
    }

    public abstract void wV(View view, Bundle bundle);

    public void _$_clearFindViewByIdCache() {
        this.c.clear();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        this.e = false;
        uV(false, false);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.e = true;
        uV(true, false);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        try {
            ImmersionBar.with(this).destroy();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.fal.fra15.tee40", "odesv", "java/lang/Throwable", ProfileManager.VERSION);
        }
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        List<InterfaceC1305120jxT> list;
        TeenBaseFallbackFragment teenBaseFallbackFragment = this.g;
        if (teenBaseFallbackFragment != null && (list = teenBaseFallbackFragment.h) != null) {
            ((ArrayList) list).remove(this);
        }
        super.onDetach();
        uV(false, false);
        this.g = null;
    }

    public final void xV() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("teen_special_version", "android_fallback");
        eventMapBuilderNewBuilder.appendParam("click_type", "retry");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_server_error_page_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.host.utils.TeenHostMobHelper", "com.ss.android.ugc.aweme.teen.host.utils.TeenHostMobHelper", "mobErrPageClick", "()V", "0");
        DmtStatusView dmtStatusView = this.d;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            String str = TeenPluginManager.LIZ;
            TeenPluginManager.LIZ(activity, new ALambdaS501S0200000_28(activity, this, 90));
        }
    }

    @Override // X.InterfaceC1305120jxT
    public final void S2(boolean z) {
        uV(z, false);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        uV(z, false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        uV(!z, true);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        uV(true, false);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        v.removeOnAttachStateChangeListener(this);
        uV(false, false);
    }

    public void vV(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (_$_findCachedViewById(R.id.status_bar) == null) {
            return;
        }
        _$_findCachedViewById(R.id.status_bar).getLayoutParams().height = StatusBarUtil.getStatusBarHeight();
    }

    public View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.c).get(Integer.valueOf(R.id.status_bar));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.status_bar)) != null) {
                this.c.put(Integer.valueOf(R.id.status_bar), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null && (parentFragment instanceof TeenBaseFallbackFragment)) {
            TeenBaseFallbackFragment teenBaseFallbackFragment = (TeenBaseFallbackFragment) parentFragment;
            this.g = teenBaseFallbackFragment;
            if (teenBaseFallbackFragment.h == null) {
                teenBaseFallbackFragment.h = new ArrayList();
            }
            List<InterfaceC1305120jxT> list = teenBaseFallbackFragment.h;
            if (list != null) {
                ((ArrayList) list).add(this);
            }
        }
        uV(true, false);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        vV(view);
        view.addOnAttachStateChangeListener(this);
        wV(view, bundle);
        initEvent();
        this.d = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v6v);
    }

    public final void uV(boolean z, boolean z2) {
        boolean z3;
        if (z == this.f) {
            return;
        }
        TeenBaseFallbackFragment teenBaseFallbackFragment = this.g;
        boolean z4 = false;
        if (teenBaseFallbackFragment == null) {
            z3 = this.e;
        } else {
            z3 = teenBaseFallbackFragment.f;
        }
        if (!z2) {
            z = isVisible();
        }
        boolean userVisibleHint = getUserVisibleHint();
        if (z3 && z && userVisibleHint) {
            z4 = true;
        }
        if (z4 != this.f) {
            this.f = z4;
            List<InterfaceC1305120jxT> list = this.h;
            if (list != null) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1305120jxT) it.next()).S2(z4);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3681, viewGroup, false);
    }
}
