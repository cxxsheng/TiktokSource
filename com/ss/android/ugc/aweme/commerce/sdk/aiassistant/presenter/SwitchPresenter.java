package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.presenter;

import X.C03LC;
import X.C1641606Od;
import Y.ACListenerS41S0100000_3;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelperKt;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.fragment.ECShoppingGuideFragmentParams;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideActivityViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SwitchPresenter {
    public static void LIZ(View view, ECShoppingGuideFragmentParams eCShoppingGuideFragmentParams) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        final Activity activity;
        ShoppingGuideActivityViewModel shoppingGuideActivityViewModelLIZ;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0wx_res_0x7f0aaf11);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0wz_res_0x7f0aaf13)) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0wy_res_0x7f0aaf12)) == null) {
            return;
        }
        Boolean boolValueOf = null;
        if (eCShoppingGuideFragmentParams != null) {
            boolValueOf = Boolean.valueOf(eCShoppingGuideFragmentParams.getShowSwitchBtn());
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS41S0100000_3(view, 296));
            Context context = view.getContext();
            if ((context instanceof Activity) && context != null && (shoppingGuideActivityViewModelLIZ = C1641606Od.LIZ(context)) != null && (mutableLiveData = shoppingGuideActivityViewModelLIZ.e) != null) {
                mutableLiveData.observeForever(new C03LC(new ALambdaS888S0100000_4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 161)));
            }
            ShoppingGuideActivityViewModel shoppingGuideActivityViewModelLIZ2 = C1641606Od.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getContext());
            if (shoppingGuideActivityViewModelLIZ2 != null) {
                final Keva keva = (Keva) shoppingGuideActivityViewModelLIZ2.f.getValue();
                if (!keva.getBoolean("has_show_guide_switch_tips", false)) {
                    Context context2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getContext();
                    if ((context2 instanceof Activity) && (activity = (Activity) context2) != null) {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "SwitchPresenter_tryShowGuideSwitchTips");
                        transmitHandler.postDelayed(new Runnable() { // from class: X.0XSo
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (activity.isDestroyed()) {
                                    return;
                                }
                                keva.storeBoolean("has_show_guide_switch_tips", true);
                                DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                                builder.setUseDefaultView(true);
                                builder.setNeedArrow(true);
                                builder.setBubbleText("可以切换助手啦");
                                builder.showAsDropDown(true);
                                DuxPopover duxPopoverBuild = builder.build();
                                PopoverHelperKt.showPopoverSmartly(duxPopoverBuild, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 80, false, duxPopoverBuild.getMeasuredWidth(), -(duxPopoverBuild.getMeasuredWidth() - C047S.LIZ(38)), C047S.LIZ(10), false);
                            }
                        }, 2000L);
                    }
                }
            }
        }
    }
}
