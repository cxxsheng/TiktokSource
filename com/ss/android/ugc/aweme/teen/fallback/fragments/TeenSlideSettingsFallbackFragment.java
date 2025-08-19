package com.ss.android.ugc.aweme.teen.fallback.fragments;

import X.C781620Ueb;
import X.C818910Vxe;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS56S0100000_19;
import Y.AConsumerS106S0100000_19;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.teen.host.service.TeenInnerServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class TeenSlideSettingsFallbackFragment extends AbsFragment {
    public Map<Integer, View> c = new LinkedHashMap();
    public String d;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/fallback/fragments/TeenSlideSettingsFallbackFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenSlideSettingsFallbackFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ImmersionBar.with(this).destroy();
        this.c.clear();
    }

    public final void uV() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        final FragmentActivity activity = getActivity();
        if (activity != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow())) != null) {
            TimonTransmit.android_view_View_postDelayed(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Runnable() { // from class: X.08R3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1303660jv7 c1303660jv7LIZ = C23462091d.LIZ(activity);
                    c1303660jv7LIZ.getClass();
                    c1303660jv7LIZ.a.LIZ(c1303660jv7LIZ.Yk1("teen_page_feed_fallback"));
                }
            }, 1000L);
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

    public static void vV(View view, Function1 clickBlock) {
        Intrinsics.checkNotNullParameter(clickBlock, "clickBlock");
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, clickBlock, 1114));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36, types: [T, java.lang.Boolean] */
    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_p_res_0x7f0aaade);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.statusBarView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            if (!TiktokSkinHelper.isNightMode()) {
                immersionBarWith.statusBarDarkFont(true);
            }
            immersionBarWith.init();
        }
        if (ComplianceServiceProvider.teenModeService().isU14()) {
            TeenInnerServiceImpl.LJI().LIZIZ().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS891S0100000_7(this, 550), 222), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(488), 222));
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue() && (ComplianceServiceProvider.teenModeService().isU14() || C818910Vxe.LIZ.LJI().getCache().booleanValue())) {
            TeenInnerServiceImpl.LJI().LJFF().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS888S0100000_4(this, 735), 222));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.z52), new ACListenerS56S0100000_19(this, 78));
        vV(_$_findCachedViewById(R.id.z55), new ALambdaS903S0100000_19(this, 654));
        vV(_$_findCachedViewById(R.id.z_g_res_0x7f0aaad5), AFLambdaS377S0000000_19.get$arr$(487));
        vV(_$_findCachedViewById(R.id.z_h_res_0x7f0aaad6), new ALambdaS891S0100000_7(this, 549));
        if (C781620Ueb.LIZ().LIZ()) {
            _$_findCachedViewById(R.id.z3m).setVisibility(0);
            vV(_$_findCachedViewById(R.id.z3m), new ALambdaS903S0100000_19(this, 653));
        } else {
            _$_findCachedViewById(R.id.z3m).setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d368b, viewGroup, false);
    }
}
