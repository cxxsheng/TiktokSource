package com.bytedance.mt.protector.impl;

import X.C1259090ilE;
import X.C1277540jEz;
import X.InterfaceC1259130ilI;
import com.GlobalProxyLancet;
import java.util.regex.Pattern;

/* loaded from: classes21.dex */
public class PatternProtectorUtils {
    public static Pattern compile(String str) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(PatternProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                }
                str = "90c1f79e-55f2-4922-bf16-7cc8291bba23_ce017984-8162-4459-bb96-4f53a723779f";
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str);
    }

    public static Pattern compile(String str, int i) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str, i);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(PatternProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                }
                str = "90c1f79e-55f2-4922-bf16-7cc8291bba23_ce017984-8162-4459-bb96-4f53a723779f";
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str, i);
    }

    public static boolean matches(String str, CharSequence charSequence) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return Pattern.matches(str, charSequence);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(PatternProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                    return false;
                }
                return false;
            }
        }
        return Pattern.matches(str, charSequence);
    }
}
