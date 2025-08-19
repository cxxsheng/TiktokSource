package com.ss.android.ugc.aweme.account.business.accountmanager;

import X.C0VTW;
import X.C1261510ip8;
import X.C1261570ipE;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS106S0100000_19;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.accountmanager.ThirdAccountInfoActivity;
import com.ss.android.ugc.aweme.account.experiment.PassportErrorInterceptRefactorExp;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.network.NetworkProxyAccount;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import org.reactivestreams.Publisher;

/* loaded from: classes13.dex */
public final class ThirdAccountInfoActivity extends AmeActivity {
    public TextView a;
    public View b;
    public CommonItemView c;
    public CommonItemView d;
    public CommonItemView e;
    public final ThirdAccountInfoActivity f = this;

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.acc6.ThirdAccountInfoActivity", "com_ss_android_ugc_aweme_account_business_accountmanager_ThirdAccountInfoActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ac.bu.acc6.ThirdAccountInfoActivity", "com_ss_android_ugc_aweme_account_business_accountmanager_ThirdAccountInfoActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0VTQ, X.0VTW] */
    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ThirdAccountInfoActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d016f);
        View viewFindViewById = findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.a = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.back_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.b = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.mfp);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.c = (CommonItemView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id._03p_res_0x7f0ab025);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.d = (CommonItemView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.f_9_res_0x7f0a2d08);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.e = (CommonItemView) viewFindViewById5;
        TextView textView = this.a;
        CommonItemView commonItemView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
            textView = null;
        }
        textView.setText(getString(R.string.__res_0x7f118d13));
        View view = this.b;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backButton");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 1249));
        CommonItemView commonItemView2 = this.c;
        if (commonItemView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unbind");
        } else {
            commonItemView = commonItemView2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, new ACListenerS40S0100000_2(this, 1250));
        final ?? r5 = new C0VTW() { // from class: X.0VTQ
            @Override // X.C0VTW
            public final void LIZ(C0VTR c0vtr) {
                String strLIZIZ;
                List<C0VTU> listLIZ;
                if (c0vtr != null) {
                    strLIZIZ = c0vtr.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                if (Intrinsics.areEqual(strLIZIZ, "success")) {
                    ThirdAccountInfoActivity thirdAccountInfoActivity = this.LIZ;
                    thirdAccountInfoActivity.getClass();
                    C0VTV c0vtvLIZ = c0vtr.LIZ();
                    if (c0vtvLIZ != null && (listLIZ = c0vtvLIZ.LIZ()) != null) {
                        for (C0VTU c0vtu : listLIZ) {
                            Integer numLIZIZ = c0vtu.LIZIZ();
                            if (numLIZIZ != null) {
                                if (numLIZIZ.intValue() == 13) {
                                    CommonItemView commonItemView3 = thirdAccountInfoActivity.d;
                                    if (commonItemView3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("toutiaoAndXiguaText");
                                        commonItemView3 = null;
                                    }
                                    commonItemView3.setRightText(c0vtu.LIZ());
                                } else if (numLIZIZ.intValue() == 36) {
                                    CommonItemView commonItemView4 = thirdAccountInfoActivity.e;
                                    if (commonItemView4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("dongchediText");
                                        commonItemView4 = null;
                                    }
                                    commonItemView4.setRightText(c0vtu.LIZ());
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
                DuxToast.showText(this.LIZ.f, R.string.__res_0x7f115484);
            }
        };
        if (PassportErrorInterceptRefactorExp.LIZ()) {
            BDAccountDelegate.getCommonRequestProxy().LJI("/passport/user/get_connect_profile/", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("connect_aid_list", "13,36")), new AbsApiCall<CommonRequestResponse>() { // from class: X.0VTP
                @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                public final void onResponse(BaseApiResponse baseApiResponse) {
                    JSONObject jSONObject;
                    C0VTR c0vtr = null;
                    if (baseApiResponse == null) {
                        jSONObject = null;
                    } else {
                        try {
                            jSONObject = baseApiResponse.result;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.acc6.ThirdAccountInfoFetch$requestRecommendLoginInfo$1", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                            AccountLog.LIZLLL("ThirdAccountInfoFetch", th);
                        }
                    }
                    c0vtr = (C0VTR) GsonUtil.fromJson(String.valueOf(jSONObject), C0VTR.class);
                    r5.LIZ(c0vtr);
                }
            });
            return;
        }
        NetworkProxyAccount networkProxyAccount = NetworkProxyAccount.LIZ;
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("connect_aid_list", "13,36"));
        networkProxyAccount.getClass();
        NetworkProxyAccount.LIZLLL("/passport/user/get_connect_profile/", mapMapOf).LJIILL(new Function() { // from class: X.0VTS
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                final String response = (String) obj;
                Intrinsics.checkNotNullParameter(response, "response");
                return new Publisher() { // from class: X.0VTT
                    @Override // org.reactivestreams.Publisher
                    public final void subscribe(InterfaceC1631510sRu<? super C0VTR> interfaceC1631510sRu) {
                        Object objFromJson = GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), response, (Class<Object>) C0VTR.class);
                        Object obj2 = objFromJson;
                        if (objFromJson == null) {
                            obj2 = null;
                        }
                        interfaceC1631510sRu.onNext(obj2);
                    }
                };
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19((C0VTW) r5, 76), 36), new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19((C0VTW) r5, 77), 36));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ThirdAccountInfoActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
