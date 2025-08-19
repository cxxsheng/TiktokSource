package com.ss.android.ugc.aweme.tools.infini.bottombar;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C0TD2;
import X.C0TQY;
import X.C0TSE;
import X.C0TSG;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C756120TeZ;
import X.C763840Tr1;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC703650Rc8;
import X.InterfaceC730710Seg;
import X.InterfaceC756270Teo;
import X.InterfaceC762870TpS;
import X.InterfaceC767530Twy;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.setting.performance.CreationEditQuickPublishNew;
import com.ss.android.ugc.aweme.shortvideo.EditButtonClickDisable;
import com.ss.android.ugc.aweme.shortvideo.EditButtonClickDisableTime;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationStoryPublishExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.aweme.utils.FriendsDailyUtils;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS1S0020000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes11.dex */
public final class InfiniBottomBarComponent extends UISlotComponent<C0TSE, InfiniBottomBarScene, C763840Tr1, C756120TeZ> implements InterfaceC680210QfQ, C0TSE, InterfaceC762870TpS, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final ObjectContainer a;
    public final List<String> b;
    public final String c;
    public final Function0<C763840Tr1> d;
    public final Function0<C756120TeZ> e;
    public final C680150QfK f;
    public final C680160QfL g;
    public Function0<Pair<Pair<Integer, Integer>, Pair<Integer, Integer>>> h;
    public final C680150QfK i;
    public final C680160QfL j;
    public final Lazy k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13194m;
    public final C680160QfL n;
    public final CoroutineScope o;
    public final C694510R5y<Unit> p;
    public long q;
    public final C679470QeE r;

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.r;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C763840Tr1> getDefaultStates() {
        return this.d;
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

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C756120TeZ> getSceneActions() {
        return this.e;
    }

    @Override // X.C0TSE
    public final C694510R5y vn0() {
        return this.p;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        gG();
    }

    @Override // X.C0TSE
    public final void G0() {
        FriendsDailyUtils.INSTANCE.getClass();
        if (!FriendsDailyUtils.LIZ()) {
            return;
        }
        s0();
    }

    @Override // X.C0TSE
    public final void Xz0() {
        if (EditButtonClickDisable.getEnable()) {
            this.q = 0L;
        }
    }

    public final CreationData getCreationData() {
        return (CreationData) this.f.getValue(this, s[0]);
    }

    @Override // X.C0TSE
    public final void rg() {
        if (EditButtonClickDisable.getEnable()) {
            this.q = System.currentTimeMillis();
        }
    }

    @Override // X.C0TSE
    public final boolean c3() {
        if (!EditButtonClickDisable.getEnable() || System.currentTimeMillis() - this.q > EditButtonClickDisableTime.getTime()) {
            return true;
        }
        EnsureManager.ensureNotReachHere("story_publish_button_click_disable click too fast");
        return false;
    }

    @Override // X.C0TSE
    public final void gG() {
        setState(new ALambdaS902S0100000_18(this, 455));
        this.p.LJI(Unit.INSTANCE);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        try {
            CoroutineScopeKt.cancel$default(this.o, null, 1, null);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.bo.inf163", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void s0() {
        boolean zLJIIIIZZ;
        boolean z = true;
        if (CreationEditQuickPublishNew.LIZ()) {
            zLJIIIIZZ = CreationStoryPublishExtKt.LIZ(getCreationData(), true);
        } else {
            zLJIIIIZZ = C0TQY.LJIIIIZZ(getCreationData(), new ALambdaS849S0100000_18(this, 425));
        }
        if (!C0TQY.LJII(getCreationData()) || zLJIIIIZZ) {
            z = false;
        }
        setState(new ALambdaS1S0020000_18(z, zLJIIIIZZ, 2));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniBottomBarComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniBottomBarComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniBottomBarComponent.class, "outerEventApi", "getOuterEventApi()Lcom/ss/android/ugc/aweme/tools/infini/event/InfiniOuterEventApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniBottomBarComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniBottomBarComponent.class, "nextApi", "getNextApi()Lcom/ss/android/ugc/aweme/tools/infini/next/InfiniNextApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniBottomBarComponent.class, "imShareApi", "getImShareApi()Lcom/ss/android/ugc/aweme/tools/infini/im/InfiniIMShareApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniBottomBarComponent.class, "quickStoryPublishApi", "getQuickStoryPublishApi()Lcom/ss/android/ugc/aweme/social/camera/component/QuickStoryPublishApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c6  */
    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            r7 = this;
            super.onCreate()
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r7.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            boolean r0 = r0.getPublishNoLanding()
            int r2 = X.C0TSO.LIZ(r0)
            r0 = 146(0x92, float:2.05E-43)
            java.lang.String r1 = ""
            if (r2 == r0) goto Lc8
            r0 = 164(0xa4, float:2.3E-43)
            if (r2 == r0) goto Lc8
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.utils.StoryPermissionBeforePublishChecker.LIZ
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r7.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r0.getEditContextModel()
            java.lang.String r0 = r0.getCreationId()
            if (r0 == 0) goto L2e
            r1 = r0
        L2e:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.ss.android.ugc.aweme.utils.StoryPermissionBeforePublishChecker.LIZIZ(r2, r2, r1, r0)
        L36:
            java.lang.Class<X.0TpX> r3 = X.InterfaceC762920TpX.class
            com.bytedance.objectcontainer.ObjectContainer r0 = r7.a
            boolean r0 = r0.LIZLLL(r3)
            if (r0 == 0) goto L4c
            com.bytedance.objectcontainer.ObjectContainer r2 = r7.a
            kotlin.jvm.internal.ALambdaS902S0100000_18 r1 = new kotlin.jvm.internal.ALambdaS902S0100000_18
            r0 = 453(0x1c5, float:6.35E-43)
            r1.<init>(r7, r0)
            r7.whenReadyOrThrowInternal(r2, r3, r1)
        L4c:
            r7.s0()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.payload.EnableDynamicPayloadBottomBar.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lc3
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r7.getCreationData()
            boolean r0 = X.C1920960zyl.LIZ(r0)
            if (r0 != 0) goto Lc3
            X.0QfL r1 = r7.j
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniBottomBarComponent.s
            r6 = 3
            r0 = r0[r6]
            java.lang.Object r0 = r1.getValue(r7, r0)
            X.0Twy r0 = (X.InterfaceC767530Twy) r0
            r4 = 1
            r5 = 0
            if (r0 == 0) goto Lc6
            X.0U93 r0 = X.C768780Tyz.LIZLLL(r0)
            if (r0 == 0) goto Lc6
            java.util.List r0 = r0.LIZIZ()
            if (r0 == 0) goto Lc6
            java.util.Iterator r2 = r0.iterator()
        L88:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lc4
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0ljk r0 = (X.C1373490ljk) r0
            X.0Ety r0 = r0.LIZ
            boolean r0 = r0 instanceof X.C762330Toa
            if (r0 == 0) goto L88
        L9b:
            X.0ljk r1 = (X.C1373490ljk) r1
            if (r1 == 0) goto Lc6
            boolean r0 = r1.LIZJ
            if (r0 != r4) goto Lc6
            r3 = 1
        La4:
            X.0QfL r1 = r7.j
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniBottomBarComponent.s
            r0 = r0[r6]
            java.lang.Object r2 = r1.getValue(r7, r0)
            X.0Twy r2 = (X.InterfaceC767530Twy) r2
            if (r2 == 0) goto Lbe
            X.0ljk[] r1 = new X.C1373490ljk[r4]
            X.0ljk r0 = new X.0ljk
            r0.<init>(r7, r7, r3)
            r1[r5] = r0
            r2.SE0(r1)
        Lbe:
            if (r3 == 0) goto Lc3
            r7.show()
        Lc3:
            return
        Lc4:
            r1 = 0
            goto L9b
        Lc6:
            r3 = 0
            goto La4
        Lc8:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.utils.StoryPermissionBeforePublishChecker.LIZ
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r7.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r0.getEditContextModel()
            java.lang.String r0 = r0.getCreationId()
            if (r0 == 0) goto Ld9
            r1 = r0
        Ld9:
            java.util.List<java.lang.String> r0 = r7.b
            if (r0 != 0) goto Le2
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        Le2:
            com.ss.android.ugc.aweme.utils.StoryPermissionBeforePublishChecker.LIZIZ(r2, r2, r1, r0)
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniBottomBarComponent.onCreate():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t0() {
        /*
            Method dump skipped, instructions count: 1101
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniBottomBarComponent.t0():void");
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        hide();
        return true;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        InterfaceC703650Rc8 interfaceC703650Rc8 = (InterfaceC703650Rc8) findReadyComponent(this, InterfaceC703650Rc8.class);
        if (interfaceC703650Rc8 != null && interfaceC703650Rc8.Uc() && reason == UIAreaManagerReason.FirstActive) {
            return false;
        }
        if (reason != UIAreaManagerReason.FirstActive && reason != UIAreaManagerReason.SlotEdit) {
            show();
            return true;
        }
        show();
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniBottomBarComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new ArrayList();
        this.c = "InfiniBottomBarComponent";
        this.d = new ALambdaS849S0100000_18(this, 424);
        this.e = new ALambdaS849S0100000_18(this, 427);
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.i = C680170QfM.LIZ(diContainer, C0TSG.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.k = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS309S0000000_12.get$arr$(495));
        this.l = C680170QfM.LIZ(diContainer, InfiniNextApi.class);
        this.f13194m = C680170QfM.LIZIZ(diContainer, InterfaceC756270Teo.class);
        this.n = C680170QfM.LIZIZ(diContainer, C0TD2.class);
        this.o = CoroutineScopeKt.MainScope();
        this.p = new C694510R5y<>();
        this.r = new C679470QeE(AreaType.EDITOR_PUBLISH, PermanentType.ENABLE, AreaPriority.DEFAULT);
    }
}
