package com.bytedance.android.livesdkapi.announcement;

import X.AnonymousClass1890;
import X.C189C;
import android.content.Context;
import java.util.Map;

/* loaded from: classes39.dex */
public final class OpenAnnounceSettingConfig extends OpenAnnounceBaseConfig {
    public final C189C LJIJI;
    public final Long LJIJJ;
    public final boolean LJIJJLI;
    public final boolean LJIL;
    public final Map<String, String> LJJ;

    public OpenAnnounceSettingConfig() {
        throw null;
    }

    public final boolean LIZ() {
        String str;
        Map<String, String> map = this.LJJ;
        if (map != null && (str = map.get("return_after_create_succeed")) != null) {
            return Boolean.parseBoolean(str);
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public OpenAnnounceSettingConfig(Context context, int i, AnonymousClass1890 anonymousClass1890, C189C c189c, Long l, boolean z, boolean z2, Map map, int i2) {
        anonymousClass1890 = (i2 & 4) != 0 ? null : anonymousClass1890;
        c189c = (i2 & 8) != 0 ? null : c189c;
        z = (i2 & 32) != 0 ? false : z;
        z2 = (i2 & 64) != 0 ? false : z2;
        map = (i2 & 128) != 0 ? null : map;
        super(context, i, anonymousClass1890);
        this.LJIJI = c189c;
        this.LJIJJ = l;
        this.LJIJJLI = z;
        this.LJIL = z2;
        this.LJJ = map;
    }
}
