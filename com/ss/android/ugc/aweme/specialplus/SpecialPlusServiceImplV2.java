package com.ss.android.ugc.aweme.specialplus;

import X.C01I2;
import X.C2268221DjV;
import X.C951090akS;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS31S0001000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes47.dex */
public final class SpecialPlusServiceImplV2 implements ISpecialPlusServiceV2 {
    public final C951090akS LIZ = new C951090akS();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SpecialPlusServiceImplV2$config$2) new Function0<SpecialPlusConfigV2>() { // from class: com.ss.android.ugc.aweme.specialplus.SpecialPlusServiceImplV2$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ SpecialPlusConfigV2 invoke() {
            return C01I2.LIZ();
        }
    });
    public String LIZJ = "";

    public final SpecialPlusConfigV2 LIZ() {
        return (SpecialPlusConfigV2) this.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public final void clearIncreaseNtClickCount() {
        SpecialPlusResourceStrategy.LIZ().storeInt("show_not_click_count", 0);
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public final boolean forbidActivityJudge() {
        SpecialPlusConfigV2 specialPlusConfigV2LIZ = LIZ();
        if (specialPlusConfigV2LIZ != null) {
            return specialPlusConfigV2LIZ.getForbidActivity();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public final boolean forbidRandomSticker() {
        SpecialPlusConfigV2 specialPlusConfigV2LIZ = LIZ();
        if (specialPlusConfigV2LIZ != null) {
            return specialPlusConfigV2LIZ.getForbidRandomSticker();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public final long getColdStartShowTimeV2() {
        SpecialPlusConfigV2 specialPlusConfigV2LIZ = LIZ();
        if (specialPlusConfigV2LIZ != null) {
            return specialPlusConfigV2LIZ.getColdStartDelayShow();
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public final long getStaticImageDuration() {
        SpecialPlusConfigV2 specialPlusConfigV2LIZ = LIZ();
        if (specialPlusConfigV2LIZ != null) {
            return specialPlusConfigV2LIZ.getStaticImgDuration();
        }
        return 5000L;
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public final String getStaticStickerId() {
        SpecialPlusConfigV2 specialPlusConfigV2LIZ = LIZ();
        if (specialPlusConfigV2LIZ != null) {
            return specialPlusConfigV2LIZ.getStaticStickerId();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public final boolean supportShowByNotClick() {
        Lazy lazy = SpecialPlusResourceStrategy.LIZ;
        SpecialPlusConfigV2 specialPlusConfigV2LIZ = LIZ();
        Intrinsics.checkNotNull(specialPlusConfigV2LIZ);
        return SpecialPlusResourceStrategy.LIZLLL(specialPlusConfigV2LIZ);
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public final String getShowRecommendStickerScheme() {
        if (this.LIZJ.length() > 0) {
            SpecialPlusConfigV2 specialPlusConfigV2LIZ = LIZ();
            Intrinsics.checkNotNull(specialPlusConfigV2LIZ);
            return LIZIZ(specialPlusConfigV2LIZ, this.LIZJ);
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public final String getStaticStickerSchemaUrl() {
        String staticStickerId = null;
        if (LIZ() == null) {
            return null;
        }
        SpecialPlusConfigV2 specialPlusConfigV2LIZ = LIZ();
        if (specialPlusConfigV2LIZ != null) {
            staticStickerId = specialPlusConfigV2LIZ.getStaticStickerId();
        }
        SpecialPlusConfigV2 specialPlusConfigV2LIZ2 = LIZ();
        Intrinsics.checkNotNull(specialPlusConfigV2LIZ2);
        return LIZIZ(specialPlusConfigV2LIZ2, staticStickerId);
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public final int enableSpecialPlusV2() {
        if (LIZ() == null) {
            return -999;
        }
        if (Intrinsics.areEqual(C2268221DjV.LIZ().LJLIL().LIZ(), Boolean.FALSE)) {
            return -3;
        }
        SpecialPlusConfigV2 specialPlusConfigV2LIZ = LIZ();
        Intrinsics.checkNotNull(specialPlusConfigV2LIZ);
        if (!specialPlusConfigV2LIZ.getEnable()) {
            return -900;
        }
        SpecialPlusConfigV2 specialPlusConfigV2LIZ2 = LIZ();
        Intrinsics.checkNotNull(specialPlusConfigV2LIZ2);
        if (specialPlusConfigV2LIZ2.getShowCountEveryday() < 1) {
            return -4;
        }
        SpecialPlusConfigV2 specialPlusConfigV2LIZ3 = LIZ();
        Intrinsics.checkNotNull(specialPlusConfigV2LIZ3);
        if (!specialPlusConfigV2LIZ3.getForbidRandomSticker()) {
            SpecialPlusConfigV2 specialPlusConfigV2LIZ4 = LIZ();
            Intrinsics.checkNotNull(specialPlusConfigV2LIZ4);
            String[] stickerIds = specialPlusConfigV2LIZ4.getStickerIds();
            if (stickerIds != null && stickerIds.length != 0) {
                SpecialPlusConfigV2 specialPlusConfigV2LIZ5 = LIZ();
                Intrinsics.checkNotNull(specialPlusConfigV2LIZ5);
                String staticStickerId = specialPlusConfigV2LIZ5.getStaticStickerId();
                if (staticStickerId == null || staticStickerId.length() == 0) {
                    return -5;
                }
            } else {
                return -5;
            }
        }
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public final String getRandomStickerSchemaUrl() {
        if (LIZ() == null) {
            return null;
        }
        SpecialPlusConfigV2 specialPlusConfigV2LIZ = LIZ();
        Intrinsics.checkNotNull(specialPlusConfigV2LIZ);
        String[] stickerIds = specialPlusConfigV2LIZ.getStickerIds();
        if (stickerIds == null || stickerIds.length == 0) {
            return null;
        }
        SpecialPlusConfigV2 specialPlusConfigV2LIZ2 = LIZ();
        Intrinsics.checkNotNull(specialPlusConfigV2LIZ2);
        String[] stickerIds2 = specialPlusConfigV2LIZ2.getStickerIds();
        Intrinsics.checkNotNull(stickerIds2);
        SpecialPlusConfigV2 specialPlusConfigV2LIZ3 = LIZ();
        Intrinsics.checkNotNull(specialPlusConfigV2LIZ3);
        String[] stickerIds3 = specialPlusConfigV2LIZ3.getStickerIds();
        Intrinsics.checkNotNull(stickerIds3);
        String str = stickerIds2[RangesKt___RangesKt.random(ArraysKt___ArraysKt.getIndices(stickerIds3), Random.Default)];
        SpecialPlusConfigV2 specialPlusConfigV2LIZ4 = LIZ();
        Intrinsics.checkNotNull(specialPlusConfigV2LIZ4);
        return LIZIZ(specialPlusConfigV2LIZ4, str);
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public final Pair<String, String> recommendStickerImgPath() {
        for (Object obj : SpecialPlusResourceStrategy.LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(SpecialPlusResProviderV2.LIZ);
            sb.append(File.separator);
            sb.append("special_plus_v2_static_%s.png");
            String str = String.format(StringBuilderCache.release(sb), Arrays.copyOf(new Object[]{obj}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            if (FileUtils.LIZJ(str)) {
                return TuplesKt.to(str, obj);
            }
        }
        return TuplesKt.to("", "");
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012a  */
    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isNeedShowSpecialPlusDirectV2() {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specialplus.SpecialPlusServiceImplV2.isNeedShowSpecialPlusDirectV2():boolean");
    }

    public static void LIZJ(int i) {
        CreativeMonitorExperiment.LJII("plus_animation_show_error", new ALambdaS31S0001000_16(i, 18));
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public final void setShowRecommendStickerId(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (id.length() == 0) {
            return;
        }
        this.LIZJ = id;
        Lazy lazy = SpecialPlusResourceStrategy.LIZ;
        if (id.length() != 0) {
            String string = SpecialPlusResourceStrategy.LIZ().getString("show_stickers_id", "");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string);
            sb.append(',');
            sb.append(id);
            sb.append(':');
            sb.append(System.currentTimeMillis());
            SpecialPlusResourceStrategy.LIZ().storeString("show_stickers_id", StringBuilderCache.release(sb));
        }
        SpecialPlusResourceStrategy.LIZ().storeInt("show_not_click_count", SpecialPlusResourceStrategy.LIZ().getInt("show_not_click_count", 0) + 1);
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public final void setSpecialPlusShownV2(long j) {
        int version;
        C951090akS c951090akS = this.LIZ;
        SpecialPlusConfigV2 specialPlusConfigV2LIZ = LIZ();
        if (specialPlusConfigV2LIZ != null) {
            version = specialPlusConfigV2LIZ.getVersion();
        } else {
            version = 0;
        }
        c951090akS.LIZIZ = true;
        c951090akS.LIZ.storeInt("special_plus_shown_config_version", version);
        if (C951090akS.LIZ(j, c951090akS.LIZ.getLong("last_shown_timestamp", 0L))) {
            Keva keva = c951090akS.LIZ;
            keva.storeInt("same_day_shown_count", keva.getInt("same_day_shown_count", 0) + 1);
        } else {
            c951090akS.LIZ.storeInt("same_day_shown_count", 1);
        }
        Keva keva2 = c951090akS.LIZ;
        keva2.storeInt("same_version_shown_count", keva2.getInt("same_version_shown_count", 0) + 1);
        c951090akS.LIZ.storeLong("last_shown_timestamp", j);
    }

    public static String LIZIZ(SpecialPlusConfigV2 specialPlusConfigV2, String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str2 = "";
        if (z) {
            String schema = specialPlusConfigV2.getSchema();
            if (schema == null) {
                return "";
            }
            return schema;
        }
        String schema2 = specialPlusConfigV2.getSchema();
        if (schema2 != null) {
            str2 = schema2;
        }
        StringBuilder sb = new StringBuilder(str2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("&sticker_id=");
        sb2.append(str);
        sb.append(StringBuilderCache.release(sb2));
        sb.append("&from_special_plus_v2=1&shoot_way=animation_shoot");
        String string = sb.toString();
        Intrinsics.checkNotNull(string);
        return string;
    }
}
