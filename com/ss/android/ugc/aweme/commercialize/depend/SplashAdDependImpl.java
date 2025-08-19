package com.ss.android.ugc.aweme.commercialize.depend;

import X.AbstractC21647719h2;
import X.AnonymousClass0151;
import X.AnonymousClass1980;
import X.C1289400jY7;
import X.C19818112Zc;
import X.C565630M0g;
import X.C997103oM;
import Y.AObjectS181S0100000_44;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ugc.aweme.commercialize.splash.depend.ISplashAdDepend;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.bullet.module.DefaultBridges;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.service.BootMessageScheduler;
import com.ss.android.ugc.aweme.legoImp.service.BootMessageService;
import com.ss.android.ugc.aweme.legoImp.service.MainLooperOptService;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class SplashAdDependImpl implements ISplashAdDepend {
    public static volatile SplashAdDependImpl LIZ;

    public static SplashAdDependImpl LJIILJJIL() {
        if (LIZ == null) {
            synchronized (SplashAdDependImpl.class) {
                if (LIZ == null) {
                    LIZ = new SplashAdDependImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.depend.ISplashAdDepend
    public final void LIZ() {
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.depend.ISplashAdDepend
    public final void LJFF() {
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.depend.ISplashAdDepend
    public final void LJII() {
        C997103oM.LIZ.LJ = false;
        C1289400jY7.LIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.depend.ISplashAdDepend
    public final long LJIIJ() {
        return SplashAdServices.LJII().getAppStartTime();
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.depend.ISplashAdDepend
    public final void LIZIZ() throws IllegalAccessException, InstantiationException {
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        ArrayList arrayList = new ArrayList();
        List listLIZ = DefaultBridges.LIZ(contextProviderFactory);
        Intrinsics.checkNotNull(listLIZ, "null cannot be cast to non-null type kotlin.collections.List<com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod>");
        arrayList.addAll(listLIZ);
        List listLJ = DefaultBridges.LJ(contextProviderFactory);
        Intrinsics.checkNotNull(listLJ, "null cannot be cast to non-null type kotlin.collections.List<com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod>");
        arrayList.addAll(listLJ);
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.depend.ISplashAdDepend
    public final void LJI() {
        try {
            BootMessageScheduler.LIZIZ = true;
            if (BootMessageScheduler.LIZLLL) {
                ((BootMessageService) Lego.INSTANCE.getComponent(BootMessageScheduler.LIZ())).p = false;
            } else {
                ((MainLooperOptService) Lego.INSTANCE.getService(MainLooperOptService.class)).h = false;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.dep.spl44", "seoptdis4", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.depend.ISplashAdDepend
    public final boolean LIZLLL(Activity activity) {
        if (activity == null) {
            return false;
        }
        return DeepLinkServiceImpl.LIZ().isDeeplinkHandlerActivity(activity);
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.depend.ISplashAdDepend
    public final Intent LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent();
        if (AnonymousClass0151.LIZ(16)) {
            intent.putExtra("bundle_auto_play_audio", true);
        }
        return intent;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.depend.ISplashAdDepend
    public final boolean LJIIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof Activity) {
            return OpenPlatformServiceImpl.LJJIII().LJJ((Activity) context);
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.depend.ISplashAdDepend
    public final void LJIIIIZZ(FragmentActivity activity, AObjectS181S0100000_44 observer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(observer, "observer");
        AbstractC21647719h2.w.getClass();
        C565630M0g.LIZ(activity).Fl1(observer);
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.depend.ISplashAdDepend
    public final void LJIIIZ(String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (z) {
            C997103oM.LIZ.LIZLLL(name, false);
        } else {
            C997103oM.LIZ.LJI(name, false);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.depend.ISplashAdDepend
    public final void LJIIJJI(FragmentActivity activity, AObjectS181S0100000_44 observer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(observer, "observer");
        AbstractC21647719h2.w.getClass();
        C565630M0g.LIZ(activity).Cl1(activity, observer);
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.depend.ISplashAdDepend
    public final void LIZJ(Context context, Aweme aweme, long j, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        AnonymousClass1980.LJJJIL(context, aweme, j, i);
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.depend.ISplashAdDepend
    public final void LJIILIIL(Context context, String logExtra, long j, long j2) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        AnonymousClass1980.LIZ.getClass();
        if (AnonymousClass1980.LJLIIL()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject = AnonymousClass1980.LJII(null, AnonymousClass1980.LJL(context, logExtra, null), j2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lnorspfirv", "org/json/JSONException", ProfileManager.VERSION);
            }
            C19818112Zc c19818112ZcLIZJ = AdLogService.LJI().LIZJ("splash_ad", "first_view", String.valueOf(j), null, "0", "umeng", Boolean.FALSE, null);
            c19818112ZcLIZJ.LJIIJ(jSONObject);
            c19818112ZcLIZJ.LJIIIZ();
        }
    }
}
