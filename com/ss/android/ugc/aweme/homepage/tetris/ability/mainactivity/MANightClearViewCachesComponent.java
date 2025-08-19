package com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity;

import X.C039G;
import X.C0O4K;
import X.C0QLV;
import X.C1180380giH;
import X.C1181490gk4;
import X.C19512111Fk;
import X.C237500p8;
import X.C783820Ui9;
import X.InterfaceC1017790cU2;
import android.os.Build;
import android.os.Bundle;
import androidx.core.view.KeyEventDispatcher;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.preload.sessionlist.X2CSessionListFragmentHeadViewInflate;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.preload.sessionlist.X2CSessionListViewHolderInflate;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class MANightClearViewCachesComponent extends BaseComponent<C783820Ui9> implements C0QLV {
    public static final /* synthetic */ Collection b;
    public InterfaceC1017790cU2 a;

    static {
        ArrayList arrayList = new ArrayList(2);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_NIGHT_MODE_CHANGED, false, "onNightModeChanged"));
        arrayList.add(new C0O4K(102, 0, State.ON_WINDOW_FOCUS_CHANGED_FIRST_VISIBLE, false, "onWindowFocusChangedFirstVisible"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MANightClearViewCachesComponent";
    }

    @Override // X.C0QLV
    public final InterfaceC1017790cU2 getInflater() {
        if (C237500p8.LIZ) {
            KeyEventDispatcher.Component activity = getActivity();
            if (activity instanceof C0QLV) {
                return ((C0QLV) activity).getInflater();
            }
        }
        if (this.a == null) {
            InterfaceC1017790cU2 mainActivityProfileAsyncInflater = C19512111Fk.LIZIZ.getMainActivityProfileAsyncInflater(getActivity());
            this.a = mainActivityProfileAsyncInflater;
            if (mainActivityProfileAsyncInflater == null) {
                this.a = new C1181490gk4(getActivity());
            }
        }
        InterfaceC1017790cU2 interfaceC1017790cU2 = this.a;
        Intrinsics.checkNotNull(interfaceC1017790cU2);
        return interfaceC1017790cU2;
    }

    public final void LLFZ() throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        InterfaceC1017790cU2 inflater = getInflater();
        if (inflater instanceof C1180380giH) {
            ((C1180380giH) inflater).LJFF();
        }
        IMProxy.get().getPerformanceService().getClass();
        try {
            X2CBaseInflate x2CBaseInflate = (X2CBaseInflate) Lego.INSTANCE.getInflate(X2CSessionListViewHolderInflate.class);
            if (x2CBaseInflate != null) {
                x2CBaseInflate.clearCache();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.se.imp12", "x2cseslicleca", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        try {
            ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CSessionListFragmentHeadViewInflate.class)).clearCache();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.se.imp12", "x2cseslicleca", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        TiktokSkinHelper.clean(getActivity().getResources());
        if (Build.VERSION.SDK_INT < 24) {
            TiktokSkinHelper.flushAppCompat();
        }
        TiktokSkinHelper.flush(getActivity().getResources());
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            LLFZ();
        } else if (i == 102) {
            TetrisExecutor tetrisExecutor = TetrisExecutor.LIZ;
            ALambdaS871S0100000_40 aLambdaS871S0100000_40 = new ALambdaS871S0100000_40(this, 165);
            tetrisExecutor.getClass();
            TetrisExecutor.LIZIZ(aLambdaS871S0100000_40);
        }
    }
}
