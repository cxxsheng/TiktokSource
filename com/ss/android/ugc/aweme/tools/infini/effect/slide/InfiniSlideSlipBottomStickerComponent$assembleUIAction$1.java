package com.ss.android.ugc.aweme.tools.infini.effect.slide;

import X.C0G7E;
import X.C0GDR;
import X.C0QNC;
import X.C0RVP;
import X.C0T5S;
import X.C0U83;
import X.C0UAZ;
import X.C1386110m46;
import X.C1386130m48;
import X.C1776250wDM;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2301291Evk;
import X.C2306291F9c;
import X.C420420GTt;
import X.C430240GnD;
import X.C708970Rki;
import X.C756220Tej;
import X.C771660U8r;
import X.InterfaceC1386040m3z;
import X.InterfaceC1386190m4E;
import X.InterfaceC1386200m4F;
import X.InterfaceC431510GpG;
import X.InterfaceC497690JWy;
import X.InterfaceC700130RRo;
import X.InterfaceC741680SwN;
import X.InterfaceC765020Tsv;
import Y.AConsumerS105S0100000_18;
import android.app.Activity;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.note.TemplateStage;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.image.ImageEffect;
import com.ss.android.ugc.aweme.sticker.image.TemplateItem;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.repository.api.FavoriteModifyFrom;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository;
import com.ss.android.ugc.aweme.sticker.slideslip.ApplyEffectConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipStickerSourceManager;
import com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent$assembleUIAction$1;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSupportSlideGenericTemplateEnablePrefetch;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EnableEditSlideApplyPreviewFPSMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EnableEditSlideApplyPreviewFPSMonitorImage;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.vivo.push.BuildConfig;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS131S0110000_18;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.ALambdaS88S0110000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniSlideSlipBottomStickerComponent$assembleUIAction$1 implements IActionConfig {
    public final /* synthetic */ InfiniSlideSlipBottomStickerComponent a;

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJI() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJLLILLLL(float f, float f2) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean LLFF() {
        return false;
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
    public final void LLLILZJ() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLJL(SlipEffect slipEffect) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLLLLZ() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLZ() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void a0(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void l(Effect effect) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void onEffectDownloadFinish(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void s(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJLI() {
        this.a.p1().pausePreloadEffects();
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final C2301291Evk LJJLJLI() {
        return this.a.p1().hotLoadNextPageData();
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void cancelEffect() {
        this.a.z().LJFF(C708970Rki.LIZ(null, null, null, 7));
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean h() {
        return this.a.p1().hotLoadDataIng();
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJ() {
        ToolsLogUtil.i(C1776250wDM.LIZIZ, "edit slide retryFetchData by manual");
        SlideSlipStickerSourceManager.fetchStickerWithTimeMill$default(this.a.p1(), null, true, false, false, false, null, 61, null);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLILZ() {
        this.a.p1().LJIILJJIL(this.a.p1().LJIILL());
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLLLLIL() {
        this.a.B().setEffectIconClickTime(System.currentTimeMillis());
        this.a.LLLLLLLZIL("", false, false, true, -1);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLLLZ() {
        if (GenericTemplateExtKt.isGenericTemplate(this.a.o4) && !EditPageSupportSlideGenericTemplateEnablePrefetch.LIZ()) {
            ToolsLogUtil.i(C1776250wDM.LIZIZ, "generic template forbidden preload");
        } else {
            this.a.p1().preloadEffects();
        }
    }

    public InfiniSlideSlipBottomStickerComponent$assembleUIAction$1(InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent) {
        this.a = infiniSlideSlipBottomStickerComponent;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLILZ(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ToolsLogUtil.i(C1776250wDM.LIZIZ, "editSlidePanelFirstScreenRenderEnd");
        this.a.Q0().LJIIIIZZ(System.currentTimeMillis(), params);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String LIZ(SlipEffect slipEffect) {
        CKGenericTemplateModel genericTemplateModel;
        if (!(slipEffect instanceof C0QNC)) {
            return null;
        }
        C0QNC c0qnc = (C0QNC) slipEffect;
        if (c0qnc.getEffect() instanceof GenericTemplate) {
            GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(c0qnc.getEffect());
            if (genericTemplate == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null) {
                return null;
            }
            return genericTemplateModel.getTemplate_id();
        }
        return c0qnc.getEffect().getEffectId();
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJIII(String str) {
        String str2;
        if (!CreationReviewerExtKt.G(this.a.getCreationData()) && this.a.T0()) {
            str2 = "generic_template";
        } else {
            str2 = "";
        }
        AVPerformanceMonitor.LJIJI("tool_edit_slideslip_scroll", str, new ALambdaS60S1000000_9(str2, 43), 4);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean h0(Effect effect) {
        IStickerRepository iStickerRepositoryLJJIJIIJIL;
        C0G7E c0g7eLJIJ;
        Intrinsics.checkNotNullParameter(effect, "effect");
        InterfaceC700130RRo interfaceC700130RRoB = this.a.B();
        if (interfaceC700130RRoB != null && (iStickerRepositoryLJJIJIIJIL = interfaceC700130RRoB.LJJIJIIJIL()) != null && (c0g7eLJIJ = iStickerRepositoryLJJIJIIJIL.LJIJ()) != null && c0g7eLJIJ.LJIILIIL(effect.getEffectId())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void startMonitorFps(String str) {
        String str2;
        if (!CreationReviewerExtKt.G(this.a.getCreationData()) && this.a.T0()) {
            str2 = "generic_template";
        } else {
            str2 = "";
        }
        AVPerformanceMonitor.LJIILJJIL("tool_edit_slideslip_scroll", str, new ALambdaS60S1000000_9(str2, 42), 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLIIL(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent$assembleUIAction$1.LJLIIL(java.lang.String):void");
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
        EditEffectPanelPerfMonitor editEffectPanelPerfMonitorQ0 = this.a.Q0();
        editEffectPanelPerfMonitorQ0.LJIIJ = l;
        editEffectPanelPerfMonitorQ0.LJIIJJI = str;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLJILJILJ(String str, boolean z) {
        NoteMobUtils.LJJJJLL(TemplateStage.LOAD_COVER_FINISH, str, z, 0, false, false, null, BuildConfig.VERSION_CODE);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void d(String str, boolean z) {
        NoteMobUtils.LJJJJLL(TemplateStage.START_LOAD_COVER, str, z, 0, false, false, null, BuildConfig.VERSION_CODE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLIILIL(int i, SlipEffect slipEffect) {
        String categoryName;
        String template_id;
        CKGenericTemplateModel genericTemplateModel;
        CKGenericTemplateModel genericTemplateModel2;
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditImageTemplateModel imageTemplateModel;
        TemplateItem templateItem;
        Long lLIZJ;
        String string;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel3;
        Intrinsics.checkNotNullParameter(slipEffect, "slipEffect");
        if (!(slipEffect instanceof C0QNC)) {
            return;
        }
        String effectId = C2306291F9c.LIZ(slipEffect).getEffectId();
        String str = "";
        if (GenericTemplateExtKt.isGenericTemplate(C2306291F9c.LIZ(slipEffect)) && ((genericTemplate = GenericTemplateExtKt.toGenericTemplate(C2306291F9c.LIZ(slipEffect))) == null || (genericTemplateModel3 = genericTemplate.getGenericTemplateModel()) == null || (effectId = genericTemplateModel3.getTemplate_id()) == null)) {
            effectId = "";
        }
        if (C2306291F9c.LIZ(slipEffect) instanceof ImageEffect) {
            ImageEffect imageEffectLIZ = C771660U8r.LIZ(C2306291F9c.LIZ(slipEffect));
            if (imageEffectLIZ != null && (templateItem = imageEffectLIZ.getTemplateItem()) != null && (lLIZJ = templateItem.LIZJ()) != null && (string = lLIZJ.toString()) != null) {
                str = string;
            }
            effectId = str;
        }
        if (((LinkedHashMap) this.a.p).get(effectId) != null) {
            return;
        }
        this.a.p.put(effectId, Boolean.TRUE);
        if (slipEffect instanceof SlipEffect.SlipUnusableEffect) {
            InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent = this.a;
            String effectId2 = ((SlipEffect.SlipUnusableEffect) slipEffect).LIZ.getEffectId();
            infiniSlideSlipBottomStickerComponent.getClass();
            CreativeMonitorExperiment.LJII("fail_prop_show", new ALambdaS135S1100000_9(infiniSlideSlipBottomStickerComponent, effectId2, 67));
            return;
        }
        if (CreationReviewerExtKt.z(this.a.getCreationData())) {
            if (CreationReviewerExtKt.B(this.a.getCreationData())) {
                InterfaceC741680SwN interfaceC741680SwN = this.a.M4;
                String title = null;
                if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (imageTemplateModel = editPageEffectData.getImageTemplateModel()) != null) {
                    categoryName = imageTemplateModel.getCategoryName();
                } else {
                    categoryName = null;
                }
                C0QNC c0qnc = (C0QNC) slipEffect;
                boolean zC1 = this.a.C1(c0qnc.getEffect().getEffectId());
                if (c0qnc.getEffect() instanceof GenericTemplate) {
                    CreationData creationData = this.a.getCreationData();
                    GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(c0qnc.getEffect());
                    if (genericTemplate2 != null && (genericTemplateModel2 = genericTemplate2.getGenericTemplateModel()) != null) {
                        template_id = genericTemplateModel2.getTemplate_id();
                    } else {
                        template_id = null;
                    }
                    GenericTemplate genericTemplate3 = GenericTemplateExtKt.toGenericTemplate(c0qnc.getEffect());
                    if (genericTemplate3 != null && (genericTemplateModel = genericTemplate3.getGenericTemplateModel()) != null) {
                        title = genericTemplateModel.getTitle();
                    }
                    NoteMobUtils.LJJLI(creationData, "mini_bar", template_id, categoryName, title, Boolean.valueOf(zC1), GenericTemplateExtKt.toGenericTemplate(c0qnc.getEffect()));
                } else {
                    NoteMobUtils.LJJLI(this.a.getCreationData(), "mini_bar", c0qnc.getEffect().getEffectId(), categoryName, c0qnc.getEffect().getName(), Boolean.valueOf(zC1), null);
                }
            }
        } else {
            IStickerMob iStickerMobQ1 = this.a.q1();
            if (iStickerMobQ1 != null) {
                C0QNC c0qnc2 = (C0QNC) slipEffect;
                iStickerMobQ1.LIZJ(c0qnc2.getEffect(), c0qnc2.getTabName(), "slide_bar", i, "slide_bar", this.a.D0(c0qnc2.getEffect()));
            }
        }
        if (i != 1) {
            return;
        }
        this.a.Q0().LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLFFF(SlipBottomStatus slipBottomStatus, String str, boolean z) {
        IActionConfig.DefaultImpls.LIZLLL(slipBottomStatus, str);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJI(List<? extends Effect> propList, List<String> tabNameList, List<Integer> imprPositionList) {
        IStickerMob iStickerMobQ1;
        Intrinsics.checkNotNullParameter(propList, "propList");
        Intrinsics.checkNotNullParameter(tabNameList, "tabNameList");
        Intrinsics.checkNotNullParameter(imprPositionList, "imprPositionList");
        if (!CreationReviewerExtKt.B(this.a.getCreationData()) && (iStickerMobQ1 = this.a.q1()) != null) {
            iStickerMobQ1.LJIIIIZZ("slide_bar", propList, tabNameList, imprPositionList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void a(String tab, int i, Effect effect) {
        boolean zIsLogin;
        IStickerRepository iStickerRepositoryLJJIJIIJIL;
        C0G7E c0g7eLJIJ;
        InterfaceC497690JWy accountService;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(tab, "tab");
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent = this.a;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        boolean z = false;
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        T t2 = 0;
        boolean z2 = false;
        if (!zIsLogin) {
            CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(C2274291DtI.LJFF(infiniSlideSlipBottomStickerComponent), "video_edit_page", (String) (z2 ? 1 : 0), 12));
            t2 = Unit.INSTANCE;
        }
        c420420GTt.LIZJ = t2;
        InterfaceC700130RRo interfaceC700130RRoB = this.a.B();
        if (interfaceC700130RRoB != null && (iStickerRepositoryLJJIJIIJIL = interfaceC700130RRoB.LJJIJIIJIL()) != null && (c0g7eLJIJ = iStickerRepositoryLJJIJIIJIL.LJIJ()) != null && c0g7eLJIJ.LJIILIIL(effect.getEffectId())) {
            z = true;
        }
        this.a.B().LJJIJIIJIL().LJIJ().LIZJ(effect, z, FavoriteModifyFrom.BOTTOM_GALLERY).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS88S0110000_18(this.a, z, 19), 57), new AConsumerS105S0100000_18((Function1) AFLambdaS375S0000000_18.get$arr$(219), 57));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean LLZLL(final SlipEffect slipEffect, Effect effect, final C0RVP c0rvp, ApplyEffectConfig config) {
        boolean zLJIJI;
        String str;
        String strLJIIIIZZ;
        C0T5S c0t5s;
        Float fValueOf;
        String template_id;
        String title;
        CKGenericTemplateModel genericTemplateModel;
        CKGenericTemplateModel genericTemplateModel2;
        InfiniEditEffectData editPageEffectData;
        EditImageTemplateModel imageTemplateModel;
        String categoryName;
        String effectId;
        String name;
        String template_id2;
        CKGenericTemplateModel genericTemplateModel3;
        CKGenericTemplateModel genericTemplateModel4;
        String template_id3;
        Integer numValueOf;
        String template_id4;
        CKGenericTemplateModel genericTemplateModel5;
        CKGenericTemplateModel genericTemplateModel6;
        CKGenericTemplateModel genericTemplateModel7;
        CKGenericTemplateModel genericTemplateModel8;
        Intrinsics.checkNotNullParameter(slipEffect, "slipEffect");
        Intrinsics.checkNotNullParameter(config, "config");
        if ((slipEffect instanceof C0QNC) && CreationReviewerExtKt.z(this.a.getCreationData())) {
            NoteMobUtils.LJJJJLL(TemplateStage.CHOOSE, LIZ(slipEffect), false, 0, false, false, null, 508);
        }
        GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(C2306291F9c.LIZ(slipEffect));
        if (genericTemplate != null) {
            C2268221DjV.LIZ().LJJJLZIJ();
            zLJIJI = AppGenericTemplateService.LIZ.isGenericTemplateReady(genericTemplate);
        } else {
            zLJIJI = ((C0GDR) this.a.v2.getValue()).LJIJI(C2306291F9c.LIZ(slipEffect));
        }
        EditSlideGenericPerfMonitor.LJIJ(System.currentTimeMillis(), C2306291F9c.LIZ(slipEffect), zLJIJI);
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent = this.a;
        Effect effect2 = infiniSlideSlipBottomStickerComponent.o4;
        EditEffectPanelPerfMonitor editEffectPanelPerfMonitorQ0 = infiniSlideSlipBottomStickerComponent.Q0();
        Effect effectLIZ = C2306291F9c.LIZ(slipEffect);
        long jCurrentTimeMillis = System.currentTimeMillis();
        GenericTemplate genericTemplate2 = null;
        title = null;
        String title2 = null;
        String effectId2 = null;
        if (CreationReviewerExtKt.A(this.a.getCreationData())) {
            str = "pixel_mix_image_template";
        } else {
            str = null;
        }
        GenericTemplate genericTemplate3 = GenericTemplateExtKt.toGenericTemplate(C2306291F9c.LIZ(slipEffect));
        if (genericTemplate3 != null && (genericTemplateModel8 = genericTemplate3.getGenericTemplateModel()) != null) {
            strLJIIIIZZ = C0U83.LJIIIIZZ(genericTemplateModel8);
        } else {
            strLJIIIIZZ = null;
        }
        if ((EnableEditSlideApplyPreviewFPSMonitor.LIZ() || EnableEditSlideApplyPreviewFPSMonitorImage.LIZ()) && (c0t5s = (C0T5S) this.a.d1().oP0().getValue()) != null) {
            fValueOf = Float.valueOf(c0t5s.LIZ);
        } else {
            fValueOf = null;
        }
        editEffectPanelPerfMonitorQ0.LJIILLIIL(effectLIZ, jCurrentTimeMillis, config, effect2, zLJIJI, str, strLJIIIIZZ, fValueOf, null);
        boolean zIsTemplateTypeOfGeneric = GenericTemplateExtKt.isTemplateTypeOfGeneric(C2306291F9c.LIZ(slipEffect));
        if (zIsTemplateTypeOfGeneric) {
            GenericTemplate genericTemplate4 = GenericTemplateExtKt.toGenericTemplate(C2306291F9c.LIZ(slipEffect));
            if (genericTemplate4 != null && (genericTemplateModel7 = genericTemplate4.getGenericTemplateModel()) != null) {
                template_id3 = genericTemplateModel7.getTemplate_id();
            } else {
                template_id3 = null;
            }
            C756220Tej.LIZ(12, template_id3);
            if (genericTemplate4 != null && (genericTemplateModel6 = genericTemplate4.getGenericTemplateModel()) != null) {
                numValueOf = Integer.valueOf((int) genericTemplateModel6.getType());
            } else {
                numValueOf = null;
            }
            C756220Tej.LIZ(14, String.valueOf(numValueOf));
            if (genericTemplate4 != null && (genericTemplateModel5 = genericTemplate4.getGenericTemplateModel()) != null) {
                template_id4 = genericTemplateModel5.getTemplate_id();
            } else {
                template_id4 = null;
            }
            C756220Tej.LIZ(7, template_id4);
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS131S0110000_18(zIsTemplateTypeOfGeneric, this.a, 8));
        boolean z = slipEffect instanceof C0QNC;
        if (z && CreationReviewerExtKt.z(this.a.getCreationData())) {
            NoteMobUtils.LJJJJLL(TemplateStage.START_DOWNLOAD_TEMPLATE, LIZ(slipEffect), false, 0, false, false, null, 508);
        }
        SlideSlipStickerSourceManager slideSlipStickerSourceManagerP1 = this.a.p1();
        final InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent2 = this.a;
        InterfaceC431510GpG interfaceC431510GpG = new InterfaceC431510GpG() { // from class: X.0UA2
            @Override // X.InterfaceC431510GpG
            public final void LJIIIZ(Effect effect3) {
                C0RVP c0rvp2 = c0rvp;
                if (c0rvp2 != null) {
                    c0rvp2.onSuccess(effect3, null);
                }
                if (CreationReviewerExtKt.z(infiniSlideSlipBottomStickerComponent2.getCreationData())) {
                    NoteMobUtils.LJJJJLL(TemplateStage.DOWNLOAD_TEMPLATE_FINISH, InfiniSlideSlipBottomStickerComponent$assembleUIAction$1.LIZ(slipEffect), false, 1, true, false, null, 484);
                }
            }

            @Override // X.C0RVP
            public final void onDownloading(Effect effect3, Bundle bundle) {
                C0RVP c0rvp2 = c0rvp;
                if (c0rvp2 != null) {
                    c0rvp2.onDownloading(effect3, null);
                }
            }

            @Override // X.C0RVP
            public final void onSuccess(Effect effect3, Bundle bundle) {
                C0RVP c0rvp2 = c0rvp;
                if (c0rvp2 != null) {
                    c0rvp2.onSuccess(effect3, null);
                }
                if (CreationReviewerExtKt.z(infiniSlideSlipBottomStickerComponent2.getCreationData())) {
                    NoteMobUtils.LJJJJLL(TemplateStage.DOWNLOAD_TEMPLATE_FINISH, InfiniSlideSlipBottomStickerComponent$assembleUIAction$1.LIZ(slipEffect), false, 0, true, false, null, 484);
                }
            }

            @Override // X.C0RVP
            public final void onProgress(Effect effect3, int i, Bundle bundle) {
                C0RVP c0rvp2 = c0rvp;
                if (c0rvp2 != null) {
                    c0rvp2.onProgress(effect3, i, null);
                }
            }

            @Override // X.C0RVP
            public final void onFailed(Effect effect3, ExceptionResult exceptionResult, Bundle bundle) {
                C0RVP c0rvp2 = c0rvp;
                if (c0rvp2 != null) {
                    c0rvp2.onFailed(effect3, exceptionResult, null);
                }
                if (CreationReviewerExtKt.z(infiniSlideSlipBottomStickerComponent2.getCreationData())) {
                    NoteMobUtils.LJJJJLL(TemplateStage.DOWNLOAD_TEMPLATE_FINISH, InfiniSlideSlipBottomStickerComponent$assembleUIAction$1.LIZ(slipEffect), false, 0, false, false, null, 492);
                }
            }
        };
        config.setAssembleBundle(infiniSlideSlipBottomStickerComponent2.D0(C2306291F9c.LIZ(slipEffect)));
        slideSlipStickerSourceManagerP1.LJJIJIIJI(slipEffect, effect, interfaceC431510GpG, config);
        if (slipEffect instanceof C0UAZ) {
            if (CreationReviewerExtKt.B(this.a.getCreationData())) {
                if (Intrinsics.areEqual(config.LIZIZ, "click")) {
                    if (effect2 instanceof GenericTemplate) {
                        CreationData creationData = this.a.getCreationData();
                        GenericTemplate genericTemplate5 = GenericTemplateExtKt.toGenericTemplate(effect2);
                        if (genericTemplate5 != null && (genericTemplateModel4 = genericTemplate5.getGenericTemplateModel()) != null) {
                            template_id2 = genericTemplateModel4.getTemplate_id();
                        } else {
                            template_id2 = null;
                        }
                        GenericTemplate genericTemplate6 = GenericTemplateExtKt.toGenericTemplate(effect2);
                        if (genericTemplate6 != null && (genericTemplateModel3 = genericTemplate6.getGenericTemplateModel()) != null) {
                            title2 = genericTemplateModel3.getTitle();
                        }
                        NoteMobUtils.LJI(creationData, "mini_bar", template_id2, "", title2, Boolean.valueOf(this.a.C1(effect2.getEffectId())), GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(effect2), true, false, null, CameraPositionConfigMaxFrameSize.DEFAULT);
                        return true;
                    }
                    EditImageTemplateModel editImageTemplateModel = this.a.p4;
                    if (editImageTemplateModel != null) {
                        categoryName = editImageTemplateModel.getCategoryName();
                    } else {
                        categoryName = null;
                    }
                    CreationData creationData2 = this.a.getCreationData();
                    if (effect2 != null) {
                        effectId = effect2.getEffectId();
                        name = effect2.getName();
                    } else {
                        effectId = null;
                        name = null;
                    }
                    InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent3 = this.a;
                    if (effect2 != null) {
                        effectId2 = effect2.getEffectId();
                    }
                    NoteMobUtils.LJI(creationData2, "mini_bar", effectId, categoryName, name, Boolean.valueOf(infiniSlideSlipBottomStickerComponent3.C1(effectId2)), false, false, false, null, CameraPositionConfigMaxFrameSize.DEFAULT);
                    return true;
                }
                return true;
            }
            IStickerMob iStickerMobQ1 = this.a.q1();
            if (iStickerMobQ1 == null) {
                return true;
            }
            IStickerMob.DefaultImpls.mobPropCancel$default(iStickerMobQ1, config.LIZIZ, effect2, null, 4, null);
            return true;
        }
        if (!z) {
            return true;
        }
        C0QNC c0qnc = (C0QNC) slipEffect;
        boolean zC1 = this.a.C1(c0qnc.getEffect().getEffectId());
        InterfaceC741680SwN interfaceC741680SwN = this.a.M4;
        if (interfaceC741680SwN != null && (editPageEffectData = interfaceC741680SwN.getData().getEditPageEffectData()) != null && (imageTemplateModel = editPageEffectData.getImageTemplateModel()) != null) {
            imageTemplateModel.setRecommend(zC1);
        }
        if (!CreationReviewerExtKt.z(this.a.getCreationData())) {
            return true;
        }
        if (c0qnc.getEffect() instanceof GenericTemplate) {
            CreationData creationData3 = this.a.getCreationData();
            GenericTemplate genericTemplate7 = GenericTemplateExtKt.toGenericTemplate(c0qnc.getEffect());
            if (genericTemplate7 != null && (genericTemplateModel2 = genericTemplate7.getGenericTemplateModel()) != null) {
                template_id = genericTemplateModel2.getTemplate_id();
            } else {
                template_id = null;
            }
            String tabName = c0qnc.getTabName();
            GenericTemplate genericTemplate8 = GenericTemplateExtKt.toGenericTemplate(c0qnc.getEffect());
            if (genericTemplate8 != null && (genericTemplateModel = genericTemplate8.getGenericTemplateModel()) != null) {
                title = genericTemplateModel.getTitle();
            } else {
                title = null;
            }
            Boolean boolValueOf = Boolean.valueOf(zC1);
            boolean zIsPixelImageTemplateTypeOfGeneric = GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(c0qnc.getEffect());
            Effect effect3 = c0qnc.getEffect();
            if (effect3 != null) {
                genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect3);
            }
            NoteMobUtils.LJJL(creationData3, "mini_bar", template_id, tabName, title, boolValueOf, zIsPixelImageTemplateTypeOfGeneric, true, null, genericTemplate2, 512);
            return true;
        }
        NoteMobUtils.LJJL(this.a.getCreationData(), "mini_bar", c0qnc.getEffect().getEffectId(), c0qnc.getTabName(), c0qnc.getEffect().getName(), Boolean.valueOf(zC1), false, false, null, null, 512);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLLZI(boolean z, View view, float f, int i, int i2) {
        final InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent = this.a;
        infiniSlideSlipBottomStickerComponent.getClass();
        if (z && view != null) {
            if (infiniSlideSlipBottomStickerComponent.L0 == null) {
                Activity activityLJ = C2274291DtI.LJ(infiniSlideSlipBottomStickerComponent);
                C1386130m48 c1386130m48 = new C1386130m48();
                c1386130m48.LIZ.LJIIL = C2274291DtI.LJ(infiniSlideSlipBottomStickerComponent).getResources().getString(R.string.__res_0x7f1129e9);
                c1386130m48.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C2274291DtI.LJ(infiniSlideSlipBottomStickerComponent).getResources(), R.color.ConstTextInverse));
                c1386130m48.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C2274291DtI.LJ(infiniSlideSlipBottomStickerComponent).getResources(), R.color.__res_0x7f060b7b));
                C1386110m46 c1386110m46 = c1386130m48.LIZ;
                c1386110m46.LIZIZ = PageSessionHandleDelay.DEFAULT;
                c1386110m46.LJJ = new InterfaceC1386190m4E() { // from class: X.0UAX
                    @Override // X.InterfaceC1386190m4E
                    public final void bubbleDismiss() {
                        infiniSlideSlipBottomStickerComponent.o1().setBubbleShow(false);
                        infiniSlideSlipBottomStickerComponent.o1().showOrHideCenterTextView(true);
                    }
                };
                c1386110m46.LJJI = new InterfaceC1386200m4F() { // from class: X.0UAY
                    @Override // X.InterfaceC1386200m4F
                    public final void bubbleShow() {
                        infiniSlideSlipBottomStickerComponent.o1().setBubbleShow(true);
                        infiniSlideSlipBottomStickerComponent.o1().showOrHideCenterTextView(false);
                    }
                };
                infiniSlideSlipBottomStickerComponent.L0 = CreativeStylePopoverFactory.LIZ(activityLJ, 1503, c1386130m48);
            }
            InterfaceC1386040m3z interfaceC1386040m3z = infiniSlideSlipBottomStickerComponent.L0;
            if (interfaceC1386040m3z != null) {
                interfaceC1386040m3z.LJII(view, 48, true, f, i, i2);
                return;
            }
            return;
        }
        InterfaceC1386040m3z interfaceC1386040m3z2 = infiniSlideSlipBottomStickerComponent.L0;
        if (interfaceC1386040m3z2 != null) {
            interfaceC1386040m3z2.dismiss();
        }
        infiniSlideSlipBottomStickerComponent.L0 = null;
    }
}
