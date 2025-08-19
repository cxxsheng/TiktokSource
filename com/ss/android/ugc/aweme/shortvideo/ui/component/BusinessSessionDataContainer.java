package com.ss.android.ugc.aweme.shortvideo.ui.component;

import X.C0RA8;
import X.C695360R9f;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioUtils;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS429S0000000_16;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class BusinessSessionDataContainer {
    public final ShortVideoContext LIZ;
    public final HashMap<C0RA8<AwemeCaptureSessionKey>, C695360R9f> LIZIZ;
    public final HashMap<MaskDataKey, C695360R9f> LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MaskDataKey {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MaskDataKey[] $VALUES;
        public static final MaskDataKey MASK__16_9__NO_CORNER__ADAPT_SCREEN;
        public static final MaskDataKey MASK__1_1__CORNER__FIT_SCREEN;
        public static final MaskDataKey MASK__4_3__ADAPT_SCREEN;
        public static final MaskDataKey MASK__4_3__CORNER__FIT_SCREEN;
        public static final MaskDataKey MASK__4_3__NO_CORNER__ADAPT_SCREEN;
        public static final MaskDataKey MASK__4_3__NO_CORNER__FIT_SCREEN;

        public static EnumEntries<MaskDataKey> getEntries() {
            return $ENTRIES;
        }

        public static MaskDataKey[] values() {
            return (MaskDataKey[]) $VALUES.clone();
        }

        static {
            MaskDataKey maskDataKey = new MaskDataKey("MASK__16_9__NO_CORNER__ADAPT_SCREEN", 0, Ratio.RATIO_9_TO_16, false, false, 6, null);
            MASK__16_9__NO_CORNER__ADAPT_SCREEN = maskDataKey;
            Ratio ratio = Ratio.RATIO_3_TO_4;
            MaskDataKey maskDataKey2 = new MaskDataKey("MASK__4_3__NO_CORNER__ADAPT_SCREEN", 1, ratio, false, false, 6, null);
            MASK__4_3__NO_CORNER__ADAPT_SCREEN = maskDataKey2;
            MaskDataKey maskDataKey3 = new MaskDataKey("MASK__4_3__ADAPT_SCREEN", 2, ratio, true, false, 4, null);
            MASK__4_3__ADAPT_SCREEN = maskDataKey3;
            MaskDataKey maskDataKey4 = new MaskDataKey("MASK__4_3__CORNER__FIT_SCREEN", 3);
            MASK__4_3__CORNER__FIT_SCREEN = maskDataKey4;
            MaskDataKey maskDataKey5 = new MaskDataKey("MASK__1_1__CORNER__FIT_SCREEN", 4);
            MASK__1_1__CORNER__FIT_SCREEN = maskDataKey5;
            MaskDataKey maskDataKey6 = new MaskDataKey("MASK__4_3__NO_CORNER__FIT_SCREEN", 5);
            MASK__4_3__NO_CORNER__FIT_SCREEN = maskDataKey6;
            MaskDataKey[] maskDataKeyArr = {maskDataKey, maskDataKey2, maskDataKey3, maskDataKey4, maskDataKey5, maskDataKey6};
            $VALUES = maskDataKeyArr;
            $ENTRIES = EnumEntriesKt.enumEntries(maskDataKeyArr);
        }

        public static MaskDataKey valueOf(String str) {
            return (MaskDataKey) Enum.valueOf(MaskDataKey.class, str);
        }

        public MaskDataKey(String str, int i) {
        }

        public MaskDataKey(String str, int i, Ratio ratio, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public final C695360R9f LIZJ() {
        C695360R9f c695360R9f = RecordRatioUtils.LIZLLL(null, this.LIZ, AFLambdaS429S0000000_16.get$arr$(6)).LIZIZ;
        return new C695360R9f(c695360R9f.LIZ, c695360R9f.LIZIZ, c695360R9f.LIZJ);
    }

    public BusinessSessionDataContainer(ShortVideoContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new HashMap<>();
        this.LIZJ = new HashMap<>();
    }

    @Deprecated(message = "废弃")
    public final C695360R9f LIZ(C0RA8<AwemeCaptureSessionKey> c0ra8) {
        if (c0ra8 == null) {
            return LIZJ();
        }
        HashMap<C0RA8<AwemeCaptureSessionKey>, C695360R9f> map = this.LIZIZ;
        C695360R9f c695360R9fLIZJ = map.get(c0ra8);
        if (c695360R9fLIZJ == null) {
            c695360R9fLIZJ = LIZJ();
            map.put(c0ra8, c695360R9fLIZJ);
        }
        return c695360R9fLIZJ;
    }

    public final C695360R9f LIZIZ(MaskDataKey maskDataKey) {
        if (maskDataKey == null) {
            return LIZJ();
        }
        HashMap<MaskDataKey, C695360R9f> map = this.LIZJ;
        C695360R9f c695360R9fLIZJ = map.get(maskDataKey);
        if (c695360R9fLIZJ == null) {
            c695360R9fLIZJ = LIZJ();
            map.put(maskDataKey, c695360R9fLIZJ);
        }
        return c695360R9fLIZJ;
    }
}
