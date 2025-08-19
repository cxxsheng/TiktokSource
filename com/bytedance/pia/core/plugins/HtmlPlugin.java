package com.bytedance.pia.core.plugins;

import O.O;
import X.AbstractC2332661GCn;
import X.C029N;
import X.C0WAR;
import X.C19869612hv;
import X.C1GBK;
import X.C1GC4;
import X.C1GC5;
import X.C1GCY;
import X.C1GDO;
import X.C2332391GBm;
import X.C2380191Hzi;
import X.InterfaceC1526160phz;
import Y.ARunnableS386S0100000_50;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.pia.core.setting.Settings;
import com.bytedance.pia.core.tracing.EventName;
import com.bytedance.pia.core.tracing.OnlineTracing;
import com.bytedance.pia.core.utils.StreamUtils;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class HtmlPlugin extends AbstractC2332661GCn {
    public final CountDownLatch LIZJ;
    public volatile C1GC5 LIZLLL;
    public C1GDO LJ;
    public boolean LJFF;

    @Override // X.AbstractC2332661GCn
    public final String LIZ() {
        return "html";
    }

    @Override // X.AbstractC2332661GCn, X.C1FSC
    public final void release() {
        this.LIZJ.countDown();
    }

    @Override // X.AbstractC2332661GCn
    public final void LIZIZ() {
        ThreadUtil.LIZJ(new ARunnableS386S0100000_50(this, 15));
    }

    public HtmlPlugin(C2332391GBm c2332391GBm) {
        super(c2332391GBm);
        this.LIZJ = new CountDownLatch(1);
        this.LJ = null;
        this.LJFF = false;
    }

    @Override // X.AbstractC2332661GCn
    public final C0WAR LIZLLL(InterfaceC1526160phz interfaceC1526160phz) {
        Boolean boolLIZIZ;
        String strLJ = C029N.LJ(interfaceC1526160phz.getUrl(), null);
        if (strLJ != null && strLJ.equals(this.LIZIZ.LJII) && interfaceC1526160phz.isForMainFrame()) {
            if (this.LIZLLL != null) {
                this.LIZIZ.LJIJ.LJIILIIL = 0;
            } else {
                this.LIZIZ.LJIJ.LJIILIIL = 1;
            }
            try {
                C1GBK.LJFF("[HTML] Start intercepting main document.");
                C1GC4 c1gc4LIZ = this.LIZIZ.LJIIZILJ.LIZ(EventName.ResourceInterceptStart);
                c1gc4LIZ.LIZLLL.put("url", interfaceC1526160phz.getUrl());
                c1gc4LIZ.LIZ();
                this.LIZJ.await(C19869612hv.LIZ().LIZLLL(), TimeUnit.SECONDS);
                C1GBK.LJFF("[HTML] Finish waiting response.");
                C1GDO c1gdo = this.LJ;
                if (c1gdo != null && (boolLIZIZ = c1gdo.LIZJ.LIZIZ()) != null && !boolLIZIZ.booleanValue() && !this.LJFF) {
                    Uri uri = this.LIZIZ.LJI;
                    C1GDO c1gdo2 = this.LJ;
                    Keva keva = C1GCY.LIZ;
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Lazy<Settings> lazy = Settings.LJJIII;
                    if (C19869612hv.LIZ().LJII() && C1GCY.LJ.get()) {
                        C1GCY.LJFF(uri, c1gdo2, true);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pi.co.plu2.htm", "obelores2", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (this.LIZLLL != null) {
                C1GBK.LJFF(O.C("[HTML] Intercept: ", interfaceC1526160phz.getUrl().toString()));
                OnlineTracing onlineTracing = this.LIZIZ.LJIJ;
                Map<String, String> map = this.LIZLLL.LJ;
                if (map != null && map.containsKey("x-pia-ssr-fallback")) {
                    if (Intrinsics.areEqual(map.get("x-pia-ssr-fallback"), "query")) {
                        onlineTracing.LJIIL = 11;
                    } else if (Intrinsics.areEqual(map.get("x-pia-ssr-fallback"), "custom")) {
                        onlineTracing.LJIIL = 15;
                    } else if (Intrinsics.areEqual(map.get("x-pia-ssr-fallback"), "header")) {
                        onlineTracing.LJIIL = 12;
                    } else if (Intrinsics.areEqual(map.get("x-pia-ssr-fallback"), "error")) {
                        onlineTracing.LJIIL = 13;
                    } else if (Intrinsics.areEqual(map.get("x-pia-ssr-fallback"), "middleware")) {
                        onlineTracing.LJIIL = 14;
                    }
                }
                this.LIZIZ.LJIJ.LIZIZ("NTF");
                C1GC4 c1gc4LIZ2 = this.LIZIZ.LJIIZILJ.LIZ(EventName.ResourceInterceptEnd);
                c1gc4LIZ2.LIZLLL.put("url", interfaceC1526160phz.getUrl());
                c1gc4LIZ2.LIZ();
                C1GBK.LJFF("[HTML] Finish intercepting main document.");
                return this.LIZLLL;
            }
            this.LIZIZ.LJIJ.LJIIIZ = 6;
        }
        return null;
    }

    public static String LJII(C2380191Hzi c2380191Hzi, String str) {
        try {
            return StreamUtils.readAndClose(c2380191Hzi, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.plu2.htm", "pahtm", "java/lang/Throwable", ProfileManager.VERSION);
            C1GBK.LIZIZ("[HTML] Parse HTML Exception: " + th);
            return "";
        }
    }

    public final void LJI(String str, Throwable th) {
        this.LIZJ.countDown();
        this.LIZIZ.LJIILLIIL.LIZIZ("request_html.end", System.currentTimeMillis());
        this.LIZIZ.LJIIZILJ.LIZ(EventName.HTMLResponseEnd).LIZ();
        if (th != null) {
            C1GBK.LIZJ("[Manifest] Request Manifest Error:", th);
        }
        if (str != null) {
            this.LIZIZ.LJIIJJI("event-on-html-ready", str);
        } else {
            this.LIZIZ.LJIIJJI("event-on-html-error", th);
        }
    }
}
