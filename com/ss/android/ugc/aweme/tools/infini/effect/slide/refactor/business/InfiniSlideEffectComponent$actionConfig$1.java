package com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business;

import X.C0GDR;
import X.C0QNC;
import X.C0RVP;
import X.C0U83;
import X.C0U8O;
import X.C0UAF;
import X.C0UAK;
import X.C0UAZ;
import X.C1776250wDM;
import X.C2268221DjV;
import X.C2301291Evk;
import X.C2306291F9c;
import X.C707310Ri2;
import X.C708970Rki;
import X.C756220Tej;
import X.C772020UAb;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.slideslip.ApplyEffectConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMob;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.mob.InfiniSlideMob;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS81S0210000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniSlideEffectComponent$actionConfig$1 implements IActionConfig {
    public final /* synthetic */ InfiniSlideEffectComponent a;

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final C2301291Evk LJJLJLI() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJLLILLLL(float f, float f2) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean LLFF() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLILZ() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLJILJILJ(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLJJIII() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean LLJLLIL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean LLLII(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLLLLIL() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLLLLZ() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void d(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean h() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void s(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJLI() {
        this.a.wB0().getClass();
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLLLZ() {
        this.a.wB0().LJ();
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void cancelEffect() {
        this.a.z().LJFF(C708970Rki.LIZ(null, null, null, 7));
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJ() {
        ToolsLogUtil.i(C1776250wDM.LIZIZ, "edit slide retryFetchData by manual");
        C0UAK.LIZJ((C0UAK) this.a.T2.getValue(), true, 5);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJI() {
        GenericEffectPanelMob.LIZLLL(this.a.getCreationData(), this.a.H0);
        C0U8O c0u8oQ0 = this.a.Q0();
        if (c0u8oQ0 != null) {
            c0u8oQ0.WI("click_more");
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLILZJ() {
        this.a.B().LJJIJIIJIL().LJIJI().LIZJ(false);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLZ() {
        if (GenericEffectPanelMob.LIZ) {
            GenericEffectPanelMob.LJIIJ(this.a.getCreationData());
            GenericEffectPanelMob.LIZ = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJIII(String str) {
        InfiniSlideMob.LJ(str);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void startMonitorFps(String str) {
        InfiniSlideMob.LIZLLL(str);
    }

    public InfiniSlideEffectComponent$actionConfig$1(InfiniSlideEffectComponent infiniSlideEffectComponent) {
        this.a = infiniSlideEffectComponent;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void a0(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean h0(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void onEffectDownloadFinish(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void l(Effect effect) {
        this.a.B().LIZLLL(effect);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLILZ(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ToolsLogUtil.i(C1776250wDM.LIZIZ, "editSlidePanelFirstScreenRenderEnd");
        this.a.t0().LJIIIIZZ(System.currentTimeMillis(), params);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLJL(SlipEffect slipEffect) {
        C707310Ri2 c707310Ri2WB0 = this.a.wB0();
        c707310Ri2WB0.LJIIIIZZ = slipEffect;
        if (slipEffect != null) {
            if ((slipEffect instanceof C0QNC) || (slipEffect instanceof C0UAZ)) {
                c707310Ri2WB0.LIZJ = slipEffect;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJLIIL(String clickMethod) {
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        this.a.g.LJI(new C0UAF(0, "click_icon", false, true, 4));
        this.a.z().LJFF(C708970Rki.LIZ(null, null, null, 7));
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJJJJ(int i, SlipEffect slipEffect) {
        IActionConfig.DefaultImpls.onSlotMaskViewClick(this, i, slipEffect);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void n(int i, SlipEffect data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLIZLLLIL(Long l, String str) {
        EditEffectPanelPerfMonitor editEffectPanelPerfMonitorT0 = this.a.t0();
        editEffectPanelPerfMonitorT0.LJIIJ = l;
        editEffectPanelPerfMonitorT0.LJIIJJI = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLIILIL(int i, SlipEffect slipEffect) {
        Intrinsics.checkNotNullParameter(slipEffect, "slipEffect");
        if (!(slipEffect instanceof C0QNC)) {
            return;
        }
        String effectId = C2306291F9c.LIZ(slipEffect).getEffectId();
        if (((LinkedHashMap) this.a.p2).get(effectId) != null) {
            return;
        }
        this.a.p2.put(effectId, Boolean.TRUE);
        if (slipEffect instanceof SlipEffect.SlipUnusableEffect) {
            InfiniSlideMob.LIZJ(this.a.getCreationData(), ((SlipEffect.SlipUnusableEffect) slipEffect).LIZ.getEffectId());
            return;
        }
        IStickerMob iStickerMobA0 = this.a.A0();
        if (iStickerMobA0 != null) {
            C0QNC c0qnc = (C0QNC) slipEffect;
            iStickerMobA0.LIZJ(c0qnc.getEffect(), c0qnc.getTabName(), "slide_bar", i, "slide_bar", this.a.b1(C2306291F9c.LIZ(slipEffect)));
        }
        if (i != 1) {
            return;
        }
        this.a.t0().LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLFFF(SlipBottomStatus slipBottomStatus, String str, boolean z) {
        IActionConfig.DefaultImpls.LIZLLL(slipBottomStatus, str);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void a(String str, int i, Effect effect) {
        IActionConfig.DefaultImpls.LIZIZ(effect, str);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJI(List<? extends Effect> propList, List<String> tabNameList, List<Integer> imprPositionList) {
        Intrinsics.checkNotNullParameter(propList, "propList");
        Intrinsics.checkNotNullParameter(tabNameList, "tabNameList");
        Intrinsics.checkNotNullParameter(imprPositionList, "imprPositionList");
        IStickerMob iStickerMobA0 = this.a.A0();
        if (iStickerMobA0 != null) {
            iStickerMobA0.LJIIIIZZ("slide_bar", propList, tabNameList, imprPositionList);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean LLZLL(SlipEffect slipEffect, Effect effect, C0RVP c0rvp, ApplyEffectConfig config) {
        boolean zLJIJI;
        String strLJIIIIZZ;
        IStickerMob iStickerMobA0;
        String template_id;
        Integer numValueOf;
        CKGenericTemplateModel genericTemplateModel;
        CKGenericTemplateModel genericTemplateModel2;
        CKGenericTemplateModel genericTemplateModel3;
        CKGenericTemplateModel genericTemplateModel4;
        Intrinsics.checkNotNullParameter(slipEffect, "slipEffect");
        Intrinsics.checkNotNullParameter(config, "config");
        GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(C2306291F9c.LIZ(slipEffect));
        if (genericTemplate != null) {
            C2268221DjV.LIZ().LJJJLZIJ();
            zLJIJI = AppGenericTemplateService.LIZ.isGenericTemplateReady(genericTemplate);
        } else {
            zLJIJI = ((C0GDR) this.a.g1.getValue()).LJIJI(C2306291F9c.LIZ(slipEffect));
        }
        EditSlideGenericPerfMonitor.LJIJ(System.currentTimeMillis(), C2306291F9c.LIZ(slipEffect), zLJIJI);
        InfiniSlideEffectComponent infiniSlideEffectComponent = this.a;
        Effect effect2 = infiniSlideEffectComponent.H0;
        EditEffectPanelPerfMonitor editEffectPanelPerfMonitorT0 = infiniSlideEffectComponent.t0();
        Effect effectLIZ = C2306291F9c.LIZ(slipEffect);
        long jCurrentTimeMillis = System.currentTimeMillis();
        GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(C2306291F9c.LIZ(slipEffect));
        String template_id2 = null;
        if (genericTemplate2 != null && (genericTemplateModel4 = genericTemplate2.getGenericTemplateModel()) != null) {
            strLJIIIIZZ = C0U83.LJIIIIZZ(genericTemplateModel4);
        } else {
            strLJIIIIZZ = null;
        }
        editEffectPanelPerfMonitorT0.LJIILLIIL(effectLIZ, jCurrentTimeMillis, config, effect2, zLJIJI, null, strLJIIIIZZ, null, this.a.x0().r5().getEditor().LJIJJ.invoke().LJ().LJJIJIL());
        boolean zIsTemplateTypeOfGeneric = GenericTemplateExtKt.isTemplateTypeOfGeneric(C2306291F9c.LIZ(slipEffect));
        if (zIsTemplateTypeOfGeneric) {
            GenericTemplate genericTemplate3 = GenericTemplateExtKt.toGenericTemplate(C2306291F9c.LIZ(slipEffect));
            if (genericTemplate3 != null && (genericTemplateModel3 = genericTemplate3.getGenericTemplateModel()) != null) {
                template_id = genericTemplateModel3.getTemplate_id();
            } else {
                template_id = null;
            }
            C756220Tej.LIZ(12, template_id);
            if (genericTemplate3 != null && (genericTemplateModel2 = genericTemplate3.getGenericTemplateModel()) != null) {
                numValueOf = Integer.valueOf((int) genericTemplateModel2.getType());
            } else {
                numValueOf = null;
            }
            C756220Tej.LIZ(14, String.valueOf(numValueOf));
            if (genericTemplate3 != null && (genericTemplateModel = genericTemplate3.getGenericTemplateModel()) != null) {
                template_id2 = genericTemplateModel.getTemplate_id();
            }
            C756220Tej.LIZ(7, template_id2);
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS81S0210000_18(slipEffect, this.a, zIsTemplateTypeOfGeneric, 5));
        C707310Ri2 c707310Ri2WB0 = this.a.wB0();
        config.setAssembleBundle(this.a.b1(C2306291F9c.LIZ(slipEffect)));
        c707310Ri2WB0.LIZ(slipEffect, effect, c0rvp, config);
        if ((slipEffect instanceof C0UAZ) && (iStickerMobA0 = this.a.A0()) != null) {
            IStickerMob.DefaultImpls.mobPropCancel$default(iStickerMobA0, config.LIZIZ, effect2, null, 4, null);
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLLZI(boolean z, View view, float f, int i, int i2) {
        this.a.h.LJI(new C772020UAb(z, view, f, i, i2));
    }
}
