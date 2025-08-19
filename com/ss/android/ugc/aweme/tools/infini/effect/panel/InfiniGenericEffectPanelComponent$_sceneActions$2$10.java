package com.ss.android.ugc.aweme.tools.infini.effect.panel;

import X.C1826230xVy;
import X.C694510R5y;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.InfiniSlideGroupComponent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public /* synthetic */ class InfiniGenericEffectPanelComponent$_sceneActions$2$10 extends FunctionReferenceImpl implements Function0<Boolean> {
    public InfiniGenericEffectPanelComponent$_sceneActions$2$10(Object obj) {
        super(0, obj, C1826230xVy.class, "needFilter", "needFilter()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean zAreEqual;
        InfiniSlideGroupComponent infiniSlideGroupComponentZ0;
        C694510R5y<Boolean> c694510R5y;
        C694510R5y<Boolean> c694510R5y2;
        C1826230xVy c1826230xVy = (C1826230xVy) this.receiver;
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponentX0 = c1826230xVy.X0();
        boolean z = false;
        if (infiniSlideSlipBottomStickerComponentX0 != null && (c694510R5y2 = infiniSlideSlipBottomStickerComponentX0.v4) != null) {
            zAreEqual = Intrinsics.areEqual(c694510R5y2.LIZLLL(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual || (((infiniSlideGroupComponentZ0 = c1826230xVy.Z0()) != null && (c694510R5y = infiniSlideGroupComponentZ0.x) != null && Intrinsics.areEqual(c694510R5y.LIZLLL(), Boolean.TRUE)) || ABManager.getInstance().getBooleanValue(true, "edit_page_support_slide_close_local_filter", 31744, false))) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
