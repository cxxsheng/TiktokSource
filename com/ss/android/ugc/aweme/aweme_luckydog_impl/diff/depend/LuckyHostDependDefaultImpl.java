package com.ss.android.ugc.aweme.aweme_luckydog_impl.diff.depend;

import X.C1147990fs2;
import X.InterfaceC1144120fln;
import X.InterfaceC1145480fnz;
import X.InterfaceC1159510gAc;
import X.InterfaceC1159620gAn;
import X.InterfaceC968180bC1;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig;
import com.bytedance.ug.sdk.luckyhost.api.depend.ILuckyHostBridgeConfig;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.diff.bridge.LuckyHostBridgeConfigDefaultImpl;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.diff.ui.LuckyCatUIConfigDefaultImpl;
import com.ss.android.ugc.aweme.goldbooster_api.ILuckyHostDependApi;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService;
import com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdSdkService;
import com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyHostDependDefaultImpl implements ILuckyHostDependApi {
    public static volatile LuckyHostDependDefaultImpl LIZ;

    public static LuckyHostDependDefaultImpl LJII() {
        if (LIZ == null) {
            synchronized (LuckyHostDependDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new LuckyHostDependDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.ILuckyHostDependApi
    public final InterfaceC1159510gAc LIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.ILuckyHostDependApi
    public final InterfaceC968180bC1 LIZIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.ILuckyHostDependApi
    public final InterfaceC1159620gAn LJFF() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.ILuckyHostDependApi
    public final ILuckyCatUIConfig LIZJ() {
        return new LuckyCatUIConfigDefaultImpl();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.ILuckyHostDependApi
    public final ILuckyHostBridgeConfig LIZLLL() {
        return new LuckyHostBridgeConfigDefaultImpl();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.ILuckyHostDependApi
    public final void LJ(Activity activity, String str, Bundle bundle, final InterfaceC1144120fln interfaceC1144120fln) {
        if (str == null) {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterFrom = ");
        sb.append(str);
        C1147990fs2.LIZLLL("LuckyDogAccountConfig", StringBuilderCache.release(sb));
        AccountProxyService.showLogin(activity, str, "luckydog", null, new AccountProxyService.OnLoginCallback() { // from class: X.0flo
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                if (AccountProxyService.userService().isLogin()) {
                    InterfaceC1144120fln interfaceC1144120fln2 = interfaceC1144120fln;
                    if (interfaceC1144120fln2 != null) {
                        interfaceC1144120fln2.loginSuccess();
                        return;
                    }
                    return;
                }
                InterfaceC1144120fln interfaceC1144120fln3 = interfaceC1144120fln;
                if (interfaceC1144120fln3 == null) {
                    return;
                }
                interfaceC1144120fln3.loginFailed(-1, "");
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultCancelled(Bundle bundle2) {
                InterfaceC1144120fln interfaceC1144120fln2 = interfaceC1144120fln;
                if (interfaceC1144120fln2 != null) {
                    interfaceC1144120fln2.loginFailed(2, "login cancel");
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.ILuckyHostDependApi
    public final void LJI(Context context, String str, String str2, JSONObject jSONObject, final InterfaceC1145480fnz interfaceC1145480fnz) {
        IRewardedAdSdkService iRewardedAdSdkServiceLIZ = RewardedAdSdkService.LIZ();
        if (iRewardedAdSdkServiceLIZ != null) {
            iRewardedAdSdkServiceLIZ.loadAndShowRewardedVideoAd(context, str2, str, jSONObject, new RewardedVideoAdListener() { // from class: X.0fny
                @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener
                public final void onSuccess() {
                }

                @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener
                public final void onError(int i, String str3, JSONObject jSONObject2) {
                    InterfaceC1145480fnz interfaceC1145480fnz2 = interfaceC1145480fnz;
                    if (interfaceC1145480fnz2 != null) {
                        interfaceC1145480fnz2.LIZ(90040, i, str3);
                    }
                }

                @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener
                public final void onComplete(int i, int i2, int i3) {
                    if (i >= i2) {
                        InterfaceC1145480fnz interfaceC1145480fnz2 = interfaceC1145480fnz;
                        if (interfaceC1145480fnz2 != null) {
                            interfaceC1145480fnz2.onSuccess();
                            return;
                        }
                        return;
                    }
                    InterfaceC1145480fnz interfaceC1145480fnz3 = interfaceC1145480fnz;
                    if (interfaceC1145480fnz3 == null) {
                        return;
                    }
                    interfaceC1145480fnz3.LIZ(90042, -1, "");
                }
            });
        }
    }
}
