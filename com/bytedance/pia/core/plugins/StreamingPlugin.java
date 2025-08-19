package com.bytedance.pia.core.plugins;

import X.AbstractC2332661GCn;
import X.C0WAR;
import X.C19869612hv;
import X.C1GBK;
import X.C1GC2;
import X.C1GCU;
import X.C2332341GBh;
import X.C2332391GBm;
import X.InterfaceC1508420pFN;
import X.InterfaceC1526160phz;
import Y.ARunnableS181S0200000_50;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebMessagePort;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.resource.LoadFrom;
import com.bytedance.pia.core.plugins.StreamingPlugin;
import com.bytedance.pia.core.setting.Settings;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.pia.core.worker.Worker;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.jsbridge.JSMethod;
import com.bytedance.vmsdk.jsbridge.JSModule;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMapKeySetIterator;
import com.bytedance.vmsdk.jsbridge.utils.ReadableType;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;

/* loaded from: classes47.dex */
public class StreamingPlugin extends AbstractC2332661GCn {
    public final Map<String, String> LIZJ;
    public final CountDownLatch LIZLLL;
    public volatile String LJ;
    public volatile boolean LJFF;
    public volatile boolean LJI;
    public final AtomicReference<WebMessagePort> LJII;
    public final C1GCU<String> LJIIIIZZ;

    @Override // X.AbstractC2332661GCn
    public final String LIZ() {
        return "streaming";
    }

    @Override // X.AbstractC2332661GCn, X.C1FSC
    public final void release() {
        this.LIZLLL.countDown();
    }

    @Override // X.AbstractC2332661GCn
    public final void LJFF() {
        View viewLJI = this.LIZIZ.LJI();
        if (!(viewLJI instanceof WebView)) {
            return;
        }
        ThreadUtil.LIZIZ(new ARunnableS181S0200000_50(this, viewLJI, 13));
    }

    @Override // X.AbstractC2332661GCn
    public final void LIZIZ() {
        C2332341GBh c2332341GBh = new C2332341GBh();
        C2332391GBm c2332391GBm = this.LIZIZ;
        c2332341GBh.LIZJ = c2332391GBm;
        c2332341GBh.LJII = "streaming";
        c2332341GBh.LIZ = c2332391GBm.LJI.toString();
        c2332341GBh.LIZIZ = this.LIZIZ.LIZLLL.LIZLLL();
        c2332341GBh.LJIIIIZZ = this.LIZIZ.LJIILJJIL;
        C1GC2 c1gc2LIZ = c2332341GBh.LIZ();
        if (c1gc2LIZ == null) {
            return;
        }
        try {
            Worker worker = new Worker(c1gc2LIZ);
            worker.LJFF(new InterfaceC1508420pFN() { // from class: X.0pU2
                @Override // X.InterfaceC1508420pFN
                public final void accept(Object obj) {
                    StreamingPlugin streamingPlugin = this.LIZ;
                    streamingPlugin.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[Streaming] js error: ");
                    sb.append((String) obj);
                    C1GBK.LIZIZ(StringBuilderCache.release(sb));
                    synchronized (streamingPlugin) {
                        streamingPlugin.LJI = true;
                    }
                }
            });
            worker.LJIILJJIL.registerModule("StreamingModule", Module.class, this);
            worker.LJI();
            this.LIZIZ.LIZ(worker, "streaming-worker");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.plu2.str28", "ini", "java/lang/Throwable", ProfileManager.VERSION);
            C1GBK.LIZJ("[Streaming] create streaming worker error:", th);
        }
    }

    public StreamingPlugin(C2332391GBm c2332391GBm) {
        super(c2332391GBm);
        this.LIZJ = new HashMap();
        this.LIZLLL = new CountDownLatch(1);
        this.LJ = "";
        this.LJFF = false;
        this.LJI = false;
        this.LJII = new AtomicReference<>(null);
        this.LJIIIIZZ = new C1GCU<>();
    }

    /* loaded from: classes26.dex */
    public static class Module extends JSModule {
        public String chunkCache;
        public final StreamingPlugin plugin;

        @JSMethod
        public void finish() {
        }

