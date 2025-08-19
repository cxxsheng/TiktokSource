package com.ss.android.ugc.aweme.tools.infini.bottombar;

import X.C0U8H;
import X.C761670TnW;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniMomentStyleBottomBarComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniMomentStyleBottomBarComponent$sceneActions$1$4(Object obj) {
        super(0, obj, InfiniMomentStyleBottomBarComponent.class, "onBottomLeftEffectClick", "onBottomLeftEffectClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniMomentStyleBottomBarComponent infiniMomentStyleBottomBarComponent = (InfiniMomentStyleBottomBarComponent) this.receiver;
        C761670TnW c761670TnW = infiniMomentStyleBottomBarComponent.f13197m;
        KProperty<Object>[] kPropertyArr = InfiniMomentStyleBottomBarComponent.u;
        C0U8H c0u8h = (C0U8H) c761670TnW.getValue(infiniMomentStyleBottomBarComponent, kPropertyArr[6]);
        if (c0u8h != null) {
            if (!c0u8h.LJIILJJIL()) {
                c0u8h.LLLLLLLZIL("click_bottom_left_btn", true, false, true, 1);
                return;
            } else {
                c0u8h.LLLLLLLZIL("click_bottom_left_btn", false, false, true, 1);
                return;
            }
        }
        EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi = (EditSlideSlipBottomStickerApi) infiniMomentStyleBottomBarComponent.l.getValue(infiniMomentStyleBottomBarComponent, kPropertyArr[5]);
        if (editSlideSlipBottomStickerApi == null) {
            return;
        }
        if (!editSlideSlipBottomStickerApi.LJIILJJIL()) {
            editSlideSlipBottomStickerApi.LLLLLLLZIL("click_bottom_left_btn", true, false, true, 1);
        } else {
            editSlideSlipBottomStickerApi.LLLLLLLZIL("click_bottom_left_btn", false, false, true, 1);
        }
    }
}
