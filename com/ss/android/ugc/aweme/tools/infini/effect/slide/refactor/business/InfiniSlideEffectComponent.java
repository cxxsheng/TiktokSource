package com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business;

import X.AbstractC2274651Dts;
import X.C0TRM;
import X.C0U83;
import X.C0U8R;
import X.C0U98;
import X.C0UAA;
import X.C0UAK;
import X.C0UAM;
import X.C1098190eZi;
import X.C1340020krl;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2301191Eva;
import X.C2301961Ewp;
import X.C512740Jwz;
import X.C707210Rhs;
import X.C707310Ri2;
import X.C707390RiA;
import X.C707450RiG;
import X.C707470RiI;
import X.C707480RiJ;
import X.C709040Rkp;
import X.C771540U8f;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC707270Rhy;
import Y.AObjectS156S0100000_18;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.port.in.IPoiService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.slideslip.config.EditInsertPropConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.PlaceHolderProcessor;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.BaseSlideLogicComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.ui.InfiniSlideConfig;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniSlideEffectComponent extends InfiniSlideLogicComponent<C0UAA> implements C0UAA, InterfaceC1882870yzK {
    public final Lazy C2;
    public AObjectS156S0100000_18 C3;
    public final InfiniSlideEffectComponent$actionConfig$1 G2;
    public boolean G3;
    public final Lazy H2;
    public final Lazy P2;
    public final Lazy T2;
    public final Lazy V2;
    public final InfiniSlideEffectComponent b2;
    public final String g2;
    public final Lazy o3;
    public final Map<String, Boolean> p2;
    public final List<SlipEffect.SlipHotEffect> u2;
    public final Lazy v2;
    public final Lazy x2;
    public final Lazy y2;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b2;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.g2;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0UAC
    public final IActionConfig o4() {
        return this.G2;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideLogicComponent, X.C0UA5
    public final List<InteractStickerStruct> LLD() {
        return ((C0U8R) this.v2.getValue()).LIZLLL();
    }

    @Override // X.C0UAC
    public final C2301191Eva sd() {
        return (C2301191Eva) this.x2.getValue();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.BaseSlideLogicComponent
    public final InfiniSlideConfig u0() {
        return (InfiniSlideConfig) this.y2.getValue();
    }

    @Override // X.C0UAC
    public final C707310Ri2 wB0() {
        return (C707310Ri2) this.C2.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        if (C1340020krl.LIZ() && C0TRM.LJIJI()) {
            ((IPoiService) this.o3.getValue()).LJII((C2301961Ewp) this.V2.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideLogicComponent, com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.BaseSlideLogicComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        E0((C0UAK) this.T2.getValue());
        E0((C0UAM) this.H2.getValue());
        ((C0U8R) this.v2.getValue()).init();
        B().LJJIJIIJIL().LJIIIZ().LJIJ(true, true, null, false, null, false).observe(this, new C512740Jwz(new ALambdaS902S0100000_18(this, 577)));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideLogicComponent, com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.BaseSlideLogicComponent, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C0U8R c0u8r = (C0U8R) this.v2.getValue();
        C0U98 c0u98 = c0u8r.LJ;
        if (c0u98 != null) {
            c0u98.d.clear();
            c0u98.e.clear();
            c0u98.a = "";
        }
        C0U98 c0u982 = c0u8r.LJ;
        if (c0u982 != null) {
            c0u982.a = "";
            MessageCenter.removeListener(c0u982);
        }
        if (C1340020krl.LIZ() && C0TRM.LJIJI()) {
            ((IPoiService) this.o3.getValue()).LJII((C2301961Ewp) this.V2.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.BaseSlideLogicComponent
    public final List<InterfaceC707270Rhy<SlipEffect>> s0() {
        final EditEffectPanelPerfMonitor editEffectPanelPerfMonitorT0 = t0();
        final EditInsertPropConfig editInsertPropConfigOj1 = oj1();
        return CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC707270Rhy[]{new PlaceHolderProcessor(10), new C707210Rhs(B(), wB0(), new ALambdaS849S0100000_18(this, 573)), new C707480RiJ(), new C707390RiA(), new C707470RiI(), new C709040Rkp(oj1(), wB0()), new InterfaceC707270Rhy<SlipEffect>(editEffectPanelPerfMonitorT0, editInsertPropConfigOj1) { // from class: X.0Rko
            public final EditEffectPanelPerfMonitor LIZ;
            public final EditInsertPropConfig LIZIZ;

            @Override // X.InterfaceC707270Rhy
            public final int getPriority() {
                return C707490RiK.LIZ();
            }

            {
                Intrinsics.checkNotNullParameter(editEffectPanelPerfMonitorT0, "editEffectPanelPerfMonitor");
                this.LIZ = editEffectPanelPerfMonitorT0;
                this.LIZIZ = editInsertPropConfigOj1;
            }

            @Override // X.InterfaceC707270Rhy
            public final C707430RiE LIZ(SlideDataProcessSession session, C707230Rhu chain) {
                String effectId;
                CKGenericTemplateModel genericTemplateModel;
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(chain, "chain");
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("It is not recommend scene, right data is realHots, size = ");
                sb.append(session.LJFF.size());
                interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                Collection collection = session.LJFF;
                ArrayList arrayList = new ArrayList();
                for (Object obj : collection) {
                    Effect effectLIZ = C2306291F9c.LIZ((SlipEffect) obj);
                    ArrayList arrayList2 = new ArrayList();
                    EditInsertPropConfig editInsertPropConfig = this.LIZIZ;
                    if (editInsertPropConfig != null) {
                        String propId = editInsertPropConfig.getPropId();
                        if (propId != null && propId.length() != 0) {
                            arrayList2.add(editInsertPropConfig.getPropId());
                        }
                        List<String> inheritPropList = editInsertPropConfig.getInheritPropList();
                        if (inheritPropList != null && !inheritPropList.isEmpty()) {
                            List<String> inheritPropList2 = editInsertPropConfig.getInheritPropList();
                            Intrinsics.checkNotNull(inheritPropList2);
                            arrayList2.addAll(inheritPropList2);
                        }
                    }
                    if (GenericTemplateExtKt.isGenericTemplate(effectLIZ)) {
                        GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effectLIZ);
                        if (genericTemplate == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (effectId = genericTemplateModel.getTemplate_id()) == null) {
                            effectId = "";
                        }
                    } else {
                        effectId = effectLIZ.getEffectId();
                    }
                    if (!arrayList2.contains(effectId)) {
                        arrayList.add(obj);
                    }
                }
                session.LJII.addAll(arrayList);
                this.LIZ.LJII.put("count", String.valueOf(session.LJFF.size()));
                this.LIZ.LJII.put("fake_time_stamp_all_list_render_end", String.valueOf(System.currentTimeMillis()));
                this.LIZ.LJIILJJIL(System.currentTimeMillis(), new LinkedHashMap());
                return chain.LIZ(session);
            }
        }, this.P2.getValue(), new C707450RiG(oj1())});
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideLogicComponent, X.C0UA5
    public final void F4(C771540U8f c771540U8f) {
        this.G2.LJJ();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideLogicComponent, com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.BaseSlideLogicComponent
    public final void B0(long j) {
        super.B0(j);
        if (C1340020krl.LIZ() && C0TRM.LJIJI() && C2268221DjV.LIZ().LJJIIJ().LJIIIIZZ(C2274291DtI.LJ(this), this.u)) {
            ((IPoiService) this.o3.getValue()).LJIIJ((C2301961Ewp) this.V2.getValue());
        }
    }

    public final void c1(boolean z) {
        this.G3 = z;
        if (!z) {
            Boolean value = this.L.getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool) && wB0().LJII()) {
                this.L.setValue(bool);
            }
        }
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setNeedRefresh = ");
        sb.append(this.G3);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
    }

    @Override // X.C0UAC
    public final void IZ(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C707310Ri2 c707310Ri2WB0 = wB0();
        c707310Ri2WB0.getClass();
        c707310Ri2WB0.LIZIZ = enterMethod;
        c1(true);
        if (true ^ ((ArrayList) this.u2).isEmpty()) {
            BaseSlideLogicComponent.D0(this, false, true, enterMethod, false, 57);
            c1(false);
        } else {
            ToolsLogUtil.i(C1098190eZi.LIZIZ, "showSlideSlipStickerUI -- fetchStickerWithTimeMill");
            ((C0UAK) this.T2.getValue()).LIZ();
        }
        if (this.T) {
            this.T = false;
        }
    }

    public final Bundle b1(Effect effect) {
        String strLJIIIIZZ;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        SlideGenericTemplateModel slideGenericTemplateModelU0 = U0();
        if (slideGenericTemplateModelU0 != null) {
            String str = "";
            if (effect == null || (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null) {
                strLJIIIIZZ = "";
            } else {
                strLJIIIIZZ = C0U83.LJIIIIZZ(genericTemplateModel);
            }
            String fromMVId = slideGenericTemplateModelU0.getFromMVId();
            if ((fromMVId != null && fromMVId.length() != 0) || strLJIIIIZZ.length() > 0) {
                Bundle bundle = new Bundle();
                String fromMVId2 = slideGenericTemplateModelU0.getFromMVId();
                if (fromMVId2 != null) {
                    str = fromMVId2;
                }
                bundle.putString("from_mv_id", str);
                bundle.putString("mv_ability", strLJIIIIZZ);
                return bundle;
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniSlideEffectComponent(LifecycleOwner lifecycleOwner, ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(lifecycleOwner, diContainer, parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.b2 = this;
        this.g2 = "InfiniSlideEffectComponent";
        this.p2 = new LinkedHashMap();
        this.u2 = new ArrayList();
        this.v2 = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS849S0100000_18(this, 588));
        this.x2 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 586));
        this.y2 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 574));
        this.C2 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 578));
        this.G2 = new InfiniSlideEffectComponent$actionConfig$1(this);
        this.H2 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 579));
        this.P2 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 577));
        this.T2 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 576));
        this.V2 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 581));
        this.o3 = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(585));
    }
}
