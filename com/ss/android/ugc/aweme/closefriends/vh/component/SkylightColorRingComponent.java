package com.ss.android.ugc.aweme.closefriends.vh.component;

import X.C0BII;
import X.C1852870yCw;
import X.C1853050yDE;
import X.C1853070yDG;
import X.C1853500yDx;
import X.C963210b40;
import X.InterfaceC1406130maO;
import X.InterfaceC1852030yBa;
import X.InterfaceC1852290yC0;
import X.InterfaceC1853100yDJ;
import X.InterfaceC1853200yDT;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingChangeReason;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingScene;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingView;
import com.ss.android.ugc.aweme.closefriends.colorring.SkylightColorRingInfo;
import com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentReachTrackMonitor;
import com.ss.android.ugc.aweme.closefriends.vh.component.SkylightColorRingComponent;
import com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SkylightColorRingComponent extends SkylightVHComponent<C1853070yDG> {
    public ViewStub LJIIL;
    public ColorRingView LJIILIIL;
    public InterfaceC1853100yDJ LJIILJJIL;
    public final boolean LJIIJJI = true;
    public final Lazy LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(409));
    public boolean LJIILLIIL = true;

    @Override // X.AbstractC1852350yC6
    public final boolean LJJLI() {
        return this.LJIIJJI;
    }

    @Override // X.AbstractC1852350yC6
    public final void LJJJLZIJ() {
        InterfaceC1853100yDJ interfaceC1853100yDJ;
        if (!C1853050yDE.LIZ() && (interfaceC1853100yDJ = this.LJIILJJIL) != null) {
            interfaceC1853100yDJ.detach();
        }
    }

    @Override // X.AbstractC1852350yC6
    public final void LJJLIIIJJIZ() {
        this.LJIIL = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id._4m8_res_0x7f0ac6bb);
        boolean z = C963210b40.LIZ;
        if (!C963210b40.LIZ) {
            LJLI();
        }
    }

    public final void LJLI() {
        String str;
        ColorRingView colorRingView;
        View viewInflate;
        SkylightColorRingInfo skylightColorRingInfo;
        if (!this.LJIILLIIL) {
            return;
        }
        this.LJIILLIIL = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inflateColorRingView uid: ");
        C1853070yDG c1853070yDG = (C1853070yDG) this.LIZJ;
        if (c1853070yDG != null && (skylightColorRingInfo = c1853070yDG.LIZ) != null) {
            str = skylightColorRingInfo.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" isFirstInit: ");
        sb.append(this.LJIILLIIL);
        ALog.d("SkylightColorRingComponent", StringBuilderCache.release(sb));
        ViewStub viewStub = this.LJIIL;
        if (viewStub != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d1024);
        }
        ViewStub viewStub2 = this.LJIIL;
        if (viewStub2 != null && (viewInflate = viewStub2.inflate()) != null) {
            colorRingView = (ColorRingView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.d8c);
        } else {
            colorRingView = null;
        }
        this.LJIILIIL = colorRingView;
        this.LJIIL = null;
        InterfaceC1853100yDJ interfaceC1853100yDJ = this.LJIILJJIL;
        if (interfaceC1853100yDJ != null) {
            interfaceC1853100yDJ.LIZJ(colorRingView, Boolean.TRUE);
        }
    }

    @Override // X.AbstractC1852350yC6
    public final InterfaceC1852290yC0 LJJZ(C0BII c0bii) {
        SkylightColorRingInfo skylightColorRingInfoLJJIIZI = null;
        if (!(c0bii instanceof C1852870yCw)) {
            return null;
        }
        InterfaceC1406130maO interfaceC1406130maO = (InterfaceC1406130maO) LJJJZ(InterfaceC1406130maO.class);
        if (interfaceC1406130maO != null) {
            skylightColorRingInfoLJJIIZI = interfaceC1406130maO.LJJIIZI((C1852870yCw) c0bii);
        }
        C1853070yDG c1853070yDG = new C1853070yDG(0);
        c1853070yDG.LIZ = skylightColorRingInfoLJJIIZI;
        return c1853070yDG;
    }

    @Override // X.AbstractC1852350yC6
    public final boolean LJJLL(C0BII c0bii) {
        C1852870yCw c1852870yCw;
        InterfaceC1852030yBa interfaceC1852030yBa = (InterfaceC1852030yBa) LJJJZ(InterfaceC1852030yBa.class);
        boolean z = false;
        if (interfaceC1852030yBa != null) {
            Object obj = null;
            if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
                obj = c1852870yCw.LIZJ;
            }
            if (interfaceC1852030yBa.LJJIJIL(obj)) {
                z = true;
            }
        }
        return !z;
    }

    @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
    /* renamed from: LJL, reason: merged with bridge method [inline-methods] */
    public final void LJJZZIII(C1853070yDG state, UpdateStateFrom from) {
        String str;
        LifecycleOwner lifeCycleOwner;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleVisible uid: ");
        SkylightColorRingInfo skylightColorRingInfo = state.LIZ;
        if (skylightColorRingInfo != null) {
            str = skylightColorRingInfo.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        ALog.d("SkylightColorRingComponent", StringBuilderCache.release(sb));
        super.LJJZZIII(state, from);
        SkylightColorRingInfo skylightColorRingInfo2 = state.LIZ;
        if (skylightColorRingInfo2 != null) {
            InterfaceC1853100yDJ interfaceC1853100yDJLJIIL = this.LJIILJJIL;
            if (interfaceC1853100yDJLJIIL == null) {
                C1853500yDx c1853500yDx = C1853500yDx.LIZIZ;
                InterfaceC1406130maO interfaceC1406130maO = (InterfaceC1406130maO) LJJJZ(InterfaceC1406130maO.class);
                if (interfaceC1406130maO == null || (lifeCycleOwner = interfaceC1406130maO.getLifeCycleOwner()) == null) {
                    Context context = LJJLIIIIJ().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    ComponentCallbacks2 componentCallbacks2LIZ = ContextExtKt.LIZ(context);
                    if (componentCallbacks2LIZ instanceof LifecycleOwner) {
                        lifeCycleOwner = (LifecycleOwner) componentCallbacks2LIZ;
                    } else {
                        lifeCycleOwner = null;
                    }
                }
                interfaceC1853100yDJLJIIL = c1853500yDx.LJIIL(lifeCycleOwner, ColorRingScene.SKY_LINE);
                if (interfaceC1853100yDJLJIIL != null) {
                    this.LJIILJJIL = interfaceC1853100yDJLJIIL;
                    if (!C963210b40.LIZ) {
                        interfaceC1853100yDJLJIIL.LIZJ(this.LJIILIIL, Boolean.FALSE);
                    }
                    interfaceC1853100yDJLJIIL.LIZ(new InterfaceC1853200yDT() { // from class: X.0yCz
                        @Override // X.InterfaceC1853200yDT
                        public final void LIZ(boolean z, C1853130yDM info, ColorRingChangeReason reason) {
                            Intrinsics.checkNotNullParameter(info, "info");
                            Intrinsics.checkNotNullParameter(reason, "reason");
                        }

                        @Override // X.InterfaceC1853200yDT
                        public final void LIZIZ(C1853130yDM info, int i) {
                            SkylightColorRingInfo skylightColorRingInfo3;
                            Intrinsics.checkNotNullParameter(info, "info");
                            String str2 = info.LIZ;
                            if (str2 != null) {
                                SkylightColorRingComponent skylightColorRingComponent = this.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("onColorRingStyleCallback uid: ");
                                sb2.append(str2);
                                sb2.append(", style ");
                                sb2.append(i);
                                sb2.append(", isFirstInit: ");
                                sb2.append(skylightColorRingComponent.LJIILLIIL);
                                ALog.d("SkylightColorRingComponent", StringBuilderCache.release(sb2));
                                skylightColorRingComponent.LJJLJLI(C1852440yCF.LIZLLL, "colorRingChange");
                                skylightColorRingComponent.LJJLJLI(C1852440yCF.LJI, "colorRingChange");
                                if (C963210b40.LIZ && (i != 0 || ((info instanceof SkylightColorRingInfo) && (skylightColorRingInfo3 = (SkylightColorRingInfo) info) != null && skylightColorRingInfo3.LJIIIIZZ))) {
                                    skylightColorRingComponent.LJLI();
                                }
                                ((C0UW5) skylightColorRingComponent.LJIILL.getValue()).a.put(str2, Integer.valueOf(i));
                                if (i != 0) {
                                    Map<String, C1789000wXv> map = MomentReachTrackMonitor.LIZ;
                                    MomentReachTrackMonitor.LIZ(str2, "color_ring");
                                }
                            }
                        }
                    });
                } else {
                    return;
                }
            }
            interfaceC1853100yDJLJIIL.LIZIZ(skylightColorRingInfo2, null);
        }
    }
}
