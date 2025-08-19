package com.bytedance.bdp.live.livecontainer;

import X.C1486930ogi;
import X.C1486940ogj;
import X.InterfaceC1486970ogm;
import X.InterfaceC1486980ogn;
import com.bytedance.bdp.live.livecontainer.base.ILivePluginInstanceLauncher;
import com.bytedance.bdp.live.livecontainer.miniapp.MiniAppStartParams;
import com.bytedance.bdp.live.livecontainer.sonicgame.ISonicGameStatusListener;
import com.bytedance.bdp.live.livecontainer.sonicgame.SonicPluginStartParams;
import java.util.List;

/* loaded from: classes25.dex */
public final class LiveOpenContainerProvider {
    public static final LiveOpenContainerProvider INSTANCE = new LiveOpenContainerProvider();
    public static InterfaceC1486970ogm LIZ;
    public static InterfaceC1486980ogn LIZIZ;

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0ogo] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0ogp] */
    static {
        C1486940ogj c1486940ogj = new C1486940ogj();
        if (c1486940ogj.LIZ == null) {
            c1486940ogj.LIZ = new Object() { // from class: X.0ogo
            };
        }
        if (c1486940ogj.LIZIZ == null) {
            c1486940ogj.LIZIZ = new Object() { // from class: X.0ogp
            };
        }
        C1486930ogi c1486930ogi = new C1486930ogi(c1486940ogj);
        LIZ = c1486930ogi.LIZ.get();
        LIZIZ = c1486930ogi.LIZIZ.get();
    }

    public final void preloadSonicGame(String str) {
        InterfaceC1486980ogn interfaceC1486980ogn = LIZIZ;
        if (interfaceC1486980ogn != null) {
            interfaceC1486980ogn.LIZIZ(str);
        }
    }

    public final ILivePluginInstanceLauncher<SonicPluginStartParams, ISonicGameStatusListener> createSonicGamePluginInstance(String str) {
        InterfaceC1486980ogn interfaceC1486980ogn = LIZIZ;
        if (interfaceC1486980ogn != null) {
            return interfaceC1486980ogn.LIZ(str);
        }
        return null;
    }

    public final void preLoadMiniApp(List<String> list, MiniAppStartParams miniAppStartParams) {
        InterfaceC1486970ogm interfaceC1486970ogm = LIZ;
        if (interfaceC1486970ogm != null) {
            interfaceC1486970ogm.LIZ(list, miniAppStartParams);
        }
    }
}
