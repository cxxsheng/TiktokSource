package com.ss.android.ugc.aweme.adveditor;

import X.C714400RtT;
import X.C724810SOm;
import X.C732290ShE;
import X.C733590SjK;
import X.C733600SjL;
import X.C733610SjM;
import X.C734130SkC;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.property.TextPanelAndAdvanceSupportNewTextTemplate;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ADVEditorExtKt {
    public static final boolean LIZLLL(BaseSticker baseSticker) {
        if (baseSticker == null) {
            return false;
        }
        if (baseSticker.LJJLI() != 0 && baseSticker.LJJLI() != 11) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(BaseSticker baseSticker) {
        if (baseSticker == null || !(baseSticker instanceof C733600SjL) || !((C733600SjL) baseSticker).L.LIZIZ.isUseNewTextTemplate()) {
            return false;
        }
        return true;
    }

    public static final boolean LJFF(BaseSticker baseSticker) {
        if (baseSticker == null) {
            return false;
        }
        if (baseSticker.LJJLI() != 5 && !(baseSticker instanceof C733610SjM)) {
            return false;
        }
        return true;
    }

    public static final boolean LJI(BaseSticker baseSticker) {
        if (baseSticker == null || !(baseSticker instanceof C733610SjM) || !C733590SjK.LIZ(((C733600SjL) baseSticker).L.LIZIZ)) {
            return false;
        }
        return true;
    }

    public static final boolean LIZ(BaseSticker baseSticker) {
        int iLJJLI;
        boolean z;
        C733600SjL c733600SjL;
        C732290ShE c732290ShE;
        TextTemplateStickerModel textTemplateStickerModel;
        C732290ShE c732290ShE2;
        TextTemplateStickerModel textTemplateStickerModel2;
        Intrinsics.checkNotNullParameter(baseSticker, "<this>");
        if (LJI(baseSticker) || (iLJJLI = baseSticker.LJJLI()) == 0) {
            return true;
        }
        if (iLJJLI != 2) {
            if (iLJJLI == 5 || iLJJLI == 11) {
                return true;
            }
            if (iLJJLI != 23 || !C724810SOm.LIZ()) {
                return false;
            }
            if (TextPanelAndAdvanceSupportNewTextTemplate.LIZ() || !((z = baseSticker instanceof C733600SjL))) {
                return true;
            }
            C733600SjL c733600SjL2 = (C733600SjL) baseSticker;
            if ((c733600SjL2 == null || (c732290ShE2 = c733600SjL2.L) == null || (textTemplateStickerModel2 = c732290ShE2.LIZIZ) == null || !C733590SjK.LIZJ(textTemplateStickerModel2)) && (!z || (c733600SjL = (C733600SjL) baseSticker) == null || (c732290ShE = c733600SjL.L) == null || (textTemplateStickerModel = c732290ShE.LIZIZ) == null || !textTemplateStickerModel.isUseNewTextTemplate())) {
                return true;
            }
            return false;
        }
        if (!(baseSticker instanceof TextStickerV2) || C724810SOm.LIZ() || !C734130SkC.LIZ((TextStickerV2) baseSticker)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType LIZJ(com.bytedance.ies.nle.editor_jni.NLETrack r6) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt.LIZJ(com.bytedance.ies.nle.editor_jni.NLETrack):com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType");
    }

    public static final TrackPanelSlotType LIZIZ(NLEModel nleModel, NLETrackSlot nLETrackSlot) {
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrack nLETrackLIZ = C714400RtT.LIZ(nleModel, nLETrackSlot.getUUID());
        if (nLETrackLIZ != null) {
            return LIZJ(nLETrackLIZ);
        }
        return null;
    }
}
