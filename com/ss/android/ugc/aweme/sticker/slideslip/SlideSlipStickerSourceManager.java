package com.ss.android.ugc.aweme.sticker.slideslip;

import X.C0RVK;
import X.C2301241Evf;
import X.C694510R5y;
import X.C707190Rhq;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.sticker.slideslip.config.UIConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class SlideSlipStickerSourceManager extends BaseStickerSourceManager {
    public static final /* synthetic */ int LJLJJLL = 0;

    public final void LJJIJIIJIL(String enterMethod, PresetResource presetResource) {
        boolean z;
        List<C2301241Evf> list;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LJJLIIIJILLIZJL = presetResource;
        this.LJJJJZ = enterMethod;
        setNeedRefresh(true);
        if (enterMethod.length() > 0) {
            this.LJJJJL = System.currentTimeMillis();
        }
        if (this.LIZJ.LJJ.invoke() != null && ((list = this.LJJIJLIJ) == null || ((ArrayList) list).isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !this.LIZJ.LJJLJ.invoke().booleanValue();
        if (!z && this.LIZJ.LJI.invoke().booleanValue() && !this.LJJLIIIIJ && !this.LIZJ.LJJLIL.invoke().booleanValue()) {
            LJI();
            this.LJJLIIIIJ = true;
        }
        if (LJJII() && (!((ArrayList) this.LJJJ).isEmpty())) {
            BaseStickerSourceManager.LJIL(this, false, false, true, enterMethod, false, 51);
            setNeedRefresh(false);
            return;
        }
        if ((!((ArrayList) this.LJJIJIIJI).isEmpty()) && LIZ() && LIZIZ() && LIZJ() && LIZLLL()) {
            BaseStickerSourceManager.LJIL(this, false, false, true, enterMethod, false, 51);
            setNeedRefresh(false);
            if (!LJJII() || !((ArrayList) this.LJJJ).isEmpty()) {
                return;
            }
            this.LJIJJLI = false;
            setNeedRefresh(true);
            return;
        }
        C707190Rhq.LIZ("showSlideSlipStickerUI -- fetchStickerWithTimeMill");
        fetchStickerWithTimeMill$default(this, null, false, z2, false, false, this.LIZJ, 27, null);
        this.LJIJJLI = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0084 A[PHI: r0 r3
      0x0084: PHI (r0v23 java.lang.String) = (r0v20 java.lang.String), (r0v31 java.lang.String) binds: [B:31:0x0081, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x0084: PHI (r3v3 com.ss.android.ugc.effectmanager.effect.model.Effect) = 
      (r3v1 com.ss.android.ugc.effectmanager.effect.model.Effect)
      (r3v5 com.ss.android.ugc.effectmanager.effect.model.Effect)
     binds: [B:31:0x0081, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJI(com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect r15, com.ss.android.ugc.effectmanager.effect.model.Effect r16, X.C0RVP r17, com.ss.android.ugc.aweme.sticker.slideslip.ApplyEffectConfig r18) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipStickerSourceManager.LJJIJIIJI(com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect, com.ss.android.ugc.effectmanager.effect.model.Effect, X.0RVP, com.ss.android.ugc.aweme.sticker.slideslip.ApplyEffectConfig):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlideSlipStickerSourceManager(LifecycleOwner lifecycleOwner, SlideSlipBottomStickerScene slideSlipBottomStickerScene, UIConfig uiConfig, Function1<? super C0RVK<?>, Unit> submitEffectRequest, C694510R5y<Boolean> c694510R5y) {
        super(lifecycleOwner, slideSlipBottomStickerScene, uiConfig, submitEffectRequest, c694510R5y);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(slideSlipBottomStickerScene, "slideSlipBottomStickerScene");
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        Intrinsics.checkNotNullParameter(submitEffectRequest, "submitEffectRequest");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void fetchStickerWithTimeMill$default(final com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipStickerSourceManager r10, java.lang.String r11, boolean r12, boolean r13, boolean r14, boolean r15, com.ss.android.ugc.aweme.sticker.slideslip.config.UIConfig r16, int r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipStickerSourceManager.fetchStickerWithTimeMill$default(com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipStickerSourceManager, java.lang.String, boolean, boolean, boolean, boolean, com.ss.android.ugc.aweme.sticker.slideslip.config.UIConfig, int, java.lang.Object):void");
    }
}
