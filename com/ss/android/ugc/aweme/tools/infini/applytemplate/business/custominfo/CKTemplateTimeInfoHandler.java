package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import X.C534330Kqi;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CKTemplateTimeInfoHandler extends BasePhotoStringValueInfoHandler {
    public final CKTemplateBaseCustomInfoProvider LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;

    @Override // X.InterfaceC534590Kr8
    public final String getType() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.BaseStringValueInfoHandler
    public final List<C534330Kqi> LIZJ() {
        return (List) this.LIZJ.getValue();
    }

    public CKTemplateTimeInfoHandler(CKTemplateBaseCustomInfoProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
        this.LIZIZ = "time";
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 347));
    }

    public static String LJI(int i) {
        String strRelease;
        if (i >= 0 && i < 100) {
            Character[] chArr = {(char) 38646, (char) 19968, (char) 20108, (char) 19977, (char) 22235, (char) 20116, (char) 20845, (char) 19971, (char) 20843, (char) 20061};
            int i2 = i / 10;
            int i3 = i % 10;
            if (i2 == 0) {
                if (i3 == 0) {
                    return "零";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append((char) 38646);
                sb.append(chArr[i3].charValue());
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = new StringBuilder();
            if (i2 == 1) {
                strRelease = "十";
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(chArr[i2].charValue());
                sb3.append((char) 21313);
                strRelease = StringBuilderCache.release(sb3);
            }
            sb2.append(strRelease);
            if (i3 != 0) {
                sb2.append(chArr[i3].charValue());
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        "Number must be between 0 and 99".toString();
        throw new IllegalArgumentException("Number must be between 0 and 99");
    }
}
