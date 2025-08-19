package com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler;

import X.C1554290qRM;
import X.C1554320qRP;
import X.C1554520qRj;
import X.C1557620qWj;
import X.C1558850qYi;
import X.C18YM;
import X.C19818112Zc;
import X.C817760Vvn;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.commercialize.ab.AdRouteOutCertExp;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.setting.AdRouterUrlCheckSwitchExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class WebUrlHandler extends AbsAdRouterHandler {
    public final Lazy LJJLIIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(299));

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
    public final String LJI() {
        return "web_landpage";
    }

    public final String LJIIJJI() {
        return this.LIZIZ.LIZIZ.LIZ;
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean LIZ() {
        C1554520qRj c1554520qRj = this.LIZIZ;
        C1558850qYi c1558850qYi = c1554520qRj.LIZ;
        if (c1558850qYi.LJIILJJIL == 2) {
            C18YM c18ym = c1558850qYi.LJIILL;
            if (c18ym != null) {
                if (AdRouteOutCertExp.LIZ()) {
                    RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("41027586", new HashMap(), (Activity) null, (Map<String, ? extends Object>) null);
                }
                IAdContainerService iAdContainerService = (IAdContainerService) this.LJJLIIIJJI.getValue();
                Context contextLJFF = LJFF();
                String strLJIIJJI = LJIIJJI();
                C1558850qYi c1558850qYi2 = this.LIZIZ.LIZ;
                return iAdContainerService.LJIJJ(contextLJFF, strLJIIJJI, c18ym, c1558850qYi2.LIZIZ, c1558850qYi2.LIZJ, c1558850qYi2.LJIILLIIL);
            }
            return false;
        }
        if (Intrinsics.areEqual(c1554520qRj.LIZIZ.LIZLLL.get("enter_from"), "non_ad")) {
            if (AdRouteOutCertExp.LIZ()) {
                RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("41027586", new HashMap(), (Activity) null, (Map<String, ? extends Object>) null);
            }
            IAdContainerService iAdContainerServiceLIZ = AdContainerServiceProvider.LIZ();
            C1554290qRM c1554290qRM = new C1554290qRM();
            c1554290qRM.LIZ = LJFF();
            c1554290qRM.LJIIIZ = LJIIJJI();
            C1554320qRP c1554320qRP = this.LIZIZ.LIZIZ;
            c1554290qRM.LIZIZ = c1554320qRP.LIZIZ;
            c1554290qRM.LIZJ = c1554320qRP.LIZJ;
            c1554290qRM.LIZLLL = c1554320qRP.LIZLLL;
            return iAdContainerServiceLIZ.LJIIL(c1554290qRM.LIZ());
        }
        if (AdRouteOutCertExp.LIZ()) {
            RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("41027586", new HashMap(), (Activity) null, (Map<String, ? extends Object>) null);
        }
        return ((IAdContainerService) this.LJJLIIIJJI.getValue()).LJI(LJFF(), LJIIJJI(), this.LIZIZ);
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean canHandle() {
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        boolean z = true;
        if (LJIIJJI().length() == 0) {
            return false;
        }
        boolean zLIZJ = NetworkUtils.LIZJ(LJIIJJI());
        if (((C1557620qWj) AdRouterUrlCheckSwitchExp.LIZIZ.getValue()).LIZ() && (!zLIZJ || Uri.parse(LJIIJJI()).isOpaque())) {
            Aweme aweme = this.LIZIZ.LIZ.LIZ;
            if (aweme != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ3.isPreview()) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), C817760Vvn.LJFF(R.string.__res_0x7f11029e), null, null, 0, false, null, false, 252, null);
            } else {
                z = false;
            }
            Aweme aweme2 = this.LIZIZ.LIZ.LIZ;
            if (aweme2 == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) == null || (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
                creativeIdStr = "0";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WebUrlHandler：Illegal web url, cid is ");
            sb.append(creativeIdStr);
            sb.append(", isPreview ");
            sb.append(z);
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            Aweme awemeLIZLLL = LIZLLL();
            if (awemeLIZLLL != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "ad_url_check_fail", null);
            c19818112ZcLJ.LIZJ("WebUrlHandler", "process_handler");
            c19818112ZcLJ.LIZJ(LJIIJJI(), "url");
            c19818112ZcLJ.LJIIIZ();
        }
        return zLIZJ;
    }
}
