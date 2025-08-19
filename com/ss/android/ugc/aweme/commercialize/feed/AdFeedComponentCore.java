package com.ss.android.ugc.aweme.commercialize.feed;

import X.C08OV;
import X.C146D;
import X.C1573030qva;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C21401918iU;
import X.C490801ot;
import X.C938260aPl;
import X.C951690alQ;
import X.InterfaceC21402018iV;
import X.InterfaceC21402118iW;
import X.InterfaceC929310aBK;
import X.InterfaceC944310aZW;
import Y.AObjectS181S0100000_44;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceConfig;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.commercialize.feed.normalvideo.CommonVideoDelegate$bindCore$1;
import com.ss.android.ugc.aweme.commercialize.power.FeedAdComponentPowerDowngradeOpt;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS267S0300000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes40.dex */
public final class AdFeedComponentCore implements InterfaceC21402118iW {
    public final boolean LIZ;
    public Aweme LIZIZ;
    public C21401918iU LIZJ;
    public int LJFF;
    public boolean LJI;
    public C1673740tY1 LJII;
    public final TransmitHandler LJIILL;
    public final TransmitHandler LJIILLIIL;
    public final TransmitHandler LJIIZILJ;
    public final LinkedHashMap<InterfaceC944310aZW, BaseAdFeedComponent> LIZLLL = new LinkedHashMap<>();
    public final LinkedHashMap<InterfaceC944310aZW, Boolean> LJ = new LinkedHashMap<>();
    public final AObjectS181S0100000_44 LJIIIIZZ = new AObjectS181S0100000_44(this, 75);
    public final AObjectS181S0100000_44 LJIIIZ = new AObjectS181S0100000_44(this, 78);
    public final AObjectS181S0100000_44 LJIIJ = new AObjectS181S0100000_44(this, 76);
    public final AObjectS181S0100000_44 LJIIJJI = new AObjectS181S0100000_44(this, 77);
    public final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(239));
    public final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(241));
    public final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(ReportExperiment.MASK_REPORT));

    public final void LIZIZ() {
        Long creativeId = null;
        QmiHandler.removeCallbacksAndMessages2(this.LJIILL, null);
        Iterator it = ((ArrayList) this.LJIIL.getValue()).iterator();
        while (it.hasNext()) {
            QmiHandler.removeCallbacksAndMessages2((Handler) it.next(), null);
        }
        Aweme aweme = this.LIZIZ;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null) {
            creativeId = awemeRawAdLIZIZ.getCreativeId();
        }
        C490801ot c490801ot = FeedAdComponentPowerDowngradeOpt.LIZ;
        if (creativeId != null) {
            creativeId.longValue();
            FeedAdComponentPowerDowngradeOpt.LJII.remove(creativeId);
            FeedAdComponentPowerDowngradeOpt.LJI.remove(creativeId);
        }
        if (this.LIZ) {
            Lazy lazy = FeedAdComponentPowerDowngradeOpt.LIZIZ;
            if (((C490801ot) lazy.getValue()).LIZJ() && ((C490801ot) lazy.getValue()).LIZ()) {
                this.LIZLLL.clear();
                this.LJ.clear();
            }
        }
    }

    public final void LIZJ() {
        Fragment fragment;
        QmiHandler.removeCallbacksAndMessages2(this.LJIILLIIL, null);
        Iterator it = ((ArrayList) this.LJIILIIL.getValue()).iterator();
        while (it.hasNext()) {
            QmiHandler.removeCallbacksAndMessages2((Handler) it.next(), null);
        }
        C21401918iU c21401918iU = this.LIZJ;
        if (c21401918iU != null && (fragment = c21401918iU.getFragment()) != null) {
            ICleanModeService iCleanModeServiceLJJIIJZLJL = CleanModeServiceImpl.LJJIIJZLJL();
            CleanModeCommand latestCommandByRequest = CleanModeServiceImpl.LJJIIJ().getLatestCommandByRequest(fragment, "homepage_hot", "loki_jsb");
            if (latestCommandByRequest == null) {
                SplashAdLogger.COMMON.d("AdFeedCleanModeUtil", "checkCleanMode, lastCommand is null");
                return;
            }
            SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkCleanMode, lastCommand is ");
            sb.append(latestCommandByRequest);
            splashAdLogger.d("AdFeedCleanModeUtil", StringBuilderCache.release(sb));
            if (!latestCommandByRequest.LIZ || !Intrinsics.areEqual(latestCommandByRequest.LIZIZ, "loki_jsb") || latestCommandByRequest.LJFF) {
                return;
            }
            iCleanModeServiceLJJIIJZLJL.toggleCleanModeInVH(fragment, "homepage_hot", latestCommandByRequest.LJ());
        }
    }

    public AdFeedComponentCore(boolean z) {
        this.LIZ = z;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AdFeedComponentCore_<init>_bindHandler");
        this.LJIILL = transmitHandler;
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "AdFeedComponentCore_<init>_selectHandler");
        this.LJIILLIIL = transmitHandler2;
        TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler3, "AdFeedComponentCore_<init>_neverHandler");
        this.LJIIZILJ = transmitHandler3;
    }

    @Override // X.InterfaceC21402118iW
    public final void LIZ(InterfaceC21402018iV interfaceC21402018iV, int i, CommonVideoDelegate$bindCore$1 commonVideoDelegate$bindCore$1) {
        Aweme aweme;
        String str;
        Aweme aweme2;
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        C1673830tYA<Boolean> c1673830tYA3;
        C1673830tYA<Boolean> c1673830tYA4;
        C1573030qva c1573030qva;
        C1673830tYA<C146D> c1673830tYA5;
        if (interfaceC21402018iV == null || (aweme = interfaceC21402018iV.getAweme()) == null) {
            return;
        }
        this.LIZIZ = aweme;
        this.LJFF = i;
        Ref.IntRef intRef = new Ref.IntRef();
        if (this.LIZJ == null) {
            this.LIZJ = new C21401918iU(this, interfaceC21402018iV);
        }
        C21401918iU c21401918iU = this.LIZJ;
        if (c21401918iU == null) {
            c21401918iU = new C21401918iU(this, interfaceC21402018iV);
        }
        Fragment fragment = c21401918iU.getFragment();
        if (fragment != null) {
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null && (c1573030qva = (C1573030qva) viewModelProviderLIZ.get(C1573030qva.class)) != null && (c1673830tYA5 = c1573030qva.a) != null) {
                c1673830tYA5.setValue(c21401918iU);
            }
            C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(fragment, 6);
            this.LJII = c1673740tY1LIZ;
            if (c1673740tY1LIZ != null && (c1673830tYA4 = c1673740tY1LIZ.b) != null) {
                c1673830tYA4.observe(fragment, this.LJIIIIZZ, false);
            }
            C1673740tY1 c1673740tY1 = this.LJII;
            if (c1673740tY1 != null && (c1673830tYA3 = c1673740tY1.d) != null) {
                c1673830tYA3.observe(fragment, this.LJIIIZ, false);
            }
            C1673740tY1 c1673740tY12 = this.LJII;
            if (c1673740tY12 != null && (c1673830tYA2 = c1673740tY12.h) != null) {
                c1673830tYA2.observe(fragment, this.LJIIJ, false);
            }
            C1673740tY1 c1673740tY13 = this.LJII;
            if (c1673740tY13 != null && (c1673830tYA = c1673740tY13.i) != null) {
                c1673830tYA.observe(fragment, this.LJIIJJI, false);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("--Core-- begin bind ");
        if (this.LIZ) {
            str = "广告视频";
        } else {
            str = "非广告视频";
        }
        sb.append(str);
        Logger.d("FeedComponent", StringBuilderCache.release(sb));
        ALambdaS267S0300000_44 aLambdaS267S0300000_44 = new ALambdaS267S0300000_44(c21401918iU, intRef, this, 11);
        Iterator<Map.Entry<InterfaceC944310aZW, Function1<C146D, BaseAdFeedComponent>>> it = AdFeedComponentsRegister.LIZJ.entrySet().iterator();
        while (it.hasNext()) {
            aLambdaS267S0300000_44.invoke(it.next());
        }
        if (this.LIZ) {
            Iterator it2 = ((LinkedHashMap) AdFeedComponentsRegister.LIZLLL.getValue()).entrySet().iterator();
            while (it2.hasNext()) {
                aLambdaS267S0300000_44.invoke(it2.next());
            }
        }
        if (intRef.element > 0) {
            if (commonVideoDelegate$bindCore$1 != null) {
                commonVideoDelegate$bindCore$1.run();
            }
            Iterator it3 = ((LinkedHashMap) AdFeedComponentsRegister.LIZIZ.getValue()).entrySet().iterator();
            while (it3.hasNext()) {
                aLambdaS267S0300000_44.invoke(it3.next());
            }
        }
        if (ComponentTraceConfig.LIZ().LIZJ() && (aweme2 = interfaceC21402018iV.getAweme()) != null && aweme2.isAd()) {
            Lazy lazy = ComponentTraceHelper.LIZ;
            InterfaceC929310aBK interfaceC929310aBKLIZIZ = ComponentTraceHelper.LIZIZ();
            if (interfaceC929310aBKLIZIZ != null) {
                interfaceC929310aBKLIZIZ.LIZIZ(new C938260aPl(aweme2));
            }
        }
        for (Map.Entry<InterfaceC944310aZW, BaseAdFeedComponent> entry : this.LIZLLL.entrySet()) {
            if (Intrinsics.areEqual(this.LJ.get(entry.getKey()), Boolean.TRUE)) {
                entry.getValue().LJJIIZ();
            } else {
                entry.getValue().LJJLIIIJ();
            }
            this.LJ.put(entry.getKey(), Boolean.FALSE);
        }
    }
}
