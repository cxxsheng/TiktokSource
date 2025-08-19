package com.ss.android.ugc.gamora.editor.text.toolbar;

import X.C1023170cci;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes24.dex */
public final class BgChangeUtil {
    public final String LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(763));
    public final String LIZJ;
    public int LIZLLL;
    public final List<Pair<String, String>> LJ;
    public final List<C1023170cci> LJFF;
    public List<C1023170cci> LJI;
    public List<C1023170cci> LJII;

    public final Keva LJ() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public final C1023170cci LIZLLL() {
        if (this.LIZLLL >= this.LJII.size()) {
            this.LIZLLL = 0;
        }
        return this.LJII.get(RangesKt___RangesKt.coerceAtMost(this.LIZLLL, r2.size() - 1));
    }

    public final int LIZJ(String str) {
        Iterator<T> it = this.LJFF.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            if (Intrinsics.areEqual(str, ((C1023170cci) it.next()).LIZ)) {
                return i;
            }
            i = i2;
        }
        return 0;
    }

    public final void LJI(C1023170cci bgData) {
        Intrinsics.checkNotNullParameter(bgData, "bgData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("origin_text_bgcolor_header_for_user_");
        String str = this.LIZJ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        sb.append(str);
        LJ().storeString(StringBuilderCache.release(sb), bgData.LIZ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("origin_text_bg_image_header_for_user_");
        String str3 = this.LIZJ;
        if (str3 != null) {
            str2 = str3;
        }
        sb2.append(str2);
        LJ().storeString(StringBuilderCache.release(sb2), bgData.LIZJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(boolean r10) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.text.toolbar.BgChangeUtil.LJFF(boolean):void");
    }

    public final int LIZIZ(String str, String str2) {
        String str3;
        int i = 0;
        if ((str == null || str.length() == 0) && ((str2 == null || str2.length() == 0) && ((str3 = this.LIZ) == null || str3.length() == 0))) {
            return this.LIZLLL;
        }
        int i2 = -1;
        for (C1023170cci c1023170cci : this.LJII) {
            int i3 = i + 1;
            if (Intrinsics.areEqual(str, c1023170cci.LIZ) && Intrinsics.areEqual(str2, c1023170cci.LIZJ)) {
                return i;
            }
            if (Intrinsics.areEqual(this.LIZ, c1023170cci.LIZ)) {
                i2 = i;
            }
            i = i3;
        }
        if (i2 != -1) {
            return i2;
        }
        return this.LIZLLL;
    }

    public final C1023170cci LIZ(String str, String str2) {
        if ((str == null || str.length() == 0) && (str2 == null || str2.length() == 0)) {
            return LIZLLL();
        }
        for (C1023170cci c1023170cci : this.LJII) {
            if (Intrinsics.areEqual(str, c1023170cci.LIZ) && Intrinsics.areEqual(str2, c1023170cci.LIZJ)) {
                if ((str == null || str.length() == 0) && str2 != null && str2.length() != 0 && !BgImageHelper.LIZ(BgImageHelper.LJII(str2))) {
                    if (!Intrinsics.areEqual(LIZLLL(), c1023170cci)) {
                        return LIZLLL();
                    }
                    return new C1023170cci("#000000", "#FFFFFF", "", true);
                }
                return c1023170cci;
            }
        }
        if (str2 != null && str2.length() != 0) {
            return new C1023170cci("#000000", "#FFFFFF", "", true);
        }
        return LIZLLL();
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x02b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BgChangeUtil(java.lang.String r25, com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel r26) {
        /*
            Method dump skipped, instructions count: 729
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.text.toolbar.BgChangeUtil.<init>(java.lang.String, com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel):void");
    }
}
