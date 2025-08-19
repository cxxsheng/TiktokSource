package com.ss.android.ugc.aweme.sticker;

import X.C744050T0m;
import X.C744080T0p;
import X.C744170T0y;
import X.InterfaceC721330SBc;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.sticker.text.CoverEffectTextMob;
import com.ss.android.ugc.aweme.sticker.text.DMTEditStickerMgr;
import com.ss.android.ugc.aweme.sticker.text.DMTEditTextStickerMgr;
import com.ss.android.ugc.aweme.sticker.text.NewRecordTextStickerInputLayout;
import com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TextStickerService implements InterfaceC721330SBc {
    public EffectTextMgr LIZ;
    public final CoverEffectTextMob LIZIZ = new CoverEffectTextMob(null, null, "photo_post_page", null, null);

    @Override // X.InterfaceC721330SBc
    public final EffectTextMgr LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC721330SBc
    public final void init() {
        DMTEditStickerMgr.LIZ();
        DMTEditTextStickerMgr.LIZ();
        DMTEditTextStickerMgr.LIZIZ();
    }

    @Override // X.InterfaceC721330SBc
    public final NewRecordTextStickerInputLayout LJ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        NewRecordTextStickerInputLayout newRecordTextStickerInputLayout = new NewRecordTextStickerInputLayout(i, context);
        newRecordTextStickerInputLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
        View view = newRecordTextStickerInputLayout.H0;
        if (view != null) {
            view.setVisibility(8);
        }
        return newRecordTextStickerInputLayout;
    }

    @Override // X.InterfaceC721330SBc
    public final void LJI(Function1 function1, boolean z) {
        ALambdaS490S0200000_17 aLambdaS490S0200000_17 = new ALambdaS490S0200000_17(this, (TextStickerService) function1, (Function1<? super Boolean, Unit>) 95);
        EffectTextMgr effectTextMgr = this.LIZ;
        if (effectTextMgr != null) {
            effectTextMgr.LIZLLL(aLambdaS490S0200000_17, z);
        } else {
            aLambdaS490S0200000_17.invoke(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC721330SBc
    public final void LIZLLL(AppCompatActivity appCompatActivity, C744080T0p effectTextComponentInfo) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "appCompatActivity");
        Intrinsics.checkNotNullParameter(effectTextComponentInfo, "effectTextComponentInfo");
        C744170T0y c744170T0y = new C744170T0y(0);
        c744170T0y.LJ = false;
        c744170T0y.LIZJ = effectTextComponentInfo.LJIILIIL;
        c744170T0y.LJIIIIZZ = effectTextComponentInfo.LJIILJJIL;
        EffectTextMgr effectTextMgr = new EffectTextMgr(appCompatActivity, effectTextComponentInfo.LIZLLL, effectTextComponentInfo.LJ, effectTextComponentInfo.LJII, c744170T0y);
        effectTextMgr.LJFF(effectTextComponentInfo.LIZ, effectTextComponentInfo.LIZIZ, NetworkUtils.isWifi(appCompatActivity));
        effectTextMgr.LIZIZ(effectTextComponentInfo.LIZJ, false);
        CoverEffectTextMob coverEffectTextMob = new CoverEffectTextMob(effectTextComponentInfo.LJIIIIZZ, effectTextComponentInfo.LJIIIZ, effectTextComponentInfo.LJFF, effectTextComponentInfo.LJIILL, effectTextComponentInfo.LJIILLIIL);
        effectTextMgr.LJIIJJI = coverEffectTextMob;
        effectTextMgr.LJIIJ.B = coverEffectTextMob;
        effectTextMgr.LJIILIIL = effectTextComponentInfo.LJI;
        effectTextMgr.LJIIL = new ALambdaS893S0100000_9(appCompatActivity, 635);
        this.LIZ = effectTextMgr;
    }

    @Override // X.InterfaceC721330SBc
    public final void LIZ(AppCompatActivity appCompatActivity, C744080T0p effectTextComponentInfo, FragmentManager fragmentManager) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(appCompatActivity, "appCompatActivity");
        Intrinsics.checkNotNullParameter(effectTextComponentInfo, "effectTextComponentInfo");
        if (fragmentManager == null) {
            return;
        }
        C744050T0m c744050T0m = new C744050T0m(appCompatActivity, effectTextComponentInfo);
        c744050T0m.LJIIJ(c744050T0m.LJIJI.LIZJ, fragmentManager);
        CoverEffectTextMob coverEffectTextMob = new CoverEffectTextMob(effectTextComponentInfo.LJIIIIZZ, effectTextComponentInfo.LJIIIZ, effectTextComponentInfo.LJFF, effectTextComponentInfo.LJIILL, effectTextComponentInfo.LJIILLIIL);
        c744050T0m.LJIIJJI = coverEffectTextMob;
        c744050T0m.LJIIJ.B = coverEffectTextMob;
        c744050T0m.LJIILIIL = effectTextComponentInfo.LJI;
        c744050T0m.LJIIL = new ALambdaS893S0100000_9(appCompatActivity, 636);
        this.LIZ = c744050T0m;
    }

    @Override // X.InterfaceC721330SBc
    public final void LJFF(BaseShortVideoContext baseShortVideoContext, int i, int i2, boolean z, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "baseShortVideoContext");
        LIZIZ(baseShortVideoContext, i, i2, z, "default", 0, function1);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00d9  */
    @Override // X.InterfaceC721330SBc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r22, int r23, int r24, boolean r25, java.lang.String r26, int r27, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r28) {
        /*
            r21 = this;
            r1 = r22
            java.lang.String r0 = "baseShortVideoContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "coverSelectedFrom"
            r5 = r26
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            kotlin.jvm.internal.ALambdaS490S0200000_17 r3 = new kotlin.jvm.internal.ALambdaS490S0200000_17
            r0 = 96
            r7 = r28
            r4 = r21
            r3.<init>(r4, r7, r0)
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel
            java.lang.String r2 = ""
            r18 = r27
            r10 = r25
            r15 = r24
            r14 = r23
            if (r0 == 0) goto L9e
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0TKB r0 = r0.LJIIJJI()
            int[] r9 = r0.LJIILJJIL(r1)
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r1 = (com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel) r1
            boolean r0 = r1.isImageEditMode()
            r8 = 1
            r7 = 0
            if (r0 != 0) goto L43
            boolean r0 = r1.isEnableOptimizedRatioMask()
            if (r0 == 0) goto L47
        L43:
            r9[r7] = r14
            r9[r8] = r15
        L47:
            com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr r11 = r4.LIZ
            if (r11 == 0) goto L76
            com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel r0 = r1.getCoverPublishModel()
            com.ss.android.ugc.aweme.editSticker.model.EffectTextModel r12 = r0.getEffectTextModel()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r1.getEditContextModel()
            java.lang.String r6 = r0.getCreationId()
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0Sdf r1 = r0.LJJIJL()
            com.ss.android.ugc.aweme.draft.repository.DraftResourceType r0 = com.ss.android.ugc.aweme.draft.repository.DraftResourceType.STICKER
            java.lang.String r13 = r1.LIZIZ(r6, r0)
            r14 = r9[r7]
            r15 = r9[r8]
            r16 = r10
            r19 = r3
            r17 = r5
            r11.LJ(r12, r13, r14, r15, r16, r17, r18, r19)
        L76:
            com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr r0 = r4.LIZ
            if (r0 != 0) goto L9d
            r3.invoke(r2)
            com.ss.android.ugc.aweme.sticker.text.CoverEffectTextMob r0 = r4.LIZIZ
            X.0Rot r3 = new X.0Rot
            r4 = 0
            r9 = 0
            r20 = 65471(0xffbf, float:9.1744E-41)
            r5 = r4
            r6 = r4
            r7 = r4
            r8 = r4
            r11 = r9
            r12 = r4
            r13 = r4
            r14 = r4
            r15 = r4
            r16 = r9
            r17 = r4
            r18 = r4
            r19 = r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r0.LJ(r3)
        L9d:
            return
        L9e:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.shortvideo.infini.CreationData
            if (r0 == 0) goto L76
            com.ss.ugc.aweme.creative.PublishModel r0 = r1.getPublishModel()
            com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel r0 = r0.getCoverPublishModel()
            if (r0 == 0) goto Ld9
            com.ss.android.ugc.aweme.editSticker.model.EffectTextModel r12 = r0.getEffectTextModel()
            if (r12 == 0) goto Ld9
            com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr r11 = r4.LIZ
            if (r11 == 0) goto Ldd
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r1.getEditContextModel()
            java.lang.String r6 = r0.getCreationId()
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0Sdf r1 = r0.LJJIJL()
            com.ss.android.ugc.aweme.draft.repository.DraftResourceType r0 = com.ss.android.ugc.aweme.draft.repository.DraftResourceType.STICKER
            java.lang.String r13 = r1.LIZIZ(r6, r0)
            r16 = r10
            r19 = r3
            r17 = r5
            r11.LJ(r12, r13, r14, r15, r16, r17, r18, r19)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        Ld7:
            if (r0 != 0) goto L76
        Ld9:
            r7.invoke(r2)
            goto L76
        Ldd:
            r7.invoke(r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto Ld7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.TextStickerService.LIZIZ(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext, int, int, boolean, java.lang.String, int, kotlin.jvm.functions.Function1):void");
    }
}
