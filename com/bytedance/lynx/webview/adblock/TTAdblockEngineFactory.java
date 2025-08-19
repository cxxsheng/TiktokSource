package com.bytedance.lynx.webview.adblock;

import X.C21698219pB;
import X.C21704119q8;
import X.C21732619uj;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public final class TTAdblockEngineFactory {

    public enum ResourceType {
        kMainFrame(0),
        kSubFrame(1),
        kStylesheet(2),
        kScript(3),
        kImage(4),
        kFontResource(5),
        kSubResource(6),
        kObject(7),
        kMedia(8),
        kWorker(9),
        kSharedWorker(10),
        kPrefetch(11),
        kFavicon(12),
        kXhr(13),
        kPing(14),
        kServiceWorker(15),
        kCspReport(16),
        kPluginResource(17),
        kNavigationPreload(18);

        public final int val;

        public int getValue() {
            return this.val;
        }

        public static ResourceType getType(int i) {
            for (ResourceType resourceType : values()) {
                if (resourceType.getValue() == i) {
                    return resourceType;
                }
            }
            return kMainFrame;
        }

        ResourceType(int i) {
            this.val = i;
        }
    }

    public static C21698219pB LIZ(String str, String str2) {
        Context context = TTWebContext.getInstance().LIZ;
        C21698219pB c21698219pB = new C21698219pB(context, str);
        synchronized (c21698219pB.LIZIZ) {
            TTWebViewAdblockWrapper tTWebViewAdblockWrapper = c21698219pB.LIZ;
            if (tTWebViewAdblockWrapper != null) {
                C21732619uj c21732619uj = tTWebViewAdblockWrapper.LIZIZ;
                if (c21732619uj != null) {
                    tTWebViewAdblockWrapper.LIZ = 0L;
                    c21732619uj.LIZ(2);
                    tTWebViewAdblockWrapper.LIZIZ = null;
                }
                c21698219pB.LIZ = null;
            }
            TTWebViewAdblockWrapper tTWebViewAdblockWrapper2 = new TTWebViewAdblockWrapper(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getAbsolutePath(), str);
            if (tTWebViewAdblockWrapper2.LIZJ(str2)) {
                c21698219pB.LIZ = tTWebViewAdblockWrapper2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TTAdblockEngine ");
                sb.append(str);
                sb.append(" parse success");
                C21704119q8.LIZLLL(StringBuilderCache.release(sb));
                return c21698219pB;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("TTAdblockEngine ");
            sb2.append(str);
            sb2.append(" parse fail");
            C21704119q8.LIZLLL(StringBuilderCache.release(sb2));
            return null;
        }
    }
}
