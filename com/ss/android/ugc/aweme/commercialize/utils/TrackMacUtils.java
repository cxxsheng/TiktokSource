package com.ss.android.ugc.aweme.commercialize.utils;

import X.C459680Htb;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.commercialize.utils.TrackMacUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes20.dex */
public final class TrackMacUtils {
    public static final TrackMacUtils LIZ;
    public static volatile String LIZIZ;
    public static final Lazy LIZJ;

    static {
        TrackMacUtils trackMacUtils = new TrackMacUtils();
        LIZ = trackMacUtils;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(51));
        EventBusWrapper.register(trackMacUtils);
    }

    public static void LIZIZ() {
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            Task.call(new Callable() { // from class: X.0hcf
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    synchronized (TrackMacUtils.LIZ) {
                        TrackMacUtils.LIZIZ = C453370HjQ.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getMacBackground macAddress = ");
                        sb.append(TrackMacUtils.LIZIZ);
                        StringBuilderCache.release(sb);
                        ((Keva) TrackMacUtils.LIZJ.getValue()).storeString("key_mac_string", TrackMacUtils.LIZIZ);
                    }
                    return Unit.INSTANCE;
                }
            }, Task.BACKGROUND_EXECUTOR);
        }
    }

    public static String LIZ() {
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || ComplianceServiceProvider.businessService().isGuestMode()) {
            return null;
        }
        String str = LIZIZ;
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getMacAddress var macAddress = ");
            sb.append(LIZIZ);
            StringBuilderCache.release(sb);
            return LIZIZ;
        }
        LIZIZ = ((Keva) LIZJ.getValue()).getString("key_mac_string", null);
        String str2 = LIZIZ;
        if (str2 != null && str2.length() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getMacAddress keva macAddress = ");
            sb2.append(LIZIZ);
            StringBuilderCache.release(sb2);
            return LIZIZ;
        }
        LIZIZ();
        return null;
    }

    @Subscribe
    public final void onNetStateChangeEvent(C459680Htb c459680Htb) {
        if (NetworkStateManager.getInstance().LIZ()) {
            LIZIZ();
        }
    }
}
