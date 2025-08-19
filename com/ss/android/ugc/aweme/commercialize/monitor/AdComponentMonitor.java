package com.ss.android.ugc.aweme.commercialize.monitor;

import X.C1570200qr1;
import X.C1571090qsS;
import X.C194Q;
import X.C194R;
import X.C960170az6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.ab.ComponentMonitorSettings;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes40.dex */
public final class AdComponentMonitor {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final C1571090qsS LIZLLL = new C1571090qsS();
    public final C194R LJ = new C194R(this);
    public final C194Q LJFF = new C194Q(this);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ErrorFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ErrorFrom[] $VALUES;
        public static final ErrorFrom LOAD;
        public static final ErrorFrom SHOW;
        public static final ErrorFrom UNKNOWN;

        public static EnumEntries<ErrorFrom> getEntries() {
            return $ENTRIES;
        }

        public static ErrorFrom[] values() {
            return (ErrorFrom[]) $VALUES.clone();
        }

        static {
            ErrorFrom errorFrom = new ErrorFrom("LOAD", 0);
            LOAD = errorFrom;
            ErrorFrom errorFrom2 = new ErrorFrom("SHOW", 1);
            SHOW = errorFrom2;
            ErrorFrom errorFrom3 = new ErrorFrom("UNKNOWN", 2);
            UNKNOWN = errorFrom3;
            ErrorFrom[] errorFromArr = {errorFrom, errorFrom2, errorFrom3};
            $VALUES = errorFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(errorFromArr);
        }

        public static ErrorFrom valueOf(String str) {
            return (ErrorFrom) Enum.valueOf(ErrorFrom.class, str);
        }

        public ErrorFrom(String str, int i) {
        }
    }

    public AdComponentMonitor() {
        Lazy lazy = ComponentMonitorSettings.LIZIZ;
        this.LIZ = 1 == ((C960170az6) lazy.getValue()).LIZJ();
        this.LIZIZ = ((C960170az6) lazy.getValue()).LIZIZ();
        this.LIZJ = ((C960170az6) lazy.getValue()).LIZ();
    }

    public final void LIZIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        C194R c194r = this.LJ;
        c194r.getClass();
        c194r.LIZIZ = System.currentTimeMillis();
        c194r.LIZLLL++;
        C194Q c194q = c194r.LJIIIZ.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryLoad ");
        sb.append(c194r.LIZJ());
        sb.append(" url:");
        sb.append(url);
        c194q.LIZJ(StringBuilderCache.release(sb));
        C1571090qsS c1571090qsS = this.LIZLLL;
        int i = this.LJ.LIZLLL;
        c1571090qsS.getClass();
        C1570200qr1 c1570200qr1LIZ = c1571090qsS.LIZ(0, "preload_start", null, null, null);
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(i), "count");
        c1570200qr1LIZ.LJIILIIL.LIZJ(url, "load_url");
        c1570200qr1LIZ.LIZIZ();
    }

    public final void LIZ(ErrorFrom from, String title, String str, String str2) throws JSONException {
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(title, "title");
        C194R c194r = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("url:");
        sb.append(str);
        sb.append(",msg:");
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        c194r.getClass();
        c194r.LJII++;
        try {
            c194r.LJIIIIZZ.put("error:" + c194r.LJII, title + ":::" + strRelease);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.mon.adc15", "er", "org/json/JSONException", ProfileManager.VERSION);
            AdALogHelper.LJ("AdCM:L", e);
        }
        C194Q c194q = c194r.LJIIIZ.LJFF;
        String msg = "error " + c194r.LIZIZ() + ": " + title + '\n' + strRelease;
        c194q.getClass();
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('[');
        sb2.append(ThreadMethodProxy.currentThread().getName());
        sb2.append(']');
        sb2.append(msg);
        AdALogHelper.LIZJ("AdCM:L", StringBuilderCache.release(sb2));
        if (c194q.LIZ.LIZIZ) {
            C194Q.LIZIZ();
        }
        if (from == ErrorFrom.LOAD) {
            this.LIZLLL.LIZ(1, "preload_result", str2, str, Long.valueOf(System.currentTimeMillis() - this.LJ.LIZIZ)).LIZIZ();
        } else {
            if (from != ErrorFrom.SHOW) {
                return;
            }
            if (this.LJ.LIZJ != 0) {
                jCurrentTimeMillis = System.currentTimeMillis() - this.LJ.LIZJ;
            } else {
                jCurrentTimeMillis = -1;
            }
            C1571090qsS c1571090qsS = this.LIZLLL;
            Long lValueOf = Long.valueOf(jCurrentTimeMillis);
            c1571090qsS.getClass();
            c1571090qsS.LIZ(1, "show_result", str2, null, lValueOf).LIZIZ();
        }
    }
}
