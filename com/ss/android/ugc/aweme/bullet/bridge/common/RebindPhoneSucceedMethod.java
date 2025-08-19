package com.ss.android.ugc.aweme.bullet.bridge.common;

import X.AbstractC1506330pC0;
import X.C19512111Fk;
import X.InterfaceC537170KvI;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserResponse;
import com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.ALambdaS242S0300000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class RebindPhoneSucceedMethod extends AbstractC1506330pC0 {
    public static final /* synthetic */ int b = 0;
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RebindPhoneSucceedMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "rebindPhoneSucceed";
    }

    public static void LIZIZ(Context context, String str) {
        EventBusWrapper.post(new Object() { // from class: X.0VHG
        });
        Intent intent = new Intent(context, (Class<?>) SettingAccountAndSafetyActivity.class);
        intent.putExtra("KEY_EXTRA_REFRESH_USER_INFO", true);
        intent.putExtra("KEY_EXTRA_REFRESH_MOBILE", str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(final JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        final Context context = getContext();
        if (context != null) {
            String strOptString = params.optString("mobile");
            if (IMExtensionsKt.isNonNullOrEmpty(strOptString) && strOptString != null) {
                User curUser = AccountProxyService.userService().getCurUser();
                if (curUser != null) {
                    curUser.setBindPhone(strOptString);
                }
                LIZIZ(context, strOptString);
                iReturn.onSuccess(new JSONObject());
                return;
            }
            final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: com.ss.android.ugc.aweme.bullet.bridge.common.RebindPhoneSucceedMethod$handle$1$handler$1
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        LJI(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                public final void LJI(Message msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == 0) {
                        Object obj = msg.obj;
                        if (obj instanceof User) {
                            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                            Object obj2 = msg.obj;
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
                            iAccountUserServiceUserService.updateCurUser((User) obj2, "rebind_phone_succeed_js_method");
                        } else if (obj instanceof UserResponse) {
                            IAccountUserService iAccountUserServiceUserService2 = AccountProxyService.userService();
                            Object obj3 = msg.obj;
                            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.presenter.UserResponse");
                            iAccountUserServiceUserService2.updateCurUser(((UserResponse) obj3).getUser(), "rebind_phone_succeed_js_method");
                        }
                        AccountProxyService.userService().refreshPassportUser(new ALambdaS242S0300000_19(params, this, context, 16));
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "RebindPhoneSucceedMethod_handle_handler");
            C19512111Fk.LIZIZ.queryProfileResponseWithDoubleId(transmitHandler, AccountProxyService.userService().getCurUserId(), AccountProxyService.userService().getCurSecUserId(), null, 0, -1);
        }
    }
}
