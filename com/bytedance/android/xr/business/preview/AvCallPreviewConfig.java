package com.bytedance.android.xr.business.preview;

import X.C1822360xPj;
import com.bytedance.android.xr.business.preview.AvCallPreviewConfig;
import com.bytedance.android.xr.impl.settings.XrConfigFetchImpl;
import com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public final class AvCallPreviewConfig {
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static final AvCallPreviewConfig LIZ = new AvCallPreviewConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((AvCallPreviewConfig$balancedScreenAsDefault$2) new Function0<Boolean>() { // from class: com.bytedance.android.xr.business.preview.AvCallPreviewConfig$balancedScreenAsDefault$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z;
            IXrConfigFetchApi iXrConfigFetchApiLJJJJI = XrConfigFetchImpl.LJJJJI();
            if (iXrConfigFetchApiLJJJJI != null && iXrConfigFetchApiLJJJJI.LJJIZ() == AvCallPreviewConfig.VoipPreviewStyle.AVERAGE_STYLE.getValue()) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final float LJ = 0.37f;
    public static final int LJFF = 5000;
    public static final float LJI = C1822360xPj.LJII(20);
    public static final int LJII = OpenOptimizeTakePhotoMaxW.OPTION_W;
    public static final int LJIIIIZZ = OpenOptimizeTakePhotoMaxH.OPTION_H;
    public static final int LJIIIZ = 360;
    public static final int LJIIJ = 640;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class VoipPreviewStyle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ VoipPreviewStyle[] $VALUES;
        public static final VoipPreviewStyle AVERAGE_STYLE;
        public static final VoipPreviewStyle TRODITIONAL_STYLE;
        public int value;

        public static EnumEntries<VoipPreviewStyle> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static VoipPreviewStyle[] values() {
            return (VoipPreviewStyle[]) $VALUES.clone();
        }

        static {
            VoipPreviewStyle voipPreviewStyle = new VoipPreviewStyle("TRODITIONAL_STYLE", 0, 0);
            TRODITIONAL_STYLE = voipPreviewStyle;
            VoipPreviewStyle voipPreviewStyle2 = new VoipPreviewStyle("AVERAGE_STYLE", 1, 1);
            AVERAGE_STYLE = voipPreviewStyle2;
            VoipPreviewStyle[] voipPreviewStyleArr = {voipPreviewStyle, voipPreviewStyle2};
            $VALUES = voipPreviewStyleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(voipPreviewStyleArr);
        }

        public final void setValue(int i) {
            this.value = i;
        }

        public static VoipPreviewStyle valueOf(String str) {
            return (VoipPreviewStyle) Enum.valueOf(VoipPreviewStyle.class, str);
        }

        public VoipPreviewStyle(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AvPreviewRegion {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AvPreviewRegion[] $VALUES;
        public static final AvPreviewRegion REGION_FOUR;
        public static final AvPreviewRegion REGION_INIT;
        public static final AvPreviewRegion REGION_ONE;
        public static final AvPreviewRegion REGION_THREE;
        public static final AvPreviewRegion REGION_TWO;

        public static EnumEntries<AvPreviewRegion> getEntries() {
            return $ENTRIES;
        }

        public static AvPreviewRegion[] values() {
            return (AvPreviewRegion[]) $VALUES.clone();
        }

        static {
            AvPreviewRegion avPreviewRegion = new AvPreviewRegion("REGION_ONE", 0);
            REGION_ONE = avPreviewRegion;
            AvPreviewRegion avPreviewRegion2 = new AvPreviewRegion("REGION_TWO", 1);
            REGION_TWO = avPreviewRegion2;
            AvPreviewRegion avPreviewRegion3 = new AvPreviewRegion("REGION_THREE", 2);
            REGION_THREE = avPreviewRegion3;
            AvPreviewRegion avPreviewRegion4 = new AvPreviewRegion("REGION_FOUR", 3);
            REGION_FOUR = avPreviewRegion4;
            AvPreviewRegion avPreviewRegion5 = new AvPreviewRegion("REGION_INIT", 4);
            REGION_INIT = avPreviewRegion5;
            AvPreviewRegion[] avPreviewRegionArr = {avPreviewRegion, avPreviewRegion2, avPreviewRegion3, avPreviewRegion4, avPreviewRegion5};
            $VALUES = avPreviewRegionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(avPreviewRegionArr);
        }

        public static AvPreviewRegion valueOf(String str) {
            return (AvPreviewRegion) Enum.valueOf(AvPreviewRegion.class, str);
        }

        public AvPreviewRegion(String str, int i) {
        }
    }

    public static boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }
}
