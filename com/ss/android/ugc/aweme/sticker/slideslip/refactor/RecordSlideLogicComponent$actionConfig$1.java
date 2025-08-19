package com.ss.android.ugc.aweme.sticker.slideslip.refactor;

import X.C0G7E;
import X.C0QNC;
import X.C0R4O;
import X.C0RHL;
import X.C0RXB;
import X.C0UAZ;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2301291Evk;
import X.C420420GTt;
import X.C430240GnD;
import X.C694510R5y;
import X.C700060RRh;
import X.C707140Rhl;
import X.C708970Rki;
import X.InterfaceC497690JWy;
import X.InterfaceC690730QwO;
import X.InterfaceC700130RRo;
import X.InterfaceC765020Tsv;
import Y.AConsumerS103S0100000_16;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.external.ability.IAVCameraService;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.sticker.repository.api.FavoriteModifyFrom;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerDownloader;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository;
import com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.config.SlideSlipAutoUseLastScrollEffect;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Single;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordSlideLogicComponent$actionConfig$1 implements IActionConfig {
    public final /* synthetic */ RecordSlideLogicComponent a;

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJI() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLJILJILJ(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLJJIII() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLZ() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void d(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLILZ() {
        this.a.s0();
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJ() {
        RecordSlideLogicComponent.u0(this.a, true, false, 13);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJLI() {
        this.a.JO0().getClass();
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final C2301291Evk LJJLJLI() {
        return this.a.JO0().LJJ;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLLLLZ() {
        RecordSlideLogicComponent recordSlideLogicComponent = this.a;
        recordSlideLogicComponent.whenReady(recordSlideLogicComponent, RecordStickerLogicComponent.class, AFLambdaS371S0000000_16.get$arr$(384));
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLLLZ() {
        this.a.JO0().LJ();
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean h() {
        return this.a.JO0().LJIJI;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean LLFF() {
        C694510R5y c694510R5yU7;
        C0RHL c0rhlZ0 = this.a.z0();
        if (c0rhlZ0 != null && (c694510R5yU7 = c0rhlZ0.U7()) != null) {
            return Intrinsics.areEqual(c694510R5yU7.LIZLLL(), Boolean.TRUE);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLILZJ() {
        InterfaceC700130RRo interfaceC700130RRoB;
        IStickerRepository iStickerRepositoryLJJIJIIJIL;
        IStickerDownloader iStickerDownloaderLJIJI;
        C0RHL c0rhlZ0 = this.a.z0();
        if (c0rhlZ0 != null && (interfaceC700130RRoB = c0rhlZ0.B()) != null && (iStickerRepositoryLJJIJIIJIL = interfaceC700130RRoB.LJJIJIIJIL()) != null && (iStickerDownloaderLJIJI = iStickerRepositoryLJJIJIIJIL.LJIJI()) != null) {
            iStickerDownloaderLJIJI.LIZJ(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void cancelEffect() {
        C0RHL c0rhlZ0 = this.a.z0();
        if (c0rhlZ0 != null) {
            C700060RRh.LJIIIZ(c0rhlZ0, C708970Rki.LIZ(RequestSource.UI_CLICK, null, Boolean.valueOf(SlideSlipAutoUseLastScrollEffect.LIZ()), 2));
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLLLLIL() {
        InterfaceC700130RRo interfaceC700130RRoB;
        C0RHL c0rhlZ0 = this.a.z0();
        if (c0rhlZ0 != null && (interfaceC700130RRoB = c0rhlZ0.B()) != null) {
            interfaceC700130RRoB.setEffectIconClickTime(System.currentTimeMillis());
        }
        C0RHL c0rhlZ02 = this.a.z0();
        if (c0rhlZ02 != null) {
            c0rhlZ02.Jc("click_more", true);
        }
        this.a.f12828m.LJI(Unit.INSTANCE);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean LLJLLIL() {
        Effect effectLIZLLL;
        Effect effectLJJJJIZL;
        InterfaceC700130RRo interfaceC700130RRoB;
        if (this.a.JO0().LJIIIIZZ instanceof C0QNC) {
            Object obj = this.a.JO0().LJIIIIZZ;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffectNormal");
            Effect effect = ((C0QNC) obj).getEffect();
            C0RHL c0rhlZ0 = this.a.z0();
            String parent = null;
            if (c0rhlZ0 != null) {
                effectLIZLLL = C700060RRh.LIZLLL(c0rhlZ0);
            } else {
                effectLIZLLL = null;
            }
            if (!Intrinsics.areEqual(effect, effectLIZLLL)) {
                return false;
            }
            List<String> children = effect.getChildren();
            if (children != null && children.size() > 0) {
                C0RHL c0rhlZ02 = this.a.z0();
                if (c0rhlZ02 != null && (interfaceC700130RRoB = c0rhlZ02.B()) != null) {
                    effectLJJJJIZL = interfaceC700130RRoB.LJJJJIZL();
                } else {
                    effectLJJJJIZL = null;
                }
                if (Intrinsics.areEqual(effectLJJJJIZL, effect)) {
                    return false;
                }
                if (effectLJJJJIZL != null) {
                    parent = effectLJJJJIZL.getParent();
                }
                if (!Intrinsics.areEqual(parent, effect.getEffectId())) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public RecordSlideLogicComponent$actionConfig$1(RecordSlideLogicComponent recordSlideLogicComponent) {
        this.a = recordSlideLogicComponent;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJIII(String str) {
        AVPerformanceMonitor.LJIJI("tool_slideslip_scroll", str, null, 12);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void startMonitorFps(String str) {
        AVPerformanceMonitor.LJIILJJIL("tool_slideslip_scroll", str, null, 12);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLJL(SlipEffect slipEffect) {
        C707140Rhl c707140RhlJO0 = this.a.JO0();
        c707140RhlJO0.LJIIIIZZ = slipEffect;
        if (slipEffect != null) {
            if ((slipEffect instanceof C0QNC) || (slipEffect instanceof C0UAZ)) {
                c707140RhlJO0.LIZJ = slipEffect;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void a0(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        RecordSlideLogicComponent recordSlideLogicComponent = this.a;
        recordSlideLogicComponent.whenReady(recordSlideLogicComponent, RecordStickerLogicComponent.class, new ALambdaS900S0100000_16(effect, 871));
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void l(Effect effect) {
        InterfaceC700130RRo interfaceC700130RRoB;
        C0RHL c0rhlZ0 = this.a.z0();
        if (c0rhlZ0 != null && (interfaceC700130RRoB = c0rhlZ0.B()) != null) {
            interfaceC700130RRoB.LIZLLL(effect);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void onEffectDownloadFinish(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        C0RHL c0rhlZ0 = this.a.z0();
        if (c0rhlZ0 != null) {
            c0rhlZ0.onEffectDownloadFinish(effect);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJLIIL(String clickMethod) {
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        this.a.o.LJI(Unit.INSTANCE);
        C0RHL c0rhlZ0 = this.a.z0();
        if (c0rhlZ0 != null) {
            c0rhlZ0.vy("closePanel");
        }
        IPM ipm = IPM.LIZ;
        AFLambdaS371S0000000_16 aFLambdaS371S0000000_16 = AFLambdaS371S0000000_16.get$arr$(382);
        ipm.getClass();
        IPM.LJ(aFLambdaS371S0000000_16);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean LLLII(MotionEvent motionEvent) {
        C0R4O c0r4oWt;
        Boolean boolValueOf;
        if (motionEvent == null) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            this.a.x0().MF0("slide_prop_panel");
            if (motionEvent == null) {
                return false;
            }
        }
        InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) this.a.getDiContainer().LJIILIIL(null, InterfaceC690730QwO.class);
        if (interfaceC690730QwO == null || (c0r4oWt = interfaceC690730QwO.Wt()) == null || (boolValueOf = Boolean.valueOf(c0r4oWt.LIZIZ(motionEvent))) == null) {
            return false;
        }
        return boolValueOf.booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLILZ(final Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        CreativeMonitorExperiment.LJII("tool_performance_record_effect_first_tab", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.slideslip.refactor.RecordSlideLogicComponent$actionConfig$1$mobSlideFirstScreenIconLoadSuccess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(params);
                return Unit.INSTANCE;
            }
        });
        IPM.LIZ.LIZLLL("tool_perf_record_open_prop_slide_panel", "render_first_screen_icon_finish", null, AFLambdaS371S0000000_16.get$arr$(385));
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean h0(Effect effect) {
        InterfaceC700130RRo interfaceC700130RRoB;
        IStickerRepository iStickerRepositoryLJJIJIIJIL;
        C0G7E c0g7eLJIJ;
        Intrinsics.checkNotNullParameter(effect, "effect");
        C0RHL c0rhlZ0 = this.a.z0();
        if (c0rhlZ0 != null && (interfaceC700130RRoB = c0rhlZ0.B()) != null && (iStickerRepositoryLJJIJIIJIL = interfaceC700130RRoB.LJJIJIIJIL()) != null && (c0g7eLJIJ = iStickerRepositoryLJJIJIIJIL.LJIJ()) != null && c0g7eLJIJ.LJIILIIL(effect.getEffectId())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c1 A[RETURN] */
    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s(boolean r18) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.slideslip.refactor.RecordSlideLogicComponent$actionConfig$1.s(boolean):void");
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
        RecordSlideLogicComponent recordSlideLogicComponent = this.a;
        recordSlideLogicComponent.whenReady(recordSlideLogicComponent, RecordStickerLogicComponent.class, new ALambdaS141S1100000_16(str, l, 52));
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJLLILLLL(float f, float f2) {
        C0R4O c0r4oWt;
        C0R4O c0r4oWt2;
        this.a.x0().MF0("slide_prop_panel");
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, f, f2, 0);
        InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) this.a.a.LJIILIIL(null, InterfaceC690730QwO.class);
        if (interfaceC690730QwO != null && (c0r4oWt2 = interfaceC690730QwO.Wt()) != null) {
            Intrinsics.checkNotNull(motionEventObtain);
            c0r4oWt2.LIZIZ(motionEventObtain);
        }
        motionEventObtain.recycle();
        long j = jUptimeMillis + 50;
        MotionEvent motionEventObtain2 = MotionEvent.obtain(j, j, 1, f, f2, 0);
        InterfaceC690730QwO interfaceC690730QwO2 = (InterfaceC690730QwO) this.a.a.LJIILIIL(null, InterfaceC690730QwO.class);
        if (interfaceC690730QwO2 != null && (c0r4oWt = interfaceC690730QwO2.Wt()) != null) {
            Intrinsics.checkNotNull(motionEventObtain2);
            c0r4oWt.LIZIZ(motionEventObtain2);
        }
        motionEventObtain2.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLIILIL(int i, SlipEffect slipEffect) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(slipEffect, "slipEffect");
        if (slipEffect instanceof C0QNC) {
            C0QNC c0qnc = (C0QNC) slipEffect;
            if (!this.a.h.contains(c0qnc.getEffect().getEffectId())) {
                if (Intrinsics.areEqual(C0RXB.LIZJ(this.a.getShortVideoContext(), c0qnc.getEffect()), Boolean.TRUE) && Intrinsics.areEqual(this.a.JO0().LJJI, "auto_open")) {
                    bundle = new Bundle();
                    bundle.putString("prop_selected_from", FaceStickerBean.sCurPropSource);
                } else {
                    bundle = new Bundle();
                    bundle.putString("prop_selected_from", "拍摄页_prop_panel_slider_bar");
                }
                this.a.h.add(c0qnc.getEffect().getEffectId());
                RecordSlideLogicComponent recordSlideLogicComponent = this.a;
                IStickerMob iStickerMob = (IStickerMob) recordSlideLogicComponent.g.getValue(recordSlideLogicComponent, RecordSlideLogicComponent.F[7]);
                if (iStickerMob != null) {
                    iStickerMob.LIZJ(c0qnc.getEffect(), c0qnc.getTabName(), "slide_bar", i, "slide_bar", bundle);
                }
                ShortVideoContext shortVideoContext = this.a.getShortVideoContext();
                shortVideoContext.V2.add(c0qnc.getEffect().getEffectId());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLFFF(SlipBottomStatus slipBottomStatus, String str, boolean z) {
        IActionConfig.DefaultImpls.LIZLLL(slipBottomStatus, str);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJI(List<? extends Effect> propList, List<String> tabNameList, List<Integer> imprPositionList) {
        Intrinsics.checkNotNullParameter(propList, "propList");
        Intrinsics.checkNotNullParameter(tabNameList, "tabNameList");
        Intrinsics.checkNotNullParameter(imprPositionList, "imprPositionList");
        RecordSlideLogicComponent recordSlideLogicComponent = this.a;
        IStickerMob iStickerMob = (IStickerMob) recordSlideLogicComponent.g.getValue(recordSlideLogicComponent, RecordSlideLogicComponent.F[7]);
        if (iStickerMob != null) {
            iStickerMob.LJIIIIZZ("slide_bar", propList, tabNameList, imprPositionList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void a(String tab, int i, Effect effect) {
        boolean zIsLogin;
        boolean z;
        InterfaceC700130RRo interfaceC700130RRoB;
        IStickerRepository iStickerRepositoryLJJIJIIJIL;
        C0G7E c0g7eLJIJ;
        Single<List<String>> singleLIZJ;
        InterfaceC700130RRo interfaceC700130RRoB2;
        IStickerRepository iStickerRepositoryLJJIJIIJIL2;
        C0G7E c0g7eLJIJ2;
        InterfaceC497690JWy accountService;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(tab, "tab");
        RecordSlideLogicComponent recordSlideLogicComponent = this.a;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        T t2 = 0;
        if (!zIsLogin) {
            CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(C2274291DtI.LJ(recordSlideLogicComponent), "video_shoot_page", (String) null, 12));
            t2 = Unit.INSTANCE;
        }
        c420420GTt.LIZJ = t2;
        C0RHL c0rhlZ0 = this.a.z0();
        if (c0rhlZ0 != null && (interfaceC700130RRoB2 = c0rhlZ0.B()) != null && (iStickerRepositoryLJJIJIIJIL2 = interfaceC700130RRoB2.LJJIJIIJIL()) != null && (c0g7eLJIJ2 = iStickerRepositoryLJJIJIIJIL2.LJIJ()) != null && c0g7eLJIJ2.LJIILIIL(effect.getEffectId())) {
            z = true;
        } else {
            z = false;
        }
        RecordSlideLogicComponent recordSlideLogicComponent2 = this.a;
        IStickerMob iStickerMob = (IStickerMob) recordSlideLogicComponent2.g.getValue(recordSlideLogicComponent2, RecordSlideLogicComponent.F[7]);
        if (iStickerMob != null) {
            iStickerMob.LJFF(effect, !z, false, "slide_bar", TuplesKt.to("tab_name", tab), TuplesKt.to("tab_type", "slide_bar"), TuplesKt.to("impr_position", String.valueOf(i)));
        }
        if (!z && !((Boolean) this.a.x0().nA().getValue()).booleanValue() && ((IAVCameraService) this.a.A.getValue()).canAddCameraWidgetPop(C2274291DtI.LJ(this.a), "video_shoot_page", "effect", "collect_effect")) {
            ((IAVCameraService) this.a.A.getValue()).openAddCameraWidgetPop(C2274291DtI.LJ(this.a), "video_shoot_page", "effect", "collect_effect");
        }
        C0RHL c0rhlZ02 = this.a.z0();
        if (c0rhlZ02 != null && (interfaceC700130RRoB = c0rhlZ02.B()) != null && (iStickerRepositoryLJJIJIIJIL = interfaceC700130RRoB.LJJIJIIJIL()) != null && (c0g7eLJIJ = iStickerRepositoryLJJIJIIJIL.LJIJ()) != null && (singleLIZJ = c0g7eLJIJ.LIZJ(effect, z, FavoriteModifyFrom.BOTTOM_GALLERY)) != null) {
            singleLIZJ.subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS86S0110000_16(this.a, z, 31), 57), new AConsumerS103S0100000_16((Function1) AFLambdaS371S0000000_16.get$arr$(383), 57));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b6  */
    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LLZLL(com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect r5, com.ss.android.ugc.effectmanager.effect.model.Effect r6, X.C0RVP r7, com.ss.android.ugc.aweme.sticker.slideslip.ApplyEffectConfig r8) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.slideslip.refactor.RecordSlideLogicComponent$actionConfig$1.LLZLL(com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect, com.ss.android.ugc.effectmanager.effect.model.Effect, X.0RVP, com.ss.android.ugc.aweme.sticker.slideslip.ApplyEffectConfig):boolean");
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLLZI(boolean z, View view, float f, int i, int i2) {
        IActionConfig.DefaultImpls.showBubbleView(this, z, view, f, i, i2);
    }
}
