package com.ss.android.ugc.aweme.bizmodule.c2feed.preload;

import X.C1002590c5W;
import X.C972830bJW;
import X.C974770bMe;
import X.C988360biZ;
import X.RunnableC547401y1;
import X.RunnableC994540bsX;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.preload.NearbyFeedPreloadManager;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyPreloadManager {
    public static final C972830bJW<NearbyPreloadManager> LIZIZ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(137));
    public final NearbyPageType LIZ;

    public NearbyPreloadManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
    }

    public final void LIZ(NearbyCities.CityBean cityBean) {
        String code;
        String str;
        String str2;
        String code2 = null;
        if (C1002590c5W.LIZIZ(this.LIZ).LIZ()) {
            C972830bJW<NearbyC2FeedPreloadManager> c972830bJW = NearbyC2FeedPreloadManager.f8721O;
            NearbyC2FeedPreloadManager nearbyC2FeedPreloadManagerLIZ = C974770bMe.LIZ(this.LIZ);
            if (nearbyC2FeedPreloadManagerLIZ != null) {
                if (cityBean != null) {
                    code2 = cityBean.getCode();
                }
                if (StringUtilsKt.isNonNullOrEmpty(code2)) {
                    nearbyC2FeedPreloadManagerLIZ.B = code2;
                    String str3 = "";
                    if (cityBean == null || (str = cityBean.districtCode) == null) {
                        str = "";
                    }
                    nearbyC2FeedPreloadManagerLIZ.C = str;
                    if (cityBean != null && (str2 = cityBean.adCode) != null) {
                        str3 = str2;
                    }
                    nearbyC2FeedPreloadManagerLIZ.D = str3;
                }
                if (nearbyC2FeedPreloadManagerLIZ.q) {
                    nearbyC2FeedPreloadManagerLIZ.j = true;
                    return;
                }
                return;
            }
            return;
        }
        NearbyFeedPreloadManager nearbyFeedPreloadManager = NearbyFeedPreloadManager.a;
        if (cityBean != null) {
            code = cityBean.getCode();
        } else {
            code = null;
        }
        if (((Boolean) NearbyFeedPreloadManager.n.getValue()).booleanValue()) {
            AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.01xE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(AppContextManager.INSTANCE.getApplicationContext(), "l3变更信息收到", 0));
                }
            });
        }
        if (StringUtilsKt.isNonNullOrEmpty(code)) {
            NearbyFeedPreloadManager.B = code;
            if (cityBean != null) {
                code2 = cityBean.districtCode;
            }
            NearbyFeedPreloadManager.C = code2;
        }
        if (!NearbyFeedPreloadManager.f8757t) {
            return;
        }
        if ((((Boolean) NearbyFeedPreloadManager.c.getValue()).booleanValue() && !NearbyFeedPreloadManager.u) || C988360biZ.LIZJ(NearbyPageType.TAB_NEARBY)) {
            return;
        }
        Lazy lazy = NearbyFeedPreloadManager.f;
        if (((Boolean) lazy.getValue()).booleanValue() && NearbyFeedPreloadManager.o < NearbyFeedPreloadManager.LIZLLL()) {
            if (!NearbyFeedPreloadManager.LIZ(ProfileManager.VERSION)) {
                return;
            }
            if (NearbyFeedPreloadManager.y && NearbyFeedPreloadManager.z) {
                NearbyFeedPreloadManager.r = "for l3 change";
            }
            nearbyFeedPreloadManager.LJI(1);
            return;
        }
        if (NearbyFeedPreloadManager.k) {
            return;
        }
        if (!((Boolean) NearbyFeedPreloadManager.g.getValue()).booleanValue() && (!((Boolean) lazy.getValue()).booleanValue() || NearbyFeedPreloadManager.o < NearbyFeedPreloadManager.LIZLLL())) {
            return;
        }
        NearbyFeedPreloadManager.k = true;
    }

    public final void LIZIZ(NearbyCities.CityBean cityBean) {
        if (cityBean == null) {
            return;
        }
        if (C1002590c5W.LIZIZ(this.LIZ).LIZ()) {
            C972830bJW<NearbyC2FeedPreloadManager> c972830bJW = NearbyC2FeedPreloadManager.f8721O;
            NearbyC2FeedPreloadManager nearbyC2FeedPreloadManagerLIZ = C974770bMe.LIZ(this.LIZ);
            if (nearbyC2FeedPreloadManagerLIZ != null && !nearbyC2FeedPreloadManagerLIZ.n) {
                nearbyC2FeedPreloadManagerLIZ.p = true;
                nearbyC2FeedPreloadManagerLIZ.B = cityBean.getCode();
                String str = cityBean.districtCode;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                nearbyC2FeedPreloadManagerLIZ.C = str;
                String str3 = cityBean.adCode;
                if (str3 != null) {
                    str2 = str3;
                }
                nearbyC2FeedPreloadManagerLIZ.D = str2;
                if (nearbyC2FeedPreloadManagerLIZ.q && nearbyC2FeedPreloadManagerLIZ.f8722J) {
                    nearbyC2FeedPreloadManagerLIZ.f8722J = false;
                    nearbyC2FeedPreloadManagerLIZ.LIZJ();
                    return;
                }
                return;
            }
            return;
        }
        NearbyFeedPreloadManager nearbyFeedPreloadManager = NearbyFeedPreloadManager.a;
        if (NearbyFeedPreloadManager.p) {
            return;
        }
        NearbyFeedPreloadManager.s = true;
        NearbyFeedPreloadManager.B = cityBean.getCode();
        String str4 = cityBean.districtCode;
        if (str4 == null) {
            str4 = cityBean.adCode;
        }
        NearbyFeedPreloadManager.C = str4;
        if (!NearbyFeedPreloadManager.f8757t || !NearbyFeedPreloadManager.f8755J) {
            return;
        }
        if (((Boolean) NearbyFeedPreloadManager.n.getValue()).booleanValue()) {
            AndroidSchedulers.mainThread().scheduleDirect(RunnableC547401y1.a);
        }
        Schedulers.io().scheduleDirect(RunnableC994540bsX.a);
        NearbyFeedPreloadManager.f8755J = false;
    }
}
