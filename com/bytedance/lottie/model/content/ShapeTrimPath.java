package com.bytedance.lottie.model.content;

import X.AbstractC2366631Hdq;
import X.C2366271HdG;
import X.C2366781He5;
import X.InterfaceC2366131Hd2;
import X.InterfaceC2366391HdS;
import com.bytedance.lottie.LottieDrawable;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes49.dex */
public final class ShapeTrimPath implements InterfaceC2366131Hd2 {
    public final Type LIZ;
    public final C2366781He5 LIZIZ;
    public final C2366781He5 LIZJ;
    public final C2366781He5 LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Trim Path: {start: ");
        sb.append(this.LIZIZ);
        sb.append(", end: ");
        sb.append(this.LIZJ);
        sb.append(", offset: ");
        sb.append(this.LIZLLL);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    /* loaded from: classes36.dex */
    public enum Type {
        Simultaneously,
        Individually;

        public static Type forId(int i) {
            if (i != 1) {
                if (i == 2) {
                    return Individually;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unknown trim path type ");
                sb.append(i);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            return Simultaneously;
        }
    }

    @Override // X.InterfaceC2366131Hd2
    public final InterfaceC2366391HdS LIZ(LottieDrawable lottieDrawable, AbstractC2366631Hdq abstractC2366631Hdq) {
        return new C2366271HdG(abstractC2366631Hdq, this);
    }

    public ShapeTrimPath(String str, Type type, C2366781He5 c2366781He5, C2366781He5 c2366781He52, C2366781He5 c2366781He53) {
        this.LIZ = type;
        this.LIZIZ = c2366781He5;
        this.LIZJ = c2366781He52;
        this.LIZLLL = c2366781He53;
    }
}
