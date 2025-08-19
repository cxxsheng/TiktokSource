package com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C0U80;
import X.C0U8H;
import X.C0U8I;
import X.C0UA5;
import X.C0UA6;
import X.C0UA8;
import X.C0UAC;
import X.C1373260ljN;
import X.C1373400ljb;
import X.C2274291DtI;
import X.C679470QeE;
import X.C680150QfK;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694510R5y;
import X.C768770Tyy;
import X.C771540U8f;
import X.InterfaceC1882870yzK;
import X.InterfaceC419010GOi;
import X.InterfaceC691960QyN;
import X.InterfaceC700130RRo;
import X.InterfaceC729650Scy;
import X.InterfaceC762870TpS;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionPostProcessResource;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniSlideGroupComponent extends UIGroupLogicComponent<C0U8H> implements C0U8H, InterfaceC762870TpS, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] z;
    public final AbstractC2274651Dts j;
    public final LifecycleOwner k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13309m;
    public AbstractC2274651Dts n;
    public final Lazy o;
    public final Lazy p;
    public final String q;
    public final C679470QeE r;
    public final C692300Qyv<Effect> s;

    /* renamed from: t, reason: collision with root package name */
    public final C694510R5y<Effect> f13310t;
    public final C694510R5y<Boolean> u;
    public final C694510R5y<Effect> v;
    public final MutableLiveData<Boolean> w;
    public final C694510R5y<Boolean> x;
    public final MutableLiveData<Boolean> y;

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return R.layout.__res_0x7f0d2e3b;
    }

    @Override // X.C0U8H
    public final boolean w4() {
        return false;
    }

    @Override // X.C0U8H
    public final MutableLiveData B8() {
        return this.y;
    }

    @Override // X.C0U8H
    public final C694510R5y LJIIJ() {
        return this.f13310t;
    }

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.r;
    }

    @Override // X.C0U8H
    public final C694510R5y LLLLLLJ() {
        return this.u;
    }

    @Override // X.C0U8H
    public final C692300Qyv O3() {
        return this.s;
    }

    @Override // X.C0U8H
    public final C694510R5y e0() {
        return this.v;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.q;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0U8H
    public final LiveData getShowStatus() {
        return this.w;
    }

    @Override // X.C0U8H
    public final C694510R5y o() {
        return this.x;
    }

    @Override // X.C0U8H
    public final void C0() {
        C0UA5 c0ua5E0 = E0();
        if (c0ua5E0 != null) {
            c0ua5E0.C0();
        }
    }

    public final boolean D0() {
        return ((Boolean) this.p.getValue()).booleanValue();
    }

    public final InterfaceC729650Scy F0() {
        return (InterfaceC729650Scy) this.f13309m.getValue(this, z[1]);
    }

    @Override // X.C0U8H
    public final void I8() {
        C0U80 c0u80I0 = I0();
        if (c0u80I0 != null) {
            c0u80I0.I8();
        }
    }

    @Override // X.C0U8H
    public final InterfaceC700130RRo K0() {
        C0UA5 c0ua5E0 = E0();
        if (c0ua5E0 != null) {
            return c0ua5E0.K0();
        }
        return null;
    }

    @Override // X.C0U8H
    public final boolean LJIILJJIL() {
        C0UA8 c0ua8O0 = O0();
        if (c0ua8O0 != null) {
            return c0ua8O0.LJIILJJIL();
        }
        return false;
    }

    @Override // X.C0U8H
    public final List<InteractStickerStruct> LLD() {
        C0UA5 c0ua5E0 = E0();
        if (c0ua5E0 != null) {
            return c0ua5E0.LLD();
        }
        return null;
    }

    @Override // X.C0U8H
    public final void LLJLILLLLZIIL() {
        C0UA5 c0ua5E0 = E0();
        if (c0ua5E0 != null) {
            c0ua5E0.LLJLILLLLZIIL();
        }
    }

    @Override // X.C0U8H
    public final InterfaceC691960QyN LP() {
        C0UA5 c0ua5E0 = E0();
        if (c0ua5E0 != null) {
            return c0ua5E0.z();
        }
        return null;
    }

    @Override // X.C0U8H
    public final boolean Nd() {
        C0UA6 c0ua6N0 = N0();
        if (c0ua6N0 != null) {
            return c0ua6N0.Nd();
        }
        return false;
    }

    @Override // X.C0U8H
    public final void R2() {
        C0UA6 c0ua6N0 = N0();
        if (c0ua6N0 != null) {
            c0ua6N0.R2();
        }
    }

    @Override // X.C0U8H
    public final void W() {
        C0UA6 c0ua6N0 = N0();
        if (c0ua6N0 != null) {
            c0ua6N0.W();
        }
    }

    @Override // X.C0U8H
    public final boolean e2() {
        C0UA5 c0ua5E0 = E0();
        if (c0ua5E0 != null) {
            return c0ua5E0.e2();
        }
        return false;
    }

    @Override // X.C0U8H
    public final ArrayList<Asset> gN0() {
        C0U80 c0u80I0 = I0();
        if (c0u80I0 != null) {
            return c0u80I0.PM();
        }
        return null;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.l.getValue(this, z[0]);
    }

    @Override // X.C0U8H
    public final boolean s8() {
        C0UA6 c0ua6N0 = N0();
        if (c0ua6N0 != null) {
            return c0ua6N0.s8();
        }
        return true;
    }

    public final C0UA5 E0() {
        AbstractC2274651Dts abstractC2274651Dts;
        ObjectContainer objectContainerLJIIIIZZ;
        if (P0() || (abstractC2274651Dts = this.n) == null || (objectContainerLJIIIIZZ = AlsDSLKt.LJIIIIZZ(abstractC2274651Dts)) == null) {
            return null;
        }
        return (C0UA5) objectContainerLJIIIIZZ.LJII(null, C0UA5.class);
    }

    public final C0U80 I0() {
        AbstractC2274651Dts abstractC2274651Dts;
        ObjectContainer objectContainerLJIIIIZZ;
        if (P0() || (abstractC2274651Dts = this.n) == null || (objectContainerLJIIIIZZ = AlsDSLKt.LJIIIIZZ(abstractC2274651Dts)) == null) {
            return null;
        }
        return (C0U80) objectContainerLJIIIIZZ.LJII(null, C0U80.class);
    }

    public final C0UA6 N0() {
        AbstractC2274651Dts abstractC2274651Dts;
        ObjectContainer objectContainerLJIIIIZZ;
        if (P0() || (abstractC2274651Dts = this.n) == null || (objectContainerLJIIIIZZ = AlsDSLKt.LJIIIIZZ(abstractC2274651Dts)) == null) {
            return null;
        }
        return (C0UA6) objectContainerLJIIIIZZ.LJII(null, C0UA6.class);
    }

    public final boolean P0() {
        Lifecycle.State currentState;
        Lifecycle lifecycle;
        AbstractC2274651Dts abstractC2274651Dts = this.n;
        if (abstractC2274651Dts != null && (lifecycle = abstractC2274651Dts.getLifecycle()) != null) {
            currentState = lifecycle.getCurrentState();
        } else {
            currentState = null;
        }
        if (currentState == Lifecycle.State.DESTROYED) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSlideGroupComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSlideGroupComponent.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        z = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final C0UA8 O0() {
        AbstractC2274651Dts abstractC2274651Dts;
        ObjectContainer objectContainerLJIIIIZZ;
        if (!F0().WD() || P0() || (abstractC2274651Dts = this.n) == null || (objectContainerLJIIIIZZ = AlsDSLKt.LJIIIIZZ(abstractC2274651Dts)) == null) {
            return null;
        }
        return (C0UA8) objectContainerLJIIIIZZ.LJII(null, C0UA8.class);
    }

    @Override // X.C0U8H
    public final Effect getCurrentEffect() {
        AbstractC2274651Dts abstractC2274651Dts;
        ObjectContainer objectContainerLJIIIIZZ;
        C0UAC c0uac;
        if (!F0().WD() || P0() || (abstractC2274651Dts = this.n) == null || (objectContainerLJIIIIZZ = AlsDSLKt.LJIIIIZZ(abstractC2274651Dts)) == null || (c0uac = (C0UAC) objectContainerLJIIIIZZ.LJII(null, C0UAC.class)) == null) {
            return null;
        }
        return c0uac.Ii0();
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        ObjectContainer objectContainerLJIIIIZZ;
        super.onCreate();
        AbstractC2274651Dts abstractC2274651Dts = this.n;
        if (abstractC2274651Dts != null && (objectContainerLJIIIIZZ = AlsDSLKt.LJIIIIZZ(abstractC2274651Dts)) != null) {
            Object objLJII = objectContainerLJIIIIZZ.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            ((InterfaceC419010GOi) objLJII).IE0(C0UA5.class, new ALambdaS902S0100000_18(this, 567));
            Object objLJII2 = objectContainerLJIIIIZZ.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            ((InterfaceC419010GOi) objLJII2).IE0(C0UA8.class, new ALambdaS902S0100000_18(this, 568));
        }
    }

    @Override // X.C0U8H
    public final void J2(boolean z2) {
        C0UA6 c0ua6N0 = N0();
        if (c0ua6N0 != null) {
            c0ua6N0.J2(z2);
        }
    }

    @Override // X.C0U8H
    public final void LLJJ(boolean z2) {
        C0UA6 c0ua6N0 = N0();
        if (c0ua6N0 != null) {
            c0ua6N0.LLJJ(z2);
        }
    }

    @Override // X.C0U8H
    public final void LLLLII(EditSlideSlipBottomStickerApi.HidePointEntranceReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C0UA6 c0ua6N0 = N0();
        if (c0ua6N0 != null) {
            c0ua6N0.LLLLII(reason);
        }
    }

    @Override // X.C0U8H
    public final boolean Lh(Effect effect) {
        C0UA6 c0ua6N0 = N0();
        if (c0ua6N0 != null) {
            return c0ua6N0.Lh(effect);
        }
        return false;
    }

    @Override // X.C0U8H
    public final void t9(boolean z2) {
        C0U80 c0u80I0 = I0();
        if (c0u80I0 != null) {
            c0u80I0.t9(true);
        }
    }

    @Override // X.C0U8H
    public final void v2(EditSlideSlipBottomStickerApi.HidePointEntranceReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C0UA6 c0ua6N0 = N0();
        if (c0ua6N0 != null) {
            c0ua6N0.v2(reason);
        }
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        this.n = childComponentsContainer;
        C2274291DtI.LIZIZ(childComponentsContainer, true, new ALambdaS902S0100000_18(this, 564), 1);
        AlsDSLKt.LIZIZ(childComponentsContainer, new ALambdaS491S0200000_18(this, childComponentsContainer, 210));
    }

    @Override // X.C0U8H
    public final void F4(C771540U8f c771540U8f) {
        List<String> list;
        if (c771540U8f != null && (list = c771540U8f.LIZ) != null) {
            C0U80 c0u80I0 = I0();
            if (c0u80I0 != null) {
                c0u80I0.nk(list);
            }
            C0U80 c0u80I02 = I0();
            if (c0u80I02 != null) {
                c0u80I02.I8();
            }
        }
        C0UA5 c0ua5E0 = E0();
        if (c0ua5E0 != null) {
            c0ua5E0.F4(c771540U8f);
        }
    }

    @Override // X.C0U8H
    public final void LJJJJL(float f, boolean z2) {
        C0UA5 c0ua5E0 = E0();
        if (c0ua5E0 != null) {
            c0ua5E0.LJJJJL(f, z2);
        }
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        boolean zBooleanValue;
        int i;
        Boolean bool;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (action instanceof C1373260ljN) {
            Map<String, Object> map = ((C1373260ljN) action).LIZIZ;
            Object obj = null;
            if (map != null) {
                obj = map.get("slide_slip_bottom_sticker_ui_area_key_with_anim");
            }
            if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            C0UA8 c0ua8O0 = O0();
            if (c0ua8O0 != null) {
                if (zBooleanValue) {
                    i = 2;
                } else {
                    i = -1;
                }
                c0ua8O0.LLLLLLLZIL("switch_to_other_panel", true, false, true, i);
            }
        }
        return false;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Object obj;
        Boolean bool;
        Object obj2;
        C0UA8 c0ua8O0;
        int i;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (action instanceof C1373400ljb) {
            C1373400ljb c1373400ljb = (C1373400ljb) action;
            Map<String, Object> map = c1373400ljb.LIZIZ;
            C768770Tyy c768770Tyy = null;
            if (map != null) {
                obj = map.get("slide_slip_bottom_sticker_ui_area_key_with_anim");
            } else {
                obj = null;
            }
            if (obj instanceof Boolean) {
                bool = (Boolean) obj;
            } else {
                bool = null;
            }
            Map<String, Object> map2 = c1373400ljb.LIZIZ;
            if (map2 != null) {
                obj2 = map2.get("slide_slip_bottom_sticker_ui_area_key_panel_params");
            } else {
                obj2 = null;
            }
            if (obj2 instanceof C768770Tyy) {
                c768770Tyy = (C768770Tyy) obj2;
            }
            if (bool != null && c768770Tyy != null && (c0ua8O0 = O0()) != null) {
                boolean z2 = c768770Tyy.LIZ;
                boolean z3 = c768770Tyy.LIZIZ;
                if (bool.booleanValue()) {
                    i = 2;
                } else {
                    i = -1;
                }
                c0ua8O0.LLLLLLLZIL(c768770Tyy.LJ, z2, z3, true, i);
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniSlideGroupComponent(LifecycleOwner lifecycleOwner, ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(parentScene, diContainer);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.j = parentScene;
        this.k = lifecycleOwner;
        this.l = C680170QfM.LIZ(this.b, CreationData.class);
        this.f13309m = C680170QfM.LIZ(this.b, InterfaceC729650Scy.class);
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 563));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 564));
        this.q = "InfiniSlideGroupComponent";
        this.r = new C679470QeE(AreaType.EDITOR_BOTTOM, PermanentType.DISABLE, AreaPriority.DEFAULT);
        this.s = new C692300Qyv<>(null);
        this.f13310t = new C694510R5y<>();
        this.u = new C694510R5y<>();
        this.v = new C694510R5y<>();
        new C694510R5y();
        this.w = new MutableLiveData<>(Boolean.FALSE);
        this.x = new C694510R5y<>();
        this.y = new MutableLiveData<>();
    }

    @Override // X.C0U8H
    public final void LLLLLLLZIL(String enterMethod, boolean z2, boolean z3, boolean z4, int i) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C0UA8 c0ua8O0 = O0();
        if (c0ua8O0 != null) {
            c0ua8O0.LLLLLLLZIL(enterMethod, z2, z3, z4, i);
        }
    }

    @Override // X.C0U8H
    public final void E9(List<AigcMedia> originMedias, AiGenerationTaskMediaEnum mediaType, List<AigcMedia> generatedResult, Function1<? super Effect, Unit> updateAigcResultToPacksAction, List<UGCFusionPostProcessResource> postIds, Effect effect, AICreationTaskInfo aICreationTaskInfo, Function1<? super Effect, Unit> function1) {
        AbstractC2274651Dts abstractC2274651Dts;
        ObjectContainer objectContainerLJIIIIZZ;
        C0U8I c0u8i;
        Intrinsics.checkNotNullParameter(originMedias, "originMedias");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(generatedResult, "generatedResult");
        Intrinsics.checkNotNullParameter(updateAigcResultToPacksAction, "updateAigcResultToPacksAction");
        Intrinsics.checkNotNullParameter(postIds, "postIds");
        if (!P0() && (abstractC2274651Dts = this.n) != null && (objectContainerLJIIIIZZ = AlsDSLKt.LJIIIIZZ(abstractC2274651Dts)) != null && (c0u8i = (C0U8I) objectContainerLJIIIIZZ.LJII(null, C0U8I.class)) != null) {
            c0u8i.E9(originMedias, mediaType, generatedResult, updateAigcResultToPacksAction, postIds, effect, aICreationTaskInfo, function1);
        }
    }
}
