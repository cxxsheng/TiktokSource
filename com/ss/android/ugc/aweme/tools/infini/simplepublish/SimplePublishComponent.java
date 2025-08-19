package com.ss.android.ugc.aweme.tools.infini.simplepublish;

import X.C1093580eSH;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C763260Tq5;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC760370TlQ;
import X.InterfaceC763270Tq6;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.gamora.editor.toolbar.util.CheckStoragePermissionKt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class SimplePublishComponent extends LogicComponent<InterfaceC760370TlQ> implements InterfaceC760370TlQ, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public String d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "SimplePublishComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC760370TlQ
    public final void Pn0() {
        InfiniNextApi infiniNextApiS0 = s0();
        if (infiniNextApiS0 != null) {
            infiniNextApiS0.BW0(true);
        }
    }

    public final InfiniNextApi s0() {
        return (InfiniNextApi) this.c.getValue(this, e[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SimplePublishComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SimplePublishComponent.class, "infiniNextApi", "getInfiniNextApi()Lcom/ss/android/ugc/aweme/tools/infini/next/InfiniNextApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC760370TlQ
    public final void cF0() {
        BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) this.b.getValue(this, e[0]);
        baseShortVideoContext.getPublishModel().setText(null);
        baseShortVideoContext.getPublishModel().getTextExtra().clear();
        t0();
    }

    public final void t0() {
        FragmentActivity fragmentActivity;
        if (Build.VERSION.SDK_INT >= 30) {
            InfiniNextApi infiniNextApiS0 = s0();
            if (infiniNextApiS0 != null) {
                infiniNextApiS0.Rs(System.currentTimeMillis(), true);
                return;
            }
            return;
        }
        Activity activityLJ = C2274291DtI.LJ(this);
        if ((activityLJ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLJ) != null) {
            CheckStoragePermissionKt.LIZ(fragmentActivity, new ALambdaS849S0100000_18(this, 766), new ALambdaS543S0200000_18(fragmentActivity, this, 82), new ALambdaS543S0200000_18(fragmentActivity, this, 83));
            return;
        }
        InfiniNextApi infiniNextApiS02 = s0();
        if (infiniNextApiS02 == null) {
            return;
        }
        infiniNextApiS02.Rs(System.currentTimeMillis(), true);
    }

    @Override // X.InterfaceC760370TlQ
    public final void showDialog() {
        InterfaceC763270Tq6 interfaceC763270Tq6LIZ = C1093580eSH.LIZIZ.LIZ();
        Context contextLJFF = C2274291DtI.LJFF(this);
        C763260Tq5 c763260Tq5 = new C763260Tq5();
        c763260Tq5.LIZ = "发布并存本地";
        c763260Tq5.LIZIZ = "添加作品描述...";
        c763260Tq5.LIZLLL = this.d;
        c763260Tq5.LIZJ = C2268221DjV.LIZ().LJIIJJI().LJIIL((CreationData) this.b.getValue(this, e[0]), C2274291DtI.LJFF(this));
        c763260Tq5.LJFF = "发布并无水印保存";
        c763260Tq5.LJIIIIZZ = Integer.valueOf(R.drawable.__res_0x7f0817dd);
        c763260Tq5.LJIIIZ = Integer.valueOf(R.drawable.__res_0x7f0830fc);
        c763260Tq5.LJIIJ = null;
        c763260Tq5.LJIIJJI = true;
        c763260Tq5.LJIILLIIL = true;
        c763260Tq5.LJIJ = true;
        c763260Tq5.LJI = new ALambdaS902S0100000_18(this, 761);
        c763260Tq5.LJII = new ALambdaS902S0100000_18(this, 762);
        c763260Tq5.LJIILIIL = false;
        c763260Tq5.LJIIL = MapsKt__MapsKt.hashMapOf(TuplesKt.to("from", "edit_page_simple_publish"));
        interfaceC763270Tq6LIZ.LIZ(contextLJFF, c763260Tq5).showSheet();
    }

    public SimplePublishComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZIZ(diContainer, InfiniNextApi.class);
    }
}
