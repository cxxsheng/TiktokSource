package com.ss.android.ugc.aweme.poi.ugc;

import X.C1906320zb9;
import X.C1906430zbK;
import X.C1907590zdC;
import X.C1909870zgs;
import X.C510870Jty;
import Y.AObjectS21S0100100_37;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.mob.PoiChainDurationMonitor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class CommentTabRateFmpPlugin extends AbsDitoLifeCyclePlugin {
    public static final /* synthetic */ int l = 0;
    public PoiChainDurationMonitor d;
    public C1907590zdC e;
    public boolean f;
    public boolean g;
    public C1909870zgs i;
    public boolean k;
    public final Map<String, String> h = new ConcurrentHashMap();
    public final Map<String, Long> j = new LinkedHashMap();

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJI(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        LIZ().LJJJJZ(1, "key_is_visible_to_user").observeForever(new C510870Jty(new ALambdaS921S0100000_37(this, 419)));
        LIZ().LJJIII().observeForever(new C510870Jty(new ALambdaS921S0100000_37(this, 420)));
        LIZ().LJJIJIIJI().observeForever(new C510870Jty(new ALambdaS921S0100000_37(this, 421)));
        LIZ().LJJIIJ().observeForever(new AObjectS21S0100100_37(this, 7));
        LIZ().LJJII().observeForever(new AObjectS21S0100100_37(this, 8));
        LIZ().LJJIJIL().observeForever(new AObjectS21S0100100_37(this, 9));
        LIZ().LJJ().observeForever(new C510870Jty(new ALambdaS921S0100000_37(this, 422)));
        LIZ().LJJJJZ(1, "dito_fmp_is_retry").observeForever(new C510870Jty(new ALambdaS896S0100000_12(this, 712)));
        LIZ().LJJJJZ(1, "dito_fmp_update_fmp_complete").observeForever(new C510870Jty(new ALambdaS921S0100000_37(this, 423)));
        LJ().g.LJJJJZ(2, "dito_fmp_request_biz_data").observeForever(new C510870Jty(new ALambdaS921S0100000_37(this, 414)));
        LIZ().LJJJJZ(1, "dito_fmp_update_public_prop").observeForever(new C510870Jty(new ALambdaS921S0100000_37(this, 415)));
        LIZ().LJIIJ().observeForever(new C510870Jty(new ALambdaS921S0100000_37(this, 424)));
        LIZ().LJIIIIZZ().observeForever(new C510870Jty(new ALambdaS921S0100000_37(this, 425)));
        LIZ().LJJJJZ(1, "lynx_fmp_live_data").observeForever(new C510870Jty(new ALambdaS921S0100000_37(this, 416)));
        LIZ().LJJJJZ(1, "initialRequest").observeForever(new C510870Jty(new ALambdaS921S0100000_37(this, 417)));
        LIZ().LJJI().observeForever(new C510870Jty(new ALambdaS921S0100000_37(this, 418)));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIIZZ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C1907590zdC c1907590zdC = this.e;
        if (c1907590zdC != null) {
            c1907590zdC.LIZJ();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        if (!this.k) {
            this.k = true;
            DitoFragment ditoFragmentLIZIZ = LIZIZ();
            if (ditoFragmentLIZIZ != null && ditoFragmentLIZIZ.isFragmentFinishing()) {
                PoiChainDurationMonitor poiChainDurationMonitor = this.d;
                if (poiChainDurationMonitor != null) {
                    C1906320zb9.LIZIZ(poiChainDurationMonitor, ProfileManager.VERSION);
                    return;
                }
                return;
            }
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "CommentTabRateFmpPlugin_mobBounce");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0zX0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (ProcessLifecycleOwner.Companion.get().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                        PoiChainDurationMonitor poiChainDurationMonitor2 = this.a.d;
                        if (poiChainDurationMonitor2 != null) {
                            C1906320zb9.LIZIZ(poiChainDurationMonitor2, "2");
                            return;
                        }
                        return;
                    }
                    PoiChainDurationMonitor poiChainDurationMonitor3 = this.a.d;
                    if (poiChainDurationMonitor3 == null) {
                        return;
                    }
                    C1906320zb9.LIZIZ(poiChainDurationMonitor3, "0");
                }
            }, 700L);
        }
    }
}
