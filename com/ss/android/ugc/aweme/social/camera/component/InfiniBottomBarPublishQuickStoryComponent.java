package com.ss.android.ugc.aweme.social.camera.component;

import X.AbstractC2274651Dts;
import X.AbstractC762910TpW;
import X.C0TD2;
import X.C0TQY;
import X.C0TSE;
import X.C0TSF;
import X.C0TSG;
import X.C0TSH;
import X.C0TSI;
import X.C1386570m4q;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C762880TpT;
import X.C762890TpU;
import X.C763150Tpu;
import X.C763850Tr2;
import X.InterfaceC1386410m4a;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.setting.performance.CreationEditQuickPublishNew;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationStoryPublishExtKt;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.aweme.utils.FriendsDailyUtils;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS28S0010000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniBottomBarPublishQuickStoryComponent extends UISlotComponent<C0TSH, C1386570m4q, C763850Tr2, C0TSF> implements InterfaceC680210QfQ, C0TSH, InterfaceC1882870yzK, C0TSI {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final Lazy h;
    public final Function0<C763850Tr2> i;
    public final Function0<C0TSF> j;
    public final String k;
    public final List<String> l;

    /* renamed from: m, reason: collision with root package name */
    public final Boolean f12703m;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C763850Tr2> getDefaultStates() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.k;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0TSF> getSceneActions() {
        return this.j;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.b.getValue(this, n[0]);
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        s0("child_create");
        u0();
    }

    public final C0TSE t0() {
        return (C0TSE) this.e.getValue(this, n[3]);
    }

    public final void u0() {
        boolean zLJIIIIZZ;
        if (CreationEditQuickPublishNew.LIZ()) {
            zLJIIIIZZ = CreationStoryPublishExtKt.LIZ(getCreationData(), true);
        } else {
            zLJIIIIZZ = C0TQY.LJIIIIZZ(getCreationData(), new ALambdaS849S0100000_18(this, 308));
        }
        setState(new ALambdaS28S0010000_18(zLJIIIIZZ, 3));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniBottomBarPublishQuickStoryComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniBottomBarPublishQuickStoryComponent.class, "nextApi", "getNextApi()Lcom/ss/android/ugc/aweme/tools/infini/next/InfiniNextApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniBottomBarPublishQuickStoryComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniBottomBarPublishQuickStoryComponent.class, "infiniBottomBarApi", "getInfiniBottomBarApi()Lcom/ss/android/ugc/aweme/tools/infini/bottombar/InfiniBottomBarApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniBottomBarPublishQuickStoryComponent.class, "outerEventApi", "getOuterEventApi()Lcom/ss/android/ugc/aweme/tools/infini/event/InfiniOuterEventApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniBottomBarPublishQuickStoryComponent.class, "quickStoryPublishApi", "getQuickStoryPublishApi()Lcom/ss/android/ugc/aweme/social/camera/component/QuickStoryPublishApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0252  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x0() {
        /*
            Method dump skipped, instructions count: 1159
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.camera.component.InfiniBottomBarPublishQuickStoryComponent.x0():void");
    }

    public final void s0(String str) {
        InterfaceC1386410m4a interfaceC1386410m4aLJ = C763150Tpu.LIZIZ.LJ();
        if (interfaceC1386410m4aLJ != null) {
            interfaceC1386410m4aLJ.LIZLLL("edit", str, getCreationData().getEditReportModel().getShootWay());
        }
    }

    @Override // X.C0TSI
    public void onEvent(AbstractC762910TpW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C762890TpU) {
            FriendsDailyUtils.INSTANCE.getClass();
            if (FriendsDailyUtils.LIZ()) {
                u0();
                return;
            }
            return;
        }
        if (!(event instanceof C762880TpT)) {
            return;
        }
        setState(new ALambdaS902S0100000_18(this, 409));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniBottomBarPublishQuickStoryComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniNextApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.e = C680170QfM.LIZ(diContainer, C0TSE.class);
        this.f = C680170QfM.LIZ(diContainer, C0TSG.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0TD2.class);
        this.h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS309S0000000_12.get$arr$(441));
        this.i = new ALambdaS849S0100000_18(this, 307);
        this.j = new ALambdaS849S0100000_18(this, 310);
        this.k = "InfiniBottomBarPublishQuickStoryComponent";
        this.l = new ArrayList();
        this.f12703m = Boolean.FALSE;
    }
}
