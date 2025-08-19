package com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business;

import X.AbstractC2274651Dts;
import X.AnonymousClass0245;
import X.C01J1;
import X.C0GOD;
import X.C0U8H;
import X.C0U93;
import X.C0UA8;
import X.C0UAC;
import X.C0UCF;
import X.C0UCH;
import X.C1373250ljM;
import X.C1373290ljQ;
import X.C1373390lja;
import X.C1373420ljd;
import X.C2306291F9c;
import X.C512750Jx0;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C768780Tyz;
import X.InterfaceC1386040m3z;
import X.InterfaceC1882870yzK;
import X.InterfaceC429620GmD;
import X.InterfaceC429660GmH;
import X.InterfaceC429690GmK;
import X.InterfaceC429700GmL;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC729650Scy;
import X.InterfaceC760660Tlt;
import X.InterfaceC767530Twy;
import X.InterfaceC771620U8n;
import Y.AObjectS288S0100000_18;
import Y.AObjectS350S0200000_16;
import Y.AObjectS352S0200000_18;
import android.content.res.Resources;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.EditSlideScene;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniSlideUIComponent extends UIStateComponent<C0UA8, C01J1, AnonymousClass0245> implements C0UA8, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] y;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final EditSlideScene d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13321m;
    public final C680150QfK n;
    public final C680160QfL o;
    public InterfaceC1386040m3z p;
    public final MutableLiveData<Boolean> q;
    public final C694510R5y<Pair<Boolean, Effect>> r;
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public final Function0<C01J1> f13322t;
    public final Function0<AnonymousClass0245> u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C01J1> getDefaultStates() {
        return this.f13322t;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.s;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<AnonymousClass0245> getSceneActions() {
        return this.u;
    }

    @Override // X.C0UA8
    public final LiveData<Boolean> getShowStatus() {
        return this.q;
    }

    @Override // X.C0UA8
    public final boolean LJIILJJIL() {
        if (t0().f12821t == SlipBottomStatus.HORIZONTAL) {
            return true;
        }
        return false;
    }

    public final InterfaceC429780GmT s0() {
        return (InterfaceC429780GmT) this.f.getValue(this, y[1]);
    }

    public final EditSlideScene t0() {
        return (EditSlideScene) this.v.getValue();
    }

    public final C0UAC u0() {
        return (C0UAC) this.l.getValue(this, y[7]);
    }

    public final InterfaceC767530Twy x0() {
        return (InterfaceC767530Twy) this.j.getValue(this, y[5]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        InterfaceC429620GmD<InterfaceC429690GmK> interfaceC429620GmDKF0;
        InterfaceC429620GmD<InterfaceC429700GmL> interfaceC429620GmDZo0;
        super.onDestroy();
        InterfaceC429780GmT interfaceC429780GmTS0 = s0();
        if (interfaceC429780GmTS0 != null && (interfaceC429620GmDZo0 = interfaceC429780GmTS0.zo0()) != null) {
            interfaceC429620GmDZo0.LIZJ((InterfaceC429660GmH) this.w.getValue());
        }
        InterfaceC429780GmT interfaceC429780GmTS02 = s0();
        if (interfaceC429780GmTS02 != null && (interfaceC429620GmDKF0 = interfaceC429780GmTS02.kF0()) != null) {
            interfaceC429620GmDKF0.LIZJ((InterfaceC429660GmH) this.x.getValue());
        }
    }

    public final void z0() {
        MutableLiveData mutableLiveDataRR0;
        InterfaceC771620U8n interfaceC771620U8n;
        C680160QfL c680160QfL = this.h;
        KProperty<?>[] kPropertyArr = y;
        InterfaceC771620U8n interfaceC771620U8n2 = (InterfaceC771620U8n) c680160QfL.getValue(this, kPropertyArr[3]);
        if (interfaceC771620U8n2 != null && (mutableLiveDataRR0 = interfaceC771620U8n2.rR0()) != null && Intrinsics.areEqual(mutableLiveDataRR0.getValue(), Boolean.TRUE) && (interfaceC771620U8n = (InterfaceC771620U8n) this.h.getValue(this, kPropertyArr[3])) != null) {
            interfaceC771620U8n.AN0();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSlideUIComponent.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSlideUIComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniSlideUIComponent.class, "infiniExitStateDialogApi", "getInfiniExitStateDialogApi()Lcom/ss/android/ugc/aweme/tools/infini/exit/v2/InfiniExitStateDialogApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniSlideUIComponent.class, "slideEffectGuideApi", "getSlideEffectGuideApi()Lcom/ss/android/ugc/aweme/tools/infini/guide/InfiniUserGuideApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniSlideUIComponent.class, "globalGestureApi", "getGlobalGestureApi()Lcom/ss/android/ugc/aweme/tools/infini/core/root/GlobalGestureApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniSlideUIComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniSlideUIComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniSlideUIComponent.class, "slideLogicApi", "getSlideLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/slide/refactor/BaseSlideLogicApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniSlideUIComponent.class, "thumbsApi", "getThumbsApi()Lcom/ss/android/ugc/aweme/tools/infini/thumb/InfiniThumbsApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniSlideUIComponent.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniSlideUIComponent.class, "genericTemplateEntranceApi", "getGenericTemplateEntranceApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/entrance/GenericTemplateEntranceApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        y = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        InterfaceC429620GmD<InterfaceC429690GmK> interfaceC429620GmDKF0;
        InterfaceC429620GmD<InterfaceC429700GmL> interfaceC429620GmDZo0;
        super.onCreate();
        InterfaceC429780GmT interfaceC429780GmTS0 = s0();
        if (interfaceC429780GmTS0 != null && (interfaceC429620GmDZo0 = interfaceC429780GmTS0.zo0()) != null) {
            interfaceC429620GmDZo0.LIZIZ((InterfaceC429660GmH) this.w.getValue());
        }
        InterfaceC429780GmT interfaceC429780GmTS02 = s0();
        if (interfaceC429780GmTS02 != null && (interfaceC429620GmDKF0 = interfaceC429780GmTS02.kF0()) != null) {
            interfaceC429620GmDKF0.LIZIZ((InterfaceC429660GmH) this.x.getValue());
        }
        ((InfiniWindowsPreviewApi) this.e.getValue(this, y[0])).Yh().observe(this, new C512750Jx0(new ALambdaS902S0100000_18(this, 597)));
        C0UAC c0uacU0 = u0();
        c0uacU0.K4().observe(this, new AObjectS288S0100000_18(this, 77));
        c0uacU0.yG0().observe(this, new AObjectS288S0100000_18(this, 78));
        c0uacU0.Wc().observe(this, new AObjectS350S0200000_16(c0uacU0, this, 61));
        c0uacU0.ef().observe(this, new AObjectS352S0200000_18(this, c0uacU0, 2));
        c0uacU0.W9().observe(this, new AObjectS288S0100000_18(this, 79));
        c0uacU0.YY().observe(this, new AObjectS352S0200000_18(this, c0uacU0, 3));
    }

    public InfiniSlideUIComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.lr6;
        this.d = null;
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC429780GmT.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0GOD.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC771620U8n.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC760660Tlt.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.k = C680170QfM.LIZ(diContainer, CreationData.class);
        this.l = C680170QfM.LIZ(diContainer, C0UAC.class);
        this.f13321m = C680170QfM.LIZIZ(diContainer, C0UCH.class);
        this.n = C680170QfM.LIZ(diContainer, InterfaceC729650Scy.class);
        this.o = C680170QfM.LIZIZ(diContainer, C0UCF.class);
        this.q = new MutableLiveData<>(Boolean.FALSE);
        this.r = new C694510R5y<>();
        this.s = "InfiniSlideUIComponent";
        this.f13322t = (InfiniSlideUIComponent$defaultStates$1) new Function0<C01J1>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideUIComponent$defaultStates$1
            /* JADX WARN: Type inference failed for: r0v0, types: [X.01J1] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C01J1 invoke() {
                return new Object() { // from class: X.01J1
                    public final boolean LIZ = true;

                    public final Object[] LIZ() {
                        return new Object[]{Boolean.valueOf(this.LIZ)};
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (obj instanceof C01J1) {
                            return CheckNpe.checkEqual(((C01J1) obj).LIZ(), LIZ());
                        }
                        return false;
                    }

                    public final int hashCode() {
                        return Objects.hash(LIZ());
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("InfiniSlideUIState:%s", LIZ());
                    }
                };
            }
        };
        this.u = AFLambdaS309S0000000_12.get$arr$(503);
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 624));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 625));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1012));
    }

    @Override // X.C0UA8
    public final void LLLLLLLZIL(String enterMethod, boolean z, boolean z2, boolean z3, int i) throws Resources.NotFoundException {
        C0U93 c0u93LJFF;
        C0U93 c0u93LIZIZ;
        Effect effectLIZ;
        SlipEffect slipEffect;
        C0U93 c0u93LJFF2;
        C0U93 c0u93LIZIZ2;
        C0UCF c0ucf;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (z == LJIILJJIL()) {
            return;
        }
        C680150QfK c680150QfK = this.n;
        KProperty<?>[] kPropertyArr = y;
        if (!((InterfaceC729650Scy) c680150QfK.getValue(this, kPropertyArr[9])).WD()) {
            return;
        }
        if (!this.a.isAdded(t0())) {
            this.a.add(this.c, t0(), "EditSlideScene");
        }
        if (ABManager.getInstance().getBooleanValue(true, "fix_template_feature_history_bug", 31744, true) && (c0ucf = (C0UCF) this.o.getValue(this, kPropertyArr[10])) != null) {
            c0ucf.A60();
        }
        if (z) {
            InterfaceC767530Twy interfaceC767530TwyX0 = x0();
            if (interfaceC767530TwyX0 != null && (c0u93LIZIZ2 = C768780Tyz.LIZIZ(interfaceC767530TwyX0)) != null) {
                c0u93LIZIZ2.LJFF(new C1373390lja(C0U8H.class), UIAreaManagerReason.SlideSlipBottomSticker);
            }
            InterfaceC767530Twy interfaceC767530TwyX02 = x0();
            if (interfaceC767530TwyX02 != null && (c0u93LJFF2 = C768780Tyz.LJFF(interfaceC767530TwyX02)) != null) {
                c0u93LJFF2.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.SlideSlipBottomSticker);
            }
            C0UCH c0uch = (C0UCH) this.f13321m.getValue(this, kPropertyArr[8]);
            if (c0uch != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.s);
                sb.append(" showSlideSlipStickerView");
                c0uch.qs0(StringBuilderCache.release(sb), false);
            }
            ((InfiniWindowsPreviewApi) this.e.getValue(this, kPropertyArr[0])).rV("effect", true);
            u0().BI0(enterMethod, true, z2);
            t0().showSlideSlip(false, i, SlipBottomStatus.HORIZONTAL, false, true, AFLambdaS305S0000000_9.get$arr$(630));
            u0().IZ(enterMethod);
        } else {
            InterfaceC767530Twy interfaceC767530TwyX03 = x0();
            if (interfaceC767530TwyX03 != null && (c0u93LIZIZ = C768780Tyz.LIZIZ(interfaceC767530TwyX03)) != null) {
                c0u93LIZIZ.LJFF(new C1373250ljM(C0U8H.class), UIAreaManagerReason.SlideSlipBottomSticker);
            }
            InterfaceC767530Twy interfaceC767530TwyX04 = x0();
            if (interfaceC767530TwyX04 != null && (c0u93LJFF = C768780Tyz.LJFF(interfaceC767530TwyX04)) != null) {
                c0u93LJFF.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.SlideSlipBottomSticker);
            }
            C0UCH c0uch2 = (C0UCH) this.f13321m.getValue(this, kPropertyArr[8]);
            if (c0uch2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.s);
                sb2.append(" showSlideSlipStickerView");
                c0uch2.qs0(StringBuilderCache.release(sb2), true);
            }
            u0().BI0(enterMethod, false, z2);
            t0().closeSlideSlip(i, SlipBottomStatus.GONE, AFLambdaS305S0000000_9.get$arr$(629), z2, true);
            ((InfiniWindowsPreviewApi) this.e.getValue(this, kPropertyArr[0])).rV("effect", false);
        }
        if (!(t0().p instanceof SlipEffect.SlipUnusableEffect) && !z2 && (slipEffect = t0().p) != null) {
            effectLIZ = C2306291F9c.LIZ(slipEffect);
        } else {
            effectLIZ = null;
        }
        this.q.setValue(Boolean.valueOf(z));
        if (z3) {
            this.r.LJI(TuplesKt.to(Boolean.valueOf(z), effectLIZ));
        }
        InterfaceC771620U8n interfaceC771620U8n = (InterfaceC771620U8n) this.h.getValue(this, kPropertyArr[3]);
        if (interfaceC771620U8n != null) {
            interfaceC771620U8n.AN0();
        }
    }
}
