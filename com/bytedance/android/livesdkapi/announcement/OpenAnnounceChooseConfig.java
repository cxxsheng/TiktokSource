package com.bytedance.android.livesdkapi.announcement;

import X.AnonymousClass1890;
import X.C1461160o19;
import X.C189C;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;

/* loaded from: classes39.dex */
public final class OpenAnnounceChooseConfig extends OpenAnnounceBaseConfig {
    public final C189C LJIJI;
    public final Long LJIJJ;
    public final Long LJIJJLI;
    public final Long LJIL;
    public final Map<String, String> LJJ;

    public OpenAnnounceChooseConfig() {
        throw null;
    }

    public final boolean LIZ() {
        String str;
        Integer numValueOf;
        try {
            Map<String, String> map = this.LJJ;
            if (map == null || (str = map.get("list_display_mode")) == null || (numValueOf = Integer.valueOf(Integer.parseInt(str))) == null) {
                return false;
            }
            if (numValueOf.intValue() != 1) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.ann3.OpenAnnounceChooseConfig", "isSelectMode", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public OpenAnnounceChooseConfig(Context context, int i, AnonymousClass1890 anonymousClass1890, C1461160o19 c1461160o19, Long l, Long l2, Long l3, Map map, int i2) {
        anonymousClass1890 = (i2 & 4) != 0 ? null : anonymousClass1890;
        c1461160o19 = (i2 & 8) != 0 ? null : c1461160o19;
        l2 = (i2 & 32) != 0 ? 0L : l2;
        l3 = (i2 & 64) != 0 ? 0L : l3;
        map = (i2 & 128) != 0 ? null : map;
        super(context, i, anonymousClass1890);
        this.LJIJI = c1461160o19;
        this.LJIJJ = l;
        this.LJIJJLI = l2;
        this.LJIL = l3;
        this.LJJ = map;
    }
}
