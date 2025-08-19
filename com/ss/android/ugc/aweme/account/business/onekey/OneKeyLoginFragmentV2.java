package com.ss.android.ugc.aweme.account.business.onekey;

import X.C0VBA;
import X.C0VD0;
import X.C0VEN;
import X.C1111104Gc;
import X.C797760VBb;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.text.Spannable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.integration.ui.IntegratedLoginFragmentDelegate;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginFragmentV2;
import com.ss.android.ugc.aweme.account.business.onekey.ui.OneKeyLoginBottomView;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginLimitLargeFontExp;
import com.ss.android.ugc.aweme.account.service.flavor.DouyinAccountFlavorService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.service.mayaPreLogin.IIMMayaPreLoginService;
import com.ss.android.ugc.aweme.im.service.mayaPreLogin.IMDefaultPreLoginServiceImpl;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public class OneKeyLoginFragmentV2 extends BaseOneKeyLogicFragment {
    public Map<Integer, View> V0 = new LinkedHashMap();
    public Observer<BreakPointUpdate> b1;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "OneKeyLoginFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/onekey/OneKeyLoginFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "OneKeyLoginFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final boolean kW(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment, X.InterfaceC798150VCo
    public final boolean lb() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Integer HV() {
        return Integer.valueOf(R.string.__res_0x7f1154a1);
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void _$_clearFindViewByIdCache() {
        this.V0.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment
    public final Spannable oW() {
        return pW();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Function0<Unit> zV() {
        return new ALambdaS850S0100000_19(this, 211);
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment
    public final void rW() {
        Intrinsics.checkNotNullParameter(this, "loginView");
        this.U = new C0VBA(this, this);
    }

    @Override // X.InterfaceC798150VCo
    public final C0VD0 AC() {
        return new C0VD0(R.id.theme_background_image, R.id._0f5_res_0x7f0aac5a, R.id.one_key_login, R.id.one_key_login_guide_title, R.id.e88, 96);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        if (!IPadCommonServiceDelegate.INSTANCE.isPad() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return R.layout.__res_0x7f0d039c;
        }
        return R.layout.__res_0x7f0d039b;
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.b1;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment
    public final void uW() {
        if (!BV().LIZ()) {
            C0VEN.LIZIZ.LJIILJJIL(getContext());
            NV((TextView) _$_findCachedViewById(R.id.one_key_login_guide_title), null);
        }
    }

    public final void vW() {
        ConstraintLayout constraintLayout;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = getView();
        if (view2 != null && (constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.one_key_login_layout)) != null && (view = getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.one_key_login_scroll_view)) != null) {
            constraintLayout.setMinimumHeight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredHeight());
            constraintLayout.setMinHeight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredHeight());
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        cW().LIZ(this.S, this);
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View _$_findCachedViewById(int i) {
        if (this.V0 == null) {
            this.V0 = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.V0.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.V0.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment, X.C0VBD
    public final void updateViewWithPhoneInfo(OneLoginPhoneBean phone) {
        TextView textView;
        Intrinsics.checkNotNullParameter(phone, "phone");
        super.updateViewWithPhoneInfo(phone);
        View view = getView();
        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c6n)) != null) {
            ViewExtensionsKt.LJIIIIZZ(textView);
            CallScope callScope = new CallScope();
            if (DouyinAccountFlavorService.LJIILLIIL().isCurrentAppCallOnAdapted()) {
                CallResult callResult = callScope.getCallResult();
                C0VEN.LIZIZ.LJIILJJIL(getContext());
                callResult.value = Unit.INSTANCE;
                callScope.setHasMatched(true);
            }
            if (!callScope.getHasMatched()) {
                CallResult callResult2 = callScope.getCallResult();
                String from = phone.getFrom();
                Intrinsics.checkNotNullExpressionValue(from, "getFrom(...)");
                textView.setText(getString(R.string.__res_0x7f11649b, C797760VBb.LIZ(from)));
                callResult2.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(final View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.W = null;
        if (BV().LIZ() && !KV()) {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone((ConstraintLayout) _$_findCachedViewById(R.id.one_key_login_layout));
            constraintSet.connect(R.id.one_key_login_guide_title, 3, R.id._0f5_res_0x7f0aac5a, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 35, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet.applyTo((ConstraintLayout) _$_findCachedViewById(R.id.one_key_login_layout));
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.one_key_login_phone_number);
        if (textView != null) {
            if (AccountLoginLimitLargeFontExp.LIZ()) {
                C1111104Gc.LIZJ(textView, 36.0f);
            } else {
                textView.setTextSize(2, 36.0f);
            }
        }
        if (IPadCommonServiceDelegate.INSTANCE.isPad() || IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(view.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0VBK
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    ViewTreeObserver viewTreeObserver;
                    this.vW();
                    View view2 = view;
                    if (view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this);
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) this);
            OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0VBL
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
                    Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
                    this.a.vW();
                }
            };
            duxWindowAdaptManager.getClass();
            this.b1 = DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p1k);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1269));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(view.getViewTreeObserver(), new ViewTreeObserver.OnDrawListener() { // from class: X.0VBM
            @Override // android.view.ViewTreeObserver.OnDrawListener
            public final void onDraw() {
                List<String> showPlatform;
                C798300VDd c798300VDd = C798360VDj.LIZ;
                c798300VDd.LIZLLL();
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                OneKeyLoginFragmentV2 oneKeyLoginFragmentV2 = this;
                HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_suggest_method", "one_click"));
                OneKeyLoginBottomView oneKeyLoginBottomView = (OneKeyLoginBottomView) oneKeyLoginFragmentV2._$_findCachedViewById(R.id.one_key_login_third_party_login);
                if (oneKeyLoginBottomView != null && (showPlatform = oneKeyLoginBottomView.getShowPlatform()) != null) {
                    for (String str : showPlatform) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(C0VHK.LIZJ(str));
                        sb.append("_is_show");
                        mapHashMapOf.put(StringBuilderCache.release(sb), ProfileManager.VERSION);
                    }
                }
                oneKeyLoginFragmentV2.appendCommonParams(c793650Uy0, mapHashMapOf);
                c798300VDd.LJ("carrier_one_key", c793650Uy0);
                final View view2 = view;
                TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0VBS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(view2.getViewTreeObserver(), this);
                    }
                });
            }
        });
        IIMMayaPreLoginService iIMMayaPreLoginServiceLIZJ = IMDefaultPreLoginServiceImpl.LIZJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.one_key_login_phone_number);
        iIMMayaPreLoginServiceLIZJ.LIZ();
        ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id._43f_res_0x7f0ac94a);
        iLegouBizServiceLJJIJLIJ.LJIJ(new ALambdaS885S0100000_1(this, 46));
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(int i, String str, Scene scene, Step step, JSONObject extra) {
        String errorMsg = str;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (extra.optBoolean("flag_id") && this.T != null) {
            return super.onInterceptError(i, errorMsg, scene, step, extra);
        }
        if (IntegratedLoginFragmentDelegate.r.contains(Integer.valueOf(i))) {
            if (CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{6, 999}).contains(Integer.valueOf(i))) {
                errorMsg = "请先检查网络连接后重试";
            }
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV2, fragmentActivityRequireActivity, errorMsg, null, null, 0, false, null, false, 252, null);
            return true;
        }
        return super.onInterceptError(i, errorMsg, scene, step, extra);
    }
}