        @JSMethod
        public void appendBody(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int iLastIndexOf = str.lastIndexOf("<!-- chunk end -->");
            if (iLastIndexOf == -1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.chunkCache);
                sb.append(str);
                this.chunkCache = StringBuilderCache.release(sb);
                return;
            }
            StreamingPlugin streamingPlugin = this.plugin;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.chunkCache);
            sb2.append(str.substring(0, iLastIndexOf));
            String strRelease = StringBuilderCache.release(sb2);
            synchronized (streamingPlugin) {
                if (!streamingPlugin.LJI) {
                    if (streamingPlugin.LJFF) {
                        streamingPlugin.LJIIIIZZ.LIZ(strRelease);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(streamingPlugin.LJ);
                        sb3.append(strRelease);
                        streamingPlugin.LJ = StringBuilderCache.release(sb3);
                        streamingPlugin.LIZLLL.countDown();
                    }
                }
            }
            this.chunkCache = str.substring(iLastIndexOf + 18);
        }

        @JSMethod
        public void appendHeaders(ReadableMap readableMap) {
            if (readableMap == null) {
                return;
            }
            HashMap map = new HashMap();
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                if (readableMap.getType(strNextKey) == ReadableType.String) {
                    map.put(strNextKey, readableMap.getString(strNextKey));
                }
            }
            StreamingPlugin streamingPlugin = this.plugin;
            synchronized (streamingPlugin) {
                if (streamingPlugin.LJI) {
                    return;
                }
                if (streamingPlugin.LJFF) {
                    C1GBK.LIZIZ("[Streaming] Can't append headers after responded!");
                } else {
                    ((HashMap) streamingPlugin.LIZJ).putAll(map);
                }
            }
        }

        public Module(Context context, Object obj) {
            super(context, obj);
            this.chunkCache = "";
            this.plugin = (StreamingPlugin) obj;
        }
    }

    @Override // X.AbstractC2332661GCn
    public final C0WAR LIZLLL(InterfaceC1526160phz interfaceC1526160phz) {
        boolean z;
        if (!interfaceC1526160phz.isForMainFrame()) {
            return null;
        }
        synchronized (this) {
            if (this.LJI) {
                return null;
            }
            if (TextUtils.isEmpty(this.LJ)) {
                try {
                    CountDownLatch countDownLatch = this.LIZLLL;
                    Lazy<Settings> lazy = Settings.LJJIII;
                    z = !countDownLatch.await(C19869612hv.LIZ().LJFF(), TimeUnit.SECONDS);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pi.co.plu2.str28", "obelores2", "java/lang/Throwable", ProfileManager.VERSION);
                    C1GBK.LIZJ("[Streaming] intercept html failed, error:", th);
                    synchronized (this) {
                        this.LJI = true;
                        return null;
                    }
                }
            } else {
                z = false;
            }
            if (!TextUtils.isEmpty(this.LJ) && !z) {
                synchronized (this) {
                    this.LJFF = true;
                }
                final Map<String, String> map = this.LIZJ;
                final String str = this.LJ;
                return new C0WAR(map, str) { // from class: X.0pii
                    public final Map<String, String> LIZ;
                    public final String LIZIZ;

                    @Override // X.C0WAR
                    public final String LIZIZ() {
                        return "UTF-8";
                    }

                    @Override // X.C0WAR
                    public final String getMimeType() {
                        return "text/html";
                    }

                    @Override // X.C0WAR
                    public final String getReasonPhrase() {
                        return "OK";
                    }

                    @Override // X.C0WAR
                    public final int getStatusCode() {
                        return CameraPositionSearchWaitTime.DEFAULT;
                    }

                    @Override // X.C0WAR
                    public final LoadFrom LIZ() {
                        return LoadFrom.Online;
                    }

                    @Override // X.C0WAR
                    public final Map<String, String> getHeaders() {
                        return this.LIZ;
                    }

                    @Override // X.C0WAR
                    public final InputStream getData() {
                        return new ByteArrayInputStream(this.LIZIZ.getBytes());
                    }

                    {
                        boolean z2;
                        if (map != null) {
                            this.LIZ = new HashMap(map);
                        } else {
                            this.LIZ = new HashMap();
                        }
                        if (str.lastIndexOf("</body>") != -1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z3 = str.lastIndexOf("</html>") != -1;
                        if (!z2) {
                            if (!z3) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(str);
                                sb.append("</body></html>");
                                this.LIZIZ = StringBuilderCache.release(sb);
                                return;
                            }
                        } else if (!z3) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str);
                            sb2.append("</html>");
                            this.LIZIZ = StringBuilderCache.release(sb2);
                            return;
                        }
                        this.LIZIZ = str;
                    }
                };
            }
            synchronized (this) {
                this.LJI = true;
            }
            return null;
        }
    }
}
