package com.ss.android.ugc.aweme.favorites.ui;

import X.C1920630zyE;
import X.C19270310Kk;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.api.ICollectOpenChildTabStatusHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes33.dex */
public final class CollectPrivacyStatusManageFragment extends AmeBaseFragment implements View.OnClickListener {
    public static int g = -1;
    public Map<Integer, View> c = new LinkedHashMap();
    public final ViewModelLazy d = new ViewModelLazy(Reflection.getOrCreateKotlinClass(CollectPrivacyStatusManageViewModel.class), new ALambdaS857S0100000_26(new ALambdaS869S0100000_38((Fragment) this, 211), 248), AFLambdaS322S0000000_24.get$arr$(363));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(263));
    public boolean f;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/favorites/ui/CollectPrivacyStatusManageFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CollectPrivacyStatusManageFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        xV().Zk1();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final CollectPrivacyStatusManageViewModel xV() {
        return (CollectPrivacyStatusManageViewModel) this.d.getValue();
    }

    public final void uV() {
        boolean z;
        Object next;
        for (Map.Entry entry : ((Map) this.e.getValue()).entrySet()) {
            Iterator<T> it = C19270310Kk.LIZIZ.LJIJJ().LIZLLL().iterator();
            while (true) {
                z = true;
                if (it.hasNext()) {
                    next = it.next();
                    if (((C1920630zyE) next).LIZ() == ((Number) entry.getKey()).intValue()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1920630zyE c1920630zyE = (C1920630zyE) next;
            if (c1920630zyE != null) {
                if (c1920630zyE.LIZIZ() != ICollectOpenChildTabStatusHelper.CollectChildTabStatus.OPEN_TAB.getStatus()) {
                    z = false;
                }
                CommonItemView commonItemView = (CommonItemView) entry.getValue();
                if (commonItemView != null) {
                    commonItemView.setChecked(z);
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            vV(this, view);
        } else {
            OperateMonitor.onClick(view, CollectPrivacyStatusManageFragment.class.getName());
            vV(this, view);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final View wV(C1920630zyE c1920630zyE, boolean z) {
        View viewInflate = LayoutInflater.from(requireContext()).inflate(R.layout.__res_0x7f0d3328, (ViewGroup) null);
        if (viewInflate instanceof CommonItemView) {
            CommonItemView commonItemView = (CommonItemView) viewInflate;
            commonItemView.setLeftText(c1920630zyE.LIZJ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, this);
            commonItemView.setChecked(z);
            commonItemView.setId(View.generateViewId());
            SceneContextHookUtil.setViewInvokePoint(commonItemView, "com.ss.android.ugc.aweme.favorites.ui.CollectPrivacyStatusManageFragment.getChildTabControlView()");
            ((Map) this.e.getValue()).put(Integer.valueOf(c1920630zyE.LIZ()), viewInflate);
        }
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006c A[PHI: r2
      0x006c: PHI (r2v9 java.lang.String) = (r2v5 java.lang.String), (r2v10 java.lang.String) binds: [B:17:0x006a, B:15:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r9, android.os.Bundle r10) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.favorites.ui.CollectPrivacyStatusManageFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x01cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void vV(com.ss.android.ugc.aweme.favorites.ui.CollectPrivacyStatusManageFragment r17, android.view.View r18) {
        /*
            Method dump skipped, instructions count: 613
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.favorites.ui.CollectPrivacyStatusManageFragment.vV(com.ss.android.ugc.aweme.favorites.ui.CollectPrivacyStatusManageFragment, android.view.View):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d32c0, viewGroup, false);
    }

    public static void zV(String str, String str2, String str3) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "privacy_setting");
        eventMapBuilder.appendParam("tab_name", str);
        eventMapBuilder.appendParam("from_status", str2);
        eventMapBuilder.appendParam("to_status", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_tab_privacy_button_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.favorites.ui.CollectPrivacyStatusManageFragment", "com.ss.android.ugc.aweme.favorites.ui.CollectPrivacyStatusManageFragment", "mobCollectChildTabPrivacyChanged", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
