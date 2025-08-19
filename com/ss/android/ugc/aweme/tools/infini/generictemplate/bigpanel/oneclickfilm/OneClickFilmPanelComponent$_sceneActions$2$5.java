package com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.oneclickfilm;

import X.C0UD0;
import X.C2312821FYf;
import X.C708970Rki;
import X.C709000Rkl;
import X.InterfaceC726790SWc;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.template.EnableGenericTemplateEdit;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.config.OneClickFilmPanelShowEditEntrance;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.TemplateEditPanelEnterFrom;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public /* synthetic */ class OneClickFilmPanelComponent$_sceneActions$2$5 extends FunctionReferenceImpl implements Function1<C709000Rkl<GenericEffectPanelModel>, Unit> {
    public OneClickFilmPanelComponent$_sceneActions$2$5(Object obj) {
        super(1, obj, OneClickFilmPanelComponent.class, "unSelectEffect", "unSelectEffect(Lcom/ss/android/ugc/aweme/sticker/view/internal/viewmodels/StickerSelectRequest;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C709000Rkl<GenericEffectPanelModel> c709000Rkl) {
        invoke2(c709000Rkl);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C709000Rkl<GenericEffectPanelModel> p0) {
        Effect effect;
        InterfaceC726790SWc interfaceC726790SWc;
        Intrinsics.checkNotNullParameter(p0, "p0");
        OneClickFilmPanelComponent oneClickFilmPanelComponent = (OneClickFilmPanelComponent) this.receiver;
        oneClickFilmPanelComponent.getClass();
        if (EnableGenericTemplateEdit.LIZ() && ((Boolean) OneClickFilmPanelShowEditEntrance.LIZ.getValue()).booleanValue()) {
            Effect effect2 = GenericEffectPanelModelKt.getEffect(p0.LIZ);
            if (effect2 != null) {
                boolean zBL = false;
                if (oneClickFilmPanelComponent.N0().LIZJ(effect2, false).getFirst() != CommonDataState.DOWNLOAD_FAILED) {
                    C0UD0 c0ud0E0 = oneClickFilmPanelComponent.E0();
                    if (c0ud0E0 != null) {
                        zBL = c0ud0E0.bL(p0.LIZIZ, new SlipEffect.SlipHotEffect(effect2, "OneClickFilmPanelComponent"), oneClickFilmPanelComponent.V, TemplateEditPanelEnterFrom.ONE_CLICK_FILM_PANEL);
                    }
                    oneClickFilmPanelComponent.z = zBL;
                    if (zBL) {
                        C2312821FYf c2312821FYf = oneClickFilmPanelComponent.s;
                        if (c2312821FYf != null && (interfaceC726790SWc = (InterfaceC726790SWc) oneClickFilmPanelComponent.r.getValue()) != null) {
                            interfaceC726790SWc.LIZ(c2312821FYf);
                        }
                        oneClickFilmPanelComponent.s = null;
                        if (oneClickFilmPanelComponent.b.isAdded(oneClickFilmPanelComponent.I0())) {
                            oneClickFilmPanelComponent.b.hide(oneClickFilmPanelComponent.I0());
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (CreationReviewerExtKt.LIZIZ(oneClickFilmPanelComponent.getCreationData()) || CreationReviewerExtKt.LLLILZJ(oneClickFilmPanelComponent.getCreationData()) || (effect = GenericEffectPanelModelKt.getEffect(p0.LIZ)) == null || C708970Rki.LIZLLL(effect, p0.LIZIZ, RequestSource.UI_CLICK, p0.LJI) == null) {
            return;
        }
        oneClickFilmPanelComponent.w = null;
        oneClickFilmPanelComponent.u0(null, null);
    }
}
