package com.bytedance.user.engagement.sys.suggestion.service.impl;

import X.C0I04;
import X.C0I0I;
import X.C463080Hz5;
import X.C463170HzE;
import X.C463450Hzg;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.user.engagement.common.service.SettingsServiceImpl;
import com.bytedance.user.engagement.service.SysSuggestionService;
import com.bytedance.user.engagement.sys.suggestion.helper.UgEvent;
import com.bytedance.user.engagement.sys.suggestion.service.impl.DeviceRegisterServiceImpl;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes3.dex */
public final class DeviceRegisterServiceImpl {
    public static final DeviceRegisterServiceImpl LIZ = new DeviceRegisterServiceImpl();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public final void LIZ() {
        SysSuggestionChannelManagerServiceImpl sysSuggestionChannelManagerServiceImpl = SysSuggestionChannelManagerServiceImpl.LIZ;
        AFLambdaS306S0000000_10 callback = AFLambdaS306S0000000_10.get$arr$(116);
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SysSuggestionChannelManagerServiceImpl$initDeviceToken$1(callback, null), 2, null);
    }

    public final void LJ() {
        if (!LIZIZ.compareAndSet(false, true)) {
            C463080Hz5.LIZ("DeviceRegisterServiceImpl", "has started is true,do nothing");
            return;
        }
        C463080Hz5.LIZ("DeviceRegisterServiceImpl", "start");
        if (!SettingsServiceImpl.LIZ.LIZIZ().LJZI().LJFF() && TextUtils.isEmpty(C463450Hzg.LIZ())) {
            C463080Hz5.LIZ("DeviceRegisterServiceImpl", "[start]not update token because user not login and enableUpdateTokenForNotLoggedUser is false");
        } else {
            LIZJ(null, false);
        }
        C463080Hz5.LIZ("DeviceRegisterServiceImpl", "registerUidStatusListener");
        C0I04.LIZ.LIZ(new C0I0I() { // from class: X.0Hzf
            @Override // X.C0I0I
            public void onEvent(UgEvent event, String str) {
                Intrinsics.checkNotNullParameter(event, "event");
                int i = C0I0A.LIZ[event.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            C463080Hz5.LIZ("DeviceRegisterServiceImpl", "receive Logout event");
                            DeviceRegisterServiceImpl.LIZJ("passport_logout", false);
                            return;
                        }
                        return;
                    }
                    C463080Hz5.LIZ("DeviceRegisterServiceImpl", "receive Login event");
                    DeviceRegisterServiceImpl.LIZJ("passport_login", false);
                    return;
                }
                C463080Hz5.LIZ("DeviceRegisterServiceImpl", "receive SwitchAccount event");
                DeviceRegisterServiceImpl.LIZJ("passport_switch", false);
            }
        });
    }

    public static void LIZJ(String str, boolean z) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new DeviceRegisterServiceImpl$requestAndUploadDeviceToken$1(str, z, null), 2, null);
    }

    public static void LIZIZ(int i, String str, String str2, SysSuggestionService.SuggestionType suggestionType) {
        C463170HzE.a.LJJ(str2, false, i, str, suggestionType);
    }
}
