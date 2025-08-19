package com.bytedance.android.shopping.mall.homepage.card;

import X.C591640N2h;
import X.InterfaceC589760Mxv;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class BigFontAdapter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(276));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FontType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FontType[] $VALUES;
        public static final C591640N2h Companion;
        public static final FontType LARGE;
        public static final FontType LARGER;
        public static final FontType LARGEST;
        public static final FontType MEDIUM;
        public static final FontType MINI;
        public final float scale;
        public final int size;

        public static EnumEntries<FontType> getEntries() {
            return $ENTRIES;
        }

        public final float getScale() {
            return this.scale;
        }

        public final int getSize() {
            return this.size;
        }

        public static FontType[] values() {
            return (FontType[]) $VALUES.clone();
        }

        static {
            FontType fontType = new FontType("MINI", 0, 1, 0.9f);
            MINI = fontType;
            FontType fontType2 = new FontType("MEDIUM", 1, 0, 1.0f);
            MEDIUM = fontType2;
            FontType fontType3 = new FontType("LARGE", 2, 2, 1.15f);
            LARGE = fontType3;
            FontType fontType4 = new FontType("LARGER", 3, 3, 1.3f);
            LARGER = fontType4;
            FontType fontType5 = new FontType("LARGEST", 4, 4, 1.3f);
            LARGEST = fontType5;
            FontType[] fontTypeArr = {fontType, fontType2, fontType3, fontType4, fontType5};
            $VALUES = fontTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(fontTypeArr);
            Companion = new C591640N2h();
        }

        public static FontType valueOf(String str) {
            return (FontType) Enum.valueOf(FontType.class, str);
        }

        public FontType(String str, int i, int i2, float f) {
            this.size = i2;
            this.scale = f;
        }
    }

    public static FontType LIZ() {
        InterfaceC589760Mxv iHybridHostAppInfo;
        Float currentFontScale;
        for (FontType fontType : FontType.values()) {
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (iHybridHostAppInfo = iHybridHostServiceObtainECHostService.getIHybridHostAppInfo()) != null && (currentFontScale = iHybridHostAppInfo.getCurrentFontScale()) != null && fontType.getSize() == ((int) currentFontScale.floatValue())) {
                return fontType;
            }
        }
        return FontType.MEDIUM;
    }

    public static void LIZLLL(TextView text) {
        Intrinsics.checkNotNullParameter(text, "text");
        text.setTextSize(0, text.getTextSize() * LIZ().getScale());
        text.setMaxLines(1);
    }

    public static boolean LIZIZ(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) LIZ.getValue(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        if (pageName.length() <= 0 || !(!listSplit$default.isEmpty()) || !listSplit$default.contains(pageName)) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(Map config) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(config, "config");
        HybridAppInfoService.INSTANCE.getClass();
        if (!HybridAppInfoService.LJIIL()) {
            return false;
        }
        Object obj = config.get("big_font_enabled");
        if (!(obj instanceof Boolean) || (bool = (Boolean) obj) == null || !bool.booleanValue() || LIZ() == FontType.MEDIUM) {
            return false;
        }
        return true;
    }

    public static void LJ(View view, int i) {
        boolean z;
        boolean z2 = false;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        Intrinsics.checkNotNullParameter(view, "view");
        if (z) {
            view.getLayoutParams().width = (int) (view.getLayoutParams().width * LIZ().getScale());
        }
        if (z2) {
            view.getLayoutParams().height = (int) (view.getLayoutParams().height * LIZ().getScale());
        }
    }
}
