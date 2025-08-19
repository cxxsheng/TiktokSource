package com.bytedance.creativex.mediaimport.repository.internal.cursor;

import X.InterfaceC567600M7v;
import X.InterfaceC568000M9j;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import com.bytedance.creativex.mediaimport.repository.internal.main.MediaItemInternal;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes3.dex */
public class DefaultVideoCursorParser extends AbstractMediaCursorParser<InterfaceC568000M9j> {
    public final Lazy LJIL;

    @Override // com.bytedance.creativex.mediaimport.repository.internal.cursor.AbstractMediaCursorParser
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    public InterfaceC568000M9j LJI(long j, String path) {
        long jLongValue;
        int iIntValue;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(path, "path");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = path.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Integer numValueOf = null;
        if (StringsKt__StringsJVMKt.endsWith$default(lowerCase, ".ts", false, 2, null)) {
            return null;
        }
        long j2 = LIZLLL().getLong(((Number) this.LJIL.getValue()).intValue());
        if (j2 <= 0) {
            return null;
        }
        long j3 = LIZLLL().getLong(((Number) this.LJI.getValue()).intValue());
        int i = LIZLLL().getInt(((Number) this.LJIIIZ.getValue()).intValue());
        int i2 = LIZLLL().getInt(((Number) this.LJIIJ.getValue()).intValue());
        String string = LIZLLL().getString(((Number) this.LJIIL.getValue()).intValue());
        String string2 = LIZLLL().getString(((Number) this.LJIIIIZZ.getValue()).intValue());
        String string3 = LIZLLL().getString(((Number) this.LJIIZILJ.getValue()).intValue());
        String string4 = LIZLLL().getString(((Number) this.LJIILLIIL.getValue()).intValue());
        if (((Number) this.LJIJ.getValue()).intValue() >= 0) {
            numValueOf = Integer.valueOf(LIZLLL().getInt(((Number) this.LJIJ.getValue()).intValue()));
        }
        BuiltInMaterialType builtInMaterialType = BuiltInMaterialType.VIDEO;
        MediaType mediaType = MediaType.VIDEO;
        long jLJ = LJ();
        if (((Number) this.LJIILIIL.getValue()).intValue() >= 0 && (lValueOf = Long.valueOf(LIZLLL().getLong(((Number) this.LJIILIIL.getValue()).intValue()))) != null) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = 0;
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 0;
        }
        return new MediaItemInternal(builtInMaterialType, mediaType, jLJ, jLongValue, j3, path, i, i2, j, j2, string4, string3, string, iIntValue, string2, LJFF(path), LIZJ(j3, path), 196608);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultVideoCursorParser(boolean z, boolean z2, InterfaceC567600M7v<InterfaceC568000M9j> cursorParseFilter) {
        super(MediaType.VIDEO, z, z2, cursorParseFilter);
        Intrinsics.checkNotNullParameter(cursorParseFilter, "cursorParseFilter");
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 94));
    }
}
