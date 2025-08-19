package com.bytedance.android.livesdk.revenue.service.vs;

import X.C06XK;
import X.C1634360sWV;
import X.C1756906nc;
import X.C1935707bM;
import X.C1936007bP;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import X.InterfaceC1644610sn2;
import X.InterfaceC1645740sor;
import X.InterfaceC1754706nG;
import X.InterfaceC1936107bQ;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.VSDataContext;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.MultiTabManagerImpl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes34.dex */
public final class RevVsServiceImpl implements InterfaceC1644610sn2 {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final InterfaceC1936107bQ a;
    public final C1634360sWV b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final VSDataContext LIZ() {
        return (VSDataContext) this.a.LIZ().LIZJ(C1936007bP.LIZIZ);
    }

    @Override // X.InterfaceC1644610sn2
    public final boolean isVsRoom() {
        VSDataContext vSDataContextLIZ = LIZ();
        if (vSDataContextLIZ != null) {
            return vSDataContextLIZ.LLFZ();
        }
        return false;
    }

    @Override // X.InterfaceC1644610sn2
    public final boolean wh() {
        if (LIZ() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1644610sn2
    public final InterfaceC1645740sor z7() {
        return (InterfaceC1645740sor) this.b.LIZ(this, c[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RevVsServiceImpl.class, "vsLogger", "getVsLogger()Lcom/bytedance/android/livesdk/revenue/vs/IRevVsLogger;", 0);
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC1644610sn2
    public final boolean X30() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        VSDataContext vSDataContextLIZ = LIZ();
        if (vSDataContextLIZ == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) vSDataContextLIZ.b.LIZ(vSDataContextLIZ, VSDataContext.n[0])) == null) {
            return false;
        }
        return ((Boolean) interfaceC1162304Zu.getValue()).booleanValue();
    }

    @Override // X.InterfaceC1644610sn2
    public final boolean Xk1() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        VSDataContext vSDataContextLIZ = LIZ();
        if (vSDataContextLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) vSDataContextLIZ.k.LIZ(vSDataContextLIZ, VSDataContext.n[16])) != null && interfaceC1162304Zu.getValue() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1644610sn2
    public final boolean Yy0() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        VSDataContext vSDataContextLIZ = LIZ();
        if (vSDataContextLIZ != null && (interfaceC1162204ZtCl1 = vSDataContextLIZ.cl1()) != null) {
            return interfaceC1162204ZtCl1.getValue().booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC1644610sn2
    public final Episode getEpisode() {
        InterfaceC1162704Zy<Episode> episode;
        VSDataContext vSDataContextLIZ = LIZ();
        if (vSDataContextLIZ != null && (episode = vSDataContextLIZ.getEpisode()) != null) {
            return episode.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC1644610sn2
    public final void iS() {
        InterfaceC1616790s4A interfaceC1616790s4A;
        VSDataContext vSDataContextLIZ = LIZ();
        if (vSDataContextLIZ != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) vSDataContextLIZ.l.LIZ(vSDataContextLIZ, VSDataContext.n[18])) != null) {
            interfaceC1616790s4A.LIZ(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC1644610sn2
    public final boolean n9() {
        if (this.a.LIZ().LIZJ(C1936007bP.LIZJ) != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1644610sn2
    public final boolean pq0() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1;
        VSDataContext vSDataContextLIZ = LIZ();
        if (vSDataContextLIZ != null && (interfaceC1162204ZtAl1 = vSDataContextLIZ.al1()) != null) {
            return interfaceC1162204ZtAl1.getValue().booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC1644610sn2
    public final boolean tC() {
        if (this.a.LIZ().LIZJ(C1936007bP.LIZJ) != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1644610sn2
    public final boolean x2() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        VSDataContext vSDataContextLIZ = LIZ();
        if (vSDataContextLIZ != null && (interfaceC1162204ZtBl1 = vSDataContextLIZ.bl1()) != null) {
            return interfaceC1162204ZtBl1.getValue().booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC1644610sn2
    public final Observable<Object> Xh0() {
        Observable<Object> observableOnValueChanged;
        InterfaceC1162704Zy interfaceC1162704Zy;
        VSDataContext vSDataContextLIZ = LIZ();
        if (vSDataContextLIZ != null && (interfaceC1162704Zy = (InterfaceC1162704Zy) vSDataContextLIZ.k.LIZ(vSDataContextLIZ, VSDataContext.n[16])) != null) {
            observableOnValueChanged = interfaceC1162704Zy.onValueChanged();
        } else {
            observableOnValueChanged = null;
        }
        if (!(observableOnValueChanged instanceof Observable)) {
            return null;
        }
        return observableOnValueChanged;
    }

    @Override // X.InterfaceC1644610sn2
    public final Episode kS(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return (Episode) dataCenter.get("data_vs_episode_data", (String) null);
    }

    public RevVsServiceImpl(InterfaceC1936107bQ inst) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.a = inst;
        this.b = new C1634360sWV(new PropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.service.vs.RevVsServiceImpl$vsLogger$2
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((RevVsServiceImpl) this.receiver).a.LIZ().LIZJ(C1936007bP.LIZLLL);
            }
        }, new RevVsServiceImpl$vsLogger$3(C1935707bM.LIZ));
    }

    @Override // X.InterfaceC1644610sn2
    public final void Fl(DataCenter dataCenter) {
        C06XK c06xkProvideVSPlayerViewControlService = ((IVSPlayerService) ServiceManager.LJIIJ(IVSPlayerService.class)).provideVSPlayerViewControlService(dataCenter);
        if (c06xkProvideVSPlayerViewControlService != null) {
            c06xkProvideVSPlayerViewControlService.resetHideTask();
        }
    }

    @Override // X.InterfaceC1644610sn2
    public final boolean tg(DataCenter dataCenter) {
        InterfaceC1754706nG interfaceC1754706nGLJIILJJIL = C1756906nc.LJIILJJIL();
        if (interfaceC1754706nGLJIILJJIL != null) {
            interfaceC1754706nGLJIILJJIL.LIZ();
            if (MultiTabManagerImpl.LIZ.LJI(dataCenter)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
