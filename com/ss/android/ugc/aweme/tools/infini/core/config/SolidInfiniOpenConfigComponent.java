package com.ss.android.ugc.aweme.tools.infini.core.config;

import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC729650Scy;
import X.InterfaceC729710Sd4;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowEditor;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import kotlin.Lazy;

/* loaded from: classes33.dex */
public final class SolidInfiniOpenConfigComponent extends LogicComponent<InterfaceC729650Scy> implements InterfaceC729650Scy, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy C1;
    public final Lazy C2;
    public final Lazy C3;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy G2;
    public final Lazy G3;
    public final Lazy H;
    public final Lazy H0;
    public final Lazy H1;
    public final Lazy H2;
    public final Lazy H3;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f13221J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy L0;
    public final Lazy L1;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f13222O;
    public final Lazy P;
    public final Lazy P0;
    public final Lazy P1;
    public final Lazy P2;
    public final Lazy P3;
    public final Lazy Q;
    public final Lazy R;
    public final Lazy S;
    public final Lazy T;
    public final Lazy T1;
    public final Lazy T2;
    public final Lazy U;
    public final Lazy V;
    public final Lazy V0;
    public final Lazy V1;
    public final Lazy V2;
    public final Lazy V3;
    public final Lazy W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f13223X;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f13224Y;
    public final Lazy Z;
    public final ObjectContainer a;
    public final SolidInfiniOpenConfigComponent b;
    public final Lazy b1;
    public final boolean b2;
    public final Lazy b4;
    public final String c;
    public final CreationData d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy g1;
    public final Lazy g2;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy k4;
    public final Lazy l;
    public final Lazy l4;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13225m;
    public final Lazy m4;
    public final Lazy n;
    public final Lazy n4;
    public final Lazy o;
    public final Lazy o3;
    public final Lazy o4;
    public final Lazy p;
    public final Lazy p1;
    public final Lazy p2;
    public final Lazy p4;
    public final Lazy q;
    public final Lazy q4;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13226t;
    public final Lazy u;
    public final Lazy u1;
    public final Lazy u2;
    public final Lazy v;
    public final Lazy v1;
    public final Lazy v2;
    public final Lazy w;
    public final Lazy x;
    public final Lazy x1;
    public final Lazy x2;
    public final Lazy y;
    public final Lazy y1;
    public final Lazy y2;
    public final Lazy z;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC729650Scy
    public final boolean getImageTemplate() {
        return this.b2;
    }

    public final PageEditor A0() {
        FeatureConfig featureConfig = this.d.getFeatureConfig();
        if (featureConfig != null) {
            return featureConfig.getPageEditor();
        }
        return null;
    }

    @Override // X.InterfaceC729650Scy
    public final boolean AH() {
        return ((Boolean) this.f13226t.getValue()).booleanValue();
    }

    public final FlowEditor B0() {
        FlowConfig flowConfig = this.d.getFlowConfig();
        if (flowConfig != null) {
            return flowConfig.getFlowEditor();
        }
        return null;
    }

    @Override // X.InterfaceC729650Scy
    public final boolean Bq() {
        return ((Boolean) this.s.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean CJ() {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    public final boolean D0() {
        return ((Boolean) this.g2.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean DC0() {
        return ((Boolean) this.P.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean Da1() {
        return ((Boolean) this.m4.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean Dh0() {
        return ((Boolean) this.f13222O.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean Dh1() {
        return ((Boolean) this.f13221J.getValue()).booleanValue();
    }

    public final boolean E0() {
        return ((Boolean) this.V3.getValue()).booleanValue();
    }

    public final boolean F0() {
        return ((Boolean) this.G3.getValue()).booleanValue();
    }

    public final boolean I0() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean Ih0() {
        return ((Boolean) this.K.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean Iv0() {
        return ((Boolean) this.b4.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean JR0() {
        return ((Boolean) this.n.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean KW() {
        return ((Boolean) this.U.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean LJ0() {
        return ((Boolean) this.P0.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean Le0() {
        return ((Boolean) this.C1.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean M0() {
        return ((Boolean) this.W.getValue()).booleanValue();
    }

    public final boolean N0() {
        return ((Boolean) this.T2.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean N70() {
        return ((Boolean) this.V.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean N80() {
        return ((Boolean) this.o4.getValue()).booleanValue();
    }

    public final boolean O0() {
        return ((Boolean) this.H3.getValue()).booleanValue();
    }

    public final boolean P0() {
        return ((Boolean) this.P3.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean PJ() {
        return ((Boolean) this.H0.getValue()).booleanValue();
    }

    public final boolean Q0() {
        return ((Boolean) this.C3.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean Qu() {
        return ((Boolean) this.x.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean RU() {
        return ((Boolean) this.h.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean Rr() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    public final boolean T0() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean UI0() {
        return ((Boolean) this.S.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean UW0() {
        return ((Boolean) this.w.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean VY() {
        return ((Boolean) this.y.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean W6() {
        return ((Boolean) this.b1.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean WD() {
        return ((Boolean) this.I.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean aK0() {
        return ((Boolean) this.H1.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final Integer bq() {
        return (Integer) this.v.getValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean dq() {
        return ((Boolean) this.f13224Y.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean eH() {
        return ((Boolean) this.k4.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean ed() {
        return ((Boolean) this.A.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean el() {
        return ((Boolean) this.u2.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean getAutoPlay() {
        return ((Boolean) this.y1.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean getBackground() {
        return ((Boolean) this.D.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean getBrush() {
        return ((Boolean) this.T1.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean getFilter() {
        return ((Boolean) this.V0.getValue()).booleanValue();
    }

    public final boolean getMusic() {
        return ((Boolean) this.k.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean getPrivacy() {
        return ((Boolean) this.B.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean getSettings() {
        return ((Boolean) this.z.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean getSticker() {
        return ((Boolean) this.M.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean getStickerText() {
        return ((Boolean) this.Q.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean getTag() {
        return ((Boolean) this.L.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean hi0() {
        return ((Boolean) this.C.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean hm0() {
        return ((Boolean) this.P2.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean ip0() {
        return ((Boolean) this.T.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean mD0() {
        return ((Boolean) this.u1.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean mq0() {
        return ((Boolean) this.x1.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean n30() {
        return ((Boolean) this.F.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean n80() {
        return ((Boolean) this.H.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean nA0() {
        return ((Boolean) this.l4.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean oj() {
        return ((Boolean) this.R.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean qO0() {
        return ((Boolean) this.P1.getValue()).booleanValue();
    }

    public final boolean s0() {
        return ((Boolean) this.V2.getValue()).booleanValue();
    }

    public final boolean t0() {
        return ((Boolean) this.g1.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean t40() {
        return ((Boolean) this.f13223X.getValue()).booleanValue();
    }

    public final boolean u0() {
        return ((Boolean) this.p1.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean uk0() {
        return ((Boolean) this.E.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean vc1() {
        return ((Boolean) this.Z.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean wE() {
        return ((Boolean) this.V1.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final InterfaceC729710Sd4 wn0() {
        return (InterfaceC729710Sd4) this.p4.getValue();
    }

    public final boolean x0() {
        return ((Boolean) this.v2.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean yb1() {
        return ((Boolean) this.p2.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean yi0() {
        return ((Boolean) this.n4.getValue()).booleanValue();
    }

    public final boolean z0() {
        return ((Boolean) this.o3.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean zi() {
        return ((Boolean) this.N.getValue()).booleanValue();
    }

    public final void U0(String str) {
        ((ArrayList) this.e.getValue()).add(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x04d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SolidInfiniOpenConfigComponent(com.bytedance.objectcontainer.ObjectContainer r4) {
        /*
            Method dump skipped, instructions count: 1236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.config.SolidInfiniOpenConfigComponent.<init>(com.bytedance.objectcontainer.ObjectContainer):void");
    }
}
