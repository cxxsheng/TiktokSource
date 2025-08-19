package com.ss.android.ugc.aweme.sticker.preset.presetOpti;

import X.C707040Rhb;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.services.composer.camera.EffectCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.slideslip.config.SlideSlipBottomStickerExperiment;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.Effect;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@SettingsKey("sticker_optimize_fetch_error")
/* loaded from: classes9.dex */
public final class StickerPresetOptimizeExperiment {

    @Group(isDefault = true, value = "default")
    public static final C707040Rhb LIZ = new C707040Rhb(true, "single_song,draft_again,direct_shoot,prop_reuse,prop_page");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(677));

    @JvmStatic
    public static final boolean LIZ(ShortVideoContext shortVideoContext, boolean z) {
        Effect effect;
        EffectCompat effectCompat;
        CameraComposer camera;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        boolean zLIZ = ((C707040Rhb) LIZIZ.getValue()).LIZ();
        if (!SlideSlipBottomStickerExperiment.LIZIZ().LIZ()) {
            Creation creation = shortVideoContext.U6;
            if (creation != null && (camera = creation.getCamera()) != null) {
                effect = camera.getEffect();
            } else {
                effect = null;
            }
            if (!(effect instanceof EffectCompat) || (effectCompat = (EffectCompat) effect) == null || !Intrinsics.areEqual(effectCompat.getAutoOpenSlideSlipPanel(), Boolean.TRUE)) {
                if (!zLIZ || !z) {
                    return zLIZ;
                }
                String shootWay = shortVideoContext.getEditReportModel().getShootWay();
                if (shootWay != null) {
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = shootWay.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    StringBuilder sb = new StringBuilder();
                    int length = lowerCase.length();
                    for (int i = 0; i < length; i++) {
                        sb.append(lowerCase.charAt(i));
                    }
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    String strLIZIZ = ((C707040Rhb) LIZIZ.getValue()).LIZIZ();
                    if (strLIZIZ != null) {
                        Locale ROOT2 = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                        String lowerCase2 = strLIZIZ.toLowerCase(ROOT2);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        return StringsKt__StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) string, false, 2, (Object) null);
                    }
                }
                return false;
            }
        }
        return false;
    }
}
