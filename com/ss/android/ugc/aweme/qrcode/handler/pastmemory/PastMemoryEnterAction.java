package com.ss.android.ugc.aweme.qrcode.handler.pastmemory;

import X.C1388120m7L;
import X.C1388140m7N;
import X.C1388190m7S;
import X.InterfaceC1388170m7Q;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.config.FlavorConfig;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesLaunchService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS502S0200000_29;

/* loaded from: classes24.dex */
public final class PastMemoryEnterAction implements IRouteAction {
    public static final C1388190m7S Companion = new Object() { // from class: X.0m7S
    };

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        FragmentActivity fragmentActivity;
        if (AccountProxyService.userService().isLogin() && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            if (str == null) {
                return Boolean.FALSE;
            }
            if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (!(currentActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) currentActivity) == null) {
                    return Boolean.FALSE;
                }
            }
            Iterator<InterfaceC1388170m7Q> it = C1388140m7N.LIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C1388120m7L c1388120m7LLIZ = it.next().LIZ(fragmentActivity, bundle, str);
                if (c1388120m7LLIZ != null) {
                    if (c1388120m7LLIZ != null) {
                        if (c1388120m7LLIZ.LIZIZ) {
                            return Boolean.TRUE;
                        }
                        LaunchConfig launchConfig = c1388120m7LLIZ.LIZ;
                        if (launchConfig != null) {
                            FlavorConfig flavorConfig = FlavorConfig.INSTANCE;
                            flavorConfig.ensureFlavorSet();
                            if (flavorConfig.getFlavor() == 1) {
                                AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
                                asyncServiceAsyncSpi.withDialog(fragmentActivity);
                                asyncServiceAsyncSpi.execute(new ALambdaS502S0200000_29(fragmentActivity, launchConfig, 56));
                            }
                            flavorConfig.ensureFlavorSet();
                            if (flavorConfig.getFlavor() == 0) {
                                IMemoriesLaunchService.DefaultImpls.startMemoriesFeedsPage$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().launchService(), fragmentActivity, launchConfig, null, 4, null);
                            }
                            return Boolean.TRUE;
                        }
                    }
                }
            }
            return Boolean.FALSE;
        }
        return Boolean.FALSE;
    }
}
