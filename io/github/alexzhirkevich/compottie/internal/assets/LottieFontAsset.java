package io.github.alexzhirkevich.compottie.internal.assets;

import X.C0ETV;
import X.C0FC8;
import X.C387540F1h;
import Y.AObjectS490S0100000_8;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.annotation.Annotation;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LottieFontAsset {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIJ = {null, null, null, null, null, null, new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(C0FC8.class), new Annotation[0])};
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final FontOrigin LJ;
    public final float LJFF;
    public final C387540F1h LJI;
    public final int LJII;
    public C0FC8 LJIIIIZZ;
    public final Lazy LJIIIZ;

    public static final class Companion {
        public final KSerializer<LottieFontAsset> serializer() {
            return C0ETV.LIZ;
        }
    }

    public LottieFontAsset(String family, String name, String style, String str, FontOrigin fontOrigin, float f) {
        C387540F1h c387540F1h;
        Intrinsics.checkNotNullParameter(family, "family");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(style, "style");
        this.LIZ = family;
        this.LIZIZ = name;
        this.LIZJ = style;
        this.LIZLLL = str;
        this.LJ = fontOrigin;
        this.LJFF = f;
        String lowerCase = style.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) MiPushMessage.KEY_EXTRA, false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "light", false, 2, (Object) null)) {
            c387540F1h = C387540F1h.f;
        } else if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "light", false, 2, (Object) null)) {
            c387540F1h = C387540F1h.g;
        } else if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) MiPushMessage.KEY_EXTRA, false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "bold", false, 2, (Object) null)) {
            c387540F1h = C387540F1h.l;
        } else if (StringsKt__StringsKt.contains$default((CharSequence) style, (CharSequence) "semi", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "bold", false, 2, (Object) null)) {
            c387540F1h = C387540F1h.j;
        } else if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "bold", false, 2, (Object) null)) {
            c387540F1h = C387540F1h.k;
        } else if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "black", false, 2, (Object) null)) {
            c387540F1h = C387540F1h.f1533m;
        } else {
            c387540F1h = C387540F1h.h;
        }
        this.LJI = c387540F1h;
        this.LJII = StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "italic", false, 2, (Object) null) ? 1 : 0;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 1));
    }

    public LottieFontAsset(int i, String str, String str2, String str3, String str4, FontOrigin fontOrigin, float f, C0FC8 c0fc8) {
        C387540F1h c387540F1h;
        if (39 != (i & 39)) {
            PluginExceptionsKt.throwMissingFieldException(i, 39, C0ETV.LIZIZ);
        }
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str4;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = fontOrigin;
        }
        this.LJFF = f;
        String lowerCase = str3.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) MiPushMessage.KEY_EXTRA, false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "light", false, 2, (Object) null)) {
            c387540F1h = C387540F1h.f;
        } else if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "light", false, 2, (Object) null)) {
            c387540F1h = C387540F1h.g;
        } else if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) MiPushMessage.KEY_EXTRA, false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "bold", false, 2, (Object) null)) {
            c387540F1h = C387540F1h.l;
        } else if (StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) "semi", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "bold", false, 2, (Object) null)) {
            c387540F1h = C387540F1h.j;
        } else if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "bold", false, 2, (Object) null)) {
            c387540F1h = C387540F1h.k;
        } else if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "black", false, 2, (Object) null)) {
            c387540F1h = C387540F1h.f1533m;
        } else {
            c387540F1h = C387540F1h.h;
        }
        this.LJI = c387540F1h;
        this.LJII = StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "italic", false, 2, (Object) null) ? 1 : 0;
        if ((i & 64) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = c0fc8;
        }
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 0));
    }
}
