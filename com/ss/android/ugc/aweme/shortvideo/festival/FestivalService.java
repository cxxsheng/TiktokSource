package com.ss.android.ugc.aweme.shortvideo.festival;

import X.C2313111FZi;
import X.C2313121FZj;
import com.ss.android.ugc.aweme.port.in.IFestivalService;

/* loaded from: classes47.dex */
public class FestivalService implements IFestivalService {
    public static FestivalService LIZ() {
        return new FestivalService();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IFestivalService
    public final boolean getInFestivalValue() {
        return ((Boolean) C2313111FZi.LIZ.LIZIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IFestivalService
    public final String getWaterPicDir() {
        if (C2313121FZj.c == null) {
            synchronized (C2313121FZj.class) {
                if (C2313121FZj.c == null) {
                    C2313121FZj.c = new C2313121FZj();
                }
            }
        }
        C2313121FZj c2313121FZj = C2313121FZj.c;
        c2313121FZj.getClass();
        if (((Boolean) C2313111FZi.LIZ.LIZIZ.getValue()).booleanValue()) {
            return c2313121FZj.a;
        }
        return "";
    }
}
